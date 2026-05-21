package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.FloatWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;


/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		LongWritable, // Input key type
		Text, // Input value type
		Text, // Output key type
		FloatWritable> {// Output value type


	protected void map(
			LongWritable key, // Input key type
			Text value, // Input value type
			Context context) throws IOException, InterruptedException {

		// Split each sentence in words. Use whitespace(s) as delimiter
		// (=a space, a tab, a line break, or a form feed)
		// The split method returns an array of strings
		// Check if sensor is above >50
		String[] fields = value.toString().split(",");
		String sensorId= fields[0];
		String pm10value = fields[2];

		float pm10 = Float.parseFloat(pm10value);

		context.write(new Text(sensorId), new FloatWritable(pm10));

	}

}
