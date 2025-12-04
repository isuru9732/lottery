package com.isuru.lottery.repository;

import com.isuru.lottery.entity.LotteryDraw;
import com.isuru.lottery.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LotteryDrawRepository extends JpaRepository<LotteryDraw, Long> {

    Optional<LotteryDraw> findByLotteryId(String lotteryId);

    List<LotteryDraw> findByUserOrderByCreatedAtDesc(User user);

    Page<LotteryDraw> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);

    @Query("SELECT ld FROM LotteryDraw ld JOIN ld.user u WHERE u.mobileNumber = :mobileNumber ORDER BY ld.createdAt DESC")
    List<LotteryDraw> findByUserMobileNumberOrderByCreatedAtDesc(@Param("mobileNumber") String mobileNumber);

    @Query("SELECT ld FROM LotteryDraw ld JOIN ld.user u WHERE u.mobileNumber = :mobileNumber ORDER BY ld.createdAt DESC")
    Page<LotteryDraw> findByUserMobileNumberOrderByCreatedAtDesc(@Param("mobileNumber") String mobileNumber, Pageable pageable);

    boolean existsByLotteryId(String lotteryId);
}