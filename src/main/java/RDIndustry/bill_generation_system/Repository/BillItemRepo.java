package RDIndustry.bill_generation_system.Repository;

import RDIndustry.bill_generation_system.Model.BillItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillItemRepo extends JpaRepository<BillItem,Integer> {
}
