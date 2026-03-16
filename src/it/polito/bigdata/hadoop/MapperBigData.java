package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
// import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import it.polito.bigdata.hadoop.DriverBigData.COUNTERS;

/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<LongWritable, // Input key type
		Text, // Input value type
		Text, // Output key type
		IntWritable> {// Output value type

	protected void setup(){
		// get the counters here and then increment it in the map function. 
	}

	protected void map(LongWritable key, // Input key type
			Text value, // Input value type
			Context context) throws IOException, InterruptedException {

		// Split each sentence in words. Use whitespace(s) as delimiter
		// (=a space, a tab, a line break, or a form feed)
		// The split method returns an array of strings
		String[] words = value.toString().split("\\s+");
		Integer[] daily_income = (Integer[]) value.toString().split("\\t");

		// Iterate over the set of words
		for (String word : words) {
			// Transform word case
			String cleanedWord = word.toLowerCase();
			

			// emit the word starting with ho
			if (cleanedWord.startsWith("ho")){ 
				context.getCounter(COUNTERS.SELECTED_WORDS).increment(1);
				context.write(new Text(cleanedWord), new IntWritable(1) ); 
			} else {
				context.getCounter(COUNTERS.DISCARDED_WORDS).increment(1);
			}
		}
	}

	protected void cleanup(){
		// print the counters? Should I do it here. No. Do it in the driver. 
	}
}
