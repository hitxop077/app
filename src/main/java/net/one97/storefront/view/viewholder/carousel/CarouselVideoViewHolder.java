package net.one97.storefront.view.viewholder.carousel;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.LksRT6;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OTtpwH;
import com.google.android.exoplayer2.PGzD6265;
import com.google.android.exoplayer2.Xad7syi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import muq3905x.Db8eU7XV;
import net.one97.storefront.R;
import net.one97.storefront.ads.om.AdsVideoPlayer;
import net.one97.storefront.databinding.LytItemVideoPlayerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SfExoPlayer;
import net.one97.storefront.utils.VideoVisibilityUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewholder.VideoPlayerViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import nr8mxeqi.JmXmcSi;
import nr8mxeqi.RkdvoZ;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001[BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010\u001fJ\u000f\u0010,\u001a\u00020\u0016H\u0002¢\u0006\u0004\b,\u0010\u001fJ\u000f\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010\u001fJ\u000f\u0010.\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u001fJ\u000f\u0010/\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u0010\u001fJ\u000f\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00103\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b3\u00104J%\u00107\u001a\u00020\u00162\u0006\u00105\u001a\u00020#2\u0006\u0010 \u001a\u00020\u000e2\u0006\u00106\u001a\u00020\n¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00162\u0006\u0010 \u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0016¢\u0006\u0004\b<\u0010\u001fJ\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010\u001fJ\r\u0010>\u001a\u00020\u0016¢\u0006\u0004\b>\u0010\u001fJ\r\u0010?\u001a\u00020\u0016¢\u0006\u0004\b?\u0010\u001fJ\r\u0010@\u001a\u00020\u0016¢\u0006\u0004\b@\u0010\u001fJ\r\u0010A\u001a\u00020\u0012¢\u0006\u0004\bA\u0010\u0014J\r\u0010B\u001a\u00020\n¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u001b¢\u0006\u0004\bD\u0010\u001dJ\r\u0010E\u001a\u00020\u0012¢\u0006\u0004\bE\u0010\u0014J\r\u0010F\u001a\u00020\u0016¢\u0006\u0004\bF\u0010\u001fJ\u000f\u0010G\u001a\u00020\u0016H\u0014¢\u0006\u0004\bG\u0010\u001fJ\u000f\u0010H\u001a\u00020\u0016H\u0014¢\u0006\u0004\bH\u0010\u001fJ!\u0010K\u001a\u00020\u00162\u0006\u0010J\u001a\u00020I2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u00162\u0006\u0010J\u001a\u00020I2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\fH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010S\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010U\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010Q¨\u0006\\"}, d2 = {"Lnet/one97/storefront/view/viewholder/carousel/CarouselVideoViewHolder;", "Lnet/one97/storefront/view/viewholder/VideoPlayerViewHolder;", "Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;", "mViewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroid/view/ViewGroup;", "parent", "", "screenSize", "", "viewType", "Lnet/one97/storefront/modal/sfcommon/View;", "mView", "<init>", "(Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;ILjava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;)V", "", "isCurrentlyVisible", "()Z", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "", "setCurrentlyVisible", "(Z)V", "isBothDimensionsAboveThreshold", "isEitherDimensionBelowThreshold", "", "getMinVisibilityPercentage", "()D", "repositionControlsToTop", "()V", SFConstants.VIEW, "applyCarouselDimensions", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "applyCarouselSpecificUI", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;)V", "hasStandardVideoAdCta", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "applyStandardVideoAdSurfaceClickability", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "updatePersistentCarouselControls", "suppressExoOverlayController", "registerCarouselPlaybackListener", "removeCarouselPlaybackListener", "handleVideoSurfaceClick", "handleCarouselPlayPauseClick", "Lnet/one97/storefront/view/viewholder/carousel/CarouselVideoController;", "controller", "setCarouselController", "(Lnet/one97/storefront/view/viewholder/carousel/CarouselVideoController;)V", "itemToBind", "position", "bindItemForCarousel", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;I)V", "Landroid/view/View;", "onClick", "(Landroid/view/View;)V", "onBecameVisible", "onBecameHidden", "pauseVideoExternal", "forceStopVideo", "resumeVideoExternal", "hasVideo", "getCurrentPosition", "()I", "getVisibilityPercentage", "isAboveVisibilityThreshold", "onScrollPositionChanged", "playVideoInViewPort", "stopVideoOutViewPort", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "onViewAttachedToWindow", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/View;)V", "onViewDetachedFromWindow", "getCategory", "()Ljava/lang/String;", "getCarouselItemIndex", "I", "Ljava/lang/String;", "isHomeClass", "Z", "carouselController", "Lnet/one97/storefront/view/viewholder/carousel/CarouselVideoController;", "Lcom/google/android/exoplayer2/MHwrO$LNd998w;", "carouselPlaybackListener", "Lcom/google/android/exoplayer2/MHwrO$LNd998w;", "currentPosition", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselVideoViewHolder extends VideoPlayerViewHolder {
    public static final boolean IS_HORIZONTAL_SCROLL = true;
    public static final boolean IS_VERTICAL_SCROLL = false;
    public static final String TAG_CAROUSEL = "CarouselVideoVH";
    private static final boolean VERBOSE_SCROLL_LOGGING = false;
    private CarouselVideoController carouselController;
    private MHwrO.LNd998w carouselPlaybackListener;
    private int currentPosition;
    private final boolean isHomeClass;
    private final int screenSize;
    private final String viewType;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.carousel.CarouselVideoViewHolder$registerCarouselPlaybackListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"net/one97/storefront/view/viewholder/carousel/CarouselVideoViewHolder$registerCarouselPlaybackListener$1", "Lcom/google/android/exoplayer2/MHwrO$LNd998w;", "", "isPlaying", "", "onIsPlayingChanged", "(Z)V", "", "playbackState", "onPlaybackStateChanged", "(I)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements MHwrO.LNd998w {
        public AnonymousClass1() {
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
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(MHwrO.AAnYcst aAnYcst) {
            super.onAvailableCommandsChanged(aAnYcst);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues(list);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(LksRT6 lksRT6) {
            super.onDeviceInfoChanged(lksRT6);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            super.onDeviceVolumeChanged(i10, z10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onEvents(MHwrO mHwrO, MHwrO.RFQ3AA8 rfq3aa8) {
            super.onEvents(mHwrO, rfq3aa8);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            super.onIsLoadingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onIsPlayingChanged(boolean isPlaying) {
            View root = CarouselVideoViewHolder.this.getBinding().getRoot();
            final CarouselVideoViewHolder carouselVideoViewHolder = CarouselVideoViewHolder.this;
            root.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.carousel.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    carouselVideoViewHolder.updatePersistentCarouselControls();
                }
            });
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
        public /* bridge */ /* synthetic */ void onMediaItemTransition(HUx1xD hUx1xD, int i10) {
            super.onMediaItemTransition(hUx1xD, i10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(FOuNY fOuNY) {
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
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(Xad7syi xad7syi) {
            super.onPlaybackParametersChanged(xad7syi);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPlaybackStateChanged(int playbackState) {
            View root = CarouselVideoViewHolder.this.getBinding().getRoot();
            final CarouselVideoViewHolder carouselVideoViewHolder = CarouselVideoViewHolder.this;
            root.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.carousel.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    carouselVideoViewHolder.updatePersistentCarouselControls();
                }
            });
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            super.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onPlayerError(OTtpwH oTtpwH) {
            super.onPlayerError(oTtpwH);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(OTtpwH oTtpwH) {
            super.onPlayerErrorChanged(oTtpwH);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            super.onPlayerStateChanged(z10, i10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(FOuNY fOuNY) {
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
        public /* bridge */ /* synthetic */ void onTimelineChanged(FgkUs1 fgkUs1, int i10) {
            super.onTimelineChanged(fgkUs1, i10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(RkdvoZ rkdvoZ) {
            super.onTrackSelectionParametersChanged(rkdvoZ);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        @Deprecated
        public /* bridge */ /* synthetic */ void onTracksChanged(Db8eU7XV db8eU7XV, JmXmcSi jmXmcSi) {
            super.onTracksChanged(db8eU7XV, jmXmcSi);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public /* bridge */ /* synthetic */ void onTracksInfoChanged(Kb9URZ kb9URZ) {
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
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
            super.onPositionDiscontinuity(n1vNRFSd, n1vNRFSd2, i10);
        }
    }

    public /* synthetic */ CarouselVideoViewHolder(LytItemVideoPlayerBinding lytItemVideoPlayerBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup, int i10, String str, net.one97.storefront.modal.sfcommon.View view, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lytItemVideoPlayerBinding, iGAHandlerListener, customAction, viewGroup, i10, str, (i11 & 64) != 0 ? null : view);
    }

    private final void applyCarouselDimensions(net.one97.storefront.modal.sfcommon.View view) {
        int widget_corner_radius;
        double d10;
        String aspectRatio = (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getAspectRatio())) ? "2.5" : view.getmMetaLayout().getAspectRatio();
        if (StringsKt.equals("banner-curtain", this.viewType, true)) {
            widget_corner_radius = this.screenSize;
        } else {
            widget_corner_radius = StringsKt.equals(ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS, this.viewType, true) ? this.screenSize - HomeRevampV3.getWIDGET_CORNER_RADIUS() : this.screenSize - 70;
        }
        try {
            d10 = Double.parseDouble(aspectRatio);
        } catch (NumberFormatException unused) {
            d10 = 2.5d;
        }
        int i10 = d10 > 0.0d ? (int) (((double) widget_corner_radius) / d10) : (int) (((double) widget_corner_radius) / 2.5d);
        ViewGroup.LayoutParams layoutParams = getBinding().accCvParent.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = widget_corner_radius;
            layoutParams.height = i10;
            getBinding().accCvParent.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = getBinding().videoThumbnail.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
            layoutParams3.ceTXybVl = null;
            layoutParams3.fIz14cTt = 0;
            layoutParams3.sVizei = 0;
            getBinding().videoThumbnail.setLayoutParams(layoutParams3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    private final void applyCarouselSpecificUI(Item item, net.one97.storefront.modal.sfcommon.View view) {
        boolean z10;
        repositionControlsToTop();
        Object videoStateFromKey = item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS);
        Long l10 = videoStateFromKey instanceof Long ? (Long) videoStateFromKey : null;
        boolean z11 = (l10 != null ? l10.longValue() : 0L) > 0;
        if (item.getmImageUrl() != null) {
            String str = item.getmImageUrl();
            Intrinsics.checkNotNullExpressionValue(str, "getmImageUrl(...)");
            if (str.length() > 0 && !z11) {
                getBinding().videoThumbnail.setVisibility(0);
            } else if (z11) {
                getBinding().videoThumbnail.setVisibility(8);
            }
        } else if (z11) {
            getBinding().videoThumbnail.setVisibility(8);
        }
        if (item.getCta() == null || TextUtils.isEmpty(item.getCta().getLabel())) {
            getBinding().grpTvCta.setVisibility(8);
        } else {
            getBinding().grpTvCta.setVisibility(0);
            getBinding().grpTvCta.setText(item.getCta().getLabel());
        }
        if (item.getVideoUrl() != null) {
            String videoUrl = item.getVideoUrl();
            Intrinsics.checkNotNullExpressionValue(videoUrl, "getVideoUrl(...)");
            if (videoUrl.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        SFJsonObject propertiesMap = view.getPropertiesMap();
        boolean z12 = (propertiesMap != null && propertiesMap.getBoolean(SFConstants.AUTO_PLAY)) && !(view.isCacheResponse());
        if (z10) {
            if (z12) {
                getBinding().bigPlayButton.setVisibility(8);
                getBinding().ivMute.setVisibility(0);
                Integer mediaItemCount = getSfExoPlayer().getMediaItemCount();
                if (mediaItemCount != null && mediaItemCount.intValue() == 0 && item.getVideoUrl() != null) {
                    item.getVideoUrl();
                    SfExoPlayer sfExoPlayer = getSfExoPlayer();
                    String videoUrl2 = item.getVideoUrl();
                    Intrinsics.checkNotNull(videoUrl2);
                    sfExoPlayer.setupMediaItem(videoUrl2, true);
                }
            } else {
                if (z11) {
                    getBinding().bigPlayButton.setVisibility(8);
                } else {
                    getBinding().bigPlayButton.setVisibility(0);
                }
                getBinding().ivMute.setVisibility(8);
                getBinding().grpExoPlay.setVisibility(8);
            }
        }
        updatePersistentCarouselControls();
        registerCarouselPlaybackListener();
        getBinding().videoThumbnail.setOnClickListener(this);
        applyStandardVideoAdSurfaceClickability(item);
        suppressExoOverlayController();
    }

    private final void applyStandardVideoAdSurfaceClickability(Item item) {
        if (hasStandardVideoAdCta(item)) {
            AdsVideoPlayer playerView = getPlayerView();
            if (playerView != null) {
                playerView.setClickable(true);
            }
            AdsVideoPlayer playerView2 = getPlayerView();
            if (playerView2 != null) {
                playerView2.setOnClickListener(this);
            }
        }
    }

    private final double getMinVisibilityPercentage() {
        VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
        return Math.min(videoVisibilityUtils.getVisibilityPercentage(this.itemView, true), videoVisibilityUtils.getVisibilityPercentage(this.itemView, false));
    }

    private final void handleCarouselPlayPauseClick() {
        PGzD6265 player = getSfExoPlayer().getPlayer();
        if (player != null && player.gA0EO()) {
            player.ydGaB1bU(false);
        } else if (Lx1jI.eGN7m5(getBinding().getRoot().getContext())) {
            getBinding().videoLoader.setVisibility(0);
            getSfExoPlayer().onResumePlayer();
            Item item = getItem();
            Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.ENDED) : null;
            if (Intrinsics.areEqual(videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null, Boolean.TRUE)) {
                getSfExoPlayer().restartVideo();
                Item item2 = getItem();
                if (item2 != null) {
                    item2.setVideoState(SFConstants.VIDEO_STATE_KEYS.ENDED, Boolean.FALSE);
                }
            }
        }
        suppressExoOverlayController();
        updatePersistentCarouselControls();
    }

    private final void handleVideoSurfaceClick() {
        if (hasStandardVideoAdCta(getItem())) {
            TextView grpTvCta = getBinding().grpTvCta;
            Intrinsics.checkNotNullExpressionValue(grpTvCta, "grpTvCta");
            super.onClick(grpTvCta);
            return;
        }
        ImageButton bigPlayButton = getBinding().bigPlayButton;
        Intrinsics.checkNotNullExpressionValue(bigPlayButton, "bigPlayButton");
        if (bigPlayButton.getVisibility() == 0) {
            ImageButton bigPlayButton2 = getBinding().bigPlayButton;
            Intrinsics.checkNotNullExpressionValue(bigPlayButton2, "bigPlayButton");
            onClick(bigPlayButton2);
        }
    }

    private final boolean hasStandardVideoAdCta(Item item) {
        ItemCTA cta;
        if (hasVideoUrl(item)) {
            return !TextUtils.isEmpty((item == null || (cta = item.getCta()) == null) ? null : cta.getLabel());
        }
        return false;
    }

    private final boolean isBothDimensionsAboveThreshold() {
        VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
        double d10 = 50;
        return videoVisibilityUtils.getVisibilityPercentage(this.itemView, true) >= d10 && videoVisibilityUtils.getVisibilityPercentage(this.itemView, false) >= d10;
    }

    private final boolean isCurrentlyVisible() {
        return VideoVisibilityUtils.INSTANCE.isViewHolderAttached(getItem());
    }

    private final boolean isEitherDimensionBelowThreshold() {
        VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
        double d10 = 50;
        return videoVisibilityUtils.getVisibilityPercentage(this.itemView, true) < d10 || videoVisibilityUtils.getVisibilityPercentage(this.itemView, false) < d10;
    }

    private final void registerCarouselPlaybackListener() {
        removeCarouselPlaybackListener();
        PGzD6265 player = getSfExoPlayer().getPlayer();
        if (player == null) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.carouselPlaybackListener = anonymousClass1;
        Intrinsics.checkNotNull(anonymousClass1);
        player.dhljW(anonymousClass1);
    }

    private final void removeCarouselPlaybackListener() {
        PGzD6265 player;
        MHwrO.LNd998w lNd998w = this.carouselPlaybackListener;
        if (lNd998w != null && (player = getSfExoPlayer().getPlayer()) != null) {
            player.uTIfLNK0(lNd998w);
        }
        this.carouselPlaybackListener = null;
    }

    private final void repositionControlsToTop() {
        CarouselVideoViewHolderKt.repositionCarouselVideoControlsToTop(getBinding());
    }

    private final void setCurrentlyVisible(boolean visible) {
        VideoVisibilityUtils.INSTANCE.setViewHolderAttached(getItem(), visible);
    }

    private final void suppressExoOverlayController() {
        AdsVideoPlayer playerView = getPlayerView();
        if (playerView != null) {
            playerView.setUseController(false);
            playerView.setControllerAutoShow(false);
            playerView.hideController();
        }
        CarouselVideoViewHolderKt.hideExoOverlayDuplicateControls(getPlayerView());
        getBinding().getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.carousel.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                CarouselVideoViewHolder.suppressExoOverlayController$lambda$5(this.njNibPNp);
            }
        });
        AdsVideoPlayer playerView2 = getPlayerView();
        if (playerView2 != null) {
            playerView2.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.carousel.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    CarouselVideoViewHolder.suppressExoOverlayController$lambda$6(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void suppressExoOverlayController$lambda$5(CarouselVideoViewHolder carouselVideoViewHolder) {
        CarouselVideoViewHolderKt.hideExoOverlayDuplicateControls(carouselVideoViewHolder.getPlayerView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void suppressExoOverlayController$lambda$6(CarouselVideoViewHolder carouselVideoViewHolder) {
        CarouselVideoViewHolderKt.hideExoOverlayDuplicateControls(carouselVideoViewHolder.getPlayerView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePersistentCarouselControls() {
        Item item = getItem();
        if (item != null && hasVideoUrl(item)) {
            boolean z10 = (item.getCta() == null || TextUtils.isEmpty(item.getCta().getLabel())) ? false : true;
            PGzD6265 player = getSfExoPlayer().getPlayer();
            boolean z11 = player != null && player.gA0EO();
            Object videoStateFromKey = item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS);
            Long l10 = videoStateFromKey instanceof Long ? (Long) videoStateFromKey : null;
            boolean z12 = (l10 != null ? l10.longValue() : 0L) > 0;
            if (z11 || z12) {
                getBinding().bigPlayButton.setVisibility(8);
            }
            ImageButton bigPlayButton = getBinding().bigPlayButton;
            Intrinsics.checkNotNullExpressionValue(bigPlayButton, "bigPlayButton");
            boolean z13 = bigPlayButton.getVisibility() == 0;
            ProgressBar videoLoader = getBinding().videoLoader;
            Intrinsics.checkNotNullExpressionValue(videoLoader, "videoLoader");
            boolean z14 = videoLoader.getVisibility() == 0;
            if (z13 || z14) {
                getBinding().ivMute.setVisibility(8);
                getBinding().grpExoPlay.setVisibility(8);
                if (z10) {
                    getBinding().grpTvCta.setVisibility(0);
                    getBinding().grpTvCta.setText(item.getCta().getLabel());
                    getBinding().exoControlGroup.setVisibility(0);
                } else {
                    getBinding().grpTvCta.setVisibility(8);
                    getBinding().exoControlGroup.setVisibility(8);
                }
                suppressExoOverlayController();
                return;
            }
            getBinding().grpExoPlay.setVisibility(0);
            if (z10) {
                getBinding().grpTvCta.setVisibility(0);
                getBinding().grpTvCta.setText(item.getCta().getLabel());
                getBinding().grpTvCtaRl.setVisibility(0);
                getBinding().exoControlGroup.setVisibility(0);
            } else {
                getBinding().grpTvCta.setVisibility(8);
                getBinding().grpTvCtaRl.setVisibility(8);
                getBinding().exoControlGroup.setVisibility(0);
            }
            getBinding().ivMute.setVisibility(0);
            getBinding().grpExoPlay.setImageResource(z11 ? R.drawable.sf_ic_pause : R.drawable.sf_ic_play);
            suppressExoOverlayController();
        }
    }

    public final void bindItemForCarousel(Item itemToBind, net.one97.storefront.modal.sfcommon.View view, int position) {
        Intrinsics.checkNotNullParameter(itemToBind, "itemToBind");
        Intrinsics.checkNotNullParameter(view, "view");
        itemToBind.getmName();
        itemToBind.getVideoUrl();
        itemToBind.getmImageUrl();
        view.isCacheResponse();
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (propertiesMap != null) {
            propertiesMap.getBoolean(SFConstants.AUTO_PLAY);
        }
        this.currentPosition = position;
        setItem(itemToBind);
        applyCarouselDimensions(view);
        super.doBinding(view);
        applyCarouselSpecificUI(itemToBind, view);
        CarouselVideoController carouselVideoController = this.carouselController;
        if (carouselVideoController != null) {
            carouselVideoController.onVideoItemBecameVisible(position, this);
        }
    }

    public final void forceStopVideo() {
        VideoVisibilityUtils.INSTANCE.setMrcCompliant(getItem(), false);
        stopVideoOutViewPort();
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder
    public int getCarouselItemIndex() {
        return this.currentPosition + 1;
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder
    /* JADX INFO: renamed from: getCategory, reason: from getter */
    public String getViewType() {
        return this.viewType;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final double getVisibilityPercentage() {
        return getMinVisibilityPercentage();
    }

    public final boolean hasVideo() {
        return hasVideoUrl(getItem());
    }

    public final boolean isAboveVisibilityThreshold() {
        return isBothDimensionsAboveThreshold();
    }

    public final void onBecameHidden() {
        isCurrentlyVisible();
        setCurrentlyVisible(false);
        forceStopVideo();
    }

    public final void onBecameVisible() {
        Item item = getItem();
        if (item != null) {
            item.getmName();
        }
        hasVideoUrl(getItem());
        setCurrentlyVisible(true);
        CarouselVideoController carouselVideoController = this.carouselController;
        boolean z10 = carouselVideoController != null && carouselVideoController.shouldVideoAutoPlay();
        VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
        boolean zCanAutoResume = videoVisibilityUtils.canAutoResume(getItem());
        boolean zWasPausedDueToScroll = videoVisibilityUtils.wasPausedDueToScroll(getItem());
        videoVisibilityUtils.getVisibilityPercentage(this.itemView, true);
        videoVisibilityUtils.getVisibilityPercentage(this.itemView, false);
        getMinVisibilityPercentage();
        if (!isBothDimensionsAboveThreshold()) {
            videoVisibilityUtils.setMrcCompliant(getItem(), false);
            return;
        }
        videoVisibilityUtils.setMrcCompliant(getItem(), true);
        if (zWasPausedDueToScroll) {
            playVideoInViewPort();
            videoVisibilityUtils.clearPauseReason(getItem());
        } else if (z10 && zCanAutoResume) {
            playVideoInViewPort();
            videoVisibilityUtils.clearPauseReason(getItem());
        }
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder, android.view.View.OnClickListener
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(view, getBinding().accRlParent) || Intrinsics.areEqual(view, getBinding().videoThumbnail) || Intrinsics.areEqual(view, getPlayerView())) {
            handleVideoSurfaceClick();
        } else if (Intrinsics.areEqual(view, getBinding().grpExoPlay)) {
            handleCarouselPlayPauseClick();
        } else {
            super.onClick(view);
        }
    }

    public final void onScrollPositionChanged() {
        if (hasVideoUrl(getItem()) && this.itemView.isAttachedToWindow()) {
            int left = this.itemView.getLeft();
            int right = this.itemView.getRight();
            ViewParent parent = this.itemView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            int width = viewGroup != null ? viewGroup.getWidth() : 0;
            if (width <= 0 || (right > 0 && left < width)) {
                VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
                double visibilityPercentage = videoVisibilityUtils.getVisibilityPercentage(this.itemView, true);
                double visibilityPercentage2 = videoVisibilityUtils.getVisibilityPercentage(this.itemView, false);
                boolean zIsMrcCompliant = videoVisibilityUtils.isMrcCompliant(getItem());
                boolean zWasPausedDueToScroll = videoVisibilityUtils.wasPausedDueToScroll(getItem());
                boolean zCanAutoResume = videoVisibilityUtils.canAutoResume(getItem());
                double d10 = 50;
                boolean z10 = visibilityPercentage >= d10 && visibilityPercentage2 >= d10;
                boolean z11 = visibilityPercentage < d10 || visibilityPercentage2 < d10;
                if (zIsMrcCompliant || !z10) {
                    if (zIsMrcCompliant && z11) {
                        videoVisibilityUtils.setMrcCompliant(getItem(), false);
                        stopVideoOutViewPort();
                        return;
                    }
                    return;
                }
                if (isCurrentlyVisible()) {
                    if (zWasPausedDueToScroll) {
                        videoVisibilityUtils.setMrcCompliant(getItem(), true);
                        playVideoInViewPort();
                        videoVisibilityUtils.clearPauseReason(getItem());
                        return;
                    }
                    CarouselVideoController carouselVideoController = this.carouselController;
                    if (carouselVideoController != null && carouselVideoController.shouldVideoAutoPlay() && zCanAutoResume) {
                        videoVisibilityUtils.setMrcCompliant(getItem(), true);
                        playVideoInViewPort();
                        videoVisibilityUtils.clearPauseReason(getItem());
                    }
                }
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        CarouselVideoController carouselVideoController;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder, view);
        if (this.currentPosition < 0 || (carouselVideoController = this.carouselController) == null) {
            return;
        }
        carouselVideoController.onVideoItemBecameVisible(this.currentPosition, this);
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        CarouselVideoController carouselVideoController;
        Intrinsics.checkNotNullParameter(holder, "holder");
        removeCarouselPlaybackListener();
        super.onViewDetachedFromWindow(holder, view);
        setCurrentlyVisible(false);
        if (this.currentPosition < 0 || (carouselVideoController = this.carouselController) == null) {
            return;
        }
        carouselVideoController.onVideoItemBecameHidden(this.currentPosition, this);
    }

    public final void pauseVideoExternal() {
        VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
        videoVisibilityUtils.getVisibilityPercentage(this.itemView, true);
        videoVisibilityUtils.getVisibilityPercentage(this.itemView, false);
        if (videoVisibilityUtils.isMrcCompliant(getItem()) && isEitherDimensionBelowThreshold()) {
            videoVisibilityUtils.setMrcCompliant(getItem(), false);
            stopVideoOutViewPort();
        }
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder
    public void playVideoInViewPort() {
        super.playVideoInViewPort();
        repositionControlsToTop();
        suppressExoOverlayController();
        getBinding().getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.carousel.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.updatePersistentCarouselControls();
            }
        });
        CarouselVideoController carouselVideoController = this.carouselController;
        if (carouselVideoController != null) {
            carouselVideoController.onVideoStartedPlaying(this.currentPosition);
        }
    }

    public final void resumeVideoExternal() {
        isCurrentlyVisible();
        VideoVisibilityUtils videoVisibilityUtils = VideoVisibilityUtils.INSTANCE;
        boolean zCanAutoResume = videoVisibilityUtils.canAutoResume(getItem());
        boolean zWasPausedDueToScroll = videoVisibilityUtils.wasPausedDueToScroll(getItem());
        CarouselVideoController carouselVideoController = this.carouselController;
        boolean z10 = carouselVideoController != null && carouselVideoController.shouldVideoAutoPlay();
        if (isCurrentlyVisible()) {
            if ((zWasPausedDueToScroll || z10) && zCanAutoResume) {
                videoVisibilityUtils.getVisibilityPercentage(this.itemView, true);
                videoVisibilityUtils.getVisibilityPercentage(this.itemView, false);
                if (isBothDimensionsAboveThreshold()) {
                    videoVisibilityUtils.setMrcCompliant(getItem(), true);
                    playVideoInViewPort();
                    videoVisibilityUtils.clearPauseReason(getItem());
                }
            }
        }
    }

    public final void setCarouselController(CarouselVideoController controller) {
        this.carouselController = controller;
    }

    @Override // net.one97.storefront.view.viewholder.VideoPlayerViewHolder
    public void stopVideoOutViewPort() {
        super.stopVideoOutViewPort();
        repositionControlsToTop();
        suppressExoOverlayController();
        getBinding().getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.carousel.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.updatePersistentCarouselControls();
            }
        });
        CarouselVideoController carouselVideoController = this.carouselController;
        if (carouselVideoController != null) {
            carouselVideoController.onVideoStoppedPlaying(this.currentPosition);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselVideoViewHolder(LytItemVideoPlayerBinding mViewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup, int i10, String viewType, net.one97.storefront.modal.sfcommon.View view) {
        super(mViewBinding, iGAHandlerListener, customAction, viewGroup, true);
        Intrinsics.checkNotNullParameter(mViewBinding, "mViewBinding");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.screenSize = i10;
        this.viewType = viewType;
        boolean zEquals = StringsKt.equals(ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS, viewType, true);
        this.isHomeClass = zEquals;
        this.currentPosition = -1;
        if (StringsKt.equals("banner-curtain", viewType, true)) {
            getBinding().accCvParent.setRadius(0.0f);
        } else if (StringsKt.equals(ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS, viewType, true)) {
            getBinding().accCvParent.setRadius(HomeRevampV3.getWIDGET_CORNER_RADIUS());
        }
        ViewGroup.LayoutParams layoutParams = getBinding().accCvParent.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (zEquals) {
                int dimensionPixelSize = getBinding().accCvParent.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
                marginLayoutParams.leftMargin = dimensionPixelSize;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.rightMargin = dimensionPixelSize;
                marginLayoutParams.bottomMargin = 0;
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
            getBinding().accCvParent.setLayoutParams(marginLayoutParams);
        }
        repositionControlsToTop();
    }
}
