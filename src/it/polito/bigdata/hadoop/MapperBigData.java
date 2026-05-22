package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import it.polito.bigdata.hadoop.DriverBigData.MY_COUNTERS;


/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		Text, // Input key type
		LongWritable, // Input value type
		NullWritable, // Output key type
		NullWritable> {// Output value type


	protected void map(
			Text key, // Input key type
			LongWritable value, // Input value type
			Context context) throws IOException, InterruptedException {

		context.getCounter(MY_COUNTERS.TOTAL_RECORDS).increment(1);
	}
	
}
