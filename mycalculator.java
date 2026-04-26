import java.awt.*;
import java.awt.event.*;

 public class mycalculator extends Frame
{
    public mycalculator()
    {
        setTitle("MyNote");
        setSize(400,400);
        setLayout(null);
        setVisible(true);
    }
}

class ex implements ActionListener
{
    TextField t1;
    String str="", str1="";
    char op;

    Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15,b16,b17,b18;

    ex()
    {
        myfrm obj=new myfrm();

        t1=new TextField();
        t1.setBounds(100,50,200,40);
        obj.add(t1);

        b1=new Button("-");
        b2=new Button("+");
        b3=new Button("*");
        b4=new Button("/");
        b5=new Button("%");
        b6=new Button("=");

        b7=new Button("1");
        b8=new Button("2");
        b9=new Button("3");
        b10=new Button("4");
        b11=new Button("5");
        b12=new Button("6");
        b13=new Button("7");
        b14=new Button("8");
        b15=new Button("9");
        b16=new Button("0");
        b17=new Button(".");
	b18=new Button("clear");

        
        b1.setBounds(100,100,40,30);
        b2.setBounds(150,100,40,30);
        b3.setBounds(200,100,40,30);
        b4.setBounds(250,100,40,30);
        b5.setBounds(300,100,40,30);

        b6.setBounds(300,140,40,30);

        b7.setBounds(100,140,40,30);
        b8.setBounds(150,140,40,30);
        b9.setBounds(200,140,40,30);
	b18.setBounds(250,140,40,30);

        b10.setBounds(100,180,40,30);
        b11.setBounds(150,180,40,30);
        b12.setBounds(200,180,40,30);

        b13.setBounds(100,220,40,30);
        b14.setBounds(150,220,40,30);
        b15.setBounds(200,220,40,30);

        b16.setBounds(150,260,40,30);
        b17.setBounds(200,260,40,30);

        
        obj.add(b1);
        obj.add(b2);
        obj.add(b3); 
	obj.add(b4); 
	obj.add(b5);
        obj.add(b6);

        obj.add(b7); 
	obj.add(b8); 
	obj.add(b9);
        obj.add(b10); 
	obj.add(b11); 
	obj.add(b12);
        obj.add(b13); 
	obj.add(b14); 
	obj.add(b15);
        obj.add(b16); 
	obj.add(b17);
	obj.add(b18);

        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);

        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b10.addActionListener(this);
        b11.addActionListener(this);
        b12.addActionListener(this);
        b13.addActionListener(this);
        b14.addActionListener(this);
        b15.addActionListener(this);
        b16.addActionListener(this);
        b17.addActionListener(this);
	b18.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        
        if(e.getSource()==b7){ 
	str+="1"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b8){
         str+="2"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b9)
	{ str+="3"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b10)
	{ str+="4"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b11)
	{ str+="5"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b12)
	{ str+="6"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b13)
	{ str+="7"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b14)
	{ str+="8"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b15)
	{ str+="9"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b16)
	{ str+="0"; 
	t1.setText(str); 
	}
        else if(e.getSource()==b17)
	{ str+=".";
	 t1.setText(str); 
	}else if(e.getSource()==b18)
	{ str+="";
	 t1.setText(str); 
	}

        
        else if(e.getSource()==b2){ str1=str; str=""; op='+'; }
        else if(e.getSource()==b1){ str1=str; str=""; op='-'; }
        else if(e.getSource()==b3){ str1=str; str=""; op='*'; }
        else if(e.getSource()==b4){ str1=str; str=""; op='/'; }
        else if(e.getSource()==b5){ str1=str; str=""; op='%'; }

        
        else if(e.getSource()==b6)
        {
            int x=Integer.parseInt(str);
            int y=Integer.parseInt(str1);
            int res=0;

            if(op=='+') 
	      res=y+x;
            else if(op=='-') 
		res=y-x;
            else if(op=='*')
		 res=y*x;
            else if(op=='/') 
		res=y/x;
            else if(op=='%') 
		res=y%x;

            t1.setText(Integer.toString(res));
            str="";
            str1="";
        }
    }

    public static void main(String arg[])
    {
        new ex();
    }
}