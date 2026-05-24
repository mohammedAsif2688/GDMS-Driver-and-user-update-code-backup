package com.test.practice;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class CreateVehicles {
	public static String token = "eyJhbGciOiJSUzI1NiIsImtpZCI6ImVlYzIxN2Q0MThjYjhlNWEzMTQzMThhMGQyZmZhNGUwY2ViMmU0Y2MiLCJ0eXAiOiJKV1QifQ.eyJpc3MiOiJodHRwczovL3NlY3VyZXRva2VuLmdvb2dsZS5jb20vbG9naXN0aXEtcHJvZC1jZTMzMyIsImF1ZCI6ImxvZ2lzdGlxLXByb2QtY2UzMzMiLCJhdXRoX3RpbWUiOjE3Nzg3ODE2NTQsInVzZXJfaWQiOiJsTHVnbkt3dDBZUHhkb1QwN01naVVkS0pBSW8yIiwic3ViIjoibEx1Z25Ld3QwWVB4ZG9UMDdNZ2lVZEtKQUlvMiIsImlhdCI6MTc3ODc4MTY1NCwiZXhwIjoxNzc4Nzg1MjU0LCJlbWFpbCI6ImxpQGdtYWlsLmNvbSIsImVtYWlsX3ZlcmlmaWVkIjpmYWxzZSwiZmlyZWJhc2UiOnsiaWRlbnRpdGllcyI6eyJlbWFpbCI6WyJsaUBnbWFpbC5jb20iXX0sInNpZ25faW5fcHJvdmlkZXIiOiJwYXNzd29yZCJ9fQ.VS9fCtUtFc34FVh8oA8bMeO7eJsIte-asLTZTQpcETmJlgbvzHg3roxt_ZAwbqU2vNkH4SlRetGJWq6_682hDtdxf1mzgRQUSRV75uBzp2PIvHwC2Sl6RcLrN7U-_WMnUueA6k3iGBYzW3Ig-YF65NzwDfayqn_lAfq3QkgwWtN7dMJ5kyk5l7drHrk1VGYyjzZ050rpufuMhC5ewzJKYsL6kNDmaiONFL8t3YCrRFsJhxlP6zmU667EugoL2nQehrlZ3GZvwJHWPJD--i4KRbDxHhRiUnnI472Xy58Kjs4im0dYB4cJ7nYVJUUbM75jUKIfQbRlU7KWgJNjKPxakw";

	public static void main(String[] args) {

		String filePath = "src/com/test/practice/drivers.csv";
		List<DriverAndTruckPojo> driverVehicle = new ArrayList<DriverAndTruckPojo>();
		DriverAndTruckPojo driverAndTruckPojo;
		try {

			BufferedReader reader = new BufferedReader(new FileReader(filePath));

			String line;

			// Skip header row
			reader.readLine();

			while ((line = reader.readLine()) != null) {

				// Split by comma
				String[] data = line.split(",");

				String driverId = data[0];

				String truckId = data[1];
				driverVehicle.add(new DriverAndTruckPojo(driverId, truckId));
			}

			reader.close();

		} catch (Exception e) {

			e.printStackTrace();
		}

		System.out.println(driverVehicle);

		List<LmdriverlicencePojo> lmDriver = getDriverIdAndLicense(667);

		System.out.println(lmDriver);

		for (DriverAndTruckPojo driverTruck : driverVehicle) {
			for (LmdriverlicencePojo id : lmDriver) {
				if (driverTruck.getDriverId().equals(id.getLicence())) {

					System.out.println("User Exists");

					callVehicleCreateRequest(179, driverTruck.getTruckId(), 667, Integer.parseInt(id.getLmDriverid()));

				}
			}
		}

	}

	private static void callVehicleCreateRequest(int vehicleTypeId, String regNo, int reporting_center_id,
			int driver_id) {

		try {

			// =========================
			// API URL
			// =========================

			String apiUrl = "https://lmprod.logistiq.io/last-mile/api/v1/vehicles/";

			URL url = new URL(apiUrl);

			HttpURLConnection connection = (HttpURLConnection) url.openConnection();

			// =========================
			// REQUEST METHOD
			// =========================

			connection.setRequestMethod("POST");

			connection.setDoOutput(true);

			// =========================
			// HEADERS
			// =========================

			connection.setRequestProperty("Accept", "application/json");

			connection.setRequestProperty("Content-Type", "application/json");

			connection.setRequestProperty("Authorization", "Bearer " + token);

			connection.setRequestProperty("Origin", "https://lastmile-prod.logistiq.io");

			connection.setRequestProperty("Referer", "https://lastmile-prod.logistiq.io/");

			connection.setRequestProperty("User-Agent", "Mozilla/5.0");

			// =========================
			// REQUEST BODY
			// =========================

			String requestBody = "{" + "\"vehicle_type_id\":\"" + vehicleTypeId + "\"," + "\"registration_number\":\""
					+ regNo + "\"," + "\"expiry_date\":\"2035-05-14\"," + "\"shipment_capacity\":14,"
					+ "\"volume_capacity\":35," + "\"weight_capacity\":4," + "\"volume_capacity_unit\":\"cu.mt.\","
					+ "\"weight_capacity_unit\":\"Ton\"," + "\"new_vehicle_type\":\"None\","
					+ "\"is_new_vehicle_type\":false," + "\"contract\":\"\"," + "\"channel_id\":\"8\","
					+ "\"owner\":\"None\"," + "\"is_driver_owner\":false," + "\"reporting_center_id\":\""
					+ reporting_center_id + "\"," + "\"driver_id\":" + driver_id + "," + "\"owner_id\":" + driver_id
					+ "," + "\"is_update\":null," + "\"vehicle_category\":\"Fixed/Own Fleet\"" + "}";

			// =========================
			// SEND REQUEST BODY
			// =========================

			OutputStream os = connection.getOutputStream();

			os.write(requestBody.getBytes());

			os.flush();

			os.close();

			// =========================
			// RESPONSE CODE
			// =========================

			int responseCode = connection.getResponseCode();

			System.out.println("Response Code : " + responseCode);

			// =========================
			// READ RESPONSE
			// =========================

			BufferedReader reader;

			if (responseCode >= 200 && responseCode < 300) {

				reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

			} else {

				reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
			}

			String line;

			StringBuilder response = new StringBuilder();

			while ((line = reader.readLine()) != null) {

				response.append(line);
			}

			reader.close();

			// =========================
			// PRINT RESPONSE
			// =========================

			System.out.println("\nFULL RESPONSE : ");

			System.out.println(response);

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private static List<LmdriverlicencePojo> getDriverIdAndLicense(int reporting_center) {

		List<LmdriverlicencePojo> lmDriver = new ArrayList<LmdriverlicencePojo>();

		try {

			// =========================
			// API URL
			// =========================

			String apiUrl = "https://lmprod.logistiq.io/last-mile/api/v1/drivers/" + "?page_size=500" + "&page=1"
					+ "&vehicle_type=" + "&status=" + "&query=" + "&channel_id=8" + "&reporting_center_id="
					+ reporting_center + "";

			System.out.println(apiUrl);

			URL url = new URL(apiUrl);

			HttpURLConnection connection = (HttpURLConnection) url.openConnection();

			// =========================
			// REQUEST METHOD
			// =========================

			connection.setRequestMethod("GET");

			// =========================
			// HEADERS
			// =========================

			connection.setRequestProperty("Accept", "application/json");

			connection.setRequestProperty("Authorization", "Bearer " + token);

			connection.setRequestProperty("Origin", "https://lastmile-prod.logistiq.io");

			connection.setRequestProperty("Referer", "https://lastmile-prod.logistiq.io/");

			connection.setRequestProperty("User-Agent", "Mozilla/5.0");

			// =========================
			// RESPONSE CODE
			// =========================

			int responseCode = connection.getResponseCode();

			System.out.println("Response Code : " + responseCode);

			// =========================
			// READ RESPONSE
			// =========================

			BufferedReader reader;

			if (responseCode >= 200 && responseCode < 300) {

				reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

			} else {

				reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
			}

			String line;

			StringBuilder response = new StringBuilder();

			while ((line = reader.readLine()) != null) {

				response.append(line);
			}

			reader.close();

			String responseBody = response.toString();

			// =========================
			// PRINT RESPONSE
			// =========================

			System.out.println("\nFULL RESPONSE : ");

			System.out.println(responseBody);

			// =========================
			// PARSE JSON
			// =========================

			JSONObject jsonObject = new JSONObject(responseBody);

			JSONArray results = jsonObject.getJSONArray("results");

			// =========================
			// FETCH ID & LICENSE
			// =========================

			LmdriverlicencePojo lmdriverlicence;
			for (int i = 0; i < results.length(); i++) {

				JSONObject driver = results.getJSONObject(i);

				String id = Integer.toString(driver.optInt("id"));

				String license = driver.optString("license");

				lmDriver.add(new LmdriverlicencePojo(id, license));
			}
			return lmDriver;

		} catch (Exception e) {

			e.printStackTrace();
		}
		return lmDriver;
	}

}