package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixDeepLinkHandlerProvider;", "", "handleDeeplink", "", "context", "Landroid/content/Context;", "deeplink", "", "isTransparentActivity", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixDeepLinkHandlerProvider {
    boolean handleDeeplink(Context context, String deeplink);

    boolean handleDeeplink(Context context, String deeplink, boolean isTransparentActivity);
}
