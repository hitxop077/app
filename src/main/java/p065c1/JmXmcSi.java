package p065c1;

import com.google.zxing.VI3TfJlk;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JmXmcSi {
    public static final JmXmcSi[] eszJ2B0a = {new XbU7b(), new RFQ3AA8(), new JQAVH(), new AAnYcst(), new ZKBAd(), new N1vNRFSd(), new EY5bX(), new HicDZW(), new LksRT6(), new IMpOqqn(), new Jg4Z0Io9(), new H8UuVVi(), new SFMiYa(), new I1KGSb0S(), new GMtmhHQ(), new ItX6BnZf(), new VI3TfJlk(), new AXWzg4r(), new Bv3FS(), new AfGFIA()};
    public static final Pattern aXYSYCVY = Pattern.compile("\\d+");
    public static final Pattern eLbhX59K = Pattern.compile("&");
    public static final Pattern zDWsfFRp = Pattern.compile(SFMiYa.EQUAL_TO);

    public static int aXYSYCVY(CharSequence charSequence, int i10) {
        int i11 = 0;
        for (int i12 = i10 - 1; i12 >= 0 && charSequence.charAt(i12) == '\\'; i12--) {
            i11++;
        }
        return i11;
    }

    public static String dUI84(String str, String str2, char c10, boolean z10) {
        String[] strArrOsx7Pl0E = osx7Pl0E(str, str2, c10, z10);
        if (strArrOsx7Pl0E == null) {
            return null;
        }
        return strArrOsx7Pl0E[0];
    }

    public static String eLbhX59K(VI3TfJlk vI3TfJlk) {
        String strOsx7Pl0E = vI3TfJlk.osx7Pl0E();
        return strOsx7Pl0E.startsWith("\ufeff") ? strOsx7Pl0E.substring(1) : strOsx7Pl0E;
    }

    public static void eszJ2B0a(CharSequence charSequence, Map map) {
        String[] strArrSplit = zDWsfFRp.split(charSequence, 2);
        if (strArrSplit.length == 2) {
            try {
                map.put(strArrSplit[0], uYRSwDm(strArrSplit[1]));
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public static boolean ivfTYNl(CharSequence charSequence, int i10, int i11) {
        int i12;
        return charSequence != null && i11 > 0 && charSequence.length() >= (i12 = i11 + i10) && aXYSYCVY.matcher(charSequence.subSequence(i10, i12)).matches();
    }

    public static String[] oZ7qYn(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    public static String[] osx7Pl0E(String str, String str2, char c10, boolean z10) {
        int length = str2.length();
        ArrayList arrayList = null;
        int i10 = 0;
        while (i10 < length) {
            int iIndexOf = str2.indexOf(str, i10);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = iIndexOf + str.length();
            boolean z11 = true;
            ArrayList arrayList2 = arrayList;
            int length3 = length2;
            while (z11) {
                int iIndexOf2 = str2.indexOf(c10, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else if (aXYSYCVY(str2, iIndexOf2) % 2 != 0) {
                    length3 = iIndexOf2 + 1;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(3);
                    }
                    String strUTIfLNK0 = uTIfLNK0(str2.substring(length2, iIndexOf2));
                    if (z10) {
                        strUTIfLNK0 = strUTIfLNK0.trim();
                    }
                    if (!strUTIfLNK0.isEmpty()) {
                        arrayList2.add(strUTIfLNK0);
                    }
                    length3 = iIndexOf2 + 1;
                }
                z11 = false;
            }
            i10 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static Gyx10a q1ORKN(VI3TfJlk vI3TfJlk) {
        for (JmXmcSi jmXmcSi : eszJ2B0a) {
            Gyx10a gyx10aRjljd6i = jmXmcSi.rjljd6i(vI3TfJlk);
            if (gyx10aRjljd6i != null) {
                return gyx10aRjljd6i;
            }
        }
        return new PGzD6265(vI3TfJlk.osx7Pl0E(), null);
    }

    public static Map qLLw0g(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return null;
        }
        HashMap map = new HashMap(3);
        for (String str2 : eLbhX59K.split(str.substring(iIndexOf + 1))) {
            eszJ2B0a(str2, map);
        }
        return map;
    }

    public static String uTIfLNK0(String str) {
        int iIndexOf = str.indexOf(92);
        if (iIndexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length - 1);
        sb2.append(str.toCharArray(), 0, iIndexOf);
        boolean z10 = false;
        while (iIndexOf < length) {
            char cCharAt = str.charAt(iIndexOf);
            if (z10 || cCharAt != '\\') {
                sb2.append(cCharAt);
                z10 = false;
            } else {
                z10 = true;
            }
            iIndexOf++;
        }
        return sb2.toString();
    }

    public static String uYRSwDm(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static boolean zDWsfFRp(CharSequence charSequence, int i10) {
        return charSequence != null && i10 > 0 && i10 == charSequence.length() && aXYSYCVY.matcher(charSequence).matches();
    }

    public static int zPJpxWz(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'a' && c10 <= 'f') {
            return c10 - 'W';
        }
        if (c10 < 'A' || c10 > 'F') {
            return -1;
        }
        return c10 - '7';
    }

    public abstract Gyx10a rjljd6i(VI3TfJlk vI3TfJlk);
}
