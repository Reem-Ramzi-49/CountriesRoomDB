package com.example.countriesroomdb;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "CountryTable")
  public class Country {

    @PrimaryKey(autoGenerate = true)
    private  int id ;
    @NotNull
    private  String nameCountry ;

    @NotNull
    private  String capitalCountry ;

    private  int ImgFlag ;


    private  int Edit ;
    private  int Delete ;


    public Country(String nameCountry, String capitalCountry, int ImgFlag) {
        this.nameCountry = nameCountry;
        this.capitalCountry = capitalCountry;
        this.ImgFlag = ImgFlag;
    }


    public Country(String nameCountry, String capitalCountry, int imgFlag, int edit, int delete) {
        this.nameCountry = nameCountry;
        this.capitalCountry = capitalCountry;
        ImgFlag = imgFlag;
        Edit = edit;
        Delete = delete;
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
}
