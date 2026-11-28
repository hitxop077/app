package net.one97.storefront.ads.om;

import C1.Bv3FS;
import C1.GU39Hcg;
import C1.HicDZW;
import C1.LNd998w;
import C1.RFQ3AA8;
import C1.VVpVRy;
import C1.XbU7b;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.H8UuVVi;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import easypay.manager.Constants;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.storefront.ads.AdsSDK;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.SfVerificationResources;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.ads.utils.OmSessionUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0007\u0018\u0000 n2\u00020\u0001:\u0001nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010 \u001a\u0004\u0018\u00010\u001f2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b \u0010!J4\u0010%\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\"\u0010)\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b)\u0010*J7\u0010-\u001a\u0012\u0012\u0004\u0012\u00020,0\u001bj\b\u0012\u0004\u0012\u00020,`\u001d2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001dH\u0002¢\u0006\u0004\b-\u0010.J,\u0010/\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b/\u00100J \u00103\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b3\u00104J8\u00107\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>J\u001b\u0010?\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bE\u0010FJ\u001b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bH\u0010IJ\u001b\u0010J\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bJ\u0010KJ,\u0010L\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\bL\u0010\u001aJ:\u0010M\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\bM\u0010NJ\u001a\u0010O\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bQ\u0010(J\u0010\u0010R\u001a\u00020\u0013H\u0086@¢\u0006\u0004\bR\u0010SJ\u001a\u0010U\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\bT\u0010PJ$\u0010Z\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010W\u001a\u00020VH\u0080@¢\u0006\u0004\bX\u0010YJ\u001c\u0010\\\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\b[\u0010PJ,\u0010b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020]H\u0080@¢\u0006\u0004\b`\u0010aJ\u001c\u0010d\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\bc\u0010PJ\u001c\u0010f\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\be\u0010PJ\u001c\u0010h\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\bg\u0010PJ\u001c\u0010j\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\bi\u0010PJ$\u0010m\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010_\u001a\u00020]H\u0080@¢\u0006\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lnet/one97/storefront/ads/om/OmManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "adsId", "status", "Landroid/view/View;", SFConstants.VIEW, "omCtx", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)Ljava/lang/String;", "Lnet/one97/storefront/ads/modal/AdsEntity;", "adEntity", "", "obstructionsViews", "Landroidx/lifecycle/VI3TfJlk;", "lifecycle", "", "startOmSdkSession", "(Landroid/view/View;Lnet/one97/storefront/ads/modal/AdsEntity;Ljava/util/List;Landroidx/lifecycle/VI3TfJlk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventLabel2", "exception", "Lnet/one97/storefront/ads/om/OmModel;", "handleAdEventExceptionCase", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lnet/one97/storefront/ads/modal/SfVerificationResources;", "Lkotlin/collections/ArrayList;", "verificationResources", "LC1/AAnYcst;", "getNativeAdSession", "(Ljava/util/ArrayList;Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/webkit/WebView;", "webView", "htmlContent", "getHtmlWebViewAdSession", "(Landroid/webkit/WebView;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addObstructions", "(Ljava/lang/String;)V", "ensureOmidActivated", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resourceList", "LC1/VVpVRy;", "parseToScriptResources", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "setViewListener", "(Ljava/lang/String;Landroid/view/View;Landroidx/lifecycle/VI3TfJlk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "finishSessionForBanner", "(Ljava/lang/String;Lkotlinx/coroutines/QLaNltKD;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventAction", "eventLabel5", "fireSignalEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adsEntity", "getAdsId", "(Lnet/one97/storefront/ads/modal/AdsEntity;)Ljava/lang/String;", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", "getImpressionType", "(Ljava/lang/String;)Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", "getAdSession", "(Ljava/lang/String;)LC1/AAnYcst;", "adSession", "setAdSession", "(Ljava/lang/String;LC1/AAnYcst;)V", "LC1/MY3jR;", "getAdEvents", "(Ljava/lang/String;)LC1/MY3jR;", "Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;", "getMediaEvents", "(Ljava/lang/String;)Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;", "getAdEntity", "(Ljava/lang/String;)Lnet/one97/storefront/ads/modal/AdsEntity;", "handleMediaEventExceptionCase", "setSfAdDataJson", "(Lnet/one97/storefront/ads/modal/AdsEntity;Landroid/view/View;Ljava/util/List;Landroidx/lifecycle/VI3TfJlk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "impressionOccurred", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishSessionForVideo", "finishAllAdSessions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adLoadedForVideo$storefront_release", "adLoadedForVideo", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;", "quartile", "fireQuartile$storefront_release", "(Ljava/lang/String;Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireQuartile", "onVideoClickInteraction$storefront_release", "onVideoClickInteraction", "", "duration", "volume", "mediaEventStart$storefront_release", "(Ljava/lang/String;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaEventStart", "onMediaEventResume$storefront_release", "onMediaEventResume", "onMediaEventPause$storefront_release", "onMediaEventPause", "onMediaEventBufferStart$storefront_release", "onMediaEventBufferStart", "onMediaEventBufferFinish$storefront_release", "onMediaEventBufferFinish", "onMediaEventVolumeChange$storefront_release", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMediaEventVolumeChange", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmManager {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = OmManager.class.getSimpleName();
    private static final Map<String, OmModel> omHandledIdsMap = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J$\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bRP\u0010\n\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f\u0018\u00010\r0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/ads/om/OmManager$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "omHandledIdsMap", "", "Lnet/one97/storefront/ads/om/OmModel;", "", "Ljava/util/Map;", "logMsg", "", "msg", "omCtx", "impressionType", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", "status", SFConstants.VIEW, "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AdsSignalEventLogger.Companion.SfImpressionType.values().length];
                try {
                    iArr[AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdsSignalEventLogger.Companion.SfImpressionType.VIDEO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AdsSignalEventLogger.Companion.SfImpressionType.BANNER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String omCtx(AdsSignalEventLogger.Companion.SfImpressionType impressionType, String status, View view) {
            String str;
            int i10 = WhenMappings.$EnumSwitchMapping$0[impressionType.ordinal()];
            if (i10 == 1) {
                str = "webview_html";
            } else if (i10 == 2) {
                str = "video";
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = view instanceof WebView ? "webview" : "native_banner";
            }
            return "[type=" + str + "|status=" + status + "]";
        }

        public static /* synthetic */ String omCtx$default(Companion companion, AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType, String str, View view, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                view = null;
            }
            return companion.omCtx(sfImpressionType, str, view);
        }

        public final String getTAG() {
            return OmManager.TAG;
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            getTAG();
            Thread.currentThread().getName();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$finishAllAdSessions$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$finishAllAdSessions$2", f = "OmManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$finishAllAdSessions$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$finishAllAdSessions$2$1", f = "OmManager.kt", i = {}, l = {497}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $adsId;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OmManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OmManager omManager, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = omManager;
                this.$adsId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$adsId, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    OmManager omManager = this.this$0;
                    String str = this.$adsId;
                    Intrinsics.checkNotNull(str);
                    this.label = 1;
                    if (omManager.finishSessionForBanner(str, qLaNltKD, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OmManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            OmManager.INSTANCE.logMsg("finishAllAdSessions called");
            Iterator it2 = OmManager.omHandledIdsMap.entrySet().iterator();
            while (it2.hasNext()) {
                String str = (String) ((Map.Entry) it2.next()).getKey();
                OmManager omManager = OmManager.this;
                Intrinsics.checkNotNull(str);
                AdsSignalEventLogger.Companion.SfImpressionType impressionType = omManager.getImpressionType(str);
                if (AdsSignalEventLogger.Companion.SfImpressionType.BANNER == impressionType || AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY == impressionType) {
                    OmManager.INSTANCE.logMsg(OmManager.omCtx$default(OmManager.this, str, "finish_all", null, 4, null) + " adId=" + str + " type=" + impressionType);
                    Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new AnonymousClass1(OmManager.this, str, null), 2, null);
                } else {
                    OmManager.INSTANCE.logMsg("finishSession not called for Ad ID: " + str + " for Video Impression Type");
                }
                it2.remove();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$finishSessionForBanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager", f = "OmManager.kt", i = {0, 0}, l = {478}, m = "finishSessionForBanner", n = {"this", "adsId"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmManager.this.finishSessionForBanner(null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$fireSignalEvents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$fireSignalEvents$2", f = "OmManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27262 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adsId;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventLabel2;
        final /* synthetic */ String $eventLabel5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27262(String str, String str2, String str3, String str4, Continuation<? super C27262> continuation) {
            super(2, continuation);
            this.$adsId = str;
            this.$eventAction = str2;
            this.$eventLabel2 = str3;
            this.$eventLabel5 = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27262(this.$adsId, this.$eventAction, this.$eventLabel2, this.$eventLabel5, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AdsSignalEventLogger.INSTANCE.fireSignalEvents(OmManager.this.getAdEntity(this.$adsId), OmManager.this.getAdSession(this.$adsId), this.$eventAction, this.$eventLabel2, this.$eventLabel5);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27262) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$getHtmlWebViewAdSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "LC1/AAnYcst;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)LC1/AAnYcst;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$getHtmlWebViewAdSession$2", f = "OmManager.kt", i = {}, l = {325, 349}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27272 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super C1.AAnYcst>, Object> {
        final /* synthetic */ String $adsId;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $htmlContent;
        final /* synthetic */ WebView $webView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27272(Context context, String str, WebView webView, String str2, Continuation<? super C27272> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$adsId = str;
            this.$webView = webView;
            this.$htmlContent = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27272(this.$context, this.$adsId, this.$webView, this.$htmlContent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OmManager omManager = OmManager.this;
            Context context = this.$context;
            String str = this.$adsId;
            this.label = 1;
            if (omManager.ensureOmidActivated(context, str, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            try {
                AdsSDK.Companion companion = AdsSDK.INSTANCE;
                AdsSDK companion2 = companion.getInstance();
                String partnerName = companion2 != null ? companion2.getPartnerName() : null;
                AdsSDK companion3 = companion.getInstance();
                Bv3FS bv3FSEszJ2B0a = Bv3FS.eszJ2B0a(partnerName, companion3 != null ? companion3.getVersion() : null);
                RFQ3AA8 rfq3aa8EszJ2B0a = RFQ3AA8.eszJ2B0a(XbU7b.HTML_DISPLAY, HicDZW.BEGIN_TO_RENDER, C1.Lx1jI.NATIVE, C1.Lx1jI.NONE, false);
                WebView webView = this.$webView;
                String str2 = this.$htmlContent;
                AdsEntity adEntity = OmManager.this.getAdEntity(this.$adsId);
                return C1.AAnYcst.aXYSYCVY(rfq3aa8EszJ2B0a, LNd998w.eszJ2B0a(bv3FSEszJ2B0a, webView, str2, adEntity != null ? adEntity.getId() : null));
            } catch (Exception e10) {
                OmManager.INSTANCE.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "failed", null, 4, null) + " adId=" + this.$adsId + " reason=webview_session_create error=" + e10.getMessage());
                OmManager omManager2 = OmManager.this;
                String str3 = this.$adsId;
                String message = e10.getMessage();
                this.label = 2;
                if (omManager2.handleAdEventExceptionCase(str3, AdsSignalEventLogger.OM_SESSION_CREATION_FAILED, message, this) == coroutine_suspended) {
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super C1.AAnYcst> continuation) {
            return ((C27272) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$getNativeAdSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "LC1/AAnYcst;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)LC1/AAnYcst;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$getNativeAdSession$2", f = "OmManager.kt", i = {}, l = {275, 313}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27282 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super C1.AAnYcst>, Object> {
        final /* synthetic */ String $adsId;
        final /* synthetic */ Context $context;
        final /* synthetic */ ArrayList<SfVerificationResources> $verificationResources;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27282(Context context, String str, ArrayList<SfVerificationResources> arrayList, Continuation<? super C27282> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$adsId = str;
            this.$verificationResources = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27282(this.$context, this.$adsId, this.$verificationResources, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String jsData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OmManager omManager = OmManager.this;
            Context context = this.$context;
            String str = this.$adsId;
            this.label = 1;
            if (omManager.ensureOmidActivated(context, str, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            try {
                AdsSDK.Companion companion = AdsSDK.INSTANCE;
                OmSessionUtil instanceSfOMHandler = companion.getInstanceSfOMHandler();
                if (instanceSfOMHandler != null && (jsData = instanceSfOMHandler.getJsData()) != null) {
                    C1.Lx1jI lx1jI = C1.Lx1jI.NONE;
                    XbU7b xbU7b = XbU7b.NATIVE_DISPLAY;
                    if (AdsSignalEventLogger.Companion.SfImpressionType.VIDEO == OmManager.this.getImpressionType(this.$adsId)) {
                        lx1jI = C1.Lx1jI.NATIVE;
                        xbU7b = XbU7b.VIDEO;
                    }
                    RFQ3AA8 rfq3aa8EszJ2B0a = RFQ3AA8.eszJ2B0a(xbU7b, HicDZW.BEGIN_TO_RENDER, C1.Lx1jI.NATIVE, lx1jI, false);
                    AdsSDK companion2 = companion.getInstance();
                    String partnerName = companion2 != null ? companion2.getPartnerName() : null;
                    AdsSDK companion3 = companion.getInstance();
                    Bv3FS bv3FSEszJ2B0a = Bv3FS.eszJ2B0a(partnerName, companion3 != null ? companion3.getVersion() : null);
                    ArrayList toScriptResources = OmManager.this.parseToScriptResources(this.$verificationResources);
                    AdsEntity adEntity = OmManager.this.getAdEntity(this.$adsId);
                    return C1.AAnYcst.aXYSYCVY(rfq3aa8EszJ2B0a, LNd998w.aXYSYCVY(bv3FSEszJ2B0a, jsData, toScriptResources, null, adEntity != null ? adEntity.getId() : null));
                }
                return null;
            } catch (Exception e10) {
                OmManager.INSTANCE.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "failed", null, 4, null) + " adId=" + this.$adsId + " reason=native_session_create error=" + e10.getMessage());
                OmManager omManager2 = OmManager.this;
                String str2 = this.$adsId;
                String message = e10.getMessage();
                this.label = 2;
                if (omManager2.handleAdEventExceptionCase(str2, AdsSignalEventLogger.OM_SESSION_CREATION_FAILED, message, this) == coroutine_suspended) {
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super C1.AAnYcst> continuation) {
            return ((C27282) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$handleAdEventExceptionCase$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/storefront/ads/om/OmModel;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lnet/one97/storefront/ads/om/OmModel;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$handleAdEventExceptionCase$2", f = "OmManager.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27292 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super OmModel>, Object> {
        final /* synthetic */ String $adsId;
        final /* synthetic */ String $eventLabel2;
        final /* synthetic */ String $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27292(String str, String str2, String str3, Continuation<? super C27292> continuation) {
            super(2, continuation);
            this.$adsId = str;
            this.$eventLabel2 = str2;
            this.$exception = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27292(this.$adsId, this.$eventLabel2, this.$exception, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C27292 c27292;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                OmManager.INSTANCE.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "failed", null, 4, null) + " adId=" + this.$adsId + " reason=" + this.$eventLabel2 + " error=" + this.$exception);
                OmManager omManager = OmManager.this;
                String str = this.$adsId;
                String str2 = this.$eventLabel2;
                String str3 = this.$exception;
                this.label = 1;
                c27292 = this;
                if (omManager.fireSignalEvents(str, AdsSignalEventLogger.OM_SESSION_ERROR, str2, str3, c27292) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c27292 = this;
            }
            return OmManager.omHandledIdsMap.remove(c27292.$adsId);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super OmModel> continuation) {
            return ((C27292) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$handleMediaEventExceptionCase$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$handleMediaEventExceptionCase$2", f = "OmManager.kt", i = {}, l = {SFConstants.ITEM_BG_SMART_3XN}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27302 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adsId;
        final /* synthetic */ String $eventLabel2;
        final /* synthetic */ String $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27302(String str, String str2, String str3, Continuation<? super C27302> continuation) {
            super(2, continuation);
            this.$adsId = str;
            this.$eventLabel2 = str2;
            this.$exception = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27302(this.$adsId, this.$eventLabel2, this.$exception, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                OmManager.INSTANCE.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "failed", null, 4, null) + " adId=" + this.$adsId + " reason=" + this.$eventLabel2 + " error=" + this.$exception);
                OmManager omManager = OmManager.this;
                String str = this.$adsId;
                String str2 = this.$eventLabel2;
                String str3 = this.$exception;
                this.label = 1;
                if (omManager.fireSignalEvents(str, AdsSignalEventLogger.OM_SESSION_ERROR, str2, str3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27302) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$impressionOccurred$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$impressionOccurred$2", f = "OmManager.kt", i = {}, l = {241, 247}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27312 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Object>, Object> {
        final /* synthetic */ String $adsId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27312(String str, Continuation<? super C27312> continuation) {
            super(2, continuation);
            this.$adsId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27312(this.$adsId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super Object> continuation) {
            return invoke2(qLaNltKD, (Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Companion companion = OmManager.INSTANCE;
                    String strOmCtx$default = OmManager.omCtx$default(OmManager.this, this.$adsId, "impression_firing", null, 4, null);
                    String str = this.$adsId;
                    companion.logMsg(strOmCtx$default + " adId=" + str + " adEvents=" + OmManager.this.getAdEvents(str));
                    if (OmManager.this.getAdEvents(this.$adsId) != null) {
                        C1.MY3jR adEvents = OmManager.this.getAdEvents(this.$adsId);
                        if (adEvents != null) {
                            adEvents.aXYSYCVY();
                        }
                        companion.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "impression_fired", null, 4, null) + " adId=" + this.$adsId);
                        OmManager omManager = OmManager.this;
                        String str2 = this.$adsId;
                        this.label = 1;
                        if (OmManager.fireSignalEvents$default(omManager, str2, AdsSignalEventLogger.OM_SESSION_IMPRESSION_REGISTERED, null, null, this, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        companion.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "failed", null, 4, null) + " adId=" + this.$adsId + " reason=ad_events_null");
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            } catch (IllegalArgumentException e10) {
                OmManager.INSTANCE.logMsg(OmManager.omCtx$default(OmManager.this, this.$adsId, "failed", null, 4, null) + " adId=" + this.$adsId + " reason=impression error=" + e10.getMessage());
                OmManager omManager2 = OmManager.this;
                String str3 = this.$adsId;
                String message = e10.getMessage();
                this.label = 2;
                Object objHandleAdEventExceptionCase = omManager2.handleAdEventExceptionCase(str3, AdsSignalEventLogger.OM_SESSION_IMPRESSION_FAILED, message, this);
                if (objHandleAdEventExceptionCase != coroutine_suspended) {
                    return objHandleAdEventExceptionCase;
                }
            }
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((C27312) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$setSfAdDataJson$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$setSfAdDataJson$2", f = "OmManager.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27322 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdsEntity $adsEntity;
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ List<View> $obstructionsViews;
        final /* synthetic */ View $view;
        int label;
        final /* synthetic */ OmManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27322(AdsEntity adsEntity, View view, OmManager omManager, VI3TfJlk vI3TfJlk, List<? extends View> list, Continuation<? super C27322> continuation) {
            super(2, continuation);
            this.$adsEntity = adsEntity;
            this.$view = view;
            this.this$0 = omManager;
            this.$lifecycle = vI3TfJlk;
            this.$obstructionsViews = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27322(this.$adsEntity, this.$view, this.this$0, this.$lifecycle, this.$obstructionsViews, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AdsEntity adsEntity = this.$adsEntity;
                if (adsEntity == null) {
                    OmManager.INSTANCE.logMsg("setAdDataJson() called and json received is null");
                    return Unit.INSTANCE;
                }
                Companion companion = OmManager.INSTANCE;
                companion.logMsg(companion.omCtx(adsEntity.getSfImpressionType(), "request_received", this.$view) + " setAdDataJson() adId=" + this.this$0.getAdsId(adsEntity) + " view=" + this.$view.getClass().getSimpleName() + " lifecycle=" + this.$lifecycle);
                OmManager omManager = this.this$0;
                View view = this.$view;
                List<View> list = this.$obstructionsViews;
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                this.label = 1;
                if (omManager.startOmSdkSession(view, adsEntity, list, vI3TfJlk, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27322) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$setViewListener$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$setViewListener$2", f = "OmManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27332 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adsId;
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27332(String str, View view, VI3TfJlk vI3TfJlk, Continuation<? super C27332> continuation) {
            super(2, continuation);
            this.$adsId = str;
            this.$view = view;
            this.$lifecycle = vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27332(this.$adsId, this.$view, this.$lifecycle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (AdsSignalEventLogger.Companion.SfImpressionType.VIDEO == OmManager.this.getImpressionType(this.$adsId)) {
                OmManager.INSTANCE.logMsg("adding lifecycle observer for Ad ID: " + this.$adsId + " & View is " + this.$view);
                final VI3TfJlk vI3TfJlk = this.$lifecycle;
                if (vI3TfJlk == null) {
                    return null;
                }
                final String str = this.$adsId;
                final View view = this.$view;
                final OmManager omManager = OmManager.this;
                vI3TfJlk.eszJ2B0a(new XR9Xco() { // from class: net.one97.storefront.ads.om.OmManager.setViewListener.2.1
                    @Override // androidx.lifecycle.XR9Xco
                    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == VI3TfJlk.MY3jR.ON_DESTROY) {
                            OmManager.INSTANCE.logMsg("onStateChanged called for Ad ID: " + str + " & View is " + view);
                            Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(source.getLifecycle()), null, null, new OmManager$setViewListener$2$1$onStateChanged$1(omManager, str, null), 3, null);
                            VI3TfJlk vI3TfJlk2 = vI3TfJlk;
                            if (vI3TfJlk2 != null) {
                                vI3TfJlk2.zDWsfFRp(this);
                            }
                        }
                    }
                });
                return Unit.INSTANCE;
            }
            if (AdsSignalEventLogger.Companion.SfImpressionType.BANNER != OmManager.this.getImpressionType(this.$adsId) && AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY != OmManager.this.getImpressionType(this.$adsId)) {
                OmManager.INSTANCE.logMsg("Do Nothing for Ad ID: " + this.$adsId + " & View is " + this.$view);
                return Unit.INSTANCE;
            }
            OmManager.INSTANCE.logMsg("OnAttachStateChange called for Ad ID: " + this.$adsId + " & View is " + this.$view);
            final View view2 = this.$view;
            final String str2 = this.$adsId;
            final VI3TfJlk vI3TfJlk2 = this.$lifecycle;
            final OmManager omManager2 = OmManager.this;
            view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: net.one97.storefront.ads.om.OmManager.setViewListener.2.2
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v10) {
                    Intrinsics.checkNotNullParameter(v10, "v");
                    OmManager.INSTANCE.logMsg("onViewAttachedToWindow called for Ad ID: " + str2 + " & View is " + view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v10) {
                    Intrinsics.checkNotNullParameter(v10, "v");
                    OmManager.INSTANCE.logMsg("onViewDetachedFromWindow called -> " + vI3TfJlk2);
                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new OmManager$setViewListener$2$2$onViewDetachedFromWindow$1(omManager2, str2, null), 2, null);
                    view2.removeOnAttachStateChangeListener(this);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27332) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.OmManager$startOmSdkSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$startOmSdkSession$2", f = "OmManager.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 5, 5, 6, 6, 7, 7, 8, 8}, l = {141, Constants.ACTION_DELAY_PASSWORD_FOUND, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, HomeRevampV3.BANNER_2XN_CELL_HEIGHT_DP, 174, UpiCollectViewNew.REQUEST_CODE_UPI_APP, 200, 208, SFMiYa.REQUEST_CHECK_SETTINGS, 228}, m = "invokeSuspend", n = {"adsId", "impressionType", "adsId", "impressionType", "adsId", "impressionType", "adsId", "impressionType", "adsId", "impressionType", "adsId", "impressionType", "adsId", "impressionType", "adsId", "impressionType"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class C27342 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdsEntity $adEntity;
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ List<View> $obstructionsViews;
        final /* synthetic */ View $view;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27342(AdsEntity adsEntity, View view, List<? extends View> list, VI3TfJlk vI3TfJlk, Continuation<? super C27342> continuation) {
            super(2, continuation);
            this.$adEntity = adsEntity;
            this.$view = view;
            this.$obstructionsViews = list;
            this.$lifecycle = vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OmManager.this.new C27342(this.$adEntity, this.$view, this.$obstructionsViews, this.$lifecycle, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:104:0x0372 A[Catch: IllegalArgumentException -> 0x0050, TryCatch #3 {IllegalArgumentException -> 0x0050, blocks: (B:18:0x004b, B:110:0x03ab, B:100:0x0348, B:102:0x036e, B:104:0x0372, B:106:0x037a, B:107:0x037d), top: B:134:0x000d, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:106:0x037a A[Catch: IllegalArgumentException -> 0x0050, TryCatch #3 {IllegalArgumentException -> 0x0050, blocks: (B:18:0x004b, B:110:0x03ab, B:100:0x0348, B:102:0x036e, B:104:0x0372, B:106:0x037a, B:107:0x037d), top: B:134:0x000d, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x03a9  */
        /* JADX WARN: Code duplicated, block: B:125:0x0477  */
        /* JADX WARN: Code duplicated, block: B:47:0x0186  */
        /* JADX WARN: Code duplicated, block: B:50:0x018f  */
        /* JADX WARN: Code duplicated, block: B:52:0x0195  */
        /* JADX WARN: Code duplicated, block: B:54:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:55:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:59:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:62:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:64:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:66:0x021e  */
        /* JADX WARN: Code duplicated, block: B:69:0x0238  */
        /* JADX WARN: Code duplicated, block: B:71:0x023c  */
        /* JADX WARN: Code duplicated, block: B:72:0x0240  */
        /* JADX WARN: Code duplicated, block: B:74:0x0261  */
        /* JADX WARN: Code duplicated, block: B:77:0x027b  */
        /* JADX WARN: Code duplicated, block: B:81:0x028c  */
        /* JADX WARN: Code duplicated, block: B:82:0x0291  */
        /* JADX WARN: Code duplicated, block: B:85:0x02b1  */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x03ec, code lost:
        
            if (r3.handleAdEventExceptionCase(r2, net.one97.storefront.ads.utils.AdsSignalEventLogger.OM_SESSION_OBSTRUCTION_LOAD_FAILED, r0, r21) == r8) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x0430, code lost:
        
            if (r3.handleAdEventExceptionCase(r2, net.one97.storefront.ads.utils.AdsSignalEventLogger.OM_SESSION_START_FAILED, r0, r21) == r8) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x0471, code lost:
        
            if (r1.handleAdEventExceptionCase(r2, net.one97.storefront.ads.utils.AdsSignalEventLogger.OM_SESSION_REGISTERING_VIEW_ERROR, r0, r21) == r8) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x04ac, code lost:
        
            if (net.one97.storefront.ads.om.OmManager.handleAdEventExceptionCase$default(r0, r1, net.one97.storefront.ads.utils.AdsSignalEventLogger.OM_SESSION_CREATION_FAILED, null, r21, 4, null) == r8) goto L127;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:125:0x0477, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:64:0x01fd, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x0240, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 1266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.ads.om.OmManager.C27342.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27342) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OmManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        B1.MY3jR.eszJ2B0a(context);
        B1.MY3jR.aXYSYCVY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addObstructions(String adsId) {
        List<WeakReference<View>> obstructions;
        C1.AAnYcst adSession;
        OmModel omModel = omHandledIdsMap.get(adsId);
        if (omModel == null || (obstructions = omModel.getObstructions()) == null) {
            return;
        }
        Iterator<T> it2 = obstructions.iterator();
        while (it2.hasNext()) {
            View view = (View) ((WeakReference) it2.next()).get();
            if (view != null && (adSession = getAdSession(adsId)) != null) {
                adSession.eszJ2B0a(view, GU39Hcg.OTHER, "app ui element");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ensureOmidActivated(Context context, String str, Continuation<? super Unit> continuation) {
        B1.MY3jR.eszJ2B0a(context != null ? context.getApplicationContext() : null);
        if (B1.MY3jR.aXYSYCVY()) {
            return Unit.INSTANCE;
        }
        INSTANCE.logMsg("OMSDK Versions are incompatible");
        Object objHandleAdEventExceptionCase$default = handleAdEventExceptionCase$default(this, str, AdsSignalEventLogger.OM_SDK_VERSION_INCOMPATIBLE, null, continuation, 4, null);
        return objHandleAdEventExceptionCase$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleAdEventExceptionCase$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object finishSessionForBanner(String str, QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str2;
        C1.AAnYcst adSession;
        OmManager omManager;
        String str3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Companion companion = INSTANCE;
            companion.logMsg(omCtx$default(this, str, "finishing", null, 4, null) + " adId=" + str);
            Map<String, OmModel> omHandledIdsMap2 = omHandledIdsMap;
            Intrinsics.checkNotNullExpressionValue(omHandledIdsMap2, "omHandledIdsMap");
            synchronized (omHandledIdsMap2) {
                try {
                    Intrinsics.checkNotNullExpressionValue(omHandledIdsMap2, "omHandledIdsMap");
                    if (!omHandledIdsMap2.containsKey(str) || getAdSession(str) == null) {
                        str2 = str;
                        try {
                            companion.logMsg(omCtx$default(this, str, "finish_failed", null, 4, null) + " adId=" + str2 + " reason=session_not_found");
                            adSession = null;
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } else {
                        Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new OmManager$finishSessionForBanner$adSession$1$1(this, str, null), 2, null);
                        adSession = getAdSession(str);
                        str2 = str;
                    }
                    if (adSession != null) {
                        IDClkQ0 iDClkQ0ZDWsfFRp = Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new OmManager$finishSessionForBanner$2$1(adSession, null), 2, null);
                        anonymousClass2.L$0 = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00e1: IPUT 
                              (r1v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS])
                              (r0v1 'anonymousClass2' net.one97.storefront.ads.om.OmManager$finishSessionForBanner$1)
                             (LINE:226) net.one97.storefront.ads.om.OmManager.finishSessionForBanner.1.L$0 java.lang.Object in method: net.one97.storefront.ads.om.OmManager.finishSessionForBanner(java.lang.String, kotlinx.coroutines.QLaNltKD, kotlin.coroutines.Continuation<? super kotlin.Unit>):java.lang.Object, file: classes6.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeSynchronizedRegion(RegionGen.java:240)
                            	at jadx.core.dex.regions.SynchronizedRegion.generate(SynchronizedRegion.java:44)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v0 ??
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 283
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.ads.om.OmManager.finishSessionForBanner(java.lang.String, kotlinx.coroutines.QLaNltKD, kotlin.coroutines.Continuation):java.lang.Object");
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object fireSignalEvents(String str, String str2, String str3, String str4, Continuation<? super Unit> continuation) {
                        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27262(str, str2, str3, str4, null), continuation);
                        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
                    }

                    public static /* synthetic */ Object fireSignalEvents$default(OmManager omManager, String str, String str2, String str3, String str4, Continuation continuation, int i10, Object obj) {
                        if ((i10 & 4) != 0) {
                            str3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            str4 = null;
                        }
                        return omManager.fireSignalEvents(str, str2, str3, str4, continuation);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final AdsEntity getAdEntity(String adsId) {
                        OmModel omModel = omHandledIdsMap.get(adsId);
                        if (omModel != null) {
                            return omModel.getAdsEntity();
                        }
                        return null;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final C1.MY3jR getAdEvents(String adsId) {
                        OmModel omModel = omHandledIdsMap.get(adsId);
                        if (omModel != null) {
                            return omModel.getAdEvents();
                        }
                        return null;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final C1.AAnYcst getAdSession(String adsId) {
                        OmModel omModel = omHandledIdsMap.get(adsId);
                        if (omModel != null) {
                            return omModel.getAdSession();
                        }
                        return null;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final String getAdsId(AdsEntity adsEntity) {
                        String adId = adsEntity.getAdId();
                        return adId == null ? "" : adId;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object getHtmlWebViewAdSession(WebView webView, Context context, String str, String str2, Continuation<? super C1.AAnYcst> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new C27272(context, str2, webView, str, null), continuation);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final AdsSignalEventLogger.Companion.SfImpressionType getImpressionType(String adsId) {
                        AdsEntity adsEntity;
                        AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType;
                        OmModel omModel = omHandledIdsMap.get(adsId);
                        return (omModel == null || (adsEntity = omModel.getAdsEntity()) == null || (sfImpressionType = adsEntity.getSfImpressionType()) == null) ? AdsSignalEventLogger.Companion.SfImpressionType.BANNER : sfImpressionType;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final com.iab.omid.library.paytm.adsession.media.AAnYcst getMediaEvents(String adsId) {
                        OmModel omModel = omHandledIdsMap.get(adsId);
                        if (omModel != null) {
                            return omModel.getMediaEvents();
                        }
                        return null;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object getNativeAdSession(ArrayList<SfVerificationResources> arrayList, Context context, String str, Continuation<? super C1.AAnYcst> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new C27282(context, str, arrayList, null), continuation);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object handleAdEventExceptionCase(String str, String str2, String str3, Continuation<? super OmModel> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27292(str, str2, str3, null), continuation);
                    }

                    public static /* synthetic */ Object handleAdEventExceptionCase$default(OmManager omManager, String str, String str2, String str3, Continuation continuation, int i10, Object obj) {
                        if ((i10 & 4) != 0) {
                            str3 = null;
                        }
                        return omManager.handleAdEventExceptionCase(str, str2, str3, continuation);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object handleMediaEventExceptionCase(String str, String str2, String str3, Continuation<? super Unit> continuation) {
                        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27302(str, str2, str3, null), continuation);
                        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
                    }

                    public static /* synthetic */ Object handleMediaEventExceptionCase$default(OmManager omManager, String str, String str2, String str3, Continuation continuation, int i10, Object obj) {
                        if ((i10 & 4) != 0) {
                            str3 = null;
                        }
                        return omManager.handleMediaEventExceptionCase(str, str2, str3, continuation);
                    }

                    private final String omCtx(String adsId, String status, View view) {
                        return INSTANCE.omCtx(getImpressionType(adsId), status, view);
                    }

                    public static /* synthetic */ String omCtx$default(OmManager omManager, String str, String str2, View view, int i10, Object obj) {
                        if ((i10 & 4) != 0) {
                            view = null;
                        }
                        return omManager.omCtx(str, str2, view);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final ArrayList<VVpVRy> parseToScriptResources(ArrayList<SfVerificationResources> resourceList) {
                        ArrayList<VVpVRy> arrayList = new ArrayList<>();
                        Iterator<SfVerificationResources> it2 = resourceList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            SfVerificationResources next = it2.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            SfVerificationResources sfVerificationResources = next;
                            try {
                                arrayList.add(VVpVRy.eszJ2B0a(sfVerificationResources.getVendorKey(), new URL(sfVerificationResources.getUrl()), sfVerificationResources.getParameter()));
                            } catch (Exception e10) {
                                INSTANCE.logMsg("Error in creating VerificationScriptResource: " + e10.getMessage());
                            }
                        }
                        return arrayList;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final void setAdSession(String adsId, C1.AAnYcst adSession) {
                        OmModel omModel = omHandledIdsMap.get(adsId);
                        if (omModel != null) {
                            omModel.setAdSession(adSession);
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object setViewListener(String str, View view, VI3TfJlk vI3TfJlk, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new C27332(str, view, vI3TfJlk, null), continuation);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final Object startOmSdkSession(View view, AdsEntity adsEntity, List<? extends View> list, VI3TfJlk vI3TfJlk, Continuation<? super Unit> continuation) {
                        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new C27342(adsEntity, view, list, vI3TfJlk, null), continuation);
                        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
                    }

                    public final Object adLoadedForVideo$storefront_release(String str, Continuation<? super Unit> continuation) {
                        String str2;
                        if (str != null) {
                            try {
                                try {
                                    if (getAdEvents(str) != null) {
                                        com.iab.omid.library.paytm.adsession.media.LNd998w lNd998wAXYSYCVY = com.iab.omid.library.paytm.adsession.media.LNd998w.aXYSYCVY(true, com.iab.omid.library.paytm.adsession.media.RFQ3AA8.STANDALONE);
                                        C1.MY3jR adEvents = getAdEvents(str);
                                        if (adEvents != null) {
                                            adEvents.zDWsfFRp(lNd998wAXYSYCVY);
                                        }
                                        Companion companion = INSTANCE;
                                        str2 = str;
                                        companion.logMsg(omCtx$default(this, str2, "loaded", null, 4, null) + " adId=" + str2 + " vastProperties=" + lNd998wAXYSYCVY);
                                    } else {
                                        str2 = str;
                                        INSTANCE.logMsg(omCtx$default(this, str2, "failed", null, 4, null) + " adId=" + str2 + " reason=video_ad_events_null");
                                    }
                                    Unit unit = Unit.INSTANCE;
                                } catch (Exception e10) {
                                    e = e10;
                                    INSTANCE.logMsg(omCtx$default(this, str2, "failed", null, 4, null) + " adId=" + str2 + " reason=video_loaded error=" + e.getMessage());
                                    Object objHandleAdEventExceptionCase = handleAdEventExceptionCase(str2, AdsSignalEventLogger.OM_SESSION_OBSTRUCTION_LOAD_FAILED, e.getMessage(), continuation);
                                    if (objHandleAdEventExceptionCase == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return objHandleAdEventExceptionCase;
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                str2 = str;
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    public final Object finishAllAdSessions(Continuation<? super Unit> continuation) {
                        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(null), continuation);
                        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
                    }

                    public final void finishSessionForVideo(String adsId) {
                        Intrinsics.checkNotNullParameter(adsId, "adsId");
                        Companion companion = INSTANCE;
                        companion.logMsg(omCtx$default(this, adsId, "finishing", null, 4, null) + " adId=" + adsId);
                        Map<String, OmModel> omHandledIdsMap2 = omHandledIdsMap;
                        Intrinsics.checkNotNullExpressionValue(omHandledIdsMap2, "omHandledIdsMap");
                        if (!omHandledIdsMap2.containsKey(adsId) || getAdSession(adsId) == null) {
                            companion.logMsg(omCtx$default(this, adsId, "finish_failed", null, 4, null) + " adId=" + adsId + " reason=session_not_found");
                            return;
                        }
                        AdsSignalEventLogger.INSTANCE.fireSignalEvents(getAdEntity(adsId), getAdSession(adsId), AdsSignalEventLogger.OM_SESSION_FINISH, null, null);
                        C1.AAnYcst adSession = getAdSession(adsId);
                        if (adSession != null) {
                            adSession.eLbhX59K();
                        }
                        setAdSession(adsId, null);
                        companion.logMsg(omCtx$default(this, adsId, "finished", null, 4, null) + " adId=" + adsId);
                    }

                    public final Object fireQuartile$storefront_release(String str, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$fireQuartile$2(str, this, videoWidgetQuartile, null), continuation);
                    }

                    public final Object impressionOccurred(String str, Continuation<Object> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new C27312(str, null), continuation);
                    }

                    public final Object mediaEventStart$storefront_release(String str, float f10, float f11, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$mediaEventStart$2(str, this, f10, f11, null), continuation);
                    }

                    public final Object onMediaEventBufferFinish$storefront_release(String str, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$onMediaEventBufferFinish$2(str, this, null), continuation);
                    }

                    public final Object onMediaEventBufferStart$storefront_release(String str, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$onMediaEventBufferStart$2(str, this, null), continuation);
                    }

                    public final Object onMediaEventPause$storefront_release(String str, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$onMediaEventPause$2(str, this, null), continuation);
                    }

                    public final Object onMediaEventResume$storefront_release(String str, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$onMediaEventResume$2(str, this, null), continuation);
                    }

                    public final Object onMediaEventVolumeChange$storefront_release(String str, float f10, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$onMediaEventVolumeChange$2(str, this, f10, null), continuation);
                    }

                    public final Object onVideoClickInteraction$storefront_release(String str, Continuation<? super Unit> continuation) {
                        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new OmManager$onVideoClickInteraction$2(str, this, null), continuation);
                    }

                    public final Object setSfAdDataJson(AdsEntity adsEntity, View view, List<? extends View> list, VI3TfJlk vI3TfJlk, Continuation<? super Unit> continuation) {
                        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eszJ2B0a(), new C27322(adsEntity, view, this, vI3TfJlk, list, null), continuation);
                        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
                    }
                }
