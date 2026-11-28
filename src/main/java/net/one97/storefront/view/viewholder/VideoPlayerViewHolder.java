package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.ads.om.AdsVideoPlayer;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.LytItemVideoPlayerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SfExoPlayer;
import net.one97.storefront.utils.VolumeChangeHelper;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 ¦\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¦\u0001B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"H\u0002¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u0013J\u000f\u0010-\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010\u0013J\u000f\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010\u0013J\u000f\u0010/\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u0010\u0013J\u000f\u00100\u001a\u00020\u0011H\u0002¢\u0006\u0004\b0\u0010\u0013J\u0017\u00101\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00112\u0006\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u00105J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b<\u0010\u0013JK\u0010B\u001a\u00020\u00112\n\b\u0002\u0010=\u001a\u0004\u0018\u0001072\n\b\u0002\u0010>\u001a\u0004\u0018\u0001072\n\b\u0002\u0010?\u001a\u0004\u0018\u0001072\n\b\u0002\u0010@\u001a\u0004\u0018\u0001072\n\b\u0002\u0010A\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0011¢\u0006\u0004\bD\u0010\u0013J\u000f\u0010E\u001a\u00020\u0011H\u0014¢\u0006\u0004\bE\u0010\u0013J\u000f\u0010F\u001a\u00020\u0011H\u0014¢\u0006\u0004\bF\u0010\u0013J\u0019\u0010I\u001a\u00020\u00112\b\u0010H\u001a\u0004\u0018\u00010GH\u0014¢\u0006\u0004\bI\u0010JJ!\u0010M\u001a\u00020\u00112\u0006\u0010L\u001a\u00020K2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bM\u0010NJ!\u0010O\u001a\u00020\u00112\u0006\u0010L\u001a\u00020K2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bO\u0010NJ\u0017\u0010P\u001a\u00020\u00112\u0006\u0010H\u001a\u00020!H\u0016¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010'H\u0004¢\u0006\u0004\bR\u0010;J\u001f\u0010W\u001a\u00020\u00112\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020\rH\u0016¢\u0006\u0004\bZ\u00105J\u0099\u0001\u0010c\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u0001072\b\u0010[\u001a\u0004\u0018\u0001072\b\u0010\\\u001a\u0004\u0018\u0001072\b\u0010]\u001a\u0004\u0018\u0001072\b\u0010=\u001a\u0004\u0018\u0001072\b\u0010>\u001a\u0004\u0018\u0001072\b\u0010?\u001a\u0004\u0018\u0001072\b\u0010A\u001a\u0004\u0018\u0001072\b\u0010@\u001a\u0004\u0018\u0001072\b\u0010^\u001a\u0004\u0018\u0001072\b\u0010_\u001a\u0004\u0018\u0001072\b\u0010`\u001a\u0004\u0018\u0001072\b\u0010a\u001a\u0004\u0018\u0001072\b\u0010b\u001a\u0004\u0018\u000107¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u000207H\u0016¢\u0006\u0004\be\u00109J\u000f\u0010f\u001a\u00020\u0017H\u0016¢\u0006\u0004\bf\u0010gR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010m\u001a\u0004\bn\u0010oR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010p\u001a\u0004\bq\u0010rR\u001a\u0010\u000e\u001a\u00020\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000e\u0010s\u001a\u0004\b\u000e\u0010\u001fR\u0016\u0010t\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010sR\u001a\u0010u\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR$\u0010(\u001a\u0004\u0018\u00010'8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u00102R(\u0010~\u001a\u0004\u0018\u00010}8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0094\u0001\u001a\u0004\u0018\u00010G8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0005\b\u0098\u0001\u0010JR\u0018\u0010\u0099\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010sR!\u0010\u009f\u0001\u001a\u00030\u009a\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R+\u0010 \u0001\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, d2 = {"Lnet/one97/storefront/view/viewholder/VideoPlayerViewHolder;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/XR9Xco;", "Lnet/one97/storefront/view/viewholder/MediaListener;", "Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;", "mViewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroid/view/ViewGroup;", "parent", "", "isCarouselMode", "<init>", "(Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;Z)V", "", "updateWidgetForV2Type", "()V", "setScrollCallback", "setNetworkCallback", "hideControllerSlowly", "", "visibility", "setExoControlGroupVisibility", "(I)V", "setMediaReceiver", "registerMediaReceiver", "unregisterMediaReceiver", "areControllersVisible", "()Z", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "setPageAndWidgetObstruction", "()Ljava/util/ArrayList;", "Landroid/widget/TextView;", "ctaText", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "setCtaClickListener", "(Landroid/widget/TextView;Lnet/one97/storefront/modal/sfcommon/Item;)V", "setCtaBg", "playVideoAgain", "playerListener", "fireVideoStartEvent", "fireMrcCustomEvent", "hideGroupExoControlsWithDelay", "setImage", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "eventRequired", "muteVideo", "(Z)V", "unMuteVideo", "", "getPercentVideoPlayed", "()Ljava/lang/String;", "hasThumbnail", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "forcePlayVideo", "label2", "eventName", "value", "action", "category", "fireGACustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "sendVideoQuartileData", "stopVideoOutViewPort", "playVideoInViewPort", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "onViewAttachedToWindow", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/View;)V", "onViewDetachedFromWindow", "onClick", "(Landroid/view/View;)V", "hasVideoUrl", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "isDeviceMuted", "isVolumeMuted", "screenName", "verticalName", "label", "bannerId", "campaignId", "viewId", "requestId", "adsSelectionId", "sendVideoEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "getCarouselItemIndex", "()I", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "setGaListener", "(Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "Z", "isNetworkRegistered", "binding", "Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;", "getBinding", "()Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;", "Lnet/one97/storefront/modal/sfcommon/Item;", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "setItem", "Lnet/one97/storefront/ads/om/AdsVideoPlayer;", "playerView", "Lnet/one97/storefront/ads/om/AdsVideoPlayer;", "getPlayerView", "()Lnet/one97/storefront/ads/om/AdsVideoPlayer;", "setPlayerView", "(Lnet/one97/storefront/ads/om/AdsVideoPlayer;)V", "", "startTime", "J", "Ljava/text/DecimalFormat;", "df", "Ljava/text/DecimalFormat;", "Lnet/one97/storefront/utils/VolumeChangeHelper;", "volumeChangeHelper", "Lnet/one97/storefront/utils/VolumeChangeHelper;", "getVolumeChangeHelper", "()Lnet/one97/storefront/utils/VolumeChangeHelper;", "setVolumeChangeHelper", "(Lnet/one97/storefront/utils/VolumeChangeHelper;)V", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager;", "currentView", "Lnet/one97/storefront/modal/sfcommon/View;", "getCurrentView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setCurrentView", "isVideoQuartileEventStarted", "Lnet/one97/storefront/utils/SfExoPlayer;", "sfExoPlayer$delegate", "Lkotlin/Lazy;", "getSfExoPlayer", "()Lnet/one97/storefront/utils/SfExoPlayer;", "sfExoPlayer", "lc", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", "getLc", "()Landroidx/lifecycle/VI3TfJlk$MY3jR;", "setLc", "(Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class VideoPlayerViewHolder extends SFItemRVViewHolder implements View.OnClickListener, androidx.lifecycle.XR9Xco, MediaListener {
    public static final int CONTROLLER_TIMEOUT = 2000;
    public static final int DEFAULT_WIDGET_VISIBILITY = 50;
    public static final String LOGGER = "VIDEO_LOG";
    public static final String TAG = "VideoPlayerViewHolder";
    private final LytItemVideoPlayerBinding binding;
    private ConnectivityManager connectivityManager;
    private net.one97.storefront.modal.sfcommon.View currentView;
    private final CustomAction customAction;
    private final DecimalFormat df;
    private IGAHandlerListener gaListener;
    private final boolean isCarouselMode;
    private boolean isNetworkRegistered;
    private boolean isVideoQuartileEventStarted;
    private Item item;
    private androidx.lifecycle.VI3TfJlk.MY3jR lc;
    private final ViewGroup parent;
    private AdsVideoPlayer playerView;

    /* JADX INFO: renamed from: sfExoPlayer$delegate, reason: from kotlin metadata */
    private final Lazy sfExoPlayer;
    private long startTime;
    public VolumeChangeHelper volumeChangeHelper;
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
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.VideoPlayerViewHolder$fireMrcCustomEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.VideoPlayerViewHolder$fireMrcCustomEvent$1", f = "VideoPlayerViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $eventValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$eventValue = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoPlayerViewHolder.this.new AnonymousClass1(this.$eventValue, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VideoPlayerViewHolder.fireGACustomEvent$default(VideoPlayerViewHolder.this, null, null, this.$eventValue, GAUtil.VIDEO_MRC_IMPRESSION, null, 19, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.VideoPlayerViewHolder$fireVideoStartEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.VideoPlayerViewHolder$fireVideoStartEvent$1", f = "VideoPlayerViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28111 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C28111(Continuation<? super C28111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoPlayerViewHolder.this.new C28111(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Item item = VideoPlayerViewHolder.this.getItem();
            Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PLAY_COUNT) : null;
            Integer num = videoStateFromKey instanceof Integer ? (Integer) videoStateFromKey : null;
            Integer numBoxInt = Boxing.boxInt(num != null ? num.intValue() + 1 : 0);
            Item item2 = VideoPlayerViewHolder.this.getItem();
            if (item2 != null) {
                item2.setVideoState(SFConstants.VIDEO_STATE_KEYS.PLAY_COUNT, numBoxInt);
            }
            Item item3 = VideoPlayerViewHolder.this.getItem();
            Object videoStateFromKey2 = item3 != null ? item3.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.START_TIME) : null;
            Long l10 = videoStateFromKey2 instanceof Long ? (Long) videoStateFromKey2 : null;
            String strValueOf = String.valueOf(System.currentTimeMillis() - (l10 != null ? l10.longValue() : VideoPlayerViewHolder.this.startTime));
            Item item4 = VideoPlayerViewHolder.this.getItem();
            Object videoStateFromKey3 = item4 != null ? item4.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS) : null;
            Long l11 = videoStateFromKey3 instanceof Long ? (Long) videoStateFromKey3 : null;
            if ((l11 != null ? l11.longValue() : 0L) == 0) {
                VideoPlayerViewHolder videoPlayerViewHolder = VideoPlayerViewHolder.this;
                if (numBoxInt.intValue() > 1) {
                    strValueOf = "";
                }
                VideoPlayerViewHolder.fireGACustomEvent$default(videoPlayerViewHolder, null, null, strValueOf, GAUtil.INLINE_AUTOPLAY_STARTED, null, 19, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28111) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.VideoPlayerViewHolder$setNetworkCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"net/one97/storefront/view/viewholder/VideoPlayerViewHolder$setNetworkCallback$1", "Landroid/net/ConnectivityManager$NetworkCallback;", "onAvailable", "", "network", "Landroid/net/Network;", "onLost", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C28131 extends ConnectivityManager.NetworkCallback {
        public C28131() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAvailable$lambda$2$lambda$1(VideoPlayerViewHolder videoPlayerViewHolder) {
            if (videoPlayerViewHolder.getLc() == null || videoPlayerViewHolder.getLc() == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME) {
                Item item = videoPlayerViewHolder.getItem();
                Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW) : null;
                Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
                Item item2 = videoPlayerViewHolder.getItem();
                Object videoStateFromKey2 = item2 != null ? item2.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT) : null;
                Boolean bool2 = videoStateFromKey2 instanceof Boolean ? (Boolean) videoStateFromKey2 : null;
                if (bool == null || !bool.booleanValue() || bool2 == null || !bool2.booleanValue()) {
                    return;
                }
                AdsVideoPlayer playerView = videoPlayerViewHolder.getPlayerView();
                if (playerView != null) {
                    playerView.hideController();
                }
                videoPlayerViewHolder.forcePlayVideo();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onLost$lambda$5$lambda$4(VideoPlayerViewHolder videoPlayerViewHolder) {
            HashMap<Object, Object> stateMap;
            Item item = videoPlayerViewHolder.getItem();
            Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.ENDED) : null;
            Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
            if (bool == null || bool.booleanValue()) {
                return;
            }
            Item item2 = videoPlayerViewHolder.getItem();
            if (item2 != null && (stateMap = item2.getStateMap()) != null) {
                stateMap.remove(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON);
            }
            Item item3 = videoPlayerViewHolder.getItem();
            if (item3 != null) {
                item3.setVideoState(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON, SFConstants.VIDEO_PAUSED_BY.NO_INTERNET);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onAvailable(network);
            Item item = VideoPlayerViewHolder.this.getItem();
            if (item != null) {
                final VideoPlayerViewHolder videoPlayerViewHolder = VideoPlayerViewHolder.this;
                if (item.isValidVideo()) {
                    new Handler(videoPlayerViewHolder.getBinding().getRoot().getContext().getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.view.viewholder.RnbdIhH
                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoPlayerViewHolder.C28131.onAvailable$lambda$2$lambda$1(videoPlayerViewHolder);
                        }
                    });
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onLost(network);
            Item item = VideoPlayerViewHolder.this.getItem();
            if (item != null) {
                final VideoPlayerViewHolder videoPlayerViewHolder = VideoPlayerViewHolder.this;
                if (item.isValidVideo()) {
                    new Handler(videoPlayerViewHolder.getBinding().getRoot().getContext().getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.view.viewholder.FL9zl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoPlayerViewHolder.C28131.onLost$lambda$5$lambda$4(videoPlayerViewHolder);
                        }
                    });
                }
            }
        }
    }

    public /* synthetic */ VideoPlayerViewHolder(LytItemVideoPlayerBinding lytItemVideoPlayerBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lytItemVideoPlayerBinding, iGAHandlerListener, customAction, viewGroup, (i10 & 16) != 0 ? false : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(VideoPlayerViewHolder videoPlayerViewHolder) {
        videoPlayerViewHolder.fireVideoStartEvent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(VideoPlayerViewHolder videoPlayerViewHolder) {
        videoPlayerViewHolder.fireMrcCustomEvent();
        return Unit.INSTANCE;
    }

    private final boolean areControllersVisible() {
        Object videoStateFromKey;
        Item item = this.item;
        if (item != null && (videoStateFromKey = item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.ENDED)) != null && SFUtils.INSTANCE.parseObject(videoStateFromKey)) {
            return true;
        }
        AdsVideoPlayer adsVideoPlayer = this.playerView;
        if (adsVideoPlayer != null) {
            return adsVideoPlayer.isControllerVisible();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doBinding$lambda$16$lambda$15(VideoPlayerViewHolder videoPlayerViewHolder, View view) {
        if (videoPlayerViewHolder.hasVideoUrl(videoPlayerViewHolder.item) || !videoPlayerViewHolder.hasThumbnail(videoPlayerViewHolder.item)) {
            return;
        }
        videoPlayerViewHolder.handleDeepLink(videoPlayerViewHolder.item, 0);
    }

    private final void fireGACustomEvent(String label2, String eventName, String value, String action, String category) {
        String strValueOf;
        Item item = this.item;
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PLAY_COUNT) : null;
        Integer num = videoStateFromKey instanceof Integer ? (Integer) videoStateFromKey : null;
        Item item2 = this.item;
        String screenName = item2 != null ? item2.getScreenName() : null;
        Item item3 = this.item;
        String verticalName = item3 != null ? item3.getVerticalName() : null;
        if (StringsKt.equals(GAUtil.VIDEO_MRC_IMPRESSION, action, true)) {
            strValueOf = String.valueOf(num);
        } else {
            strValueOf = areControllersVisible() ? GAUtil.KEY_INLINE_OPTIONS_SCREEN : GAUtil.KEY_INLINE_BASE_VIDEO;
        }
        Item item4 = this.item;
        String bannerId = item4 != null ? item4.getBannerId() : null;
        Item item5 = this.item;
        String ctCampaignId = item5 != null ? item5.getCtCampaignId() : null;
        Item item6 = this.item;
        String parentId = item6 != null ? item6.getParentId() : null;
        Item item7 = this.item;
        String adRequestId = item7 != null ? item7.getAdRequestId() : null;
        Item item8 = this.item;
        sendVideoEvent("custom_event", screenName, verticalName, strValueOf, label2, eventName, value, category, action, bannerId, ctCampaignId, parentId, adRequestId, item8 != null ? item8.getAdsSelectionId() : null);
    }

    public static /* synthetic */ void fireGACustomEvent$default(VideoPlayerViewHolder videoPlayerViewHolder, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fireGACustomEvent");
        }
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 8) != 0) {
            str4 = "";
        }
        if ((i10 & 16) != 0) {
            str5 = videoPlayerViewHolder.getViewType();
        }
        videoPlayerViewHolder.fireGACustomEvent(str, str2, str3, str4, str5);
    }

    private final void fireMrcCustomEvent() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eszJ2B0a()), null, null, new AnonymousClass1(getPercentVideoPlayed(), null), 3, null);
    }

    private final void fireVideoStartEvent() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eszJ2B0a()), null, null, new C28111(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void forcePlayVideo() {
        ImageButton imageButton;
        if (this.isCarouselMode) {
            com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
            if (player != null) {
                player.ydGaB1bU(true);
            }
            getSfExoPlayer().onResumePlayer();
            return;
        }
        AdsVideoPlayer adsVideoPlayer = this.playerView;
        ConstraintLayout constraintLayout = adsVideoPlayer != null ? (ConstraintLayout) adsVideoPlayer.findViewById(R.id.cl_main_controller) : null;
        if (constraintLayout == null || (imageButton = (ImageButton) constraintLayout.findViewById(R.id.exo_play)) == null) {
            return;
        }
        imageButton.callOnClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPercentVideoPlayed() {
        try {
            return this.df.format((getSfExoPlayer().getCurrentPosition() * 100.0d) / getSfExoPlayer().getTotalDuration()).toString();
        } catch (RuntimeException unused) {
            return "-1";
        }
    }

    private final boolean hasThumbnail(Item item) {
        if ((item != null ? item.getmImageUrl() : null) == null) {
            return false;
        }
        String str = item.getmImageUrl();
        Intrinsics.checkNotNullExpressionValue(str, "getmImageUrl(...)");
        return str.length() > 0;
    }

    private final void hideControllerSlowly() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.binding.getRoot().getContext(), R.anim.fade_out);
        this.binding.exoControlGroup.startAnimation(animationLoadAnimation);
        ImageButton grpExoPlay = this.binding.grpExoPlay;
        Intrinsics.checkNotNullExpressionValue(grpExoPlay, "grpExoPlay");
        if (grpExoPlay.getVisibility() == 0) {
            this.binding.grpExoPlay.startAnimation(animationLoadAnimation);
        }
    }

    private final void hideGroupExoControlsWithDelay() {
        this.binding.grpExoPlay.setImageResource(R.drawable.sf_ic_pause);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.IFn8JoK
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerViewHolder.hideGroupExoControlsWithDelay$lambda$18(this.njNibPNp);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideGroupExoControlsWithDelay$lambda$18(VideoPlayerViewHolder videoPlayerViewHolder) {
        videoPlayerViewHolder.hideControllerSlowly();
        videoPlayerViewHolder.setExoControlGroupVisibility(8);
        videoPlayerViewHolder.binding.grpExoPlay.setImageResource(R.drawable.sf_ic_play);
    }

    private final void muteVideo(boolean eventRequired) {
        getSfExoPlayer().muteVideo();
        Item item = this.item;
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE, Boolean.TRUE);
        }
        this.binding.ivMute.setImageResource(R.drawable.sf_unmute_btn);
        this.binding.ivMute.setContentDescription(getContext().getString(R.string.unmute_btn));
        if (hasVideoUrl(this.item) && eventRequired) {
            fireGACustomEvent$default(this, null, null, getPercentVideoPlayed(), GAUtil.INLINE_AUDIO_MUTE, null, 19, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewAttachedToWindow$lambda$22(VideoPlayerViewHolder videoPlayerViewHolder, SFBaseViewHolder sFBaseViewHolder) {
        SFConstants.VIDEO_STATE_KEYS video_state_keys;
        Object videoStateFromKey;
        Item item = videoPlayerViewHolder.item;
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW, Boolean.TRUE);
        }
        Item item2 = videoPlayerViewHolder.item;
        if (item2 == null || (videoStateFromKey = item2.getVideoStateFromKey((video_state_keys = SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT))) == null) {
            return;
        }
        Item item3 = videoPlayerViewHolder.item;
        if (item3 != null) {
            item3.getmName();
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.getVisibleHeightPercentage(sFBaseViewHolder.itemView);
        videoStateFromKey.toString();
        if (SFUtils.INSTANCE.parseObject(videoStateFromKey) || widgetUtil.getVisibleHeightPercentage(sFBaseViewHolder.itemView) < 50.0d) {
            return;
        }
        Item item4 = videoPlayerViewHolder.item;
        if (item4 != null) {
            item4.setVideoState(video_state_keys, Boolean.TRUE);
        }
        videoPlayerViewHolder.playVideoInViewPort();
    }

    private final void playVideoAgain() {
        this.binding.videoLoader.setVisibility(0);
        getSfExoPlayer().onResumePlayer();
        Item item = this.item;
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.ENDED) : null;
        Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        getSfExoPlayer().restartVideo();
        Item item2 = this.item;
        if (item2 != null) {
            item2.setVideoState(SFConstants.VIDEO_STATE_KEYS.ENDED, Boolean.FALSE);
        }
    }

    private final void playerListener() {
        com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
        Intrinsics.checkNotNull(player);
        player.dhljW(new com.google.android.exoplayer2.MHwrO.LNd998w() { // from class: net.one97.storefront.view.viewholder.VideoPlayerViewHolder.playerListener.1

            /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.VideoPlayerViewHolder$playerListener$1$WhenMappings */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[SFConstants.VIDEO_PAUSED_BY.values().length];
                    try {
                        iArr[SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[SFConstants.VIDEO_PAUSED_BY.NO_INTERNET.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(q57uv07c.N1vNRFSd n1vNRFSd) {
                super.onAudioAttributesChanged(n1vNRFSd);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
                super.onAudioSessionIdChanged(i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(com.google.android.exoplayer2.MHwrO.AAnYcst aAnYcst) {
                super.onAvailableCommandsChanged(aAnYcst);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onCues(List list) {
                super.onCues(list);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.LksRT6 lksRT6) {
                super.onDeviceInfoChanged(lksRT6);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
                super.onDeviceVolumeChanged(i10, z10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onEvents(com.google.android.exoplayer2.MHwrO mHwrO, com.google.android.exoplayer2.MHwrO.RFQ3AA8 rfq3aa8) {
                super.onEvents(mHwrO, rfq3aa8);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
                super.onIsLoadingChanged(z10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public void onIsPlayingChanged(boolean isPlaying) {
                AdsVideoPlayer playerView;
                AdsVideoPlayer playerView2;
                Item item;
                HashMap<Object, Object> stateMap;
                Item item2 = VideoPlayerViewHolder.this.getItem();
                if (item2 != null) {
                    item2.getmName();
                }
                if (isPlaying) {
                    VideoPlayerViewHolder.this.getBinding().videoThumbnail.setVisibility(8);
                    VideoPlayerViewHolder.this.setExoControlGroupVisibility(8);
                    VideoPlayerViewHolder.this.getBinding().videoLoader.setVisibility(8);
                    VideoPlayerViewHolder.this.getBinding().ivMute.setVisibility(0);
                    Item item3 = VideoPlayerViewHolder.this.getItem();
                    Object videoStateFromKey = item3 != null ? item3.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSE) : null;
                    Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
                    if (bool == null || !bool.booleanValue()) {
                        return;
                    }
                    Item item4 = VideoPlayerViewHolder.this.getItem();
                    if (item4 != null) {
                        item4.setVideoState(SFConstants.VIDEO_STATE_KEYS.PAUSE, Boolean.FALSE);
                    }
                    if (p497q7.Lx1jI.eGN7m5(VideoPlayerViewHolder.this.getBinding().getRoot().getContext()) && (item = VideoPlayerViewHolder.this.getItem()) != null && (stateMap = item.getStateMap()) != null) {
                        stateMap.remove(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON);
                    }
                    VideoPlayerViewHolder videoPlayerViewHolder = VideoPlayerViewHolder.this;
                    VideoPlayerViewHolder.fireGACustomEvent$default(videoPlayerViewHolder, null, null, videoPlayerViewHolder.getPercentVideoPlayed(), GAUtil.INLINE_VIDEO_RESUMED, null, 19, null);
                    return;
                }
                Item item5 = VideoPlayerViewHolder.this.getItem();
                Object videoStateFromKey2 = item5 != null ? item5.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.ENDED) : null;
                Boolean bool2 = videoStateFromKey2 instanceof Boolean ? (Boolean) videoStateFromKey2 : null;
                if (bool2 == null || bool2.booleanValue()) {
                    return;
                }
                Item item6 = VideoPlayerViewHolder.this.getItem();
                if (item6 != null) {
                    item6.setVideoState(SFConstants.VIDEO_STATE_KEYS.PAUSE, Boolean.TRUE);
                }
                Item item7 = VideoPlayerViewHolder.this.getItem();
                if (item7 != null) {
                    item7.setVideoState(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS, Long.valueOf(VideoPlayerViewHolder.this.getSfExoPlayer().getCurrentPosition()));
                }
                Item item8 = VideoPlayerViewHolder.this.getItem();
                Object videoStateFromKey3 = item8 != null ? item8.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON) : null;
                SFConstants.VIDEO_PAUSED_BY video_paused_by = videoStateFromKey3 instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey3 : null;
                if (video_paused_by == null && !p497q7.Lx1jI.eGN7m5(VideoPlayerViewHolder.this.getBinding().getRoot().getContext())) {
                    Objects.toString(video_paused_by);
                    video_paused_by = SFConstants.VIDEO_PAUSED_BY.NO_INTERNET;
                    Item item9 = VideoPlayerViewHolder.this.getItem();
                    if (item9 != null) {
                        item9.setVideoState(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON, video_paused_by);
                    }
                }
                if (!VideoPlayerViewHolder.this.getIsCarouselMode() && (playerView2 = VideoPlayerViewHolder.this.getPlayerView()) != null) {
                    playerView2.setControllerAutoShow(true);
                }
                if (video_paused_by != null) {
                    VideoPlayerViewHolder videoPlayerViewHolder2 = VideoPlayerViewHolder.this;
                    int i10 = WhenMappings.$EnumSwitchMapping$0[video_paused_by.ordinal()];
                    if (i10 == 1) {
                        AdsVideoPlayer playerView3 = videoPlayerViewHolder2.getPlayerView();
                        if (playerView3 != null) {
                            playerView3.setControllerAutoShow(false);
                        }
                    } else if (i10 == 2) {
                        videoPlayerViewHolder2.getBinding().videoLoader.setVisibility(0);
                        videoPlayerViewHolder2.getBinding().videoThumbnail.setVisibility(0);
                    }
                }
                if (VideoPlayerViewHolder.this.getIsCarouselMode() || (playerView = VideoPlayerViewHolder.this.getPlayerView()) == null || !playerView.getControllerAutoShow()) {
                    AdsVideoPlayer playerView4 = VideoPlayerViewHolder.this.getPlayerView();
                    if (playerView4 != null) {
                        playerView4.hideController();
                    }
                } else {
                    AdsVideoPlayer playerView5 = VideoPlayerViewHolder.this.getPlayerView();
                    if (playerView5 != null) {
                        playerView5.showController();
                    }
                }
                VideoPlayerViewHolder videoPlayerViewHolder3 = VideoPlayerViewHolder.this;
                VideoPlayerViewHolder.fireGACustomEvent$default(videoPlayerViewHolder3, null, null, videoPlayerViewHolder3.getPercentVideoPlayed(), "video_paused", null, 19, null);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
                super.onLoadingChanged(z10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
                super.onMaxSeekToPreviousPositionChanged(j10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onMediaItemTransition(com.google.android.exoplayer2.HUx1xD hUx1xD, int i10) {
                super.onMediaItemTransition(hUx1xD, i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(com.google.android.exoplayer2.FOuNY fOuNY) {
                super.onMediaMetadataChanged(fOuNY);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onMetadata(com.google.android.exoplayer2.metadata.Metadata metadata) {
                super.onMetadata(metadata);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
                super.onPlayWhenReadyChanged(z10, i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(com.google.android.exoplayer2.Xad7syi xad7syi) {
                super.onPlaybackParametersChanged(xad7syi);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public void onPlaybackStateChanged(int playbackState) {
                AdsVideoPlayer playerView;
                Item item = VideoPlayerViewHolder.this.getItem();
                if (item != null) {
                    item.getmName();
                }
                Integer mediaItemCount = VideoPlayerViewHolder.this.getSfExoPlayer().getMediaItemCount();
                if (mediaItemCount != null && mediaItemCount.intValue() == 0) {
                    return;
                }
                if (playbackState == 1 || playbackState == 2) {
                    Item item2 = VideoPlayerViewHolder.this.getItem();
                    Object videoStateFromKey = item2 != null ? item2.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSE) : null;
                    Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
                    Item item3 = VideoPlayerViewHolder.this.getItem();
                    Object videoStateFromKey2 = item3 != null ? item3.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON) : null;
                    SFConstants.VIDEO_PAUSED_BY video_paused_by = videoStateFromKey2 instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey2 : null;
                    if (bool != null) {
                        VideoPlayerViewHolder videoPlayerViewHolder = VideoPlayerViewHolder.this;
                        if (!bool.booleanValue() || video_paused_by == null) {
                            return;
                        }
                        if (video_paused_by == SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH || video_paused_by == SFConstants.VIDEO_PAUSED_BY.NO_INTERNET) {
                            videoPlayerViewHolder.getBinding().videoThumbnail.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (playbackState == 3) {
                    VideoPlayerViewHolder.this.sendVideoQuartileData();
                    return;
                }
                if (playbackState != 4) {
                    return;
                }
                Item item4 = VideoPlayerViewHolder.this.getItem();
                if (item4 != null) {
                    item4.setVideoState(SFConstants.VIDEO_STATE_KEYS.ENDED, Boolean.TRUE);
                }
                Item item5 = VideoPlayerViewHolder.this.getItem();
                if (item5 != null) {
                    item5.setVideoState(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS, 0L);
                }
                Item item6 = VideoPlayerViewHolder.this.getItem();
                if (item6 != null) {
                    VideoPlayerViewHolder.this.setImage(item6);
                }
                if (!VideoPlayerViewHolder.this.getIsCarouselMode() && (playerView = VideoPlayerViewHolder.this.getPlayerView()) != null) {
                    playerView.setControllerAutoShow(true);
                }
                VideoPlayerViewHolder.this.setExoControlGroupVisibility(0);
                AdsVideoPlayer playerView2 = VideoPlayerViewHolder.this.getPlayerView();
                if (playerView2 != null) {
                    playerView2.onVideoPlaybackCompleted();
                }
                VideoPlayerViewHolder.fireGACustomEvent$default(VideoPlayerViewHolder.this, null, null, null, GAUtil.INLINE_VIDEO_VIEWED_100, null, 23, null);
                VideoPlayerViewHolder.this.isVideoQuartileEventStarted = true;
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
                super.onPlaybackSuppressionReasonChanged(i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public void onPlayerError(com.google.android.exoplayer2.OTtpwH error) {
                Intrinsics.checkNotNullParameter(error, "error");
                super.onPlayerError(error);
                Item item = VideoPlayerViewHolder.this.getItem();
                if (item != null) {
                    item.getmName();
                }
                error.getMessage();
                VideoPlayerViewHolder.this.getBinding().ivMute.setVisibility(8);
                VideoPlayerViewHolder.this.getBinding().videoLoader.setVisibility(8);
                LogUtils.printStackTrace(error);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(com.google.android.exoplayer2.OTtpwH oTtpwH) {
                super.onPlayerErrorChanged(oTtpwH);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
                super.onPlayerStateChanged(z10, i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(com.google.android.exoplayer2.FOuNY fOuNY) {
                super.onPlaylistMetadataChanged(fOuNY);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
                super.onPositionDiscontinuity(i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                super.onRenderedFirstFrame();
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
                super.onRepeatModeChanged(i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
                super.onSeekBackIncrementChanged(j10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
                super.onSeekForwardIncrementChanged(j10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            @Deprecated
            public /* bridge */ /* synthetic */ void onSeekProcessed() {
                super.onSeekProcessed();
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
                super.onShuffleModeEnabledChanged(z10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
                super.onSkipSilenceEnabledChanged(z10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
                super.onSurfaceSizeChanged(i10, i11);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onTimelineChanged(com.google.android.exoplayer2.FgkUs1 fgkUs1, int i10) {
                super.onTimelineChanged(fgkUs1, i10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(nr8mxeqi.RkdvoZ rkdvoZ) {
                super.onTrackSelectionParametersChanged(rkdvoZ);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            @Deprecated
            public /* bridge */ /* synthetic */ void onTracksChanged(muq3905x.Db8eU7XV db8eU7XV, nr8mxeqi.JmXmcSi jmXmcSi) {
                super.onTracksChanged(db8eU7XV, jmXmcSi);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onTracksInfoChanged(com.google.android.exoplayer2.Kb9URZ kb9URZ) {
                super.onTracksInfoChanged(kb9URZ);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(tbabm.RkdvoZ rkdvoZ) {
                super.onVideoSizeChanged(rkdvoZ);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
                super.onVolumeChanged(f10);
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(com.google.android.exoplayer2.MHwrO.N1vNRFSd n1vNRFSd, com.google.android.exoplayer2.MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
                super.onPositionDiscontinuity(n1vNRFSd, n1vNRFSd2, i10);
            }
        });
    }

    private final void registerMediaReceiver() {
        getVolumeChangeHelper().registerVolumeChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendVideoEvent$lambda$25(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, VideoPlayerViewHolder videoPlayerViewHolder, String str14) {
        HashMap<String, Object> map = new HashMap<>();
        if (!StringUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            map.put(GAUtil.EVENT, str);
        }
        if (!StringUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            map.put("vertical_name", str2);
        }
        if (!StringUtils.isEmpty(str3)) {
            Intrinsics.checkNotNull(str3);
            map.put("screenName", str3);
        }
        if (!StringUtils.isEmpty(str4)) {
            Intrinsics.checkNotNull(str4);
            map.put("event_action", str4);
        }
        if (!StringUtils.isEmpty(str5)) {
            Intrinsics.checkNotNull(str5);
            map.put("event_value", str5);
        }
        if (!StringUtils.isEmpty(str6)) {
            Intrinsics.checkNotNull(str6);
            map.put("event_category", str6);
        }
        if (!StringUtils.isEmpty(str7)) {
            Intrinsics.checkNotNull(str7);
            map.put("bannerId", str7);
        }
        if (!StringUtils.isEmpty(str8)) {
            Intrinsics.checkNotNull(str8);
            map.put(GAUtil.CAMPAIGN_ID, str8);
        }
        if (!StringUtils.isEmpty(str9)) {
            Intrinsics.checkNotNull(str9);
            map.put("view_id", str9);
        }
        if (!StringUtils.isEmpty(str10)) {
            Intrinsics.checkNotNull(str10);
            map.put("event_label", str10);
        }
        if (!StringUtils.isEmpty(str11)) {
            Intrinsics.checkNotNull(str11);
            map.put("event_label2", str11);
        }
        if (!StringUtils.isEmpty(str12)) {
            Intrinsics.checkNotNull(str12);
            map.put("request_id", str12);
        }
        if (str13 != null) {
            map.put("ads_selection_id", str13);
        }
        if (videoPlayerViewHolder.getCarouselItemIndex() != -1) {
            map.put(GAUtil.CAROUSEL_ITEM_INDEX, Integer.valueOf(videoPlayerViewHolder.getCarouselItemIndex()));
        }
        ISFContainerDataProvider isfContainerDataProvider = videoPlayerViewHolder.getmCustomAction().getIsfContainerDataProvider();
        map.put("is_dark", Boolean.valueOf(isfContainerDataProvider != null ? isfContainerDataProvider.get$isDark() : false));
        map.put("storefront_ui_type", videoPlayerViewHolder.getStorefrontUIType());
        if (StringUtils.isEmpty(str14)) {
            map.toString();
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(GAUtil.KEY_CUSTOM_EVENT, map, SFArtifact.getInstance().getContext());
        } else {
            map.toString();
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(str14, map, SFArtifact.getInstance().getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendVideoQuartileData$lambda$3(VideoPlayerViewHolder videoPlayerViewHolder) {
        AdsVideoPlayer adsVideoPlayer = videoPlayerViewHolder.playerView;
        if (adsVideoPlayer != null) {
            adsVideoPlayer.onFirstQuartilePlaybackCompleted();
        }
        fireGACustomEvent$default(videoPlayerViewHolder, null, null, null, GAUtil.INLINE_VIDEO_VIEWED_25, null, 23, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendVideoQuartileData$lambda$4(VideoPlayerViewHolder videoPlayerViewHolder) {
        AdsVideoPlayer adsVideoPlayer = videoPlayerViewHolder.playerView;
        if (adsVideoPlayer != null) {
            adsVideoPlayer.onSecondQuartilePlaybackCompleted();
        }
        fireGACustomEvent$default(videoPlayerViewHolder, null, null, null, GAUtil.INLINE_VIDEO_VIEWED_50, null, 23, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendVideoQuartileData$lambda$5(VideoPlayerViewHolder videoPlayerViewHolder) {
        AdsVideoPlayer adsVideoPlayer = videoPlayerViewHolder.playerView;
        if (adsVideoPlayer != null) {
            adsVideoPlayer.onThirdQuartilePlaybackCompleted();
        }
        fireGACustomEvent$default(videoPlayerViewHolder, null, null, null, GAUtil.INLINE_VIDEO_VIEWED_75, null, 23, null);
        return Unit.INSTANCE;
    }

    private final void setCtaBg(TextView ctaText, Item item) {
        ctaText.setText(item.getCta().getLabel());
        SFPalette.TEXT text = SFPalette.TEXT.HEADER_CTA_TEXT_COLOR;
        int i10 = R.color.color_2F81ED;
        ItemCTA cta = item.getCta();
        SFPaletteUtility.setSfTextColor(ctaText, SFPaletteUtility.createSfTextColor(text, i10, cta != null ? cta.getTextColor() : null, this.customAction));
        WidgetUtil.INSTANCE.updateContainerBackground((View) ctaText, SFPaletteUtility.createSfBgColor(SFPalette.BG.REFERRAL_ITEM_BG, R.color.sf_new_white, null, this.customAction), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.REFERRAL_ITEM_BORDER, R.color.color_00b9f5, null, this.customAction), (Integer) 1);
    }

    private final void setCtaClickListener(TextView ctaText, final Item item) {
        if (ctaText != null) {
            ctaText.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.KvB4f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayerViewHolder.setCtaClickListener$lambda$17(this.njNibPNp, item, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$17(VideoPlayerViewHolder videoPlayerViewHolder, Item item, View view) {
        AdsVideoPlayer adsVideoPlayer = videoPlayerViewHolder.playerView;
        if (adsVideoPlayer != null) {
            adsVideoPlayer.onVideoClickInteraction();
        }
        DeeplLinkHandler.INSTANCE.fireDeeplinkWithoutGA(item, 0, CustomActionHelper.INSTANCE.getHostActivity(videoPlayerViewHolder.binding.getRoot().getContext(), videoPlayerViewHolder.customAction));
        fireGACustomEvent$default(videoPlayerViewHolder, null, null, videoPlayerViewHolder.getPercentVideoPlayed(), GAUtil.INLINE_VIDEO_CTA_CLICKED, null, 19, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExoControlGroupVisibility(int visibility) {
        this.binding.exoControlGroup.setVisibility(visibility);
        if (this.isCarouselMode) {
            return;
        }
        this.binding.grpExoPlay.setVisibility(visibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImage(Item item) {
        String title;
        Object orDefault = item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
        ImageUtility imageUtility = ImageUtility.getInstance();
        SFBaseImageView sFBaseImageView = this.binding.videoThumbnail;
        String str = item.getmImageUrl();
        Context context = this.binding.getRoot().getContext();
        String verticalName = item.getVerticalName();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageUtility.loadImageWithOutCornerRadius(sFBaseImageView, str, false, context, verticalName, WidgetUtil.getFallbackDrawable(context2, this.customAction), null, metaDetails);
        this.binding.videoThumbnail.setVisibility(0);
        if (StringUtils.isEmpty(item.getmName())) {
            net.one97.storefront.modal.sfcommon.View view = this.currentView;
            if (StringUtils.isEmpty(view != null ? view.getTitle() : null)) {
                title = "video widget";
            } else {
                net.one97.storefront.modal.sfcommon.View view2 = this.currentView;
                Intrinsics.checkNotNull(view2);
                title = view2.getTitle();
            }
        } else {
            title = item.getmName();
        }
        this.binding.videoThumbnail.setContentDescription(title);
    }

    private final void setMediaReceiver() {
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setVolumeChangeHelper(new VolumeChangeHelper(context));
    }

    private final void setNetworkCallback() {
        Object systemService = this.binding.getRoot().getContext().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        this.connectivityManager = connectivityManager;
        this.isNetworkRegistered = true;
        if (connectivityManager == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("connectivityManager");
                connectivityManager = null;
            } catch (Exception e10) {
                e10.getMessage();
                this.isNetworkRegistered = false;
                return;
            }
        }
        connectivityManager.registerDefaultNetworkCallback(new C28131());
    }

    private final ArrayList<View> setPageAndWidgetObstruction() {
        ISFContainerDataProvider isfContainerDataProvider;
        Function0<List<View>> pageObstructions;
        CustomAction customAction = this.customAction;
        List<View> listInvoke = (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null || (pageObstructions = isfContainerDataProvider.getPageObstructions()) == null) ? null : pageObstructions.invoke();
        ArrayList<View> arrayList = listInvoke != null ? new ArrayList<>(listInvoke) : null;
        if (arrayList != null) {
            arrayList.add(this.binding.grpExoPlay);
        }
        if (arrayList != null) {
            arrayList.add(this.binding.ivMute);
        }
        if (arrayList != null) {
            arrayList.add(this.binding.bigPlayButton);
        }
        if (arrayList != null) {
            arrayList.add(this.binding.grpTvCtaRl);
        }
        Objects.toString(arrayList);
        Objects.toString(listInvoke);
        return arrayList;
    }

    private final void setScrollCallback() {
        if (this.isCarouselMode) {
            return;
        }
        ViewGroup viewGroup = this.parent;
        if (viewGroup != null) {
            viewGroup.getId();
        }
        ViewGroup viewGroup2 = this.parent;
        if (viewGroup2 instanceof RecyclerView) {
            ((RecyclerView) viewGroup2).addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.VideoPlayerViewHolder.setScrollCallback.1
                @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    RecyclerView.VI3TfJlk layoutManager = ((RecyclerView) VideoPlayerViewHolder.this.getParent()).getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    ((RecyclerView) VideoPlayerViewHolder.this.getParent()).getGlobalVisibleRect(new Rect());
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                    View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(iFindLastVisibleItemPosition);
                    Item item = VideoPlayerViewHolder.this.getItem();
                    Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT) : null;
                    Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
                    if (Intrinsics.areEqual(viewFindViewByPosition2, VideoPlayerViewHolder.this.itemView) && bool != null) {
                        VideoPlayerViewHolder videoPlayerViewHolder = VideoPlayerViewHolder.this;
                        boolean zBooleanValue = bool.booleanValue();
                        double visibleHeightPercentage = WidgetUtil.INSTANCE.getVisibleHeightPercentage(viewFindViewByPosition2);
                        if (!zBooleanValue && visibleHeightPercentage > 50.0d) {
                            Item item2 = videoPlayerViewHolder.getItem();
                            if (item2 != null) {
                                item2.setVideoState(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, Boolean.TRUE);
                            }
                            videoPlayerViewHolder.playVideoInViewPort();
                        } else if (zBooleanValue && visibleHeightPercentage < 50.0d) {
                            Item item3 = videoPlayerViewHolder.getItem();
                            if (item3 != null) {
                                item3.setVideoState(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, Boolean.FALSE);
                            }
                            videoPlayerViewHolder.stopVideoOutViewPort();
                        }
                    }
                    if (!Intrinsics.areEqual(viewFindViewByPosition, VideoPlayerViewHolder.this.itemView) || bool == null) {
                        return;
                    }
                    VideoPlayerViewHolder videoPlayerViewHolder2 = VideoPlayerViewHolder.this;
                    boolean zBooleanValue2 = bool.booleanValue();
                    double visibleHeightPercentage2 = WidgetUtil.INSTANCE.getVisibleHeightPercentage(viewFindViewByPosition);
                    if (!zBooleanValue2 && visibleHeightPercentage2 > 50.0d) {
                        Item item4 = videoPlayerViewHolder2.getItem();
                        if (item4 != null) {
                            item4.setVideoState(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, Boolean.TRUE);
                        }
                        videoPlayerViewHolder2.playVideoInViewPort();
                        return;
                    }
                    if (!zBooleanValue2 || visibleHeightPercentage2 >= 50.0d) {
                        return;
                    }
                    Item item5 = videoPlayerViewHolder2.getItem();
                    if (item5 != null) {
                        item5.setVideoState(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, Boolean.FALSE);
                    }
                    videoPlayerViewHolder2.stopVideoOutViewPort();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SfExoPlayer sfExoPlayer_delegate$lambda$0(VideoPlayerViewHolder videoPlayerViewHolder) {
        Context context = videoPlayerViewHolder.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new SfExoPlayer(context);
    }

    private final void unMuteVideo(boolean eventRequired) {
        getSfExoPlayer().unMuteVideo();
        Item item = this.item;
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE, Boolean.FALSE);
        }
        this.binding.ivMute.setImageResource(R.drawable.sf_mute_btn);
        this.binding.ivMute.setContentDescription(getContext().getString(R.string.mute_btn));
        if (hasVideoUrl(this.item) && eventRequired) {
            fireGACustomEvent$default(this, null, null, getPercentVideoPlayed(), GAUtil.INLINE_AUDIO_UNMUTE, null, 19, null);
        }
    }

    private final void unregisterMediaReceiver() {
        getVolumeChangeHelper().unregisterReceiver();
    }

    private final void updateWidgetForV2Type() {
        ViewGroup.LayoutParams layoutParams = this.binding.accCvParent.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        marginLayoutParams.leftMargin = (int) widgetUtil.getWLeftRightMarginV2();
        marginLayoutParams.topMargin = (int) widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2();
        marginLayoutParams.rightMargin = (int) widgetUtil.getWLeftRightMarginV2();
        marginLayoutParams.bottomMargin = (int) widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2();
        this.binding.accCvParent.setLayoutParams(marginLayoutParams);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView grpTvCta = this.binding.grpTvCta;
        Intrinsics.checkNotNullExpressionValue(grpTvCta, "grpTvCta");
        companion.setCustomFont(grpTvCta, this.binding.grpTvCta.getContext(), SFConstants.INTER_SEMIBOLD);
    }

    public final LytItemVideoPlayerBinding getBinding() {
        return this.binding;
    }

    public int getCarouselItemIndex() {
        return -1;
    }

    /* JADX INFO: renamed from: getCategory */
    public String getViewType() {
        return GAUtil.KEY_INLINE_VIDEO_WIDGET;
    }

    public final net.one97.storefront.modal.sfcommon.View getCurrentView() {
        return this.currentView;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final Item getItem() {
        return this.item;
    }

    public final androidx.lifecycle.VI3TfJlk.MY3jR getLc() {
        return this.lc;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    public final AdsVideoPlayer getPlayerView() {
        return this.playerView;
    }

    public final SfExoPlayer getSfExoPlayer() {
        return (SfExoPlayer) this.sfExoPlayer.getValue();
    }

    public final VolumeChangeHelper getVolumeChangeHelper() {
        VolumeChangeHelper volumeChangeHelper = this.volumeChangeHelper;
        if (volumeChangeHelper != null) {
            return volumeChangeHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("volumeChangeHelper");
        return null;
    }

    public final boolean hasVideoUrl(Item item) {
        if ((item != null ? item.getVideoUrl() : null) == null) {
            return false;
        }
        String videoUrl = item.getVideoUrl();
        Intrinsics.checkNotNullExpressionValue(videoUrl, "getVideoUrl(...)");
        return videoUrl.length() > 0;
    }

    /* JADX INFO: renamed from: isCarouselMode, reason: from getter */
    public final boolean getIsCarouselMode() {
        return this.isCarouselMode;
    }

    @Override // net.one97.storefront.view.viewholder.MediaListener
    public void isVolumeMuted(boolean isDeviceMuted) {
        Item item = this.item;
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE) : null;
        Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
        if (bool != null) {
            if (bool.booleanValue() && !isDeviceMuted) {
                unMuteVideo(true);
            }
            if (bool.booleanValue() || !isDeviceMuted) {
                return;
            }
            muteVideo(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String videoUrl;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(view, this.binding.ivMute)) {
            Item item = this.item;
            Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE) : null;
            Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
            if (bool == null || bool.booleanValue()) {
                unMuteVideo(true);
                return;
            } else {
                muteVideo(true);
                return;
            }
        }
        if (!Intrinsics.areEqual(view, this.binding.bigPlayButton)) {
            if (!Intrinsics.areEqual(view, this.binding.grpTvCta)) {
                if (Intrinsics.areEqual(view, this.binding.grpExoPlay)) {
                    playVideoAgain();
                    hideGroupExoControlsWithDelay();
                    return;
                }
                return;
            }
            AdsVideoPlayer adsVideoPlayer = this.playerView;
            if (adsVideoPlayer != null) {
                adsVideoPlayer.onVideoClickInteraction();
            }
            DeeplLinkHandler.INSTANCE.fireDeeplinkWithoutGA(this.item, 0, CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), this.customAction));
            fireGACustomEvent$default(this, null, null, null, GAUtil.INLINE_VIDEO_CTA_CLICKED, null, 23, null);
            return;
        }
        if (p497q7.Lx1jI.eGN7m5(this.binding.getRoot().getContext())) {
            SfExoPlayer sfExoPlayer = getSfExoPlayer();
            Item item2 = this.item;
            if (item2 == null || (videoUrl = item2.getVideoUrl()) == null) {
                videoUrl = "";
            }
            SfExoPlayer.setupMediaItem$default(sfExoPlayer, videoUrl, false, 2, null);
            com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
            if (player != null) {
                player.ydGaB1bU(true);
            }
            this.binding.bigPlayButton.setVisibility(8);
            this.binding.videoLoader.setVisibility(0);
            fireGACustomEvent$default(this, GAUtil.AUTO_PLAY_FALSE, null, "0", GAUtil.VIDEO_PLAY_CLICKED, null, 18, null);
        }
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        AdsVideoPlayer adsVideoPlayer;
        HashMap<Object, Object> stateMap;
        Item item;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        Objects.toString(event);
        this.lc = event;
        int i10 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                LogUtils.d("ads-obstruction", "player releasing");
                Item item2 = this.item;
                if (item2 != null) {
                    item2.setVideoState(SFConstants.VIDEO_STATE_KEYS.PLAY_COUNT, 0);
                }
                getSfExoPlayer().releasePlayer();
                AdsVideoPlayer adsVideoPlayer2 = this.playerView;
                if (adsVideoPlayer2 != null) {
                    adsVideoPlayer2.releaseVideoPlayer();
                }
                unregisterMediaReceiver();
                return;
            }
            com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
            if (player != null) {
                player.ydGaB1bU(false);
            }
            getSfExoPlayer().onPausePlayer();
            Item item3 = this.item;
            Object videoStateFromKey = item3 != null ? item3.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON) : null;
            SFConstants.VIDEO_PAUSED_BY video_paused_by = videoStateFromKey instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey : null;
            Objects.toString(video_paused_by);
            if ((video_paused_by == null || video_paused_by != SFConstants.VIDEO_PAUSED_BY.USER) && (item = this.item) != null) {
                item.setVideoState(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON, p497q7.Lx1jI.eGN7m5(this.binding.getRoot().getContext()) ? SFConstants.VIDEO_PAUSED_BY.OS : SFConstants.VIDEO_PAUSED_BY.NO_INTERNET);
                return;
            }
            return;
        }
        Item item4 = this.item;
        Object videoStateFromKey2 = item4 != null ? item4.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT) : null;
        Boolean bool = videoStateFromKey2 instanceof Boolean ? (Boolean) videoStateFromKey2 : null;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        Item item5 = this.item;
        Object videoStateFromKey3 = item5 != null ? item5.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON) : null;
        SFConstants.VIDEO_PAUSED_BY video_paused_by2 = videoStateFromKey3 instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey3 : null;
        if (video_paused_by2 != null && (video_paused_by2 != SFConstants.VIDEO_PAUSED_BY.NO_INTERNET || !p497q7.Lx1jI.eGN7m5(this.binding.getRoot().getContext()))) {
            if (video_paused_by2 == SFConstants.VIDEO_PAUSED_BY.OS) {
                this.binding.videoLoader.setVisibility(8);
                setExoControlGroupVisibility(0);
                return;
            }
            return;
        }
        Item item6 = this.item;
        if (item6 != null && (stateMap = item6.getStateMap()) != null) {
            stateMap.remove(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON);
        }
        getSfExoPlayer().onResumePlayer();
        if (!this.isCarouselMode && (adsVideoPlayer = this.playerView) != null) {
            adsVideoPlayer.setControllerAutoShow(true);
        }
        Item item7 = this.item;
        Object videoStateFromKey4 = item7 != null ? item7.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS) : null;
        Long l10 = videoStateFromKey4 instanceof Long ? (Long) videoStateFromKey4 : null;
        if ((l10 != null ? l10.longValue() : 0L) == 0) {
            forcePlayVideo();
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(final SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        Item item;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder, view);
        if (view != null && (items = view.getItems()) != null && (item = (Item) CollectionsKt.firstOrNull((List) items)) != null) {
            this.item = item;
        }
        holder.itemView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.V1NyTkH
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerViewHolder.onViewAttachedToWindow$lambda$22(this.njNibPNp, holder);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, view);
        if (view == null || (items = view.getItems()) == null || items.isEmpty()) {
            return;
        }
        Item item = (Item) CollectionsKt.first((List) items);
        this.item = item;
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW, Boolean.FALSE);
        }
    }

    public void playVideoInViewPort() {
        Item item = this.item;
        if (item == null || !item.isValidVideo()) {
            return;
        }
        Object videoStateFromKey = item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON);
        SFConstants.VIDEO_PAUSED_BY video_paused_by = videoStateFromKey instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey : null;
        Objects.toString(video_paused_by);
        if (video_paused_by != null) {
            if (video_paused_by == SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH) {
                com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
                if (player != null) {
                    player.ydGaB1bU(true);
                }
                getSfExoPlayer().onResumePlayer();
            } else if (video_paused_by == SFConstants.VIDEO_PAUSED_BY.NO_INTERNET && p497q7.Lx1jI.eGN7m5(this.binding.getRoot().getContext())) {
                AdsVideoPlayer adsVideoPlayer = this.playerView;
                if (adsVideoPlayer != null) {
                    adsVideoPlayer.hideController();
                }
                forcePlayVideo();
            }
        }
        Object videoStateFromKey2 = item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS);
        Long l10 = videoStateFromKey2 instanceof Long ? (Long) videoStateFromKey2 : null;
        if ((l10 != null ? l10.longValue() : 0L) == 0 && p497q7.Lx1jI.eGN7m5(this.binding.getRoot().getContext())) {
            com.google.android.exoplayer2.PGzD6265 player2 = getSfExoPlayer().getPlayer();
            if (player2 != null) {
                player2.ydGaB1bU(true);
            }
            AdsVideoPlayer adsVideoPlayer2 = this.playerView;
            if (adsVideoPlayer2 != null) {
                adsVideoPlayer2.hideController();
            }
            getSfExoPlayer().onResumePlayer();
        }
    }

    public final void sendVideoEvent(final String event, final String screenName, final String verticalName, final String label, final String label2, final String eventName, final String value, final String category, final String action, final String bannerId, final String campaignId, final String viewId, final String requestId, final String adsSelectionId) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.view.viewholder.UWnL2i
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerViewHolder.sendVideoEvent$lambda$25(event, verticalName, screenName, action, value, category, bannerId, campaignId, viewId, label, label2, requestId, adsSelectionId, this, eventName);
            }
        });
    }

    public final void sendVideoQuartileData() {
        getSfExoPlayer().getTotalDuration();
        if (this.isVideoQuartileEventStarted) {
            this.isVideoQuartileEventStarted = false;
            getSfExoPlayer().createMessage(true, (long) getSfExoPlayer().getQurtileTime(0.25d), new Function0() { // from class: net.one97.storefront.view.viewholder.VAi7Yi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VideoPlayerViewHolder.sendVideoQuartileData$lambda$3(this.njNibPNp);
                }
            });
            getSfExoPlayer().createMessage(true, (long) getSfExoPlayer().getQurtileTime(0.5d), new Function0() { // from class: net.one97.storefront.view.viewholder.TcB7WRNu
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VideoPlayerViewHolder.sendVideoQuartileData$lambda$4(this.njNibPNp);
                }
            });
            getSfExoPlayer().createMessage(true, (long) getSfExoPlayer().getQurtileTime(0.75d), new Function0() { // from class: net.one97.storefront.view.viewholder.ND6vh
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VideoPlayerViewHolder.sendVideoQuartileData$lambda$5(this.njNibPNp);
                }
            });
        }
    }

    public final void setCurrentView(net.one97.storefront.modal.sfcommon.View view) {
        this.currentView = view;
    }

    public final void setGaListener(IGAHandlerListener iGAHandlerListener) {
        this.gaListener = iGAHandlerListener;
    }

    public final void setItem(Item item) {
        this.item = item;
    }

    public final void setLc(androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        this.lc = mY3jR;
    }

    public final void setPlayerView(AdsVideoPlayer adsVideoPlayer) {
        this.playerView = adsVideoPlayer;
    }

    public final void setVolumeChangeHelper(VolumeChangeHelper volumeChangeHelper) {
        Intrinsics.checkNotNullParameter(volumeChangeHelper, "<set-?>");
        this.volumeChangeHelper = volumeChangeHelper;
    }

    public void stopVideoOutViewPort() {
        Item item = this.item;
        if (item == null || !item.isValidVideo()) {
            return;
        }
        item.setVideoState(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS, Long.valueOf(getSfExoPlayer().getCurrentPosition()));
        Object videoStateFromKey = item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSE);
        SFConstants.VIDEO_PAUSED_BY video_paused_by = null;
        Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
        SFConstants.VIDEO_STATE_KEYS video_state_keys = SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON;
        Object videoStateFromKey2 = item.getVideoStateFromKey(video_state_keys);
        SFConstants.VIDEO_PAUSED_BY video_paused_by2 = videoStateFromKey2 instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey2 : null;
        Objects.toString(video_paused_by2);
        if (bool == null || !bool.booleanValue()) {
            video_paused_by = SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH;
        } else if (bool.booleanValue() && video_paused_by2 == null) {
            video_paused_by = SFConstants.VIDEO_PAUSED_BY.USER;
        }
        if (video_paused_by != null) {
            item.setVideoState(video_state_keys, video_paused_by);
        }
        com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
        if (player != null) {
            player.ydGaB1bU(false);
        }
        getSfExoPlayer().onPausePlayer();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerViewHolder(LytItemVideoPlayerBinding mViewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup, boolean z10) {
        super(mViewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(mViewBinding, "mViewBinding");
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.parent = viewGroup;
        this.isCarouselMode = z10;
        this.isNetworkRegistered = true;
        this.binding = mViewBinding;
        this.df = new DecimalFormat("#.#");
        this.isVideoQuartileEventStarted = true;
        this.sfExoPlayer = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.DVE5E
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoPlayerViewHolder.sfExoPlayer_delegate$lambda$0(this.njNibPNp);
            }
        });
        mViewBinding.ivMute.setVisibility(8);
        mViewBinding.ivMute.setOnClickListener(this);
        mViewBinding.bigPlayButton.setOnClickListener(this);
        mViewBinding.accRlParent.setOnClickListener(this);
        mViewBinding.grpExoPlay.setOnClickListener(this);
        mViewBinding.grpTvCta.setOnClickListener(this);
        setMediaReceiver();
        registerMediaReceiver();
        setNetworkCallback();
        setScrollCallback();
        getSfExoPlayer().createMessage(false, 1L, new Function0() { // from class: net.one97.storefront.view.viewholder.UqxrpY
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoPlayerViewHolder._init_$lambda$1(this.njNibPNp);
            }
        });
        getSfExoPlayer().createMessage(false, 2000L, new Function0() { // from class: net.one97.storefront.view.viewholder.GUko5pr
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoPlayerViewHolder._init_$lambda$2(this.njNibPNp);
            }
        });
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            updateWidgetForV2Type();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        Long l10;
        Long l11;
        Boolean bool;
        Boolean bool2;
        ConstraintLayout constraintLayout;
        net.one97.storefront.modal.sfcommon.View view2;
        SFJsonObject propertiesMap;
        net.one97.storefront.modal.sfcommon.View view3;
        SFJsonObject propertiesMap2;
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        androidx.lifecycle.VI3TfJlk lifecycle;
        View viewInflate;
        List<Item> items;
        Item item;
        super.doBinding(view);
        if (!this.isNetworkRegistered) {
            setNetworkCallback();
        }
        if (this.item == null && view != null && (items = view.getItems()) != null && (item = (Item) CollectionsKt.firstOrNull((List) items)) != null) {
            this.item = item;
        }
        this.currentView = view;
        handleGAImpression(this.item, 0);
        Item item2 = this.item;
        if (item2 != null) {
            if (hasVideoUrl(item2)) {
                TextView textView = null;
                if (this.playerView == null) {
                    ViewStub viewStubRjljd6i = this.binding.test.rjljd6i();
                    if (viewStubRjljd6i != null) {
                        viewInflate = viewStubRjljd6i.inflate();
                    } else {
                        viewInflate = null;
                    }
                    Intrinsics.checkNotNull(viewInflate);
                    if (viewInflate instanceof AdsVideoPlayer) {
                        AdsVideoPlayer adsVideoPlayer = (AdsVideoPlayer) viewInflate;
                        this.playerView = adsVideoPlayer;
                        if (adsVideoPlayer != null) {
                            adsVideoPlayer.setResizeMode(3);
                            if (this.isCarouselMode) {
                                adsVideoPlayer.setUseController(false);
                                adsVideoPlayer.setControllerAutoShow(false);
                            }
                            adsVideoPlayer.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.RImouE
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    VideoPlayerViewHolder.fireGACustomEvent$default(this.njNibPNp, null, null, null, GAUtil.INLINE_VIDEO_TAPPED, null, 23, null);
                                }
                            });
                            adsVideoPlayer.setControllerShowTimeoutMs(2000);
                        }
                        playerListener();
                    }
                }
                AdsVideoPlayer adsVideoPlayer2 = this.playerView;
                if (adsVideoPlayer2 != null) {
                    adsVideoPlayer2.setPlayer(getSfExoPlayer().getPlayer());
                }
                AdsVideoPlayer adsVideoPlayer3 = this.playerView;
                if (adsVideoPlayer3 != null) {
                    adsVideoPlayer3.hideController();
                }
                CustomAction customAction = this.customAction;
                if (customAction != null && (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) != null && (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) != null && (lifecycle = lifeCycleOwner.getLifecycle()) != null) {
                    lifecycle.eszJ2B0a(this);
                }
                SfAdsManager sfAdsManager = SfAdsManager.INSTANCE;
                AdsVideoPlayer adsVideoPlayer4 = this.playerView;
                Intrinsics.checkNotNull(adsVideoPlayer4, "null cannot be cast to non-null type android.view.View");
                sfAdsManager.submitItemForSfOmAndEVTForVideoWidget(adsVideoPlayer4, this.item, this.customAction, setPageAndWidgetObstruction());
                SFConstants.VIDEO_STATE_KEYS video_state_keys = SFConstants.VIDEO_STATE_KEYS.START_TIME;
                Object videoStateFromKey = item2.getVideoStateFromKey(video_state_keys);
                if (videoStateFromKey instanceof Long) {
                    l10 = (Long) videoStateFromKey;
                } else {
                    l10 = null;
                }
                long jLongValue = 0;
                if (l10 == null || l10.longValue() == 0) {
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    Item item3 = this.item;
                    if (item3 != null) {
                        item3.setVideoState(video_state_keys, lValueOf);
                    }
                }
                AdsVideoPlayer adsVideoPlayer5 = this.playerView;
                if (adsVideoPlayer5 != null) {
                    adsVideoPlayer5.setVisibility(0);
                }
                this.binding.ivMute.setVisibility(8);
                Object videoStateFromKey2 = item2.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS);
                if (videoStateFromKey2 instanceof Long) {
                    l11 = (Long) videoStateFromKey2;
                } else {
                    l11 = null;
                }
                Object videoStateFromKey3 = item2.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.ENDED);
                if (videoStateFromKey3 instanceof Boolean) {
                    bool = (Boolean) videoStateFromKey3;
                } else {
                    bool = null;
                }
                Object videoStateFromKey4 = item2.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE);
                if (videoStateFromKey4 instanceof Boolean) {
                    bool2 = (Boolean) videoStateFromKey4;
                } else {
                    bool2 = null;
                }
                if (!p497q7.Lx1jI.eGN7m5(this.binding.getRoot().getContext()) && view != null && !view.isCacheResponse() && (view3 = this.currentView) != null && (propertiesMap2 = view3.getPropertiesMap()) != null && propertiesMap2.getBoolean(SFConstants.AUTO_PLAY)) {
                    this.binding.videoLoader.setVisibility(0);
                }
                if (bool2 != null && !bool2.booleanValue()) {
                    unMuteVideo(false);
                } else {
                    muteVideo(false);
                }
                if (l11 != null && l11.longValue() == 0) {
                    setExoControlGroupVisibility(8);
                    this.binding.grpExoPlay.setImageResource(R.drawable.sf_ic_play);
                    setImage(item2);
                } else if (bool != null) {
                    if (!bool.booleanValue()) {
                        com.google.android.exoplayer2.PGzD6265 player = getSfExoPlayer().getPlayer();
                        if (player != null) {
                            if (l11 != null) {
                                jLongValue = l11.longValue();
                            }
                            player.rjljd6i(jLongValue);
                        }
                    } else {
                        setExoControlGroupVisibility(0);
                    }
                }
                Integer mediaItemCount = getSfExoPlayer().getMediaItemCount();
                if (mediaItemCount != null && mediaItemCount.intValue() == 0) {
                    if (view != null && !view.isCacheResponse() && (view2 = this.currentView) != null && (propertiesMap = view2.getPropertiesMap()) != null && propertiesMap.getBoolean(SFConstants.AUTO_PLAY)) {
                        SfExoPlayer sfExoPlayer = getSfExoPlayer();
                        String videoUrl = item2.getVideoUrl();
                        Intrinsics.checkNotNull(videoUrl);
                        SfExoPlayer.setupMediaItem$default(sfExoPlayer, videoUrl, false, 2, null);
                        this.binding.bigPlayButton.setVisibility(8);
                    } else {
                        this.binding.ivMute.setVisibility(8);
                        this.binding.bigPlayButton.setVisibility(0);
                    }
                }
                AdsVideoPlayer adsVideoPlayer6 = this.playerView;
                if (adsVideoPlayer6 != null) {
                    constraintLayout = (ConstraintLayout) adsVideoPlayer6.findViewById(R.id.cl_main_controller);
                } else {
                    constraintLayout = null;
                }
                if (constraintLayout != null) {
                    textView = (TextView) constraintLayout.findViewById(R.id.tv_cta);
                }
                TextView grpTvCta = this.binding.grpTvCta;
                Intrinsics.checkNotNullExpressionValue(grpTvCta, "grpTvCta");
                setCtaClickListener(textView, item2);
                if (item2.getCta() != null) {
                    item2.setUrl(item2.getCta().getUrl());
                    item2.setUrlType(item2.getCta().getUrlType());
                    Intrinsics.checkNotNull(textView);
                    setCtaBg(textView, item2);
                    setCtaBg(grpTvCta, item2);
                    if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
                        ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), aOrlEQzSQza.nYLeCb);
                        return;
                    }
                    return;
                }
                if (textView != null) {
                    textView.setVisibility(8);
                }
                grpTvCta.setVisibility(8);
                return;
            }
            if (hasThumbnail(item2)) {
                AdsVideoPlayer adsVideoPlayer7 = this.playerView;
                if (adsVideoPlayer7 != null) {
                    adsVideoPlayer7.setVisibility(8);
                }
                this.binding.ivMute.setVisibility(8);
                LytItemVideoPlayerBinding lytItemVideoPlayerBinding = this.binding;
                SFBaseImageView sFBaseImageView = lytItemVideoPlayerBinding.videoThumbnail;
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = lytItemVideoPlayerBinding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                sFBaseImageView.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(0)), this.customAction));
                this.binding.videoThumbnail.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ITxD9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        VideoPlayerViewHolder.doBinding$lambda$16$lambda$15(this.njNibPNp, view4);
                    }
                });
                setExoControlGroupVisibility(8);
                setImage(item2);
            }
        }
    }
}
