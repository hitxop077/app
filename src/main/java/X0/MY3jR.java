package X0;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(StringBuilder sb2, StringBuilder sb3, String str, List list, int i10, AAnYcst aAnYcst, AAnYcst aAnYcst2, char c10) {
        if (list == null) {
            return;
        }
        HashSet hashSet = new HashSet(2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            String strZDWsfFRp = zDWsfFRp((String) list.get(i12));
            if (strZDWsfFRp != null && !strZDWsfFRp.isEmpty() && !hashSet.contains(strZDWsfFRp)) {
                sb2.append(str);
                sb2.append(aAnYcst2.eszJ2B0a(strZDWsfFRp, i12));
                sb2.append(c10);
                sb3.append(aAnYcst == null ? strZDWsfFRp : aAnYcst.eszJ2B0a(strZDWsfFRp, i12));
                sb3.append('\n');
                i11++;
                if (i11 == i10) {
                    return;
                } else {
                    hashSet.add(strZDWsfFRp);
                }
            }
        }
    }

    public static void eszJ2B0a(StringBuilder sb2, StringBuilder sb3, String str, String str2, AAnYcst aAnYcst, char c10) {
        String strZDWsfFRp = zDWsfFRp(str2);
        if (strZDWsfFRp != null) {
            sb2.append(str);
            sb2.append(aAnYcst.eszJ2B0a(strZDWsfFRp, 0));
            sb2.append(c10);
            sb3.append(strZDWsfFRp);
            sb3.append('\n');
        }
    }

    public static String zDWsfFRp(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        return strTrim;
    }

    public abstract String[] eLbhX59K(List list, String str, List list2, List list3, List list4, List list5, List list6, String str2);
}
