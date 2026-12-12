/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package mlogic;


public class Common
{

    public Common()
    {

    }

    public static int ByteToInt(byte mybyte)
    {
        return mybyte;
    }

    public static byte IntToByte(int i)
    {
        return (byte)i;
    }

    public static int BytesToInt(byte mybytes[])
    {
        return ((0xff & mybytes[0]) << 8) + mybytes[1];
    }

    public static byte[] IntToBytes(int i)
    {
        byte mybytes[] = new byte[2];
        mybytes[1] = (byte)(0xff & i);
        mybytes[0] = (byte)((0xff00 & i) >> 8);
        return mybytes;
    }

    public static byte[] IntToBytes4(int i)
    {
        byte mybytes[] = new byte[4];
        mybytes[3] = (byte)(0xff & i);
        mybytes[2] = (byte)((0xff00 & i) >> 8);
        mybytes[1] = (byte)((0xff0000 & i) >> 16);
        mybytes[0] = (byte)((0xff000000 & i) >> 24);
        return mybytes;
    }
    public static byte[] IntToBytes3(int i)
    {
        byte mybytes[]=new byte[3];
        mybytes[2]=(byte)(0xff & i);
        mybytes[1]=(byte)((0xff00 & i) >> 8);
        mybytes[0]=(byte)((0xff0000 & i) >>16);
        return mybytes;
    }
    public static void IntToBytes4(int i, byte mybytes[])
    {
        mybytes[3] = (byte)(0xff & i);
        mybytes[2] = (byte)((0xff00 & i) >> 8);
        mybytes[1] = (byte)((0xff0000 & i) >> 16);
        mybytes[0] = (byte)(int)(((long)0xff000000 & (long)i) >> 24);
    }

    public static long BytesToLong(byte mybytes[])
    {
        return ((long)255 & (long)mybytes[0]) << 24 | ((long)255 & (long)mybytes[1]) << 16 | ((long)255 & (long)mybytes[2]) << 8 | (long)mybytes[3];
    }

    public static int Bytes4ToInt(byte mybytes[])
    {
        return (0xff & mybytes[0]) << 24 | (0xff & mybytes[1]) << 16 | (0xff & mybytes[2]) << 8 | 0xff & mybytes[3];
    }

    public static byte[] LongToBytes(long l)
    {
        byte mybytes[] = new byte[4];
        mybytes[3] = (byte)(int)((long)255 & l);
        mybytes[2] = (byte)(int)(((long)65280 & l) >> 8);
        mybytes[1] = (byte)(int)(((long)0xff0000 & l) >> 16);
        mybytes[0] = (byte)(int)(((long)0xff000000 & l) >> 24);
        return mybytes;
    }

    public static int getRandomInt()
    {
        Double doub = new Double(Math.random() * (double)-1);
        return doub.intValue();
    }

    public static void BytesCopy(byte source[], byte dest[], int sourcebegin, int sourceend, int destbegin)
    {
        int j = 0;
        for(int i = sourcebegin; i <= sourceend; i++)
        {
//            System.out.println("j= "+j+"; i= " + i);
            dest[destbegin + j] = source[i];
            j++;
        }

    }
  public static String getTimeStamp()
  {
    java.text.SimpleDateFormat format=new java.text.SimpleDateFormat("MMddHHmmss");
    return format.format(java.util.Calendar.getInstance().getTime());
  }

  static  void debug(String s)
  {
    System.out.println(s);
  }

}
