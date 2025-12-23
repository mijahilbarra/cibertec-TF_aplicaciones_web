package com.cibertec.clase3.domain.services.implementation;

import com.cibertec.clase3.application.usescases.dto.request.PostRequest;
import com.cibertec.clase3.application.usescases.dto.response.PostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingPostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingUserResponse;
import com.cibertec.clase3.domain.services.interfaces.ILabelService;
import com.cibertec.clase3.domain.services.interfaces.IPostService;
import com.cibertec.clase3.infrastructure.database.dto.LabelEntity;
import com.cibertec.clase3.infrastructure.database.dto.PostEntity;
import com.cibertec.clase3.infrastructure.database.dto.UserEntity;
import com.cibertec.clase3.infrastructure.database.repositories.PostRepository;
import com.cibertec.clase3.infrastructure.database.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class PostService implements IPostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final ILabelService labelService;

    @Override
    public List<PostResponse> listPublicPosts() {
        return postRepository.findTop12ByOrderByCreatedAtDesc()
                .stream()
                .map(this::toPostResponse)
                .toList();
    }

    @Override
    public PostResponse getPublicPost(Long postId) {
        PostEntity post = postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        return toPostResponse(post);
    }

    @Override
    public List<PostResponse> listUserPosts(String username) {
        UserEntity user = getUser(username);
        return postRepository.findByAuthorIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(this::toPostResponse)
                .toList();
    }

    @Override
    public PostResponse createPost(String username, PostRequest request) {
        UserEntity user = getUser(username);
        PostEntity post = new PostEntity();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(user);
        post.setLabel(resolveLabelForCreate(request));
        post.setLikes(0);
        post.setCreatedAt(Instant.now());
        post.setUpdatedAt(Instant.now());
        return toPostResponse(postRepository.save(post));
    }

    @Override
    public PostResponse updatePost(String username, Long postId, PostRequest request) {
        PostEntity post = getOwnedPost(username, postId);
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setLabel(resolveLabelForUpdate(request, post));
        post.setUpdatedAt(Instant.now());
        return toPostResponse(postRepository.save(post));
    }

    @Override
    public void deletePost(String username, Long postId) {
        PostEntity post = getOwnedPost(username, postId);
        postRepository.delete(post);
    }

    @Override
    public PostResponse likePost(String username, Long postId) {
        PostEntity post = postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        post.setLikes(post.getLikes() + 1);
        post.setUpdatedAt(Instant.now());
        return toPostResponse(postRepository.save(post));
    }

    @Override
    public List<RankingPostResponse> rankingByLikes() {
        return postRepository.findTop12ByOrderByLikesDesc()
                .stream()
                .map(post -> RankingPostResponse.builder()
                        .postId(post.getId())
                        .title(post.getTitle())
                        .likes(post.getLikes())
                        .authorName(resolveAuthorName(post.getAuthor()))
                        .build())
                .toList();
    }

    @Override
    public List<RankingUserResponse> rankingByUser() {
        List<PostEntity> posts = postRepository.findAll();
        Map<Long, RankingUserResponse> map = new HashMap<>();
        for (PostEntity post : posts) {
            UserEntity author = post.getAuthor();
            RankingUserResponse current = map.get(author.getId());
            if (current == null) {
                current = RankingUserResponse.builder()
                        .userId(author.getId())
                        .username(author.getUsername())
                        .displayName(author.getDisplayName())
                        .postCount(0)
                        .totalLikes(0)
                        .build();
            }
            current.setPostCount(current.getPostCount() + 1);
            current.setTotalLikes(current.getTotalLikes() + post.getLikes());
            map.put(author.getId(), current);
        }
        List<RankingUserResponse> ranking = new ArrayList<>(map.values());
        ranking.sort(Comparator
                .comparingInt(RankingUserResponse::getTotalLikes).reversed()
                .thenComparingLong(RankingUserResponse::getPostCount).reversed());
        return ranking;
    }

    private UserEntity getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private PostEntity getOwnedPost(String username, Long postId) {
        PostEntity post = postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        if (!post.getAuthor().getUsername().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed");
        }
        return post;
    }

    private PostResponse toPostResponse(PostEntity post) {
        LabelEntity label = post.getLabel();
        return PostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .likes(post.getLikes())
                .authorId(post.getAuthor().getId())
                .authorName(resolveAuthorName(post.getAuthor()))
                .labelId(label != null ? label.getId() : null)
                .labelName(label != null ? label.getName() : null)
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .build();
    }

    private String resolveAuthorName(UserEntity user) {
        if (user.getDisplayName() != null && !user.getDisplayName().isBlank()) {
            return user.getDisplayName();
        }
        return user.getUsername();
    }

    private LabelEntity resolveLabelForCreate(PostRequest request) {
        LabelEntity label = labelService.resolveLabel(request.getLabelId(), request.getLabelName());
        if (label == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Label is required");
        }
        return label;
    }

    private LabelEntity resolveLabelForUpdate(PostRequest request, PostEntity post) {
        boolean hasLabelId = request.getLabelId() != null;
        boolean hasLabelName = request.getLabelName() != null && !request.getLabelName().isBlank();
        if (!hasLabelId && !hasLabelName) {
            return post.getLabel();
        }
        return labelService.resolveLabel(request.getLabelId(), request.getLabelName());
    }
}
