package net.one97.paytm.referral.utility;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GU39Hcg {
    public static boolean eszJ2B0a(Context context, String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                ArrayList arrayList = new ArrayList(Arrays.asList(p497q7.Lx1jI.aNB31q(context).trim().split("\\.")));
                ArrayList arrayList2 = new ArrayList(Arrays.asList(str.trim().split("\\.")));
                if (arrayList.size() < 3) {
                    arrayList.add("0");
                }
                if (arrayList2.size() < 3) {
                    arrayList2.add("0");
                }
                if (Integer.parseInt((String) arrayList.get(0)) > Integer.parseInt((String) arrayList2.get(0))) {
                    return true;
                }
                if (Integer.parseInt((String) arrayList.get(0)) == Integer.parseInt((String) arrayList2.get(0))) {
                    if (Integer.parseInt((String) arrayList.get(1)) > Integer.parseInt((String) arrayList2.get(1))) {
                        return true;
                    }
                    if (Integer.parseInt((String) arrayList.get(1)) == Integer.parseInt((String) arrayList2.get(1))) {
                        String strSubstring = (String) arrayList.get(2);
                        String str2 = (String) arrayList2.get(2);
                        if (strSubstring.length() > 2) {
                            strSubstring = strSubstring.substring(0, 2);
                            str2 = str2 + "0";
                        } else if (strSubstring.length() > 1) {
                            str2 = str2 + "0";
                        }
                        if (Integer.parseInt(strSubstring) >= Integer.parseInt(str2)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
