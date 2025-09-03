package co.escuelaing.arep.microspringboot.examples;

import co.escuelaing.arep.microspringboot.annotations.RestController;
import java.util.concurrent.atomic.AtomicLong;
import co.escuelaing.arep.microspringboot.annotations.GetMapping;
import co.escuelaing.arep.microspringboot.annotations.RequestParam;
/**
 *
 * @author juan.medina-r
 */
@RestController
public class GreetingController {

	private static final String template = "Hello, %s!";
	private final AtomicLong counter = new AtomicLong();

	@GetMapping("/greeting")
	public static String greeting(@RequestParam(value = "name", defaultValue = "World") String name) {
		return "Hola " + name;
	}
}