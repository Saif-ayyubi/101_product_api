package in.ashokit.response;

import lombok.Data;

@Data
public class ApiResponse<T> { //want to send standard response structure

    private Integer status;
    private String message;
    private T data;//data that you want to send (every method can produce different types of data
}
