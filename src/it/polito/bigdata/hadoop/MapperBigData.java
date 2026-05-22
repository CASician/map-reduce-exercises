package it.polito.bigdata.hadoop;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map.Entry;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;


/**
 * Basic MapReduce Project - Mapper
 */
class MapperBigData extends Mapper<
		Text, // Input key type
		LongWritable, // Input value type
		Text, // Output key type
		IntWritable> {// Output value type

	HashMap<String, Integer> wordsCount;
	
	protected void setup(Context context){
		wordsCount = new HashMap<String, Integer>();
	}

	protected void map(
			Text key, // Input key type
			LongWritable value, // Input value type
			Context context) throws IOException, InterruptedException {

			Integer currentFreq = new Integer(0);

			String[] words = value.toString().split("\\s+");

			for ( String word : words ) {
				String cleanedWord = word.toLowerCase();

				currentFreq = wordsCount.get(cleanedWord);
				if ( currentFreq == null ) {
					wordsCount.put(new String(cleanedWord), new Integer(1));
				} else {
					currentFreq = currentFreq + 1 ;
					wordsCount.put(new String(cleanedWord), new Integer(currentFreq));
				}
			}
	}

	protected void cleanup(Context context) throws IOException, InterruptedException {
		for ( Entry<String, Integer> pair : wordsCount.entrySet() ) {
			context.write(new Text(pair.getKey()), new IntWritable(pair.getValue()));
		}
	}
}
