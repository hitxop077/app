package Bh;

import Ac.HicDZW;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final C0011MY3jR aXYSYCVY = new C0011MY3jR(null);
    public static final int eLbhX59K = 8;
    public Eh.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: Bh.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0011MY3jR {
        public /* synthetic */ C0011MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0011MY3jR() {
        }
    }

    public MY3jR(Eh.MY3jR passbookRolloutData) {
        Intrinsics.checkNotNullParameter(passbookRolloutData, "passbookRolloutData");
        this.eszJ2B0a = passbookRolloutData;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    public final boolean aXYSYCVY(String featureName) {
        Integer intOrNull;
        int iIntValue;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        featureName.length();
        if (featureName.length() == 0) {
            return false;
        }
        List listEszJ2B0a = this.eszJ2B0a.eszJ2B0a("PassbookWhiteListedUserFor_" + featureName);
        int iELbhX59K = this.eszJ2B0a.eLbhX59K("PassbookRolloutPercentageFor_" + featureName);
        Pair pairAXYSYCVY = this.eszJ2B0a.aXYSYCVY("PassbookRolloutPercentageRangeFor_" + featureName);
        Objects.toString(listEszJ2B0a);
        String userId = this.eszJ2B0a.getUserId();
        if (userId != null) {
            try {
                if (userId.length() == 0 || userId.length() < 2 || (intOrNull = StringsKt.toIntOrNull(StringsKt.slice(userId, new IntRange(userId.length() - 2, userId.length() - 1)))) == null) {
                    iIntValue = -1;
                } else {
                    iIntValue = intOrNull.intValue();
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        } else {
            iIntValue = -1;
        }
        if (iIntValue == -1) {
            return false;
        }
        if (!CollectionsKt.contains(listEszJ2B0a, userId)) {
            if (iELbhX59K == -1) {
                return false;
            }
            if (iELbhX59K <= 99 && ((iELbhX59K < 0 || iIntValue > iELbhX59K) && !eszJ2B0a(iIntValue, pairAXYSYCVY))) {
                return false;
            }
        }
        return true;
    }

    public final boolean eszJ2B0a(int i10, Pair pair) {
        if (pair == null) {
            return false;
        }
        return i10 <= ((Number) pair.getSecond()).intValue() && ((Number) pair.getFirst()).intValue() <= i10;
    }
}
