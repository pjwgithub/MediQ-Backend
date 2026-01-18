package me.parkjaewan.mediqbackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 회원가입 요청 시 클라이언트로부터 전달받는 데이터 객체입니다.
 */
@Getter
@NoArgsConstructor
public class SignupRequest {

    @NotBlank(message = "소셜 ID는 필수입니다.")
    private String snsId;

    @NotBlank(message = "로그인 제공자 정보는 필수입니다.")
    private String provider;

    @NotBlank(message = "이름은 필수입니다.")
    private String name;

    @NotBlank(message = "생년월일은 필수입니다.")
    private String birthDate;

    @NotBlank(message = "전화번호는 필수입니다.")
    private String phoneNumber;

    @NotBlank(message = "통신사 정보는 필수입니다.")
    private String telecom;

    private boolean termsAgreed; // 약관 동의 여부
}