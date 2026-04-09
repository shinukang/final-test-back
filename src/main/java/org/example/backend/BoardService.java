package org.example.backend;

import lombok.RequiredArgsConstructor;
import org.example.backend.data.dto.BoardDto;
import org.example.backend.data.entity.Board;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    public List<BoardDto.PostResponse> list() {
        return boardRepository.findAll().stream().map(BoardDto.PostResponse::fromEntity).toList();
    }

    public BoardDto.PostResponse detail(Long idx) {
        Board entity = boardRepository.findById(idx).orElseThrow();
        return BoardDto.PostResponse.fromEntity(entity);
    }

    public BoardDto.RegisterResponse register(BoardDto.RegisterRequest dto) {
        Board entity = boardRepository.save(dto.toEntity());
        return BoardDto.RegisterResponse.fromEntity(entity);
    }
}
