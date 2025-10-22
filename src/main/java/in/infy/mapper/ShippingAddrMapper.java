package in.infy.mapper;

import in.infy.dto.ShippingAddrDto;
import in.infy.entity.ShippingAddressEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

public class ShippingAddrMapper {
    @Autowired

    private static ModelMapper mapper;
    public static ShippingAddressEntity convertToEntity(ShippingAddrDto shippingAddrDto){
        return mapper.map(shippingAddrDto,ShippingAddressEntity.class);
    }
    public static ShippingAddrDto convertToDto(ShippingAddressEntity shippingAddressEntity){
        return mapper.map(shippingAddressEntity, ShippingAddrDto.class);
    }
}
