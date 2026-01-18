package me.parkjaewan.mediqbackend.repository;

import me.parkjaewan.mediqbackend.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Member 엔티티에 대한 데이터베이스 접근 기능을 제공하는 리포지토리입니다.
 * JpaRepository를 상속받아 기본적인 CRUD 기능을 자동으로 제공받습니다.
 */
@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    /**
     * 소셜 로그인 시 사용자 식별을 위해 snsId로 회원을 찾습니다.
     * @param snsId 소셜 서비스에서 제공하는 고유 ID
     * @return 해당 ID를 가진 회원 정보 (없을 수 있으므로 Optional 사용)
     */
    Optional<Member> findBySnsId(String snsId);
}