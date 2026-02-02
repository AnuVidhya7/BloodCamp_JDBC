package com.bloodcamp.app;

import java.sql.Timestamp;
import java.util.Scanner;

import com.bloodcamp.bean.DonorRegistration;
import com.bloodcamp.service.BloodCampService;
import com.bloodcamp.util.ValidationException;
import com.bloodcamp.util.DonorAlreadyProcessedException;
import com.bloodcamp.util.MedicalDeferralException;

public class BloodCampMain {
    private static BloodCampService service = new BloodCampService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- Neighborhood Blood Donation Camp Console ---");
        try {
            DonorRegistration d = new DonorRegistration();
            d.setRegistrationID("RG2005");
            d.setCampDate(new java.sql.Date(System.currentTimeMillis()));
            d.setDonorName("Meenakshi Rao");
            d.setAgeYears(28);
            d.setGender("FEMALE");
            d.setContactMobile("9998887771");
            d.setEmail("meenakshi.rao@example.com");
            d.setBloodGroup("O+");
            d.setSelfDeclRecentIllness("NO");
            d.setSelfDeclMedication("NO");
            d.setPreferredArrivalSlot("10:00-11:00");
            d.setRegistrationStatus("REGISTERED");
            d.setCreatedTimestamp(new Timestamp(System.currentTimeMillis()));

            boolean ok = service.registerNewDonor(d);
            System.out.println(ok ? "DONOR REGISTERED" : "DONOR REGISTRATION FAILED");

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.toString());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
        try {
            Timestamp now = new Timestamp(System.currentTimeMillis());

            boolean ok = service.recordScreeningResult(
                    "RG2001",
                    60.5,
                    13.8,
                    120,
                    78,
                    76,
                    "ELIGIBLE",
                    "",
                    now
            );

            System.out.println(ok ? "SCREENING RECORDED" : "SCREENING FAILED");

        } catch (MedicalDeferralException e) {
            System.out.println("Medical Deferral: " + e.toString());
        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.toString());
        } catch (DonorAlreadyProcessedException e) {
            System.out.println("Processing Error: " + e.toString());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }

        sc.close();
    }
}
