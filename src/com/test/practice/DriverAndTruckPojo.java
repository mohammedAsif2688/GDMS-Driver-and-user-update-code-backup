package com.test.practice;

public class DriverAndTruckPojo {

	String driverId;
	String truckId;

	public DriverAndTruckPojo(String driverId, String truckId) {
		super();
		this.driverId = driverId;
		this.truckId = truckId;

	}

	public DriverAndTruckPojo() {
		// TODO Auto-generated constructor stub
	}

	public String getDriverId() {
		return driverId;
	}

	public String getTruckId() {
		return truckId;
	}

	@Override
	public String toString() {
		return "DriverAndTruckPojo [driverId=" + driverId + ", truckId=" + truckId + "]";
	}

}
