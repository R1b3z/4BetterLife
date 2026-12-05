package dev.afonsoribeiro.betterlifeapi.hydration;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/hydration")
public class HydrationController {

    private final HydrationService hydrationService;
    UUID tempUserId = UUID.fromString("00000000-0000-0000-0000-000000000001");

    @GetMapping
    public List<WaterLog> getAllWaterLogs() {
        return hydrationService.findAll();
    }

    @GetMapping("/today")
    public DailyHidrationResponse getTodaySummary(){
        return hydrationService.getTodaySummary(tempUserId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WaterLog create(@Valid @RequestBody LogWaterRequest request) {

        return hydrationService.create(request, tempUserId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        hydrationService.delete(id, tempUserId);
    }


    public HydrationController(HydrationService hydrationService) {
        this.hydrationService = hydrationService;
    }
}
