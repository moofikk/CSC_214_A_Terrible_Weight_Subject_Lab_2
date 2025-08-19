package org.example;

public class Converter {
  private double ouncesInAPound = 16;
  private String lbString;
  
  public Converter() {}

  public String toPounds(double ounces) {
    double decimalPounds = ounces / ouncesInAPound;
    String formattedValue = String.format("%.4f", decimalPounds);
    if (decimalPounds == 1) {
      lbString = " lb";
    }
    else {
      lbString = " lbs";
    }
    return formattedValue + lbString;
    }

  public String toPoundsAndOunces(int ounces) {
    int pounds = ounces / (int) ouncesInAPound;
    int remaindounce = ounces % (int) ouncesInAPound;
    
    if (pounds > 1 || pounds == 0) {
      lbString = " lbs ";
    }
    else {
      lbString = " lb ";
    }

    return pounds + lbString + remaindounce + " oz"; 
    }
}
