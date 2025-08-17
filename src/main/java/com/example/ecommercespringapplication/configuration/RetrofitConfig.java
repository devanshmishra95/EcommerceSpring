package com.example.ecommercespringapplication.configuration;

import com.example.ecommercespringapplication.gateway.api.FakeStoreCategoryApi;
import com.example.ecommercespringapplication.gateway.api.FakeStoreProductApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Configuration
public class RetrofitConfig {
    //here we creat a object of fakestorecategory api
    @Bean//annottaion with bean says that whereever or whenever you need a retrofit object call this method
    public Retrofit retrofit(){
        return new Retrofit.Builder()//
                .baseUrl("https://fakestoreapi.in/api/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

    }
    @Bean
    public FakeStoreCategoryApi fakeStoreCategoryApi(Retrofit retrofit) {//return type should we same as interface name
        return retrofit.create(FakeStoreCategoryApi.class);//this line give power to creat a object to retrofit


    }
    @Bean
    public FakeStoreProductApi fakeStoreProductApi(Retrofit retrofit) {
        return retrofit.create(FakeStoreProductApi.class);
    }

}
