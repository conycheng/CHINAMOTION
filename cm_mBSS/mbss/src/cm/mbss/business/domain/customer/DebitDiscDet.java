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

public class DebitDiscDet implements java.io.Serializable {
  public String fee_type;
  public Float amount ;
  public Float disc_amount ;
  public String disc_man;
  public String memo;
  public Float unit_price;
  public String unit;
  public Integer quantity;

  public DebitDiscDet() {
  }
}