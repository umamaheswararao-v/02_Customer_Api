package in.infy.service;

import in.infy.dto.ShippingAddrDto;

import java.util.List;

public interface AddressService {
    public ShippingAddrDto saveAddress(ShippingAddrDto addrDto,Integer customerId);
    public ShippingAddrDto getAddress(Integer addrId);
    public List<ShippingAddrDto> getCustomerAddress(Integer customerId);
    public boolean deleteAddress(Integer addrId);

}
