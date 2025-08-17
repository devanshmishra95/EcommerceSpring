package com.example.ecommercespringapplication.gateway;

import com.example.ecommercespringapplication.dto.CategoryDTO;

import java.io.IOException;

import java.util.List;

public interface ICategoryGateway {//NOW there is a concrete implementation of categorygateway which return category dto
  List<CategoryDTO> getAllCategories() throws IOException;
}
