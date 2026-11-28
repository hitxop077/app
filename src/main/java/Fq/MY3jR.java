package Fq;

import Jq.nWf.npHpAFFKC;
import com.paytm.network.CellularNetworkHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static GU39Hcg eszJ2B0a(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        ArrayList arrayList = new ArrayList();
        boolean zAreEqual = false;
        boolean zAreEqual2 = false;
        boolean zAreEqual3 = false;
        boolean zAreEqual4 = false;
        boolean zAreEqual5 = false;
        for (String str : SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(raw), N1vNRFSd.ihueSqAL), RFQ3AA8.ihueSqAL)) {
            String str2 = npHpAFFKC.lbNtpJyj;
            if (StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(str, (CharSequence) str2), new char[]{'\t'}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 4) {
                    arrayList.add(new HicDZW((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3)));
                }
            } else if (StringsKt.contains$default((CharSequence) str, '=', false, 2, (Object) null)) {
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null);
                String strSubstringAfter$default = StringsKt.substringAfter$default(str, '=', (String) null, 2, (Object) null);
                switch (strSubstringBefore$default.hashCode()) {
                    case -733902135:
                        if (strSubstringBefore$default.equals(CellularNetworkHelper.OUTCOME_AVAILABLE)) {
                            zAreEqual = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case -83969757:
                        if (strSubstringBefore$default.equals("anonymous_exec")) {
                            zAreEqual3 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 69099984:
                        if (strSubstringBefore$default.equals("writable_exec")) {
                            zAreEqual2 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 440983636:
                        if (strSubstringBefore$default.equals("swapped_exec")) {
                            zAreEqual4 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 665569528:
                        if (strSubstringBefore$default.equals("shared_dirty_exec")) {
                            zAreEqual5 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                }
            }
        }
        return new GU39Hcg(zAreEqual, zAreEqual2, zAreEqual3, zAreEqual4, zAreEqual5, arrayList);
    }
}
