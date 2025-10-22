package in.infy.service;

import in.infy.dto.CustomerDto;
import in.infy.dto.ResetPwdDto;

public interface CustomerService {
    public CustomerDto saveCustomer(CustomerDto customerDto);
    public CustomerDto login(String email, String pwd);
    public boolean resetPwd(ResetPwdDto resetPwdDto);
    public CustomerDto getCustomerByEmail(String email);
    public CustomerDto updateCustomer(CustomerDto customerDto);


}
