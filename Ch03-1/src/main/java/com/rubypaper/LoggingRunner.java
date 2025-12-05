package com.rubypaper;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LoggingRunner implements ApplicationRunner {

	@Override
		public void run(ApplicationArguments args) throws Exception {
			log.trace("TRACE LOG MSG");
			log.debug("DEBUG LOG MSG");
			log.info("INFO LOG MSG");
			log.warn("WARN LOG MSG");
			log.error("ERROR LOG MSG");
		}
}
