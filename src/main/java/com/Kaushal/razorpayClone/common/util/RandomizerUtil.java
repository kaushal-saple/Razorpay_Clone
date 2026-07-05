package com.Kaushal.razorpayClone.common.util;

import java.security.SecureRandom;
import java.util.Base64;

public class RandomizerUtil {

    private static final SecureRandom secureRandom = new SecureRandom();

    public static String randonBase64(int length){
        byte[] buf =  new byte[length];
        secureRandom.nextBytes(buf);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(buf);


    }

}
