package net.one97.paytm.ups.sdk;

import kotlin.Metadata;
import net.one97.paytm.ups.provider.UpsJarvisInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/ups/sdk/UpsSdkInterface;", "", "getSSOToken", "", "isLoggedIn", "", "onLogout", "", "getProvider", "Lnet/one97/paytm/ups/provider/UpsJarvisInterface;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpsSdkInterface {
    UpsJarvisInterface getProvider();

    String getSSOToken();

    boolean isLoggedIn();

    void onLogout();
}
