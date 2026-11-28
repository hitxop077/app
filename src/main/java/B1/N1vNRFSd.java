package B1;

import H1.W7Cnq5;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final Pattern eszJ2B0a = Pattern.compile("<(head)( [^>]*)?>", 2);
    public static final Pattern aXYSYCVY = Pattern.compile("<(head)( [^>]*)?/>", 2);
    public static final Pattern eLbhX59K = Pattern.compile("<(body)( [^>]*?)?>", 2);
    public static final Pattern zDWsfFRp = Pattern.compile("<(body)( [^>]*?)?/>", 2);
    public static final Pattern ivfTYNl = Pattern.compile("<(html)( [^>]*?)?>", 2);
    public static final Pattern osx7Pl0E = Pattern.compile("<(html)( [^>]*?)?/>", 2);
    public static final Pattern dUI84 = Pattern.compile("<!DOCTYPE [^>]*>", 2);

    public static boolean aXYSYCVY(int i10, int[][] iArr) {
        if (iArr != null) {
            for (int[] iArr2 : iArr) {
                if (i10 >= iArr2[0] && i10 <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean eLbhX59K(String str, StringBuilder sb2, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i10 = 0;
        while (matcher.find(i10)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (!aXYSYCVY(iStart, iArr)) {
                sb2.append(str.substring(0, matcher.end()));
                sb2.append(str2);
                sb2.append(str.substring(matcher.end()));
                return true;
            }
            i10 = iEnd;
        }
        return false;
    }

    public static String eszJ2B0a(String str, String str2) {
        W7Cnq5.osx7Pl0E(str, "HTML is null or empty");
        int[][] iArrZDWsfFRp = zDWsfFRp(str);
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length() + 16);
        if (osx7Pl0E(str, sb2, aXYSYCVY, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        if (eLbhX59K(str, sb2, eszJ2B0a, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        if (osx7Pl0E(str, sb2, zDWsfFRp, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        if (eLbhX59K(str, sb2, eLbhX59K, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        if (osx7Pl0E(str, sb2, osx7Pl0E, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        if (eLbhX59K(str, sb2, ivfTYNl, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        if (eLbhX59K(str, sb2, dUI84, str2, iArrZDWsfFRp)) {
            return sb2.toString();
        }
        return str2 + str;
    }

    public static String ivfTYNl(String str, String str2) {
        return eszJ2B0a(str2, "<script type=\"text/javascript\">" + str + "</script>");
    }

    public static boolean osx7Pl0E(String str, StringBuilder sb2, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i10 = 0;
        while (matcher.find(i10)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (!aXYSYCVY(iStart, iArr)) {
                sb2.append(str.substring(0, matcher.end() - 2));
                sb2.append(">");
                sb2.append(str2);
                sb2.append("</");
                sb2.append(matcher.group(1));
                sb2.append(">");
                sb2.append(str.substring(matcher.end()));
                return true;
            }
            i10 = iEnd;
        }
        return false;
    }

    public static int[][] zDWsfFRp(String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int iIndexOf = str.indexOf("<!--", i10);
            if (iIndexOf >= 0) {
                int iIndexOf2 = str.indexOf("-->", iIndexOf);
                if (iIndexOf2 >= 0) {
                    arrayList.add(new int[]{iIndexOf, iIndexOf2});
                    i10 = iIndexOf2 + 3;
                } else {
                    arrayList.add(new int[]{iIndexOf, length});
                }
            }
            i10 = length;
        }
        return (int[][]) arrayList.toArray((int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 2));
    }
}
