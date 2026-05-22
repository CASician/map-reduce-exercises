package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Basic MapReduce Project - Reducer
 */
class ReducerBigData extends Reducer<Text, // Input key type
		LongWritable, // Input value type
		Text, // Output key type
		LongWritable> { // Output value type

	@Override

	protected void reduce(Text key, // Input key type
			Iterable<LongWritable> values, // Input value type
			Context context) throws IOException, InterruptedException {


		Long monthly_sum = new Long(0);
		for ( LongWritable value : values ) {
			monthly_sum = monthly_sum + value.get();
		}
		context.write(new Text(key), new LongWritable(monthly_sum));
	}
}
