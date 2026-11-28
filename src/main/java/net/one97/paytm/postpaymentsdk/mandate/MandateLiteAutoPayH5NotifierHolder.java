package net.one97.paytm.postpaymentsdk.mandate;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/mandate/MandateLiteAutoPayH5NotifierHolder;", "", "<init>", "()V", "notifier", "Lnet/one97/paytm/postpaymentsdk/mandate/MandateLiteAutoPayH5Notifier;", "getNotifier", "()Lnet/one97/paytm/postpaymentsdk/mandate/MandateLiteAutoPayH5Notifier;", "setNotifier", "(Lnet/one97/paytm/postpaymentsdk/mandate/MandateLiteAutoPayH5Notifier;)V", "clear", "", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandateLiteAutoPayH5NotifierHolder {
    private static volatile MandateLiteAutoPayH5Notifier notifier;
    public static final MandateLiteAutoPayH5NotifierHolder INSTANCE = new MandateLiteAutoPayH5NotifierHolder();
    public static final int $stable = 8;

    private MandateLiteAutoPayH5NotifierHolder() {
    }

    public final void clear() {
        notifier = null;
    }

    public final MandateLiteAutoPayH5Notifier getNotifier() {
        return notifier;
    }

    public final void setNotifier(MandateLiteAutoPayH5Notifier mandateLiteAutoPayH5Notifier) {
        notifier = mandateLiteAutoPayH5Notifier;
    }
}
