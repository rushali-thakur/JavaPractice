import java.util.HashMap;
import java.util.Map;

public class ResponseTest {
    public static void main(String[] args){
        Map<String,Object> response = new HashMap<>();
        response.put("status","success");
        response.put("code",200);
        if(response.get("code").equals(200)){
            System.out.println("it is passed");
        }

    }
}
