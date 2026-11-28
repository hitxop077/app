package net.one97.paytm.dynamic.module.h5sdk;

import Y.N1vNRFSd;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.google.firebase.perf.metrics.Trace;
import com.paytmbank.commontools.ppblh5.plugin.BankResponseFromOrToCache;
import com.paytmbank.kych5.bridge.ImageUploadLibraryPlugin;
import com.paytmbank.payments.h5.bridge.BankAppManagerGTMValues;
import com.paytmbank.payments.h5.bridge.PaytmBankTokenPlugin;
import com.paytmbank.paymentsBank.paymentsbankH5.bridge.PaytmBankDeviceBindingBridge;
import com.paytmbank.paymentsBank.paymentsbankH5.bridge.PaytmBankModuleManagerBridge;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5CartBridgePlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5CommonKeyValuePairPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5DeeplinkPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FireGAEventPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5GetImagePlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5KibanaEventPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5LocationPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5MyStorePlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5PostOrderPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5ScanActivityPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5SharePlugin;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.h5.provider.RFQ3AA8;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.paytm.phoenix.plugin.AfGFIA;
import net.one97.paytm.phoenix.plugin.AliKj1I;
import net.one97.paytm.phoenix.plugin.BgOcqi;
import net.one97.paytm.phoenix.plugin.Bv3FS;
import net.one97.paytm.phoenix.plugin.CWlPQz9u;
import net.one97.paytm.phoenix.plugin.D4KLUvX;
import net.one97.paytm.phoenix.plugin.ECK8f;
import net.one97.paytm.phoenix.plugin.EcP69;
import net.one97.paytm.phoenix.plugin.EfnyevO;
import net.one97.paytm.phoenix.plugin.FsJiNjAN;
import net.one97.paytm.phoenix.plugin.FtRxP0tp;
import net.one97.paytm.phoenix.plugin.FtzTzIH2;
import net.one97.paytm.phoenix.plugin.GAJbYy;
import net.one97.paytm.phoenix.plugin.GJpNs6;
import net.one97.paytm.phoenix.plugin.HUx1xD;
import net.one97.paytm.phoenix.plugin.IJQvNt;
import net.one97.paytm.phoenix.plugin.ItX6BnZf;
import net.one97.paytm.phoenix.plugin.Jg4Z0Io9;
import net.one97.paytm.phoenix.plugin.Kuh1mAB7;
import net.one97.paytm.phoenix.plugin.O5Z56VT6;
import net.one97.paytm.phoenix.plugin.OhhnIqrf;
import net.one97.paytm.phoenix.plugin.PGzD6265;
import net.one97.paytm.phoenix.plugin.PNhZ1c;
import net.one97.paytm.phoenix.plugin.PaytmInvokeAuthSDK;
import net.one97.paytm.phoenix.plugin.PaytmPhoenixGetUpiIntentApps;
import net.one97.paytm.phoenix.plugin.PaytmPhoenixMoneyTransferPlugin;
import net.one97.paytm.phoenix.plugin.SSStvurU;
import net.one97.paytm.phoenix.plugin.U080F;
import net.one97.paytm.phoenix.plugin.YcaGN;
import net.one97.paytm.phoenix.plugin.ZQB7k;
import net.one97.paytm.phoenix.plugin.ZTkvew3;
import net.one97.paytm.phoenix.provider.H5ActivityResultProvider;
import net.one97.paytm.phoenix.provider.H5AuthDataProvider;
import net.one97.paytm.phoenix.provider.H5InternalDeepLinkProviderImpl;
import net.one97.paytm.phoenix.provider.H5LocationProvider;
import net.one97.paytm.phoenix.provider.H5NavigationClassProvider;
import net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PaytmChooseEmiPlanProvider;
import net.one97.paytm.phoenix.provider.PaytmDeferredCheckoutProvider;
import net.one97.paytm.phoenix.provider.PaytmH5AnalyticsProviderImpl;
import net.one97.paytm.phoenix.provider.PaytmH5BridgeInterceptProviderImpl;
import net.one97.paytm.phoenix.provider.PaytmHawkeyeLoggerProvider;
import net.one97.paytm.phoenix.provider.PaytmPhoenixPaymentProviderImpl;
import net.one97.paytm.phoenix.provider.PaytmSelectAddressProvider;
import net.one97.paytm.phoenix.provider.PhoenixAppTtsProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixAuthTokenProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixAuthenticateBiometricOnDeviceProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixCommonRequestNetworkProvider;
import net.one97.paytm.phoenix.provider.PhoenixComsContactProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixCropperProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixEventPubSubProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixHTTPRequestProvider;
import net.one97.paytm.phoenix.provider.PhoenixPODViewProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixReadOTPProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixRestringProvider;
import net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl;
import net.one97.paytm.phoenix.provider.PhoenixWhiteListAppDataProviderImpl;
import net.one97.paytm.phoenix.provider.TextScannerProviderImpl;
import net.one97.paytm.phoenix.provider.TitleBarImageProviderImpl;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p319kc.XbU7b;
import p770zd.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012Jk\u0010\u001e\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u00042\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000f¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010*J%\u0010.\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000f04j\b\u0012\u0004\u0012\u00020\u000f`58\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, d2 = {"Lnet/one97/paytm/dynamic/module/h5sdk/PhoenixManagerImpl;", "", "<init>", "()V", "", "isBuildTypeLaunchTime", "()Z", "Landroid/content/Context;", "context", "", "clearCookies", "(Landroid/content/Context;)V", "startPhoenixBridgeInitTrace", "Landroid/app/Application;", "application", "", "appPublicKey", "init", "(Landroid/app/Application;Ljava/lang/String;)V", "appUniqueId", "urlOrAssetPath", "Landroid/os/Bundle;", "bundleParam", KYCConstants.EXTRA_DEEPLINK_DATA, "isTransparent", "", "LFi/XbU7b;", "tempPlugins", "Ljava/io/Serializable;", "tempProviders", "loadPage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getDefaultBundleData", "(Landroid/content/Context;)Landroid/os/Bundle;", "appId", "addAppListingData", "(Ljava/lang/String;)V", "deeplink", "handleDeeplink", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/app/Activity;", "clearCache", "(Landroid/app/Activity;)V", "clearCacheWebViewSpecific", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "phoenixLaunchAnalytics", "launchPhoenixContainerActivity", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;)V", "gaClientId", "Ljava/lang/String;", "defaultBundle", "Landroid/os/Bundle;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "appListingData", "Ljava/util/HashSet;", "isPhoenixInit", "Z", "Lcom/google/firebase/perf/metrics/Trace;", "phoenixBridgeInitTrace", "Lcom/google/firebase/perf/metrics/Trace;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixManagerImpl {
    private static Bundle defaultBundle;
    private static boolean isPhoenixInit;
    private static Trace phoenixBridgeInitTrace;
    public static final PhoenixManagerImpl INSTANCE = new PhoenixManagerImpl();
    private static String gaClientId = "";
    private static final HashSet<String> appListingData = new HashSet<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.paytm.dynamic.module.h5sdk.PhoenixManagerImpl$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.dynamic.module.h5sdk.PhoenixManagerImpl$init$1", f = "PhoenixManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PhoenixManager.INSTANCE.setPhoenixFeatureConfigurationMap(GTMLoader.pGHyP().kOOHmYh());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private PhoenixManagerImpl() {
    }

    private final void clearCookies(Context context) {
        try {
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final boolean isBuildTypeLaunchTime() {
        return StringsKt.equals("release", "launchtime", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadPage$default(PhoenixManagerImpl phoenixManagerImpl, Context context, String str, String str2, Bundle bundle, String str3, boolean z10, List list, List list2, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 64) != 0) {
            list = null;
        }
        if ((i10 & 128) != 0) {
            list2 = null;
        }
        phoenixManagerImpl.loadPage(context, str, str2, bundle, str3, z10, list, list2);
    }

    private final void startPhoenixBridgeInitTrace() {
        Trace traceIvfTYNl = N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_bridge_init_trace");
        phoenixBridgeInitTrace = traceIvfTYNl;
        if (traceIvfTYNl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixBridgeInitTrace");
            traceIvfTYNl = null;
        }
        traceIvfTYNl.start();
    }

    public final void addAppListingData(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
    }

    public final void clearCache(Activity context) {
        if (context != null) {
            PhoenixManager.INSTANCE.clearCache(context);
            INSTANCE.clearCookies(context);
            RFQ3AA8.eszJ2B0a.uYRSwDm();
        }
    }

    public final void clearCacheWebViewSpecific(Activity context) {
        if (context != null) {
            PhoenixManager.INSTANCE.clearCacheWebViewSpecific(context);
        }
    }

    public final Bundle getDefaultBundleData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleZPJpxWz = UjGBKKw.zPJpxWz(context);
        Intrinsics.checkNotNullExpressionValue(bundleZPJpxWz, "getDefaultBundleData(...)");
        return bundleZPJpxWz;
    }

    public final void handleDeeplink(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
        H5InternalDeeplinkHandler.handleDeeplink$default(context, deeplink, false, null, companion.bsO5Vo(companion.rjljd6i(deeplink), deeplink), 12, null);
    }

    public final void init(Application application, String appPublicKey) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appPublicKey, "appPublicKey");
        if (isPhoenixInit) {
            return;
        }
        startPhoenixBridgeInitTrace();
        defaultBundle = getDefaultBundleData(application);
        PhoenixManager.INSTANCE.init(application, CollectionsKt.listOf((Object[]) new AAnYcst[]{new GAJbYy(), new O5Z56VT6(), new HUx1xD(), new AfGFIA(), new EfnyevO(), new Bv3FS(), new U080F(), new ZTkvew3(), new ImageUploadLibraryPlugin(), new PaytmBankDeviceBindingBridge(), new PaytmBankTokenPlugin(), new Jg4Z0Io9(), new BgOcqi(), new ZQB7k(), new Kuh1mAB7(), new GJpNs6(), new net.one97.paytm.phoenix.plugin.QLaNltKD(), new FsJiNjAN(), new CWlPQz9u(), new YcaGN(), new PNhZ1c(), new MY3jR(), new FtRxP0tp(), new GJpNs6(), new IJQvNt(), new PaytmInvokeAuthSDK(), new SSStvurU(), PaytmPhoenixGetUpiIntentApps.njNibPNp, new ItX6BnZf(), new ECK8f(), new FtzTzIH2(), new AliKj1I(), new OhhnIqrf(), new D4KLUvX(), new EcP69(), new PaytmPhoenixMoneyTransferPlugin(), new PGzD6265(), new H5BroadcastPlugin(), new H5CartBridgePlugin(), new H5CommonKeyValuePairPlugin(), new H5DeeplinkPlugin(), new H5FireGAEventPlugin(), new H5GetImagePlugin(), new H5KibanaEventPlugin(), new H5LocationPlugin(), new H5MyStorePlugin(new String[0]), new H5PostOrderPlugin(new String[0]), new H5ScanActivityPlugin(new String[0]), new H5SharePlugin(new String[0]), new XbU7b(), new BankAppManagerGTMValues(), new PaytmBankModuleManagerBridge(), new BankResponseFromOrToCache(), new Nn.MY3jR()}), CollectionsKt.listOf(new PhoenixWhiteListAppDataProviderImpl(), new H5ActivityResultProvider(), new PaytmPhoenixPaymentProviderImpl(), new TitleBarImageProviderImpl(), new H5InternalDeepLinkProviderImpl(), new H5LocationProvider(), new H5AuthDataProvider(), new PaytmH5AnalyticsProviderImpl(), new PaytmH5BridgeInterceptProviderImpl(), new PaytmAppUtilityProvider(), new PhoenixHTTPRequestProvider(), new H5NavigationClassProvider(), new PhoenixGenerateShortLinkProviderImpl(), new PhoenixRestringProvider(), new PhoenixRevokeConsentProviderImpl(), new PhoenixAuthTokenProviderImpl(), new PhoenixDomainControlPermissionProviderImpl(), new PaytmHawkeyeLoggerProvider(), new PaytmSelectAddressProvider(), new PhoenixFirebaseTracingProviderImpl(), new PhoenixGtmDataProviderImpl(), new PhoenixCJRSecuredSharedPrefProviderImpl(), new PhoenixCommonRequestNetworkProvider(), PhoenixCropperProviderImpl.INSTANCE, new PaytmDeferredCheckoutProvider(), new PhoenixShowPaymentModesProviderImpl(), new PaytmChooseEmiPlanProvider(), new PhoenixEventPubSubProviderImpl(), new PhoenixAuthenticateBiometricOnDeviceProviderImpl(), new PhoenixPermissionProviderImpl(), new PhoenixComsContactProviderImpl(), new PhoenixPODViewProviderImpl(), new PhoenixReadOTPProviderImpl(), new PhoenixGetLangInterceptRequestProviderImpl(), new net.one97.paytm.phoenix.Bv3FS(), new PhoenixAppTtsProviderImpl(), new TextScannerProviderImpl()), false, isBuildTypeLaunchTime(), "release");
        isPhoenixInit = true;
        Trace trace = null;
        Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(null), 3, null);
        Trace trace2 = phoenixBridgeInitTrace;
        if (trace2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixBridgeInitTrace");
        } else {
            trace = trace2;
        }
        trace.stop();
    }

    public final void launchPhoenixContainerActivity(Context context, String deeplinkData, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        Intrinsics.checkNotNullParameter(phoenixLaunchAnalytics, "phoenixLaunchAnalytics");
        net.one97.paytm.phoenix.util.UjGBKKw ujGBKKw = new net.one97.paytm.phoenix.util.UjGBKKw(deeplinkData);
        PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
        Bundle bundle = new Bundle();
        String strUYRSwDm = ujGBKKw.uYRSwDm();
        if (strUYRSwDm == null) {
            strUYRSwDm = "";
        }
        String str = strUYRSwDm;
        JSONObject jSONObjectSMxPLer = ujGBKKw.sMxPLer();
        phoenixManager.launchPhoenixContainerActivity(context, null, deeplinkData, bundle, phoenixLaunchAnalytics, str, null, null, jSONObjectSMxPLer != null && jSONObjectSMxPLer.optBoolean("phoenixPopup"));
    }

    public final void loadPage(Context context, String appUniqueId, String urlOrAssetPath, Bundle bundle, String str, boolean z10) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadPage$default(this, context, appUniqueId, urlOrAssetPath, bundle, str, z10, null, null, 192, null);
    }

    public final void loadPage(Context context, String appUniqueId, String urlOrAssetPath, Bundle bundle, String str, boolean z10, List<? extends Fi.XbU7b> list) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadPage$default(this, context, appUniqueId, urlOrAssetPath, bundle, str, z10, list, null, 128, null);
    }

    public final void loadPage(String appUniqueId, String urlOrAssetPath, Bundle bundle, String str, boolean z10) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadPage$default(this, null, appUniqueId, urlOrAssetPath, bundle, str, z10, null, null, 193, null);
    }

    public final void loadPage(Context context, String appUniqueId, String urlOrAssetPath, Bundle bundleParam, String deeplinkData, boolean isTransparent, List<? extends Fi.XbU7b> tempPlugins, List<? extends Serializable> tempProviders) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        PhoenixLaunchAnalytics phoenixLaunchAnalytics = new PhoenixLaunchAnalytics(appUniqueId, false, deeplinkData, urlOrAssetPath, null, false, false, 112, null);
        phoenixLaunchAnalytics.mTWLV();
        if (TextUtils.isEmpty(appUniqueId) || TextUtils.isEmpty(urlOrAssetPath)) {
            return;
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = defaultBundle;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleParam != null) {
            bundle.putAll(bundleParam);
        }
        if (GTMLoader.pGHyP().mK94T("fr_df", false)) {
            phoenixLaunchAnalytics.hOK23P5(isTransparent ? ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT : ContainerType.FRAGMENT_FULL_SCREEN);
            phoenixLaunchAnalytics.yxejkub();
            PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
            if (context == null) {
                context = CJRJarvisApplication.INSTANCE.aXYSYCVY();
            }
            phoenixManager.launchPhoenixContainerActivity(context, urlOrAssetPath, deeplinkData, bundle, phoenixLaunchAnalytics, appUniqueId, tempPlugins, tempProviders, isTransparent);
            return;
        }
        phoenixLaunchAnalytics.yxejkub();
        PhoenixManager.loadPage$default(appUniqueId, urlOrAssetPath, null, bundle, deeplinkData, isTransparent, tempPlugins, tempProviders, null, phoenixLaunchAnalytics, 256, null);
    }
}
