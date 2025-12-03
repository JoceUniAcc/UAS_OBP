package com.example.demospringboot.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.InheritanceType;
 
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Person implements Login {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull
    @Size(min = 3, max = 100)
    private String nama;

    @NotNull
    @Size(min = 8, max = 100)
    private String password;

    @NotNull
    @Size(min = 6, max = 6)
    private String pin;

    @NotNull
    @Size(min = 10, max = 13)
    private String noHP;

    @Override
    public boolean login(Integer id, String nama, String password) {
        if (id == null || nama == null || password == null) {
            return false;
        }

        if (this.nama == null || this.password == null) {
            return false;
        }

        boolean samaId = (this.id == id.intValue());

        boolean samaNama = this.nama.equalsIgnoreCase(nama);
        boolean samaPassword = this.password.equals(password);

        return samaId && samaNama && samaPassword;
    }

    //constructor
    public Person() {}

    public Person(String nama, String password, String pin, String noHP) {
        this.nama = nama;
        this.password = password;
        this.pin = pin;
        this.noHP = noHP;
    }

    //Setter dan Getter
    public void setId(int id) {
    this.id = id;
    }
    public int getId() {
    return id;
    }
   
    public void setNama(String nama) {
    this.nama = nama;
    }

    public String getNama() {
    return nama;
    }
    public void setPassword(String password) {
    this.password = password;
    }

    public String getPassword() {
    return password;
    }
    public void setPin(String pin) {
    this.pin = pin;
    }

    public String getPin() {
    return pin;
    }

    public void setNoHP(String noHP) {
    this.noHP = noHP;
    }

    public String getNoHP() {
    return noHP;
    }
}
