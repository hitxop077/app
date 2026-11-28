package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.os.Bundle;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.h5sdk.PaytmH5GtmDataLoader;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ#\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixWhiteListAppDataProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PaytmPhoenixWhitelistAppDataProvider;", "<init>", "()V", "", "appUniqueId", "Landroid/content/Context;", "context", "LSi/N1vNRFSd;", "callback", "", "doesAppExist", "(Ljava/lang/String;Landroid/content/Context;LSi/N1vNRFSd;)V", "", "isAppWhitelisted", "(Ljava/lang/String;)Z", "whitelisedAIDKey", "(Ljava/lang/String;Ljava/lang/String;)Z", "isAppWhitelistedForSwitchMobileNetwork", "url", "isDomainWhitelisted", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "setBackendDataToBundle", "(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixWhiteListAppDataProviderImpl implements PaytmPhoenixWhitelistAppDataProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider
    public void doesAppExist(String appUniqueId, Context context, Si.N1vNRFSd callback) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Lp.RFQ3AA8.eLbhX59K() || PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.BACKEND_CONFIG_STATUS)) {
            net.one97.paytm.h5.provider.RFQ3AA8.rtsRj(context, appUniqueId, new net.one97.paytm.h5.provider.RFQ3AA8.MY3jR(callback) { // from class: net.one97.paytm.phoenix.provider.PhoenixWhiteListAppDataProviderImpl.doesAppExist.1
                final /* synthetic */ Si.N1vNRFSd $callback;

                @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
                public void onAppDataFetched(p712xd.MY3jR appData, boolean fromLocalMap) {
                    throw null;
                }

                @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
                public void onError(net.one97.paytm.h5.provider.RFQ3AA8.AAnYcst miniAppDataError) {
                    Intrinsics.checkNotNullParameter(miniAppDataError, "miniAppDataError");
                    throw null;
                }
            });
        } else {
            callback.eszJ2B0a(Boolean.TRUE);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider
    public boolean isAppWhitelisted(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        return isAppWhitelisted(appUniqueId, "whitelisted_aids_auth");
    }

    @Override // net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider
    public boolean isAppWhitelistedForSwitchMobileNetwork(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Set setMTWLV = PhoenixDomainControlHelper.eszJ2B0a.mTWLV();
        if (setMTWLV != null) {
            return setMTWLV.contains(appUniqueId);
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider
    public boolean isDomainWhitelisted(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        PhoenixDomainControlHelper phoenixDomainControlHelper = PhoenixDomainControlHelper.eszJ2B0a;
        return p497q7.Lx1jI.lJEvO(url, phoenixDomainControlHelper.jAM6dcNA(), phoenixDomainControlHelper.rJCQt16());
    }

    @Override // net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider
    public Bundle setBackendDataToBundle(String appUniqueId, Bundle bundle) {
        p712xd.N1vNRFSd urlMetaInfo;
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Bundle bundle2 = new Bundle();
        p712xd.MY3jR mY3jRRJCQt16 = net.one97.paytm.h5.provider.RFQ3AA8.rJCQt16(appUniqueId);
        if (mY3jRRJCQt16 != null) {
            bundle2.putString("app_name", mY3jRRJCQt16.getAppName());
            p712xd.RFQ3AA8 metaInfo = mY3jRRJCQt16.getMetaInfo();
            String icon = null;
            bundle2.putString("category", metaInfo != null ? metaInfo.getCategoryName() : null);
            p712xd.RFQ3AA8 metaInfo2 = mY3jRRJCQt16.getMetaInfo();
            bundle2.putString("title", metaInfo2 != null ? metaInfo2.getTitle() : null);
            p712xd.RFQ3AA8 metaInfo3 = mY3jRRJCQt16.getMetaInfo();
            bundle2.putString("subtitle", metaInfo3 != null ? metaInfo3.getSubtitle() : null);
            p712xd.RFQ3AA8 metaInfo4 = mY3jRRJCQt16.getMetaInfo();
            if (metaInfo4 != null && (urlMetaInfo = metaInfo4.getUrlMetaInfo()) != null) {
                icon = urlMetaInfo.getIcon();
            }
            bundle2.putString(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, icon);
            bundle2.putString("appType", mY3jRRJCQt16.getAppType());
            bundle2.putString("clientId", mY3jRRJCQt16.clientId);
            bundle2.putString("vertical_name", mY3jRRJCQt16.getVerticalName());
            if (bundle != null) {
                bundle.putBundle("Phoenix SDK Params", bundle2);
            }
        }
        return bundle;
    }

    public final boolean isAppWhitelisted(String appUniqueId, String whitelisedAIDKey) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(whitelisedAIDKey, "whitelisedAIDKey");
        List<String> whitelistAid = PaytmH5GtmDataLoader.getInstance().getWhitelistAid(whitelisedAIDKey);
        if (whitelistAid != null) {
            return whitelistAid.contains(appUniqueId);
        }
        return false;
    }
}
