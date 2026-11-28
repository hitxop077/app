package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytYoutubeVideoWidgetBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFYouTubeJSInterface;
import net.one97.storefront.utils.SFYouTubeJSInterfaceCallback;
import net.one97.storefront.utils.SFYoutubeWidgetUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 q2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001qB-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0019\u0010 \u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0019\u0010!\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b!\u0010\u001aJ\u0019\u0010\"\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u0019\u0010%\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J)\u0010*\u001a\u00020#2\u0006\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0016J\u000f\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010\u0016J\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010\u0016J\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u0016J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0016J\u0017\u00102\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u0002012\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b8\u0010\u001aJ!\u0010;\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b=\u0010<J\u001f\u0010A\u001a\u00020\u00102\u0006\u0010?\u001a\u00020>2\u0006\u00105\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010E\u001a\u00020\u00102\u0006\u0010C\u001a\u00020#2\b\u0010D\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u000201H\u0016¢\u0006\u0004\bG\u0010HJ'\u0010M\u001a\u00020\u00102\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020\u001bH\u0016¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010OR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010X\u001a\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010`R\u0016\u0010a\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0018\u0010o\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFYouTubeVideoWidgetViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/lifecycle/XR9Xco;", "Lnet/one97/storefront/utils/SFYouTubeJSInterfaceCallback;", "Lnet/one97/storefront/databinding/LytYoutubeVideoWidgetBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lnet/one97/storefront/databinding/LytYoutubeVideoWidgetBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;)V", "Landroid/webkit/WebView;", "webView", "", "setupWebView", "(Landroid/webkit/WebView;)V", "inflateWebViewImmediately", "()Landroid/webkit/WebView;", "scheduleWebViewInflation", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "loadPlaceholderImage", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "", "flag", "handleNoInternetVisibility", "(I)V", "loadYoutubeUrl", "handleNoInternetCase", "handleWebViewErrorCase", "handleErrorCaseUI", "", "startTime", "cueByIdWithStartTime", "(Ljava/lang/String;)V", "videoLink", "borderRadius", "accessibilityLabel", "getYoutubeIFrame", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "pauseVideo", "playVideo", "showPlayButton", "onVideoPause", "setupScrollInterception", "", "intercept", "(Z)V", "Landroid/view/MotionEvent;", GAUtil.EVENT, "isTouchWithinWebView", "(Landroid/view/MotionEvent;)Z", "doBinding", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "onViewAttachedToWindow", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/View;)V", "onViewDetachedFromWindow", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "eventType", H5BroadcastPlugin.KEY_EVENT_DATA, "onYouTubeEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "observeParentRV", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lnet/one97/storefront/databinding/LytYoutubeVideoWidgetBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "setGaListener", "(Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "videoId", "Ljava/lang/String;", "Lnet/one97/storefront/utils/SFYouTubeJSInterface;", "youTubeJSInterface", "Lnet/one97/storefront/utils/SFYouTubeJSInterface;", "Landroid/webkit/WebView;", "isWebViewInflated", "Z", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "inflationRunnable", "Ljava/lang/Runnable;", "Landroid/graphics/Bitmap;", "blackBitmap$delegate", "Lkotlin/Lazy;", "getBlackBitmap", "()Landroid/graphics/Bitmap;", "blackBitmap", "pendingView", "Lnet/one97/storefront/modal/sfcommon/View;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFYouTubeVideoWidgetViewHolder extends ClickableRVChildViewHolder implements androidx.lifecycle.XR9Xco, SFYouTubeJSInterfaceCallback {
    public static final String PLAYER_ERROR = "player_error";
    public static final String PLAYER_READY = "player_ready";
    public static final String TAG = "SfYouTube";
    public static final String TAG_TOUCH_INTERCEPTOR = "SfYouTube_touch_interceptor";
    public static final String VIDEO_BUFFERING = "video_buffering";
    public static final String VIDEO_CUED = "video_cued";
    public static final String VIDEO_CURRENT_TIME = "video_current_time";
    public static final String VIDEO_DURATION = "video_duration";
    public static final String VIDEO_ENDED = "video_ended";
    public static final String VIDEO_ERROR = "video_error";
    public static final String VIDEO_MUTED = "video_muted";
    public static final String VIDEO_PAUSED = "video_paused";
    public static final String VIDEO_PLAYING = "video_playing";
    public static final String VIDEO_UNMUTED = "video_unmuted";
    public static final String VIDEO_UNSTARTED = "video_unstarted";
    private static final long WEBVIEW_INFLATION_DELAY_MS = 300;
    private final LytYoutubeVideoWidgetBinding binding;

    /* JADX INFO: renamed from: blackBitmap$delegate, reason: from kotlin metadata */
    private final Lazy blackBitmap;
    private final CustomAction customAction;
    private IGAHandlerListener gaListener;
    private Runnable inflationRunnable;
    private boolean isWebViewInflated;
    private final Handler mainHandler;
    private final ViewGroup parent;
    private View pendingView;
    private String videoId;
    private WebView webView;
    private SFYouTubeJSInterface youTubeJSInterface;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFYouTubeVideoWidgetViewHolder(LytYoutubeVideoWidgetBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup) {
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        androidx.lifecycle.VI3TfJlk lifecycle;
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.parent = viewGroup;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.blackBitmap = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.Jgaqro
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFYouTubeVideoWidgetViewHolder.blackBitmap_delegate$lambda$0();
            }
        });
        toString();
        setupScrollInterception();
        if (customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null || (lifecycle = lifeCycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.eszJ2B0a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap blackBitmap_delegate$lambda$0() {
        try {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
        } catch (Exception e10) {
            e10.getMessage();
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
    }

    private final void cueByIdWithStartTime(String startTime) {
        Double doubleOrNull;
        String str = this.videoId;
        if (str != null) {
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoId");
            }
            SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
            if (sFYouTubeJSInterface != null) {
                String str2 = this.videoId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoId");
                    str2 = null;
                }
                sFYouTubeJSInterface.cueByIdWithStartTime(str2, (startTime == null || (doubleOrNull = StringsKt.toDoubleOrNull(startTime)) == null) ? 0 : (int) doubleOrNull.doubleValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap getBlackBitmap() {
        return (Bitmap) this.blackBitmap.getValue();
    }

    private final String getYoutubeIFrame(String videoLink, String borderRadius, String accessibilityLabel) {
        SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return companion.generateYoutubeIframeHtml(context, videoLink, borderRadius, accessibilityLabel, R.raw.youtube_video_widget);
    }

    private final void handleErrorCaseUI(final View view) {
        Object aspectRatio;
        MetaLayout metaLayout;
        ViewGroup.LayoutParams layoutParams = this.binding.vNoInternet.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (view == null || (metaLayout = view.getmMetaLayout()) == null || (aspectRatio = metaLayout.getAspectRatio()) == null) {
            aspectRatio = 1;
        }
        layoutParams2.ceTXybVl = aspectRatio + ":1";
        handleNoInternetVisibility(0);
        WebView webViewInflateWebViewImmediately = inflateWebViewImmediately();
        if (webViewInflateWebViewImmediately != null) {
            webViewInflateWebViewImmediately.setVisibility(8);
        }
        this.binding.ivPlaceHolder.setVisibility(8);
        this.binding.tvRetryBtn.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.PEHS84h
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                SFYouTubeVideoWidgetViewHolder.handleErrorCaseUI$lambda$11(this.njNibPNp, view, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleErrorCaseUI$lambda$11(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder, View view, android.view.View view2) {
        if (p497q7.LNd998w.dhljW(sFYouTubeVideoWidgetViewHolder.getContext())) {
            sFYouTubeVideoWidgetViewHolder.youTubeJSInterface = null;
            sFYouTubeVideoWidgetViewHolder.doBinding(view);
        }
    }

    private final void handleNoInternetCase(View view) {
        this.binding.ivNoInternet.setImageResource(R.drawable.ic_no_internet_light);
        handleErrorCaseUI(view);
    }

    private final void handleNoInternetVisibility(int flag) {
        this.binding.vNoInternet.setVisibility(flag);
        this.binding.ivNoInternet.setVisibility(flag);
        this.binding.tvNoInternet.setVisibility(flag);
        this.binding.tvRetryBtn.setVisibility(flag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleWebViewErrorCase(View view) {
        this.binding.ivNoInternet.setImageResource(R.drawable.ic_warning_light);
        handleErrorCaseUI(view);
        SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
        if (sFYouTubeJSInterface != null) {
            sFYouTubeJSInterface.resetLoaded();
        }
    }

    private final WebView inflateWebViewImmediately() {
        List<Item> items;
        Item item;
        Accessibility accessibility;
        WebView webView;
        if (this.isWebViewInflated && (webView = this.webView) != null) {
            return webView;
        }
        try {
            androidx.databinding.Gyx10a youtubeWebviewStub = this.binding.youtubeWebviewStub;
            Intrinsics.checkNotNullExpressionValue(youtubeWebviewStub, "youtubeWebviewStub");
            if (youtubeWebviewStub.rjljd6i() != null && !youtubeWebviewStub.zPJpxWz()) {
                ViewStub viewStubRjljd6i = youtubeWebviewStub.rjljd6i();
                android.view.View viewInflate = viewStubRjljd6i != null ? viewStubRjljd6i.inflate() : null;
                WebView webView2 = viewInflate instanceof WebView ? (WebView) viewInflate : null;
                this.webView = webView2;
                if (webView2 != null) {
                    Intrinsics.checkNotNull(webView2);
                    setupWebView(webView2);
                    this.isWebViewInflated = true;
                    View view = this.pendingView;
                    String accessibilityLabel = (view == null || (items = view.getItems()) == null || (item = items.get(0)) == null || (accessibility = item.getAccessibility()) == null) ? null : accessibility.getAccessibilityLabel();
                    if (accessibilityLabel == null || accessibilityLabel.length() == 0) {
                        this.binding.youtubeRoot.setContentDescription(getContext().getString(R.string.sf_youtube_video));
                    } else {
                        this.binding.youtubeRoot.setContentDescription(accessibilityLabel);
                    }
                }
            } else if (youtubeWebviewStub.zPJpxWz()) {
                WebView webView3 = (WebView) this.binding.getRoot().findViewById(R.id.youtube_webview);
                this.webView = webView3;
                if (webView3 != null) {
                    this.isWebViewInflated = true;
                }
            }
            return this.webView;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private final void intercept(boolean flag) {
        ViewGroup viewGroup = this.parent;
        if (viewGroup != null) {
            viewGroup.requestDisallowInterceptTouchEvent(flag);
        }
    }

    private final boolean isTouchWithinWebView(MotionEvent event) {
        WebView webView = this.webView;
        if (webView == null) {
            return false;
        }
        int[] iArr = new int[2];
        webView.getLocationOnScreen(iArr);
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        int i10 = iArr[0];
        if (rawX >= i10 && rawX <= i10 + webView.getWidth()) {
            int i11 = iArr[1];
            if (rawY >= i11 && rawY <= i11 + webView.getHeight()) {
                return true;
            }
        }
        return false;
    }

    private final void loadPlaceholderImage(View view) {
        String borderRadius;
        if (view != null) {
            MetaLayout metaLayout = view.getmMetaLayout();
            if (metaLayout == null || (borderRadius = metaLayout.getBorderRadius()) == null) {
                borderRadius = SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET;
            }
            int i10 = Integer.parseInt(borderRadius);
            SFBaseImageView sFBaseImageView = this.binding.ivPlaceHolder;
            List<Item> items = view.getItems();
            ClickableRVChildViewHolder.setImagePostMeasure(sFBaseImageView, items != null ? items.get(0) : null, p497q7.LNd998w.osx7Pl0E(i10), false, getContext());
        }
    }

    private final void loadYoutubeUrl(View view) {
        String videoUrl;
        Object aspectRatio;
        WebView webView;
        MetaLayout metaLayout;
        WebView webView2;
        Object aspectRatio2;
        String borderRadius;
        List<Item> items;
        Item item;
        Accessibility accessibility;
        MetaLayout metaLayout2;
        SFYouTubeJSInterface sFYouTubeJSInterface;
        List<Item> items2;
        Item item2;
        Item item3;
        MetaLayout metaLayout3;
        List<Item> items3;
        Item item4;
        if (view == null || (items3 = view.getItems()) == null || (item4 = items3.get(0)) == null || (videoUrl = item4.getVideoUrl()) == null) {
            videoUrl = "";
        }
        if (videoUrl.length() <= 0 || !new SFYoutubeWidgetUtils().isYoutubeNocookieDomain(videoUrl)) {
            ViewGroup.LayoutParams layoutParams = this.binding.ivPlaceHolder.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (view == null || (metaLayout = view.getmMetaLayout()) == null || (aspectRatio = metaLayout.getAspectRatio()) == null) {
                aspectRatio = 1;
            }
            layoutParams2.ceTXybVl = aspectRatio + ":1";
            this.binding.ivPlaceHolder.setVisibility(0);
            if (!this.isWebViewInflated || (webView = this.webView) == null || webView == null) {
                return;
            }
            webView.setVisibility(8);
            return;
        }
        if (!this.isWebViewInflated || this.webView == null || (webView2 = this.webView) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = webView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        if (view == null || (metaLayout3 = view.getmMetaLayout()) == null || (aspectRatio2 = metaLayout3.getAspectRatio()) == null) {
            aspectRatio2 = 1;
        }
        layoutParams4.ceTXybVl = aspectRatio2 + ":1";
        SFYouTubeJSInterface sFYouTubeJSInterface2 = this.youTubeJSInterface;
        String accessibilityLabel = null;
        if (sFYouTubeJSInterface2 != null) {
            if ((sFYouTubeJSInterface2 != null ? sFYouTubeJSInterface2.getItem() : null) != null && ((sFYouTubeJSInterface = this.youTubeJSInterface) == null || sFYouTubeJSInterface.getIsLoaded())) {
                SFYouTubeJSInterface sFYouTubeJSInterface3 = this.youTubeJSInterface;
                if (StringsKt.equals$default((sFYouTubeJSInterface3 == null || (item3 = sFYouTubeJSInterface3.getItem()) == null) ? null : item3.getmId(), (view == null || (items2 = view.getItems()) == null || (item2 = items2.get(0)) == null) ? null : item2.getmId(), false, 2, null)) {
                    webView2.setVisibility(0);
                    return;
                }
            }
        }
        String strExtractVideoIdFromUrl = new SFYoutubeWidgetUtils().extractVideoIdFromUrl(videoUrl);
        this.videoId = strExtractVideoIdFromUrl;
        if (strExtractVideoIdFromUrl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoId");
        }
        SFYouTubeJSInterface sFYouTubeJSInterface4 = new SFYouTubeJSInterface(webView2, view, this);
        this.youTubeJSInterface = sFYouTubeJSInterface4;
        webView2.addJavascriptInterface(sFYouTubeJSInterface4, "AndroidInterface");
        String baseUrlForWebView = SFYoutubeWidgetUtils.INSTANCE.getBaseUrlForWebView(videoUrl);
        if (view == null || (metaLayout2 = view.getmMetaLayout()) == null || (borderRadius = metaLayout2.getBorderRadius()) == null) {
            borderRadius = SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET;
        }
        View view2 = this.pendingView;
        if (view2 != null && (items = view2.getItems()) != null && (item = items.get(0)) != null && (accessibility = item.getAccessibility()) != null) {
            accessibilityLabel = accessibility.getAccessibilityLabel();
        }
        webView2.loadDataWithBaseURL(baseUrlForWebView, getYoutubeIFrame(videoUrl, borderRadius, accessibilityLabel), SFConstants.MIME_TYPE_HTML, "UTF-8", null);
    }

    private final void onVideoPause() {
        SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
        if (sFYouTubeJSInterface != null) {
            sFYouTubeJSInterface.getCurrentVideoTime(new Runnable() { // from class: net.one97.storefront.view.viewholder.Mxizm49z
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeVideoWidgetViewHolder.onVideoPause$lambda$17(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVideoPause$lambda$17(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder) {
        SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
        SFYouTubeJSInterface sFYouTubeJSInterface = sFYouTubeVideoWidgetViewHolder.youTubeJSInterface;
        companion.createAnalyticsMap(GAUtil.PAUSE_CLICKED, GAUtil.CTA_CLICKED, sFYouTubeJSInterface != null ? sFYouTubeJSInterface.getItem() : null, sFYouTubeVideoWidgetViewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onYouTubeEvent$lambda$13(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder) {
        SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
        SFYouTubeJSInterface sFYouTubeJSInterface = sFYouTubeVideoWidgetViewHolder.youTubeJSInterface;
        companion.createAnalyticsMap(GAUtil.PLAY_CLICKED, GAUtil.CTA_CLICKED, sFYouTubeJSInterface != null ? sFYouTubeJSInterface.getItem() : null, sFYouTubeVideoWidgetViewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onYouTubeEvent$lambda$14(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder) {
        SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
        SFYouTubeJSInterface sFYouTubeJSInterface = sFYouTubeVideoWidgetViewHolder.youTubeJSInterface;
        companion.createAnalyticsMap(null, "video_ended", sFYouTubeJSInterface != null ? sFYouTubeJSInterface.getItem() : null, sFYouTubeVideoWidgetViewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onYouTubeEvent$lambda$15(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder) {
        SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
        SFYouTubeJSInterface sFYouTubeJSInterface = sFYouTubeVideoWidgetViewHolder.youTubeJSInterface;
        companion.createAnalyticsMap(GAUtil.MUTE_CLICKED, GAUtil.CTA_CLICKED, sFYouTubeJSInterface != null ? sFYouTubeJSInterface.getItem() : null, sFYouTubeVideoWidgetViewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onYouTubeEvent$lambda$16(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder) {
        SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
        SFYouTubeJSInterface sFYouTubeJSInterface = sFYouTubeVideoWidgetViewHolder.youTubeJSInterface;
        companion.createAnalyticsMap(GAUtil.UN_MUTE_CLICKED, GAUtil.CTA_CLICKED, sFYouTubeJSInterface != null ? sFYouTubeJSInterface.getItem() : null, sFYouTubeVideoWidgetViewHolder.getBindingAdapterPosition());
    }

    private final void pauseVideo() {
        SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
        if (sFYouTubeJSInterface != null) {
            sFYouTubeJSInterface.pauseVideo();
        }
    }

    private final void playVideo() {
        SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
        if (sFYouTubeJSInterface != null) {
            sFYouTubeJSInterface.playVideo();
        }
    }

    private final void scheduleWebViewInflation() {
        if (this.isWebViewInflated) {
            return;
        }
        Runnable runnable = this.inflationRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: net.one97.storefront.view.viewholder.C0PPI
            @Override // java.lang.Runnable
            public final void run() {
                SFYouTubeVideoWidgetViewHolder.scheduleWebViewInflation$lambda$3(this.njNibPNp);
            }
        };
        this.inflationRunnable = runnable2;
        Handler handler = this.mainHandler;
        Intrinsics.checkNotNull(runnable2);
        handler.postDelayed(runnable2, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleWebViewInflation$lambda$3(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder) {
        View view;
        if (sFYouTubeVideoWidgetViewHolder.inflateWebViewImmediately() == null || (view = sFYouTubeVideoWidgetViewHolder.pendingView) == null) {
            return;
        }
        sFYouTubeVideoWidgetViewHolder.loadYoutubeUrl(view);
    }

    private final void setupWebView(final WebView webView) {
        try {
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.setBackgroundColor(0);
            webView.setWebChromeClient(new WebChromeClient() { // from class: net.one97.storefront.view.viewholder.SFYouTubeVideoWidgetViewHolder.setupWebView.1
                @Override // android.webkit.WebChromeClient
                public Bitmap getDefaultVideoPoster() {
                    Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
                    return defaultVideoPoster == null ? SFYouTubeVideoWidgetViewHolder.this.getBlackBitmap() : defaultVideoPoster;
                }
            });
            webView.setWebViewClient(new WebViewClient() { // from class: net.one97.storefront.view.viewholder.SFYouTubeVideoWidgetViewHolder.setupWebView.2
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    Objects.toString(webView);
                    WebView webView2 = webView;
                    if (webView2 != null) {
                        webView2.setVisibility(0);
                    }
                    this.binding.ivPlaceHolder.setVisibility(8);
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                    CharSequence description = error != null ? error.getDescription() : null;
                    if (request != null) {
                        request.isForMainFrame();
                    }
                    Objects.toString(description);
                    if (view != null) {
                        view.stopLoading();
                    }
                    if (view != null) {
                        view.loadUrl("about:blank");
                    }
                    SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
                    if (sFYouTubeJSInterface != null) {
                        sFYouTubeJSInterface.resetLoaded();
                    }
                    SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder = this;
                    SFYouTubeJSInterface sFYouTubeJSInterface2 = sFYouTubeVideoWidgetViewHolder.youTubeJSInterface;
                    sFYouTubeVideoWidgetViewHolder.handleWebViewErrorCase(sFYouTubeJSInterface2 != null ? sFYouTubeJSInterface2.getView() : null);
                    SFYoutubeWidgetUtils.Companion companion = SFYoutubeWidgetUtils.INSTANCE;
                    String strValueOf = String.valueOf(error != null ? error.getDescription() : null);
                    SFYouTubeJSInterface sFYouTubeJSInterface3 = this.youTubeJSInterface;
                    companion.createAnalyticsMap(strValueOf, SFYouTubeVideoWidgetViewHolder.VIDEO_ERROR, sFYouTubeJSInterface3 != null ? sFYouTubeJSInterface3.getItem() : null, this.getBindingAdapterPosition());
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    Uri url;
                    String string;
                    if (request == null || (url = request.getUrl()) == null || (string = url.toString()) == null || !new SFYoutubeWidgetUtils().shouldOpenExternally(string)) {
                        return false;
                    }
                    SFYoutubeWidgetUtils sFYoutubeWidgetUtils = new SFYoutubeWidgetUtils();
                    Context context = this.binding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    sFYoutubeWidgetUtils.openUrlExternally(context, string);
                    return true;
                }
            });
            webView.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: net.one97.storefront.view.viewholder.FjpcyPCD
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(android.view.View view, MotionEvent motionEvent) {
                    return SFYouTubeVideoWidgetViewHolder.setupWebView$lambda$1(this.njNibPNp, view, motionEvent);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    public static final boolean setupWebView$lambda$1(SFYouTubeVideoWidgetViewHolder sFYouTubeVideoWidgetViewHolder, android.view.View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            sFYouTubeVideoWidgetViewHolder.intercept(true);
        } else if (action == 1) {
            sFYouTubeVideoWidgetViewHolder.intercept(false);
        } else if (action == 2) {
            sFYouTubeVideoWidgetViewHolder.intercept(true);
        } else if (action == 3) {
            sFYouTubeVideoWidgetViewHolder.intercept(false);
        }
        return false;
    }

    private final void showPlayButton() {
        SFYouTubeJSInterface sFYouTubeJSInterface = this.youTubeJSInterface;
        if (sFYouTubeJSInterface != null) {
            sFYouTubeJSInterface.showPlayButton();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Object aspectRatio;
        String videoUrl;
        WebView webView;
        List<Item> items;
        Item item;
        MetaLayout metaLayout;
        List<Item> items2;
        Item item2;
        super.doBinding(view);
        toString();
        this.pendingView = view;
        if (view != null && (items2 = view.getItems()) != null && (item2 = items2.get(0)) != null) {
            item2.setGaData(getGAData());
            handleGAImpression(item2, 0);
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        WidgetUtil.setBgColorV2$default(widgetUtil, view, context, this.binding.youtubeRoot, 0, 8, null);
        ViewGroup.LayoutParams layoutParams = this.binding.ivPlaceHolder.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (view == null || (metaLayout = view.getmMetaLayout()) == null || (aspectRatio = metaLayout.getAspectRatio()) == null) {
            aspectRatio = 1;
        }
        layoutParams2.ceTXybVl = aspectRatio + ":1";
        if (!p497q7.LNd998w.dhljW(getContext())) {
            if (view != null) {
                handleNoInternetCase(view);
                return;
            }
            return;
        }
        if (view == null || (items = view.getItems()) == null || (item = items.get(0)) == null || (videoUrl = item.getVideoUrl()) == null) {
            videoUrl = "";
        }
        if (videoUrl.length() <= 0 || !new SFYoutubeWidgetUtils().isYoutubeNocookieDomain(videoUrl)) {
            this.binding.ivPlaceHolder.setVisibility(0);
            if (!this.isWebViewInflated || (webView = this.webView) == null || webView == null) {
                return;
            }
            webView.setVisibility(8);
            return;
        }
        handleNoInternetVisibility(8);
        loadPlaceholderImage(view);
        if (!this.isWebViewInflated || this.webView == null) {
            scheduleWebViewInflation();
            return;
        }
        this.binding.ivPlaceHolder.setVisibility(0);
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setVisibility(8);
        }
        loadYoutubeUrl(view);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.ISFOnScrollListener
    public boolean observeParentRV() {
        return true;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.ISFOnScrollListener
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        ViewGroup viewGroup = this.parent;
        if (viewGroup instanceof RecyclerView) {
            RecyclerView.VI3TfJlk layoutManager = ((RecyclerView) viewGroup).getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            ((RecyclerView) this.parent).getGlobalVisibleRect(new Rect());
            android.view.View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            android.view.View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(iFindLastVisibleItemPosition);
            if (Intrinsics.areEqual(viewFindViewByPosition2, this.itemView) && WidgetUtil.INSTANCE.getVisibleHeightPercentage(viewFindViewByPosition2) < 50.0d) {
                pauseVideo();
            }
            if (!Intrinsics.areEqual(viewFindViewByPosition, this.itemView) || WidgetUtil.INSTANCE.getVisibleHeightPercentage(viewFindViewByPosition) >= 50.0d) {
                return;
            }
            pauseVideo();
        }
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        Objects.toString(event);
        if (WhenMappings.$EnumSwitchMapping$0[event.ordinal()] != 4) {
            return;
        }
        pauseVideo();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder, view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Runnable runnable = this.inflationRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.inflationRunnable = null;
        super.onViewDetachedFromWindow(holder, view);
    }

    @Override // net.one97.storefront.utils.SFYouTubeJSInterfaceCallback
    public void onYouTubeEvent(String eventType, String eventData) {
        String str;
        Item item;
        SFYouTubeJSInterface sFYouTubeJSInterface;
        Item item2;
        SFYouTubeJSInterface sFYouTubeJSInterface2;
        SFYouTubeJSInterface sFYouTubeJSInterface3;
        SFYouTubeJSInterface sFYouTubeJSInterface4;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        switch (eventType.hashCode()) {
            case -1618346539:
                eventType.equals(VIDEO_CUED);
                return;
            case -98659982:
                if (eventType.equals("video_paused")) {
                    onVideoPause();
                    return;
                }
                return;
            case 77488938:
                str = PLAYER_ERROR;
                break;
            case 89090757:
                if (eventType.equals(PLAYER_READY)) {
                    SFYouTubeJSInterface sFYouTubeJSInterface5 = this.youTubeJSInterface;
                    Object videoStateFromKey = (sFYouTubeJSInterface5 == null || (item = sFYouTubeJSInterface5.getItem()) == null) ? null : item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS);
                    if (videoStateFromKey != null) {
                        Long l10 = videoStateFromKey instanceof Long ? (Long) videoStateFromKey : null;
                        if (l10 != null && l10.longValue() == 0) {
                            return;
                        }
                        cueByIdWithStartTime(videoStateFromKey instanceof String ? (String) videoStateFromKey : null);
                        return;
                    }
                    return;
                }
                return;
            case 181241623:
                if (!eventType.equals(VIDEO_CURRENT_TIME) || (sFYouTubeJSInterface = this.youTubeJSInterface) == null || (item2 = sFYouTubeJSInterface.getItem()) == null) {
                    return;
                }
                SFConstants.VIDEO_STATE_KEYS video_state_keys = SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS;
                Object obj = eventData;
                if (eventData == null) {
                    obj = 0L;
                }
                item2.setVideoState(video_state_keys, obj);
                return;
            case 706299096:
                str = VIDEO_DURATION;
                break;
            case 1372502518:
                if (eventType.equals("video_ended")) {
                    SFYouTubeJSInterface sFYouTubeJSInterface6 = this.youTubeJSInterface;
                    if (sFYouTubeJSInterface6 != null) {
                        sFYouTubeJSInterface6.getCurrentVideoTime(new Runnable() { // from class: net.one97.storefront.view.viewholder.WK4bFH
                            @Override // java.lang.Runnable
                            public final void run() {
                                SFYouTubeVideoWidgetViewHolder.onYouTubeEvent$lambda$14(this.njNibPNp);
                            }
                        });
                    }
                    new SFYoutubeWidgetUtils().showPlayButton(this.youTubeJSInterface);
                    return;
                }
                return;
            case 1380114599:
                if (eventType.equals(VIDEO_MUTED) && (sFYouTubeJSInterface2 = this.youTubeJSInterface) != null) {
                    sFYouTubeJSInterface2.getCurrentVideoTime(new Runnable() { // from class: net.one97.storefront.view.viewholder.ZzUok5
                        @Override // java.lang.Runnable
                        public final void run() {
                            SFYouTubeVideoWidgetViewHolder.onYouTubeEvent$lambda$15(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            case 1533141098:
                if (eventType.equals(VIDEO_PLAYING) && (sFYouTubeJSInterface3 = this.youTubeJSInterface) != null) {
                    sFYouTubeJSInterface3.getCurrentVideoTime(new Runnable() { // from class: net.one97.storefront.view.viewholder.QKCGraM
                        @Override // java.lang.Runnable
                        public final void run() {
                            SFYouTubeVideoWidgetViewHolder.onYouTubeEvent$lambda$13(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            case 1743923886:
                if (eventType.equals(VIDEO_UNMUTED) && (sFYouTubeJSInterface4 = this.youTubeJSInterface) != null) {
                    sFYouTubeJSInterface4.getCurrentVideoTime(new Runnable() { // from class: net.one97.storefront.view.viewholder.XyHtCm
                        @Override // java.lang.Runnable
                        public final void run() {
                            SFYouTubeVideoWidgetViewHolder.onYouTubeEvent$lambda$16(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            case 1857893636:
                eventType.equals(VIDEO_UNSTARTED);
                return;
            case 2104790238:
                eventType.equals(VIDEO_BUFFERING);
                return;
            default:
                return;
        }
        eventType.equals(str);
    }

    public final void setGaListener(IGAHandlerListener iGAHandlerListener) {
        this.gaListener = iGAHandlerListener;
    }

    private final void setupScrollInterception() {
    }
}
