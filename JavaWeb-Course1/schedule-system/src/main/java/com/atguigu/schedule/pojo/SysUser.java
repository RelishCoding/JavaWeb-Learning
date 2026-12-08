package com.atguigu.schedule.pojo;

import lombok.*;

import java.io.Serializable;

@AllArgsConstructor // 添加了全参构造
@NoArgsConstructor // 添加了无参构造
//@Getter
//@Setter
//@EqualsAndHashCode
//@ToString
@Data // 添加了getter、setter、equals、hashcode、toString
public class SysUser implements Serializable {
    private Integer uid;
    private String username;
    private String userPwd;
}
