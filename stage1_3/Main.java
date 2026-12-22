/*
1. BufferedReader
BufferedReader is used to read text files efficiently, especially when reading line by line.
BufferedReader br = new BufferedReader(
    new FileReader("app.log")
);
Read one line:
String line = br.readLine();
It returns null when there are no more lines.

2. try-with-resources
When we open a file, we should close it after reading.
Java provides try-with-resources:
try (BufferedReader br = new BufferedReader(
        new FileReader("app.log"))) {

    // Read file

}
Java automatically closes the file, even if an exception occurs.

3. Instant (Java Time API)
Instant represents a specific moment in time.
Instant time = Instant.parse("2026-12-19T10:15:30Z");
It is useful for parsing timestamps from log files.


Parsing means converting raw data (usually a string) into a structured format 
so that a program can understand and work with it.
Example from our Log File Parser
Suppose we have this raw log line:

2026-12-19T10:15:30Z ERROR /api/orders Order creation failed

Parsing means extracting individual pieces of information from this line.
Timestamp
2026-12-19T10:15:30Z

Log level
ERROR

Endpoint
/api/orders

Message
Order creation failed

4. HashMap
We'll use HashMap to count how many errors occur for each endpoint.
HashMap<String, Integer> errors = new HashMap<>();
errors.put("/api/users", 5);
errors.put("/api/orders", 3);
We can also use:
errors.merge("/api/users", 1, Integer::sum);
This increments the existing count by one, or initializes it to one if the endpoint isn't present.


5. PriorityQueue
A PriorityQueue is a queue that processes elements according to their priority.
We'll use it to find the top three endpoints with the highest error counts.
In Java, PriorityQueue creates a Min Heap by default.
PriorityQueue<Integer> pq =
    new PriorityQueue<>(Collections.reverseOrder());
for max pq

PriorityQueue<Map.Entry<String, Integer>> pq =
    new PriorityQueue<>(
        (a, b) -> a.getValue() - b.getValue()
    );

This creates a Min Heap based on error count.
- Smaller error count → Higher priority.
- Larger error count → Lower priority.

Map.Entry<K, V> in Java represents one key-value pair inside a Map.



2. Sample log file
First, create a file named app.log in your project folder.

2026-12-19T10:15:30Z INFO /api/users User fetched successfully
2026-12-19T10:16:30Z ERROR /api/orders Order creation failed
2026-12-19T10:17:30Z ERROR /api/users User not found
2026-12-19T10:18:30Z WARN /api/payment Payment taking longer
2026-12-19T10:19:30Z ERROR /api/orders Database connection failed
2026-12-19T10:20:30Z ERROR /api/orders Invalid order request
2026-12-19T10:21:30Z ERROR /api/users Authentication failed
2026-12-19T10:22:30Z ERROR /api/payment Payment failed
2026-12-19T10:23:30Z ERROR /api/orders Timeout occurred



Each log line contains:
Part	Example
Timestamp	2026-12-19T10:15:30Z
Log level	ERROR
Endpoint	/api/orders
Message	Order creation failed\




*/

package stage1_3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class LogParser {
    // store error for each endpoint
    private HashMap<String, Integer> errorcounts = new HashMap<>();

    // read from the fil
    public void parseLogFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {
                // split line into 4 parts
                // \\s → Match any whitespace character (space, tab, newline).
                // + → Match one or more occurrences.

                String Parts[] = line.split("\\s+", 4);
                if (Parts.length < 4) {
                    continue;
                }

                // Extract timestamp, level and endpoint
                String timestamp = Parts[0];
                String level = Parts[1];
                String endpoint = Parts[2];

                try {
                    // parse Time stamp
                    Instant time = Instant.parse(timestamp);

                    // == compares object references (whether they refer to the same object).
                    // .equals() compares the actual String content.

                    if (level.equals("ERROR")) {
                        errorcounts.merge(endpoint, 1, Integer::sum);

                    }

                    System.out.println(
                            "Time: " + time +
                                    " | Level: " + level +
                                    " | Endpoint: " + endpoint);

                } catch (Exception e) {
                    System.out.println("Invalid log Entry" + line);
                }

            }

        } catch (IOException e) {
            System.out.println("File reading error" + e.getMessage());
        }
    }

    // finding top 3 error logs
    public void showTopFailingEndpoints() {
        // min Heap based on error count
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

        for (Map.Entry<String, Integer> entry : errorcounts.entrySet()) {

            pq.offer(entry);

            if (pq.size() > 3) {
                pq.poll();
            }
        }
        List<Map.Entry<String, Integer>> result =
            new ArrayList<>();
        

        while(!pq.isEmpty()){
            result.add(pq.poll());
        }

        //display highest count first
        Collections.reverse(result);

        System.out.println("\n Top failing pointa");

        for(Map.Entry<String,Integer> entry:result){
                System.out.println(
                entry.getKey() +
                " -> " +
                entry.getValue() +
                " errors"
            );
        }




    }

}

public class Main {
    public static void main(String[] args) {
        LogParser parser  = new LogParser();
        parser.parseLogFile("stage1_3\\app.log");
        parser.showTopFailingEndpoints();

    }
}

/*
1. Why for-each?
Because we want to visit every entry in the HashMap exactly once.

errorCounts.entrySet() provides all the entries, and the for-each loop automatically iterates over them.
2. Can we use while?
Yes! We can use a while loop with an Iterator.
Iterator<Map.Entry<String, Integer>> iterator =
    errorCounts.entrySet().iterator();

while (iterator.hasNext()) {

    Map.Entry<String, Integer> entry = iterator.next();

    pq.offer(entry);

    if (pq.size() > 3) {
        pq.poll();
    }
}


1. Suppose your log file contains 1 million lines.
Approach 1: Reading the entire file

Imagine loading all 1 million lines into memory first.
List<String> lines = Files.readAllLines(
    Path.of("app.log")
);

Here:
- All lines are loaded into a List.
- The entire file content occupies memory.
- Then we process the lines.

Entire file approach
Higher memory usage
1,000,000 lines
All loaded into RAM together

Line-by-line approach
Lower memory usage
Line 1 → Process → Discard
Line 2 → Process → Discard
Line 3 → Process → Discard
Only the current line needs to be held for processing.

This is why BufferedReader is useful when processing large log files.

*/
