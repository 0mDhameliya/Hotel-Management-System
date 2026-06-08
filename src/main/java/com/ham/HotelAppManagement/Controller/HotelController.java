package com.ham.HotelAppManagement.Controller;

import com.ham.HotelAppManagement.Dto.HotelRequestDto;
import com.ham.HotelAppManagement.Dto.HotelResponseDto;
import com.ham.HotelAppManagement.Mapper.HotelMapper;
import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {


    private final HotelService hotelService;

    @GetMapping
    public List<HotelResponseDto> getAllHotels() {
        return hotelService.getAllHotels()
                .stream()
                .map(HotelMapper::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public HotelResponseDto createHotel(@RequestBody HotelRequestDto dto) {
        Hotel hotel = HotelMapper.toEntity(dto);
        return HotelMapper.toDto(hotelService.createHotel(hotel));
    }
}