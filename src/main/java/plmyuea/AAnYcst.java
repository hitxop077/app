package plmyuea;

import android.text.TextUtils;
import com.google.common.collect.GAJbYy;
import com.google.common.collect.JnxaAci;
import com.google.common.collect.NrgHOGN;
import java.util.regex.Pattern;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public static final Pattern zDWsfFRp = Pattern.compile("\\s+");
    public static final GAJbYy ivfTYNl = GAJbYy.of("auto", "none");
    public static final GAJbYy osx7Pl0E = GAJbYy.of("dot", "sesame", SFMiYa.KEY_CIRCLE);
    public static final GAJbYy dUI84 = GAJbYy.of("filled", "open");
    public static final GAJbYy oZ7qYn = GAJbYy.of("after", "before", "outside");

    public AAnYcst(int i10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    public static AAnYcst aXYSYCVY(GAJbYy gAJbYy) {
        byte b10;
        int i10;
        int i11;
        String str;
        int iHashCode;
        String str2 = (String) JnxaAci.osx7Pl0E(NrgHOGN.ivfTYNl(oZ7qYn, gAJbYy), "outside");
        int iHashCode2 = str2.hashCode();
        int i12 = 2;
        byte b11 = 0;
        int i13 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals("after")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str2.equals("outside")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str2.equals("before")) {
            b10 = 2;
        } else {
            b10 = -1;
        }
        if (b10 != 0) {
            i10 = b10 != 1 ? 1 : -2;
        } else {
            i10 = 2;
        }
        NrgHOGN.XbU7b xbU7bIvfTYNl = NrgHOGN.ivfTYNl(ivfTYNl, gAJbYy);
        if (!xbU7bIvfTYNl.isEmpty()) {
            String str3 = (String) xbU7bIvfTYNl.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i13 = 0;
            }
            return new AAnYcst(i13, 0, i10);
        }
        NrgHOGN.XbU7b xbU7bIvfTYNl2 = NrgHOGN.ivfTYNl(dUI84, gAJbYy);
        NrgHOGN.XbU7b xbU7bIvfTYNl3 = NrgHOGN.ivfTYNl(osx7Pl0E, gAJbYy);
        if (xbU7bIvfTYNl2.isEmpty() && xbU7bIvfTYNl3.isEmpty()) {
            return new AAnYcst(-1, 0, i10);
        }
        String str4 = (String) JnxaAci.osx7Pl0E(xbU7bIvfTYNl2, "filled");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals("open")) {
                i11 = 2;
            }
            str = (String) JnxaAci.osx7Pl0E(xbU7bIvfTYNl3, SFMiYa.KEY_CIRCLE);
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals("dot")) {
                        b11 = -1;
                    }
                } else if (str.equals("sesame")) {
                    b11 = 1;
                } else {
                    b11 = -1;
                }
            } else if (str.equals(SFMiYa.KEY_CIRCLE)) {
                b11 = 2;
            } else {
                b11 = -1;
            }
            if (b11 != 0) {
                if (b11 != 1) {
                    i12 = 1;
                } else {
                    i12 = 3;
                }
            }
            return new AAnYcst(i12, i11, i10);
        }
        str4.equals("filled");
        i11 = 1;
        str = (String) JnxaAci.osx7Pl0E(xbU7bIvfTYNl3, SFMiYa.KEY_CIRCLE);
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b11 = -1;
                } else {
                    b11 = -1;
                }
            } else if (str.equals("sesame")) {
                b11 = 1;
            } else {
                b11 = -1;
            }
        } else if (str.equals(SFMiYa.KEY_CIRCLE)) {
            b11 = 2;
        } else {
            b11 = -1;
        }
        if (b11 != 0) {
            if (b11 != 1) {
                i12 = 1;
            } else {
                i12 = 3;
            }
        }
        return new AAnYcst(i12, i11, i10);
    }

    public static AAnYcst eszJ2B0a(String str) {
        if (str == null) {
            return null;
        }
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(str.trim());
        if (strIvfTYNl.isEmpty()) {
            return null;
        }
        return aXYSYCVY(GAJbYy.copyOf(TextUtils.split(strIvfTYNl, zDWsfFRp)));
    }
}
