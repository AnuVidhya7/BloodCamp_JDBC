package com.bloodcamp.dao;
import java.util.Map;
import java.util.HashMap;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.bloodcamp.bean.ScreeningResult;
import com.bloodcamp.util.*;

public class ScreeningResultDAO {
	public int generateScreeningID() {
		Connection connection = DBUtil.getDBConnection();
	    String query = "SELECT SCREENING_ID_SEQ.NEXTVAL FROM dual";
	    try {
	        PreparedStatement ps = connection.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}
	public boolean insertScreeningResult(ScreeningResult result) {
		boolean flag = false;

	    try {
	        Connection con = DBUtil.getDBConnection();
	        String query = "INSERT INTO SCREENING_RESULT_TBL (Screening_ID,Registration_ID,Screening_Timestamp,Weight_Kg,Hemoglobin,Systolic_BP,Diastolic_BP,Pulse_Rate,Screening_Decision,Deferral_Reason,Volume_Collected,Registration_Status,Immediate_Reaction,Result_Status) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, result.getScreeningID());
	        ps.setString(2,result.getRegistrationID());
	        ps.setDate(3, result.getScreeningTimestamp());
	        ps.setDouble(4, result.getWeightKg());
	        ps.setDouble(5,result.getHemoglobin());
	        ps.setInt(6,result.getSystolicBP());
	        ps.setInt(7, result.getDiastolicBP());
	        ps.setInt(8,result.getPulseRate());
	        ps.setString(9,result.getScreeningDecision());
	        ps.setString(10,result.getDeferralReason());
	        ps.setDouble(11,result.getVolumeCollectedMl());
	        ps.setString(12,result.getRegistrationStatus());
	        ps.setString(13,result.getImmediateReactionNotes());
	        ps.setString(14,result.getResultStatus());

	        int rows = ps.executeUpdate();

	        if (rows == 1) {
	            flag = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return flag;
	}
	public ScreeningResult findScreeningByRegistration(String registrationID) {

	    ScreeningResult res = null;

	    try {
	        Connection con = DBUtil.getDBConnection();

	        String query = "SELECT * FROM SCREENING_RESULT_TBL WHERE Registration_ID = ?";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setString(1, registrationID);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            res = new ScreeningResult();

	            res.setScreeningID(rs.getInt("Screening_ID"));
	            res.setRegistrationID(rs.getString("Registration_ID"));
	            res.setScreeningTimestamp(rs.getDate("Screening_Timestamp"));
	            res.setWeightKg(rs.getDouble("Weight_Kg"));
	            res.setHemoglobin(rs.getDouble("Hemoglobin"));
	            res.setSystolicBP(rs.getInt("Systolic_BP"));
	            res.setDiastolicBP(rs.getInt("Diastolic_BP"));
	            res.setPulseRate(rs.getInt("Pulse_Rate"));
	            res.setScreeningDecision(rs.getString("Screening_Decision"));
	            res.setDeferralReason(rs.getString("Deferral_Reason"));
	            res.setDonationCompletedFlag(rs.getString("Donation_Completed_Flag"));
	            res.setVolumeCollectedMl(rs.getDouble("Volume_Collected_Ml"));
	            res.setRegistrationStatus(rs.getString("Registration_Status"));
	            res.setImmediateReactionNotes(rs.getString("Immediate_Reaction_Notes"));
	            res.setResultStatus(rs.getString("Result_Status"));
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return res;
	}
	public ScreeningResult findScreeningById(int screeningID) {

	    ScreeningResult res = null;

	    try {
	        Connection con = DBUtil.getDBConnection();
	        String sql = "SELECT * FROM SCREENING_RESULT_TBL WHERE Screening_ID = ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, screeningID);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            res = new ScreeningResult();
	            res.setScreeningID(rs.getInt("Screening_ID"));
	            res.setRegistrationID(rs.getString("Registration_ID"));
	            res.setScreeningTimestamp(rs.getDate("Screening_Timestamp"));
	            res.setWeightKg(rs.getDouble("Weight_Kg"));
	            res.setHemoglobin(rs.getDouble("Hemoglobin"));
	            res.setSystolicBP(rs.getInt("Systolic_BP"));
	            res.setDiastolicBP(rs.getInt("Diastolic_BP"));
	            res.setPulseRate(rs.getInt("Pulse_Rate"));
	            res.setScreeningDecision(rs.getString("Screening_Decision"));
	            res.setDeferralReason(rs.getString("Deferral_Reason"));
	            res.setDonationCompletedFlag(rs.getString("Donation_Completed_Flag"));
	            res.setVolumeCollectedMl(rs.getDouble("Volume_Collected_Ml"));
	            res.setRegistrationStatus(rs.getString("Registration_Status"));
	            res.setImmediateReactionNotes(rs.getString("Immediate_Reaction_Notes"));
	            res.setResultStatus(rs.getString("Result_Status"));
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return res;
	}

	public boolean updateScreeningResult(ScreeningResult result) {

	    boolean flag = false;

	    try {
	        Connection con = DBUtil.getDBConnection();

	        String query = "UPDATE SCREENING_RESULT_TBL SET Screening_Timestamp = ?,Weight_Kg = ?,Hemoglobin = ?,Systolic_BP = ?,Diastolic_BP = ?,Pulse_Rate = ?,Screening_Decision = ?,Deferral_Reason = ?,Donation_Completed_Flag = ?,Volume_Collected_Ml = ?,Registration_Status = ?,Immediate_Reaction_Notes = ?,Result_Status = ? WHERE Screening_ID = ?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setDate(1, new java.sql.Date(result.getScreeningTimestamp().getTime()));
	        ps.setDouble(2, result.getWeightKg());
	        ps.setDouble(3, result.getHemoglobin());
	        ps.setInt(4, result.getSystolicBP());
	        ps.setInt(5, result.getDiastolicBP());
	        ps.setInt(6, result.getPulseRate());
	        ps.setString(7, result.getScreeningDecision());
	        ps.setString(8, result.getDeferralReason());
	        ps.setString(9, result.getDonationCompletedFlag());
	        ps.setDouble(10, result.getVolumeCollectedMl());
	        ps.setString(11, result.getRegistrationStatus());
	        ps.setString(12, result.getImmediateReactionNotes());
	        ps.setString(13, result.getResultStatus());
	        ps.setInt(14, result.getScreeningID());

	        int rows = ps.executeUpdate();

	        if (rows == 1) {
	            flag = true;
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return flag;
	}
	public Map<String, Integer> computeCampSummaryByBloodGroup(java.sql.Date campDate) {

	    Map<String, Integer> summaryMap = new HashMap<>();

	    try {
	        Connection con = DBUtil.getDBConnection();

	        String query = "SELECT Blood_Group, COUNT(*) AS Donor_Count FROM DONOR_REG_TBL WHERE CampDate = ? GROUP BY Blood_Group";

	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setDate(1, campDate);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            String bloodGroup = rs.getString("Blood_Group");
	            int count = rs.getInt("Donor_Count");
	            summaryMap.put(bloodGroup, count);
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return summaryMap;
	}



}
