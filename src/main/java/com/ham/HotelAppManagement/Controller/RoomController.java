package com.ham.HotelAppManagement.Controller;

import com.ham.HotelAppManagement.Dto.RoomRequestDto;
import com.ham.HotelAppManagement.Dto.RoomResponseDto;
import com.ham.HotelAppManagement.Mapper.RoomMapper;
import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Model.Room;
import com.ham.HotelAppManagement.Service.HotelService;
import com.ham.HotelAppManagement.Service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;
    private final HotelService hotelService;

    @GetMapping
    public List<RoomResponseDto> getAllRooms() {
        return roomService.getAllRooms()
                .stream()
                .map(RoomMapper::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public RoomResponseDto createRoom(@RequestBody RoomRequestDto dto) {
        Hotel hotel = hotelService.getHotelById(dto.getHotelId());
        Room room = RoomMapper.toEntity(dto, hotel);
        return RoomMapper.toDto(roomService.createRoom(room));
    }
}