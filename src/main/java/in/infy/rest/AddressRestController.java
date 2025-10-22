package in.infy.rest;

import in.infy.dto.ShippingAddrDto;
import in.infy.response.ApiResponse;
import in.infy.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class AddressRestController {
    @Autowired
    private AddressService addressService;
    @PostMapping("/address/{customerId}")
    public ResponseEntity<ApiResponse<ShippingAddrDto>> saveAddress(@RequestBody ShippingAddrDto addrDto, @PathVariable Integer customerId) {
        ApiResponse<ShippingAddrDto> response = new ApiResponse<>();
        ShippingAddrDto shippingAddrDto = addressService.saveAddress(addrDto, customerId);
        if (shippingAddrDto != null) {
            response.setStatus(201);
            response.setMsg("Address saved successfully");
            response.setData(shippingAddrDto);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            response.setStatus(500);
            response.setMsg("address not saved. error occured");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("address/{addrId}")
    public ResponseEntity<ApiResponse<ShippingAddrDto>> saveAddress(@PathVariable Integer addrId) {
        ApiResponse<ShippingAddrDto> response = new ApiResponse<>();
        ShippingAddrDto shippingAddrDto = addressService.getAddress(addrId);
        if (shippingAddrDto != null) {
            response.setStatus(200);
            response.setMsg("Address fetched");
            response.setData(shippingAddrDto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatus(500);
            response.setMsg("address not found");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/address/{customerId}")
    public ResponseEntity<ApiResponse<ShippingAddrDto>> updateAddress(@RequestBody ShippingAddrDto addrDto, @PathVariable Integer customerId) {
        ApiResponse<ShippingAddrDto> response = new ApiResponse<>();
        ShippingAddrDto shippingAddrDto = addressService.saveAddress(addrDto, customerId);
        if (shippingAddrDto != null) {
            response.setStatus(200);
            response.setMsg("Address updated successfully");
            response.setData(shippingAddrDto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatus(500);
            response.setMsg("address not updated");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/customer-address/{customerId}")
    public ResponseEntity<ApiResponse<List<ShippingAddrDto>>> getCustomerAddresses(@PathVariable Integer customerId) {
        ApiResponse<List<ShippingAddrDto>> response = new ApiResponse<>();
        List<ShippingAddrDto> customerAddresses = addressService.getCustomerAddress(customerId);
        if (!customerAddresses.isEmpty()) {
            response.setStatus(200);
            response.setMsg("customer address not fetched");
            response.setData(customerAddresses);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatus(500);
            response.setMsg("address not found");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/address/{addrId}")
    public ResponseEntity<ApiResponse<ShippingAddrDto>> deleteAddress(@PathVariable Integer addrId) {
        ApiResponse<ShippingAddrDto> response = new ApiResponse<>();
        boolean status = addressService.deleteAddress(addrId);
        if (status) {
            response.setStatus(201);
            response.setMsg("Address deleted successfully");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            response.setStatus(500);
            response.setMsg("address not deleted");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

