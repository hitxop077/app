package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0006H&J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H&J4\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H&J\u001c\u0010\u0015\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0017H&J\u001c\u0010\u0018\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H&J\u001a\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixDomainControlPermissionProvider;", "", "doesMerchantAppHasPermissionToOpenThisDomain", "Lkotlin/Pair;", "", "baseDomain", "", "redirectionUrlDomain", "doesMerchantAppHasPermissionToOpenUrlWithThisExtension", "filExtension", p497q7.SFMiYa.KEY_CONTACT_MIMETYPE, "doesMerchantAppHasPermissionToOpenUriScheme", "scheme", "doesAppHasPermissionToAccessThisBridge", "appId", "bridgeName", "doesAppHasPermissionToOpenThisDomain", CJRConstants.KEY_DOMAIN, "activity", "Landroid/app/Activity;", "url", "doesRedirectionUrlContainsRequestHeader", Item.CTA_URL_TYPE_MAP, "", "doesRedirectionUrlContainsExtension", "doesRedirectedUrlContainsSchema", "redirectedurl", "canUrlSchemeRedirectToExternalApp", "appUiqueId", "redirectedUrl", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixDomainControlPermissionProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Pair doesAppHasPermissionToOpenThisDomain$default(PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, String str, Activity activity, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doesAppHasPermissionToOpenThisDomain");
            }
            if ((i10 & 2) != 0) {
                activity = null;
            }
            return phoenixDomainControlPermissionProvider.doesAppHasPermissionToOpenThisDomain(str, activity, str2);
        }

        public static /* synthetic */ boolean doesRedirectionUrlContainsExtension$default(PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doesRedirectionUrlContainsExtension");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            return phoenixDomainControlPermissionProvider.doesRedirectionUrlContainsExtension(str, str2);
        }
    }

    boolean canUrlSchemeRedirectToExternalApp(String appUiqueId, String redirectedUrl);

    boolean doesAppHasPermissionToAccessThisBridge(String appId, String bridgeName);

    Pair<Boolean, Boolean> doesAppHasPermissionToOpenThisDomain(String domain, Activity activity, String url);

    Pair<Boolean, Boolean> doesMerchantAppHasPermissionToOpenThisDomain(String baseDomain, String redirectionUrlDomain);

    boolean doesMerchantAppHasPermissionToOpenUriScheme(String scheme);

    boolean doesMerchantAppHasPermissionToOpenUrlWithThisExtension(String filExtension, String mimeType);

    boolean doesRedirectedUrlContainsSchema(String redirectedurl);

    boolean doesRedirectionUrlContainsExtension(String filExtension, String mimeType);

    boolean doesRedirectionUrlContainsRequestHeader(Map<String, String> map);
}
