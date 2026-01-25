package com.hms.entity;

/**
 * Represents a patient appointment in the Hospital Management System.
 * This entity stores all information related to a patient's appointment with a doctor,
 * including personal details, contact information, medical concerns, and appointment status.
 */
public class Appointment {

	/** Unique identifier for the appointment */
	private int id;
	
	/** User ID of the patient who created this appointment */
	private int userId;
	
	/** Full name of the patient */
	private String fullName;
	
	/** Gender of the patient */
	private String gender;
	
	/** Age of the patient */
	private String age;
	
	/** Date and time of the appointment */
	private String appointmentDate;
	
	/** Email address for contacting the patient */
	private String email;
	
	/** Phone number for contacting the patient */
	private String phone;
	
	/** Description of the patient's medical condition or symptoms */
	private String diseases;
	
	/** ID of the doctor with whom the appointment is scheduled */
	private int doctorId;
	
	/** Physical address of the patient */
	private String address;
	
	/** Current status of the appointment (e.g., pending, completed, cancelled) */
	private String status;
	
	
	/**
	 * Default constructor for creating an empty Appointment object.
	 * Used primarily by frameworks and for initialization.
	 */
	public Appointment() {
		super();
	}


	/**
	 * Fully parameterized constructor to create a complete Appointment object with an ID.
	 * 
	 * @param id Unique identifier for the appointment
	 * @param userId User ID of the patient
	 * @param fullName Full name of the patient
	 * @param gender Gender of the patient
	 * @param age Age of the patient
	 * @param appointmentDate Date and time of the appointment
	 * @param email Email address of the patient
	 * @param phone Phone number of the patient
	 * @param diseases Medical condition or symptoms
	 * @param doctorId ID of the assigned doctor
	 * @param address Physical address of the patient
	 * @param status Current status of the appointment
	 */
	public Appointment(int id, int userId, String fullName, String gender, String age, String appointmentDate,
			String email, String phone, String diseases, int doctorId, String address, String status) {
		super();
		this.id = id;
		this.userId = userId;
		this.fullName = fullName;
		this.gender = gender;
		this.age = age;
		this.appointmentDate = appointmentDate;
		this.email = email;
		this.phone = phone;
		this.diseases = diseases;
		this.doctorId = doctorId;
		this.address = address;
		this.status = status;
	}


	/**
	 * Constructor for creating a new Appointment without an ID.
	 * Typically used when creating a new appointment before it's saved to the database.
	 * 
	 * @param userId User ID of the patient
	 * @param fullName Full name of the patient
	 * @param gender Gender of the patient
	 * @param age Age of the patient
	 * @param appointmentDate Date and time of the appointment
	 * @param email Email address of the patient
	 * @param phone Phone number of the patient
	 * @param diseases Medical condition or symptoms
	 * @param doctorId ID of the assigned doctor
	 * @param address Physical address of the patient
	 * @param status Current status of the appointment
	 */
	public Appointment(int userId, String fullName, String gender, String age, String appointmentDate, String email,
			String phone, String diseases, int doctorId, String address, String status) {
		super();
		this.userId = userId;
		this.fullName = fullName;
		this.gender = gender;
		this.age = age;
		this.appointmentDate = appointmentDate;
		this.email = email;
		this.phone = phone;
		this.diseases = diseases;
		this.doctorId = doctorId;
		this.address = address;
		this.status = status;
	}


	/**
	 * @return the appointment's unique identifier
	 */
	public int getId() {
		return id;
	}


	/**
	 * @param id the appointment's unique identifier to set
	 */
	public void setId(int id) {
		this.id = id;
	}


	/**
	 * @return the user ID of the patient
	 */
	public int getUserId() {
		return userId;
	}


	/**
	 * @param userId the user ID of the patient to set
	 */
	public void setUserId(int userId) {
		this.userId = userId;
	}


	/**
	 * @return the patient's full name
	 */
	public String getFullName() {
		return fullName;
	}


	/**
	 * @param fullName the patient's full name to set
	 */
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	/**
	 * @return the patient's gender
	 */
	public String getGender() {
		return gender;
	}


	/**
	 * @param gender the patient's gender to set
	 */
	public void setGender(String gender) {
		this.gender = gender;
	}


	/**
	 * @return the patient's age
	 */
	public String getAge() {
		return age;
	}


	/**
	 * @param age the patient's age to set
	 */
	public void setAge(String age) {
		this.age = age;
	}


	/**
	 * @return the appointment date and time
	 */
	public String getAppointmentDate() {
		return appointmentDate;
	}


	/**
	 * @param appointmentDate the appointment date and time to set
	 */
	public void setAppointmentDate(String appointmentDate) {
		this.appointmentDate = appointmentDate;
	}


	/**
	 * @return the patient's email address
	 */
	public String getEmail() {
		return email;
	}


	/**
	 * @param email the patient's email address to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}


	/**
	 * @return the patient's phone number
	 */
	public String getPhone() {
		return phone;
	}


	/**
	 * @param phone the patient's phone number to set
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}


	/**
	 * @return the patient's medical condition or symptoms
	 */
	public String getDiseases() {
		return diseases;
	}


	/**
	 * @param diseases the patient's medical condition or symptoms to set
	 */
	public void setDiseases(String diseases) {
		this.diseases = diseases;
	}


	/**
	 * @return the ID of the assigned doctor
	 */
	public int getDoctorId() {
		return doctorId;
	}


	/**
	 * @param doctorId the ID of the assigned doctor to set
	 */
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}


	/**
	 * @return the patient's physical address
	 */
	public String getAddress() {
		return address;
	}


	/**
	 * @param address the patient's physical address to set
	 */
	public void setAddress(String address) {
		this.address = address;
	}


	/**
	 * @return the current status of the appointment
	 */
	public String getStatus() {
		return status;
	}


	/**
	 * @param status the current status of the appointment to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
	
	
}