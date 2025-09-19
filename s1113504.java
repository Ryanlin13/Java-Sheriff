import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.*;
import javax.swing.text.Style;

public class s1113504
{
    public static void main(String[] args)
    {
        Sheriff_Game APP = new Sheriff_Game();
        //Sheriff_Game APP2 = new Sheriff_Game();
    }
}

class Sheriff_Game
{
    private Sheriff_Frame frm ;
    private WinLis wlis = new WinLis();  
    private MouseMotionLis MMlis = new MouseMotionLis();
    private MouseLis Mlis = new MouseLis();
    private KeyLis Klis = new KeyLis(); 
    private Toolkit toolkit = Toolkit.getDefaultToolkit();
    private int centerX;
    private int centerY;
    private int Timer = 120; // ﹍ 120s
    private int x1 = 0; 
    private int x2 = 0; 
    private int x3 = 0;
    private int x4 = 0;
    private int x5 = 0;
    private int x6 = 0;
    private int sandx = 0;
    private int sand2x = 0;
    private int mx = 0; 
    private int my = 0; 
    private int mouseX; 
    private int mouseY; 
    private int bulletX;
    private int bulletY;
    private int health = 180;
    private short mode = 0;
    private Image PRESS_R;
    private Image emptyCursor = toolkit.getImage("Sheriff/empty.png");
    private Image bullethole = toolkit.getImage("Sheriff/empty.png");
    private Image aim_icon; 
    private Image onesOfminute_pic; // だ牧计瓜
    private Image timerDD;
    private Image tensOfSeconds_pic; // 牧⑻计瓜
    private Image onesOfSeconds_pic; // 牧计瓜
    private Image background; // background
    private Image showedMSG; // START WIN DIED
    private String MSG[] = {"START_Y", "START_W"};
    private Short MSG_no = 0; // 箇砞0 箇璸ノ 0 , 2 ㄢ计
    private Short bullet = 6; // 紆 0~6
    private Image bullets; 
    private Image cactus1;
    private Image cactus2;
    private Image cactus3;
    private Image cactus4;
    private Image cactus5;
    private Image cactus6;
    private Image sand;
    private Image OUCH;
    private Image medicine;
    private short enemy1_typeno;
    private short enemy1_no;
    private int enemy1_x;
    private int enemy1_end;
    private boolean enemy1_standing;
    private Image enemy1_Image[][] = {{toolkit.getImage("Sheriff/enemy1_stand.png"), toolkit.getImage("Sheriff/enemy1_shoot.png")},{toolkit.getImage("Sheriff/enemy1_walk1.png"), toolkit.getImage("Sheriff/enemy1_walk2.png")}};
    private short enemy2_typeno;
    private short enemy2_no;
    private int enemy2_x;
    private int enemy2_end;
    private boolean enemy2_standing;
    private Image enemy2_Image[][] = {{toolkit.getImage("Sheriff/enemy2_stand.png"), toolkit.getImage("Sheriff/enemy2_shoot.png")},{toolkit.getImage("Sheriff/enemy2_walk1.png"), toolkit.getImage("Sheriff/enemy2_walk2.png")}};
    private short enemy3_typeno;
    private short enemy3_no;
    private int enemy3_x;
    private int enemy3_end;
    private boolean enemy3_standing;
    private Image enemy3_Image[][] = {{toolkit.getImage("Sheriff/enemy3_stand.png"), toolkit.getImage("Sheriff/enemy3_shoot.png")},{toolkit.getImage("Sheriff/enemy3_walk1.png"), toolkit.getImage("Sheriff/enemy3_walk2.png")}};
    private int move1x = 4;
    private int move2x = 4;
    private int move3x = 4;
    private short enemy4_no;
    private int enemy4_x;
    private int enemy4_end;
    private boolean enemy4_reset;
    private boolean enemy4_standing;
    private boolean enemy4_moving;
    private Image enemy4_Image[] = {toolkit.getImage("Sheriff/enemy4_stand.png"), toolkit.getImage("Sheriff/enemy4_shoot.png")};
    private Rectangle enemy_HitBox[] = {new Rectangle(), new Rectangle(), new Rectangle(), new Rectangle()};
    private Rectangle enemy4_HitBox = new Rectangle();
    private Rectangle medicine_HitBox = new Rectangle();
    private Rectangle showedMSG_HitBox = new Rectangle();
    private boolean gaming = false;
    private boolean TimeCount = false;
    private boolean getMed = false;
    private boolean getshot = false;
    private boolean WIN = false;
    private boolean DEAD = false;
    private boolean BulletShot = false;
    private boolean Reload = false;
    Clip clip;
    

    public Sheriff_Game()
    {
        frm = new Sheriff_Frame("Sheriff_Game s1113504");
        frm.setLayout(new BorderLayout());

        /* 蹲瓜 */
        medicine = toolkit.getImage("Sheriff/medicine.png"); 
        PRESS_R = toolkit.getImage("Sheriff/PRESS R.png"); 
        bullets = toolkit.getImage("Sheriff/bullet.png"); 
        OUCH = toolkit.getImage("Sheriff/empty.png"); 
        aim_icon = toolkit.getImage("Sheriff/aim.png"); 
        onesOfminute_pic = toolkit.getImage("Sheriff/" + Timer/60 + ".png"); 
        timerDD = toolkit.getImage("Sheriff/DD.png"); 
        tensOfSeconds_pic = toolkit.getImage("Sheriff/" + Timer%60/10 + ".png"); 
        onesOfSeconds_pic = toolkit.getImage("Sheriff/" + Timer%60%10 + ".png"); 


        frm.setCursor(toolkit.createCustomCursor(emptyCursor, new Point(0, 0), null));
        frm.addWindowListener(wlis); /// ADD Listener 
        frm.addMouseMotionListener(MMlis); /// ADD Listener 
        frm.addMouseListener(Mlis); /// ADD Listener 
        frm.addKeyListener(Klis); /// ADD Listener 
        centerX = (toolkit.getScreenSize().width - 960) / 2;
        centerY = (toolkit.getScreenSize().height - 720) / 2;
        frm.setLocation(centerX, centerY);
        frm.setSize(960, 720); 
        frm.setVisible(true);
        centerX = 960/2;
        centerY = 720/2;

        updatescreenThread.start();
        bulletDetectThread.start();

        TimerThread.start(); /////////start
        movePicturecactus1.start();
        movePicturecactus2.start();
        movePicturecactus3.start();
        movePicturecactus4.start();
        movePicturecactus5.start();
        movePicturecactus6.start();
        enemy1Thread.start();
        enemy2Thread.start();
        enemy3Thread.start();
        enemy4Thread.start();
        enemymoveThread.start();
        enemy_actThread.start();
        movePicsand.start();
        movemedicine.start();
        game_reset();

        //game_starter();
        //game_ender()
    }

    private void game_reset()
    {
        mode = 1;
        Timer = 120;
        health = 180;
        bullet = 6;
        WIN = false;
        DEAD = false;
        MSG[0] = "START_Y";
        MSG[1] = "START_W";
        showedMSG_HitBox = new Rectangle(0,0,1,1);
        gaming = false;
        TimeCount = false;
        background = toolkit.getImage("Sheriff/background_START.png"); 
        showedMSG = toolkit.getImage("Sheriff/START_W.png"); 
        frm.setTitle(showedMSG_HitBox.getSize() + " " +  showedMSG_HitBox.getLocation());
        cactus1 = toolkit.getImage("Sheriff/cactus1.png"); 
        cactus2 = toolkit.getImage("Sheriff/cactus2.png"); 
        cactus3 = toolkit.getImage("Sheriff/cactus3.png");
        cactus4 = toolkit.getImage("Sheriff/cactus4.png");
        cactus5 = toolkit.getImage("Sheriff/cactus5.png");
        cactus6 = toolkit.getImage("Sheriff/cactus6.png");
        sand = toolkit.getImage("Sheriff/sand.png");
        mx = ((int)(Math.random()*10000)%310+290);
        my = ((int)(Math.random()*10000)%580+160);
        playSound("Sheriff/outlaw music.wav", true);
    }

    private void game_starter()
    {
        x1 = 180; // ﹍竚
        x2 = 750; // ﹍竚
        x3 = 120; // ﹍竚
        x4 = 670; // ﹍竚
        x5 = 2200;
        x6 = 1000;
        enemy1_x = 960;
        enemy2_x = 960;
        enemy3_x = 960;
        sandx = 0; // ﹍竚
        sand2x = 450; // ﹍竚
        //y = 200;  // ﹍竚
        background = toolkit.getImage("Sheriff/background_Gaming.png"); 
        showedMSG = toolkit.getImage("Sheriff/empty.png"); 
        enemy1_no = 1;
        enemy1_typeno = 1;
        enemy1_end = 500;
        enemy2_no = 1;
        enemy2_typeno = 1;
        enemy2_end = 800;
        enemy3_no = 1;
        enemy3_typeno = 1;
        enemy3_end = 300;
        enemy4_no = 0;
        enemy4_reset = true;
        enemy1_standing = false;
        enemy2_standing = false;
        enemy3_standing = false;
        enemy4_standing = false;
        WIN = false;            
        DEAD = false;

        gaming = true;
        TimeCount = true;

    }

    private void game_ender()
    {
        bullet = 6;
        gaming = false;
        TimeCount = false;
        enemy_HitBox[0].setBounds(0, 0,1,1);
        enemy_HitBox[1].setBounds(0, 0,1,1);
        enemy_HitBox[2].setBounds(0, 0,1,1);
        enemy4_HitBox.setBounds(0, 0,1,1);
        enemy1_standing = false;
        enemy2_standing = false;
        enemy3_standing = false;
        if(WIN == true)
        {
            MSG[0] = "YOU WIN";
            MSG[1] = "YOU WIN";
            playSound("Sheriff/yay.wav");
            showedMSG = toolkit.getImage("Sheriff/YOU WIN.png"); 
            background = toolkit.getImage("Sheriff/background_WIN.png"); 
        }
        else if(DEAD == true)
        {
            MSG[0] = "YOU DIED";
            MSG[1] = "YOU DIED";
            //playSound("Sheriff/U DEAD.wav");
            showedMSG = toolkit.getImage("Sheriff/YOU DIED.png"); 
            background = toolkit.getImage("Sheriff/background_DIED.png"); 

        }
    }

    Thread updatescreenThread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                    frm.repaint(); 
                    try {
                        Thread.sleep(14); // 70碫
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                    if(health <= 0 && DEAD == false)
                    {
                        DEAD = true;
                        game_ender(); 
                        playSound("Sheriff/U DEAD.wav");                       
                    }

                }
            }
        });
    Thread enemy1Thread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {   try {
                        Thread.sleep(7); 
                    }catch (InterruptedException e) {    e.printStackTrace();    }
                    while(TimeCount == true)
                    {   
                        if(enemy1_standing == false && enemy1_x <= enemy1_end )
                        {
                            enemy1_typeno = 0;
                            enemy1_standing = true;
                            enemy1_no = 0;
                        }
                        try {
                            Thread.sleep(3); 
                            if(enemy1_standing == false)
                            {
                                enemy1_no = (short)(++enemy1_no % 2);
                                
                                Thread.sleep(100); 
                            }
                            else 
                            {
                                long waitTime = ((int)(Math.random()*10000)%4000+1000)/6;
                                Thread.sleep(waitTime); 
                                if(enemy1_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy1_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy1_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy1_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy1_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy1_standing == false)
                                    continue;
                                System.out.println(enemy1_standing);
                                System.out.println(waitTime + "enemy1_shoot");
                                getshot = true;
                                enemy1_no = 1;
                                enemy1_no = 1;
                                enemy1_no = 1;
                            }
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                    }
                }
            }
        });
    Thread enemy2Thread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {   try {
                        Thread.sleep(7); 
                    }catch (InterruptedException e) {    e.printStackTrace();    }
                    while(TimeCount == true)
                    {   
                        if(enemy2_standing == false && enemy2_x <= enemy2_end )
                        {
                            enemy2_typeno = 0;
                            enemy2_standing = true;
                            enemy2_no = 0;
                        }
                        try {
                            Thread.sleep(3); 
                            if(enemy2_standing == false)
                            {
                                enemy2_no = (short)(++enemy2_no % 2);
                                
                                Thread.sleep(100); 
                            }
                            else
                            {
                                long waitTime = ((int)(Math.random()*10000)%5000+1000)/6;
                                Thread.sleep(waitTime); 
                                if(enemy2_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy2_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy2_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy2_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy2_standing == false)
                                    continue;
                                Thread.sleep(waitTime); 
                                if(enemy2_standing == false)
                                    continue;
                                System.out.println(enemy2_standing);
                                System.out.println(waitTime + "enemy2_shoot");
                                getshot = true;
                                enemy2_no = 1;
                                enemy2_no = 1;
                                enemy2_no = 1;
                            }
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                    }
                }
            }
        });
        Thread enemy3Thread = new Thread(
            new Runnable()
            {
                public void run()
                {
                    while (true) 
                    {   try {
                            Thread.sleep(7); 
                        }catch (InterruptedException e) {    e.printStackTrace();    }
                        while(TimeCount == true)
                        {   
                            if(enemy3_standing == false && enemy3_x <= enemy3_end )
                            {
                                enemy3_typeno = 0;
                                enemy3_standing = true;
                                enemy3_no = 0;
                            }
                            try {
                                if(enemy3_standing == false)
                                {
                                    enemy3_no = (short)(++enemy3_no % 2);
                                    //System.out.println("enemy3_no" + enemy3_no);
                                    Thread.sleep(100); 
                                }
                                else
                                {
                                    long waitTime = ((int)(Math.random()*10000)%5000+1000)/6;

                                    Thread.sleep(waitTime); 
                                    if(enemy3_standing == false)
                                        continue;
                                    Thread.sleep(waitTime); 
                                    if(enemy3_standing == false)
                                        continue;
                                    Thread.sleep(waitTime); 
                                    if(enemy3_standing == false)
                                        continue;
                                    Thread.sleep(waitTime); 
                                    if(enemy3_standing == false)
                                        continue;
                                    Thread.sleep(waitTime); 
                                    if(enemy3_standing == false)
                                        continue;
                                    Thread.sleep(waitTime); 
                                    if(enemy3_standing == false)
                                        continue;
                                    System.out.println(enemy3_standing);
                                    System.out.println(waitTime + "enemy3_shoot");
                                    getshot = true;
                                    enemy3_no = 1; 
                                    enemy3_no = 1; 
                                    enemy3_no = 1; 
                                }
                            }
                            catch (InterruptedException e) {    e.printStackTrace();    }
                        }
                    }
                }
            });
        Thread enemy4Thread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {   try {
                        Thread.sleep(7); 
                    }catch (InterruptedException e) {    e.printStackTrace();    }
                    while(TimeCount == true)
                    {   
                        try {
                        if(enemy4_reset)
                        {
                            enemy4_x = -500;
                            long waitTime = ((int)(Math.random()*10000)%4000+8000);
                            Thread.sleep(waitTime); 
                            int C = ((int)(Math.random()*10000)%2);
                            if(C == 0)
                            {
                                enemy4_x = 1010;
                                enemy4_moving = false;
                                enemy4_end = 630;
                                enemy4_reset = false;
                            }
                            else
                            {
                                enemy4_x = -300;
                                enemy4_moving = true;
                                enemy4_end = 10;
                                enemy4_reset = false;
                            }
                            enemy4_standing = false;
                        }
                        else if(enemy4_standing)
                        {
                            long waitTime = ((int)(Math.random()*10000)%3000+1000);
                            Thread.sleep(waitTime); 
                            if(enemy4_standing == false)
                                continue;
                            System.out.println(enemy4_standing);
                            System.out.println(waitTime + "enemy4_shoot");
                            getshot = true;
                            enemy4_no = 1;
                            enemy4_no = 1;
                            enemy4_no = 1;
                        }
                        else if (enemy4_standing == false && enemy4_moving == false)
                        {
                            enemy4_x -= 1;
                            if(enemy4_x <= enemy4_end)
                            {
                                enemy4_standing = true;
                            }
                        }
                        else if (enemy4_standing == false && enemy4_moving == true)
                        {
                            enemy4_x += 1;
                            if(enemy4_x >= enemy4_end)
                            {
                                enemy4_standing = true;
                            }
                        }
                        else
                        {
                            System.out.println("?????????");
                        }
                        
                            Thread.sleep(11); 
                        }catch (InterruptedException e) {    e.printStackTrace();    }
                    }
                }
            }
        });
    Thread enemymoveThread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {   
                    while (TimeCount == true)
                    {                 
                        enemy4_HitBox.setBounds(enemy4_x, 377,360, 337);  
                        enemy_HitBox[0].setBounds(enemy1_x, 230,120,200);
                        if(enemy1_standing == false)
                            /*{if(enemy1_x >750)*/ enemy1_x -= move1x;//} /////////////////////////////////////
                        else
                            enemy1_x -= 1;

                        if (enemy1_x + 130 <= 0)
                        {
                            int NEWX = 1050;
                            NEWX += ((int)(Math.random()*10000)%400);
                            enemy1_x = NEWX;
                            NEWX = 400;
                            NEWX += ((int)(Math.random()*10000)%200);
                            enemy1_end = NEWX;
                            enemy1_typeno = 1;
                            enemy1_standing = false;
                        }
                        if(enemy1_x > enemy1_end )
                        {
                            enemy1_typeno = 1;
                            enemy1_standing = false;
                        }
                        enemy_HitBox[1].setBounds(enemy2_x, 330,125,240);
                        if(enemy2_standing == false)
                            /*{if(enemy1_x >750)*/ enemy2_x -= move2x; //}
                        else
                            enemy2_x -= 1;
                        if (enemy2_x + 130 <= 0)
                        {
                            int NEWX = 1050;
                            NEWX += ((int)(Math.random()*10000)%400);
                            enemy2_x = NEWX;
                            NEWX = 400;
                            NEWX += ((int)(Math.random()*10000)%400);
                            enemy2_end = NEWX;
                            enemy2_typeno = 1;
                            enemy2_standing = false;
                        }
                        if(enemy2_x > enemy2_end )
                        {
                            enemy2_typeno = 1;
                            enemy2_standing = false;
                        }
                        enemy_HitBox[2].setBounds(enemy3_x, 450,150,250);
                        if(enemy3_standing == false)
                            /*{if(enemy1_x >750)*/ enemy3_x -= move3x; //}
                        else
                            enemy3_x -= 1;
                        if (enemy3_x + 130 <= 0)
                        {
                            int NEWX = 1050;
                            NEWX += ((int)(Math.random()*10000)%400);
                            enemy3_x = NEWX;
                            NEWX = 250;
                            NEWX += ((int)(Math.random()*10000)%400);
                            enemy3_end = NEWX;
                            enemy3_typeno = 1;
                            enemy3_no = 1;
                            enemy3_standing = false;
                        }
                        if(enemy3_x > enemy3_end )
                        {
                            enemy3_typeno = 1;
                            enemy3_standing = false;
                        }

    
                        try {
                            Thread.sleep(22); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                    }
                    try {
                        Thread.sleep(5);
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                    
                }
            }
        });
    
    Thread enemy_actThread = new Thread(
    new Runnable()
    {
        public void run()
        {
            while (true) 
            {
                try {
                    Thread.sleep(7); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                while (TimeCount == true)
                {
                    try {
                        Thread.sleep(10); 
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }

                    if(getshot == true)
                    {
                        playSound("Sheriff/UgetShot.wav");
                        health-= 30;
                        getshot = false;

                        try {
                            Thread.sleep(20); 
                            OUCH = toolkit.getImage("Sheriff/OUCH.png"); 
                            Thread.sleep(60); 
                            OUCH = toolkit.getImage("Sheriff/empty.png"); 
                            Thread.sleep(20); 
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        enemy1_no = 0; 
                        enemy2_no = 0; 
                        enemy3_no = 0; 
                        enemy4_no = 0; 
                    }
                }
                
            }
        }
    });

    Thread movePicturecactus1 = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    x1 -= 1; 

                    if (x1 + 214 <= 0)
                    {
                        cactus1 = toolkit.getImage("Sheriff/empty.png"); 
                        x1 = 960;
                        long waitTime = ((int)(Math.random()*10000)%3000+2000);
                        System.out.println(waitTime);
                        try {
                            Thread.sleep(waitTime); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        cactus1 = toolkit.getImage("Sheriff/cactus1.png"); 
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5);
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movePicturecactus2 = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    x2 -= 1; 

                    if (x2 + 235 <= 0)
                    {
                        cactus2 = toolkit.getImage("Sheriff/empty.png"); 
                        x2 = 960;
                        long waitTime = ((int)(Math.random()*10000)%3000+2000);
                        System.out.println(waitTime);
                        try {
                            Thread.sleep(waitTime); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        cactus2 = toolkit.getImage("Sheriff/cactus2.png"); 
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movePicturecactus3 = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    x3 -= 1; 

                    if (x3 + 143 <= 0)
                    {
                        cactus3 = toolkit.getImage("Sheriff/empty.png"); 
                        x3 = 960;
                        long waitTime = ((int)(Math.random()*10000)%1000+2000);
                        System.out.println(waitTime);
                        try {
                            Thread.sleep(waitTime); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        cactus3 = toolkit.getImage("Sheriff/cactus3.png"); 
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movePicturecactus4 = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    x4 -= 1; 

                    if (x4 + 143 <= 0)
                    {
                        cactus4 = toolkit.getImage("Sheriff/empty.png"); 
                        x4 = 960;
                        long waitTime = ((int)(Math.random()*10000)%3000+2000);
                        System.out.println(waitTime);
                        try {
                            Thread.sleep(waitTime); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        cactus4 = toolkit.getImage("Sheriff/cactus4.png"); 
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movePicturecactus5 = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    x5 -= 2; 

                    if (x5 + 290 <= 0)
                    {
                        x5 = 2200;
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movePicturecactus6 = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    x6 -= 2; 

                    if (x6 + 300 <= 0)
                    {
                        x6 = 2200;
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movePicsand = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    sandx -= 1; 
                    sand2x -= 1;

                    if (sandx + 550 <= 200)
                    {
                        sandx = 500;
                    }
                    if (sand2x + 550 <= 200)
                    {
                        sand2x = 500;
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5);
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread movemedicine = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    mx -= 1; 

                    if (mx + 143 <= 0)
                    {
                        medicine = toolkit.getImage("Sheriff/empty.png"); 
                        mx = 960;
                        long waitTime = ((int)(Math.random()*10000)%2000+2000);
                        System.out.println(waitTime);
                        try {
                            Thread.sleep(waitTime); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        medicine = toolkit.getImage("Sheriff/medicine.png"); 
                    }
                    else if(getMed == true)
                    {
                        medicine = toolkit.getImage("Sheriff/empty.png"); 
                        mx = -10;
                        my = -10;
                        System.out.println("waiting!!!!!");
                        try {
                            Thread.sleep(6000); // 北硉
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        mx = ((int)(Math.random()*10000)%310+290);
                        my = ((int)(Math.random()*10000)%580+160);
                        medicine = toolkit.getImage("Sheriff/medicine.png"); 
                        getMed = false;
                    }

                    try {
                        Thread.sleep(22); // 北硉
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }
                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });
    Thread TimerThread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true) 
                {
                while (TimeCount == true)
                {
                    try {
                        Thread.sleep(1000); // 1
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }

                    --Timer;
                    //health-= 30;      test

                    onesOfminute_pic = toolkit.getImage("Sheriff/" + Timer/60 + ".png"); 
                    tensOfSeconds_pic = toolkit.getImage("Sheriff/" + Timer%60/10 + ".png"); 
                    onesOfSeconds_pic = toolkit.getImage("Sheriff/" + Timer%60%10 + ".png"); 

                    if(Timer <= 0)
                    {
                        TimeCount = false;/////////////////////// WIN !!!!!!!!!!!!!
                        WIN = true;
                        game_ender();
                    }

                }
                try {
                    Thread.sleep(5); 
                }
                catch (InterruptedException e) {    e.printStackTrace();    }
                }
            }
        });

    Thread bulletDetectThread = new Thread(
        new Runnable()
        {
            public void run()
            {
                while (true)
                {
                    try {
                        Thread.sleep(7); 
                    }
                    catch (InterruptedException e) {    e.printStackTrace();    }

                    if(Reload == true)
                    {
                        showedMSG = toolkit.getImage("Sheriff/empty.png"); 

                        for(int i = bullet ;i < 6; ++bullet, ++i)
                        {
                            try {
                                Thread.sleep(200); // 0.15
                            }
                            catch (InterruptedException e) {    e.printStackTrace();    }
                            //frm.setTitle(frm.getTitle() + bullet);
                            playSound("Sheriff/reload_sound.wav");
                        }
                        Reload = false;
                    }
                    
                    if(BulletShot == true)
                    {
                        try {
                            Thread.sleep(150); // 0.15
                        }
                        catch (InterruptedException e) {    e.printStackTrace();    }
                        bullethole = toolkit.getImage("Sheriff/empty.png");
                        BulletShot = false;
                    }
                }
            }
        });
    public void playSound(String soundFile) {
        playSound(soundFile, false); // 纐?薄?ぃ碻?冀
    }
    public void playSound(String soundFile, boolean loopp) {
        try {
            File soundPath = new File(soundFile);
            if (soundPath.exists()) {
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(soundPath);
                /*Clip */clip = AudioSystem.getClip();
                clip.open(audioInput);

                // 莉秖北
                FloatControl volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                // 盢秖搭ぶ50%
                float range = volumeControl.getMaximum() - volumeControl.getMinimum();
                float gain = (range * 0.75f) + volumeControl.getMinimum();
                volumeControl.setValue(gain);

                if(loopp)
                    clip.loop(Clip.LOOP_CONTINUOUSLY);
                clip.start();
            } else {
                System.out.println("Can't find file");
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
            ex.printStackTrace();
        }
    }
    class Sheriff_Frame extends Frame
    {
        public Sheriff_Frame(String title)
        {
            super(title);
        }
    
        public void update(Graphics g)
        {
            // 睲埃璉春
            Graphics offgc;
            Image offscreen = null;
            Dimension d = getSize();
            offscreen = createImage(d.width, d.height);
            offgc = offscreen.getGraphics();
            offgc.setColor(getBackground());
            offgc.fillRect(0, 0, d.width, d.height);
            offgc.setColor(getForeground());
            
            paint(offgc);
    
            g.drawImage(offscreen, 0, 0, this);
        }
        public void paint(Graphics g)
        {
            super.paint(g);
            g.drawImage(background, 0, 0, getWidth(), getHeight(), this); 

            if(gaming == true)
            {
                g.drawImage(sand, sandx, 275, this);
                g.drawImage(sand, sand2x, 275, this);

                g.drawImage(cactus4, x4, 210,this);
                g.drawImage(cactus3, x3, 210,this);

                g.drawImage(enemy1_Image[enemy1_typeno][enemy1_no], enemy1_x, 230,120,200, this );
                g.drawImage(enemy2_Image[enemy2_typeno][enemy2_no], enemy2_x, 330,125,240, this );
                //g.drawImage(enemy3_Image[enemy3_typeno][enemy3_no], enemy3_x, 500,150,250, this );
                g.drawImage(medicine, mx, my, this);
                medicine_HitBox.setSize(medicine.getWidth(null),medicine.getHeight(null));
                medicine_HitBox.setLocation(mx,my);
                g.drawImage(cactus1, x1, 440,221,152, this);
                g.drawImage(cactus2, x2, 460,235,206, this);
                g.drawImage(enemy3_Image[enemy3_typeno][enemy3_no], enemy3_x, 450,150,250, this );
                g.drawImage(cactus6, x6, 300,this);
                g.drawImage(cactus5, x5, 250,this);
                g.drawImage(enemy4_Image[enemy4_no], enemy4_x, 377,360, 337, frm);
                //g.drawRect(enemy_HitBox[0].x,enemy_HitBox[0].y, enemy_HitBox[0].width, enemy_HitBox[0].height);
                //g.drawRect(enemy_HitBox[1].x,enemy_HitBox[1].y, enemy_HitBox[1].width, enemy_HitBox[1].height);
                //g.drawRect(enemy_HitBox[2].x,enemy_HitBox[2].y, enemy_HitBox[2].width, enemy_HitBox[2].height);
                //g.drawRect(enemy4_HitBox.x,enemy4_HitBox.y, enemy4_HitBox.width, enemy4_HitBox.height);
                GUI_paint(g);
                g.drawImage(showedMSG, centerX - showedMSG.getWidth(frm)/2, centerY - showedMSG.getHeight(frm)/2, showedMSG.getWidth(frm), showedMSG.getHeight(frm), this); 
            }
            else
            {
                showedMSG_HitBox.setSize(showedMSG.getWidth(null), showedMSG.getHeight(null));
                showedMSG_HitBox.setLocation(centerX - showedMSG.getWidth(null)/2, centerY - showedMSG.getHeight(null)/2); ////////////////////////////////////
                g.drawImage(showedMSG, centerX - showedMSG.getWidth(frm)/2, centerY - showedMSG.getHeight(frm)/2, showedMSG.getWidth(frm), showedMSG.getHeight(frm), this); 
            }
            //g.drawImage(showedMSG, centerX - showedMSG.getWidth(frm)/2, centerY - showedMSG.getHeight(frm)/2, showedMSG.getWidth(frm), showedMSG.getHeight(frm), this); 
            g.drawImage(bullethole, bulletX-50, bulletY-50, 100, 100, this);
            g.drawImage(aim_icon, mouseX-60, mouseY-60, 120, 120, this); //ッ环程
            g.drawImage(OUCH, -500, -50, 2000,900,this);
        }

        public void GUI_paint(Graphics g)
        {
            g.drawImage(onesOfminute_pic, 115, 80, 16, 20, this);
            g.drawImage(timerDD, 132, 80, 16, 20, this); 
            g.drawImage(tensOfSeconds_pic, 149, 80, 16, 20, this); 
            g.drawImage(onesOfSeconds_pic, 166, 80, 16, 20, this); 
            g.setColor(Color.GRAY);
            g.fillRect(17, 37, 180,32);
            g.setColor(Color.RED);
            g.fillRect(17, 37, health,32);
            g.setColor(Color.YELLOW);
            g.drawRect(17, 37, 180,32);
            if(bullet > 0)
            {
                if(bullet >= 1) g.drawImage(bullets, 30, 65, 15, 50,this);
                if(bullet >= 2) g.drawImage(bullets, 41, 65, 15, 50,this);
                if(bullet >= 3) g.drawImage(bullets, 52, 65, 15, 50,this);
                if(bullet >= 4) g.drawImage(bullets, 63, 65, 15, 50,this);
                if(bullet >= 5) g.drawImage(bullets, 74, 65, 15, 50,this);
                if(bullet >= 6) g.drawImage(bullets, 85, 65, 15, 50,this);
            } 
            g.drawImage(PRESS_R, 25, 120,117,20, this);
        }
    }

    
    public BufferedImage toBufferedImage(Image image)
    {
        if(image.getWidth(frm) > 1 && image.getHeight(frm) > 1)
        {
            BufferedImage bufferedImage = new BufferedImage(image.getWidth(frm), image.getHeight(frm), BufferedImage.TYPE_INT_ARGB);

            Graphics2D g2d = bufferedImage.createGraphics();
            g2d.drawImage(image, 0, 0, null);
            g2d.dispose();
    
            return bufferedImage;
        }
        return null;
    }

    private boolean isMouseOvershowedMSG(Image CheckImage)
    {
        if (showedMSG_HitBox.contains(mouseX, mouseY))//mouseX - x > 0 && mouseY - y > 0)
        {
            BufferedImage image = toBufferedImage(CheckImage);
            if(image == null) return false;
            int pixel = image.getRGB(mouseX - showedMSG_HitBox.x, mouseY - showedMSG_HitBox.y );
            // 矗钩 alpha 
            int alpha = (pixel >> 24); //       32~25 bits 琌程8bit┮碞ぃノ &0xFF 
            /*
            int red = (rgb >> 16) & 0xFF;       24~17 bits
            int green = (rgb >> 8) & 0xFF;      16~9  bits
            int blue = rgb & 0xFF;               8~1  bits
            */
            return alpha != 0;
        }
        return false;
    }
    private boolean isMouseOvermedicine( Image CheckImage )
    {
        return (medicine_HitBox.contains(mouseX, mouseY)); //mouseX - x > 0 && mouseY - y > 0)
    }
    private boolean isMouseOverenemy4()
    {
        if (enemy4_HitBox.contains(mouseX, mouseY))//mouseX - x > 0 && mouseY - y > 0)
        {
            BufferedImage image = toBufferedImage(enemy4_Image[0]);
            if(image == null) return false;
            int pixel = image.getRGB(mouseX - enemy4_HitBox.x, mouseY -enemy4_HitBox.y );
            // 矗钩 alpha 
            int alpha = (pixel >> 24); //       32~25 bits 琌程8bit┮碞ぃノ &0xFF 
            /*
            int red = (rgb >> 16) & 0xFF;       24~17 bits
            int green = (rgb >> 8) & 0xFF;      16~9  bits
            int blue = rgb & 0xFF;               8~1  bits
            */
            System.out.println("enemy4 got shot !");
            return alpha != 0;
        }
        return false;
    }

    class WinLis extends WindowAdapter
   {
        public void windowClosing(WindowEvent e)
        {
            //releaseResources();
            System.exit(0);
        }
    }

    class MouseLis extends MouseAdapter
    {   
        public void mousePressed(MouseEvent e)
        {
            int X = e.getX();
            int Y = e.getY();
            if( bullet > 0)
            {

                bulletX = mouseX;
                bulletY = mouseY;
                bullethole = toolkit.getImage("Sheriff/bullethole.png");
                BulletShot = true;
                //frm.setTitle(frm.getTitle() + " [" +e.getX()+", "+ e.getY()+"] ");
                playSound("Sheriff/gunshot.wav");
            }
            if(isMouseOvershowedMSG(showedMSG))
            {
                System.out.println("!!!!!!!!!!!!!!!!!!!!!!! Start !!!!!!!!!!!!!!!!!!!!!!!!!!");
                if(mode == 1)
                {
                    game_starter();
                    showedMSG_HitBox.setBounds(0, 0, 0, 0);
                    mode = 0;
                }
                else
                {
                    game_reset();
                }

            }
            if(bullet > 0 && isMouseOverenemy4())
            {
                enemy4_HitBox.setBounds(0, 0, 0, 0);
                enemy4_reset = true;
                enemy4_x = -500;
                playSound("Sheriff/enemy_getShot.wav");
            }
            if(bullet > 0 && isMouseOvermedicine(medicine))
            {
                medicine_HitBox.setBounds(0, 0, 0, 0);
                health = 180;
                getMed = true;
                playSound("Sheriff/getMed.wav");
            }     

            if(bullet > 0 && enemy_HitBox[0].contains(X, Y))
            {
                int NEWX = ((int)(Math.random()*10000)%500+950);
                enemy1_x = NEWX;
                NEWX = ((int)(Math.random()*10000)%900+100);
                enemy1_end = NEWX;
                enemy1_typeno = 1;
                enemy1_standing = false;
                playSound("Sheriff/enemy_getShot.wav");
                move1x = ((int)(Math.random()*10000)%3+4);
            }
            if(bullet > 0 && enemy_HitBox[1].contains(X, Y))
            {
                int NEWX = ((int)(Math.random()*10000)%500+950);
                enemy2_x = NEWX;
                NEWX = ((int)(Math.random()*10000)%600+200);
                enemy2_end = NEWX;
                enemy2_typeno = 1;
                enemy2_standing = false;
                playSound("Sheriff/enemy_getShot.wav");
                move2x = ((int)(Math.random()*10000)%3+4);
            }
            if(bullet > 0 && enemy_HitBox[2].contains(X, Y))
            {
                int NEWX = ((int)(Math.random()*10000)%500+950);
                enemy3_x = NEWX;
                NEWX = ((int)(Math.random()*10000)%500+100);
                enemy3_end = NEWX;
                enemy3_typeno = 1;
                enemy3_standing = false;
                playSound("Sheriff/enemy_getShot.wav");
                move3x = ((int)(Math.random()*10000)%3+5);
            }

            if(gaming)
                --bullet;
                
            if(bullet < 0)
                bullet = 0;
        }

        public void mouseReleased(MouseEvent e)
        {
            if(!Reload && bullet < 1)
            {
                showedMSG = toolkit.getImage("Sheriff/RELOAD.png"); 
                MSG[0] = "RELOAD";
                MSG[1] = "RELOAD";
            }
        }
    }

    class MouseMotionLis extends MouseMotionAdapter
    {
        public void mouseMoved(MouseEvent e)
        {
            mouseX = e.getX();
            mouseY = e.getY();
            if(gaming == true)
            {
                enemy_HitBox[0].setBounds(enemy1_x, 230,120,200);
                enemy_HitBox[1].setBounds(enemy2_x, 330,125,240);
                enemy_HitBox[2].setBounds(enemy3_x, 450,150,250);
            }
            else
            {
                if(isMouseOvershowedMSG(showedMSG))
                    showedMSG = toolkit.getImage("Sheriff/" + MSG[0] + ".png"); 
                else
                    showedMSG = toolkit.getImage("Sheriff/" + MSG[1] + ".png"); 
            }
            
        }
    }

    class KeyLis extends KeyAdapter
    {
        public void keyPressed(KeyEvent e)
        {
            if (e.getKeyCode() == KeyEvent.VK_R)
            {
                Reload = true;
            }
        }
    }

    public void releaseResources()
    {
        updatescreenThread.interrupt();
        enemy1Thread.interrupt();
        enemy2Thread.interrupt();
        enemy3Thread.interrupt();
        enemy4Thread.interrupt();
        enemymoveThread.interrupt();
        enemy_actThread.interrupt();
        movePicturecactus1.interrupt();
        movePicturecactus2.interrupt();
        movePicturecactus3.interrupt();
        movePicturecactus4.interrupt();
        movePicturecactus5.interrupt();
        movePicturecactus6.interrupt();
        movePicsand.interrupt();
        movemedicine.interrupt();
        TimerThread.interrupt();
        bulletDetectThread.interrupt();
        //clip.close();


        if (frm != null) {
            frm.setVisible(false);
            frm.dispose();
        }
    }
}