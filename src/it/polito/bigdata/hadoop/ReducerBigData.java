package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Reducer
 */
class ReducerBigData extends Reducer<NullWritable, // Input key type
		DateIncome2, // Input value type
		Text, // Output key type
		FloatWritable> { // Output value type

	// The reduce method is called only once in this approach
	// All the key-value pairs emitted by the mappers have the
	// same key (NullWritable.get())
	@Override
	protected void reduce(NullWritable key, // Input key type
			Iterable<DateIncome2> values, // Input value type
			Context context) throws IOException, InterruptedException {

		String date;
		float dailyIncome;

		DateIncome2 globalTop1 = new DateIncome2();
		globalTop1.setIncome(Float.MIN_VALUE);
		globalTop1.setDate(null);
		globalTop1.setIncomeSecond(Float.MIN_VALUE);
		globalTop1.setDateSecond(null);

		// Iterate over the set of values and select the globalTop1.1 income and
		// the related date
		for (DateIncome2 value : values) {

			date = value.getDate();
			dailyIncome = value.getIncome();

			if ( dailyIncome > globalTop1.getIncome() ||
			    (dailyIncome == globalTop1.getIncome() && date.compareTo(globalTop1.getDate()) < 0)) {
				// The current line is the current globalTop1.1 income value. Store
				// date and income in globalTop1
				globalTop1.setDateSecond(globalTop1.getDate());
				globalTop1.setIncomeSecond(globalTop1.getIncome());

				globalTop1.setDate(date);
				globalTop1.setIncome(dailyIncome);
			} else if ( dailyIncome > globalTop1.getIncomeSecond() || 
						(dailyIncome == globalTop1.getIncomeSecond() && date.compareTo(globalTop1.getDateSecond()) < 0)) { 
				// If it's higher than the second but lower than first.
				// Put the new value in the second
				globalTop1.setDateSecond(date);
				globalTop1.setIncomeSecond(dailyIncome);
			}

		}

		// Emit pair (date, income) associated with globalTop1.1 income
		context.write(new Text(globalTop1.getDate()), new FloatWritable(globalTop1.getIncome()));
		context.write(new Text(globalTop1.getDateSecond()), new FloatWritable(globalTop1.getIncomeSecond()));
	}
}
