package com.smartpark.vehicle;

import com.smartpark.DTO.Message;
import com.smartpark.DTO.TypeRequest;
import com.smartpark.DTO.VehicleDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.smartpark.constants.Constans.*;
import static java.util.Objects.isNull;

@RestController
@RequestMapping("/vehicle")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public TypeRequest<VehicleResponse> registerVehicle(@Valid @RequestBody VehicleRequest request){
        TypeRequest<VehicleResponse> response = new TypeRequest<>();
        VehicleResponse responseData = new VehicleResponse();

        VehicleDTO newVehicle = vehicleService.registerNewVehicle(request);

        if(isNull(newVehicle)){
            response.setMessage(new Message(FAILED, REGISTER_NEW_VEHICLE_FAILED));
        }

        responseData.setVehicle(newVehicle);

        response.setData(responseData);
        response.setMessage(new Message(SUCCESS, REGISTER_NEW_VEHICLE_SUCCESS));
        return response;
    }

    @Data
    public static class VehicleRequest {

        @NotBlank(message = "License plate is required.")
        @Pattern(
                regexp = "^[A-Za-z0-9-]+$",
                message = "License plate may only contain letters, numbers, and dashes."
        )
        private String licensePlate;
        @NotBlank(message = "type is required.")
        private VehicleType type;
        @NotBlank(message = "Owner name is required.")
        private String ownerName;
    }

    @Data
    public static class VehicleResponse {
        private VehicleDTO vehicle;
    }

}
