package MyProject;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class IpCount {
    public static void main(String[] args) {
        List<String> input = Arrays.asList("192.168.0.1", "10.0.0.1", "192.168.0.1");
        
        Map<String, Long> countMap = input.stream()
            .collect(Collectors.groupingBy(
                ip -> ip,
                //    Function.identity(),
                Collectors.counting()
            ));
        
        countMap.forEach((ip, count) -> 
            System.out.println(ip + ": " + count));
    }
}
