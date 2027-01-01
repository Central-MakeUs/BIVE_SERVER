package com.centralmakeus.bive;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModuleBoundariesTests {

	@Test
	void verifiesModuleBoundaries() {
		ApplicationModules.of(BiveApplication.class).verify();
	}
}
