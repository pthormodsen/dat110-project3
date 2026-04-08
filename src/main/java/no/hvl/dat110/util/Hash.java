package no.hvl.dat110.util;

/**
 * exercise/demo purpose in dat110
 * @author tdoy
 *
 */

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Hash { 
	
	private static final int MD5_BITS = 128;
	private static final BigInteger ADDRESS_SIZE = BigInteger.ONE.shiftLeft(MD5_BITS);

    public static BigInteger addressSize() { return ADDRESS_SIZE; }
    public static int bitSize() { return MD5_BITS; }


    public static BigInteger hashOf(String entity) {
		
		BigInteger hashint = null;
		
		try {
			// we use MD5 with 128 bits digest
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(entity.getBytes("UTF-8"));
			byte[] digest = md.digest();
			
			// convert the hash into hex format and then into BigInteger
			hashint = new BigInteger(1, digest);
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
			throw new RuntimeException("Unable to compute MD5 hash", e);
		}
		
		return hashint;
	}

	
	public static String toHex(byte[] digest) {
		StringBuilder strbuilder = new StringBuilder();
		for(byte b : digest) {
			strbuilder.append(String.format("%02x", b&0xff));
		}
		return strbuilder.toString();
	}

}
