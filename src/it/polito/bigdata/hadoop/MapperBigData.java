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
		DateIncome2> {// Output value type


	DateIncome2 top;

	protected void setup(Context context) {
		top = new DateIncome2();
		top.setDate(null);
		top.setIncome(Float.MIN_VALUE);
		top.setDateSecond(null);
		top.setIncomeSecond(Float.MIN_VALUE);
	}

	protected void map(
			Text key, // Input key type
			FloatWritable value, // Input value type
			Context context) throws IOException, InterruptedException {

		String date = new String(key.toString());

		float dailyIncome = Float.parseFloat(value.toString());

		if ( dailyIncome > top.getIncome() || 
			(dailyIncome == top.getIncome() && date.compareTo(top.getDate()) < 0 )) {
				// If the value is higher than the first one
				// put the old first in the second. 
				top.setDateSecond(top.getDate());
				top.setIncomeSecond(top.getIncome());

				top.setDate(date);
				top.setIncome(dailyIncome);
			} else if ( dailyIncome > top.getIncomeSecond() || 
						(dailyIncome == top.getIncomeSecond() && date.compareTo(top.getDateSecond()) < 0)) { 
				// If it's higher than the second but lower than first.
				// Put the new value in the second
				top.setDateSecond(date);
				top.setIncomeSecond(dailyIncome);
			}
		}
	
	protected void cleanup(Context context) throws IOException, InterruptedException {
		// Write on context the final result of the k. 
		context.write(NullWritable.get(), top);
	}
}
