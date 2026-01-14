package in.guvi.chatting.services;

import lombok.Data;

@Data
public class User {
    private Integer id;
    private String name;
    private String email;
    private String mobile;
    private String address;
}
