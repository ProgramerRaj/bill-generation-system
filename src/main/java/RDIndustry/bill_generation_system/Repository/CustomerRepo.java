package RDIndustry.bill_generation_system.Repository;

import RDIndustry.bill_generation_system.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {

    Boolean existsByPhoneNo(String phoneNo);

    Optional<Customer> findByPhoneNo(String phoneNo);

    Optional<Customer> findByNameAndPhoneNo(String name,String phoneNo);
}
