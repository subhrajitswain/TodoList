package co.in.beyondlabstest;

import javax.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Date;

@Data
@Entity
@RequiredArgsConstructor
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;
    private String userId;
    private String title;
    private String description;
    private String status;
    private Date createdAt;
    private Date updatedAt;

}
