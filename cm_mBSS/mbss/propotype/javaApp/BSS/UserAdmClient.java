/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.io.*;

public class UserAdmClient {
    private final int CONN_SOC=9999;
    private final int CONN_TIMEOUT=30000;
    //private final int CONN_TIMEOUT=60000;
    private final String CONN_HOST="ntssvr";
    private java.net.Socket uac_soc;
    private InputStream istrm;
    private OutputStream ostrm;
    
    // Create instance and try to establish connection. Throws exception if error.
    public UserAdmClient() throws IOException {
        try {
            uac_soc = new java.net.Socket(CONN_HOST, CONN_SOC);
        }
        catch (IOException e) {
            System.out.println("Error connecting to UserAdminServer!");
            throw new IOException("error connecting to UserAdminServer");
        }
        try {
            istrm = uac_soc.getInputStream();
            ostrm = uac_soc.getOutputStream();
        }
        catch (IOException e) {
            System.out.println("Error getting I/O stream when connecting to UserAdminServer!");
            throw new IOException("error getting I/O stream when connecting to UserAdminServer");
        }
    }

    public UserAdmClient(String host) throws IOException {
        try {
            uac_soc = new java.net.Socket(host, CONN_SOC);
        }
        catch (IOException e) {
            System.out.println("Error connecting to UserAdminServer!");
            throw new IOException("error connecting to UserAdminServer");
        }
        try {
            istrm = uac_soc.getInputStream();
            ostrm = uac_soc.getOutputStream();
        }
        catch (IOException e) {
            System.out.println("Error getting I/O stream when connecting to UserAdminServer!");
            throw new IOException("error getting I/O stream when connecting to UserAdminServer");
        }
    }

    public void close() {
        try {
            uac_soc.close();       
        }
        catch (IOException e)  {
            System.out.println("Error closing socket to UserAdminServer");
        }
    }

    //Try to make request. Returns password if needed. Throws exception if error
    public String request(String opr, String usr, String req) throws IOException {
        int i;              // First transmit opr, usr and req
        for (i=0; i<opr.length(); i++)
            ostrm.write((int)opr.charAt(i));
        ostrm.write(10);
        for (i=0; i<usr.length(); i++)
            ostrm.write((int)usr.charAt(i));
        ostrm.write(10);
        ostrm.write((int)req.charAt(0));
        ostrm.write(10);
        java.util.Date dd = new java.util.Date();
        long stime = dd.getTime();
        long ctime = stime;
        byte buf[]=new byte[4096];
        int bufc=0, bufr;
        boolean readok = false;
        String res;
        while (ctime - stime < CONN_TIMEOUT) {
            try {java.lang.Thread.sleep(100);} catch (InterruptedException e) {}
            if (istrm.available()>0) {
                bufr = istrm.read(buf, bufc, 4096 - bufc);  //Read if available
                bufc += bufr;
            }
            res = new java.lang.String(buf, 0, 0, bufc);
            int ir;
            if ((ir = res.indexOf(String.valueOf((char) 10))) >= 0) { //Contains 1 LF
                if (ir != res.lastIndexOf(String.valueOf((char) 10))) { //Contains more than 1 LFs!
                    if (res.substring(0, 2).equals("OK")) { //request OK!
                        if (res.length()>4) return res.substring(3, res.length()-1);    //Return password.
                        else return "";
                    }
                    else if (res.substring(0, 3).equals("DUP")) {   //Duplicated!
                        throw new IOException("Duplicated user!");
                    }
                    else if (res.substring(0, 3).equals("ERR")) {   //Error!
                        throw new IOException(res.substring(4, res.length()-1));
                    }
                }
                else if (req.equals("D")) { //Delete user and only 1 line returned.
                    if (res.substring(0, 2).equals("OK")) return "";
                }
            }
            
            dd = new java.util.Date();            
            ctime = dd.getTime();
        }
        if (!readok) {
            throw new IOException("Connection to UserAdminServer timeout!");
        }
        return "";
    }
    
}
