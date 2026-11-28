package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0006J#\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmPhoenixWhitelistAppDataProvider;", "", "", "appUniqueId", "", "isAppWhitelisted", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "LSi/N1vNRFSd;", "callback", "", "doesAppExist", "(Ljava/lang/String;Landroid/content/Context;LSi/N1vNRFSd;)V", "url", "isDomainWhitelisted", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "setBackendDataToBundle", "(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "isAppWhitelistedForSwitchMobileNetwork", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaytmPhoenixWhitelistAppDataProvider {
    void doesAppExist(String appUniqueId, Context context, Si.N1vNRFSd callback);

    boolean isAppWhitelisted(String appUniqueId);

    boolean isAppWhitelistedForSwitchMobileNetwork(String appUniqueId);

    boolean isDomainWhitelisted(String url);

    Bundle setBackendDataToBundle(String appUniqueId, Bundle bundle);
}
