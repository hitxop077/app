package net.one97.paytm.phoenix.urlRedirection;

import Fi.JQAVH;
import Yi.O5Z56VT6;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.analytics.Lx1jI;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final WebResourceRequest aXYSYCVY;
    public final Pi.MY3jR eLbhX59K;
    public final WebView eszJ2B0a;
    public final String ivfTYNl;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $domain;
        final /* synthetic */ String $eventName;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, String str3, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$domain = str;
            this.$eventName = str2;
            this.$url = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new MY3jR(this.$domain, this.$eventName, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView webViewOZ7qYn = RFQ3AA8.this.oZ7qYn();
            if (webViewOZ7qYn != null && webViewOZ7qYn.getContext() != null) {
                String str = this.$domain;
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                new net.one97.paytm.phoenix.util.RFQ3AA8().zDWsfFRp(str, rfq3aa8.dUI84().fk0tr(), rfq3aa8.dUI84().wtGiK9b(), this.$eventName, this.$url);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(WebView webView, WebResourceRequest webResourceRequest, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        this.eszJ2B0a = webView;
        this.aXYSYCVY = webResourceRequest;
        this.eLbhX59K = archServiceProviderImpl;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.urlRedirection.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.rjljd6i(this.njNibPNp);
            }
        });
        this.ivfTYNl = RFQ3AA8.class.getSimpleName() + " Url Redirection";
    }

    public static final O5Z56VT6.MY3jR rjljd6i(RFQ3AA8 rfq3aa8) {
        return rfq3aa8.eLbhX59K.dUI84().q1ORKN();
    }

    public final boolean aXYSYCVY(String str, PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider) {
        Context context;
        Uri uri = Uri.parse(str);
        WebView webView = this.eszJ2B0a;
        ContentResolver contentResolver = (webView == null || (context = webView.getContext()) == null) ? null : context.getContentResolver();
        String type = contentResolver != null ? contentResolver.getType(uri) : null;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.ivfTYNl, "checkForFileExtensionBlackListing type " + type);
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        ycaGN.eszJ2B0a(this.ivfTYNl, "checkForFileExtensionBlackListing file ex " + fileExtensionFromUrl);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        Intrinsics.checkNotNull(fileExtensionFromUrl);
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
        ycaGN.eszJ2B0a(this.ivfTYNl, "checkForFileExtensionBlackListing mime type " + mimeTypeFromExtension);
        if (!Intrinsics.areEqual(phoenixDomainControlPermissionProvider != null ? Boolean.valueOf(phoenixDomainControlPermissionProvider.doesMerchantAppHasPermissionToOpenUrlWithThisExtension(fileExtensionFromUrl, mimeTypeFromExtension)) : null, Boolean.TRUE)) {
            return false;
        }
        ycaGN.eszJ2B0a(this.ivfTYNl, "check for file extension is true, block the url");
        return true;
    }

    public final O5Z56VT6.MY3jR dUI84() {
        return (O5Z56VT6.MY3jR) this.zDWsfFRp.getValue();
    }

    public final boolean eLbhX59K(PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, String str) {
        PackageManager packageManager;
        PackageManager packageManager2;
        ComponentName componentNameResolveActivity = null;
        if (str != null && StringsKt.startsWith$default(str, SFMiYa.CALL_URI_CONSTANT_PREFIX, false, 2, (Object) null)) {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(str));
            FragmentActivity containerActivity = this.eLbhX59K.q1ORKN().getContainerActivity();
            if (containerActivity != null && (packageManager2 = containerActivity.getPackageManager()) != null) {
                componentNameResolveActivity = intent.resolveActivity(packageManager2);
            }
            if (componentNameResolveActivity != null) {
                FragmentActivity containerActivity2 = this.eLbhX59K.q1ORKN().getContainerActivity();
                if (containerActivity2 != null) {
                    containerActivity2.startActivity(intent);
                }
            } else {
                this.eLbhX59K.dUI84().zDWsfFRp(new net.one97.paytm.phoenix.error.MY3jR(3, null, null, null, 14, null));
                YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "No activity found to handle telephone intent.: " + str);
            }
            return true;
        }
        if (str != null && StringsKt.startsWith$default(str, SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT, false, 2, (Object) null)) {
            mn8uqm.AAnYcst aAnYcstDUI84 = mn8uqm.AAnYcst.dUI84(str);
            Intrinsics.checkNotNullExpressionValue(aAnYcstDUI84, "parse(...)");
            String strAXYSYCVY = aAnYcstDUI84.aXYSYCVY();
            String strELbhX59K = aAnYcstDUI84.eLbhX59K();
            String strZDWsfFRp = aAnYcstDUI84.zDWsfFRp();
            String strIvfTYNl = aAnYcstDUI84.ivfTYNl();
            String strEszJ2B0a = aAnYcstDUI84.eszJ2B0a();
            Intent intent2 = new Intent("android.intent.action.SENDTO", Uri.parse(str));
            intent2.putExtra("android.intent.extra.EMAIL", strIvfTYNl);
            intent2.putExtra("android.intent.extra.CC", strELbhX59K);
            intent2.putExtra("android.intent.extra.BCC", strEszJ2B0a);
            intent2.putExtra("android.intent.extra.SUBJECT", strZDWsfFRp);
            intent2.putExtra("android.intent.extra.TEXT", strAXYSYCVY);
            FragmentActivity containerActivity3 = this.eLbhX59K.q1ORKN().getContainerActivity();
            if (containerActivity3 != null && (packageManager = containerActivity3.getPackageManager()) != null) {
                componentNameResolveActivity = intent2.resolveActivity(packageManager);
            }
            if (componentNameResolveActivity != null) {
                FragmentActivity containerActivity4 = this.eLbhX59K.q1ORKN().getContainerActivity();
                if (containerActivity4 != null) {
                    containerActivity4.startActivity(intent2);
                }
            } else {
                this.eLbhX59K.dUI84().zDWsfFRp(new net.one97.paytm.phoenix.error.MY3jR(3, null, null, null, 14, null));
                YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "No activity found to handle mail intent.: " + str);
            }
            return true;
        }
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDeepLinkHandlerProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider = (PhoenixDeepLinkHandlerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixDomainControlPermissionProvider != null && phoenixDomainControlPermissionProvider.doesRedirectedUrlContainsSchema(str)) {
            YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "doesRedirectedUrlContainsSchema: is called " + str);
            if (this.eLbhX59K.q1ORKN().getContainerActivity() == null) {
                return false;
            }
            if (phoenixDeepLinkHandlerProvider != null) {
                FragmentActivity containerActivity5 = this.eLbhX59K.q1ORKN().getContainerActivity();
                Intrinsics.checkNotNull(containerActivity5);
                phoenixDeepLinkHandlerProvider.handleDeeplink(containerActivity5, str);
            }
            return true;
        }
        if (str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "paytmmp://", false, 2, (Object) null)) {
            YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "doesRedirectedUrlContainsSchema: is called " + str);
            if (this.eLbhX59K.q1ORKN().getContainerActivity() != null) {
                if (phoenixDeepLinkHandlerProvider != null) {
                    FragmentActivity containerActivity6 = this.eLbhX59K.q1ORKN().getContainerActivity();
                    Intrinsics.checkNotNull(containerActivity6);
                    phoenixDeepLinkHandlerProvider.handleDeeplink(containerActivity6, str);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean ivfTYNl(String str, String str2, PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.ivfTYNl, "shouldOverrideUrlLoading this is internal vertical: " + dUI84().gA0EO());
        if (PhoenixCommonUtils.eszJ2B0a.wZvYQ(str, dUI84().fk0tr(), phoenixDomainControlPermissionProvider, this.eLbhX59K.q1ORKN().getContainerActivity()) || eLbhX59K(phoenixDomainControlPermissionProvider, str)) {
            return true;
        }
        if (osx7Pl0E(str2, phoenixDomainControlPermissionProvider, str)) {
            zPJpxWz(str2, "domainLog", dUI84().sgXstV());
            return false;
        }
        ycaGN.eszJ2B0a(this.ivfTYNl, "openDomainNotWhiteListedBottomSheet: " + dUI84().gA0EO());
        UrlRedirectionData urlRedirectionData = new UrlRedirectionData(null, null, null, null, null, null, 63, null);
        urlRedirectionData.setTargetDomain(str);
        urlRedirectionData.setContainerOpen(Boolean.TRUE);
        this.eLbhX59K.dUI84().uYRSwDm(urlRedirectionData);
        zPJpxWz(str2, "domainBlocking", dUI84().sgXstV());
        qLLw0g(str);
        return true;
    }

    public final WebView oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E(String str, PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, String str2) {
        String str3;
        Pair pairDoesAppHasPermissionToOpenThisDomain$default;
        YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "doesDomainAllowedToOpen: " + str);
        try {
            UrlRedirectionData urlRedirectionDataGGesuy64 = dUI84().gGesuy64();
            if (urlRedirectionDataGGesuy64 != null) {
                urlRedirectionDataGGesuy64.setBaseDomain(str);
            }
            if (urlRedirectionDataGGesuy64 != null) {
                urlRedirectionDataGGesuy64.setTargetDomain(PhoenixCommonUtils.eszJ2B0a.sMxPLer(str2));
            }
            if (phoenixDomainControlPermissionProvider != null) {
                str3 = str;
                pairDoesAppHasPermissionToOpenThisDomain$default = PhoenixDomainControlPermissionProvider.DefaultImpls.doesAppHasPermissionToOpenThisDomain$default(phoenixDomainControlPermissionProvider, str3, null, str2, 2, null);
            } else {
                str3 = str;
                pairDoesAppHasPermissionToOpenThisDomain$default = null;
            }
            if (pairDoesAppHasPermissionToOpenThisDomain$default != null && ((Boolean) pairDoesAppHasPermissionToOpenThisDomain$default.getFirst()).booleanValue()) {
                PhoenixCommonUtils.eszJ2B0a.pIeOLUO0(dUI84(), "Redirection Blacklist check", "Mini App - Redirection Blacklist check", "Blacklisted", this.eLbhX59K.eLbhX59K());
                return false;
            }
            if (pairDoesAppHasPermissionToOpenThisDomain$default != null && ((Boolean) pairDoesAppHasPermissionToOpenThisDomain$default.getSecond()).booleanValue()) {
                PhoenixCommonUtils.eszJ2B0a.pIeOLUO0(dUI84(), "Redirection Domain Whitelisting Check", "Mini App - Redirection Domain Whitelisting Check", "Whitelisted", this.eLbhX59K.eLbhX59K());
                return true;
            }
            if (pairDoesAppHasPermissionToOpenThisDomain$default != null && !((Boolean) pairDoesAppHasPermissionToOpenThisDomain$default.getSecond()).booleanValue()) {
                dUI84().jwHWK().put(str3, "Not Whitelisted");
                PhoenixCommonUtils.eszJ2B0a.pIeOLUO0(dUI84(), "Redirection Successful", "Mini App - Redirection Successful", "Not Whitelisted", this.eLbhX59K.eLbhX59K());
                return true;
            }
            return false;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "doesDomainAllowedToOpen: " + e10.getMessage());
            e10.getMessage();
        }
    }

    public final boolean q1ORKN() {
        Uri url;
        Uri url2;
        WebResourceRequest webResourceRequest = this.aXYSYCVY;
        String string = (webResourceRequest == null || (url2 = webResourceRequest.getUrl()) == null) ? null : url2.toString();
        WebResourceRequest webResourceRequest2 = this.aXYSYCVY;
        String path = (webResourceRequest2 == null || (url = webResourceRequest2.getUrl()) == null) ? null : url.getPath();
        WebResourceRequest webResourceRequest3 = this.aXYSYCVY;
        Boolean boolValueOf = webResourceRequest3 != null ? Boolean.valueOf(webResourceRequest3.hasGesture()) : null;
        String strSMxPLer = PhoenixCommonUtils.eszJ2B0a.sMxPLer(string == null ? "" : string);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.ivfTYNl, "shouldRedirectUrl:  redirectedUrl  " + string + " hasGesture " + boolValueOf + "  domain " + strSMxPLer);
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDomainControlPermissionProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider = (PhoenixDomainControlPermissionProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        String strWtGiK9b = dUI84().wtGiK9b();
        ycaGN.eszJ2B0a(this.ivfTYNl, "shouldRedirectUrl:  appName  " + strWtGiK9b);
        if (!aXYSYCVY(string, phoenixDomainControlPermissionProvider)) {
            return dUI84().gA0EO() ? zDWsfFRp(string, boolValueOf, phoenixDomainControlPermissionProvider, strSMxPLer, path) : ivfTYNl(string, strSMxPLer, phoenixDomainControlPermissionProvider);
        }
        zPJpxWz(strSMxPLer, "extensionBlocked", dUI84().sgXstV());
        return true;
    }

    public final void qLLw0g(String str) {
        Lx1jI lx1jI = new Lx1jI();
        lx1jI.oZ7qYn(lx1jI.osx7Pl0E(), "", lx1jI.eszJ2B0a(dUI84().wtGiK9b(), dUI84().eTQUrp(), dUI84().jdF33N(), str, dUI84().fk0tr(), dUI84().aNB31q()), this.eLbhX59K.eLbhX59K());
    }

    public final boolean zDWsfFRp(String str, Boolean bool, PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, String str2, String str3) {
        if (!dUI84().gA0EO()) {
            return false;
        }
        UrlRedirectionData urlRedirectionDataGGesuy64 = dUI84().gGesuy64();
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.ivfTYNl, "domain control enable: " + (urlRedirectionDataGGesuy64 != null ? urlRedirectionDataGGesuy64.getEnable() : null));
        if (!(urlRedirectionDataGGesuy64 != null ? Intrinsics.areEqual(urlRedirectionDataGGesuy64.getEnable(), Boolean.TRUE) : false)) {
            ycaGN.eszJ2B0a(this.ivfTYNl, "shouldOverrideUrlLoading domain control is not enabled: " + (urlRedirectionDataGGesuy64 != null ? urlRedirectionDataGGesuy64.getEnable() : null));
            return ivfTYNl(str, str2, phoenixDomainControlPermissionProvider);
        }
        if (eLbhX59K(phoenixDomainControlPermissionProvider, str)) {
            return true;
        }
        if (URLUtil.isNetworkUrl(str)) {
            ycaGN.eszJ2B0a(this.ivfTYNl, "url is a valid network url with http or https protocol");
            if (new XbU7b(this.eLbhX59K).zDWsfFRp(str, str2, bool, phoenixDomainControlPermissionProvider, str3)) {
                ycaGN.eszJ2B0a(this.ivfTYNl, "shouldOverrideUrlLoading url blacklisted or redirection not allowed/allowed, url will not open in webView");
                return true;
            }
            ycaGN.eszJ2B0a(this.ivfTYNl, "shouldOverrideUrlLoading url whitelisted, open the url in webView");
            return false;
        }
        ycaGN.eszJ2B0a(this.ivfTYNl, "url is not http/https, it is not paytm deeplink, handle custom protocol");
        if (phoenixDomainControlPermissionProvider != null && !phoenixDomainControlPermissionProvider.doesMerchantAppHasPermissionToOpenUriScheme(Uri.parse(str).getScheme())) {
            new XbU7b(this.eLbhX59K).dUI84(str, true);
            zPJpxWz(str, "deeplinkRedirection", dUI84().sgXstV());
        }
        return true;
    }

    public final void zPJpxWz(String str, String str2, String str3) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(str, str2, str3, null), 3, null);
    }
}
