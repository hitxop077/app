package ohz1s7;

import Jq.nWf.npHpAFFKC;
import android.text.TextUtils;
import app.rive.runtime.kotlin.fonts.Fonts;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p497q7.SFMiYa;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final Pattern eLbhX59K = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern zDWsfFRp = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final ZKBAd eszJ2B0a = new ZKBAd();
    public final StringBuilder aXYSYCVY = new StringBuilder();

    public static boolean aXYSYCVY(ZKBAd zKBAd) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        if (iIvfTYNl + 2 > iOsx7Pl0E) {
            return false;
        }
        int i10 = iIvfTYNl + 1;
        if (bArrZDWsfFRp[iIvfTYNl] != 47) {
            return false;
        }
        int i11 = iIvfTYNl + 2;
        if (bArrZDWsfFRp[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iOsx7Pl0E) {
                zKBAd.sVizei(iOsx7Pl0E - zKBAd.ivfTYNl());
                return true;
            }
            if (((char) bArrZDWsfFRp[i11]) == '*' && ((char) bArrZDWsfFRp[i12]) == '/') {
                i11 += 2;
                iOsx7Pl0E = i11;
            } else {
                i11 = i12;
            }
        }
    }

    public static String dUI84(ZKBAd zKBAd, StringBuilder sb2) {
        uYRSwDm(zKBAd);
        if (zKBAd.eszJ2B0a() == 0) {
            return null;
        }
        String strOsx7Pl0E = osx7Pl0E(zKBAd, sb2);
        if (!"".equals(strOsx7Pl0E)) {
            return strOsx7Pl0E;
        }
        char cJdF33N = (char) zKBAd.jdF33N();
        StringBuilder sb3 = new StringBuilder(1);
        sb3.append(cJdF33N);
        return sb3.toString();
    }

    public static boolean eLbhX59K(ZKBAd zKBAd) {
        char cQLLw0g = qLLw0g(zKBAd, zKBAd.ivfTYNl());
        if (cQLLw0g != '\t' && cQLLw0g != '\n' && cQLLw0g != '\f' && cQLLw0g != '\r' && cQLLw0g != ' ') {
            return false;
        }
        zKBAd.sVizei(1);
        return true;
    }

    public static void ivfTYNl(String str, LNd998w lNd998w) {
        Matcher matcher = zDWsfFRp.matcher(com.google.common.base.RFQ3AA8.ivfTYNl(str));
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22);
            sb2.append("Invalid font-size: '");
            sb2.append(str);
            sb2.append("'.");
            O5Z56VT6.rjljd6i("WebvttCssParser", sb2.toString());
            return;
        }
        String str2 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2));
        str2.getClass();
        byte b10 = -1;
        switch (str2.hashCode()) {
            case 37:
                if (str2.equals(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE)) {
                    b10 = 0;
                }
                break;
            case 3240:
                if (str2.equals("em")) {
                    b10 = 1;
                }
                break;
            case 3592:
                if (str2.equals(npHpAFFKC.dIspZfwX)) {
                    b10 = 2;
                }
                break;
        }
        switch (b10) {
            case 0:
                lNd998w.oyaOvpOs(3);
                break;
            case 1:
                lNd998w.oyaOvpOs(2);
                break;
            case 2:
                lNd998w.oyaOvpOs(1);
                break;
            default:
                throw new IllegalStateException();
        }
        lNd998w.rtsRj(Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1))));
    }

    public static String oZ7qYn(ZKBAd zKBAd, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            String strDUI84 = dUI84(zKBAd, sb2);
            if (strDUI84 == null) {
                return null;
            }
            if ("}".equals(strDUI84) || ";".equals(strDUI84)) {
                zKBAd.fIz14cTt(iIvfTYNl);
                z10 = true;
            } else {
                sb3.append(strDUI84);
            }
        }
        return sb3.toString();
    }

    public static String osx7Pl0E(ZKBAd zKBAd, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        while (iIvfTYNl < iOsx7Pl0E && !z10) {
            char c10 = (char) zKBAd.zDWsfFRp()[iIvfTYNl];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iIvfTYNl++;
                sb2.append(c10);
            }
        }
        zKBAd.sVizei(iIvfTYNl - zKBAd.ivfTYNl());
        return sb2.toString();
    }

    public static String q1ORKN(ZKBAd zKBAd) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        boolean z10 = false;
        while (iIvfTYNl < iOsx7Pl0E && !z10) {
            int i10 = iIvfTYNl + 1;
            z10 = ((char) zKBAd.zDWsfFRp()[iIvfTYNl]) == ')';
            iIvfTYNl = i10;
        }
        return zKBAd.eTQUrp((iIvfTYNl - 1) - zKBAd.ivfTYNl()).trim();
    }

    public static char qLLw0g(ZKBAd zKBAd, int i10) {
        return (char) zKBAd.zDWsfFRp()[i10];
    }

    public static String rjljd6i(ZKBAd zKBAd, StringBuilder sb2) {
        uYRSwDm(zKBAd);
        if (zKBAd.eszJ2B0a() < 5 || !"::cue".equals(zKBAd.eTQUrp(5))) {
            return null;
        }
        int iIvfTYNl = zKBAd.ivfTYNl();
        String strDUI84 = dUI84(zKBAd, sb2);
        if (strDUI84 == null) {
            return null;
        }
        if ("{".equals(strDUI84)) {
            zKBAd.fIz14cTt(iIvfTYNl);
            return "";
        }
        String strQ1ORKN = "(".equals(strDUI84) ? q1ORKN(zKBAd) : null;
        if (")".equals(dUI84(zKBAd, sb2))) {
            return strQ1ORKN;
        }
        return null;
    }

    public static void uTIfLNK0(ZKBAd zKBAd) {
        while (!TextUtils.isEmpty(zKBAd.mTWLV())) {
        }
    }

    public static void uYRSwDm(ZKBAd zKBAd) {
        while (true) {
            for (boolean z10 = true; zKBAd.eszJ2B0a() > 0 && z10; z10 = false) {
                if (!eLbhX59K(zKBAd) && !aXYSYCVY(zKBAd)) {
                }
            }
            return;
        }
    }

    public static void zPJpxWz(ZKBAd zKBAd, LNd998w lNd998w, StringBuilder sb2) {
        uYRSwDm(zKBAd);
        String strOsx7Pl0E = osx7Pl0E(zKBAd, sb2);
        if (!"".equals(strOsx7Pl0E) && SFMiYa.COLON.equals(dUI84(zKBAd, sb2))) {
            uYRSwDm(zKBAd);
            String strOZ7qYn = oZ7qYn(zKBAd, sb2);
            if (strOZ7qYn == null || "".equals(strOZ7qYn)) {
                return;
            }
            int iIvfTYNl = zKBAd.ivfTYNl();
            String strDUI84 = dUI84(zKBAd, sb2);
            if (!";".equals(strDUI84)) {
                if (!"}".equals(strDUI84)) {
                    return;
                } else {
                    zKBAd.fIz14cTt(iIvfTYNl);
                }
            }
            if ("color".equals(strOsx7Pl0E)) {
                lNd998w.rJCQt16(t3jmd7k.XbU7b.aXYSYCVY(strOZ7qYn));
                return;
            }
            if ("background-color".equals(strOsx7Pl0E)) {
                lNd998w.uYRSwDm(t3jmd7k.XbU7b.aXYSYCVY(strOZ7qYn));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strOsx7Pl0E)) {
                if ("over".equals(strOZ7qYn)) {
                    lNd998w.bsO5Vo(1);
                    return;
                } else {
                    if ("under".equals(strOZ7qYn)) {
                        lNd998w.bsO5Vo(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strOsx7Pl0E)) {
                if (!"all".equals(strOZ7qYn) && !strOZ7qYn.startsWith("digits")) {
                    z10 = false;
                }
                lNd998w.mTWLV(z10);
                return;
            }
            if ("text-decoration".equals(strOsx7Pl0E)) {
                if ("underline".equals(strOZ7qYn)) {
                    lNd998w.eTQUrp(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strOsx7Pl0E)) {
                lNd998w.jAM6dcNA(strOZ7qYn);
                return;
            }
            if ("font-weight".equals(strOsx7Pl0E)) {
                if ("bold".equals(strOZ7qYn)) {
                    lNd998w.yxejkub(true);
                }
            } else if ("font-style".equals(strOsx7Pl0E)) {
                if (Fonts.Font.STYLE_ITALIC.equals(strOZ7qYn)) {
                    lNd998w.n84TFkA9(true);
                }
            } else if ("font-size".equals(strOsx7Pl0E)) {
                ivfTYNl(strOZ7qYn, lNd998w);
            }
        }
    }

    public final void eszJ2B0a(LNd998w lNd998w, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = eLbhX59K.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                lNd998w.mK94T((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrOG3PNj = YcaGN.oG3PNj(str, "\\.");
        String str2 = strArrOG3PNj[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            lNd998w.eImdmIyv(str2.substring(0, iIndexOf2));
            lNd998w.c1pvtY(str2.substring(iIndexOf2 + 1));
        } else {
            lNd998w.eImdmIyv(str2);
        }
        if (strArrOG3PNj.length > 1) {
            lNd998w.sMxPLer((String[]) YcaGN.aB0u11(strArrOG3PNj, 1, strArrOG3PNj.length));
        }
    }

    public List zDWsfFRp(ZKBAd zKBAd) {
        this.aXYSYCVY.setLength(0);
        int iIvfTYNl = zKBAd.ivfTYNl();
        uTIfLNK0(zKBAd);
        this.eszJ2B0a.ydGaB1bU(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl());
        this.eszJ2B0a.fIz14cTt(iIvfTYNl);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strRjljd6i = rjljd6i(this.eszJ2B0a, this.aXYSYCVY);
            if (strRjljd6i == null || !"{".equals(dUI84(this.eszJ2B0a, this.aXYSYCVY))) {
                break;
            }
            LNd998w lNd998w = new LNd998w();
            eszJ2B0a(lNd998w, strRjljd6i);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iIvfTYNl2 = this.eszJ2B0a.ivfTYNl();
                String strDUI84 = dUI84(this.eszJ2B0a, this.aXYSYCVY);
                boolean z11 = strDUI84 == null || "}".equals(strDUI84);
                if (!z11) {
                    this.eszJ2B0a.fIz14cTt(iIvfTYNl2);
                    zPJpxWz(this.eszJ2B0a, lNd998w, this.aXYSYCVY);
                }
                str = strDUI84;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(lNd998w);
            }
        }
        return arrayList;
    }
}
