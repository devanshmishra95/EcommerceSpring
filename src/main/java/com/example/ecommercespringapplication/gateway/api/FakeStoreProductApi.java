package com.example.ecommercespringapplication.gateway.api;

import com.example.ecommercespringapplication.dto.FakeStoreCategoryResponseDTO;
import com.example.ecommercespringapplication.dto.FakeStoreProductResponseDTO;
import retrofit2.Call;
import retrofit2.http.GET;
import java.lang.*;
import retrofit2.http.Path;

import java.io.IOException;

public interface FakeStoreProductApi {

        @GET("product/{id}")//get is used for retrofit
        Call<FakeStoreProductResponseDTO> getFakeProduct(@Path("id") Long id) throws IOException;//this will return json structured by fakestory,Call ki help se ham call kar rhe h apne FakeStoreCategoryResponseDTO ko, or ye responsible h sending a request and take a response from web server
    }//retrofit annontaion deta h path


