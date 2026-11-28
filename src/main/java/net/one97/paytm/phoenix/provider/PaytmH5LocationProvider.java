package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmH5LocationProvider;", "", "getCurrentLocation", "", "activity", "Landroid/app/Activity;", "callback", "Lnet/one97/paytm/phoenix/provider/PaytmH5LocationProviderCallback;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaytmH5LocationProvider {
    void getCurrentLocation(Activity activity, PaytmH5LocationProviderCallback callback);
}
