package com.Backend.Net4Molly.models.Json;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostBody {
    public String content;
    public Long client_id;
    public String label;
    public String type;
}
