package com.anji.weather.service;

import com.anji.weather.client.GeocodingClient;
import com.anji.weather.client.OpenWeatherClient;
import com.anji.weather.dto.WeatherRequest;
import com.anji.weather.dto.WeatherResponse;
import com.anji.weather.entity.PincodeLocation;
import com.anji.weather.entity.WeatherRecord;
import com.anji.weather.repository.PincodeLocationRepository;
import com.anji.weather.repository.WeatherRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class WeatherService {

    private final PincodeLocationRepository locationRepo;
    private final WeatherRecordRepository weatherRepo;
    private final GeocodingClient geocodingClient;
    private final OpenWeatherClient openWeatherClient;

    public WeatherService(PincodeLocationRepository locationRepo, WeatherRecordRepository weatherRepo,
                          GeocodingClient geocodingClient, OpenWeatherClient openWeatherClient) {
        this.locationRepo = locationRepo;
        this.weatherRepo = weatherRepo;
        this.geocodingClient = geocodingClient;
        this.openWeatherClient = openWeatherClient;
    }

    @Transactional
    public WeatherResponse getWeather(WeatherRequest request) {
        String pincode = request.getPincode();
        LocalDate day = request.getForDate();

        // 1) Check cached weather in DB
        Optional<WeatherRecord> cached = weatherRepo.findByPincodeAndForDate(pincode, day);
        if (cached.isPresent()) {
            WeatherRecord wr = cached.get();
            PincodeLocation loc = locationRepo.findById(pincode).orElse(null);
            double lat = (loc != null) ? loc.getLatitude() : 0.0;
            double lon = (loc != null) ? loc.getLongitude() : 0.0;
            return new WeatherResponse(pincode, lat, lon, day, wr.getTemperatureCelsius(), wr.getDescription(), "db");
        }

        // 2) Ensure we have pincode -> lat/lon
        PincodeLocation loc = locationRepo.findById(pincode).orElseGet(() -> {
            PincodeLocation resolved = geocodingClient.resolvePincode(pincode);
            return locationRepo.save(resolved);
        });

        // 3) Fetch current weather (Note: true historical requires paid OpenWeather endpoints)
        OpenWeatherClient.CurrentWeather ow = openWeatherClient.fetchCurrent(loc.getLatitude(), loc.getLongitude());
        Double tempC = (ow != null && ow.main != null) ? ow.main.temp : null;
        String desc = (ow != null && ow.weather != null && !ow.weather.isEmpty()) ? ow.weather.get(0).description : null;

        // 4) Save record with requested date for caching
        WeatherRecord saved = weatherRepo.save(new WeatherRecord(pincode, day, tempC, desc, (ow != null ? ow.toString() : null)));

        return new WeatherResponse(pincode, loc.getLatitude(), loc.getLongitude(), day, tempC, desc, "openweather");
    }
}
