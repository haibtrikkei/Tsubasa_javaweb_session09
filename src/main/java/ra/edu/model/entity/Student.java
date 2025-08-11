package ra.edu.model.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Student {
    @NotNull(message = "id is empty!")
    private Integer id;
    @NotBlank(message = "name is empty!")
    private String name;
    @NotBlank(message = "class name is empty!")
    private String className;

    public Student() {
    }

    public Student(Integer id, String name, String className) {
        this.id = id;
        this.name = name;
        this.className = className;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}
