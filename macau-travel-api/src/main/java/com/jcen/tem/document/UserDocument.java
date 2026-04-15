package com.jcen.tem.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "users")
public class UserDocument {

    @Id
    private String id;

    @Indexed(unique = true)
    private String username;

    private String password;

    private String nickname;

    private String avatar;

    private String email;

    private String phone;

    private String role;

    private List<String> interestCategories;

    private List<String> interestTags;

    private String budgetPreference;

    private Date createTime;

    private Date updateTime;
}
