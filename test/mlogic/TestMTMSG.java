/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package mlogic;

import junit.framework.*;

public class TestMTMSG
    extends TestCase {
  private MTMSG mTMSG = null;

  public TestMTMSG(String name) {
    super(name);
  }

  protected void setUp() throws Exception {
    super.setUp();
    /**@todo verify the constructors*/

  }

  protected void tearDown() throws Exception {
    mTMSG = null;
    super.tearDown();
  }

  public void testMTMSG() {
    byte[] body = "1392371455800009999999999xxxxx中国共产主义青年团中央委员会中国共产主义青年团中央委员会中国共产主义青年团中央委员会中国共产主义青年团中央委员会中国共产主义青年团中央委员会pppppp".getBytes() ;
    System.out.print(body.length );
    mTMSG = new MTMSG(body);
    /**@todo fill in the test code*/
  }

}
