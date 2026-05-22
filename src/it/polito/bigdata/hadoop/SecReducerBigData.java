package it.polito.bigdata.hadoop;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.io.Text;

class SecReducerBigData extends Reducer<
    Text,
    LongWritable,
    Text,
    LongWritable> {
        @Override

        protected void reduce(
         Text key,
         Iterable<LongWritable> values, 
         Context context
        ) throws IOException, InterruptedException {
         
            int count_months = 0;
            Long yearly_sum = new Long(0);

            for (LongWritable value: values) {
                yearly_sum = yearly_sum + value.get();
                count_months++;
            }

            context.write(key, new LongWritable((long) yearly_sum / count_months));
        }
}
