package com.example.countriesroomdb;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

@Entity(tableName = "CountryTable")
  public class Country {

    @PrimaryKey(autoGenerate = true)
    private  int id ;
    @NotNull
    private  String nameCountry ;

    @NotNull
    private  String capitalCountry ;


    @NotNull
    private  String description ;

    private  int ImgFlag ;

    private  int Edit ;
    private  int Delete ;


    public Country(String nameCountry, String capitalCountry, int ImgFlag) {
        this.nameCountry = nameCountry;
        this.capitalCountry = capitalCountry;
        this.ImgFlag = ImgFlag;
    }


    public Country(@NotNull String nameCountry, @NotNull String capitalCountry, @NotNull String description, int imgFlag) {
        this.nameCountry = nameCountry;
        this.capitalCountry = capitalCountry;
        this.description = description;
        ImgFlag = imgFlag;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNameCountry() {
        return nameCountry;
    }

    public void setNameCountry(String nameCountry) {
        this.nameCountry = nameCountry;
    }

    public String getCapitalCountry() {
        return capitalCountry;
    }

    public void setCapitalCountry(String capitalCountry) {
        this.capitalCountry = capitalCountry;
    }

    public int getImgFlag() {
        return ImgFlag;
    }

    public void setImgFlag(int ImgFlag) {
        this.ImgFlag = ImgFlag;
    }

    public @NotNull String getDescription() {
        return description;
    }

    public void setDescription(@NotNull String description) {
        this.description = description;
    }


    public int getEdit() {
        return Edit;
    }

    public void setEdit(int edit) {
        Edit = edit;
    }

    public int getDelete() {
        return Delete;
    }

    public void setDelete(int delete) {
        Delete = delete;
    }

    @Override
    public String toString() {
        return "Country{" +
                "id=" + id +
                ", nameCountry='" + nameCountry + '\'' +
                ", capitalCountry='" + capitalCountry + '\'' +
                ", description='" + description + '\'' +
                '}';
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Country country = (Country) o;

        return id == country.id &&
                 Objects.equals(nameCountry, country.nameCountry) &&
                Objects.equals(capitalCountry, country.capitalCountry) &&
                Objects.equals(description, country.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nameCountry, capitalCountry, description ); // ✅ int بينحسب عادي
    }
}
