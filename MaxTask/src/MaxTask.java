import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

public class MaxTask {
    class extend RecursiveTask<Integer> {

        // create array start and end
        int[]arr;
        int start, end;

        //constructor - receive array and index positions
    public MaxTask(int[]arr, int start, int end){

        this.arr= arr;
        this.start = start;
        this.end = end;

        }

    // Main task - main method for fork/join

    protected Integer compute(){
        //if array is small (for small task condition - small value in array)
    if(end - start<=2){
        // assume first value is maximum value

        int max = arr[start];

        for(int i = start + 1; i<end; i++){

            // compare values
            if(arr[i]>max){

                // update maximum value
                max = arr[i];
            }
        }
        return max; // return the value of RecursiveTask
    }

        // split the array into 2 parts - this is to find the middle position
        int mid = (start + end)/2;

        // splitting into left and right tasks
        MaxTask left = new MaxTask(arr, start, mid);
        MaxTask right = new MaxTask(arr,start, end);

        // fork process - run left task using thread
        left.fork();

        // fork process - run right task using thread
        int rightMax = right.compute();

        // join result - thread will wait for left's task result
        int leftMax = left.join();

        // Return biggest value - it will compare both result and return the value
        }

    }
}
