package RDIndustry.bill_generation_system.Repository;

import RDIndustry.bill_generation_system.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

    boolean existsByProName(String proName);

    @Query(value = "SELECT COUNT(id) FROM product WHERE admin_id = :adminId",nativeQuery = true)
    Integer countProducts(Integer adminId);

    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= p.threshold AND p.active = true")
    List<Product> findLowStockProducts();
}
