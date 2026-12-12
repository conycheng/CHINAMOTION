/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import java.awt.event.*;
public class DemoUI extends Frame implements ActionListener
{
    public String server_ip ; 
    public String server_port ; 
    static CardLayout cardLayout;
    static DemoUI  aUI ; 
    UASDemo aPanel ; 
    public void actionPerformed(ActionEvent e){
        this.setCursor(Cursor.WAIT_CURSOR);
        Object src = e.getSource();
        try {
            if(src == item1){
                cardLayout.show(aUI, "conf");
              }else if( src == item2){
                
                cardLayout.show(aUI, "demo");
                //aPanel.initConnection();
            }else if( src == item3) {
                System.exit(0);
            }
        }catch(Exception ee) {
            System.out.println(ee.getMessage());
            ee.printStackTrace();
        }finally {
            this.setCursor(Cursor.DEFAULT_CURSOR);
        }
    }
    public static void main(String[] str) {
        aUI = new DemoUI();
        
        cardLayout =(CardLayout)aUI.getLayout();
        cardLayout.show(aUI, "demo");
        
        aUI.setSize(800,600);
        aUI.show();
        
    }
    
    
    DemoUI(){
        this.setTitle("深圳之窗统一用户管理系统--演示中心");
        this.addWindowListener(new WindowASys());
        this.setLayout(new CardLayout(5,5));
        aPanel = new UASDemo(this);
        this.add("demo",aPanel);
        
        ServerConf conf = new ServerConf(this);
        this.add("conf",conf);
        
        MenuBar mb = new MenuBar();
        this.setMenuBar(mb);

        Menu m1=new Menu("测试中心"); 
        Menu m2=new Menu("帮助"); 
        
        item1 = new MenuItem("服务器配置");
        item1.addActionListener(this);
        item2 = new MenuItem("测试");
        item2.addActionListener(this);
        item3 = new MenuItem("退出");
        item3.addActionListener(this);
        m1.add(item1);
        m1.add(item2);
        m1.insertSeparator(2);
        m1.add(item3);
        
        MenuItem item4 =new MenuItem("关于"); 
        m2.add(item4);
        mb.add(m1);
        mb.setHelpMenu(m2);
        
        
        
    }
        
        MenuItem item1;
        MenuItem item2;
        MenuItem item3;
    
    class WindowASys extends WindowAdapter{
        public void windowClosing(WindowEvent e){
            System.exit(0);
        }
    }
}