package com.photo.truefilmsproject.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record ReorderEventsRequest(
        @NotEmpty List<Long> eventIds
) {}