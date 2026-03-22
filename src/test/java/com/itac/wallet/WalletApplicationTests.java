package com.itac.wallet;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class WalletApplicationTests {
	@Autowired
	private MockMvc mockMvc;

	@Test
	void testDepositSuccess() throws Exception {

		String request = """
			{
				"valletId": "user1",
				"amount": 100,
				"operationType": "DEPOSIT"
			}
		""";

		mockMvc.perform(post("/api/v1/wallet")
				.contentType(MediaType.APPLICATION_JSON)
				.content(request))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true));
	}

	@Test
	void testValidationError() throws Exception {

		String request = "{}";

		mockMvc.perform(post("/api/v1/wallet")
				.contentType(MediaType.APPLICATION_JSON)
				.content(request))
				.andExpect(status().isBadRequest());
	}

	@Test
	void testInvalidEnum() throws Exception {

		String request = """
			{
				"valletId": "user1",
				"amount": 100,
				"operationType": "INVALID"
			}
		""";

		mockMvc.perform(post("/api/v1/wallet")
				.contentType(MediaType.APPLICATION_JSON)
				.content(request))
				.andExpect(status().isBadRequest());
	}

	@Test
	void testGetBalance() throws Exception {

		mockMvc.perform(get("/api/v1/wallet/user1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data.balance").exists());
	}

	@Test
	void testInvalidEndpoint() throws Exception {

		mockMvc.perform(get("/wrong-url"))
				.andExpect(status().isNotFound());
	}

	@Test
	void testWalletNotFound() throws Exception {

		mockMvc.perform(get("/api/v1/wallet/unknownUser"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.success").value(false))
				.andExpect(jsonPath("$.message").value("Wallet does not exist"));
	}

	@Test
	void testInsufficientBalance() throws Exception {

		String request = """
			{
				"valletId": "user1",
				"amount": 100000,
				"operationType": "WITHDRAW"
			}
		""";

		mockMvc.perform(post("/api/v1/wallet")
				.contentType(MediaType.APPLICATION_JSON)
				.content(request))
				.andExpect(status().isBadRequest());
	}

}
