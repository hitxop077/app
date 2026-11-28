package net.one97.storefront.view.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.client.internal.InterstitialFluxAction;
import net.one97.storefront.client.internal.InterstitialFluxManager;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.databinding.ActivityFloatingInterstetialBinding;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SFWidgetUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0089\u0001\u008a\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J+\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ;\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0!2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0005J\u0013\u0010)\u001a\u00020\u0006*\u00020(H\u0002¢\u0006\u0004\b)\u0010*J'\u00100\u001a\u00020\t2\u0006\u0010+\u001a\u00020(2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J/\u00103\u001a\u00020\t2\u0006\u0010+\u001a\u00020(2\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00104J'\u00107\u001a\u00020\t2\u0006\u0010+\u001a\u00020(2\u0006\u0010-\u001a\u00020,2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\t2\u0006\u0010+\u001a\u00020(2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b9\u0010:J1\u0010>\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010.2\u0006\u0010=\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010?J\u001a\u0010B\u001a\u0004\u0018\u00010.2\u0006\u0010A\u001a\u00020@H\u0082@¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010\u0005J\u001f\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010J\u001a\u00020.H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020\u0006H\u0011¢\u0006\u0004\bM\u0010\bJ\u0017\u0010S\u001a\u00020\u00062\u0006\u0010P\u001a\u00020OH\u0011¢\u0006\u0004\bQ\u0010RJ\u0019\u0010V\u001a\u00020\t2\b\u0010P\u001a\u0004\u0018\u00010OH\u0001¢\u0006\u0004\bT\u0010UJ\u000f\u0010X\u001a\u00020\tH\u0001¢\u0006\u0004\bW\u0010\u0005J\u0019\u0010[\u001a\u00020\t2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0014¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\tH\u0014¢\u0006\u0004\b]\u0010\u0005J\u000f\u0010^\u001a\u00020\tH\u0014¢\u0006\u0004\b^\u0010\u0005J\u000f\u0010_\u001a\u00020\tH\u0016¢\u0006\u0004\b_\u0010\u0005J\u000f\u0010`\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010\bJ\u000f\u0010a\u001a\u00020\tH\u0016¢\u0006\u0004\ba\u0010\u0005J\u000f\u0010b\u001a\u00020\tH\u0014¢\u0006\u0004\bb\u0010\u0005J\u000f\u0010c\u001a\u00020\tH\u0016¢\u0006\u0004\bc\u0010\u0005J\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020.8\u0002X\u0082D¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020.8\u0002X\u0082D¢\u0006\u0006\n\u0004\bl\u0010kR\"\u0010n\u001a\u00020m8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR>\u0010v\u001a\u001e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0tj\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.`u8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u0014\u0010|\u001a\u00020.8\u0002X\u0082D¢\u0006\u0006\n\u0004\b|\u0010kR\u0016\u0010}\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010~R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u007fR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\"\u0010\u0084\u0001\u001a\u000b\u0012\u0004\u0012\u00020O\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008b\u0001"}, d2 = {"Lnet/one97/storefront/view/activity/FloatingInterstitialActivity;", "Lnet/one97/storefront/view/activity/BaseInterstitialActivity;", "Lnet/one97/storefront/client/internal/InterstitialFluxAction;", "Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;", "<init>", "()V", "", "isLaunchHostFinished", "()Z", "", "startHostFinishWatcher", "stopHostFinishWatcher", "Landroidx/constraintlayout/widget/RFQ3AA8;", "constraintSet", "", "verticalPercent", "horizontalPercent", "setGuidelinePercentsOnConstraintSet", "(Landroidx/constraintlayout/widget/RFQ3AA8;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setGuidelinePercentsOnViews", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "bottomOffsetPx", "marginHorizontalPx", "applyBannerLayout", "(IIII)V", "hasXPerc", "hasYPerc", "applyPercentOnlyLayout", "(ZZII)V", "screenWidth", "widthPerc", "", "aspectRatio", "Lkotlin/Pair;", "calculateBannerSize", "(IIID)Lkotlin/Pair;", "cmsDp", "toLayoutPxFromCmsDp", "(I)I", "enableTouchPassThrough", "Lnet/one97/storefront/modal/sfcommon/Item;", "useLottieBanner", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$InterstitialGAHandler;", "gaHandler", "", "bannerDescription", "loadImageBanner", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$InterstitialGAHandler;Ljava/lang/String;)V", "lottieLoop", "loadLottieBanner", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$InterstitialGAHandler;ZLjava/lang/String;)V", "Landroid/view/View;", "omSdkView", "fireBannerImpression", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$InterstitialGAHandler;Landroid/view/View;)V", "onBannerClicked", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$InterstitialGAHandler;)V", "closeButton", "viewImageUrl", "allowInteraction", "initViews", "(ZLjava/lang/String;ZZ)V", "Landroid/content/Context;", "context", "getRequestId", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logPopupDismissed", "releaseLottieBanner", "isPresentInCache", "isPresentInNetwork", "dismissViewAndRemoveVerticalData", "(ZZ)V", GAUtil.EVENT, "sendCustomEvent", "(Ljava/lang/String;)V", "isPassThroughMode$storefront_release", "isPassThroughMode", "Landroid/app/Activity;", "host", "isBoundToHost$storefront_release", "(Landroid/app/Activity;)Z", "isBoundToHost", "bindLaunchHostForTest$storefront_release", "(Landroid/app/Activity;)V", "bindLaunchHostForTest", "finishImmediately$storefront_release", "finishImmediately", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onBackPressed", "isDismissible", "finish", "onDestroy", "dismissISView", "Landroidx/lifecycle/RkdvoZ;", "getLifeCycleOwner", "()Landroidx/lifecycle/RkdvoZ;", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "fluxManager", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "DEEPLINK", "Ljava/lang/String;", "HTTP", "Lnet/one97/storefront/databinding/ActivityFloatingInterstetialBinding;", "binding", "Lnet/one97/storefront/databinding/ActivityFloatingInterstetialBinding;", "getBinding", "()Lnet/one97/storefront/databinding/ActivityFloatingInterstetialBinding;", "setBinding", "(Lnet/one97/storefront/databinding/ActivityFloatingInterstetialBinding;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "properties", "Ljava/util/HashMap;", "getProperties", "()Ljava/util/HashMap;", "setProperties", "(Ljava/util/HashMap;)V", RkpDetection.RKP_TAG, "backButtonPressedByUser", "Z", "Lnet/one97/storefront/modal/sfcommon/Item;", "Landroid/view/Choreographer$FrameCallback;", "hostFinishFrameCallback", "Landroid/view/Choreographer$FrameCallback;", "Ljava/lang/ref/WeakReference;", "launchHost", "Ljava/lang/ref/WeakReference;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "sfCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Companion", "InterstitialGAHandler", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FloatingInterstitialActivity extends BaseInterstitialActivity implements InterstitialFluxAction, LifeCycleModelListener {
    private static volatile WeakReference<Activity> pendingLaunchHost;
    protected ActivityFloatingInterstetialBinding binding;
    private Choreographer.FrameCallback hostFinishFrameCallback;
    private Item item;
    private WeakReference<Activity> launchHost;
    protected HashMap<String, String> properties;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<WeakReference<FloatingInterstitialActivity>> activeInstances = new ArrayList();
    private final InterstitialFluxManager fluxManager = new InterstitialFluxManager(this);
    private final String DEEPLINK = "paytmmp";
    private final String HTTP = "http";
    private final String TAG = "FloatingInterstitialActivity";
    private boolean backButtonPressedByUser = true;
    private boolean allowInteraction = true;
    private final CustomAction sfCustomAction = new CustomAction.Builder().hostLifeCycleOwnerListener(this).setISFContainerDataProvider(new FloatingInterstitialActivity$sfCustomAction$1()).build();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0007J\u0010\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007J\u0015\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H\u0001¢\u0006\u0002\b\u0013J\r\u0010\u0014\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\u0015J\r\u0010\u0016\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\u0017J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0001¢\u0006\u0002\b\u001aR\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$Companion;", "", "<init>", "()V", "activeInstances", "", "Ljava/lang/ref/WeakReference;", "Lnet/one97/storefront/view/activity/FloatingInterstitialActivity;", "pendingLaunchHost", "Landroid/app/Activity;", "setLaunchHost", "", "host", "takePendingLaunchHost", "registerInstance", "instance", "unregisterInstance", "dismissForHost", "takePendingLaunchHostForTest", "takePendingLaunchHostForTest$storefront_release", "resetPendingLaunchHostForTest", "resetPendingLaunchHostForTest$storefront_release", "resetActiveInstancesForTest", "resetActiveInstancesForTest$storefront_release", "registerBoundInstanceForTest", SFWidgetFactory.TYPE_INTERSTETIAL, "registerBoundInstanceForTest$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean dismissForHost$lambda$6$lambda$4(WeakReference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.get() == null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void registerInstance(FloatingInterstitialActivity instance) {
            synchronized (FloatingInterstitialActivity.activeInstances) {
                CollectionsKt.removeAll(FloatingInterstitialActivity.activeInstances, new Function1() { // from class: net.one97.storefront.view.activity.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(FloatingInterstitialActivity.Companion.registerInstance$lambda$1$lambda$0((WeakReference) obj));
                    }
                });
                FloatingInterstitialActivity.activeInstances.add(new WeakReference(instance));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean registerInstance$lambda$1$lambda$0(WeakReference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.get() == null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WeakReference<Activity> takePendingLaunchHost() {
            WeakReference<Activity> weakReference = FloatingInterstitialActivity.pendingLaunchHost;
            FloatingInterstitialActivity.pendingLaunchHost = null;
            return weakReference;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void unregisterInstance(final FloatingInterstitialActivity instance) {
            synchronized (FloatingInterstitialActivity.activeInstances) {
                CollectionsKt.removeAll(FloatingInterstitialActivity.activeInstances, new Function1() { // from class: net.one97.storefront.view.activity.VVpVRy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(FloatingInterstitialActivity.Companion.unregisterInstance$lambda$3$lambda$2(instance, (WeakReference) obj));
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean unregisterInstance$lambda$3$lambda$2(FloatingInterstitialActivity floatingInterstitialActivity, WeakReference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.get() == null || it2.get() == floatingInterstitialActivity;
        }

        @JvmStatic
        public final void dismissForHost(Activity host) {
            ArrayList arrayList;
            if (host == null) {
                return;
            }
            synchronized (FloatingInterstitialActivity.activeInstances) {
                CollectionsKt.removeAll(FloatingInterstitialActivity.activeInstances, new Function1() { // from class: net.one97.storefront.view.activity.Bv3FS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(FloatingInterstitialActivity.Companion.dismissForHost$lambda$6$lambda$4((WeakReference) obj));
                    }
                });
                List list = FloatingInterstitialActivity.activeInstances;
                arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    FloatingInterstitialActivity floatingInterstitialActivity = (FloatingInterstitialActivity) ((WeakReference) it2.next()).get();
                    if (floatingInterstitialActivity != null) {
                        arrayList.add(floatingInterstitialActivity);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                FloatingInterstitialActivity floatingInterstitialActivity2 = (FloatingInterstitialActivity) obj;
                if (floatingInterstitialActivity2.isPassThroughMode$storefront_release() && floatingInterstitialActivity2.isBoundToHost$storefront_release(host) && !floatingInterstitialActivity2.isFinishing() && !floatingInterstitialActivity2.isDestroyed()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((FloatingInterstitialActivity) it3.next()).finishImmediately$storefront_release();
            }
        }

        @JvmStatic
        public final void registerBoundInstanceForTest$storefront_release(FloatingInterstitialActivity interstitial, Activity host) {
            Intrinsics.checkNotNullParameter(interstitial, "interstitial");
            Intrinsics.checkNotNullParameter(host, "host");
            interstitial.bindLaunchHostForTest$storefront_release(host);
            registerInstance(interstitial);
        }

        @JvmStatic
        public final void resetActiveInstancesForTest$storefront_release() {
            synchronized (FloatingInterstitialActivity.activeInstances) {
                FloatingInterstitialActivity.activeInstances.clear();
                Unit unit = Unit.INSTANCE;
            }
        }

        @JvmStatic
        public final void resetPendingLaunchHostForTest$storefront_release() {
            FloatingInterstitialActivity.pendingLaunchHost = null;
        }

        @JvmStatic
        public final void setLaunchHost(Activity host) {
            Intrinsics.checkNotNullParameter(host, "host");
            FloatingInterstitialActivity.pendingLaunchHost = new WeakReference(host);
        }

        @JvmStatic
        public final WeakReference<Activity> takePendingLaunchHostForTest$storefront_release() {
            return takePendingLaunchHost();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/storefront/view/activity/FloatingInterstitialActivity$InterstitialGAHandler;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "getScreenName", "", "getVerticalID", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InterstitialGAHandler extends StoreFrontGAHandler {
        public static final int $stable = 8;
        private final Item item;

        public InterstitialGAHandler(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            item.setmIsFollowing(Boolean.TRUE);
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            String screenName = this.item.getScreenName();
            return screenName == null ? "" : screenName;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            String verticalId = this.item.getVerticalId();
            return verticalId == null ? "" : verticalId;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.activity.FloatingInterstitialActivity$getRequestId$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.activity.FloatingInterstitialActivity$getRequestId$2", f = "FloatingInterstitialActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SfAdsManager.INSTANCE.getRequestId(this.$context);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void applyBannerLayout(int bottomOffsetPx, int marginHorizontalPx, int verticalPercent, int horizontalPercent) {
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8;
        boolean z10;
        boolean z11 = bottomOffsetPx != -1;
        boolean z12 = marginHorizontalPx != -1;
        boolean z13 = verticalPercent != -1;
        boolean z14 = horizontalPercent != -1;
        if (!z11 && !z12) {
            if (!z13 || !z14) {
                applyPercentOnlyLayout(z13, z14, verticalPercent, horizontalPercent);
                return;
            }
            float f10 = 100;
            getBinding().guidelineHorizontal.setGuidelinePercent(horizontalPercent / f10);
            getBinding().guidelineVertical.setGuidelinePercent(verticalPercent / f10);
            return;
        }
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa9.mTWLV(getBinding().clRoot);
        int id2 = getBinding().bannerContainer.getId();
        if (z12) {
            rfq3aa9.uYRSwDm(id2, 6);
            rfq3aa9.uYRSwDm(id2, 7);
            rfq3aa9.oyaOvpOs(id2, 6, 0, 6, marginHorizontalPx);
            rfq3aa9.oyaOvpOs(id2, 7, 0, 7, marginHorizontalPx);
        } else if (z13) {
            rfq3aa9.uYRSwDm(id2, 6);
            rfq3aa9.uYRSwDm(id2, 7);
            rfq3aa9.oyaOvpOs(id2, 6, getBinding().guidelineVertical.getId(), 6, 0);
        } else {
            rfq3aa9.uYRSwDm(id2, 6);
            rfq3aa9.uYRSwDm(id2, 7);
            rfq3aa9.oyaOvpOs(id2, 6, 0, 6, 0);
            rfq3aa9.oyaOvpOs(id2, 7, 0, 7, 0);
            rfq3aa9.kOOHmYh(id2, 0.5f);
        }
        if (z11) {
            rfq3aa9.uYRSwDm(id2, 3);
            z10 = z13;
            rfq3aa9.oyaOvpOs(id2, 4, 0, 4, bottomOffsetPx);
            rfq3aa8 = rfq3aa9;
        } else {
            rfq3aa8 = rfq3aa9;
            z10 = z13;
            if (z14) {
                rfq3aa8.oyaOvpOs(id2, 3, getBinding().guidelineHorizontal.getId(), 3, 0);
                rfq3aa8.uYRSwDm(id2, 4);
            } else {
                rfq3aa8.oyaOvpOs(id2, 3, 0, 3, 0);
                rfq3aa8.oyaOvpOs(id2, 4, 0, 4, 0);
                rfq3aa8.htsFy(id2, 0.5f);
            }
        }
        Integer numValueOf = null;
        Integer numValueOf2 = (z11 || !z14) ? null : Integer.valueOf(horizontalPercent);
        if (z10 && !z12) {
            numValueOf = Integer.valueOf(verticalPercent);
        }
        setGuidelinePercentsOnConstraintSet(rfq3aa8, numValueOf, numValueOf2);
        rfq3aa8.rjljd6i(getBinding().clRoot);
        setGuidelinePercentsOnViews(numValueOf, numValueOf2);
    }

    private final void applyPercentOnlyLayout(boolean hasXPerc, boolean hasYPerc, int verticalPercent, int horizontalPercent) {
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(getBinding().clRoot);
        int id2 = getBinding().bannerContainer.getId();
        if (hasXPerc) {
            rfq3aa8.uYRSwDm(id2, 6);
            rfq3aa8.uYRSwDm(id2, 7);
            rfq3aa8.oyaOvpOs(id2, 6, getBinding().guidelineVertical.getId(), 6, 0);
            rfq3aa8.uYRSwDm(id2, 7);
        } else {
            rfq3aa8.oyaOvpOs(id2, 6, 0, 6, 0);
            rfq3aa8.oyaOvpOs(id2, 7, 0, 7, 0);
            rfq3aa8.kOOHmYh(id2, 0.5f);
        }
        if (hasYPerc) {
            rfq3aa8.uYRSwDm(id2, 3);
            rfq3aa8.oyaOvpOs(id2, 3, getBinding().guidelineHorizontal.getId(), 3, 0);
            rfq3aa8.uYRSwDm(id2, 4);
        } else {
            rfq3aa8.oyaOvpOs(id2, 3, 0, 3, 0);
            rfq3aa8.oyaOvpOs(id2, 4, 0, 4, 0);
            rfq3aa8.htsFy(id2, 0.5f);
        }
        setGuidelinePercentsOnConstraintSet(rfq3aa8, hasXPerc ? Integer.valueOf(verticalPercent) : null, hasYPerc ? Integer.valueOf(horizontalPercent) : null);
        rfq3aa8.rjljd6i(getBinding().clRoot);
        setGuidelinePercentsOnViews(hasXPerc ? Integer.valueOf(verticalPercent) : null, hasYPerc ? Integer.valueOf(horizontalPercent) : null);
    }

    private final Pair<Integer, Integer> calculateBannerSize(int screenWidth, int marginHorizontalPx, int widthPerc, double aspectRatio) {
        int i10;
        double d10;
        if (marginHorizontalPx != -1) {
            i10 = screenWidth - (marginHorizontalPx * 2);
        } else {
            i10 = widthPerc != -1 ? (screenWidth * widthPerc) / 100 : (screenWidth * 50) / 100;
        }
        if (((int) aspectRatio) == -1 || aspectRatio <= 0.0d) {
            d10 = i10;
            aspectRatio = 1.0d;
        } else {
            d10 = i10;
        }
        return new Pair<>(Integer.valueOf(i10), Integer.valueOf((int) (d10 / aspectRatio)));
    }

    @JvmStatic
    public static final void dismissForHost(Activity activity) {
        INSTANCE.dismissForHost(activity);
    }

    private final void dismissViewAndRemoveVerticalData(boolean isPresentInCache, boolean isPresentInNetwork) {
        if (isPresentInCache) {
            SFCacheUtils.INSTANCE.removeVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE);
        }
        if (isPresentInNetwork) {
            SFCacheUtils.INSTANCE.removeVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK);
        }
    }

    private final void enableTouchPassThrough() {
        getWindow().addFlags(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireBannerImpression(Item item, InterstitialGAHandler gaHandler, View omSdkView) {
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.logHomeHawkeyeLogging()) {
            item.getParentType();
            String parentType = item.getParentType();
            String adRequestId = item.getAdRequestId();
            if (adRequestId == null) {
                adRequestId = "";
            }
            String str = item.getmId();
            if (str == null) {
                str = "";
            }
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.POPUP_SHOWN, parentType, SFUtils.getDetails$default(sFUtils, null, adRequestId, str, 1, null), null, 8, null);
        }
        if (getIntent().hasExtra(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION)) {
            item.getmId();
            HashMap<Object, Object> stateMap = item.getStateMap();
            if (stateMap != null) {
                stateMap.put(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, Boolean.TRUE);
            }
            item.setEventLabel2GA(SFConstants.RESUBMITTED_RELAUNCH);
        }
        gaHandler.fireImpression(item, 0);
        SfAdsManager.INSTANCE.submitItemForSfOmSDK(omSdkView, item, this.sfCustomAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getRequestId(Context context, Continuation<? super String> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(context, null), continuation);
    }

    private final void initViews(boolean closeButton, String viewImageUrl, boolean allowInteraction, boolean lottieLoop) {
        Item item;
        if (!getIntent().hasExtra(SFConstants.ISV_AD_ITEM)) {
            return;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra(SFConstants.ISV_AD_ITEM);
        Item item2 = serializableExtra instanceof Item ? (Item) serializableExtra : null;
        if (item2 == null) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            sFUtils.logEventToHawkeye(null, "Failure Reason : Invalid or missing ISV_AD_ITEM in intent");
            sFUtils.fireCustomEventForSFPopup(null, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.SF_EXCEPTION_OCCURRED);
            finish();
            return;
        }
        this.item = item2;
        item2.getmId();
        SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
        Object verticalData = companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE);
        Object verticalData2 = companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK);
        Objects.toString(verticalData);
        Objects.toString(verticalData2);
        if (item2.getmId() != null) {
            boolean zEquals = item2.getmId().equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE));
            boolean zEquals2 = item2.getmId().equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK));
            if (zEquals || zEquals2) {
                dismissISView();
                return;
            }
        }
        FrameLayout bannerContainer = getBinding().bannerContainer;
        Intrinsics.checkNotNullExpressionValue(bannerContainer, "bannerContainer");
        HomeRevampV3.applyInterstitialAllCorners(bannerContainer);
        try {
            item = item2;
            try {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), new FloatingInterstitialActivity$initViews$lambda$13$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T, this), null, new FloatingInterstitialActivity$initViews$1$1(this, allowInteraction, item, new InterstitialGAHandler(item2), lottieLoop, closeButton, viewImageUrl, null), 2, null);
            } catch (Exception e10) {
                e = e10;
                e.getMessage();
                LogUtils.printStackTrace(e);
                SFUtils sFUtils2 = SFUtils.INSTANCE;
                sFUtils2.logEventToHawkeye(item, "Failure Reason : got exception while launching Activity " + e.getMessage());
                sFUtils2.fireCustomEventForSFPopup(item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.SF_EXCEPTION_OCCURRED);
            }
        } catch (Exception e11) {
            e = e11;
            item = item2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLaunchHostFinished() {
        WeakReference<Activity> weakReference = this.launchHost;
        Activity activity = weakReference != null ? weakReference.get() : null;
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadImageBanner(final Item item, final InterstitialGAHandler gaHandler, String bannerDescription) {
        getBinding().ivAdvertisement.setContentDescription(bannerDescription);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), getIntent().getStringExtra(SFConstants.ISV_IMG_URL), null, 2, null).gbFHS2(getBinding().ivAdvertisement, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.activity.FloatingInterstitialActivity.loadImageBanner.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exception) {
                String unused = FloatingInterstitialActivity.this.TAG;
                SFUtils sFUtils = SFUtils.INSTANCE;
                sFUtils.logEventToHawkeye(item, "Failure Reason : Image download failed after opening Activity");
                sFUtils.fireCustomEventForSFPopup(item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.IMAGE_LOADING_FAILED);
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                FloatingInterstitialActivity floatingInterstitialActivity = FloatingInterstitialActivity.this;
                Item item2 = item;
                InterstitialGAHandler interstitialGAHandler = gaHandler;
                SFBaseImageView ivAdvertisement = floatingInterstitialActivity.getBinding().ivAdvertisement;
                Intrinsics.checkNotNullExpressionValue(ivAdvertisement, "ivAdvertisement");
                floatingInterstitialActivity.fireBannerImpression(item2, interstitialGAHandler, ivAdvertisement);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0018 A[PHI: r0
  0x0018: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v7 java.lang.String) binds: [B:14:0x0024, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    public final void loadLottieBanner(final Item item, final InterstitialGAHandler gaHandler, boolean lottieLoop, String bannerDescription) {
        String str;
        String stringExtra = getIntent().getStringExtra(SFConstants.ISV_LOTTIE_URL);
        if (stringExtra == null) {
            stringExtra = item.getVideoUrl();
            if (stringExtra != null || StringsKt.isBlank(stringExtra)) {
                str = null;
            } else {
                str = stringExtra;
            }
        } else {
            if (StringsKt.isBlank(stringExtra)) {
                stringExtra = null;
            }
            if (stringExtra == null) {
                stringExtra = item.getVideoUrl();
                if (stringExtra != null) {
                }
                str = null;
            } else {
                str = stringExtra;
            }
        }
        if (str == null || StringsKt.isBlank(str)) {
            finish();
            return;
        }
        final LottieAnimationView lottieAdvertisement = getBinding().lottieAdvertisement;
        Intrinsics.checkNotNullExpressionValue(lottieAdvertisement, "lottieAdvertisement");
        lottieAdvertisement.setContentDescription(bannerDescription);
        FloatingInterstitialLottieLoader.play(lottieAdvertisement, this, str, lottieLoop, new BooleanSupplier() { // from class: net.one97.storefront.view.activity.XbU7b
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                return FloatingInterstitialActivity.loadLottieBanner$lambda$8(this.eszJ2B0a);
            }
        }, new Runnable() { // from class: net.one97.storefront.view.activity.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.fireBannerImpression(item, gaHandler, lottieAdvertisement);
            }
        }, new Consumer() { // from class: net.one97.storefront.view.activity.GU39Hcg
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FloatingInterstitialActivity.loadLottieBanner$lambda$10(item, this, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadLottieBanner$lambda$10(Item item, FloatingInterstitialActivity floatingInterstitialActivity, Throwable th2) {
        SFUtils sFUtils = SFUtils.INSTANCE;
        sFUtils.logEventToHawkeye(item, "Failure Reason : Lottie download failed after opening Activity");
        sFUtils.fireCustomEventForSFPopup(item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.IMAGE_LOADING_FAILED);
        if (floatingInterstitialActivity.isFinishing() || floatingInterstitialActivity.isDestroyed()) {
            return;
        }
        floatingInterstitialActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadLottieBanner$lambda$8(FloatingInterstitialActivity floatingInterstitialActivity) {
        return (floatingInterstitialActivity.isFinishing() || floatingInterstitialActivity.isDestroyed()) ? false : true;
    }

    private final void logPopupDismissed() {
        String adRequestId;
        String str;
        Item item = this.item;
        if (item != null) {
            item.getParentType();
        }
        if (this.backButtonPressedByUser) {
            sendCustomEvent(SFConstants.DEVICE_BACK_CLICKED);
        }
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.logHomeHawkeyeLogging()) {
            Item item2 = this.item;
            String parentType = item2 != null ? item2.getParentType() : null;
            Item item3 = this.item;
            if (item3 == null || (adRequestId = item3.getAdRequestId()) == null) {
                adRequestId = "";
            }
            Item item4 = this.item;
            if (item4 == null || (str = item4.getmId()) == null) {
                str = "";
            }
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.POPUP_DISMISSED, parentType, SFUtils.getDetails$default(sFUtils, null, adRequestId, str, 1, null), null, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBannerClicked(Item item, InterstitialGAHandler gaHandler) {
        String hostScheme;
        ISFCommunicationListener communicationListener;
        ISFCommunicationListener communicationListener2;
        ISFCommunicationListener communicationListener3;
        String stringExtra = getIntent().getStringExtra(SFConstants.ISV_CLICK_URL);
        gaHandler.onItemClick(item, 0);
        if (stringExtra != null && stringExtra.length() != 0) {
            SFArtifact sFArtifact = SFArtifact.getInstance();
            if (sFArtifact == null || (communicationListener3 = sFArtifact.getCommunicationListener()) == null || (hostScheme = communicationListener3.getHostScheme()) == null) {
                hostScheme = this.DEEPLINK;
            }
            if (StringsKt.startsWith$default(stringExtra, hostScheme, false, 2, (Object) null)) {
                SFArtifact sFArtifact2 = SFArtifact.getInstance();
                if (sFArtifact2 != null && (communicationListener2 = sFArtifact2.getCommunicationListener()) != null) {
                    communicationListener2.handleDeepLink(this, item);
                }
                setDeeplinkFired(true);
            } else if (StringsKt.startsWith$default(stringExtra, this.HTTP, false, 2, (Object) null)) {
                SFArtifact sFArtifact3 = SFArtifact.getInstance();
                if (sFArtifact3 != null && (communicationListener = sFArtifact3.getCommunicationListener()) != null) {
                    communicationListener.openTargetScreen(this, SFConstants.TargetScreenType.SCREEN_TYPE_EMBED, SFWidgetUtils.getTargetIntent(stringExtra));
                }
                setDeeplinkFired(true);
            }
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.activity.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                FloatingInterstitialActivity.onBannerClicked$lambda$11(this.njNibPNp);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBannerClicked$lambda$11(FloatingInterstitialActivity floatingInterstitialActivity) {
        if (floatingInterstitialActivity.isFinishing() || floatingInterstitialActivity.isDestroyed()) {
            return;
        }
        floatingInterstitialActivity.finishActivity();
    }

    private final void releaseLottieBanner() {
        if (this.binding != null) {
            LottieAnimationView lottieAdvertisement = getBinding().lottieAdvertisement;
            Intrinsics.checkNotNullExpressionValue(lottieAdvertisement, "lottieAdvertisement");
            FloatingInterstitialLottieLoader.cancel(lottieAdvertisement);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendCustomEvent(final String event) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.view.activity.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                FloatingInterstitialActivity.sendCustomEvent$lambda$21(this.njNibPNp, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendCustomEvent$lambda$21(FloatingInterstitialActivity floatingInterstitialActivity, String str) {
        String verticalName;
        Context context;
        ISFCommunicationListener communicationListener;
        Context context2;
        ISFCommunicationListener communicationListener2;
        String screenName;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        Item item = floatingInterstitialActivity.item;
        String str2 = "";
        if (item == null || (verticalName = item.getVerticalName()) == null) {
            verticalName = "";
        }
        map.put("vertical_name", verticalName);
        Item item2 = floatingInterstitialActivity.item;
        if (item2 != null && (screenName = item2.getScreenName()) != null) {
            str2 = screenName;
        }
        map.put("screenName", str2);
        map.put("event_action", str);
        map.put("event_label", str);
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact != null && (context2 = sFArtifact.getContext()) != null && (communicationListener2 = sFArtifact.getCommunicationListener()) != null) {
            map.put("is_dark", Boolean.valueOf(communicationListener2.isDarkThemeEnabled(context2)));
        }
        map.toString();
        SFArtifact sFArtifact2 = SFArtifact.getInstance();
        if (sFArtifact2 == null || (context = sFArtifact2.getContext()) == null || (communicationListener = sFArtifact2.getCommunicationListener()) == null) {
            return;
        }
        communicationListener.sendCustomEventWithMap("custom_event", map, context);
    }

    private final void setGuidelinePercentsOnConstraintSet(androidx.constraintlayout.widget.RFQ3AA8 constraintSet, Integer verticalPercent, Integer horizontalPercent) {
        if (verticalPercent != null) {
            constraintSet.jNLC3lHE(getBinding().guidelineVertical.getId(), verticalPercent.intValue() / 100.0f);
        }
        if (horizontalPercent != null) {
            constraintSet.jNLC3lHE(getBinding().guidelineHorizontal.getId(), horizontalPercent.intValue() / 100.0f);
        }
    }

    private final void setGuidelinePercentsOnViews(Integer verticalPercent, Integer horizontalPercent) {
        if (verticalPercent != null) {
            getBinding().guidelineVertical.setGuidelinePercent(verticalPercent.intValue() / 100.0f);
        }
        if (horizontalPercent != null) {
            getBinding().guidelineHorizontal.setGuidelinePercent(horizontalPercent.intValue() / 100.0f);
        }
    }

    @JvmStatic
    public static final void setLaunchHost(Activity activity) {
        INSTANCE.setLaunchHost(activity);
    }

    private final void startHostFinishWatcher() {
        if (isPassThroughMode$storefront_release()) {
            stopHostFinishWatcher();
            Choreographer.FrameCallback frameCallback = new Choreographer.FrameCallback() { // from class: net.one97.storefront.view.activity.FloatingInterstitialActivity$startHostFinishWatcher$callback$1
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long frameTimeNanos) {
                    if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                        return;
                    }
                    if (!this.this$0.isLaunchHostFinished()) {
                        Choreographer.getInstance().postFrameCallback(this);
                    } else {
                        String unused = this.this$0.TAG;
                        this.this$0.finishImmediately$storefront_release();
                    }
                }
            };
            this.hostFinishFrameCallback = frameCallback;
            Choreographer.getInstance().postFrameCallback(frameCallback);
        }
    }

    private final void stopHostFinishWatcher() {
        Choreographer.FrameCallback frameCallback = this.hostFinishFrameCallback;
        if (frameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(frameCallback);
        }
        this.hostFinishFrameCallback = null;
    }

    private final int toLayoutPxFromCmsDp(int cmsDp) {
        if (cmsDp == -1) {
            return -1;
        }
        return p497q7.LNd998w.osx7Pl0E(cmsDp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean useLottieBanner(Item item) {
        String videoUrl = item.getVideoUrl();
        if (videoUrl != null && !StringsKt.isBlank(videoUrl)) {
            return true;
        }
        String stringExtra = getIntent().getStringExtra(SFConstants.ISV_LOTTIE_URL);
        return (stringExtra == null || StringsKt.isBlank(stringExtra)) ? false : true;
    }

    public final void bindLaunchHostForTest$storefront_release(Activity host) {
        this.launchHost = host != null ? new WeakReference<>(host) : null;
    }

    @Override // net.one97.storefront.client.internal.InterstitialFluxAction
    public void dismissISView() {
        Item item = this.item;
        if (item != null && item.getmId() != null) {
            String str = item.getmId();
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            boolean zEquals = str.equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE));
            boolean zEquals2 = item.getmId().equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK));
            if (zEquals || zEquals2) {
                dismissViewAndRemoveVerticalData(zEquals, zEquals2);
            }
        }
        releaseLottieBanner();
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final void finishImmediately$storefront_release() {
        View decorView;
        stopHostFinishWatcher();
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setVisibility(8);
        }
        finish();
        overridePendingTransition(0, 0);
    }

    public final ActivityFloatingInterstetialBinding getBinding() {
        ActivityFloatingInterstetialBinding activityFloatingInterstetialBinding = this.binding;
        if (activityFloatingInterstetialBinding != null) {
            return activityFloatingInterstetialBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final HashMap<String, String> getProperties() {
        HashMap<String, String> map = this.properties;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("properties");
        return null;
    }

    public boolean isBoundToHost$storefront_release(Activity host) {
        Intrinsics.checkNotNullParameter(host, "host");
        WeakReference<Activity> weakReference = this.launchHost;
        return (weakReference != null ? weakReference.get() : null) == host;
    }

    @Override // net.one97.storefront.view.activity.BaseInterstitialActivity
    public boolean isDismissible() {
        return true;
    }

    public boolean isPassThroughMode$storefront_release() {
        return !this.allowInteraction;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        releaseLottieBanner();
        if (isDismissible()) {
            super.onBackPressed();
            if (isFinishing()) {
                overridePendingTransition(R.anim.fade_out, R.anim.fade_out);
            }
            logPopupDismissed();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        boolean booleanExtra = getIntent().getBooleanExtra(SFConstants.IS_BG_ACTIVE, true);
        boolean booleanExtra2 = getIntent().getBooleanExtra(SFConstants.ALLOW_INTERACTION, true);
        this.allowInteraction = booleanExtra2;
        if (booleanExtra && booleanExtra2) {
            setTheme(net.one97.storefront.R.style.SFSBackGroundAdTheme);
        }
        super.onCreate(savedInstanceState);
        if (isPassThroughMode$storefront_release()) {
            Companion companion = INSTANCE;
            this.launchHost = companion.takePendingLaunchHost();
            companion.registerInstance(this);
        } else {
            INSTANCE.takePendingLaunchHost();
        }
        this.fluxManager.subscribe();
        boolean booleanExtra3 = getIntent().getBooleanExtra(SFConstants.CLOSE_BUTTON, true);
        int intExtra = getIntent().getIntExtra(SFConstants.X_PERC, -1);
        int intExtra2 = getIntent().getIntExtra(SFConstants.Y_PERC, -1);
        int intExtra3 = getIntent().getIntExtra(SFConstants.WIDTH_PERC, -1);
        double doubleExtra = getIntent().getDoubleExtra(SFConstants.ASPECT_RATIO, 0.0d);
        int intExtra4 = getIntent().getIntExtra(SFConstants.BOTTOM_OFFSET_PX, -1);
        int intExtra5 = getIntent().getIntExtra(SFConstants.MARGIN_HORIZONTAL_PX, -1);
        int layoutPxFromCmsDp = toLayoutPxFromCmsDp(intExtra4);
        int layoutPxFromCmsDp2 = toLayoutPxFromCmsDp(intExtra5);
        String stringExtra = getIntent().getStringExtra(SFConstants.VIEW_IMAGE_URL);
        setBinding(ActivityFloatingInterstetialBinding.inflate(getLayoutInflater()));
        setContentView(getBinding().getRoot());
        if (!this.allowInteraction) {
            enableTouchPassThrough();
            getBinding().getRoot().setFocusable(true);
            getBinding().getRoot().setFocusableInTouchMode(true);
            getBinding().getRoot().requestFocus();
        }
        applyBannerLayout(layoutPxFromCmsDp, layoutPxFromCmsDp2, intExtra, intExtra2);
        Pair<Integer, Integer> pairCalculateBannerSize = calculateBannerSize(getResources().getDisplayMetrics().widthPixels, layoutPxFromCmsDp2, intExtra3, doubleExtra);
        int iIntValue = pairCalculateBannerSize.component1().intValue();
        int iIntValue2 = pairCalculateBannerSize.component2().intValue();
        ViewGroup.LayoutParams layoutParams = getBinding().bannerContainer.getLayoutParams();
        layoutParams.width = iIntValue;
        layoutParams.height = iIntValue2;
        getBinding().bannerContainer.setLayoutParams(layoutParams);
        initViews(booleanExtra3, stringExtra, this.allowInteraction, getIntent().getBooleanExtra(SFConstants.LOOP, false));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        stopHostFinishWatcher();
        if (isPassThroughMode$storefront_release()) {
            this.launchHost = null;
            INSTANCE.unregisterInstance(this);
        }
        releaseLottieBanner();
        this.fluxManager.stopSubscribe();
        M7.U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // net.one97.storefront.view.activity.BaseInterstitialActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        stopHostFinishWatcher();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        startHostFinishWatcher();
        if (this.allowInteraction || this.binding == null) {
            return;
        }
        getBinding().getRoot().requestFocus();
    }

    public final void setBinding(ActivityFloatingInterstetialBinding activityFloatingInterstetialBinding) {
        Intrinsics.checkNotNullParameter(activityFloatingInterstetialBinding, "<set-?>");
        this.binding = activityFloatingInterstetialBinding;
    }

    public final void setProperties(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.properties = map;
    }

    @Override // net.one97.storefront.widgets.callback.LifeCycleModelListener
    public androidx.lifecycle.RkdvoZ getLifeCycleOwner() {
        return this;
    }
}
