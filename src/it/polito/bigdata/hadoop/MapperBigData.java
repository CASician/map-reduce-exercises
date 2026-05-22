package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;


/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		Text, // Input key type
		LongWritable, // Input value type
		Text, // Output key type
		LongWritable> {// Output value type


	protected void map(
			Text key, // Input key type
			LongWritable value, // Input value type
			Context context) throws IOException, InterruptedException {

		String[] date_rawStrings = key.toString().split("-");
		String date = date_rawStrings[0] + "-" + date_rawStrings[1];
		
		// Return only the year-month and the value that the reducer will sum. 
		context.write(new Text(date), value);
	}

}
