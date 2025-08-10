import java.util.Timer;
import java.util.TimerTask;

public class JaskaranChild2 extends ParentMP{
    JaskaranChild2(String filepath){
        super(filepath);
    }

    @Override
    void print(){
        Timer tobj= new Timer();

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("**************************");
                System.out.println("Jaskaran (Deewana)Lyrics");
                System.out.println("**************************");
            }
        }, 2000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede aa na, Teriyan addavan da deewana");
            }
        }, 24000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede aa na , Sade dil nu jala na");
            }
        }, 30000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede aa na,Sohni main hun bachna naa thoda nede aana, Sohni main hun bachna na ");
            }
        }, 36000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Ni thoda nede.....");
            }
        }, 48000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Takia tenu kudiye fir main soya nahi,sacha pyyar tu mera mainu pehla ehda hoiya ni");
            }
        }, 61000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Board de paper paan lai main tere school ch aiya c table sada nal c par kudiye tu mainu bulaiya ni");
            }
        }, 67000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Dekh reha main tenu,Tu tan sheetan mangdi rahi");
            }
        }, 73000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Bakia vich main paas ho gia usse vich meri supply ai");
            }
        }, 76000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Sunke gallan ghardiyan hun tution lagia main");
            }
        }, 79000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Trimax da rehgia c tera pen samnh ke rakhia main, ho teri adah da gulam main deewana");
            }
        }, 81000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Tenu padhna chahunda bore kadiyan ne kitaba, Cycle te pura sher labhi firri janda");
            }
        }, 89000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Hai ni kitthon pucha tera pata te tikana");
            }
        }, 94000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Main deewana.....");
            }
        }, 99000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Hundi methhon wait naiyon main ajj da han raja");
            }
        }, 102000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Teri adah da gulam main dewwana, diddan dikhi kar dunga umran da waaada");
            }
        }, 105000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Raajpuro aya ni main tere piche piche tenu dera bassi labhda fira");
            }
        }, 110000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("kadoh honi chutti tenu deni Haigi chitthi ni main DAV de bhar khada");
            }
        }, 118000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Bapu de main khisey vicho kad lae ne paise tenu dena nava suit sava");
            }
        }, 124000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Bagi mare paidal main town sara khuma tenu cycle te labhda firaan");
            }
        }, 130000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede aaana teriyan adavan da deewana ");
            }
        }, 135000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede aa na tu sadde dil nu jala na");
            }
        }, 142000);

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede aaana , sohni main hun bachna naaa thoda neeede,aaaana sohni main hun bachna na Naaa");
            }
        }, 147000 );

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Thoda nede.....");
            }
        }, 157000 );

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Acha ji, ehe hi nabed dinde aa");
            }
        }, 185000 );

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Maran toh darde oo badshah");
            }
        }, 189000 );

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Kamal karde oo badshaooo");
            }
        }, 194000 );

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Maran toh darde oo badshaoo kamal karde oo badshao");
            }
        }, 199000 );

        tobj.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Kise nu maran da sochde oo,kise te marde oo badshao");
            }
        }, 204000 );

    }
}
