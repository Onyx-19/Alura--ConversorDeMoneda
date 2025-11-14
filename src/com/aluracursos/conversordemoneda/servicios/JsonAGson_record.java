package com.aluracursos.conversordemoneda.servicios;

import java.util.Map;

public record JsonAGson(String base_code, String time_last_update_utc, Map<String, Double> conversion_rates) {
}
