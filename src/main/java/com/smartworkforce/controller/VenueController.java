package com.smartworkforce.controller;

import com.smartworkforce.dto.VenueRequest;
import com.smartworkforce.dto.VenueResponse;
import com.smartworkforce.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(name = "Заклади", description = "Керування закладами")
@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {

    private static final String PROBLEM = "application/problem+json";

    private final VenueService service;

    @Operation(summary = "Список закладів, відсортований за назвою")
    @GetMapping
    public List<VenueResponse> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Отримати заклад за id")
    @ApiResponse(responseCode = "200", description = "Знайдено")
    @ApiResponse(responseCode = "404", description = "Заклад не знайдено", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @GetMapping("/{id}")
    public VenueResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Створити заклад")
    @ApiResponse(responseCode = "201", description = "Створено")
    @ApiResponse(responseCode = "400", description = "Некоректні дані", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "409", description = "Назва вже зайнята", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping
    public ResponseEntity<VenueResponse> create(@Valid @RequestBody VenueRequest request) {
        VenueResponse created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .build(created.id());
        return ResponseEntity.created(location).body(created);
    }

    @Operation(summary = "Замінити дані закладу")
    @ApiResponse(responseCode = "200", description = "Оновлено")
    @ApiResponse(responseCode = "400", description = "Некоректні дані", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Заклад не знайдено", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "409", description = "Назва вже зайнята", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @PutMapping("/{id}")
    public VenueResponse update(@PathVariable Long id, @Valid @RequestBody VenueRequest request) {
        return service.update(id, request);
    }

    @Operation(summary = "Видалити заклад")
    @ApiResponse(responseCode = "204", description = "Видалено")
    @ApiResponse(responseCode = "404", description = "Заклад не знайдено", content = @Content(
            mediaType = PROBLEM, schema = @Schema(implementation = ProblemDetail.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
