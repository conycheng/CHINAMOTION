/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.customer;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2002</p>
 * <p>Company: </p>
 * @author unascribed
 * @version 1.0
 */

public class TranPayDet implements java.io.Serializable {
  public Float amount ;
  public String tran_sn;
  public String paytype_code;
  public String memo;
  public TranPayDet() {
  }
}