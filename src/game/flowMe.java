package game;

/**
 * <p>Title: times digital</p>
 * <p>Description: J2EE app</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */
import snaq.db.ConnectionPoolManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.io.DataInputStream;
import com.inet.tds.TdsDriver;

public class flowMe  extends Thread
{
  String in=null;
  String mobile=null;
  Connection conn=null;
  ResultSet rs=null;
  PreparedStatement pstm=null;
  public flowMe(String mobile,String in)
  {
   this.in=in;
   this.mobile=mobile;
  }
  public void run()
  {
   status  sta= statusManager.getInstance().getStatus(mobile);
   String uin=in.toUpperCase();
   if ((uin.toUpperCase().equals("PLAY")|| uin.toUpperCase().equals("M")) && sta==null )
   {
     //if(!checkUser()) Modify by fyp
     if (!checkUser())
     {
       send.SendTO(mobile,"请输入你的呢称:");
       setUserStatus(1);
     }
     else
     {
       instructionExplain();
     }
     return;
   }

   if(sta!=null && sta.status==1 )
   {
     insertNick(in);
     instructionExplain();
   }
   if(sta!=null && sta.status==2)
   {
     if (uin.equals("M"))// 指令说明
     {
      instructionExplain();
     }
     else if(uin.equals("Q"))//游戏简介
     {
      introduce();
     }
     else if (uin.equals("N"))// 修改呢称
     {
       String s=new String("请输入你的呢称:");
       send.SendTO(mobile,s);
       setUserStatus(3);
     }
     else if(uin.equals("S"))//开始游戏
     {
       startGame(in,sta);

     }
     else if(uin.equals("C"))//继续游戏
     {
        startGame(in,sta);
     }
     else if(uin.equals("P"))// 积分查询
     {
        searchGrade();
     }
     else if (uin.equals("PR"))//积分规则
     {
        searchRule();
     }
     else if (uin.equals("R"))//排行榜规则
     {
        searchList();
     }
     else
     {
       instructionExplain();
     }
     return;
   }
   if (sta!=null && sta.status==3)
    {
     changeNick(in);
     return;
    }
  if (sta!=null && sta.status==4)
   {
     Conform(in,sta);
     return;
   }

  }
  /**
   * 判断答案
   * @param i
   */

   public void Conform(String s,status sta)
   {
     String ts=s.trim();
     String b=null;
     if (ts.equals("1"))
     {
      b="YES";
     }
     else if(ts.equals("2") )
     {
      b="NO";
     }
     else
      b="xx";
     ts=null;
     if (b.equals(sta.qkey.trim()  ))
     {
      ts="您答对了!\n下一题\n";

    try
     {
     conn= ConnectionPoolManager.getInstance().getConnection("service");
     pstm=conn.prepareStatement("select sum from flowme_sum where mobile=?") ;
     pstm.setString(1,mobile);
     rs=pstm.executeQuery() ;
     int sum=0;
     if (rs.next() )
       sum=rs.getInt("sum");

     try{rs.close(); }catch(Exception ee){}
     try{pstm.close();}catch(Exception ex){}
     pstm=conn.prepareStatement("update  flowme_sum set sum=?+10,qno=? where  mobile=?") ;
     pstm.setInt(1,sum);
     pstm.setInt(2,sta.qno++);
     pstm.setString(3,mobile) ;
     if( pstm.execute() )
      System.out.println("update failed.");
     else
      System.out.println("update successful.");

    }catch(Exception e){e.printStackTrace();}
    finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }

     }
     else
     {
      ts="您答错了!\n下一题\n";
     }
     startGame(ts,sta);

   }
 /**
  * 开始游戏
  * @return
  */
  public void startGame(String sin,status sta)
  {
    try
    {
      conn= ConnectionPoolManager.getInstance().getConnection("service");
      if (sta.qno==0)
      {
        pstm=conn.prepareStatement("select * from flowme_sum where mobile = ?");
        pstm.setString(1,mobile) ;
        rs= pstm.executeQuery() ;
        if(rs.next() )
        {
          sta.qno=rs.getInt("qno")+1;
        }
        else
        {
          sta.qno++;
        }
      }
      try{rs.close();}catch(Exception e){}
      try{pstm.close();}catch(Exception e){}
      pstm=conn.prepareStatement("select * from flowme where id = ?");
      pstm.setInt(1,sta.qno) ;
      rs= pstm.executeQuery() ;
      String s=null;
      if (rs.next())
      {
       sta.qno=rs.getInt("id");
       if (sin.equals("s")||sin.equals("S")  )
        s=new String(rs.getString("question").getBytes() ,"GB2312") ;
       else
        s=sin+new String(rs.getString("question").getBytes() ,"GB2312") ;
       sta.qkey =rs.getString("qkey");

      }
      else
      {
       s=sin+"暂时无题!";
      }
      s= s.concat("\n1.对 2.错\n请回复数字\nM 指令说明");
      sta.status=4;
      send.SendTO(mobile,s);
      setUserStatus(sta);
    }catch(Exception e){e.printStackTrace();}
    finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }
  }
  /**
   * 更新用户呢称
   * @return
   */
  public void insertNick(String s)
  {
    try
     {
     conn= ConnectionPoolManager.getInstance().getConnection("service");
     pstm=conn.prepareStatement("insert into flowme_sum(mobile,nick) values(?,?)") ;
     pstm.setString(1,mobile) ;
     pstm.setString(2,s) ;
     if( pstm.executeUpdate() <=0 )
      System.out.println("Insert successful.");
     else
      System.out.println("Insert failed.");

    }catch(Exception e){e.printStackTrace();}
    finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }
  }
  /**
   * 检查用户是否登陆过
   */
  public boolean checkUser()
  {
    try
    {
      conn= ConnectionPoolManager.getInstance().getConnection("service");
      pstm=conn.prepareStatement("select * from flowme_sum where mobile = ?");
      pstm.setString(1,mobile) ;
      rs= pstm.executeQuery() ;
      boolean rtn = rs.next();
      System.out.println(rtn);
      return rtn;
    }catch(Exception e){e.printStackTrace();
                        return false;}
    finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }
  }

  /**
   * 改变呢称
   */
  public void changeNick(String s)
  {
  try
   {
    conn= ConnectionPoolManager.getInstance().getConnection("service");
     pstm=conn.prepareStatement("update  flowme_sum set nick = ? where mobile = ?");
     pstm.setString(1,s);
     pstm.setString(2,mobile);
     if( pstm.execute() )
      System.out.println("Update successful.");
     else
      System.out.println("Update failed.");
      setUserStatus(2);
      send.SendTO(mobile,"呢称修改成功!\nS. 开始游戏\nM. 指令说明");
   }catch(Exception e){e.printStackTrace();}
   finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }
  }
  /**
   * 指令说明
   */
  public void  instructionExplain()
  {
       String s =new String ("M. 指令说明\nQ. 游戏简介\nN. 登记代号\nS. 开始游戏\nC. 继续游戏\nP. 积分查询\nPR.积分规则\nR. 排行榜查询\n");
       send.SendTO(mobile,s) ;
       setUserStatus(2);
  }
  /**
   * 游戏介绍
   */
  public void introduce()
  {
       String s =new String ("行动性爱学分为一测验你对各项性知识了解多少的简讯游戏！想知道你的性知识能得几分吗？赶快挑战一下吧!\n按S.开始游戏\nM.指令说明");
       send.SendTO(mobile,s) ;
       setUserStatus(2);
  }

  /**
   * 积分查询
   * @return
   */
   public void searchGrade()
   {
    try
    {
      conn= ConnectionPoolManager.getInstance().getConnection("service");
      pstm=conn.prepareStatement("select * from flowme_sum where mobile = ?");
      pstm.setString(1,mobile) ;
      rs= pstm.executeQuery() ;
      String s;
      if (rs.next() )
      {
       s=new String("亲爱的"+ rs.getString("nick")+",你好您目前的总积分为"+rs.getInt("sum") +"分，继续加油喔！你将有机会获\n得奖品!\nS. 开始游戏\nM. 指令说明");
      }
      else
      {
       s=new String("亲爱的,暂时未找到你的记录!");
      }
      send.SendTO(mobile,s);
      setUserStatus(2);

    }catch(Exception e){e.printStackTrace();}
    finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }
   }
   /**
    * 积分规则
    * @return
    */
    public void searchRule()
    {
       String s =new String ("积分规则：\n每答对一题，可获得一分，若一天内累积答对10题可再获得10分，20题-30分, 30题-60分, 40题-100分, 50题-150分.\n");
       send.SendTO(mobile,s) ;
       setUserStatus(2);
    }
    /**
     * 排行榜查询
     * @return
     */
 public void searchList()
    {
   try
     {
      String s = new String("行动性爱学分排行榜：\n");
      conn= ConnectionPoolManager.getInstance().getConnection("service");
      pstm=conn.prepareStatement("select nick  from flowme_sum order by sum desc limit 6");
      rs= pstm.executeQuery() ;
      int i=1;
      while (rs.next() )
      {
          s = s + "第"+i+"名:"+rs.getString("nick")+"\n" ;
       i++;
      }
      System.out.println(s.toString());
      send.SendTO(mobile,s);

      setUserStatus(2);

    }catch(Exception e){e.printStackTrace();}
    finally
    {
     try{rs.close();}catch(Exception e){}
     try{pstm.close();}catch(Exception e){}
     try{ConnectionPoolManager.getInstance().freeConnection("service",conn) ;}catch(Exception e){}
    }
    }

    /**
     * 设用户状态
     * @param args
     */
     public void setUserStatus(int i)
     {
       status st=new status();
       st.mobile =mobile;
       st.status=i;
       statusManager.getInstance().saveStatus(st);
     }
    /**
     * 设用户状态
     * @param args
     */
     public void setUserStatus(status sta)
     {
       statusManager.getInstance().saveStatus(sta);
     }


  public static void main(String args[])
  {
    try{
          flowMe fm;
			boolean isValid = true;
			if (args[0]==null || args[0].equals("")){
				System.out.println("Please enter mobile number!");
				System.out.println("Please enter mobile number!");
				isValid = false;
			}
			if (args[1]==null || args[1].equals("")){
				System.out.println("Please enter correct game code!");
				isValid = false;
			}
			if (isValid){
			    fm=new flowMe(args[0],args[1]);
                            fm.start();
                             boolean b=true;
                              while (b)
                              {
                                DataInputStream   in=new DataInputStream(System.in );
                                String s=in.readLine();
                                if (s.equals("EXIT") )
                                b=false;
                                fm=new flowMe(args[0],s);
                                fm.start();

                          }
			}
		}catch (Exception e){
		 System.out.println("flowMe   mobile PLAY");
		}


  }




}