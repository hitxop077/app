package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.view.ContextThemeWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixRestringProvider;", "Lnet/one97/paytm/phoenix/provider/PaytmH5RestringProvider;", "<init>", "()V", "attachContextThemeWrapper", "Landroid/content/Context;", "context", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixRestringProvider implements PaytmH5RestringProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PaytmH5RestringProvider
    public Context attachContextThemeWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNull(contextThemeWrapperOsx7Pl0E, "null cannot be cast to non-null type android.content.Context");
        return contextThemeWrapperOsx7Pl0E;
    }
}
