package tests;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

public class APITest {
    private static final Logger log = LoggerFactory.getLogger(APITest.class);

    @Test
    public void e2eAPiTest(){

        HashMap<Object,Object> loginPayload=new HashMap<Object, Object>();
        loginPayload.put("email", "sonu.aryan25@gmail.com");
        loginPayload.put("password", "Abcd1234#");

        Playwright playwright=Playwright.create();
        APIRequestContext apiRequest=playwright.request().newContext();

        APIResponse loginResponse=apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login", RequestOptions.create().setData(loginPayload));
        Assert.assertTrue(loginResponse.ok());
        System.out.println(loginResponse.text());
        String  token=JsonPath.read(loginResponse.text(),"$.token");
        System.out.println("Login Successful: "+token);

        //Create Event

        HashMap<Object, Object> eventPayload = new HashMap<Object, Object>();
        eventPayload.put("title", "Christmas Event - 3 ");
        eventPayload.put("description", "Event organised for December Christmas Bash - 3 ");
        eventPayload.put("category", "Concert - 3");
        eventPayload.put("venue", "Ambience Mall");
        eventPayload.put("city", "Gurgaon");
        eventPayload.put("eventDate", "2026-12-24T12:30:00.000Z");
        eventPayload.put("price", 100);
        eventPayload.put("totalSeats", 1000);

        APIResponse createEventResponse=apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",RequestOptions.create()
                        .setHeader("Authorization","Bearer " + token)
                .setData(eventPayload));
        System.out.println("Status code for create event is :"+createEventResponse.status());
        System.out.println("Response message for Event Creation is :"+createEventResponse.text());
        int eventId= JsonPath.read(createEventResponse.text(),"$.data.id");
        System.out.println("Event id is : " +eventId);

        APIResponse getEventResponse=apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",RequestOptions.create()
                .setHeader("Authorization","Bearer " + token)
            );
        System.out.println(getEventResponse.text());
        int totalEventCount=JsonPath.read(getEventResponse.text(),"$.pagination.total");
        System.out.println("Total event count is  : " +totalEventCount);
        for(int i=0; i<totalEventCount;i++){
            int id=JsonPath.read(getEventResponse.text(),"$.data["+i+"].id");
            System.out.println("Fetched event id is :"+id);
        }
    }
}

