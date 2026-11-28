package Eq;

import com.paytm.network.CellularNetworkHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static HicDZW eszJ2B0a(String raw) {
        int i10 = 1;
        Intrinsics.checkNotNullParameter(raw, "raw");
        ArrayList arrayList = new ArrayList();
        boolean zAreEqual = false;
        boolean zAreEqual2 = false;
        boolean zAreEqual3 = false;
        boolean zAreEqual4 = false;
        boolean zAreEqual5 = false;
        boolean zAreEqual6 = false;
        int iIntValue = 0;
        for (String str : SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(raw), AAnYcst.ihueSqAL), N1vNRFSd.ihueSqAL)) {
            if (StringsKt.startsWith$default(str, "FINDING=", false, 2, (Object) null)) {
                String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "FINDING=");
                char[] cArr = new char[i10];
                cArr[0] = '\t';
                List listSplit$default = StringsKt.split$default((CharSequence) strRemovePrefix, cArr, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 4) {
                    arrayList.add(new MY3jR((String) listSplit$default.get(0), (String) listSplit$default.get(i10), (String) listSplit$default.get(2), (String) listSplit$default.get(3)));
                }
            } else if (StringsKt.contains$default((CharSequence) str, '=', false, 2, (Object) null)) {
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null);
                String strSubstringAfter$default = StringsKt.substringAfter$default(str, '=', (String) null, 2, (Object) null);
                switch (strSubstringBefore$default.hashCode()) {
                    case -1639398647:
                        if (strSubstringBefore$default.equals("inline_hook")) {
                            zAreEqual3 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case -831000127:
                        if (strSubstringBefore$default.equals("prologue_modified")) {
                            zAreEqual4 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case -733902135:
                        if (strSubstringBefore$default.equals(CellularNetworkHelper.OUTCOME_AVAILABLE)) {
                            zAreEqual = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case -313395875:
                        if (strSubstringBefore$default.equals("got_plt_hook")) {
                            zAreEqual2 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 474922009:
                        if (strSubstringBefore$default.equals("modified_count")) {
                            Integer intOrNull = StringsKt.toIntOrNull(strSubstringAfter$default);
                            iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                        }
                        break;
                    case 1602720285:
                        if (strSubstringBefore$default.equals("trampoline")) {
                            zAreEqual5 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 1984775120:
                        if (strSubstringBefore$default.equals("suspicious_jump")) {
                            zAreEqual6 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                }
            }
            i10 = 1;
        }
        return new HicDZW(zAreEqual, zAreEqual2, zAreEqual3, zAreEqual4, zAreEqual5, zAreEqual6, iIntValue, arrayList);
    }
}
