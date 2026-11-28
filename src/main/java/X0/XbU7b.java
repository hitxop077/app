package X0;

import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends MY3jR {
    public static String dUI84(int i10) {
        if (i10 == 10 || i10 == 17 || i10 == 18) {
            return "work";
        }
        switch (i10) {
            case 1:
            case 2:
            case 5:
            case 6:
                return "home";
            case 3:
            case 4:
                return "work";
            default:
                return null;
        }
    }

    public static List ivfTYNl(Collection collection, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < collection.size(); i10++) {
            if (list.size() <= i10) {
                arrayList.add(null);
            } else {
                HashMap map = new HashMap();
                arrayList.add(map);
                HashSet hashSet = new HashSet();
                map.put(Ac.RFQ3AA8.GTM_KEY_TYPE, hashSet);
                String str = (String) list.get(i10);
                Integer numOsx7Pl0E = osx7Pl0E(str);
                if (numOsx7Pl0E == null) {
                    hashSet.add(str);
                } else {
                    String strOZ7qYn = oZ7qYn(numOsx7Pl0E.intValue());
                    String strDUI84 = dUI84(numOsx7Pl0E.intValue());
                    if (strOZ7qYn != null) {
                        hashSet.add(strOZ7qYn);
                    }
                    if (strDUI84 != null) {
                        hashSet.add(strDUI84);
                    }
                }
            }
        }
        return arrayList;
    }

    public static String oZ7qYn(int i10) {
        if (i10 == 4 || i10 == 5) {
            return "fax";
        }
        if (i10 == 6) {
            return "pager";
        }
        if (i10 == 13) {
            return "fax";
        }
        if (i10 == 16) {
            return "textphone";
        }
        if (i10 == 18) {
            return "pager";
        }
        if (i10 != 20) {
            return null;
        }
        return "text";
    }

    public static Integer osx7Pl0E(String str) {
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // X0.MY3jR
    public String[] eLbhX59K(List list, String str, List list2, List list3, List list4, List list5, List list6, String str2) {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("BEGIN:VCARD");
        sb2.append('\n');
        sb2.append("VERSION:3.0");
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder(100);
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        MY3jR.aXYSYCVY(sb2, sb3, "N", list, 1, null, w7Cnq5, '\n');
        MY3jR.eszJ2B0a(sb2, sb3, "ORG", str, w7Cnq5, '\n');
        MY3jR.aXYSYCVY(sb2, sb3, "ADR", list2, 1, null, w7Cnq5, '\n');
        List listIvfTYNl = ivfTYNl(list3, list4);
        MY3jR.aXYSYCVY(sb2, sb3, "TEL", list3, IntCompanionObject.MAX_VALUE, new GU39Hcg(listIvfTYNl), new W7Cnq5(listIvfTYNl), '\n');
        MY3jR.aXYSYCVY(sb2, sb3, "EMAIL", list5, IntCompanionObject.MAX_VALUE, null, w7Cnq5, '\n');
        MY3jR.aXYSYCVY(sb2, sb3, PassbookAppUtils.TYPE_URL, list6, IntCompanionObject.MAX_VALUE, null, w7Cnq5, '\n');
        MY3jR.eszJ2B0a(sb2, sb3, "NOTE", str2, w7Cnq5, '\n');
        sb2.append("END:VCARD");
        sb2.append('\n');
        return new String[]{sb2.toString(), sb3.toString()};
    }
}
