package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

class SecMapperBigData extends Mapper<
    Text, // Input key type 
    LongWritable, // Input value type
    Text, // Output key type
    LongWritable> { // Output value type
    
    protected void map(
        Text key,
        LongWritable value, 
        Context context) throws IOException, InterruptedException {

    
        String[] date_raw = key.toString().split("-");
        String date = date_raw[0];

        context.write(new Text(date), value);
    }
}
