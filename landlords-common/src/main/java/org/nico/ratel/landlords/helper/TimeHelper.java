package org.nico.ratel.landlords.helper;

/** 
 * 
 * @author nico
 * @version createTime: 2018-11-04 18:29:32
 */

public class TimeHelper {

	public static void sleep(long millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException ignored) {
		}
	}
}
