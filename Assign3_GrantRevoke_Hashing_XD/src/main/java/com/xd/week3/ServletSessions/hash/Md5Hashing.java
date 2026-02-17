package com.xd.week3.ServletSessions.hash;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Md5Hashing {
	
public String getMd5(String input)
{
	
	
	  try {

          // Initalizes the MD5 Algo to do the hashing/mixing up
          MessageDigest md = MessageDigest.getInstance("MD5");

          
          //This turns the input of the data into bytes and than runs the math/algo for hashing
          byte[] messageDigest = md.digest(input.getBytes());

          // This converts the bytes into a huge number and mixes it all up
          BigInteger no = new BigInteger(1, messageDigest);

          // This than converts that hashed huge number into hexadecimal format
          String hashtext = no.toString(16);
          //This is the saftey net that will check the hex data and if the string is too short it will ad 0's until 32 digits
          while (hashtext.length() < 32) {
              hashtext = "0" + hashtext;
          }
          return hashtext;
      }

      // For specifying wrong message digest algorithms
      catch (NoSuchAlgorithmException e) {
          throw new RuntimeException(e);
      }
	

	
}

}
