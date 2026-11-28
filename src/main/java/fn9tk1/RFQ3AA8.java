package fn9tk1;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final boolean dUI84;
    public final Integer eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final PointF aXYSYCVY;
        public final int eszJ2B0a;
        public static final Pattern eLbhX59K = Pattern.compile("\\{([^}]*)\\}");
        public static final Pattern zDWsfFRp = Pattern.compile(YcaGN.mK94T("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        public static final Pattern ivfTYNl = Pattern.compile(YcaGN.mK94T("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        public static final Pattern osx7Pl0E = Pattern.compile("\\\\an(\\d+)");

        public AAnYcst(int i10, PointF pointF) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = pointF;
        }

        public static AAnYcst aXYSYCVY(String str) {
            Matcher matcher = eLbhX59K.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1));
                try {
                    PointF pointFELbhX59K = eLbhX59K(str2);
                    if (pointFELbhX59K != null) {
                        pointF = pointFELbhX59K;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iEszJ2B0a = eszJ2B0a(str2);
                    if (iEszJ2B0a != -1) {
                        i10 = iEszJ2B0a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new AAnYcst(i10, pointF);
        }

        public static PointF eLbhX59K(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = zDWsfFRp.matcher(str);
            Matcher matcher2 = ivfTYNl.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 82);
                    sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb2.append(str);
                    sb2.append("'");
                    O5Z56VT6.osx7Pl0E("SsaStyle.Overrides", sb2.toString());
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) t3jmd7k.MY3jR.ivfTYNl(strGroup)).trim()), Float.parseFloat(((String) t3jmd7k.MY3jR.ivfTYNl(strGroup2)).trim()));
        }

        public static int eszJ2B0a(String str) {
            Matcher matcher = osx7Pl0E.matcher(str);
            if (matcher.find()) {
                return RFQ3AA8.zDWsfFRp((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)));
            }
            return -1;
        }

        public static String zDWsfFRp(String str) {
            return eLbhX59K.matcher(str).replaceAll("");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public final int oZ7qYn;
        public final int osx7Pl0E;
        public final int rjljd6i;
        public final int zDWsfFRp;

        public MY3jR(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
            this.ivfTYNl = i14;
            this.osx7Pl0E = i15;
            this.dUI84 = i16;
            this.oZ7qYn = i17;
            this.rjljd6i = i18;
        }

        public static MY3jR eszJ2B0a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(strArrSplit[i18].trim());
                strIvfTYNl.getClass();
                switch (strIvfTYNl) {
                    case "italic":
                        i15 = i18;
                        break;
                    case "underline":
                        i16 = i18;
                        break;
                    case "strikeout":
                        i17 = i18;
                        break;
                    case "primarycolour":
                        i12 = i18;
                        break;
                    case "bold":
                        i14 = i18;
                        break;
                    case "name":
                        i10 = i18;
                        break;
                    case "fontsize":
                        i13 = i18;
                        break;
                    case "alignment":
                        i11 = i18;
                        break;
                }
            }
            if (i10 != -1) {
                return new MY3jR(i10, i11, i12, i13, i14, i15, i16, i17, strArrSplit.length);
            }
            return null;
        }
    }

    public RFQ3AA8(String str, int i10, Integer num, float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = num;
        this.zDWsfFRp = f10;
        this.ivfTYNl = z10;
        this.osx7Pl0E = z11;
        this.dUI84 = z12;
        this.oZ7qYn = z13;
    }

    public static RFQ3AA8 aXYSYCVY(String str, MY3jR mY3jR) {
        t3jmd7k.MY3jR.eszJ2B0a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i10 = mY3jR.rjljd6i;
        if (length != i10) {
            O5Z56VT6.rjljd6i("SsaStyle", YcaGN.mK94T("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[mY3jR.eszJ2B0a].trim();
            int i11 = mY3jR.aXYSYCVY;
            int iZDWsfFRp = i11 != -1 ? zDWsfFRp(strArrSplit[i11].trim()) : -1;
            int i12 = mY3jR.eLbhX59K;
            Integer numOsx7Pl0E = i12 != -1 ? osx7Pl0E(strArrSplit[i12].trim()) : null;
            int i13 = mY3jR.zDWsfFRp;
            float fDUI84 = i13 != -1 ? dUI84(strArrSplit[i13].trim()) : -3.4028235E38f;
            int i14 = mY3jR.ivfTYNl;
            boolean z10 = false;
            boolean z11 = true;
            if (i14 != -1 && ivfTYNl(strArrSplit[i14].trim())) {
                z10 = true;
            }
            int i15 = mY3jR.osx7Pl0E;
            if (i15 == -1 || !ivfTYNl(strArrSplit[i15].trim())) {
                z11 = z10;
            }
            int i16 = mY3jR.dUI84;
            if (i16 == -1 || !ivfTYNl(strArrSplit[i16].trim())) {
                z11 = z10;
            }
            int i17 = mY3jR.oZ7qYn;
            if (i17 == -1 || !ivfTYNl(strArrSplit[i17].trim())) {
                z11 = false;
            }
            return new RFQ3AA8(strTrim, iZDWsfFRp, numOsx7Pl0E, fDUI84, z10, z11, z11, z11);
        } catch (RuntimeException e10) {
            StringBuilder sb2 = new StringBuilder(str.length() + 36);
            sb2.append("Skipping malformed 'Style:' line: '");
            sb2.append(str);
            sb2.append("'");
            O5Z56VT6.zPJpxWz("SsaStyle", sb2.toString(), e10);
            return null;
        }
    }

    public static float dUI84(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 29);
            sb2.append("Failed to parse font size: '");
            sb2.append(str);
            sb2.append("'");
            O5Z56VT6.zPJpxWz("SsaStyle", sb2.toString(), e10);
            return -3.4028235E38f;
        }
    }

    public static boolean eLbhX59K(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    public static boolean ivfTYNl(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 33);
            sb2.append("Failed to parse boolean value: '");
            sb2.append(str);
            sb2.append("'");
            O5Z56VT6.zPJpxWz("SsaStyle", sb2.toString(), e10);
            return false;
        }
    }

    public static Integer osx7Pl0E(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            t3jmd7k.MY3jR.eszJ2B0a(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(com.google.common.primitives.LNd998w.zDWsfFRp(((j10 >> 24) & 255) ^ 255), com.google.common.primitives.LNd998w.zDWsfFRp(j10 & 255), com.google.common.primitives.LNd998w.zDWsfFRp((j10 >> 8) & 255), com.google.common.primitives.LNd998w.zDWsfFRp((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Failed to parse color expression: '");
            sb2.append(str);
            sb2.append("'");
            O5Z56VT6.zPJpxWz("SsaStyle", sb2.toString(), e10);
            return null;
        }
    }

    public static int zDWsfFRp(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (eLbhX59K(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        O5Z56VT6.rjljd6i("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }
}
