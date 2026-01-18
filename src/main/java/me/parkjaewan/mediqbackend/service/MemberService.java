package me.parkjaewan.mediqbackend.service;

import lombok.RequiredArgsConstructor;
import me.parkjaewan.mediqbackend.domain.Member;
import me.parkjaewan.mediqbackend.dto.SignupRequest;
import me.parkjaewan.mediqbackend.dto.TokenResponse;
import me.parkjaewan.mediqbackend.repository.MemberRepository;
import me.parkjaewan.mediqbackend.security.JwtTokenProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final JwtTokenProvider jwtTokenProvider; // JWT 발급을 위해 추가 [cite: 109]

    /**
     * 회원가입 및 토큰 발급 로직
     */
    @Transactional
    public TokenResponse signUp(SignupRequest request) {
        // 1. 이미 가입된 회원인지 확인 (중복 가입 방지)
        validateDuplicateMember(request.getSnsId());

        // 2. 새로운 회원 엔티티 생성 [cite: 114]
        Member member = Member.builder()
                .snsId(request.getSnsId())
                .provider(request.getProvider())
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .phoneNumber(request.getPhoneNumber())
                .telecom(request.getTelecom())
                .build();

        // 3. 데이터베이스 저장
        memberRepository.save(member);

        // 4. 저장된 정보를 바탕으로 JWT 토큰 생성
        String accessToken = jwtTokenProvider.createToken(member.getSnsId());

        // 5. 토큰과 이름을 DTO에 담아 반환
        return new TokenResponse(accessToken, member.getName());
    }

    /**
     * snsId로 기존 회원 여부 확인
     */
    public Optional<Member> findBySnsId(String snsId) {
        return memberRepository.findBySnsId(snsId);
    }

    private void validateDuplicateMember(String snsId) {
        memberRepository.findBySnsId(snsId)
                .ifPresent(m -> {
                    throw new IllegalStateException("이미 가입된 회원입니다.");
                });
    }
}