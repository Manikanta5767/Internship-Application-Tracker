package backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;



class InternshipApplicationTest {

	@Test
	void shouldUpdateApplicationStatus() {
		InternshipApplication app1 = new InternshipApplication("Amazon", "Applied");

		app1.setStatus("Interview");

		assertEquals("Interview", app1.getStatus());
	}

	@Test 
	void shouldCheckIfApplicationExists() {
		InternshipApplication microsft = new InternshipApplication("Microsoft", "Offer");

		Optional<InternshipApplication> existing = Optional.of(microsft);

		Optional<InternshipApplication> missing = Optional.empty();

		assertTrue(existing.isPresent());

		assertFalse(missing.isPresent());
	}
}
