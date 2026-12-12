package game;

/**
 * <p>Title: times digital</p>
 * <p>Description: J2EE app</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */

public class statusManager {

  private  static statusManager pManager=null;
  private java.util.Hashtable hash;

  private statusManager()
  {
    hash=new java.util.Hashtable ();
  }
  /**
   * 获得唯一实例
   * @return 唯一实例
   */
  public synchronized static statusManager getInstance()
  {
    if(pManager==null)
      pManager=new statusManager();
    return pManager;
  }
  /**
   * 保存一个status
   * @param user 一个status
   */
  public void saveStatus(status user)
  {
    String mobile=user.mobile;
    hash.put(mobile,user);
  }
  /**
   * 删除一个status
   * @param mobile status的手机号码
   */
  public void deleteStatus(String mobile)
  {
    hash.remove(mobile);
  }
  /**
   * 取得一个status
   * @param mobile 需取得的手机号
   * @return 一个status
   */
  public status getStatus(String mobile)
  {
    Object obj=hash.get(mobile);
    if(obj==null)
      return null;
    return (status)obj;
  }

}