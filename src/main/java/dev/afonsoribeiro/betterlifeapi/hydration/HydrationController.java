package dev.afonsoribeiro.betterlifeapi.hydration;

import dev.afonsoribeiro.betterlifeapi.user.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/hydration")
public class HydrationController {

    private final HydrationService hydrationService;
    private final UserService userService;

    @GetMapping
    public List<WaterLog> getAllWaterLogs(@AuthenticationPrincipal Jwt jwt) {
        UUID userId = userService.getOrCreateUserId(jwt);
        return hydrationService.findAllByUserId(userId);
    }

    @GetMapping("/today")
    public DailyHidrationResponse getTodaySummary(@AuthenticationPrincipal Jwt jwt){
        UUID userId = userService.getOrCreateUserId(jwt);
        return hydrationService.getTodaySummary(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WaterLog create(@Valid @RequestBody LogWaterRequest request, @AuthenticationPrincipal Jwt jwt) {
        UUID userId = userService.getOrCreateUserId(jwt);
        return hydrationService.create(request, userId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id,  @AuthenticationPrincipal Jwt jwt) {
        UUID userId = userService.getOrCreateUserId(jwt);
        hydrationService.delete(id, userId);
    }


    public HydrationController(HydrationService hydrationService, UserService userService) {
        this.hydrationService = hydrationService;
        this.userService = userService;
    }
}
