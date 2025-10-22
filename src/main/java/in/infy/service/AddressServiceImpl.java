package in.infy.service;

import in.infy.dto.ShippingAddrDto;
import in.infy.entity.CustomerEntity;
import in.infy.entity.ShippingAddressEntity;
import in.infy.mapper.ShippingAddrMapper;
import in.infy.repository.CustomerRepository;
import in.infy.repository.ShippingAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class AddressServiceImpl implements AddressService{
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ShippingAddressRepository addressRepository;
    @Override
    public ShippingAddrDto saveAddress(ShippingAddrDto addrDto,Integer customerId) {

        CustomerEntity customerEntity = customerRepository.findById(customerId).orElseThrow();
        ShippingAddressEntity addressEntity = ShippingAddrMapper.convertToEntity(addrDto);
        addressEntity.setCustomer(customerEntity);
        addressEntity.setDeleteSw("N");
        ShippingAddressEntity saveAddr = addressRepository.save(addressEntity);
        return ShippingAddrMapper.convertToDto(saveAddr);
    }

    @Override
    public ShippingAddrDto getAddress(Integer addrId) {
        Optional<ShippingAddressEntity> addressEntity = addressRepository.findById(addrId);
        if (addressEntity.isPresent()){
            ShippingAddrMapper.convertToDto(addressEntity.get());
        }
        return null;
    }

    @Override
    public List<ShippingAddrDto> getCustomerAddress(Integer customerId) {
        List<ShippingAddressEntity> addressEntityList = addressRepository.findByCustomerCustomerIdAndDeleteSw(customerId,"N");

        return addressEntityList.stream()
                .map(ShippingAddrMapper::convertToDto)
                .toList();
    }

    @Override
    public boolean deleteAddress(Integer addrId) {
//        if (addressRepository.existsById(addrId)){
//            addressRepository.deleteById(addrId);
//            return true
//        }
        java.util.Optional<ShippingAddressEntity> byId =addressRepository.findById(addrId);
        if (byId.isPresent()){
            ShippingAddressEntity addressEntity = byId.get();
            addressEntity.setDeleteSw("Y");
            addressRepository.save(addressEntity);
            return true;
        }
        return false;
    }
}
