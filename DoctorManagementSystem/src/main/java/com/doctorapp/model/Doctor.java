package com.doctorapp.model;

public class Doctor {
    private int id, experience;
    private String name, specialization, qualification, availability;
    private double consultationFee;

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public int getExperience(){return experience;} public void setExperience(int experience){this.experience=experience;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getSpecialization(){return specialization;} public void setSpecialization(String specialization){this.specialization=specialization;}
    public String getQualification(){return qualification;} public void setQualification(String qualification){this.qualification=qualification;}
    public String getAvailability(){return availability;} public void setAvailability(String availability){this.availability=availability;}
    public double getConsultationFee(){return consultationFee;} public void setConsultationFee(double consultationFee){this.consultationFee=consultationFee;}
}
