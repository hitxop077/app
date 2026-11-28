package net.one97.paytm.postpaymentsdk.util;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ItX6BnZf {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final long[] aXYSYCVY = {250, 800, 1600};
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{"custom-fail-primary-card", "custom-primary-card", "mandate-primary-card", PostPaymentConstants.PRIMARY_CARD_V2_TYPE, PostPaymentConstants.CASHBACK_CARD_TYPE, "custom-secondary-card", "bottom-logos-view", "custom-empty-card", "custom-upi-card"});
    public static final int zDWsfFRp = 8;

    public final boolean aXYSYCVY(boolean z10, boolean z11, boolean z12) {
        return z10 || z11 || z12;
    }

    public final boolean eLbhX59K(String str, String str2) {
        if (str2 == null || !eLbhX59K.contains(str2)) {
            return Intrinsics.areEqual(str, "custom");
        }
        return true;
    }

    public final long[] eszJ2B0a() {
        return aXYSYCVY;
    }

    public final boolean ivfTYNl(boolean z10, TransactionStatus transactionStatus, boolean z11, boolean z12) {
        return z10 || transactionStatus != TransactionStatus.PROCESSING || !z11 || z12;
    }

    public final boolean osx7Pl0E(boolean z10, TransactionStatus transactionStatus, boolean z11, boolean z12) {
        return !ivfTYNl(z10, transactionStatus, z11, z12);
    }

    public final boolean zDWsfFRp(boolean z10) {
        return z10;
    }
}
