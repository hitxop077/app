package p065c1;

import Ac.RFQ3AA8;
import com.google.zxing.VI3TfJlk;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd extends JmXmcSi {
    public static final Pattern ivfTYNl = Pattern.compile("BEGIN:VCARD", 2);
    public static final Pattern osx7Pl0E = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");
    public static final Pattern dUI84 = Pattern.compile("\r\n[ \t]");
    public static final Pattern oZ7qYn = Pattern.compile("\\\\[nN]");
    public static final Pattern rjljd6i = Pattern.compile("\\\\([,;\\\\])");
    public static final Pattern zPJpxWz = Pattern.compile(SFMiYa.EQUAL_TO);
    public static final Pattern qLLw0g = Pattern.compile(";");
    public static final Pattern q1ORKN = Pattern.compile("(?<!\\\\);+");
    public static final Pattern uTIfLNK0 = Pattern.compile(",");
    public static final Pattern uYRSwDm = Pattern.compile("[;,]");

    public static String[] c1pvtY(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            String str = (String) ((List) it2.next()).get(0);
            if (str != null && !str.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String[] eImdmIyv(Collection collection) {
        String strSubstring;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            List list = (List) it2.next();
            String str = (String) list.get(0);
            if (str != null && !str.isEmpty()) {
                int i10 = 1;
                while (true) {
                    if (i10 >= list.size()) {
                        strSubstring = null;
                        break;
                    }
                    strSubstring = (String) list.get(i10);
                    int iIndexOf = strSubstring.indexOf(61);
                    if (iIndexOf < 0) {
                        break;
                    }
                    if (RFQ3AA8.GTM_KEY_TYPE.equalsIgnoreCase(strSubstring.substring(0, iIndexOf))) {
                        strSubstring = strSubstring.substring(iIndexOf + 1);
                        break;
                    }
                    i10++;
                }
                arrayList.add(strSubstring);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static List jAM6dcNA(CharSequence charSequence, String str, boolean z10, boolean z11) {
        List listRtsRj = rtsRj(charSequence, str, z10, z11);
        if (listRtsRj == null || listRtsRj.isEmpty()) {
            return null;
        }
        return (List) listRtsRj.get(0);
    }

    public static void mTWLV(Iterable iterable) {
        int iIndexOf;
        if (iterable != null) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                List list = (List) it2.next();
                String str = (String) list.get(0);
                String[] strArr = new String[5];
                int i10 = 0;
                int i11 = 0;
                while (i10 < 4 && (iIndexOf = str.indexOf(59, i11)) >= 0) {
                    strArr[i10] = str.substring(i11, iIndexOf);
                    i10++;
                    i11 = iIndexOf + 1;
                }
                strArr[i10] = str.substring(i11);
                StringBuilder sb2 = new StringBuilder(100);
                oyaOvpOs(strArr, 3, sb2);
                oyaOvpOs(strArr, 1, sb2);
                oyaOvpOs(strArr, 2, sb2);
                oyaOvpOs(strArr, 0, sb2);
                oyaOvpOs(strArr, 4, sb2);
                list.set(0, sb2.toString().trim());
            }
        }
    }

    public static void n84TFkA9(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb2) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb2.append(str2);
        }
    }

    public static void oyaOvpOs(String[] strArr, int i10, StringBuilder sb2) {
        String str = strArr[i10];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(' ');
        }
        sb2.append(strArr[i10]);
    }

    public static boolean rJCQt16(CharSequence charSequence) {
        return charSequence == null || osx7Pl0E.matcher(charSequence).matches();
    }

    public static List rtsRj(CharSequence charSequence, String str, boolean z10, boolean z11) {
        int i10;
        int i11;
        ArrayList arrayList;
        String str2;
        String str3;
        int iIndexOf;
        int i12;
        String strReplaceAll;
        int i13;
        int length = str.length();
        int i14 = 0;
        int i15 = 0;
        ArrayList arrayList2 = null;
        while (i15 < length) {
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:]*))?:", 2).matcher(str);
            if (i15 > 0) {
                i15--;
            }
            if (!matcher.find(i15)) {
                break;
            }
            int iEnd = matcher.end(i14);
            int i16 = 1;
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = qLLw0g.split(strGroup);
                int length2 = strArrSplit.length;
                int i17 = i14;
                i11 = i17;
                arrayList = null;
                str2 = null;
                str3 = null;
                while (i17 < length2) {
                    String str4 = strArrSplit[i17];
                    if (arrayList == null) {
                        arrayList = new ArrayList(i16);
                    }
                    arrayList.add(str4);
                    int i18 = i14;
                    String[] strArrSplit2 = zPJpxWz.split(str4, 2);
                    if (strArrSplit2.length > i16) {
                        String str5 = strArrSplit2[i18];
                        String str6 = strArrSplit2[i16];
                        i13 = i16;
                        if ("ENCODING".equalsIgnoreCase(str5) && "QUOTED-PRINTABLE".equalsIgnoreCase(str6)) {
                            i11 = i13;
                        } else if ("CHARSET".equalsIgnoreCase(str5)) {
                            str2 = str6;
                        } else if ("VALUE".equalsIgnoreCase(str5)) {
                            str3 = str6;
                        }
                    } else {
                        i13 = i16;
                    }
                    i17++;
                    i14 = i18;
                    i16 = i13;
                }
                i10 = i14;
            } else {
                i10 = i14;
                i11 = i10;
                arrayList = null;
                str2 = null;
                str3 = null;
            }
            int i19 = i16;
            int i20 = iEnd;
            while (true) {
                iIndexOf = str.indexOf(10, i20);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str.length() - 1) {
                    int i21 = iIndexOf + 1;
                    if (str.charAt(i21) == ' ' || str.charAt(i21) == '\t') {
                        i20 = iIndexOf + 2;
                    }
                }
                if (i11 == 0 || ((iIndexOf <= 0 || str.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str.charAt(iIndexOf - 2) != '='))) {
                    break;
                }
                i20 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i15 = length;
                i14 = i10;
            } else {
                if (iIndexOf <= iEnd) {
                    i12 = i10;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(i19);
                    }
                    if (iIndexOf > 0 && str.charAt(iIndexOf - 1) == '\r') {
                        iIndexOf--;
                    }
                    String strSubstring = str.substring(iEnd, iIndexOf);
                    if (z10) {
                        strSubstring = strSubstring.trim();
                    }
                    if (i11 != 0) {
                        strReplaceAll = yxejkub(strSubstring, str2);
                        if (z11) {
                            strReplaceAll = q1ORKN.matcher(strReplaceAll).replaceAll("\n").trim();
                        }
                    } else {
                        if (z11) {
                            strSubstring = q1ORKN.matcher(strSubstring).replaceAll("\n").trim();
                        }
                        strReplaceAll = rjljd6i.matcher(oZ7qYn.matcher(dUI84.matcher(strSubstring).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                    }
                    if ("uri".equals(str3)) {
                        try {
                            strReplaceAll = URI.create(strReplaceAll).getSchemeSpecificPart();
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (arrayList == null) {
                        ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(strReplaceAll);
                        arrayList2.add(arrayList3);
                        i12 = i10;
                    } else {
                        i12 = i10;
                        arrayList.add(i12, strReplaceAll);
                        arrayList2.add(arrayList);
                    }
                }
                i14 = i12;
                i15 = iIndexOf + 1;
            }
        }
        return arrayList2;
    }

    public static String sMxPLer(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static String yxejkub(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt2 = charSequence.charAt(i10);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    n84TFkA9(byteArrayOutputStream, str, sb2);
                    sb2.append(cCharAt2);
                } else if (i10 < length - 2 && (cCharAt = charSequence.charAt(i10 + 1)) != '\r' && cCharAt != '\n') {
                    i10 += 2;
                    char cCharAt3 = charSequence.charAt(i10);
                    int iZPJpxWz = JmXmcSi.zPJpxWz(cCharAt);
                    int iZPJpxWz2 = JmXmcSi.zPJpxWz(cCharAt3);
                    if (iZPJpxWz >= 0 && iZPJpxWz2 >= 0) {
                        byteArrayOutputStream.write((iZPJpxWz << 4) + iZPJpxWz2);
                    }
                }
            }
            i10++;
        }
        n84TFkA9(byteArrayOutputStream, str, sb2);
        return sb2.toString();
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public LNd998w rjljd6i(VI3TfJlk vI3TfJlk) {
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        Matcher matcher = ivfTYNl.matcher(strELbhX59K);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        List listRtsRj = rtsRj("FN", strELbhX59K, true, false);
        if (listRtsRj == null) {
            listRtsRj = rtsRj("N", strELbhX59K, true, false);
            mTWLV(listRtsRj);
        }
        List listJAM6dcNA = jAM6dcNA("NICKNAME", strELbhX59K, true, false);
        String[] strArrSplit = listJAM6dcNA == null ? null : uTIfLNK0.split((CharSequence) listJAM6dcNA.get(0));
        List listRtsRj2 = rtsRj("TEL", strELbhX59K, true, false);
        List listRtsRj3 = rtsRj("EMAIL", strELbhX59K, true, false);
        List listJAM6dcNA2 = jAM6dcNA("NOTE", strELbhX59K, false, false);
        List listRtsRj4 = rtsRj("ADR", strELbhX59K, true, true);
        List listJAM6dcNA3 = jAM6dcNA("ORG", strELbhX59K, true, true);
        List listJAM6dcNA4 = jAM6dcNA("BDAY", strELbhX59K, true, false);
        if (listJAM6dcNA4 != null && !rJCQt16((CharSequence) listJAM6dcNA4.get(0))) {
            listJAM6dcNA4 = null;
        }
        List listJAM6dcNA5 = jAM6dcNA(RFQ3AA8.GTM_KEY_TITLE, strELbhX59K, true, false);
        List listRtsRj5 = rtsRj(PassbookAppUtils.TYPE_URL, strELbhX59K, true, false);
        List listJAM6dcNA6 = jAM6dcNA("IMPP", strELbhX59K, true, false);
        List listJAM6dcNA7 = jAM6dcNA("GEO", strELbhX59K, true, false);
        String[] strArrSplit2 = listJAM6dcNA7 == null ? null : uYRSwDm.split((CharSequence) listJAM6dcNA7.get(0));
        return new LNd998w(c1pvtY(listRtsRj), strArrSplit, null, c1pvtY(listRtsRj2), eImdmIyv(listRtsRj2), c1pvtY(listRtsRj3), eImdmIyv(listRtsRj3), sMxPLer(listJAM6dcNA6), sMxPLer(listJAM6dcNA2), c1pvtY(listRtsRj4), eImdmIyv(listRtsRj4), sMxPLer(listJAM6dcNA3), sMxPLer(listJAM6dcNA4), sMxPLer(listJAM6dcNA5), c1pvtY(listRtsRj5), (strArrSplit2 == null || strArrSplit2.length == 2) ? strArrSplit2 : null);
    }
}
