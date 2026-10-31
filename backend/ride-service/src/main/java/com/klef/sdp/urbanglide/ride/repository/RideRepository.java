package com.klef.sdp.urbanglide.ride.repository;

import com.klef.sdp.urbanglide.ride.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride, Long> {
}
