package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
public class Service {
    @Id
    public int id;
    public String name;

    @Temporal(TemporalType.DATE)
    public Date date;

    public String status;
}
