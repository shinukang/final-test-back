package org.example.backend;

import lombok.RequiredArgsConstructor;
import org.example.backend.data.dto.BoardDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/list")
    public ResponseEntity<List<BoardDto.PostResponse>> list() {
        return ResponseEntity.ok(boardService.list());
    }

    @GetMapping("/{idx}")
    public ResponseEntity<BoardDto.PostResponse> detail(@PathVariable Long idx) {
        return ResponseEntity.ok(boardService.detail(idx));
    }

    @PostMapping("/reg")
    public ResponseEntity<BoardDto.RegisterResponse> register(@RequestBody BoardDto.RegisterRequest dto) {
        return ResponseEntity.ok(boardService.register(dto));
    }
}
