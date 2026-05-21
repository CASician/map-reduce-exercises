package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.FloatWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Basic MapReduce Project - Reducer
 */
class ReducerBigData extends Reducer<Text, // Input key type
		FloatWritable, // Input value type
		Text, // Output key type
		Text> { // Output value type

	@Override

	protected void reduce(Text key, // Input key type
			Iterable<FloatWritable> values, // Input value type
			Context context) throws IOException, InterruptedException {


		Float min = new Float(null);
		Float max = new Float(null);
		
		for (FloatWritable value : values) {
			Float current = value.get();

			if(min == null && max == null) {
				min = current;
				max = current;
			} else {
        		if (current < min) min = current;
        		if (current > max) max = current;
    		}

		}

		String result = "max = " + max + ", min = " + min;

		context.write(new Text(key), new Text(result));
	}
}
