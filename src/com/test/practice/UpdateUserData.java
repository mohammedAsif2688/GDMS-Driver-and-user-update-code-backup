package com.test.practice;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.apache.hc.client5.http.classic.methods.HttpPatch;
import org.apache.hc.client5.http.entity.mime.HttpMultipartMode;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.json.JSONArray;
import org.json.JSONObject;

public class UpdateUserData {

	public static String token = "eyJhbGciOiJSUzI1NiIsImtpZCI6Ijg2OGU0YWNlMGI2NTE2ZDM2YjlmNTZkZThjZTQ5Nzg4ZmNjZGFjNDMiLCJ0eXAiOiJKV1QifQ.eyJpc3MiOiJodHRwczovL3NlY3VyZXRva2VuLmdvb2dsZS5jb20vbG9naXN0aXEtcHJvZC1jZTMzMyIsImF1ZCI6ImxvZ2lzdGlxLXByb2QtY2UzMzMiLCJhdXRoX3RpbWUiOjE3Nzg3NjIyMzksInVzZXJfaWQiOiJsTHVnbkt3dDBZUHhkb1QwN01naVVkS0pBSW8yIiwic3ViIjoibEx1Z25Ld3QwWVB4ZG9UMDdNZ2lVZEtKQUlvMiIsImlhdCI6MTc3ODc2MjIzOSwiZXhwIjoxNzc4NzY1ODM5LCJlbWFpbCI6ImxpQGdtYWlsLmNvbSIsImVtYWlsX3ZlcmlmaWVkIjpmYWxzZSwiZmlyZWJhc2UiOnsiaWRlbnRpdGllcyI6eyJlbWFpbCI6WyJsaUBnbWFpbC5jb20iXX0sInNpZ25faW5fcHJvdmlkZXIiOiJwYXNzd29yZCJ9fQ.K05Mdj4Ru0ojNxIh8nfAeysIac6xr9WIIXOSVoSpTAprAsgKYl3mGprNifPp_Zv7tKDGwIWQJB_F24I3Oh3XghmAcclNHL4gO489sAqB9Qut8vEp7ilE8VL-cIwZ2a_lgzuzMLqlaBbI1Cu9l3stUE6KkMjLZ3mnwjCO3391bvmWF1IvRKRGJrH2EpKmSFVH1j9Ain8Oy57JHvXrXMkV0EkXMfCYkKbwpOJMGNY_tONJfLT0Wn_fpoUZju3b4F_zpk93buDmsocfUFW0efjJQyh322_s_0A24elpAph_wCdVIZ3T4Tekkfq3Xou4n19SbDReCHhulcwsBDb8qhuxgQ";

	public static void main(String[] args) {

		// Get the list of users

		List<Users> usersList = getUsersListAcrossHub();

		System.out.println(usersList);
		System.out.println("USERS LIST SIZE : " + usersList.size());

		// get the list of user ids from the users dump file

		List<String> result = new ArrayList<String>();
		try {
			result = getUserIdFromDumpIFile();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("result count: " + result.size() +" : "+ result);

		// check if the user from the list exists in the above users list if yes then
		// call the update user request

		for (String dumpuser : result) {
			for (Users users : usersList) {
				if (dumpuser.equals(users.getUserId())) {
					System.out.println("User Exists");
					String phone = getPhoneNumber(users.getId());
					System.out.println("phone" + phone);
					callPatchRequest(users.getId(), users.getUserId(), users.getName(), users.getWarehouse(),
							users.getEmail(), phone);

				}
			}
		}

	}

	/**
	 * 
	 */
	private static String getPhoneNumber(int id) {

		String phoneNumber = null;

		try {

			// =========================
			// API URL
			// =========================

			String apiUrl = "https://logistiqauthlive.logistiq.io/auth/api/v1/users/" + id + "/"
					+ "?uid=lLugnKwt0YPxdoT07MgiUdKJAIo2" + "&channel_id=8";

			URL url = new URL(apiUrl);

			HttpURLConnection connection = (HttpURLConnection) url.openConnection();

			// =========================
			// REQUEST METHOD
			// =========================

			connection.setRequestMethod("GET");

			// =========================
			// HEADERS
			// =========================

			connection.setRequestProperty("Accept", "*/*");

			connection.setRequestProperty("Content-Type", "application/json");

			connection.setRequestProperty("Origin", "https://shipping.logistiq.io");

			connection.setRequestProperty("User-Agent", "Mozilla/5.0");

			connection.setRequestProperty("Authorization", "Bearer " + token);

			// =========================
			// RESPONSE CODE
			// =========================

			int responseCode = connection.getResponseCode();
			System.out.println("responseCode :" + responseCode);

			// =========================
			// READ RESPONSE
			// =========================

			BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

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

			// =========================
			// FETCH PHONE NUMBER
			// =========================

			phoneNumber = jsonObject.optString("phone_number");

			System.out.println("\nPHONE NUMBER : " + phoneNumber);

			return phoneNumber;

		} catch (Exception e) {

			e.printStackTrace();
		}
		return phoneNumber;
	}

	/**
	 * 
	 * @param id
	 * @param userId
	 * @param name
	 * @param warehouse
	 * @param email
	 */
	private static void callPatchRequest(int id, String userId, String name, String warehouse, String email,
			String phone) {
		try {

			String apiUrl = "https://logistiqauthlive.logistiq.io/auth/api/v1/users/" + id + "/";

			CloseableHttpClient client = HttpClients.createDefault();

			HttpPatch patchRequest = new HttpPatch(apiUrl);

			// =========================
			// HEADERS
			// =========================

			patchRequest.setHeader("Authorization", "Bearer " + token);

			patchRequest.setHeader("Origin", "https://shipping.logistiq.io");

			patchRequest.setHeader("Accept", "*/*");

			// =========================
			// FORM DATA
			// =========================

			HttpEntity entity = MultipartEntityBuilder.create().setMode(HttpMultipartMode.LEGACY)

					.addTextBody("name", name).addTextBody("email", email).addTextBody("user_id", userId)
					.addTextBody("company", "8").addTextBody("designation", "GDMS Driver").addTextBody("role", "52")
					.addTextBody("location", "3").addTextBody("warehouse", "682")
					.addTextBody("assigned_locations", "682").addTextBody("uid", "lLugnKwt0YPxdoT07MgiUdKJAIo2")
					.addTextBody("profile_pic_updated", "0").addTextBody("user_type", "U_004")
					.addTextBody("phone_code", "+971").addTextBody("phone_number", phone)
					.addTextBody("license_code", userId).addTextBody("license_validity", "2027-12-27")
					.addTextBody("driver_contract", "Fixed").addTextBody("product_tags", "3")
					.addTextBody("shift_start_time", "07:30").addTextBody("shift_end_time", "23:00")
					.addTextBody("max_working_hours", "12")
					.addTextBody("working_days",
							"2026-05-14,2026-05-15,2026-05-16,2026-05-17,2026-05-18,2026-05-19,2026-05-20,2026-05-21,2026-05-22")
					.addTextBody("max_fixing_time", "30600").addTextBody("user_persona_id", "17")

					.build();

			patchRequest.setEntity(entity);

			// =========================
			// EXECUTE
			// =========================

			client.execute(patchRequest, response -> {

				int statusCode = response.getCode();

				String responseBody = EntityUtils.toString(response.getEntity());

				System.out.println("Status Code : " + statusCode);

				System.out.println("Response : " + responseBody);

				return null;
			});

			client.close();

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	/**
	 * @param userId
	 * @return
	 * @throws Exception
	 */

	private static List<String> getUserIdFromDumpIFile() throws Exception {

		// ============================
		// STEP 2 : Read usersDump.txt
		// ============================

		List<String> usersFromDump = new ArrayList<String>();

		BufferedReader reader = new BufferedReader(new FileReader("src/com/test/practice/usersDump.txt"));

		String line;

		while ((line = reader.readLine()) != null) {

			// Skip empty lines
			if (line.trim().isEmpty()) {
				continue;
			}

			// Split by tab
			String[] parts = line.split("\\t");

			// User ID is second column
			String fileUserId = parts[1].trim();

			usersFromDump.add(fileUserId);

		}

		reader.close();
		return usersFromDump;
	}

	/**
	 * Get the list of users to compare froma cross hubs
	 */
	private static List<Users> getUsersListAcrossHub() {
		try {

			String apiUrl = "https://logistiqauthlive.logistiq.io/auth/api/v1/users/"
					+ "?uid=lLugnKwt0YPxdoT07MgiUdKJAIo2" + "&page_size=500" + "&page=1";

			URL url = new URL(apiUrl);

			HttpURLConnection connection = (HttpURLConnection) url.openConnection();

			// HTTP Method
			connection.setRequestMethod("GET");

			// Headers

			connection.setRequestProperty("Content-Type", "application/json");

			connection.setRequestProperty("Origin", "https://shipping.logistiq.io");

			connection.setRequestProperty("User-Agent", "Mozilla/5.0");
			connection.setRequestProperty("Authorization", "Bearer " + token);

			connection.setRequestProperty("Accept", "*/*");

			System.out.println("========== REQUEST ==========");

			System.out.println("Request Method : " + connection.getRequestMethod());

			System.out.println("Request URL : " + apiUrl);

			System.out.println("\nHeaders:");

			connection.getRequestProperties().forEach((key, value) -> {
				System.out.println(key + " : " + value);
			});

			System.out.println("================================");

			// Response Code
			int responseCode = connection.getResponseCode();

			System.out.println("Response Code : " + responseCode);

			// Read Response
			BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

			String line;
			StringBuilder response = new StringBuilder();

			while ((line = reader.readLine()) != null) {
				response.append(line);
			}

			reader.close();

			System.out.println("Response Body:");
			System.out.println(response);

			String responseBody = response.toString();
			JSONObject jsonResponse = new JSONObject(responseBody);

			JSONArray resultsArray = jsonResponse.getJSONArray("results");

			Users users = new Users();
			List<Users> usersList = new ArrayList<Users>();

			for (int i = 0; i < resultsArray.length(); i++) {

				JSONObject userObject = resultsArray.getJSONObject(i);

				int id = userObject.getInt("id");

				String name = userObject.getString("name");

				String userId = userObject.getString("user_id");

				int warehouse = userObject.getInt("warehouse");
				String email = userObject.getString("email");
				users = new Users(id, name, userId, warehouse, email);
				usersList.add(users);
			}
			return usersList;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}