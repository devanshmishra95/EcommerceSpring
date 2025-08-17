package com.example.ecommercespringapplication.gateway.api;

import com.example.ecommercespringapplication.dto.FakeStoreCategoryResponseDTO;
import org.springframework.stereotype.Component;
import retrofit2.http.GET;
import retrofit2.Call;

import java.io.IOException;
@Component//we used component but not tell the concrete classes,leken jab hum isse configure karlenge to component likhne ki jarurat nahi h kyoki automatical object creat ho jayega
public interface FakeStoreCategoryApi {
    @GET("product/category")//get is used for retrofit
   Call<FakeStoreCategoryResponseDTO> getAllFakeCategories() throws IOException;//this will return json structured by fakestory,Call ki help se ham call kar rhe h apne FakeStoreCategoryResponseDTO ko, or ye responsible h sending a request and take a response from web server
}
