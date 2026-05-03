package model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Student {

    // Getters and Setters
        private int id;
        private String name;
        private String email;

        public Student(int id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }
}
