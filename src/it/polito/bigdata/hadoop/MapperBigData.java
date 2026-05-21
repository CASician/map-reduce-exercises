package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;


/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		Text, // Input key type
		Text, // Input value type
		Text, // Output key type
		IntWritable> {// Output value type

	private static Double PM10Threshold = new Double(50);

	protected void map(
			Text key, // Input key type
			Text value, // Input value type
			Context context) throws IOException, InterruptedException {

		// Split each sentence in words. Use whitespace(s) as delimiter
		// (=a space, a tab, a line break, or a form feed)
		// The split method returns an array of strings
		// Check if sensor is above >50
		String[] line = key.toString().split(",");
		String sensor = line[0];

		Double pm10value = new Double(value.toString());

		if (pm10value.compareTo(PM10Threshold) > 0 ) {
			context.write(new Text(sensor), new IntWritable(1));
		}

	}

}
