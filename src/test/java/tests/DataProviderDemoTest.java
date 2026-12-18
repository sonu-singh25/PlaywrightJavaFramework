package tests;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

public class DataProviderDemoTest {

/*     @DataProvider(name="firstSetOfData")
   public Object[][] basicData(){

        //This is incorrect and should not be followed

        Object[][] data=new Object[][]{

                {
                    data[0][0] = "Ram",
                    data[0][1] ="Ravi",
                    data[0][2] = "Krishna"

                },
                {
                        data[1][0] = "Singh",
                        data[1][1] ="Kumar",
                        data[1][2] = "Shukla"

                },
                {
                        data[2][0] = "1406144",
                        data[2][1] ="1406145",
                        data[2][2] = "1406146"

                },
                {
                        data[3][0] = "1",
                        data[3][1] ="2",
                        data[3][2] = "3"

                }
        };
        return data;
    }
}*/
   /* @DataProvider(name="firstSetOfData")
    public Object[][] basicData() {
        return new Object[][]{
                {"Ram", "Ravi", "Krishna"},
                {"Singh", "Kumar", "Shukla"},
                {"1406144", "1406145", "1406146"},
                {"1", "2", "3"}
        };
    }*/

    /*@Test(dataProvider = "firstSetOfData")
    public void printData (String a, String b, String c){
            System.out.println("1." + a + "\t2." + b + "\t3." + c+"\n");
        }*/

    @DataProvider(name="HashMapBasedDataProvider")
    public Object[][] hashData() {
        HashMap<String, String> map1 = new HashMap<String, String>();
        HashMap<String, String> map2 = new HashMap<String, String>();
        HashMap<String, String> map3 = new HashMap<String, String>();
        map1.put("email","sonu.aryan25@gmail.com");
        map1.put("password","Abcd1234#");
        map2.put("email","sonu.aryan25_2@gmail.com");
        map2.put("password","Abcd1234#_2");
        map3.put("email","sonu.aryan25_3@gmail.com");
        map3.put("password","Abcd1234#_3");
        return new Object [][]{ {map1}, {map2}, {map3}};
    }

    @Test(dataProvider = "HashMapBasedDataProvider")
    public void hashMapData (HashMap<String,String> user){
        System.out.println(user.get("email"));
        System.out.println(user.get("password"));
    }
    @Test(dataProvider = "jsonData")
    public void jsonData (HashMap<String,String> user){
            System.out.println(user.get("email"));
            System.out.println(user.get("password"));
        }

@DataProvider(name = "jsonData")
public Object[][] jsonData() throws IOException {
    String jsonContent = new String(Files.readAllBytes(

            Paths.get(System.getProperty("user.dir") + "/src/test/resources/testData_TC1.json")));

    Type type = new TypeToken<List<HashMap<String, String>>>() {}.getType();
    List<HashMap<String, String>> list = new Gson().fromJson(jsonContent, type);

    Object[][] table = new Object[list.size()][1];
    for (int i = 0; i < list.size(); i++) {
        table[i][0] = list.get(i);
    }
    return table;
    }
}
