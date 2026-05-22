package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.FloatWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;



/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		Text, // Input key type
		Text, // Input value type
		NullWritable, // Output key type
		DateIncome> {// Output value type


	DateIncome top1;

	protected void setup(Context context) {
		top1 = new DateIncome();
		top1.setDate(null);
		top1.setIncome(Float.MIN_VALUE);
	}

	protected void map(
			Text key, // Input key type
			FloatWritable value, // Input value type
			Context context) throws IOException, InterruptedException {

		String date = new String(key.toString());

		float dailyIncome = Float.parseFloat(value.toString());

		if ( dailyIncome > top1.getIncome() || 
			(dailyIncome == top1.getIncome() && date.compareTo(top1.getDate()) < 0 )) {
				top1 = new DateIncome();
				top1.setDate(date);
				top1.setIncome(dailyIncome);
			}
		}
	
	protected void cleanup(Context context) throws IOException, InterruptedException {
		// Write on context the final result of the k. 
		context.write(NullWritable.get(), top1);
	}
}
