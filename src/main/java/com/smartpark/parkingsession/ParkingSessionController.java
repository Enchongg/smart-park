package com.smartpark.parkingsession;

import com.smartpark.DTO.*;
import com.smartpark.parkinglot.ParkingLotEntity;
import com.smartpark.vehicle.VehicleEntity;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

import static com.smartpark.constants.Constans.*;

@RestController
@RequestMapping("/park")
@RequiredArgsConstructor
public class ParkingSessionController {

    private final ParkingSessionService parkingSessionService;

    @PostMapping("/checkin")
    public TypeRequest<ParkingSessionResponse> parkVehicle(@RequestBody ParkingSessionRequest request){
        TypeRequest<ParkingSessionResponse> response = new TypeRequest<>();
        ParkingSessionResponse responseData = new ParkingSessionResponse();

        ParkingSessionDTO parkingSession = parkingSessionService.parkVechicle(request.getLicensePlate(), request.getParkingLotId());
        responseData.setParkingSession(parkingSession);

        response.setData(responseData);
        response.setMessage(new Message(SUCCESS, PARKING_SUCCESSFUL));

        return response;
    }

    @PostMapping("/checkout")
    public TypeRequest<ParkingSessionResponse> checkout(@RequestBody ParkingSessionRequest request){
        TypeRequest<ParkingSessionResponse> response = new TypeRequest<>();
        ParkingSessionResponse responseData = new ParkingSessionResponse();

        ParkingSessionDTO parkingSession = parkingSessionService.checkoutVehicle(request.getLicensePlate(), request.getParkingLotId());
        responseData.setParkingSession(parkingSession);

        response.setData(responseData);
        response.setMessage(new Message(SUCCESS, CHECKOUT_SUCCESSFUL));

        return response;
    }

    @GetMapping("/parking-lot")
    public TypeRequest<List<ParkingSessionDTO>> currentlyParkedVehicleInParkingLot(@RequestParam BigInteger parkingLotId){
        TypeRequest<List<ParkingSessionDTO>> response = new TypeRequest<>();

        response.setData(parkingSessionService.getParkedVehiclesInParkingLot(parkingLotId));
        response.setMessage(new Message(SUCCESS, INQUIRE_PARKED_VEHICLE_SUCCESSFUL));

        return response;
    }

    @Data
    public static class ParkingSessionRequest{
        private String licensePlate;
        private BigInteger parkingLotId;
    }

    @Data
    public static class ParkingSessionResponse{
        private ParkingSessionDTO parkingSession;
    }
}
