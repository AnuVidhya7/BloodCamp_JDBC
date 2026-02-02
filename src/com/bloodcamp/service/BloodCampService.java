package com.bloodcamp.service;
import java.util.List;
import java.util.Map;
import java.sql.Connection;
import java.sql.Date;
import java.util.Arrays;
import com.bloodcamp.bean.DonorRegistration;
import com.bloodcamp.bean.ScreeningResult;
import com.bloodcamp.dao.DonorRegistrationDAO;
import com.bloodcamp.util.ValidationException;
import com.bloodcamp.util.DBUtil;
import com.bloodcamp.util.DonorAlreadyProcessedException;
import com.bloodcamp.util.MedicalDeferralException;
import com.bloodcamp.dao.ScreeningResultDAO;
public class BloodCampService {
	private static final List<String> ALLOWED_GENDERS = Arrays.asList("MALE", "FEMALE", "OTHER");
    private static final List<String> ALLOWED_BLOOD_GROUPS = Arrays.asList("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-");
    private static final List<String> YES_NO_OPTIONS = Arrays.asList("YES", "NO");
	public DonorRegistration viewRegistrationDetails(String registrationID) {
		if(registrationID==null) {
			return null;
		}
		DonorRegistrationDAO dao=new DonorRegistrationDAO();
		return dao.findRegistration(registrationID);
		
	}
	 public List<DonorRegistration> viewRegistrationsByCampDateAndStatus(Date campDate, String status, String bloodGroup) {
	        if (campDate == null || status == null ) {
	            return null;
	        }

	        DonorRegistrationDAO dao = new DonorRegistrationDAO();
	        return dao.viewRegistrationsByCampDateAndStatus(campDate, status, bloodGroup);
	    }
	 public boolean registerNewDonor(DonorRegistration registration) throws ValidationException {
	        if (registration.getRegistrationID() == null || registration.getRegistrationID().trim().isEmpty()) {
	            throw new ValidationException("Registration ID is required.");
	        }
	        if (registration.getDonorName() == null || registration.getDonorName().trim().isEmpty()) {
	            throw new ValidationException("Donor name is required.");
	        }
	        if (registration.getGender() == null || registration.getGender().trim().isEmpty()) {
	            throw new ValidationException("Gender is required.");
	        }
	        if (registration.getContactMobile() == null || registration.getContactMobile().trim().isEmpty()) {
	            throw new ValidationException("Contact mobile is required.");
	        }
	        if (registration.getBloodGroup() == null || registration.getBloodGroup().trim().isEmpty()) {
	            throw new ValidationException("Blood group is required.");
	        }
	        if (registration.getPreferredArrivalSlot() == null || registration.getPreferredArrivalSlot().trim().isEmpty()) {
	            throw new ValidationException("Preferred arrival slot is required.");
	        }
	        if (registration.getCampDate() == null) {
	            throw new ValidationException("Camp date is required.");
	        }
	        if (registration.getCreatedTimestamp() == null) {
	            throw new ValidationException("Created timestamp is required.");
	        }
	        if (registration.getAgeYears() < 18 || registration.getAgeYears() > 65) {
	            throw new ValidationException("Age must be between 18 and 65 years.");
	        }
	        if (!ALLOWED_GENDERS.contains(registration.getGender().toUpperCase())) {
	            throw new ValidationException("Invalid gender: " + registration.getGender());
	        }
	        if (!ALLOWED_BLOOD_GROUPS.contains(registration.getBloodGroup().toUpperCase())) {
	            throw new ValidationException("Invalid blood group: " + registration.getBloodGroup());
	        }
	        if (registration.getSelfDeclRecentIllness() != null &&
	            !YES_NO_OPTIONS.contains(registration.getSelfDeclRecentIllness().toUpperCase())) {
	            throw new ValidationException("Recent illness must be YES or NO.");
	        }
	        if (registration.getSelfDeclMedication() != null &&
	            !YES_NO_OPTIONS.contains(registration.getSelfDeclMedication().toUpperCase())) {
	            throw new ValidationException("Medication must be YES or NO.");
	        }
	        if (registration.getRegistrationStatus() == null || registration.getRegistrationStatus().trim().isEmpty()) {
	            registration.setRegistrationStatus("REGISTERED");
	        }

	        DonorRegistrationDAO dao = new DonorRegistrationDAO();
	        if (dao.findRegistration(registration.getRegistrationID()) != null) {
	            throw new ValidationException("Duplicate registration ID: " + registration.getRegistrationID());
	        }
	        return dao.insertRegistration(registration);
	    }
	 public boolean cancelRegistration(String registrationID, String reason) throws ValidationException, DonorAlreadyProcessedException {
	        if (registrationID == null || registrationID.trim().isEmpty()) {
	            throw new ValidationException("Registration ID cannot be blank.");
	        }
	        if (reason == null || reason.trim().isEmpty()) {
	            throw new ValidationException("Cancellation reason cannot be blank.");
	        }

	        DonorRegistrationDAO donorDao = new DonorRegistrationDAO();
	        ScreeningResultDAO screeningDao = new ScreeningResultDAO();
	        DonorRegistration registration = donorDao.findRegistration(registrationID);
	        if (registration == null) {
	            return false;
	        }
	        if (screeningDao.findScreeningByRegistration(registrationID) != null) {
	            throw new DonorAlreadyProcessedException("Donor has already been screened. Cannot cancel registration.");
	        }
	        String currentStatus = registration.getRegistrationStatus();
	        if ("CANCELLED".equalsIgnoreCase(currentStatus) ||
	            "DONATED".equalsIgnoreCase(currentStatus)) {
	            throw new ValidationException(
	                    "Cannot cancel registration. Current status: " + currentStatus);
	        }
	        return donorDao.updateRegistrationStatusAndReason(registrationID, "CANCELLED", reason);
	    }
	 public boolean recordScreeningResult(String registrationID,double weightKg,double hemoglobin,int systolic,int diastolic,int pulse,String decision,String deferralReason,java.sql.Timestamp screeningTime)
		        throws ValidationException, DonorAlreadyProcessedException, MedicalDeferralException {

		    if (registrationID == null || registrationID.trim().isEmpty()) {
		        throw new ValidationException("Registration ID cannot be blank");
		    }
		    if (decision == null || decision.trim().isEmpty()) {
		        throw new ValidationException("Decision cannot be blank");
		    }
		    if (weightKg <= 0 || hemoglobin <= 0) {
		        throw new ValidationException("Weight and hemoglobin must be positive");
		    }
		    if (systolic <= 0 || diastolic <= 0 || pulse <= 0) {
		        throw new ValidationException("BP and pulse values must be positive");
		    }
		    if (screeningTime == null) {
		        throw new ValidationException("Screening time cannot be null");
		    }

		    DonorRegistrationDAO donorDao = new DonorRegistrationDAO();
		    ScreeningResultDAO screeningDao = new ScreeningResultDAO();
		    DonorRegistration registration = donorDao.findRegistration(registrationID);
		    if (registration == null) {
		        return false;
		    }
		    if (!"REGISTERED".equalsIgnoreCase(registration.getRegistrationStatus())) {
		        throw new DonorAlreadyProcessedException("Donor already processed. Current status: " + registration.getRegistrationStatus());
		    }
		    decision = decision.toUpperCase();
		    if (!decision.equals("ELIGIBLE") && !decision.equals("DEFERRED")) {
		        throw new ValidationException("Decision must be ELIGIBLE or DEFERRED");
		    }

		    if (decision.equals("DEFERRED") &&
		        (deferralReason == null || deferralReason.trim().isEmpty())) {
		        throw new ValidationException("Deferral reason is required when decision is DEFERRED");
		    }
		    double MIN_HEMOGLOBIN = 12.5;
		    double MIN_WEIGHT = 45.0;

		    if (decision.equals("ELIGIBLE")) {
		        if (hemoglobin < MIN_HEMOGLOBIN || weightKg < MIN_WEIGHT) {
		            throw new MedicalDeferralException("Medical criteria not met for ELIGIBLE decision");
		        }
		    }

		    Connection con = null;

		    try {
		        con = DBUtil.getDBConnection();
		        con.setAutoCommit(false);
		        int screeningID = screeningDao.generateScreeningID();

		        ScreeningResult result = new ScreeningResult();
		        result.setScreeningID(screeningID);
		        result.setRegistrationID(registrationID);
		        result.setScreeningTimestamp(new java.sql.Date(screeningTime.getTime()));
		        result.setWeightKg(weightKg);
		        result.setHemoglobin(hemoglobin);
		        result.setSystolicBP(systolic);
		        result.setDiastolicBP(diastolic);
		        result.setPulseRate(pulse);
		        result.setScreeningDecision(decision);
		        result.setDeferralReason(deferralReason);
		        result.setDonationCompletedFlag("NO");
		        result.setVolumeCollectedMl(0.0);
		        result.setRegistrationStatus(registration.getRegistrationStatus());
		        result.setImmediateReactionNotes(null);
		        result.setResultStatus("SUBMITTED");

		        boolean insertResult = screeningDao.insertScreeningResult(result);
		        if (!insertResult) {
		            con.rollback();
		            return false;
		        }
		        String newStatus = decision.equals("ELIGIBLE")
		                ? "SCREENED_ELIGIBLE"
		                : "SCREENED_DEFERRED";

		        boolean updateStatus =
		                donorDao.updateRegistrationStatus(registrationID, newStatus);

		        if (!updateStatus) {
		            con.rollback();
		            return false;
		        }
		        con.commit();
		        return true;

		    } catch (Exception e) {
		        try {
		            if (con != null) con.rollback();
		        } catch (Exception ex) {
		            ex.printStackTrace();
		        }
		        e.printStackTrace();
		        return false;

		    } finally {
		        try {
		            if (con != null) {
		                con.setAutoCommit(true);
		                con.close();
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		}
	 public boolean markDonationCompleted(String registrationID,double volumeCollectedMl,String reactionNotes)throws ValidationException, DonorAlreadyProcessedException {

		    if (registrationID == null || registrationID.trim().isEmpty()) {
		        throw new ValidationException("Registration ID cannot be blank.");
		    }
		    if (volumeCollectedMl <= 0) {
		        throw new ValidationException("Collected volume must be positive.");
		    }

		    DonorRegistrationDAO donorDao = new DonorRegistrationDAO();
		    ScreeningResultDAO screeningDao = new ScreeningResultDAO();
		    DonorRegistration registration = donorDao.findRegistration(registrationID);
		    if (registration == null) {
		        return false;
		    }
		    String status = registration.getRegistrationStatus();
		    if (!"SCREENED_ELIGIBLE".equalsIgnoreCase(status)) {
		        throw new DonorAlreadyProcessedException(
		                "Donation cannot be completed. Current status: " + status);
		    }
		    ScreeningResult result = screeningDao.findScreeningByRegistration(registrationID);
		    if (result == null) {
		        return false;
		    }

		    Connection con = null;

		    try {
		        con = DBUtil.getDBConnection();
		        con.setAutoCommit(false);
		        result.setDonationCompletedFlag("YES");
		        result.setVolumeCollectedMl(volumeCollectedMl);
		        result.setImmediateReactionNotes(reactionNotes);

		        boolean screeningUpdated = screeningDao.updateScreeningResult(result);
		        if (!screeningUpdated) {
		            con.rollback();
		            return false;
		        }
		        boolean regUpdated =
		                donorDao.updateRegistrationStatus(registrationID, "DONATED");

		        if (!regUpdated) {
		            con.rollback();
		            return false;
		        }
		        con.commit();
		        return true;

		    } catch (Exception e) {
		        try {
		            if (con != null) con.rollback();
		        } catch (Exception ex) {
		            ex.printStackTrace();
		        }
		        e.printStackTrace();
		        return false;

		    } finally {
		        try {
		            if (con != null) {
		                con.setAutoCommit(true);
		                con.close();
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		}
	 public boolean adjustScreeningMeasurements(
		        int screeningID,
		        double newWeightKg,
		        double newHemoglobin,
		        int newSystolic,
		        int newDiastolic,
		        int newPulse,
		        String newDecision,
		        String newDeferralReason)
		        throws ValidationException, MedicalDeferralException {
		    if (screeningID <= 0) {
		        throw new ValidationException("Invalid screening ID.");
		    }
		    if (newWeightKg <= 0 || newHemoglobin <= 0) {
		        throw new ValidationException("Weight and hemoglobin must be positive.");
		    }
		    if (newSystolic <= 0 || newDiastolic <= 0 || newPulse <= 0) {
		        throw new ValidationException("BP and pulse must be positive.");
		    }

		    if (newDecision == null || newDecision.trim().isEmpty()) {
		        throw new ValidationException("Decision cannot be blank.");
		    }

		    newDecision = newDecision.toUpperCase();
		    if (!newDecision.equals("ELIGIBLE") && !newDecision.equals("DEFERRED")) {
		        throw new ValidationException("Decision must be ELIGIBLE or DEFERRED.");
		    }

		    if (newDecision.equals("DEFERRED") &&
		        (newDeferralReason == null || newDeferralReason.trim().isEmpty())) {
		        throw new ValidationException("Deferral reason is required for DEFERRED decision.");
		    }

		    ScreeningResultDAO screeningDao = new ScreeningResultDAO();
		    DonorRegistrationDAO donorDao = new DonorRegistrationDAO();
		    ScreeningResult result = screeningDao.findScreeningById(screeningID);
		    if (result == null) {
		        return false;
		    }
		    double MIN_HEMOGLOBIN = 12.5;
		    double MIN_WEIGHT = 45.0;

		    if (newDecision.equals("ELIGIBLE")) {
		        if (newHemoglobin < MIN_HEMOGLOBIN || newWeightKg < MIN_WEIGHT) {
		            throw new MedicalDeferralException(
		                    "Medical thresholds violated for ELIGIBLE decision.");
		        }
		    }
		    result.setWeightKg(newWeightKg);
		    result.setHemoglobin(newHemoglobin);
		    result.setSystolicBP(newSystolic);
		    result.setDiastolicBP(newDiastolic);
		    result.setPulseRate(newPulse);
		    result.setScreeningDecision(newDecision);
		    result.setDeferralReason(newDeferralReason);
		    result.setResultStatus("ADJUSTED");

		    boolean updated = screeningDao.updateScreeningResult(result);
		    if (!updated) {
		        return false;
		    }
		    String regStatus = newDecision.equals("ELIGIBLE")
		            ? "SCREENED_ELIGIBLE"
		            : "SCREENED_DEFERRED";

		    donorDao.updateRegistrationStatus(
		            result.getRegistrationID(), regStatus);
		    return true;
		}

		    private ScreeningResultDAO screeningDao = new ScreeningResultDAO();

		    public Map<String, Integer> getCampSummaryByBloodGroup(Date campDate)
		            throws ValidationException {
		        if (campDate == null) {
		            throw new ValidationException("Camp date must not be null");
		        }
		        return screeningDao.computeCampSummaryByBloodGroup(campDate);
		    }
		}

