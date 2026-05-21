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
		Text> { // Output value type

	@Override

	protected void reduce(Text key, // Input key type
			Iterable<LongWritable> values, // Input value type
			Context context) throws IOException, InterruptedException {

		String sentences = new String();
		for (LongWritable sid : values){
			if (sentences.length() == 0)
				sentences.concat(sid.toString());
			else {
				sentences.concat(", " + sid.toString());
			}
		}

		context.write(new Text(key), new Text(sentences));
	}
}
