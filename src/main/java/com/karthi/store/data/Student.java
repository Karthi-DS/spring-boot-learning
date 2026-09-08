package com.karthi.store.data;

import lombok.*;

@Data
@ToString
@AllArgsConstructor
public class Student {
    private int id, marks;
    private String name;
}
