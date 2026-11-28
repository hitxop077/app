package net.one97.paytm.phoenix.urlRedirection;

import Fi.JQAVH;
import Yi.O5Z56VT6;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProvider;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public final Context aXYSYCVY;
    public final O5Z56VT6.MY3jR eLbhX59K;
    public final WebResourceRequest eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.urlRedirection.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1851MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $interceptAction;
        final /* synthetic */ PhoenixGetLangInterceptRequestProvider $phoenixGetLangInterceptRequestProvider;
        final /* synthetic */ UrlQuerySanitizer $sanitizer;
        final /* synthetic */ String $serviceId;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1851MY3jR(String str, UrlQuerySanitizer urlQuerySanitizer, PhoenixGetLangInterceptRequestProvider phoenixGetLangInterceptRequestProvider, String str2, MY3jR mY3jR, Continuation<? super C1851MY3jR> continuation) {
            super(2, continuation);
            this.$interceptAction = str;
            this.$sanitizer = urlQuerySanitizer;
            this.$phoenixGetLangInterceptRequestProvider = phoenixGetLangInterceptRequestProvider;
            this.$serviceId = str2;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1851MY3jR(this.$interceptAction, this.$sanitizer, this.$phoenixGetLangInterceptRequestProvider, this.$serviceId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WebResourceResponse webResourceResponse;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(this.$interceptAction, "CLSTranslations")) {
                        String[] strArr = new String[0];
                        String value = this.$sanitizer.getValue(CJRConstants.KEY_KEYS);
                        if (value != null && value.length() != 0) {
                            strArr = (String[]) StringsKt.split$default((CharSequence) value, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                        }
                        PhoenixGetLangInterceptRequestProvider phoenixGetLangInterceptRequestProvider = this.$phoenixGetLangInterceptRequestProvider;
                        String str = this.$serviceId;
                        String str2 = LocaleDBContract.DEFAULT_SERVICE_ID;
                        if (str != null) {
                            if (str.length() == 0) {
                                str = LocaleDBContract.DEFAULT_SERVICE_ID;
                            }
                            str2 = str;
                        }
                        Context contextAXYSYCVY = this.this$0.aXYSYCVY();
                        this.label = 1;
                        obj = phoenixGetLangInterceptRequestProvider.getTranslationsForServiceID(str2, strArr, contextAXYSYCVY, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        webResourceResponse = null;
                    }
                    this.this$0.ivfTYNl(webResourceResponse, this.$interceptAction);
                    return webResourceResponse;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                webResourceResponse = (WebResourceResponse) obj;
                this.this$0.ivfTYNl(webResourceResponse, this.$interceptAction);
                return webResourceResponse;
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixShouldInterceptRequestHandler", "Exception in handleInterceptedRequest: " + e10.getMessage());
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super WebResourceResponse> continuation) {
            return ((C1851MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(WebResourceRequest webResourceRequest, Context context, O5Z56VT6.MY3jR phoenixPageData) {
        Intrinsics.checkNotNullParameter(phoenixPageData, "phoenixPageData");
        this.eszJ2B0a = webResourceRequest;
        this.aXYSYCVY = context;
        this.eLbhX59K = phoenixPageData;
    }

    public final Context aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final WebResourceResponse eLbhX59K(UrlQuerySanitizer sanitizer) {
        Intrinsics.checkNotNullParameter(sanitizer, "sanitizer");
        String value = sanitizer.getValue("interceptAction");
        String value2 = sanitizer.getValue("service");
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixGetLangInterceptRequestProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixGetLangInterceptRequestProvider phoenixGetLangInterceptRequestProvider = (PhoenixGetLangInterceptRequestProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (value == null || value.length() == 0 || phoenixGetLangInterceptRequestProvider == null) {
            return null;
        }
        return (WebResourceResponse) kotlinx.coroutines.JQAVH.aXYSYCVY(null, new C1851MY3jR(value, sanitizer, phoenixGetLangInterceptRequestProvider, value2, this, null), 1, null);
    }

    public final void ivfTYNl(WebResourceResponse webResourceResponse, String str) {
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, str, this.eLbhX59K.wtGiK9b(), this.eLbhX59K.eTQUrp(), this.eLbhX59K.fk0tr(), this.eLbhX59K.kOOHmYh(), null, this.eLbhX59K.aNB31q(), 32, null);
        mapUTIfLNK0.put("eventType", "interceptScheme");
        mapUTIfLNK0.put("verticalName", "H5");
        mapUTIfLNK0.put("customMessage", webResourceResponse != null ? "shouldInterceptRequest" : "web");
        O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
    }

    public final WebResourceResponse osx7Pl0E() {
        InputStream inputStreamOpenInputStream;
        Context context;
        ContentResolver contentResolver;
        Uri url;
        try {
            WebResourceRequest webResourceRequest = this.eszJ2B0a;
            if (!StringsKt.startsWith(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null), "phoenix://assets?url=", true)) {
                WebResourceRequest webResourceRequest2 = this.eszJ2B0a;
                if (!StringsKt.startsWith(String.valueOf(webResourceRequest2 != null ? webResourceRequest2.getUrl() : null), "https://phoenix.paytm/intercept", true)) {
                    return null;
                }
                WebResourceRequest webResourceRequest3 = this.eszJ2B0a;
                return zDWsfFRp(String.valueOf(webResourceRequest3 != null ? webResourceRequest3.getUrl() : null));
            }
            WebResourceRequest webResourceRequest4 = this.eszJ2B0a;
            String strCeTXybVl = (webResourceRequest4 == null || (url = webResourceRequest4.getUrl()) == null) ? null : PhoenixCommonUtils.eszJ2B0a.ceTXybVl(url);
            if (this.eszJ2B0a == null || (context = this.aXYSYCVY) == null || (contentResolver = context.getContentResolver()) == null) {
                inputStreamOpenInputStream = null;
            } else {
                String string = this.eszJ2B0a.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(StringsKt.substringAfter$default(string, "phoenix://assets?url=", (String) null, 2, (Object) null)));
            }
            return new WebResourceResponse(strCeTXybVl, "UTF-8", inputStreamOpenInputStream);
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eszJ2B0a("CUSTOM_SCHEME", "Exception in interal shouldInterceptRequest: " + e10.getMessage());
            return null;
        }
    }

    public final WebResourceResponse zDWsfFRp(String str) {
        if (!this.eLbhX59K.jdF33N().equals("EXTERNAL_TRANSACTIONAL") && !this.eLbhX59K.jdF33N().equals("EXTERNAL_NON_TRANSACTIONAL")) {
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            WebResourceRequest webResourceRequest = this.eszJ2B0a;
            ycaGN.eszJ2B0a("localizer", "shouldInterceptRequest: request url: " + (webResourceRequest != null ? webResourceRequest.getUrl() : null));
            if (str != null) {
                return eLbhX59K(new UrlQuerySanitizer(URLDecoder.decode(str, Charsets.UTF_8.name())));
            }
        }
        return null;
    }
}
