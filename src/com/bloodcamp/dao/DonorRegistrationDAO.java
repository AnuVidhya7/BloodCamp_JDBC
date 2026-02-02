package com.bloodcamp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.bloodcamp.bean.DonorRegistration;
import com.bloodcamp.util.DBUtil;

public class DonorRegistrationDAO {
    public DonorRegistration findRegistration(String registrationID) {
        DonorRegistration donor = null;
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM DONOR_REG_TBL WHERE REGISTRATION_ID=?")) {

            ps.setString(1, registrationID.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    donor = new DonorRegistration();
                    donor.setRegistrationID(rs.getString("REGISTRATION_ID"));
                    donor.setCampDate(rs.getDate("CAMPDATE"));
                    donor.setDonorName(rs.getString("DONOR_NAME"));
                    donor.setAgeYears(rs.getInt("AGE_YEARS"));
                    donor.setGender(rs.getString("GENDER"));
                    donor.setContactMobile(rs.getString("CONTACT_MOBILE"));
                    donor.setEmail(rs.getString("EMAIL"));
                    donor.setBloodGroup(rs.getString("BLOOD_GROUP"));
                    donor.setSelfDeclRecentIllness(rs.getString("RECENT_ILLNESS"));
                    donor.setSelfDeclMedication(rs.getString("MEDICATION"));
                    donor.setPreferredArrivalSlot(rs.getString("PREFERRED_ARRIVAL_SLOT"));
                    donor.setRegistrationStatus(rs.getString("REGISTRATION_STATUS"));
                    donor.setCreatedTimestamp(rs.getTimestamp("CREATED_TIMESTAMP"));
                    donor.setCancellationReason(rs.getString("CANCELLATION_REASON"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return donor;
    }
    public List<DonorRegistration> viewRegistrationsByCampDateAndStatus(java.sql.Date campDate, String status, String bloodGroup) {
        List<DonorRegistration> list = new ArrayList<>();
        try (Connection con = DBUtil.getDBConnection()) {
            String query = "SELECT * FROM DONOR_REG_TBL WHERE CAMPDATE = ? AND REGISTRATION_STATUS = ?";
            if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
                query += " AND BLOOD_GROUP = ?";
            }
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setDate(1, campDate);
                ps.setString(2, status);
                if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
                    ps.setString(3, bloodGroup.trim());
                }
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        DonorRegistration donor = new DonorRegistration();
                        donor.setRegistrationID(rs.getString("REGISTRATION_ID"));
                        donor.setCampDate(rs.getDate("CAMPDATE"));
                        donor.setDonorName(rs.getString("DONOR_NAME"));
                        donor.setAgeYears(rs.getInt("AGE_YEARS"));
                        donor.setGender(rs.getString("GENDER"));
                        donor.setContactMobile(rs.getString("CONTACT_MOBILE"));
                        donor.setEmail(rs.getString("EMAIL"));
                        donor.setBloodGroup(rs.getString("BLOOD_GROUP"));
                        donor.setSelfDeclRecentIllness(rs.getString("RECENT_ILLNESS"));
                        donor.setSelfDeclMedication(rs.getString("MEDICATION"));
                        donor.setPreferredArrivalSlot(rs.getString("PREFERRED_ARRIVAL_SLOT"));
                        donor.setRegistrationStatus(rs.getString("REGISTRATION_STATUS"));
                        donor.setCreatedTimestamp(rs.getTimestamp("CREATED_TIMESTAMP"));
                        donor.setCancellationReason(rs.getString("CANCELLATION_REASON"));
                        list.add(donor);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean insertRegistration(DonorRegistration registration) {
        boolean flag = false;
        String query = "INSERT INTO DONOR_REG_TBL (REGISTRATION_ID, CAMPDATE, DONOR_NAME, AGE_YEARS, GENDER, CONTACT_MOBILE, EMAIL, BLOOD_GROUP, RECENT_ILLNESS, MEDICATION, PREFERRED_ARRIVAL_SLOT, REGISTRATION_STATUS, CREATED_TIMESTAMP, CANCELLATION_REASON) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, registration.getRegistrationID().trim());
            ps.setDate(2, registration.getCampDate());
            ps.setString(3, registration.getDonorName());
            ps.setInt(4, registration.getAgeYears());
            ps.setString(5, registration.getGender());
            ps.setString(6, registration.getContactMobile());
            ps.setString(7, registration.getEmail());
            ps.setString(8, registration.getBloodGroup());
            ps.setString(9, registration.getSelfDeclRecentIllness());
            ps.setString(10, registration.getSelfDeclMedication());
            ps.setString(11, registration.getPreferredArrivalSlot());
            ps.setString(12, registration.getRegistrationStatus());
            ps.setTimestamp(13, registration.getCreatedTimestamp());
            ps.setString(14, registration.getCancellationReason());

            int rows = ps.executeUpdate();
            flag = rows == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public boolean updateRegistrationStatusAndReason(String registrationID, String newStatus, String cancellationReason) {
        boolean flag = false;
        String query = "UPDATE DONOR_REG_TBL SET REGISTRATION_STATUS = ?, CANCELLATION_REASON = ? WHERE REGISTRATION_ID = ?";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newStatus);
            ps.setString(2, cancellationReason);
            ps.setString(3, registrationID.trim());

            int rows = ps.executeUpdate();
            flag = rows == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    public boolean updateRegistrationStatus(String registrationID, String newStatus) {
        boolean flag = false;
        String query = "UPDATE DONOR_REG_TBL SET REGISTRATION_STATUS = ? WHERE REGISTRATION_ID = ?";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newStatus);
            ps.setString(2, registrationID.trim());

            int rows = ps.executeUpdate();
            flag = rows == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
}
