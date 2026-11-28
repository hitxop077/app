package net.one97.storefront.ads.om;

import android.content.Context;
import android.util.AttributeSet;
import btej7.HicDZW;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.LksRT6;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OTtpwH;
import com.google.android.exoplayer2.PGzD6265;
import com.google.android.exoplayer2.Xad7syi;
import com.google.android.exoplayer2.ui.PlayerView;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import muq3905x.Db8eU7XV;
import muq3905x.H8UuVVi;
import muq3905x.JmXmcSi;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.ads.AdsManager;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.AdsTaskModel;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import nr8mxeqi.RkdvoZ;
import p021ai.protectt.app.security.attestation.RkpDetection;
import q57uv07c.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u00025;\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000eJ\"\u0010\u001e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000eR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00101\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lnet/one97/storefront/ads/om/AdsVideoPlayer;", "Lcom/google/android/exoplayer2/ui/PlayerView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onPlayerReady", "()V", "Lnet/one97/storefront/ads/modal/AdsEntity;", "adsEntity", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;", "quartile", "fireQuartile", "(Lnet/one97/storefront/ads/modal/AdsEntity;Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;)V", "onAdImpression", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/exoplayer2/MHwrO;", "player", "setPlayer", "(Lcom/google/android/exoplayer2/MHwrO;)V", "releaseVideoPlayer", "Lnet/one97/storefront/ads/modal/AdsTaskModel;", "adsTaskModel", "setDataForVideoPlayer", "(Lnet/one97/storefront/ads/modal/AdsEntity;Lnet/one97/storefront/ads/modal/AdsTaskModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFirstQuartilePlaybackCompleted", "onSecondQuartilePlaybackCompleted", "onThirdQuartilePlaybackCompleted", "onVideoPlaybackCompleted", "onVideoClickInteraction", "Lcom/google/android/exoplayer2/PGzD6265;", "exoplayer", "Lcom/google/android/exoplayer2/PGzD6265;", "Lnet/one97/storefront/ads/modal/AdsEntity;", "Lnet/one97/storefront/ads/modal/AdsTaskModel;", "", "adId", "Ljava/lang/String;", "", "isVideoPlayerReleased", "Z", "isBuffering", "isImpressionOccurred", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlinx/coroutines/QLaNltKD;", "net/one97/storefront/ads/om/AdsVideoPlayer$playerListener$2$1", "playerListener$delegate", "Lkotlin/Lazy;", "getPlayerListener", "()Lnet/one97/storefront/ads/om/AdsVideoPlayer$playerListener$2$1;", "playerListener", "net/one97/storefront/ads/om/AdsVideoPlayer$analyticsListener$2$1", "analyticsListener$delegate", "getAnalyticsListener", "()Lnet/one97/storefront/ads/om/AdsVideoPlayer$analyticsListener$2$1;", "analyticsListener", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsVideoPlayer extends PlayerView {
    private String adId;
    private AdsEntity adsEntity;
    private AdsTaskModel adsTaskModel;

    /* JADX INFO: renamed from: analyticsListener$delegate, reason: from kotlin metadata */
    private final Lazy analyticsListener;
    private QLaNltKD coroutineScope;
    private PGzD6265 exoplayer;
    private boolean isBuffering;
    private boolean isImpressionOccurred;
    private boolean isVideoPlayerReleased;

    /* JADX INFO: renamed from: playerListener$delegate, reason: from kotlin metadata */
    private final Lazy playerListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = AdsVideoPlayer.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lnet/one97/storefront/ads/om/AdsVideoPlayer$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "logMsg", "", "msg", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return AdsVideoPlayer.TAG;
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            getTAG();
            Thread.currentThread().getName();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.AdsVideoPlayer$fireQuartile$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.AdsVideoPlayer$fireQuartile$1", f = "AdsVideoPlayer.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdsEntity $adsEntity;
        final /* synthetic */ AdsSignalEventLogger.Companion.VideoWidgetQuartile $quartile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdsEntity adsEntity, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$adsEntity = adsEntity;
            this.$quartile = videoWidgetQuartile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$adsEntity, this.$quartile, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AdsManager adsManager = AdsManager.INSTANCE;
                String adId = this.$adsEntity.getAdId();
                AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile = this.$quartile;
                this.label = 1;
                if (adsManager.fireQuartile$storefront_release(adId, videoWidgetQuartile, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AdsManager adsManager2 = AdsManager.INSTANCE;
            AdsEntity adsEntity = this.$adsEntity;
            Integer listPosition = adsEntity.getListPosition();
            adsManager2.submitItemForQuartileForVideoPlayer(adsEntity, listPosition != null ? listPosition.intValue() : -1, this.$quartile);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.AdsVideoPlayer$onAdImpression$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.ads.om.AdsVideoPlayer", f = "AdsVideoPlayer.kt", i = {0}, l = {239}, m = "onAdImpression", n = {"it"}, s = {"L$0"})
    public static final class C27231 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C27231(Continuation<? super C27231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdsVideoPlayer.this.onAdImpression(this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.AdsVideoPlayer$onPlayerReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.AdsVideoPlayer$onPlayerReady$1", f = "AdsVideoPlayer.kt", i = {}, l = {135, 137, BR.view}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27241 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C27241(Continuation<? super C27241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdsVideoPlayer.this.new C27241(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0060  */
        /* JADX WARN: Code duplicated, block: B:24:0x0066  */
        /* JADX WARN: Code duplicated, block: B:27:0x006f  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
        
            if (r8.onMediaEventStart$storefront_release(r1, r3, r4, r7) == r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7c
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4f
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L39
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                net.one97.storefront.ads.AdsManager r8 = net.one97.storefront.ads.AdsManager.INSTANCE
                net.one97.storefront.ads.om.AdsVideoPlayer r1 = net.one97.storefront.ads.om.AdsVideoPlayer.this
                java.lang.String r1 = net.one97.storefront.ads.om.AdsVideoPlayer.access$getAdId$p(r1)
                r7.label = r4
                java.lang.Object r8 = r8.adLoadedForVideo$storefront_release(r1, r7)
                if (r8 != r0) goto L39
                goto L7b
            L39:
                net.one97.storefront.ads.om.AdsVideoPlayer r8 = net.one97.storefront.ads.om.AdsVideoPlayer.this
                net.one97.storefront.ads.modal.AdsEntity r8 = net.one97.storefront.ads.om.AdsVideoPlayer.access$getAdsEntity$p(r8)
                if (r8 == 0) goto L44
                r8.setAdsLoaded(r4)
            L44:
                net.one97.storefront.ads.om.AdsVideoPlayer r8 = net.one97.storefront.ads.om.AdsVideoPlayer.this
                r7.label = r3
                java.lang.Object r8 = net.one97.storefront.ads.om.AdsVideoPlayer.access$onAdImpression(r8, r7)
                if (r8 != r0) goto L4f
                goto L7b
            L4f:
                net.one97.storefront.ads.AdsManager r8 = net.one97.storefront.ads.AdsManager.INSTANCE
                net.one97.storefront.ads.om.AdsVideoPlayer r1 = net.one97.storefront.ads.om.AdsVideoPlayer.this
                java.lang.String r1 = net.one97.storefront.ads.om.AdsVideoPlayer.access$getAdId$p(r1)
                net.one97.storefront.ads.om.AdsVideoPlayer r3 = net.one97.storefront.ads.om.AdsVideoPlayer.this
                com.google.android.exoplayer2.MHwrO r3 = r3.getPlayer()
                r4 = 0
                if (r3 == 0) goto L66
                long r5 = r3.aXYSYCVY()
                float r3 = (float) r5
                goto L67
            L66:
                r3 = r4
            L67:
                net.one97.storefront.ads.om.AdsVideoPlayer r5 = net.one97.storefront.ads.om.AdsVideoPlayer.this
                com.google.android.exoplayer2.MHwrO r5 = r5.getPlayer()
                if (r5 == 0) goto L73
                float r4 = r5.akPTh9t()
            L73:
                r7.label = r2
                java.lang.Object r8 = r8.onMediaEventStart$storefront_release(r1, r3, r4, r7)
                if (r8 != r0) goto L7c
            L7b:
                return r0
            L7c:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.ads.om.AdsVideoPlayer.C27241.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27241) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.om.AdsVideoPlayer$onVideoClickInteraction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.om.AdsVideoPlayer$onVideoClickInteraction$1", f = "AdsVideoPlayer.kt", i = {0}, l = {226}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    public static final class C27251 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C27251(Continuation<? super C27251> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdsVideoPlayer.this.new C27251(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AdsEntity adsEntity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AdsEntity adsEntity2 = AdsVideoPlayer.this.adsEntity;
                if (adsEntity2 != null) {
                    AdsManager adsManager = AdsManager.INSTANCE;
                    String adId = adsEntity2.getAdId();
                    this.L$0 = adsEntity2;
                    this.label = 1;
                    if (adsManager.onVideoClickInteraction$storefront_release(adId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adsEntity = adsEntity2;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adsEntity = (AdsEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
            AdsManager adsManager2 = AdsManager.INSTANCE;
            Integer listPosition = adsEntity.getListPosition();
            adsManager2.submitItemForAdClickPixel(adsEntity, listPosition != null ? listPosition.intValue() : -1);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27251) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsVideoPlayer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.coroutineScope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
        this.playerListener = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.om.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsVideoPlayer.playerListener_delegate$lambda$0(this.njNibPNp);
            }
        });
        this.analyticsListener = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.om.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsVideoPlayer.analyticsListener_delegate$lambda$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [net.one97.storefront.ads.om.AdsVideoPlayer$analyticsListener$2$1] */
    public static final AdsVideoPlayer$analyticsListener$2$1 analyticsListener_delegate$lambda$1() {
        return new w071tq0.AAnYcst() { // from class: net.one97.storefront.ads.om.AdsVideoPlayer$analyticsListener$2$1
            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(w071tq0.AAnYcst.MY3jR mY3jR, N1vNRFSd n1vNRFSd) {
                super.onAudioAttributesChanged(mY3jR, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioCodecError(w071tq0.AAnYcst.MY3jR mY3jR, Exception exc) {
                super.onAudioCodecError(mY3jR, exc);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(w071tq0.AAnYcst.MY3jR mY3jR, String str, long j10) {
                super.onAudioDecoderInitialized(mY3jR, str, j10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioDecoderReleased(w071tq0.AAnYcst.MY3jR mY3jR, String str) {
                super.onAudioDecoderReleased(mY3jR, str);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioDisabled(w071tq0.AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
                super.onAudioDisabled(mY3jR, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioEnabled(w071tq0.AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
                super.onAudioEnabled(mY3jR, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(w071tq0.AAnYcst.MY3jR mY3jR, LzHtV lzHtV) {
                super.onAudioInputFormatChanged(mY3jR, lzHtV);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(w071tq0.AAnYcst.MY3jR mY3jR, long j10) {
                super.onAudioPositionAdvancing(mY3jR, j10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onAudioSessionIdChanged(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioSinkError(w071tq0.AAnYcst.MY3jR mY3jR, Exception exc) {
                super.onAudioSinkError(mY3jR, exc);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioUnderrun(w071tq0.AAnYcst.MY3jR mY3jR, int i10, long j10, long j11) {
                super.onAudioUnderrun(mY3jR, i10, j10, j11);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(w071tq0.AAnYcst.MY3jR mY3jR, MHwrO.AAnYcst aAnYcst) {
                super.onAvailableCommandsChanged(mY3jR, aAnYcst);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onBandwidthEstimate(w071tq0.AAnYcst.MY3jR mY3jR, int i10, long j10, long j11) {
                super.onBandwidthEstimate(mY3jR, i10, j10, j11);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onCues(w071tq0.AAnYcst.MY3jR mY3jR, List list) {
                super.onCues(mY3jR, list);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onDecoderDisabled(w071tq0.AAnYcst.MY3jR mY3jR, int i10, btej7.N1vNRFSd n1vNRFSd) {
                super.onDecoderDisabled(mY3jR, i10, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onDecoderEnabled(w071tq0.AAnYcst.MY3jR mY3jR, int i10, btej7.N1vNRFSd n1vNRFSd) {
                super.onDecoderEnabled(mY3jR, i10, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onDecoderInitialized(w071tq0.AAnYcst.MY3jR mY3jR, int i10, String str, long j10) {
                super.onDecoderInitialized(mY3jR, i10, str, j10);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onDecoderInputFormatChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10, LzHtV lzHtV) {
                super.onDecoderInputFormatChanged(mY3jR, i10, lzHtV);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(w071tq0.AAnYcst.MY3jR mY3jR, LksRT6 lksRT6) {
                super.onDeviceInfoChanged(mY3jR, lksRT6);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10, boolean z10) {
                super.onDeviceVolumeChanged(mY3jR, i10, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(w071tq0.AAnYcst.MY3jR mY3jR, H8UuVVi h8UuVVi) {
                super.onDownstreamFormatChanged(mY3jR, h8UuVVi);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDrmKeysLoaded(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onDrmKeysLoaded(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDrmKeysRemoved(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onDrmKeysRemoved(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDrmKeysRestored(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onDrmKeysRestored(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onDrmSessionAcquired(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onDrmSessionAcquired(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDrmSessionManagerError(w071tq0.AAnYcst.MY3jR mY3jR, Exception exc) {
                super.onDrmSessionManagerError(mY3jR, exc);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDrmSessionReleased(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onDrmSessionReleased(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDroppedVideoFrames(w071tq0.AAnYcst.MY3jR mY3jR, int i10, long j10) {
                super.onDroppedVideoFrames(mY3jR, i10, j10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onEvents(MHwrO mHwrO, w071tq0.AAnYcst.C2306AAnYcst c2306AAnYcst) {
                super.onEvents(mHwrO, c2306AAnYcst);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10) {
                super.onIsLoadingChanged(mY3jR, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10) {
                super.onIsPlayingChanged(mY3jR, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onLoadCanceled(w071tq0.AAnYcst.MY3jR mY3jR, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi) {
                super.onLoadCanceled(mY3jR, jmXmcSi, h8UuVVi);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onLoadCompleted(w071tq0.AAnYcst.MY3jR mY3jR, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi) {
                super.onLoadCompleted(mY3jR, jmXmcSi, h8UuVVi);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onLoadError(w071tq0.AAnYcst.MY3jR mY3jR, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi, IOException iOException, boolean z10) {
                super.onLoadError(mY3jR, jmXmcSi, h8UuVVi, iOException, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onLoadStarted(w071tq0.AAnYcst.MY3jR mY3jR, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi) {
                super.onLoadStarted(mY3jR, jmXmcSi, h8UuVVi);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10) {
                super.onLoadingChanged(mY3jR, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(w071tq0.AAnYcst.MY3jR mY3jR, long j10) {
                super.onMaxSeekToPreviousPositionChanged(mY3jR, j10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onMediaItemTransition(w071tq0.AAnYcst.MY3jR mY3jR, HUx1xD hUx1xD, int i10) {
                super.onMediaItemTransition(mY3jR, hUx1xD, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(w071tq0.AAnYcst.MY3jR mY3jR, FOuNY fOuNY) {
                super.onMediaMetadataChanged(mY3jR, fOuNY);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onMetadata(w071tq0.AAnYcst.MY3jR mY3jR, com.google.android.exoplayer2.metadata.Metadata metadata) {
                super.onMetadata(mY3jR, metadata);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10, int i10) {
                super.onPlayWhenReadyChanged(mY3jR, z10, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(w071tq0.AAnYcst.MY3jR mY3jR, Xad7syi xad7syi) {
                super.onPlaybackParametersChanged(mY3jR, xad7syi);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onPlaybackStateChanged(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onPlaybackSuppressionReasonChanged(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlayerError(w071tq0.AAnYcst.MY3jR mY3jR, OTtpwH oTtpwH) {
                super.onPlayerError(mY3jR, oTtpwH);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(w071tq0.AAnYcst.MY3jR mY3jR, OTtpwH oTtpwH) {
                super.onPlayerErrorChanged(mY3jR, oTtpwH);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlayerReleased(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onPlayerReleased(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10, int i10) {
                super.onPlayerStateChanged(mY3jR, z10, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(w071tq0.AAnYcst.MY3jR mY3jR, FOuNY fOuNY) {
                super.onPlaylistMetadataChanged(mY3jR, fOuNY);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onPositionDiscontinuity(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public void onRenderedFirstFrame(w071tq0.AAnYcst.MY3jR eventTime, Object output, long renderTimeMs) {
                Intrinsics.checkNotNullParameter(eventTime, "eventTime");
                Intrinsics.checkNotNullParameter(output, "output");
                AdsVideoPlayer.INSTANCE.logMsg("onRenderedFirstFrame called");
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onRepeatModeChanged(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(w071tq0.AAnYcst.MY3jR mY3jR, long j10) {
                super.onSeekBackIncrementChanged(mY3jR, j10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(w071tq0.AAnYcst.MY3jR mY3jR, long j10) {
                super.onSeekForwardIncrementChanged(mY3jR, j10);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onSeekProcessed(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onSeekProcessed(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onSeekStarted(w071tq0.AAnYcst.MY3jR mY3jR) {
                super.onSeekStarted(mY3jR);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onShuffleModeChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10) {
                super.onShuffleModeChanged(mY3jR, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(w071tq0.AAnYcst.MY3jR mY3jR, boolean z10) {
                super.onSkipSilenceEnabledChanged(mY3jR, z10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10, int i11) {
                super.onSurfaceSizeChanged(mY3jR, i10, i11);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onTimelineChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onTimelineChanged(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(w071tq0.AAnYcst.MY3jR mY3jR, RkdvoZ rkdvoZ) {
                super.onTrackSelectionParametersChanged(mY3jR, rkdvoZ);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onTracksChanged(w071tq0.AAnYcst.MY3jR mY3jR, Db8eU7XV db8eU7XV, nr8mxeqi.JmXmcSi jmXmcSi) {
                super.onTracksChanged(mY3jR, db8eU7XV, jmXmcSi);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onTracksInfoChanged(w071tq0.AAnYcst.MY3jR mY3jR, Kb9URZ kb9URZ) {
                super.onTracksInfoChanged(mY3jR, kb9URZ);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onUpstreamDiscarded(w071tq0.AAnYcst.MY3jR mY3jR, H8UuVVi h8UuVVi) {
                super.onUpstreamDiscarded(mY3jR, h8UuVVi);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoCodecError(w071tq0.AAnYcst.MY3jR mY3jR, Exception exc) {
                super.onVideoCodecError(mY3jR, exc);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(w071tq0.AAnYcst.MY3jR mY3jR, String str, long j10) {
                super.onVideoDecoderInitialized(mY3jR, str, j10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoDecoderReleased(w071tq0.AAnYcst.MY3jR mY3jR, String str) {
                super.onVideoDecoderReleased(mY3jR, str);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoDisabled(w071tq0.AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
                super.onVideoDisabled(mY3jR, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoEnabled(w071tq0.AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
                super.onVideoEnabled(mY3jR, n1vNRFSd);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(w071tq0.AAnYcst.MY3jR mY3jR, long j10, int i10) {
                super.onVideoFrameProcessingOffset(mY3jR, j10, i10);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(w071tq0.AAnYcst.MY3jR mY3jR, LzHtV lzHtV) {
                super.onVideoInputFormatChanged(mY3jR, lzHtV);
            }

            @Override // w071tq0.AAnYcst
            @Deprecated
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(w071tq0.AAnYcst.MY3jR mY3jR, int i10, int i11, int i12, float f10) {
                super.onVideoSizeChanged(mY3jR, i10, i11, i12, f10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVolumeChanged(w071tq0.AAnYcst.MY3jR mY3jR, float f10) {
                super.onVolumeChanged(mY3jR, f10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(w071tq0.AAnYcst.MY3jR mY3jR, String str, long j10, long j11) {
                super.onAudioDecoderInitialized(mY3jR, str, j10, j11);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(w071tq0.AAnYcst.MY3jR mY3jR, LzHtV lzHtV, HicDZW hicDZW) {
                super.onAudioInputFormatChanged(mY3jR, lzHtV, hicDZW);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onDrmSessionAcquired(w071tq0.AAnYcst.MY3jR mY3jR, int i10) {
                super.onDrmSessionAcquired(mY3jR, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(w071tq0.AAnYcst.MY3jR mY3jR, MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
                super.onPositionDiscontinuity(mY3jR, n1vNRFSd, n1vNRFSd2, i10);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(w071tq0.AAnYcst.MY3jR mY3jR, String str, long j10, long j11) {
                super.onVideoDecoderInitialized(mY3jR, str, j10, j11);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(w071tq0.AAnYcst.MY3jR mY3jR, LzHtV lzHtV, HicDZW hicDZW) {
                super.onVideoInputFormatChanged(mY3jR, lzHtV, hicDZW);
            }

            @Override // w071tq0.AAnYcst
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(w071tq0.AAnYcst.MY3jR mY3jR, tbabm.RkdvoZ rkdvoZ) {
                super.onVideoSizeChanged(mY3jR, rkdvoZ);
            }
        };
    }

    private final void fireQuartile(AdsEntity adsEntity, AdsSignalEventLogger.Companion.VideoWidgetQuartile quartile) {
        QLaNltKD qLaNltKD = this.coroutineScope;
        if (qLaNltKD != null) {
            Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new AnonymousClass1(adsEntity, quartile, null), 2, null);
        }
    }

    private final AdsVideoPlayer$analyticsListener$2$1 getAnalyticsListener() {
        return (AdsVideoPlayer$analyticsListener$2$1) this.analyticsListener.getValue();
    }

    private final AdsVideoPlayer$playerListener$2$1 getPlayerListener() {
        return (AdsVideoPlayer$playerListener$2$1) this.playerListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onAdImpression(Continuation<? super Unit> continuation) {
        C27231 c27231;
        AdsEntity adsEntity;
        if (continuation instanceof C27231) {
            c27231 = (C27231) continuation;
            int i10 = c27231.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c27231.label = i10 - Integer.MIN_VALUE;
            } else {
                c27231 = new C27231(continuation);
            }
        } else {
            c27231 = new C27231(continuation);
        }
        Object obj = c27231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c27231.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            INSTANCE.logMsg("********** onAdImpression called ********** " + this.adId);
            AdsEntity adsEntity2 = this.adsEntity;
            if (adsEntity2 != null && !this.isImpressionOccurred && adsEntity2 != null) {
                this.isImpressionOccurred = true;
                AdsManager adsManager = AdsManager.INSTANCE;
                String str = this.adId;
                c27231.L$0 = adsEntity2;
                c27231.label = 1;
                if (adsManager.impressionOccurred$storefront_release(str, c27231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                adsEntity = adsEntity2;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        adsEntity = (AdsEntity) c27231.L$0;
        ResultKt.throwOnFailure(obj);
        AdsManager adsManager2 = AdsManager.INSTANCE;
        Integer listPosition = adsEntity.getListPosition();
        adsManager2.submitItemForAdImpressionPixel(adsEntity, listPosition != null ? listPosition.intValue() : -1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlayerReady() {
        QLaNltKD qLaNltKD = this.coroutineScope;
        if (qLaNltKD != null) {
            Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new C27241(null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [net.one97.storefront.ads.om.AdsVideoPlayer$playerListener$2$1] */
    public static final AdsVideoPlayer$playerListener$2$1 playerListener_delegate$lambda$0(final AdsVideoPlayer adsVideoPlayer) {
        return new MHwrO.LNd998w() { // from class: net.one97.storefront.ads.om.AdsVideoPlayer$playerListener$2$1
            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(N1vNRFSd n1vNRFSd) {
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
                super.onIsPlayingChanged(isPlaying);
                AdsVideoPlayer.INSTANCE.logMsg("onIsPlayingChanged called with isPlaying: " + isPlaying);
                if (this.this$0.isBuffering) {
                    return;
                }
                if (isPlaying) {
                    QLaNltKD qLaNltKD = this.this$0.coroutineScope;
                    if (qLaNltKD != null) {
                        Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$1(this.this$0, null), 2, null);
                        return;
                    }
                    return;
                }
                QLaNltKD qLaNltKD2 = this.this$0.coroutineScope;
                if (qLaNltKD2 != null) {
                    Lx1jI.zDWsfFRp(qLaNltKD2, Q5YIo.eLbhX59K(), null, new AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2(this.this$0, null), 2, null);
                }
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
            public void onMediaItemTransition(HUx1xD mediaItem, int reason) {
                super.onMediaItemTransition(mediaItem, reason);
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
                QLaNltKD qLaNltKD;
                super.onPlaybackStateChanged(playbackState);
                AdsVideoPlayer.INSTANCE.logMsg("onPlaybackStateChanged called with playbackState: " + playbackState);
                if (playbackState == 2) {
                    this.this$0.isBuffering = true;
                    QLaNltKD qLaNltKD2 = this.this$0.coroutineScope;
                    if (qLaNltKD2 != null) {
                        Lx1jI.zDWsfFRp(qLaNltKD2, Q5YIo.eLbhX59K(), null, new AdsVideoPlayer$playerListener$2$1$onPlaybackStateChanged$1(this.this$0, null), 2, null);
                        return;
                    }
                    return;
                }
                if (playbackState != 3) {
                    return;
                }
                this.this$0.onPlayerReady();
                if (this.this$0.isBuffering && (qLaNltKD = this.this$0.coroutineScope) != null) {
                    Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new AdsVideoPlayer$playerListener$2$1$onPlaybackStateChanged$2(this.this$0, null), 2, null);
                }
                this.this$0.isBuffering = false;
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
            public /* bridge */ /* synthetic */ void onTracksChanged(Db8eU7XV db8eU7XV, nr8mxeqi.JmXmcSi jmXmcSi) {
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
            public void onVolumeChanged(float volume) {
                super.onVolumeChanged(volume);
                AdsVideoPlayer.INSTANCE.logMsg("onVolumeChanged called with value: " + volume);
                QLaNltKD qLaNltKD = this.this$0.coroutineScope;
                if (qLaNltKD != null) {
                    Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new AdsVideoPlayer$playerListener$2$1$onVolumeChanged$1(this.this$0, volume, null), 2, null);
                }
            }

            @Override // com.google.android.exoplayer2.MHwrO.LNd998w
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
                super.onPositionDiscontinuity(n1vNRFSd, n1vNRFSd2, i10);
            }
        };
    }

    public final void onFirstQuartilePlaybackCompleted() {
        Companion companion = INSTANCE;
        companion.logMsg("********** onFirstQuartilePlaybackCompleted called **********");
        AdsEntity adsEntity = this.adsEntity;
        if (adsEntity != null) {
            companion.logMsg("onFirstQuartilePlaybackCompleted called for adId -> " + this.adId);
            fireQuartile(adsEntity, AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_25);
        }
    }

    public final void onSecondQuartilePlaybackCompleted() {
        Companion companion = INSTANCE;
        companion.logMsg("********** onSecondQuartilePlaybackCompleted called **********");
        AdsEntity adsEntity = this.adsEntity;
        if (adsEntity != null) {
            companion.logMsg("onSecondQuartilePlaybackCompleted called for adId -> " + this.adId);
            fireQuartile(adsEntity, AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_50);
        }
    }

    public final void onThirdQuartilePlaybackCompleted() {
        Companion companion = INSTANCE;
        companion.logMsg("********** onThirdQuartilePlaybackCompleted called **********");
        AdsEntity adsEntity = this.adsEntity;
        if (adsEntity != null) {
            companion.logMsg("onThirdQuartilePlaybackCompleted called for adId -> " + this.adId);
            fireQuartile(adsEntity, AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_75);
        }
    }

    public final void onVideoClickInteraction() {
        INSTANCE.logMsg("********** onVideoClickInteraction called **********");
        QLaNltKD qLaNltKD = this.coroutineScope;
        if (qLaNltKD != null) {
            Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new C27251(null), 2, null);
        }
    }

    public final void onVideoPlaybackCompleted() {
        AdsEntity adsEntity = this.adsEntity;
        if (adsEntity != null) {
            INSTANCE.logMsg("onVideoPlaybackCompleted called for adId -> " + this.adId);
            fireQuartile(adsEntity, AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_100);
        }
    }

    public final void releaseVideoPlayer() {
        if (this.isVideoPlayerReleased) {
            return;
        }
        this.isVideoPlayerReleased = true;
        AdsEntity adsEntity = this.adsEntity;
        if (adsEntity != null) {
            adsEntity.setVideoPlaying(false);
        }
        PGzD6265 pGzD6265 = this.exoplayer;
        if (pGzD6265 != null) {
            pGzD6265.uTIfLNK0(getPlayerListener());
            pGzD6265.eLbhX59K(getAnalyticsListener());
            pGzD6265.release();
        }
        this.exoplayer = null;
    }

    public final Object setDataForVideoPlayer(AdsEntity adsEntity, AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        Companion companion = INSTANCE;
        MHwrO player = getPlayer();
        companion.logMsg("********** setDataForVideoPlayer called ********** || " + (player != null ? Boxing.boxFloat(player.aXYSYCVY()) : null));
        if (adsEntity != null) {
            this.adsEntity = adsEntity;
            this.adsTaskModel = adsTaskModel;
            this.adId = adsEntity.getAdId();
            PGzD6265 pGzD6265 = this.exoplayer;
            if (pGzD6265 != null) {
                pGzD6265.dhljW(getPlayerListener());
            }
            PGzD6265 pGzD6266 = this.exoplayer;
            if (pGzD6266 != null) {
                pGzD6266.pXVfQS(getAnalyticsListener());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.exoplayer2.ui.PlayerView
    public void setPlayer(MHwrO player) {
        if (player instanceof PGzD6265) {
            this.exoplayer = (PGzD6265) player;
        }
        super.setPlayer(player);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.coroutineScope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
        this.playerListener = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.om.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsVideoPlayer.playerListener_delegate$lambda$0(this.njNibPNp);
            }
        });
        this.analyticsListener = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.om.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsVideoPlayer.analyticsListener_delegate$lambda$1();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsVideoPlayer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.coroutineScope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
        this.playerListener = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.om.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsVideoPlayer.playerListener_delegate$lambda$0(this.njNibPNp);
            }
        });
        this.analyticsListener = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.om.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsVideoPlayer.analyticsListener_delegate$lambda$1();
            }
        });
    }
}
