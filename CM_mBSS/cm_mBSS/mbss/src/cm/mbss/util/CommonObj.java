/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.util;

/**
 * <p>Title: MBSS</p>
 * <p>Description: China Motion Telecom MBSS</p>
 * <p>Copyright: Copyright (c) 2002</p>
 * <p>Company: China Motion Telecom</p>
 * @author China Motion Telecom MBSS Team
 * @version 1.0
 */
import cm.util.*;
import cm.exception.*;

public class CommonObj
{

  public CommonObj()
  {
  }

  /**
   * 得到兴趣的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getInteList() throws CMException
  {
    Resultobj result = new Resultobj();
    CommonDAO dao = new CommonDAO();
    result = dao.getInteList();
    return result;
  }

  /**
   * 得到城市的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getCityList() throws CMException
  {
    Resultobj result = new Resultobj();
    CommonDAO dao = new CommonDAO();
    result = dao.getCityList();
    return result;
  }

  /**
   * 得到服务的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getServiceList() throws CMException
  {
    Resultobj result = new Resultobj();
    CommonDAO dao = new CommonDAO();
    result = dao.getServiceList();
    return result;
  }

  /**
   * 得到付款方式的字典表
   * @return Resultobj（paytype_id,paytype_name）
   * @throws CMException
   */
  public Resultobj getPayTypeList() throws CMException
  {
    Resultobj result = new Resultobj();
    CommonDAO dao = new CommonDAO();
    result = dao.getPayTypeList();
    return result;
  }

  /**
   * 得到服务包定义的字典表
   * @return Resultobj（service_id,service_id,memo）
   * 第一个是服务包的编号service_id
   * 第二个是服务包的名字service_name
   * 第三个是服务包的备注memo
   * @throws CMException
   */
  public Resultobj getServicePackList() throws CMException
  {
    Resultobj result = new Resultobj();
    CommonDAO dao = new CommonDAO();
    result = dao.getServicePackList();
    return result;
  }
  
  /**
   * 得到新生成的客户编号(cust_id)
   * @author: Walter
   * @time: 2002/12/24
   */
  public Resultobj getCustId() throws CMException
  {
    Resultobj result = new Resultobj();
    CommonDAO dao = new CommonDAO();
    result = dao.getCustId();
    return result;
  }
  
  /**
  */
  public String getSequence(String seqName) throws CMException
  {
    CommonDAO dao = new CommonDAO();
    return dao.getSequeByName(seqName) ; 
  }

}
