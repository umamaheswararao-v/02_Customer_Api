package in.infy.rest;

import in.infy.dto.CustomerDto;
import in.infy.dto.ResetPwdDto;
import in.infy.response.ApiResponse;
import in.infy.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
public class CustomerRestController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/customer")
    public ResponseEntity<ApiResponse<CustomerDto>> saveCustomer(@RequestBody CustomerDto customerDto){
        ApiResponse<CustomerDto> response = new ApiResponse<>();
        CustomerDto savedCustomer = customerService.saveCustomer(customerDto);
        if (savedCustomer !=null){
            response.setStatus(201);
            response.setMsg("customer saved");
            response.setData(savedCustomer);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }else {
            response.setStatus(500);
            response.setMsg("failed to save customer");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<CustomerDto>> login(@RequestBody CustomerDto customerDto){
        ApiResponse<CustomerDto> response = new ApiResponse<>();
        CustomerDto customer = customerService.login(customerDto.getEmail(),customerDto.getPassword());
        if (customer !=null){
            response.setStatus(200);
            response.setMsg("login success");
            response.setData(customer);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            response.setStatus(400);
            response.setMsg("failed to login");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/reset-pwd")
    public ResponseEntity<ApiResponse<String>> resetPwd(@RequestBody ResetPwdDto resetPwdDto){
        ApiResponse<String> response = new ApiResponse<>();
        boolean isResetCompleted = customerService.resetPwd(resetPwdDto);
        if (isResetCompleted){
            response.setStatus(200);
            response.setMsg("password updated");

            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            response.setStatus(500);
            response.setMsg("reset pwd failed");

            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/customer/{email}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomer(@PathVariable String email){
        ApiResponse<CustomerDto> response = new ApiResponse<>();
        in.infy.dto.CustomerDto customer =customerService.getCustomerByEmail(email);
        if (customer!=null){
            response.setStatus(200);
            response.setMsg("customer fetched");
            response.setData(customer);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            response.setStatus(500);
            response.setMsg("customer fetch failed");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/customer")
    public ResponseEntity<ApiResponse<CustomerDto>> updateCustomer(@RequestBody CustomerDto customerDto){
        ApiResponse<CustomerDto> response = new ApiResponse<>();
         in.infy.dto.CustomerDto updateCustomer =customerService.updateCustomer(customerDto);
        if (updateCustomer!=null){
            response.setStatus(200);

            response.setMsg("customer updated");

            response.setData(updateCustomer);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            response.setStatus(500);
            response.setMsg(" failed to update customer");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
