package net.one97.storefront.view.viewholder;

import android.view.ViewStub;
import android.widget.ImageView;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.ads.utils.OmFlowResolver;
import net.one97.storefront.client.internal.SFIFrameWebViewInterface;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.customviews.SFIFrameWebview;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.databinding.LytIframeBannerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFHandler;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001jB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB/\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\"\u0010#J*\u0010'\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u001bJ\u0017\u0010-\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010\u001bJ\u0017\u0010.\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010\u001bJ\u000f\u0010/\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u0010\u001dJ7\u00103\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u00100\u001a\u0004\u0018\u00010%2\n\b\u0002\u00101\u001a\u0004\u0018\u00010%2\u0006\u00102\u001a\u00020%H\u0002¢\u0006\u0004\b3\u00104J7\u00105\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u00100\u001a\u0004\u0018\u00010%2\n\b\u0002\u00101\u001a\u0004\u0018\u00010%2\u0006\u00102\u001a\u00020%H\u0002¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u0010\u001bJ\u0017\u00108\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b:\u0010!J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b>\u0010!J)\u0010B\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010?\u001a\u0004\u0018\u00010%2\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ!\u0010D\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bD\u0010!J!\u0010G\u001a\u00020\u00142\u0006\u0010F\u001a\u00020E2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u00020\u00142\u0006\u0010F\u001a\u00020E2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bI\u0010HJ)\u0010J\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010M\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020\u0017H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0014H\u0016¢\u0006\u0004\bO\u0010\u001dJ\u000f\u0010P\u001a\u00020\u0014H\u0016¢\u0006\u0004\bP\u0010\u001dJ\u000f\u0010Q\u001a\u00020\u0014H\u0016¢\u0006\u0004\bQ\u0010\u001dJ\r\u0010R\u001a\u00020\u0014¢\u0006\u0004\bR\u0010\u001dJ\u000f\u0010S\u001a\u00020\u0014H\u0016¢\u0006\u0004\bS\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010W\u001a\u0004\bX\u0010YR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006k"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFIFrameVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Lnet/one97/storefront/client/internal/SFIFrameWebViewInterface;", "Lnet/one97/storefront/databinding/LytIframeBannerBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "listener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/utils/SFHandler;", "sfHandler", "<init>", "(Lnet/one97/storefront/databinding/LytIframeBannerBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/utils/SFHandler;)V", "(Lnet/one97/storefront/databinding/LytIframeBannerBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/View;", "omView", "", "submitNativeBannerOmFallback", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/view/View;)V", "", "isCacheResponse", "()Z", "checkAdsDspAndHandle", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "inflateWebViewIfNeeded", "()V", "", "position", "loadDataIntoWebView", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "isDomainWhitelisted", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "pos", "", "url", "createItemAndFireDeeplink", "(Lnet/one97/storefront/modal/sfcommon/Item;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deepCopyItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)Lnet/one97/storefront/modal/sfcommon/Item;", "checkIfAdsDataCopyRequire", "firePromotionImpressionOnProgrammaticFailureIfNeeded", "fireAdHandedToWebviewEvent", "startWebViewRenderTimeout", "cancelWebViewRenderTimeout", "eventLabel2", "eventLabel4", "eventAction", "fireCustomEventFailure", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "fireCustomEvent", "fireRenderingFailedClickEvent", "newView", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "bindItem", "Landroid/widget/ImageView;", "getChildVHImageView", "()Landroid/widget/ImageView;", "fireOmAdsPromotionImpression", "html", "", "domainHashset", "checkDomainsInHashMap", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/Object;)Z", "handleDeepLink", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "onViewDetachedFromWindow", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/View;)V", "onViewAttachedToWindow", "onWebViewLinkClicked", "(Lnet/one97/storefront/modal/sfcommon/Item;ILjava/lang/String;)V", "shouldShow", "onWebViewStateChanged", "(Lnet/one97/storefront/modal/sfcommon/Item;Z)V", "onWebViewReceivedError", "onWebViewPageStarted", "onWebViewPageFinished", "fireGAImpression", "onWebViewTouchIntercepted", "Lnet/one97/storefront/databinding/LytIframeBannerBinding;", "getBinding", "()Lnet/one97/storefront/databinding/LytIframeBannerBinding;", "Lnet/one97/storefront/utils/SFHandler;", "getSfHandler", "()Lnet/one97/storefront/utils/SFHandler;", "Lnet/one97/storefront/modal/sfcommon/View;", "currentItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lnet/one97/storefront/customviews/SFIFrameWebview;", "webView", "Lnet/one97/storefront/customviews/SFIFrameWebview;", "isWebViewInflated", "Z", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Lkotlinx/coroutines/IDClkQ0;", "webViewRenderTimeoutJob", "Lkotlinx/coroutines/IDClkQ0;", "Lnet/one97/storefront/view/viewholder/SFIFrameVH$WebViewOmState;", "webViewOmState", "Lnet/one97/storefront/view/viewholder/SFIFrameVH$WebViewOmState;", "WebViewOmState", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFIFrameVH extends SFItemRVViewHolder implements SFIFrameWebViewInterface {
    public static final int $stable = 8;
    private String TAG;
    private final LytIframeBannerBinding binding;
    private Item currentItem;
    private boolean isWebViewInflated;
    private final SFHandler sfHandler;
    private View view;
    private SFIFrameWebview webView;
    private WebViewOmState webViewOmState;
    private kotlinx.coroutines.IDClkQ0 webViewRenderTimeoutJob;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFIFrameVH$WebViewOmState;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "SUCCESS", "FAILED", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum WebViewOmState {
        NONE,
        SUCCESS,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<WebViewOmState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[WebViewOmState.values().length];
            try {
                iArr[WebViewOmState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebViewOmState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WebViewOmState.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdsSignalEventLogger.Companion.SfImpressionType.values().length];
            try {
                iArr2[AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AdsSignalEventLogger.Companion.SfImpressionType.BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AdsSignalEventLogger.Companion.SfImpressionType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SFConstants.BANNER_CASE.values().length];
            try {
                iArr3[SFConstants.BANNER_CASE.HOCKEY_CURVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SFConstants.BANNER_CASE.PROGRAMMATIC_ADS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFIFrameVH$createItemAndFireDeeplink$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SFIFrameVH", f = "SFIFrameVH.kt", i = {0, 0, 0, 0}, l = {481}, m = "createItemAndFireDeeplink", n = {"this", TooltipItemAddressModel.TYPE_ITEM, "url", "pos"}, s = {"L$0", "L$1", "L$2", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFIFrameVH.this.createItemAndFireDeeplink(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFIFrameVH$onWebViewLinkClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SFIFrameVH$onWebViewLinkClicked$1", f = "SFIFrameVH.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28001 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ int $pos;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28001(Item item, int i10, String str, Continuation<? super C28001> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$pos = i10;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFIFrameVH.this.new C28001(this.$item, this.$pos, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFIFrameVH sFIFrameVH = SFIFrameVH.this;
                Item item = this.$item;
                int i11 = this.$pos;
                String str = this.$url;
                this.label = 1;
                if (sFIFrameVH.createItemAndFireDeeplink(item, i11, str, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28001) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFIFrameVH$onWebViewLinkClicked$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SFIFrameVH$onWebViewLinkClicked$2", f = "SFIFrameVH.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ int $pos;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Item item, int i10, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$pos = i10;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFIFrameVH.this.new AnonymousClass2(this.$item, this.$pos, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFIFrameVH sFIFrameVH = SFIFrameVH.this;
                Item item = this.$item;
                int i11 = this.$pos;
                String str = this.$url;
                this.label = 1;
                if (sFIFrameVH.createItemAndFireDeeplink(item, i11, str, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFIFrameVH$startWebViewRenderTimeout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SFIFrameVH$startWebViewRenderTimeout$1", f = "SFIFrameVH.kt", i = {}, l = {688}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28011 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        int label;
        final /* synthetic */ SFIFrameVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28011(Item item, SFIFrameVH sFIFrameVH, Continuation<? super C28011> continuation) {
            super(2, continuation);
            this.$item = item;
            this.this$0 = sFIFrameVH;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28011(this.$item, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(10000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$item.getStateMap().containsKey(SFConstants.WEBVIEW_CALLBACK_RECEIVED)) {
                String unused = this.this$0.TAG;
                this.$item.getmId();
                return Unit.INSTANCE;
            }
            Object obj2 = this.$item.getStateMap().get(SFConstants.AD_HANDED_TO_WEBVIEW_TIME);
            Long l10 = obj2 instanceof Long ? (Long) obj2 : null;
            if (l10 != null) {
                Boxing.boxLong(System.currentTimeMillis() - l10.longValue());
            }
            String unused2 = this.this$0.TAG;
            this.$item.getmId();
            this.this$0.webViewOmState = WebViewOmState.FAILED;
            HashMap<Object, Object> stateMap = this.$item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.WEBVIEW_RENDERING_FAILED, Boxing.boxBoolean(true));
            this.this$0.fireCustomEvent(this.$item, GAUtil.PROGRAMMATIC_ADS_RENDERING_FAILED, GAUtil.RENDERING_FAILED_TIMEOUT, GAUtil.PROGRAMMATIC_ADS_RENDERING);
            this.this$0.firePromotionImpressionOnProgrammaticFailureIfNeeded(this.$item);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28011) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFIFrameVH(LytIframeBannerBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, View view, SFHandler sFHandler) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.sfHandler = sFHandler;
        this.view = view;
        this.TAG = "IFrameVH";
        this.webViewOmState = WebViewOmState.NONE;
        toString();
    }

    private final void cancelWebViewRenderTimeout() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.webViewRenderTimeoutJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.webViewRenderTimeoutJob = null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    private final void checkAdsDspAndHandle(Item item) {
        int i10 = WhenMappings.$EnumSwitchMapping$2[SFUtils.INSTANCE.checkBannerCase(item).ordinal()];
        if (i10 == 1) {
            if (item == null || isCacheResponse() || !isDomainWhitelisted(item)) {
                return;
            }
            inflateWebViewIfNeeded();
            loadDataIntoWebView(item, getPosition());
            return;
        }
        if (i10 != 2) {
            return;
        }
        inflateWebViewIfNeeded();
        String lowerCase = String.valueOf(item != null ? item.getAdType() : null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1191214428) {
            if (iHashCode != 3401) {
                if (iHashCode != 3213227) {
                    if (iHashCode != 100313435 || !lowerCase.equals("image")) {
                    }
                } else if (lowerCase.equals("html")) {
                    if (item != null) {
                        loadDataIntoWebView(item, getPosition());
                    }
                }
                if (item != null) {
                    item.getAdType();
                }
            } else if (lowerCase.equals(SFConstants.ADS_TYPE_JS)) {
                if (item != null) {
                    loadDataIntoWebView(item, getPosition());
                }
            } else if (item != null) {
                item.getAdType();
            }
        } else if (lowerCase.equals("iframe")) {
            if (item != null) {
                loadDataIntoWebView(item, getPosition());
            }
        } else if (item != null) {
            item.getAdType();
        }
        if (item == null || !item.getStateMap().containsKey(SFConstants.CONFIG_STATUS)) {
            return;
        }
        Object obj = item.getStateMap().get(SFConstants.CONFIG_STATUS);
        if (StringsKt.equals("failed", obj instanceof String ? (String) obj : null, true)) {
            handleGAImpression(item, getPosition());
        }
    }

    private final Item checkIfAdsDataCopyRequire(Item item) {
        Item itemDeepCopyItem;
        if (item == null) {
            return null;
        }
        if (item.getStateMap().containsKey(SFConstants.PROGRAMMATIC_ADS_DATA)) {
            Object obj = item.getStateMap().get(SFConstants.PROGRAMMATIC_ADS_DATA);
            Item item2 = obj instanceof Item ? (Item) obj : null;
            if (item2 != null && (itemDeepCopyItem = deepCopyItem(item)) != null) {
                itemDeepCopyItem.setmId(item2.getmId());
                itemDeepCopyItem.setAdsSelectionId(item2.getAdsSelectionId());
                itemDeepCopyItem.setCost(item2.getCost());
                itemDeepCopyItem.setmSource(item2.getmSource());
                itemDeepCopyItem.setBannerId(item2.getmId());
                itemDeepCopyItem.setUrl(item2.getMUrl());
                itemDeepCopyItem.setSeourl(item2.getmSeourl());
                itemDeepCopyItem.setEventLabel5GA(item2.getEventLabel5GA());
                String urlType = item2.getUrlType();
                if (urlType != null && urlType.length() != 0) {
                    itemDeepCopyItem.setUrlType(item2.getUrlType());
                }
                if (item.getFetchProgrammatic()) {
                    SFUtils.INSTANCE.mergeDisplayMetadata(itemDeepCopyItem, item2);
                }
                return itemDeepCopyItem;
            }
        }
        return item;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createItemAndFireDeeplink(Item item, int i10, String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SFIFrameVH sFIFrameVH;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i11 = anonymousClass1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i11 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objDUI84 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = anonymousClass1.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                SFIFrameVH$createItemAndFireDeeplink$tempItem$1 sFIFrameVH$createItemAndFireDeeplink$tempItem$1 = new SFIFrameVH$createItemAndFireDeeplink$tempItem$1(item, null);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = item;
                anonymousClass1.L$2 = str;
                anonymousClass1.I$0 = i10;
                anonymousClass1.label = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, sFIFrameVH$createItemAndFireDeeplink$tempItem$1, anonymousClass1);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sFIFrameVH = this;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = anonymousClass1.I$0;
                str = (String) anonymousClass1.L$2;
                item = (Item) anonymousClass1.L$1;
                sFIFrameVH = (SFIFrameVH) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objDUI84);
            }
            Item item2 = (Item) objDUI84;
            if (item2 != null) {
                Item itemCheckIfAdsDataCopyRequire = sFIFrameVH.checkIfAdsDataCopyRequire(item);
                if (itemCheckIfAdsDataCopyRequire != null) {
                    item2 = itemCheckIfAdsDataCopyRequire;
                }
                item2.setmUrl(str);
                sFIFrameVH.handleDeepLink(item2, i10);
                item2.getUrlType();
                item2.getMUrl();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Unit.INSTANCE;
    }

    private final Item deepCopyItem(Item item) {
        try {
            return (Item) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, item.getItemJson(), Item.class, false, 4, null);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private final void fireAdHandedToWebviewEvent(Item item) {
        if (item.getStateMap().containsKey(SFConstants.AD_HANDED_TO_WEBVIEW_TIME)) {
            item.getmId();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.AD_HANDED_TO_WEBVIEW_TIME, Long.valueOf(jCurrentTimeMillis));
        item.getmId();
        fireCustomEvent$default(this, item, GAUtil.AD_HANDED_TO_WEBVIEW, null, GAUtil.PROGRAMMATIC_ADS_RENDERING, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    public final void fireCustomEvent(Item item, String eventLabel2, String eventLabel4, String eventAction) {
        String adsSource;
        String str;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", eventAction);
        map.put("view_id", item.getParentId());
        map.put("item_id", item.getmId());
        map.put("event_category", "sf_ads_sdk");
        map.put("view_pos", Integer.valueOf(item.getParentBindPosition() + 1));
        map.put("event_label5", item.getFetchProgrammatic() ? "api" : "prefetch");
        if (eventLabel2 != null) {
            map.put("event_label2", eventLabel2);
        }
        Object obj = item.getStateMap().get(SFConstants.PROGRAMMATIC_ADS_DATA);
        Item item2 = obj instanceof Item ? (Item) obj : null;
        if (item2 == null || (str = item2.getmSource()) == null) {
            adsSource = item.getAdsSource();
        } else {
            adsSource = str.length() > 0 ? str : null;
            if (adsSource == null) {
                adsSource = item.getAdsSource();
            }
        }
        if (adsSource != null && adsSource.length() != 0) {
            if (StringsKt.equals(adsSource, SFConstants.MAGNITE, true)) {
                map.put("event_label3", GAUtil.PROGRAMMATIC_SOURCE_MAGNITE);
            } else if (StringsKt.equals(adsSource, SFConstants.CRITEO, true)) {
                map.put("event_label3", GAUtil.PROGRAMMATIC_SOURCE_CRITEO);
            } else {
                map.put("event_label3", adsSource);
            }
        }
        if (eventLabel4 != null) {
            map.put("event_label4", eventLabel4);
        }
        if (item.getBannerId() != null) {
            map.put("bannerId", item.getBannerId());
        }
        if (item.getVerticalName() != null) {
            map.put("vertical_name", item.getVerticalName());
        }
        if (item.getScreenName() != null) {
            map.put("screenName", item.getScreenName());
        }
        if (item.getAdsSelectionId() != null) {
            map.put("event_label", item.getAdsSelectionId());
            map.put("ads_selection_id", item.getAdsSelectionId());
        }
        String itemType = item.getItemType();
        if (itemType != null && itemType.length() != 0) {
            map.put("item_type", item.getItemType());
        }
        if (item.getSlotPosition() != 0) {
            map.put("position", Integer.valueOf(item.getSlotPosition()));
        }
        if (item.getPosition() != 0) {
            map.put("item_pos", Integer.valueOf(item.getPosition()));
        }
        map.toString();
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, getContext());
    }

    public static /* synthetic */ void fireCustomEvent$default(SFIFrameVH sFIFrameVH, Item item, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        sFIFrameVH.fireCustomEvent(item, str, str2, str3);
    }

    private final void fireCustomEventFailure(Item item, String eventLabel2, String eventLabel4, String eventAction) {
        if (item.getStateMap().containsKey(SFConstants.IS_RENDDRING_ERROR_FIRED)) {
            return;
        }
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.IS_RENDDRING_ERROR_FIRED, Boolean.TRUE);
        fireCustomEvent(item, eventLabel2, eventLabel4, eventAction);
    }

    public static /* synthetic */ void fireCustomEventFailure$default(SFIFrameVH sFIFrameVH, Item item, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        sFIFrameVH.fireCustomEventFailure(item, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void firePromotionImpressionOnProgrammaticFailureIfNeeded(Item item) {
        if (!item.getFetchProgrammatic()) {
            item.getmId();
        } else {
            item.getmId();
            handleGAImpression(item, getPosition());
        }
    }

    private final void fireRenderingFailedClickEvent(Item item) {
        int i10 = WhenMappings.$EnumSwitchMapping$2[SFUtils.INSTANCE.checkBannerCase(item).ordinal()];
        if (i10 == 1) {
            fireCustomEvent$default(this, item, GAUtil.IFRAME_SESSION_RENDERING_FAILED, null, GAUtil.IFRAME_FALLBACK_CLICK, 4, null);
        } else {
            if (i10 != 2) {
                return;
            }
            fireCustomEvent(item, GAUtil.PROGRAMMATIC_ADS_RENDERING_FAILED, GAUtil.RENDERING_FAILED_TIMEOUT, GAUtil.PROGRAMMATIC_ADS_FALLBACK_CLICK);
        }
    }

    private final void inflateWebViewIfNeeded() {
        if (isCacheResponse()) {
            isCacheResponse();
            this.webView = null;
            this.isWebViewInflated = false;
            return;
        }
        if (this.isWebViewInflated) {
            return;
        }
        androidx.databinding.Gyx10a webviewStub = this.binding.webviewStub;
        Intrinsics.checkNotNullExpressionValue(webviewStub, "webviewStub");
        if (webviewStub.rjljd6i() == null || webviewStub.zPJpxWz()) {
            if (webviewStub.zPJpxWz()) {
                this.webView = (SFIFrameWebview) this.binding.getRoot().findViewById(R.id.webview);
                this.isWebViewInflated = true;
                return;
            }
            return;
        }
        try {
            ViewStub viewStubRjljd6i = webviewStub.rjljd6i();
            android.view.View viewInflate = viewStubRjljd6i != null ? viewStubRjljd6i.inflate() : null;
            SFIFrameWebview sFIFrameWebview = viewInflate instanceof SFIFrameWebview ? (SFIFrameWebview) viewInflate : null;
            this.webView = sFIFrameWebview;
            this.isWebViewInflated = true;
            if (sFIFrameWebview != null) {
                sFIFrameWebview.setWebViewClickListener(this);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final boolean isCacheResponse() {
        View view = this.view;
        if (view != null) {
            return view.isCacheResponse();
        }
        return false;
    }

    private final boolean isDomainWhitelisted(Item item) {
        String iframe;
        if (item != null) {
            item.getIframe();
        }
        if (item == null || (iframe = item.getIframe()) == null) {
            return false;
        }
        SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
        Object obj = viewPropertiesMap != null ? viewPropertiesMap.get(SFConstants.HOCKEY_CURVE_WHITELISTED_DOMAIN) : null;
        Objects.toString(obj);
        return checkDomainsInHashMap(item, iframe, obj);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    private final void loadDataIntoWebView(Item item, int position) {
        Item item2;
        HashMap<Object, Object> stateMap;
        if (this.webView == null && !isCacheResponse()) {
            inflateWebViewIfNeeded();
        }
        SFIFrameWebview sFIFrameWebview = this.webView;
        if (sFIFrameWebview != null) {
            sFIFrameWebview.bringToFront();
            Unit unit = null;
            if ((item != null ? item.getIframe() : null) == null) {
                item2 = this.currentItem;
                if (item2 != null && (stateMap = item2.getStateMap()) != null) {
                    stateMap.put(SFConstants.WEBVIEW_RENDERING_FAILED, Boolean.TRUE);
                }
                fireCustomEventFailure(item, GAUtil.FALLBACK_RENDERED_SUCCESS, GAUtil.IFRAME_IS_NULL, GAUtil.PROGRAMMATIC_ADS_RENDERING);
                if (item.getFetchProgrammatic()) {
                    SFConstants.BANNER_CASE banner_caseCheckBannerCase = SFUtils.INSTANCE.checkBannerCase(item);
                    item.getAdType();
                    item.getmId();
                    Objects.toString(banner_caseCheckBannerCase);
                    handleGAImpression(item, position);
                }
                SFConstants.BANNER_CASE banner_caseCheckBannerCase2 = SFUtils.INSTANCE.checkBannerCase(item);
                item.getAdType();
                item.getmId();
                Objects.toString(banner_caseCheckBannerCase2);
            } else {
                String iframe = item != null ? item.getIframe() : null;
                if (iframe == null || iframe.length() == 0) {
                    item2 = this.currentItem;
                    if (item2 != null) {
                        stateMap.put(SFConstants.WEBVIEW_RENDERING_FAILED, Boolean.TRUE);
                    }
                    fireCustomEventFailure(item, GAUtil.FALLBACK_RENDERED_SUCCESS, GAUtil.IFRAME_IS_NULL, GAUtil.PROGRAMMATIC_ADS_RENDERING);
                    if (item.getFetchProgrammatic()) {
                        SFConstants.BANNER_CASE banner_caseCheckBannerCase3 = SFUtils.INSTANCE.checkBannerCase(item);
                        item.getAdType();
                        item.getmId();
                        Objects.toString(banner_caseCheckBannerCase3);
                        handleGAImpression(item, position);
                    }
                    SFConstants.BANNER_CASE banner_caseCheckBannerCase4 = SFUtils.INSTANCE.checkBannerCase(item);
                    item.getAdType();
                    item.getmId();
                    Objects.toString(banner_caseCheckBannerCase4);
                } else {
                    sFIFrameWebview.loadContent(item, position);
                    if (SFUtils.INSTANCE.checkBannerCase(item) == SFConstants.BANNER_CASE.PROGRAMMATIC_ADS) {
                        fireAdHandedToWebviewEvent(item);
                        startWebViewRenderTimeout(item);
                    }
                }
            }
            if (item != null) {
                int bannerCornerRadius = item.getBannerCornerRadius();
                if (bannerCornerRadius > 0) {
                    sFIFrameWebview.setCornerRadius(bannerCornerRadius);
                }
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        fireCustomEventFailure(item, GAUtil.FALLBACK_RENDERED_SUCCESS, GAUtil.WEBVIEW_IS_NULL, GAUtil.PROGRAMMATIC_ADS_RENDERING);
        isCacheResponse();
        if (item != null) {
            item.getmId();
        }
        Objects.toString(SFUtils.INSTANCE.checkBannerCase(item));
    }

    private final void startWebViewRenderTimeout(Item item) {
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        cancelWebViewRenderTimeout();
        CustomAction customAction = getmCustomAction();
        if (customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null || (qLaNltKDEszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(lifeCycleOwner)) == null) {
            qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K());
        }
        this.webViewRenderTimeoutJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new C28011(item, this, null), 3, null);
    }

    private final void submitNativeBannerOmFallback(Item item, android.view.View omView) {
        AdsEntity adsData = ExtensionUtils.INSTANCE.toAdsData(item);
        SfAdsManager.submitAdsEntityForSfOmSDK$default(SfAdsManager.INSTANCE, omView, adsData.copy((14847 & 1) != 0 ? adsData.id : null, (14847 & 2) != 0 ? adsData.adRequestId : null, (14847 & 4) != 0 ? adsData.adId : null, (14847 & 8) != 0 ? adsData.listPosition : null, (14847 & 16) != 0 ? adsData.screenName : null, (14847 & 32) != 0 ? adsData.verticalName : null, (14847 & 64) != 0 ? adsData.viewId : null, (14847 & 128) != 0 ? adsData.adsSelectionId : null, (14847 & 256) != 0 ? adsData.displayMetadata : null, (14847 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? adsData.isAdsLoaded : item.getImageDownloadedState() == 1003, (14847 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? adsData.sfImpressionType : AdsSignalEventLogger.Companion.SfImpressionType.BANNER, (14847 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? adsData.isVideoPlaying : false, (14847 & 4096) != 0 ? adsData.videoStartedAt : 0L, (14847 & 8192) != 0 ? adsData.itemPosition : null, (14847 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? adsData.htmlContent : null), getmCustomAction(), null, 8, null);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item item, int position) {
        super.bindItem(item, position);
        cancelWebViewRenderTimeout();
        this.webViewOmState = WebViewOmState.NONE;
        this.currentItem = item;
        toString();
        Item item2 = this.currentItem;
        setGAData(item2 != null ? item2.getGaData() : null);
        if (item != null) {
            item.setParentPosition(getGAData());
        }
        checkAdsDspAndHandle(this.currentItem);
    }

    public final boolean checkDomainsInHashMap(Item item, String html, Object domainHashset) {
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            Set<String> setExtractDomainsFromSrcAttributes = UrlUtils.extractDomainsFromSrcAttributes(html);
            Objects.toString(setExtractDomainsFromSrcAttributes);
            boolean z10 = true;
            if (setExtractDomainsFromSrcAttributes.isEmpty()) {
                return true;
            }
            if (domainHashset != null && (domainHashset instanceof ArrayList) && !((ArrayList) domainHashset).isEmpty()) {
                for (String str : setExtractDomainsFromSrcAttributes) {
                    if (!CollectionsKt.contains((Iterable) domainHashset, str)) {
                        fireCustomEventFailure$default(this, item, str + GAUtil.DOMAIN_NOT_WHITELISTED, null, GAUtil.IFRAME_RENDERING_ERROR, 4, null);
                        z10 = false;
                    }
                }
                return z10;
            }
            Iterator<String> it2 = setExtractDomainsFromSrcAttributes.iterator();
            while (it2.hasNext()) {
                fireCustomEventFailure$default(this, item, it2.next() + GAUtil.DOMAIN_NOT_WHITELISTED, null, GAUtil.IFRAME_RENDERING_ERROR, 4, null);
            }
            return false;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final void fireGAImpression() {
        Gson gson = new Gson();
        Item item = this.currentItem;
        gson.toJson(item != null ? item.getMdisplaymetadata() : null);
        Item itemCheckIfAdsDataCopyRequire = checkIfAdsDataCopyRequire(this.currentItem);
        if (itemCheckIfAdsDataCopyRequire == null) {
            itemCheckIfAdsDataCopyRequire = this.currentItem;
        }
        new Gson().toJson(itemCheckIfAdsDataCopyRequire != null ? itemCheckIfAdsDataCopyRequire.getMdisplaymetadata() : null);
        if (itemCheckIfAdsDataCopyRequire != null) {
            handleGAImpression(itemCheckIfAdsDataCopyRequire, getPosition());
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void fireOmAdsPromotionImpression(Item item, int position) {
        if (item == null) {
            return;
        }
        AdsSignalEventLogger.Companion.SfImpressionType sfImpressionTypeResolveSfImpressionType = OmFlowResolver.INSTANCE.resolveSfImpressionType(item);
        int i10 = WhenMappings.$EnumSwitchMapping$1[sfImpressionTypeResolveSfImpressionType.ordinal()];
        android.view.View view = null;
        if (i10 == 1) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[this.webViewOmState.ordinal()];
            if (i11 == 1) {
                view = this.webView;
            } else if (i11 == 2) {
                view = this.binding.avatar;
            } else if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (i10 == 2) {
            view = this.binding.avatar;
        } else if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (view == null) {
            WebViewOmState webViewOmState = this.webViewOmState;
            sfImpressionTypeResolveSfImpressionType.toString();
            Objects.toString(webViewOmState);
        } else if (sfImpressionTypeResolveSfImpressionType == AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY && this.webViewOmState == WebViewOmState.FAILED) {
            submitNativeBannerOmFallback(item, view);
        } else {
            SfAdsManager.INSTANCE.submitItemForSfOmSDK(view, item, getmCustomAction());
        }
    }

    public final LytIframeBannerBinding getBinding() {
        return this.binding;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        SFImageView avatar = this.binding.avatar;
        Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
        return avatar;
    }

    public final SFHandler getSfHandler() {
        return this.sfHandler;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleDeepLink(Item item, int position) {
        HashMap<Object, Object> stateMap;
        Item item2 = this.currentItem;
        if (item2 == null || (stateMap = item2.getStateMap()) == null || !stateMap.containsKey(SFConstants.WEBVIEW_RENDERING_FAILED) || (item != null && item.getFetchProgrammatic())) {
            super.handleDeepLink(item, position);
            return;
        }
        Item item3 = this.currentItem;
        if (item3 != null) {
            fireRenderingFailedClickEvent(item3);
        }
        Item item4 = this.currentItem;
        if (item4 != null) {
            item4.getmId();
        }
        DeeplLinkHandler.INSTANCE.fireDeeplinkWithoutGA(item, position, CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), getmCustomAction()));
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        toString();
        super.onViewAttachedToWindow(holder, view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        toString();
        cancelWebViewRenderTimeout();
        super.onViewDetachedFromWindow(holder, view);
    }

    @Override // net.one97.storefront.client.internal.SFIFrameWebViewInterface
    public void onWebViewLinkClicked(Item item, int pos, String url) {
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        androidx.lifecycle.O5Z56VT6 o5z56vt6EszJ2B0a;
        Intrinsics.checkNotNullParameter(url, "url");
        if (getmCustomAction() == null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new AnonymousClass2(item, pos, url, null), 3, null);
            return;
        }
        CustomAction customAction = getmCustomAction();
        if (customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null || (o5z56vt6EszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(lifeCycleOwner)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new C28001(item, pos, url, null), 3, null);
    }

    @Override // net.one97.storefront.client.internal.SFIFrameWebViewInterface
    public void onWebViewPageFinished() {
        HashMap<Object, Object> stateMap;
        HashMap<Object, Object> stateMap2;
        cancelWebViewRenderTimeout();
        Item item = this.currentItem;
        if (item != null && (stateMap2 = item.getStateMap()) != null) {
            stateMap2.put(SFConstants.WEBVIEW_CALLBACK_RECEIVED, Boolean.TRUE);
        }
        this.webViewOmState = WebViewOmState.SUCCESS;
        Item item2 = this.currentItem;
        if (item2 == null || (stateMap = item2.getStateMap()) == null || !stateMap.containsKey(SFConstants.WEBVIEW_RENDERING_FAILED)) {
            fireGAImpression();
            return;
        }
        Item item3 = this.currentItem;
        if (item3 != null) {
            item3.getmId();
        }
    }

    @Override // net.one97.storefront.client.internal.SFIFrameWebViewInterface
    public void onWebViewPageStarted() {
        HashMap<Object, Object> stateMap;
        cancelWebViewRenderTimeout();
        Item item = this.currentItem;
        if (item != null && (stateMap = item.getStateMap()) != null) {
            stateMap.put(SFConstants.WEBVIEW_CALLBACK_RECEIVED, Boolean.TRUE);
        }
        this.webViewOmState = WebViewOmState.SUCCESS;
        fireGAImpression();
    }

    @Override // net.one97.storefront.client.internal.SFIFrameWebViewInterface
    public void onWebViewReceivedError() {
        HashMap<Object, Object> stateMap;
        HashMap<Object, Object> stateMap2;
        HashMap<Object, Object> stateMap3;
        HashMap<Object, Object> stateMap4;
        cancelWebViewRenderTimeout();
        int i10 = WhenMappings.$EnumSwitchMapping$2[SFUtils.INSTANCE.checkBannerCase(this.currentItem).ordinal()];
        if (i10 == 1) {
            Item item = this.currentItem;
            if (item != null && (stateMap = item.getStateMap()) != null) {
                stateMap.put(SFConstants.WEBVIEW_RENDERING_FAILED, Boolean.TRUE);
            }
            Item item2 = this.currentItem;
            if (item2 != null) {
                fireCustomEventFailure$default(this, item2, GAUtil.IFRAME_SESSION_RENDERING_FAILED, null, GAUtil.IFRAME_RENDERING_ERROR, 4, null);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        this.webViewOmState = WebViewOmState.FAILED;
        Item item3 = this.currentItem;
        Object obj = (item3 == null || (stateMap4 = item3.getStateMap()) == null) ? null : stateMap4.get(SFConstants.AD_HANDED_TO_WEBVIEW_TIME);
        if ((obj instanceof Long ? (Long) obj : null) != null) {
            System.currentTimeMillis();
        }
        Item item4 = this.currentItem;
        if (item4 != null) {
            item4.getmId();
        }
        Item item5 = this.currentItem;
        if (item5 != null && (stateMap3 = item5.getStateMap()) != null) {
            stateMap3.put(SFConstants.WEBVIEW_CALLBACK_RECEIVED, Boolean.TRUE);
        }
        Item item6 = this.currentItem;
        if (item6 != null && (stateMap2 = item6.getStateMap()) != null) {
            stateMap2.put(SFConstants.WEBVIEW_RENDERING_FAILED, Boolean.TRUE);
        }
        Item item7 = this.currentItem;
        if (item7 != null) {
            fireCustomEventFailure(item7, GAUtil.PROGRAMMATIC_ADS_RENDERING_FAILED, GAUtil.RENDERING_FAILED_WEBVIEW_ERROR, GAUtil.PROGRAMMATIC_ADS_RENDERING);
            firePromotionImpressionOnProgrammaticFailureIfNeeded(item7);
        }
    }

    @Override // net.one97.storefront.client.internal.SFIFrameWebViewInterface
    public void onWebViewStateChanged(Item item, boolean shouldShow) {
        SFIFrameWebview sFIFrameWebview = this.webView;
        if (sFIFrameWebview != null) {
            if (shouldShow) {
                sFIFrameWebview.setVisibility(0);
            } else {
                sFIFrameWebview.setVisibility(8);
            }
        }
    }

    @Override // net.one97.storefront.client.internal.SFIFrameWebViewInterface
    public void onWebViewTouchIntercepted() {
        Objects.toString(this.sfHandler);
        SFHandler sFHandler = this.sfHandler;
        if (sFHandler != null) {
            sFHandler.stopHandler();
        }
    }

    public final void updateView(View newView) {
        View view = this.view;
        if (view != null) {
            view.isCacheResponse();
        }
        if (newView != null) {
            newView.isCacheResponse();
        }
        this.view = newView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFIFrameVH(LytIframeBannerBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, View view) {
        this(binding, iGAHandlerListener, customAction, view, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
    }
}
