package net.one97.paytm.utils;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class RNKsLmd {
    public static final Comparator eszJ2B0a = new MY3jR();
    public static Comparator aXYSYCVY = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            int iCompare = String.CASE_INSENSITIVE_ORDER.compare(String.valueOf(str.charAt(0)), String.valueOf(str2.charAt(0)));
            return iCompare == 0 ? Integer.compare(Integer.parseInt(str.substring(1)), Integer.parseInt(str2.substring(1))) : iCompare;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return num.intValue() - num2.intValue();
        }
    }

    public static String aXYSYCVY(String str) {
        ArrayList arrayList;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    String strTrim = str.substring(0, str.indexOf(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)).trim();
                    List listAsList = Arrays.asList(str.substring(str.indexOf(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER) + 1).trim().split("\\s*,\\s*"));
                    if (listAsList != null) {
                        arrayList = new ArrayList(listAsList);
                        Collections.sort(arrayList, aXYSYCVY);
                    } else {
                        arrayList = null;
                    }
                    String strEszJ2B0a = eszJ2B0a(arrayList);
                    if (TextUtils.isEmpty(strEszJ2B0a)) {
                        sb2.append(str);
                    } else {
                        if (!TextUtils.isEmpty(strTrim)) {
                            sb2.append(strTrim);
                            sb2.append(" - ");
                        }
                        sb2.append(strEszJ2B0a);
                    }
                    return sb2.toString();
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return null;
    }

    public static String eszJ2B0a(ArrayList arrayList) {
        char cCharAt;
        int i10;
        try {
            StringBuilder sb2 = new StringBuilder();
            char cCharAt2 = ((String) arrayList.get(0)).charAt(0);
            int i11 = Integer.parseInt(((String) arrayList.get(0)).substring(1));
            int i12 = i11;
            int i13 = 1;
            while (i13 <= arrayList.size()) {
                if (i13 != arrayList.size()) {
                    String str = (String) arrayList.get(i13);
                    i10 = Integer.parseInt(str.substring(1));
                    cCharAt = str.charAt(0);
                } else {
                    cCharAt = '*';
                    i10 = -1;
                }
                if (cCharAt != cCharAt2 || i10 - i12 > 1 || i13 == arrayList.size()) {
                    if (sb2.length() > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(cCharAt2);
                    sb2.append(i11);
                    int i14 = i12 - i11;
                    if (i14 > 1) {
                        sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
                        sb2.append(cCharAt2);
                        sb2.append(i12);
                    } else if (i14 == 1) {
                        sb2.append(", ");
                        sb2.append(cCharAt2);
                        sb2.append(i12);
                    }
                    if (cCharAt != cCharAt2) {
                        cCharAt2 = cCharAt;
                    }
                    i11 = i10;
                }
                i13++;
                i12 = i10;
            }
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
