package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.net.Uri;
import com.google.android.exoplayer2.WRf.SMGb;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;
import net.one97.storefront.modal.sfcommon.Item;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J2\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016J(\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u001c\u001a\u00020\u00072\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixDomainControlPermissionProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixDomainControlPermissionProvider;", "<init>", "()V", RkpDetection.RKP_TAG, "", "doesMerchantAppHasPermissionToOpenUrlWithThisExtension", "", "filExtension", p497q7.SFMiYa.KEY_CONTACT_MIMETYPE, "doesRedirectionUrlContainsExtension", "doesRedirectionUrlContainsRequestHeader", Item.CTA_URL_TYPE_MAP, "", "doesAppHasPermissionToAccessThisBridge", "appId", "bridgeName", "doesAppHasPermissionToOpenThisDomain", "Lkotlin/Pair;", CJRConstants.KEY_DOMAIN, "activity", "Landroid/app/Activity;", "url", "doesMerchantAppHasPermissionToOpenThisDomain", "baseDomain", "redirectionUrlDomain", "doesMerchantAppHasPermissionToOpenUriScheme", "scheme", "checkForRedirectionUrlDomainInList", "domainList", "", "doesRedirectedUrlContainsSchema", "redirectedurl", "canUrlSchemeRedirectToExternalApp", "appUniqueId", "redirectedUrl", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixDomainControlPermissionProviderImpl implements PhoenixDomainControlPermissionProvider {
    public static final int $stable = 0;
    private final String TAG = PhoenixDomainControlPermissionProviderImpl.class.getSimpleName() + "Url Redirection";

    private final boolean checkForRedirectionUrlDomainInList(List<String> domainList, String redirectionUrlDomain) {
        String str;
        Integer numValueOf;
        Objects.toString(domainList);
        if (domainList.contains(redirectionUrlDomain)) {
            return true;
        }
        if (redirectionUrlDomain != null) {
            str = redirectionUrlDomain;
            numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
        } else {
            str = redirectionUrlDomain;
            numValueOf = null;
        }
        if ((numValueOf != null && numValueOf.intValue() == -1) || numValueOf == null) {
            return false;
        }
        String strSubstring = str.substring(numValueOf.intValue() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return checkForRedirectionUrlDomainInList(domainList, strSubstring);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean canUrlSchemeRedirectToExternalApp(String appUniqueId, String redirectedUrl) {
        Set set;
        Uri uri;
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Map mapQLLw0g = PhoenixDomainControlHelper.eszJ2B0a.qLLw0g();
        if (mapQLLw0g != null && (set = (Set) mapQLLw0g.get(appUniqueId)) != null) {
            String scheme = (redirectedUrl == null || (uri = Uri.parse(redirectedUrl)) == null) ? null : uri.getScheme();
            String str = scheme == null || StringsKt.isBlank(scheme) ? null : scheme;
            if (str != null && set.contains(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean doesAppHasPermissionToAccessThisBridge(String appId, String bridgeName) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        return true;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public Pair<Boolean, Boolean> doesAppHasPermissionToOpenThisDomain(String domain, Activity activity, String url) {
        List<String> listZDWsfFRp = PhoenixDomainControlHelper.eszJ2B0a.zDWsfFRp();
        Objects.toString(listZDWsfFRp);
        if (listZDWsfFRp != null) {
            for (String str : listZDWsfFRp) {
                if (domain != null && StringsKt.contains$default((CharSequence) domain, (CharSequence) str, false, 2, (Object) null)) {
                    return new Pair<>(Boolean.TRUE, Boolean.FALSE);
                }
            }
        }
        Boolean boolValueOf = url != null ? Boolean.valueOf(p497q7.Lx1jI.lJEvO(url, PhoenixDomainControlHelper.eszJ2B0a.jAM6dcNA(), null)) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            return new Pair<>(Boolean.FALSE, bool);
        }
        Boolean bool2 = Boolean.FALSE;
        return new Pair<>(bool2, bool2);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public Pair<Boolean, Boolean> doesMerchantAppHasPermissionToOpenThisDomain(String baseDomain, String redirectionUrlDomain) {
        PhoenixDomainControlHelper phoenixDomainControlHelper = PhoenixDomainControlHelper.eszJ2B0a;
        List listOyaOvpOs = phoenixDomainControlHelper.oyaOvpOs(baseDomain);
        List<String> listZDWsfFRp = phoenixDomainControlHelper.zDWsfFRp();
        List listELbhX59K = phoenixDomainControlHelper.eLbhX59K();
        if (listZDWsfFRp != null) {
            for (String str : listZDWsfFRp) {
                if (redirectionUrlDomain != null && StringsKt.contains$default((CharSequence) redirectionUrlDomain, (CharSequence) str, false, 2, (Object) null)) {
                    return new Pair<>(Boolean.TRUE, Boolean.FALSE);
                }
            }
        }
        if (listELbhX59K != null && CollectionsKt.contains(listELbhX59K, redirectionUrlDomain)) {
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
        if (checkForRedirectionUrlDomainInList(listOyaOvpOs, redirectionUrlDomain)) {
            return new Pair<>(Boolean.FALSE, Boolean.TRUE);
        }
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean doesMerchantAppHasPermissionToOpenUriScheme(String scheme) {
        List listDUI84 = PhoenixDomainControlHelper.eszJ2B0a.dUI84();
        Objects.toString(listDUI84);
        if (listDUI84 == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(scheme);
        sb2.append("://");
        return listDUI84.contains(sb2.toString());
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean doesRedirectedUrlContainsSchema(String redirectedurl) {
        List<String> listRtsRj = PhoenixDomainControlHelper.eszJ2B0a.rtsRj();
        if (listRtsRj != null) {
            for (String str : listRtsRj) {
                if (redirectedurl != null && StringsKt.contains$default((CharSequence) redirectedurl, (CharSequence) str, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean doesRedirectionUrlContainsExtension(String filExtension, String mimeType) {
        Intrinsics.checkNotNullParameter(filExtension, "filExtension");
        List listUYRSwDm = PhoenixDomainControlHelper.eszJ2B0a.uYRSwDm();
        Objects.toString(listUYRSwDm);
        return listUYRSwDm != null && listUYRSwDm.contains(filExtension);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean doesRedirectionUrlContainsRequestHeader(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        List listYxejkub = PhoenixDomainControlHelper.eszJ2B0a.yxejkub();
        Objects.toString(listYxejkub);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            entry.getValue();
            if (listYxejkub != null && listYxejkub.contains(key)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider
    public boolean doesMerchantAppHasPermissionToOpenUrlWithThisExtension(String filExtension, String mimeType) {
        Intrinsics.checkNotNullParameter(filExtension, SMGb.cwu);
        PhoenixDomainControlHelper phoenixDomainControlHelper = PhoenixDomainControlHelper.eszJ2B0a;
        List listIvfTYNl = phoenixDomainControlHelper.ivfTYNl();
        List listOsx7Pl0E = phoenixDomainControlHelper.osx7Pl0E();
        Objects.toString(listIvfTYNl);
        Objects.toString(listOsx7Pl0E);
        return (listIvfTYNl != null && listIvfTYNl.contains(filExtension)) || (listOsx7Pl0E != null && CollectionsKt.contains(listOsx7Pl0E, mimeType));
    }
}
