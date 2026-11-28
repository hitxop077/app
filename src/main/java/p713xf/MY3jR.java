package p713xf;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final List aXYSYCVY(String str, boolean z10, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (z10 && str2 != null) {
            if (str3 != null) {
                arrayList.add(str2 + str3 + ".png");
            }
            if (str4 != null) {
                arrayList.add(str2 + str4 + ".png");
            }
        }
        return arrayList;
    }

    public static final String dUI84(boolean z10, String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return (!zDWsfFRp() || z10) ? str : ivfTYNl(str);
    }

    public static final String eLbhX59K(String str) {
        String strReplace = str != null ? new Regex("[^0-9]").replace(str, "") : null;
        if ((strReplace != null ? strReplace.length() : 0) <= 10) {
            return strReplace;
        }
        Intrinsics.checkNotNull(strReplace);
        return StringsKt.takeLast(strReplace, 10);
    }

    public static final String ivfTYNl(String str) {
        String strOZ7qYn = p684wf.MY3jR.eszJ2B0a.oZ7qYn(str);
        return strOZ7qYn == null ? str : strOZ7qYn;
    }

    public static final String oZ7qYn(boolean z10, String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (zDWsfFRp()) {
            if (z10) {
                return ivfTYNl(str);
            }
        } else if (z10) {
            if (Intrinsics.areEqual(p684wf.MY3jR.eszJ2B0a.aXYSYCVY("eas_show_mask_number", Boolean.FALSE), Boolean.TRUE)) {
                return osx7Pl0E(str);
            }
            return null;
        }
        return str;
    }

    public static final String osx7Pl0E(String str) {
        String strELbhX59K = eLbhX59K(str);
        if (strELbhX59K == null || StringsKt.isBlank(strELbhX59K) || strELbhX59K.length() < 10) {
            return str;
        }
        return "+91 " + StringsKt.take(strELbhX59K, 3) + "XXXX" + StringsKt.takeLast(strELbhX59K, 3);
    }

    public static final String rjljd6i() {
        String strQ1ORKN;
        p684wf.MY3jR mY3jR = p684wf.MY3jR.eszJ2B0a;
        if (!Intrinsics.areEqual(mY3jR.aXYSYCVY("eas_vpa_typed_paytm_merchant", Boolean.FALSE), Boolean.TRUE) || (strQ1ORKN = mY3jR.q1ORKN("mt_paytm_verified_merchant", new Object[0])) == null || StringsKt.isBlank(strQ1ORKN) || Intrinsics.areEqual(strQ1ORKN, "mt_paytm_verified_merchant")) {
            return null;
        }
        return strQ1ORKN;
    }

    public static final boolean zDWsfFRp() {
        return Intrinsics.areEqual(p684wf.MY3jR.eszJ2B0a.aXYSYCVY("eas_payee_masking_enabled", Boolean.FALSE), Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    public final W7Cnq5 eszJ2B0a(String str, String str2, String str3, String str4, boolean z10, String str5, String str6, String str7, String str8, String str9, boolean z11, List list, List list2, List list3, boolean z12, boolean z13) {
        LNd998w lNd998w;
        LNd998w lNd998w2;
        LNd998w lNd998w3;
        String strOZ7qYn;
        String strOsx7Pl0E = XbU7b.osx7Pl0E(str3);
        String strOsx7Pl0E2 = XbU7b.osx7Pl0E(str2);
        LNd998w lNd998w4 = null;
        if (!StringsKt.isBlank(strOsx7Pl0E)) {
            lNd998w = new LNd998w(strOsx7Pl0E, list);
        } else {
            if (StringsKt.isBlank(strOsx7Pl0E2)) {
                return null;
            }
            lNd998w = new LNd998w(strOsx7Pl0E2, null);
        }
        if (str9 == null) {
            lNd998w2 = null;
        } else {
            String str10 = !StringsKt.isBlank(str9) ? str9 : null;
            if (str10 != null) {
                String strDUI84 = dUI84(z12, str10);
                if (strDUI84 != null) {
                    str10 = strDUI84;
                }
                lNd998w2 = new LNd998w(str10, list2);
            } else {
                lNd998w2 = null;
            }
        }
        if (z12) {
            if (z13) {
                String strRjljd6i = rjljd6i();
                if (strRjljd6i != null) {
                    lNd998w3 = new LNd998w(strRjljd6i, null);
                    lNd998w4 = lNd998w3;
                }
            } else if (!z11) {
                p684wf.MY3jR mY3jR = p684wf.MY3jR.eszJ2B0a;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(mY3jR.aXYSYCVY("eas_vpa_typed", bool), bool) && str8 != null && !StringsKt.isBlank(str8)) {
                    lNd998w4 = new LNd998w(str8, null);
                }
            }
        } else if (!z11) {
            if (str != null && !StringsKt.isBlank(str)) {
                lNd998w4 = new LNd998w(str, list3);
            } else if (str4 != null && !StringsKt.isBlank(str4) && (strOZ7qYn = oZ7qYn(z10, str4)) != null) {
                lNd998w3 = new LNd998w(strOZ7qYn, null);
                lNd998w4 = lNd998w3;
            }
        }
        String strEszJ2B0a = XbU7b.eszJ2B0a(lNd998w.aXYSYCVY());
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        return new W7Cnq5(lNd998w, lNd998w2, lNd998w4, strEszJ2B0a, aXYSYCVY(str5, z11, str6, str8, str7));
    }
}
