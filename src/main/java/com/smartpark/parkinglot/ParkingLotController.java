package com.smartpark.parkinglot;

import com.smartpark.DTO.Message;
import com.smartpark.DTO.ParkingLotDTO;
import com.smartpark.DTO.TypeRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;

import static com.smartpark.constants.Constans.*;
import static java.util.Objects.isNull;

@RestController
@RequestMapping("/parking-lot")
@RequiredArgsConstructor
public class ParkingLotController {

    private final ParkingLotService parkingLotService;

    @PostMapping
    public TypeRequest<ParkingLotResponse> registerParkingLot(@Valid @RequestBody ParkingLotRequest request){
        TypeRequest<ParkingLotResponse> response = new TypeRequest<>();
        ParkingLotResponse responseData = new ParkingLotResponse();

        ParkingLotDTO newParkingLot = parkingLotService.registerParkingLot(request);

        if(isNull(newParkingLot)){
            response.setMessage(new Message(FAILED, CREATE_PARKING_LOT_FAILED));
            return response;
        }

        responseData.setParkingLot(newParkingLot);

        response.setData(responseData);
        response.setMessage(new Message(SUCCESS, CREATE_PARKING_LOT_SUCCESS));

        return response;
    }

    @GetMapping
    public TypeRequest<ParkingLotResponse> viewParkingLot(@RequestParam BigInteger parkingLotId){
        TypeRequest<ParkingLotResponse> response = new TypeRequest<>();
        ParkingLotResponse responseData = new ParkingLotResponse();

        responseData.setParkingLot(parkingLotService.getParkingLotById(parkingLotId));

        response.setData(responseData);
        response.setMessage(new Message(SUCCESS, INQUIRE_PARKING_LOT_SUCCESS));

        return response;
    }

    @Data
    public static class ParkingLotRequest{
        @NotBlank(message = "Parking lot ID is required.")
        private BigInteger parkingLotId;
        @NotBlank(message = "Location is required.")
        private String location;
        @NotBlank(message = "Capacity is required.")
        private int capacity;
    }

    @Data
    public static class ParkingLotResponse{
        private ParkingLotDTO parkingLot;
    }

}
