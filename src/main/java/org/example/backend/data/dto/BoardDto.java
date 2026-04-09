package org.example.backend.data.dto;

import lombok.Builder;
import lombok.Getter;
import org.example.backend.data.entity.Board;

public class BoardDto {

    @Getter
    @Builder
    public static class RegisterRequest {
        private String title;
        private String content;

        public Board toEntity() {
            return Board.builder()
                    .title(this.title)
                    .content(this.content)
                    .build();
        }
    }

    @Getter
    @Builder
    public static class RegisterResponse {
        private String status;
        private String message;
        private Long idx;

        public static RegisterResponse fromEntity(Board entity) {
            return RegisterResponse.builder()
                    .status("success")
                    .message("게시글이 성공적으로 등록되었습니다.")
                    .idx(entity.getIdx())
                    .build();
        }
    }

    @Getter
    @Builder
    public static class PostResponse {
        private Long idx;
        private String title;
        private String content;

        public static PostResponse fromEntity(Board entity) {
            return PostResponse.builder()
                    .idx(entity.getIdx())
                    .title(entity.getTitle())
                    .content(entity.getContent())
                    .build();
        }
    }
}
