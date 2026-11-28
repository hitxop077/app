package com.paytm.utility.imagelib;

import android.content.Context;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.paytm.network.utils.CJRHttpLoggingInterceptor;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.UserAgentInterceptor;
import com.paytm.utility.imagelib.networkhelper.NetworkLoader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/paytm/utility/imagelib/PaytmLibraryGlideModule;", "Lx74g5hxs/RFQ3AA8;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/RFQ3AA8;", "glide", "Lcom/bumptech/glide/JQAVH;", "registry", "", "registerComponents", "(Landroid/content/Context;Lcom/bumptech/glide/RFQ3AA8;Lcom/bumptech/glide/JQAVH;)V", "Companion", "MY3jR", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaytmLibraryGlideModule extends x74g5hxs.RFQ3AA8 {
    public static final int $stable = 0;
    private static boolean enImgLog;
    private static Function3<? super Integer, ? super Integer, ? super Integer, Unit> imageLoadedListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean enableOldGlideImpl = true;
    private static boolean enableImQr = true;
    private static int imQueryParam = 1;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class AAnYcst implements CJRHttpLoggingInterceptor.Logger {
        @Override // com.paytm.network.utils.CJRHttpLoggingInterceptor.Logger
        public void log(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: renamed from: com.paytm.utility.imagelib.PaytmLibraryGlideModule$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return PaytmLibraryGlideModule.enableImQr;
        }

        public final void dUI84(Function3 function3) {
            q1ORKN(function3);
        }

        public final boolean eLbhX59K() {
            return PaytmLibraryGlideModule.enableOldGlideImpl;
        }

        public final boolean eszJ2B0a() {
            return PaytmLibraryGlideModule.enImgLog;
        }

        public final Function3 ivfTYNl() {
            return PaytmLibraryGlideModule.imageLoadedListener;
        }

        public final void oZ7qYn(boolean z10) {
            PaytmLibraryGlideModule.enImgLog = z10;
        }

        public final void osx7Pl0E() {
            q1ORKN(null);
        }

        public final void q1ORKN(Function3 function3) {
            PaytmLibraryGlideModule.imageLoadedListener = function3;
        }

        public final void qLLw0g(int i10) {
            PaytmLibraryGlideModule.imQueryParam = i10;
        }

        public final void rjljd6i(boolean z10) {
            PaytmLibraryGlideModule.enableImQr = z10;
        }

        public final int zDWsfFRp() {
            return PaytmLibraryGlideModule.imQueryParam;
        }

        public final void zPJpxWz(boolean z10) {
            PaytmLibraryGlideModule.enableOldGlideImpl = z10;
        }

        public Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response registerComponents$lambda$2$lambda$1(Interceptor.Chain chain) throws IOException {
        String strValueOf;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        int iLongValue = 0;
        try {
            ResponseBody responseBodyBody = responseProceed.body();
            if (responseBodyBody != null) {
                lValueOf = Long.valueOf(responseBodyBody.get$contentLength());
            } else {
                String strHeader$default = Response.header$default(responseProceed, "Content-Length", null, 2, null);
                lValueOf = strHeader$default != null ? Long.valueOf(Long.parseLong(strHeader$default)) : null;
            }
            iLongValue = lValueOf != null ? (int) lValueOf.longValue() : -1;
            strValueOf = String.valueOf(Response.header$default(responseProceed, SDKConstants.content_type, null, 2, null));
        } catch (NumberFormatException e10) {
            Reflection.getOrCreateKotlinClass(PaytmLibraryGlideModule.class).getSimpleName();
            e10.getMessage();
            strValueOf = "NA";
        }
        Bv3FS bv3FSMTWLV = Bv3FS.eszJ2B0a.mTWLV();
        if (bv3FSMTWLV != null) {
            bv3FSMTWLV.cn2fu(request.url().getUrl(), iLongValue, responseProceed.code(), strValueOf);
        }
        HttpUrl httpUrlUrl = request.url();
        responseProceed.code();
        Objects.toString(httpUrlUrl);
        return responseProceed;
    }

    @Override // x74g5hxs.RFQ3AA8
    public void registerComponents(Context context, com.bumptech.glide.RFQ3AA8 glide, com.bumptech.glide.JQAVH registry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glide, "glide");
        Intrinsics.checkNotNullParameter(registry, "registry");
        super.registerComponents(context, glide, registry);
        if (!enableOldGlideImpl) {
            registry.n84TFkA9(wjevkne.AAnYcst.class, InputStream.class, new NetworkLoader.Factory(context));
            return;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (NetworkModule.getUserAgent() != null) {
            builder.addInterceptor(new UserAgentInterceptor());
        }
        if (FtRxP0tp.dUI84() && NetworkModule.getNetworkLoggingEnable()) {
            CJRHttpLoggingInterceptor cJRHttpLoggingInterceptor = new CJRHttpLoggingInterceptor(null, new AAnYcst());
            cJRHttpLoggingInterceptor.setLevel(CJRHttpLoggingInterceptor.Level.BODY);
            builder.addInterceptor(cJRHttpLoggingInterceptor);
        }
        B7.HicDZW hicDZW = B7.HicDZW.eszJ2B0a;
        if (INSTANCE.eszJ2B0a()) {
            builder.addInterceptor(new Interceptor() { // from class: com.paytm.utility.imagelib.VI3TfJlk
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    return PaytmLibraryGlideModule.registerComponents$lambda$2$lambda$1(chain);
                }
            });
        }
        registry.n84TFkA9(wjevkne.AAnYcst.class, InputStream.class, new OkHttpUrlLoader.Factory(builder.build()));
    }
}
