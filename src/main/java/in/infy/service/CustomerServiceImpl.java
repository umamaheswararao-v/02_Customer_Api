package in.infy.service;

import in.infy.dto.CustomerDto;
import in.infy.dto.ResetPwdDto;
import in.infy.entity.CustomerEntity;
import in.infy.mapper.CustomerMapper;
import in.infy.repository.CustomerRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService{
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private EmailService emailService;
    @Override
    public CustomerDto saveCustomer(CustomerDto customerDto) {
        CustomerEntity customerEntity = CustomerMapper.convertToEntity(customerDto);

        String tempPwd = generateRandomPwd(6);
        customerEntity.setPassword(tempPwd);
        customerEntity.setPwdUpdated("NO");
        CustomerEntity savedCustomer = customerRepository.save(customerEntity);
        String subject = "";
        String body = "";
        boolean status = emailService.sendEmail(subject,body,customerDto.getEmail());
        if (status){
            return CustomerMapper.convertToDto(savedCustomer);
        }
        return null;
    }

    @Override
    public CustomerDto login(String email, String pwd) {
        in.infy.entity.CustomerEntity customerEntity =customerRepository.findByEmailAndPwd(email,pwd);
        if (customerEntity!=null){
            return CustomerMapper.convertToDto(customerEntity);
        }
        return null;

    }

    @Override
    public boolean resetPwd(ResetPwdDto resetPwdDto) {
        CustomerEntity customerEntity = customerRepository.findByEmail(resetPwdDto.getEmail());
        if (customerEntity!=null){
            customerEntity.setPassword(resetPwdDto.getNewPwd());
            customerEntity.setPwdUpdated("YES");
            CustomerEntity savedCustomer = customerRepository.save(customerEntity);
            return true;
        }
        return false;
    }

    @Override
    public CustomerDto getCustomerByEmail(String email) {
        CustomerEntity entity = customerRepository.findByEmail(email);
        if (entity!=null){
            return CustomerMapper.convertToDto(entity);
        }
        return null;
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto customerDto) {
        CustomerEntity customerEntity = CustomerMapper.convertToEntity(customerDto);
        CustomerEntity savedCustomer = customerRepository.save(customerEntity);
        return CustomerMapper.convertToDto(savedCustomer);



    }
    private String generateRandomPwd(int pwdLength){
        Random random = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
        StringBuilder builder = new StringBuilder(pwdLength);
        for (int i=0; i<pwdLength;i++){
            int randomIndex = random.nextInt(chars.length());
            char ch = chars.charAt(randomIndex);
            builder.append(ch);
        }
        return builder.toString();
    }
}
