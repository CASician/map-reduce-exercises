package it.polito.bigdata.hadoop;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class DateIncome implements org.apache.hadoop.io.Writable {
    
    private String date; 
    private float income; 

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


    // Main functions to be ok with Writable
    @Override
    public void readFields( DataInput in ) throws IOException {
        income = in.readFloat();
        date = in.readUTF();
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeFloat(income);
        out.writeUTF(date);
    }


    // Extra? Is this required? Best practice I guess? 
    public String toString(){
        String formattedString = new String("date: " + date + " income: " + income);
        return formattedString;
    }
}
