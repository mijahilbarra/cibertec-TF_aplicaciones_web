import { Pipe, PipeTransform } from '@angular/core';
import { DomSanitizer, SafeHtml } from '@angular/platform-browser';

@Pipe({
  name: 'markdownLite',
  standalone: true
})
export class MarkdownPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) {}

  transform(value: string | null | undefined): SafeHtml {
    if (!value) {
      return '';
    }

    const escaped = value
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;');

    const formatInline = (input: string) => input.replace(/\*(.*?)\*/g, '<strong>$1</strong>');

    const html = escaped
      .split(/\r?\n/)
      .map((line) => {
        const trimmed = line.trim();
        if (trimmed.startsWith('### ')) {
          return `<h3>${formatInline(trimmed.slice(4))}</h3>`;
        }
        if (trimmed.startsWith('## ')) {
          return `<h2>${formatInline(trimmed.slice(3))}</h2>`;
        }
        if (trimmed.startsWith('# ')) {
          return `<h1>${formatInline(trimmed.slice(2))}</h1>`;
        }
        if (!trimmed) {
          return '<div class="line-break"></div>';
        }
        return `<p>${formatInline(trimmed)}</p>`;
      })
      .join('');

    return this.sanitizer.bypassSecurityTrustHtml(html);
  }
}
