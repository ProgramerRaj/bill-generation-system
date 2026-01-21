package RDIndustry.bill_generation_system.Repository;

import RDIndustry.bill_generation_system.Model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillRepo extends JpaRepository<Bill,Integer> {
}
