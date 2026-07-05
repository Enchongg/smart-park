package com.smartpark.DTO;

import lombok.Data;

@Data
public class TypeRequest<T>{

    public T data;

    public Message message;

}
