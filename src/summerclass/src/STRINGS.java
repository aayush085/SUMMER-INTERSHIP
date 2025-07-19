import java.util.Locale;
public class STRINGS {
    public static void main(String[] args) {
        String str = "hello ";
        String mudit = str + "agarwal";
        System.out.println(str);
        System.out.println(mudit);
        String ankit ="mudit"+"  "+ "agarwal";
        System.out.println(ankit);
        String sharoz =" MY NAME IS SHAROZ THE DON";
        System.out.println(sharoz);
        System.out.println(sharoz.length());
        System.out.println(sharoz.toLowerCase(Locale.ROOT));
        System.out.println(str.hashCode());
        StringBuilder mudit1 = new StringBuilder("mudit motu");
        mudit1.append("  aggarwal");
        System.out.println(mudit1);
        mudit1.insert(0,"mr ");
        System.out.println(mudit1);
        mudit1.replace(1,8," ");
        System.out.println(mudit1);
        mudit1.delete(0,1);
        System.out.println(mudit1);
        int  capacity=mudit1.capacity();
        System.out.println(capacity);
        mudit1.reverse();
      System.out.println(mudit1);
        int index=mudit1.indexOf("m");
        System.out.println(index);
        mudit1.setCharAt(0,'R');
//        System.out.println(mudit1.setCharAt(0,'J'));
        System.out.println(mudit1);
        System.out.println(mudit1.lastIndexOf("mudit"));
        StringBuilder nidhi = new StringBuilder("sharoz don");
        nidhi.setLength(7);
        System.out.println(nidhi);
        StringBuffer nidhi1 = new StringBuffer(50);
        int aayush = nidhi1.capacity();
        nidhi1.ensureCapacity(10);
        System.out.println(aayush);
    }
}
