package RDIndustry.bill_generation_system.Repository;

import RDIndustry.bill_generation_system.Model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepo extends JpaRepository<Admin,Integer> {

    Optional<Admin> findByUsername(String username);
}
