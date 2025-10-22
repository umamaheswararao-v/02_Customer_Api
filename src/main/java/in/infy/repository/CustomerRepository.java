package in.infy.repository;

import in.infy.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity,Integer> {
    public CustomerEntity findByEmailAndPwd(String email, String pwd);
    public CustomerEntity findByEmail(String email);

}
