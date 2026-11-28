package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"UPI_NEW_INSTRUMENT_ADDITION", "UPI_ONBOARDING", "UPI_RE_REGISTRATION"});
    public static final int eLbhX59K = 8;

    public final VVpVRy eLbhX59K(U080F u080f, int i10) {
        return new VVpVRy(false, u080f, i10);
    }

    public final VVpVRy eszJ2B0a(boolean z10, List instruments, String str, boolean z11, boolean z12, boolean z13, Set excludedPaymentModes) {
        int i10;
        int i11;
        Object next;
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(excludedPaymentModes, "excludedPaymentModes");
        List list = instruments;
        boolean z14 = list instanceof Collection;
        if (z14 && list.isEmpty()) {
            i10 = 0;
        } else {
            Iterator it2 = list.iterator();
            i10 = 0;
            while (it2.hasNext()) {
                if (((p291jf.HicDZW) it2.next()).dUI84() == p291jf.JQAVH.ENABLED && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z14 && list.isEmpty()) {
            i11 = 0;
        } else {
            Iterator it3 = list.iterator();
            i11 = 0;
            while (it3.hasNext()) {
                if (!aXYSYCVY.contains(((p291jf.HicDZW) it3.next()).rtsRj()) && (i11 = i11 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z11 && !z12) {
            aXYSYCVY("ineligible: feature_disabled enabledCount=" + i10);
            return eLbhX59K(U080F.MY3jR.aXYSYCVY, i10);
        }
        if (z13) {
            aXYSYCVY("ineligible: instrument_level_error enabledCount=" + i10);
            return eLbhX59K(U080F.AAnYcst.aXYSYCVY, i10);
        }
        if (!z10) {
            aXYSYCVY("ineligible: not_intent_flow enabledCount=" + i10);
            return eLbhX59K(U080F.RFQ3AA8.aXYSYCVY, i10);
        }
        Iterator it4 = list.iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while (!Intrinsics.areEqual(((p291jf.HicDZW) next).osx7Pl0E(), str));
        p291jf.HicDZW hicDZW = (p291jf.HicDZW) next;
        if (hicDZW == null || hicDZW.dUI84() != p291jf.JQAVH.ENABLED) {
            aXYSYCVY("ineligible: selected_instrument_not_happy_case selectedNull=" + (hicDZW == null) + " status=" + (hicDZW != null ? hicDZW.dUI84() : null) + " enabledCount=" + i10);
            return eLbhX59K(U080F.N1vNRFSd.aXYSYCVY, i10);
        }
        Set set = excludedPaymentModes;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it5 = set.iterator();
            while (it5.hasNext()) {
                if (StringsKt.equals((String) it5.next(), hicDZW.qLLw0g(), true)) {
                    aXYSYCVY("ineligible: instrument_excluded mode=" + hicDZW.qLLw0g() + " enabledCount=" + i10);
                    return eLbhX59K(U080F.LNd998w.aXYSYCVY, i10);
                }
            }
        }
        if (!z12 && i11 > 1) {
            aXYSYCVY("ineligible: single_bank_rule_not_met linkedAccountCount=" + i11 + " threshold=1 enabledCount=" + i10);
            return eLbhX59K(U080F.XbU7b.aXYSYCVY, i10);
        }
        aXYSYCVY("eligible enabledCount=" + i10 + " singleMode=" + z11 + " anyMode=" + z12);
        return new VVpVRy(true, null, i10);
    }

    public static final void aXYSYCVY(String str) {
    }
}
