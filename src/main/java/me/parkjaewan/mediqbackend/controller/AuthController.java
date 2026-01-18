package me.parkjaewan.mediqbackend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.parkjaewan.mediqbackend.dto.SignupRequest;
import me.parkjaewan.mediqbackend.dto.TokenResponse;
import me.parkjaewan.mediqbackend.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * MediQ 인증 및 회원 관리 API 컨트롤러입니다. [cite: 1, 96]
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final MemberService memberService;

    /**
     * 회원가입 API
     * 성공 시 JWT 액세스 토큰과 사용자 이름을 반환합니다.
     */
    @PostMapping("/signup")
    public ResponseEntity<TokenResponse> signup(@Valid @RequestBody SignupRequest request) {
        // 서비스 계층에서 회원가입 및 토큰 생성을 동시에 처리합니다.
        TokenResponse response = memberService.signUp(request);

        // HTTP 201 Created 상태 코드와 함께 토큰 정보를 반환합니다.
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * 기존 회원 여부 확인 API
     * 소셜 로그인 시 가입된 사용자인지 판별합니다.
     */
    @GetMapping("/check/{snsId}")
    public ResponseEntity<Map<String, Object>> checkMember(@PathVariable String snsId) {
        boolean isMember = memberService.findBySnsId(snsId).isPresent();

        Map<String, Object> response = new HashMap<>();
        response.put("exists", isMember);

        return ResponseEntity.ok(response);
    }
}