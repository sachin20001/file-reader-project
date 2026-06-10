package tests;

import org.testng.annotations.*;
import utils.ExcelReader;
import utils.PropReader;

public class ExcelReaderTest {
    private ExcelReader excelReader;


    @BeforeTest @Parameters({"browser","reporter"})
    public void setUpTest(String browser,String reporter){
        System.out.println(browser+" "+reporter);

    }


    @BeforeClass
    public void setupClass(){
        excelReader=new ExcelReader("src/test/resources/logindata.xlsx");
    }

    @AfterClass
    public void tearClass(){
        excelReader.closeWorkbook();
    }

    @BeforeMethod
    public void setup(){
        System.out.println("Executing the beforeMethod");
    }

    @AfterMethod
    public void tearDown(){

    }

    @DataProvider
    public Object[][] getData(){
        return excelReader.getData("login");
    }

    @Test(dataProvider = "getData")
    public void test1(String email,String password){
        System.out.println(email+" "+password);
    }
}
