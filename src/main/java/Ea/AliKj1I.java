package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AliKj1I implements Comparable {
    public String gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public static final AliKj1I zYD7SXW6 = new AliKj1I(0, "NoError");
    public static final AliKj1I xINpNt2d = new AliKj1I(1, "FormErr");
    public static final AliKj1I fdmP9GD = new AliKj1I(2, "ServFail");
    public static final AliKj1I vskcqLTQ = new AliKj1I(3, "NXDomain");
    public static final AliKj1I pz7TsV = new AliKj1I(4, "NotImp");
    public static final AliKj1I dNE3s = new AliKj1I(5, "Refused");
    public static final AliKj1I i2VlO = new AliKj1I(6, "YXDomain");
    public static final AliKj1I zigsCJW = new AliKj1I(7, "YXRRSet");
    public static final AliKj1I ca3iT = new AliKj1I(8, "NXRRSet");
    public static final AliKj1I bBHqyf = new AliKj1I(9, "NotAuth");
    public static final AliKj1I xnFvJEz = new AliKj1I(10, "NotZone");
    public static final AliKj1I cOkM2 = new AliKj1I(16, "BADVERS_OR_BADSIG");
    public static final AliKj1I sRtu3PUY = new AliKj1I(17, "BADKEY");
    public static final AliKj1I ytgMq = new AliKj1I(18, "BADTIME");
    public static final AliKj1I lw3QOa = new AliKj1I(19, "BADMODE");
    public static final AliKj1I qLTwSRg = new AliKj1I(20, "BADNAME");
    public static final AliKj1I kEFka3 = new AliKj1I(21, "BADALG");

    public AliKj1I(int i10) {
        this(i10, "UNKNOWN");
    }

    public static AliKj1I dUI84(int i10) {
        switch (i10) {
            case 0:
                return zYD7SXW6;
            case 1:
                return xINpNt2d;
            case 2:
                return fdmP9GD;
            case 3:
                return vskcqLTQ;
            case 4:
                return pz7TsV;
            case 5:
                return dNE3s;
            case 6:
                return i2VlO;
            case 7:
                return zigsCJW;
            case 8:
                return ca3iT;
            case 9:
                return bBHqyf;
            case 10:
                return xnFvJEz;
            default:
                switch (i10) {
                    case 16:
                        return cOkM2;
                    case 17:
                        return sRtu3PUY;
                    case 18:
                        return ytgMq;
                    case 19:
                        return lw3QOa;
                    case 20:
                        return qLTwSRg;
                    case 21:
                        return kEFka3;
                    default:
                        return new AliKj1I(i10);
                }
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof AliKj1I) && osx7Pl0E() == ((AliKj1I) obj).osx7Pl0E();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AliKj1I aliKj1I) {
        return osx7Pl0E() - aliKj1I.osx7Pl0E();
    }

    public int hashCode() {
        return osx7Pl0E();
    }

    public int osx7Pl0E() {
        return this.njNibPNp;
    }

    public String toString() {
        String str = this.gmzPK;
        if (str != null) {
            return str;
        }
        String str2 = this.vo5p9AUA + '(' + osx7Pl0E() + ')';
        this.gmzPK = str2;
        return str2;
    }

    public AliKj1I(int i10, String str) {
        if (i10 >= 0 && i10 <= 65535) {
            this.njNibPNp = i10;
            this.vo5p9AUA = (String) p269io.netty.util.internal.VVpVRy.eLbhX59K(str, "name");
        } else {
            throw new IllegalArgumentException("code: " + i10 + " (expected: 0 ~ 65535)");
        }
    }
}
