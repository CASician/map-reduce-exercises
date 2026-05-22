package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.FloatWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;



/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		Text, // Input key type
		Text, // Input value type
		Text, // Output key type
		FloatWritable> {// Output value type

	Float threshold;

	protected void setup(Context context) {
		threshold = Float.parseFloat(context.getConfiguration().get("threshold"));
	}

	protected void map(
			Text key, // Input key type
			FloatWritable value, // Input value type
			Context context) throws IOException, InterruptedException {

		Float measure = value.get();

		if ( measure < threshold ) {
			context.write(key, value);
		}
		
		}
	
}
