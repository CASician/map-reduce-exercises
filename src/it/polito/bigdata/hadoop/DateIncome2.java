package it.polito.bigdata.hadoop;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class DateIncome2 implements org.apache.hadoop.io.Writable {
    
    private String date; 
    private float income; 
    private String date_second; 
    private float income_second; 

    // GETTER AND SETTERS for all the attributes
    public String getDate() {
        return date;
    }

    public float getIncome() {
        return income;
    }

    public void setDate(String dateValue){
        date = dateValue;
    }

    public void setIncome(float incomeValue){
        income = incomeValue;
    }

    public String getDateSecond() {
        return date_second;
    }

    public float getIncomeSecond() {
        return income_second;
    }

    public void setDateSecond(String dateValue){
        date_second = dateValue;
    }

    public void setIncomeSecond(float incomeValue){
        income_second = incomeValue;
    }

    // Main functions to be ok with Writable
    @Override
    public void readFields( DataInput in ) throws IOException {
        income = in.readFloat();
        date = in.readUTF();
        income_second = in.readFloat();
        date_second = in.readUTF();
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeFloat(income);
        out.writeUTF(date);
        out.writeFloat(income_second);
        out.writeUTF(date_second);
    }


    // Extra? Is this required? Best practice I guess? 
    public String toString(){
        String formattedString = new String(
            "date: " + date + " income: " + income +
            "date_second: " + date_second + " income_second: " + income_second
        );
        return formattedString;
    }
}
