package net.one97.paytm.nativesdk.instruments.upicollect;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/UpiCollectValidateVpaPolicy;", "", "<init>", "()V", "shouldBypassValidateVpa", "", "isDeferredCheckout", "isSubscriptionFlow", "isNumericIdSelected", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCollectValidateVpaPolicy {
    public static final int $stable = 0;
    public static final UpiCollectValidateVpaPolicy INSTANCE = new UpiCollectValidateVpaPolicy();

    private UpiCollectValidateVpaPolicy() {
    }

    @JvmStatic
    public static final boolean shouldBypassValidateVpa(boolean isDeferredCheckout, boolean isSubscriptionFlow, boolean isNumericIdSelected) {
        return (!isDeferredCheckout || isSubscriptionFlow || isNumericIdSelected) ? false : true;
    }
}
