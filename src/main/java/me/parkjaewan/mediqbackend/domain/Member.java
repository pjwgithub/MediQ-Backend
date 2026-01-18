package me.parkjaewan.mediqbackend.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * MediQ 서비스의 사용자 정보를 관리하는 엔티티입니다. [cite: 1, 7]
 * MySQL 데이터베이스의 'members' 테이블과 매핑됩니다. [cite: 98, 114]
 */

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 소셜 로그인 제공자로부터 받는 고유 식별자입니다.
    @Column(nullable = false, unique = true)
    private String snsId;

    // 카카오, 네이버, 애플 등 로그인 수단을 구분합니다.
    @Column(nullable = false)
    private String provider;

    // 사용자의 실명입니다.
    @Column(nullable = false)
    private String name;

    // 생년월일 6자리 (예: 900101) 정보를 저장합니다.
    @Column(length = 6)
    private String birthDate;

    // 본인 인증 시 사용되는 휴대폰 번호입니다.
    private String phoneNumber;

    // SKT, KT, LG 등 통신사 정보입니다.
    private String telecom;

    @Builder
    public Member(String snsId, String provider, String name, String birthDate, String phoneNumber, String telecom) {
        this.snsId = snsId;
        this.provider = provider;
        this.name = name;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.telecom = telecom;
    }
}