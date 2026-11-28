package net.one97.storefront.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.VI3TfJlk;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.ads.evt.EvtManager;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.AdsEntityKt;
import net.one97.storefront.ads.modal.AdsTaskModel;
import net.one97.storefront.ads.modal.SfMetadata;
import net.one97.storefront.ads.om.AdsVideoPlayer;
import net.one97.storefront.ads.om.OmManager;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.ads.utils.AdsViewability;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ8\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 J \u0010!\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J%\u0010+\u001a\u00020\u00042\u0006\u0010(\u001a\u00020$2\u0006\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$H\u0080@¢\u0006\u0004\b1\u00102J\"\u00107\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$2\u0006\u00104\u001a\u00020\u000eH\u0080@¢\u0006\u0004\b5\u00106J\u001a\u00109\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$H\u0080@¢\u0006\u0004\b8\u00102J\u001a\u0010;\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$H\u0080@¢\u0006\u0004\b:\u00102J*\u0010A\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<H\u0080@¢\u0006\u0004\b?\u0010@J\u001a\u0010D\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0080@¢\u0006\u0004\bB\u0010CJ\u001a\u0010F\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0080@¢\u0006\u0004\bE\u0010CJ\u001a\u0010H\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$H\u0080@¢\u0006\u0004\bG\u00102J\u001a\u0010J\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$H\u0080@¢\u0006\u0004\bI\u00102J\"\u0010M\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010$2\u0006\u0010>\u001a\u00020<H\u0080@¢\u0006\u0004\bK\u0010LJ\u0010\u0010N\u001a\u00020\u0004H\u0086@¢\u0006\u0004\bN\u0010OR\u001c\u0010Q\u001a\n P*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010a¨\u0006c"}, d2 = {"Lnet/one97/storefront/ads/AdsManager;", "", "<init>", "()V", "", "init", "Lnet/one97/storefront/ads/modal/AdsEntity;", "adsEntity", "", "pos", "submitItemForAdImpressionPixel", "(Lnet/one97/storefront/ads/modal/AdsEntity;I)V", "submitItemForAdClickPixel", "adEntity", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;", "videoWidgetQuartile", "submitItemForQuartileForVideoPlayer", "(Lnet/one97/storefront/ads/modal/AdsEntity;ILnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;)V", "Landroid/view/View;", SFConstants.VIEW, "sfAdEntity", "", "obstructionsViews", "Landroidx/lifecycle/VI3TfJlk;", "lifecycle", "callSfOmSDK", "(Landroid/view/View;Lnet/one97/storefront/ads/modal/AdsEntity;Ljava/util/List;Landroidx/lifecycle/VI3TfJlk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/storefront/ads/modal/AdsTaskModel;", "adsTaskModel", "callSfOmSDKForVideoWidget", "(Lnet/one97/storefront/ads/modal/AdsEntity;Ljava/util/List;Landroidx/lifecycle/VI3TfJlk;Lnet/one97/storefront/ads/modal/AdsTaskModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callViewabiltyImpressionForVideoWidget", "(Lnet/one97/storefront/ads/modal/AdsEntity;Lnet/one97/storefront/ads/modal/AdsTaskModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callEvtForVideoWidget", "getViewVisibleAreaPercentage", "(Landroid/view/View;)V", "", "screenName", "recheckViewabilityOnExistingAdsView", "(Ljava/lang/String;)V", "adId", "", "isImageLoaded", "updateImageLoadedFlagInViewabilityTaskList", "(Ljava/lang/String;ZLjava/lang/String;)V", "fireCustomViewableImpression", "(Lnet/one97/storefront/ads/modal/AdsEntity;)V", "checkTaskForViewabiltyImpression", "(Lnet/one97/storefront/ads/modal/AdsTaskModel;)V", "adLoadedForVideo$storefront_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adLoadedForVideo", "quartile", "fireQuartile$storefront_release", "(Ljava/lang/String;Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireQuartile", "onVideoClickInteraction$storefront_release", "onVideoClickInteraction", "impressionOccurred$storefront_release", "impressionOccurred", "", "duration", "volume", "onMediaEventStart$storefront_release", "(Ljava/lang/String;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMediaEventStart", "onMediaEventResume$storefront_release", "(Lnet/one97/storefront/ads/modal/AdsTaskModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMediaEventResume", "onMediaEventPause$storefront_release", "onMediaEventPause", "onMediaEventBufferStart$storefront_release", "onMediaEventBufferStart", "onMediaEventBufferFinish$storefront_release", "onMediaEventBufferFinish", "onMediaEventVolumeChange$storefront_release", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMediaEventVolumeChange", "finishAllAdSessions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Lnet/one97/storefront/ads/evt/EvtManager;", "evtManager$delegate", "Lkotlin/Lazy;", "getEvtManager", "()Lnet/one97/storefront/ads/evt/EvtManager;", "evtManager", "Lnet/one97/storefront/ads/om/OmManager;", "omManager$delegate", "getOmManager", "()Lnet/one97/storefront/ads/om/OmManager;", "omManager", "Lnet/one97/storefront/ads/utils/AdsViewability;", "adsVisibility$delegate", "getAdsVisibility", "()Lnet/one97/storefront/ads/utils/AdsViewability;", "adsVisibility", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsManager {
    public static final AdsManager INSTANCE = new AdsManager();
    private static final String TAG = AdsManager.class.getSimpleName();

    /* JADX INFO: renamed from: evtManager$delegate, reason: from kotlin metadata */
    private static final Lazy evtManager = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AdsManager.evtManager_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: omManager$delegate, reason: from kotlin metadata */
    private static final Lazy omManager = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AdsManager.omManager_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: adsVisibility$delegate, reason: from kotlin metadata */
    private static final Lazy adsVisibility = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AdsViewability.INSTANCE;
        }
    });
    public static final int $stable = 8;

    private AdsManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvtManager evtManager_delegate$lambda$0() {
        return new EvtManager();
    }

    private final AdsViewability getAdsVisibility() {
        return (AdsViewability) adsVisibility.getValue();
    }

    private final EvtManager getEvtManager() {
        return (EvtManager) evtManager.getValue();
    }

    private final OmManager getOmManager() {
        return (OmManager) omManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmManager omManager_delegate$lambda$1() {
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new OmManager(context);
    }

    public final Object adLoadedForVideo$storefront_release(String str, Continuation<? super Unit> continuation) {
        Object objAdLoadedForVideo$storefront_release = getOmManager().adLoadedForVideo$storefront_release(str, continuation);
        return objAdLoadedForVideo$storefront_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAdLoadedForVideo$storefront_release : Unit.INSTANCE;
    }

    public final Object callEvtForVideoWidget(AdsEntity adsEntity, AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        if (!(adsTaskModel.getView() instanceof AdsVideoPlayer)) {
            return Unit.INSTANCE;
        }
        Object dataForVideoPlayer = ((AdsVideoPlayer) adsTaskModel.getView()).setDataForVideoPlayer(adsEntity, adsTaskModel, continuation);
        return dataForVideoPlayer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? dataForVideoPlayer : Unit.INSTANCE;
    }

    public final Object callSfOmSDK(View view, AdsEntity adsEntity, List<? extends View> list, VI3TfJlk vI3TfJlk, Continuation<? super Unit> continuation) {
        AdsTaskModel adsTaskModel = new AdsTaskModel(view, adsEntity);
        if (TextUtils.isEmpty(adsEntity.getAdId())) {
            return Unit.INSTANCE;
        }
        if (AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY != adsEntity.getSfImpressionType()) {
            SfMetadata adMetadata = AdsEntityKt.getAdMetadata(adsEntity);
            if ((adMetadata != null ? adMetadata.getVerificationResources() : null) == null) {
                return Unit.INSTANCE;
            }
            adsEntity.toString();
            checkTaskForViewabiltyImpression(adsTaskModel);
            Object sfAdDataJson = getOmManager().setSfAdDataJson(adsEntity, view, list, vI3TfJlk, continuation);
            return sfAdDataJson == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sfAdDataJson : Unit.INSTANCE;
        }
        if (!(view instanceof WebView)) {
            Objects.toString(view);
            return Unit.INSTANCE;
        }
        String htmlContent = adsEntity.getHtmlContent();
        if (htmlContent == null || StringsKt.isBlank(htmlContent)) {
            return Unit.INSTANCE;
        }
        adsEntity.getAdId();
        String htmlContent2 = adsEntity.getHtmlContent();
        if (htmlContent2 != null) {
            Boxing.boxInt(htmlContent2.length());
        }
        checkTaskForViewabiltyImpression(adsTaskModel);
        Object sfAdDataJson2 = getOmManager().setSfAdDataJson(adsEntity, view, list, vI3TfJlk, continuation);
        return sfAdDataJson2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sfAdDataJson2 : Unit.INSTANCE;
    }

    public final Object callSfOmSDKForVideoWidget(AdsEntity adsEntity, List<? extends View> list, VI3TfJlk vI3TfJlk, AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        if (!TextUtils.isEmpty(adsEntity.getAdId())) {
            SfMetadata adMetadata = AdsEntityKt.getAdMetadata(adsEntity);
            if ((adMetadata != null ? adMetadata.getVerificationResources() : null) != null) {
                adsEntity.toString();
                Object sfAdDataJson = getOmManager().setSfAdDataJson(adsEntity, adsTaskModel.getView(), list, vI3TfJlk, continuation);
                return sfAdDataJson == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sfAdDataJson : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object callViewabiltyImpressionForVideoWidget(AdsEntity adsEntity, AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        if (!TextUtils.isEmpty(adsEntity.getAdId())) {
            checkTaskForViewabiltyImpression(adsTaskModel);
        }
        return Unit.INSTANCE;
    }

    public final void checkTaskForViewabiltyImpression(AdsTaskModel adsTaskModel) {
        Intrinsics.checkNotNullParameter(adsTaskModel, "adsTaskModel");
        getAdsVisibility().checkTaskForViewabiltyImpression$storefront_release(adsTaskModel);
    }

    public final Object finishAllAdSessions(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public final void fireCustomViewableImpression(AdsEntity adsEntity) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        getAdsVisibility().fireCustomViewableImpression(adsEntity);
    }

    public final Object fireQuartile$storefront_release(String str, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile, Continuation<? super Unit> continuation) {
        return getOmManager().fireQuartile$storefront_release(str, videoWidgetQuartile, continuation);
    }

    public final void getViewVisibleAreaPercentage(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getAdsVisibility().getViewVisibleAreaPercentage(view);
    }

    public final Object impressionOccurred$storefront_release(String str, Continuation<? super Unit> continuation) {
        Object objImpressionOccurred;
        return (str == null || (objImpressionOccurred = INSTANCE.getOmManager().impressionOccurred(str, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objImpressionOccurred;
    }

    public final void init() {
        getOmManager();
    }

    public final Object onMediaEventBufferFinish$storefront_release(String str, Continuation<? super Unit> continuation) {
        return getOmManager().onMediaEventBufferFinish$storefront_release(str, continuation);
    }

    public final Object onMediaEventBufferStart$storefront_release(String str, Continuation<? super Unit> continuation) {
        return getOmManager().onMediaEventBufferStart$storefront_release(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onMediaEventPause$storefront_release(AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        AdsManager$onMediaEventPause$1 adsManager$onMediaEventPause$1;
        if (continuation instanceof AdsManager$onMediaEventPause$1) {
            adsManager$onMediaEventPause$1 = (AdsManager$onMediaEventPause$1) continuation;
            int i10 = adsManager$onMediaEventPause$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                adsManager$onMediaEventPause$1.label = i10 - Integer.MIN_VALUE;
            } else {
                adsManager$onMediaEventPause$1 = new AdsManager$onMediaEventPause$1(this, continuation);
            }
        } else {
            adsManager$onMediaEventPause$1 = new AdsManager$onMediaEventPause$1(this, continuation);
        }
        Object obj = adsManager$onMediaEventPause$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = adsManager$onMediaEventPause$1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (adsTaskModel != null) {
                OmManager omManager2 = INSTANCE.getOmManager();
                String adId = adsTaskModel.getAdsEntity().getAdId();
                adsManager$onMediaEventPause$1.L$0 = adsTaskModel;
                adsManager$onMediaEventPause$1.label = 1;
                if (omManager2.onMediaEventPause$storefront_release(adId, adsManager$onMediaEventPause$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        adsTaskModel = (AdsTaskModel) adsManager$onMediaEventPause$1.L$0;
        ResultKt.throwOnFailure(obj);
        INSTANCE.getAdsVisibility().stopVideo(adsTaskModel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onMediaEventResume$storefront_release(AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        AdsManager$onMediaEventResume$1 adsManager$onMediaEventResume$1;
        if (continuation instanceof AdsManager$onMediaEventResume$1) {
            adsManager$onMediaEventResume$1 = (AdsManager$onMediaEventResume$1) continuation;
            int i10 = adsManager$onMediaEventResume$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                adsManager$onMediaEventResume$1.label = i10 - Integer.MIN_VALUE;
            } else {
                adsManager$onMediaEventResume$1 = new AdsManager$onMediaEventResume$1(this, continuation);
            }
        } else {
            adsManager$onMediaEventResume$1 = new AdsManager$onMediaEventResume$1(this, continuation);
        }
        Object obj = adsManager$onMediaEventResume$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = adsManager$onMediaEventResume$1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (adsTaskModel != null) {
                OmManager omManager2 = INSTANCE.getOmManager();
                String adId = adsTaskModel.getAdsEntity().getAdId();
                adsManager$onMediaEventResume$1.L$0 = adsTaskModel;
                adsManager$onMediaEventResume$1.label = 1;
                if (omManager2.onMediaEventResume$storefront_release(adId, adsManager$onMediaEventResume$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        adsTaskModel = (AdsTaskModel) adsManager$onMediaEventResume$1.L$0;
        ResultKt.throwOnFailure(obj);
        INSTANCE.getAdsVisibility().startVideo(adsTaskModel);
        return Unit.INSTANCE;
    }

    public final Object onMediaEventStart$storefront_release(String str, float f10, float f11, Continuation<? super Unit> continuation) {
        return getOmManager().mediaEventStart$storefront_release(str, f10, f11, continuation);
    }

    public final Object onMediaEventVolumeChange$storefront_release(String str, float f10, Continuation<? super Unit> continuation) {
        return getOmManager().onMediaEventVolumeChange$storefront_release(str, f10, continuation);
    }

    public final Object onVideoClickInteraction$storefront_release(String str, Continuation<? super Unit> continuation) {
        return getOmManager().onVideoClickInteraction$storefront_release(str, continuation);
    }

    public final void recheckViewabilityOnExistingAdsView(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        getAdsVisibility().recheckViewabilityOnExistingAdsView$storefront_release(screenName);
    }

    public final void submitItemForAdClickPixel(AdsEntity adsEntity, int pos) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        getEvtManager().submitItemForAdClickPixel(adsEntity, pos);
    }

    public final void submitItemForAdImpressionPixel(AdsEntity adsEntity, int pos) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        EvtManager.submitItemForAdImpressionPixel$default(getEvtManager(), adsEntity, pos, false, 4, null);
    }

    public final void submitItemForQuartileForVideoPlayer(AdsEntity adEntity, int pos, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile) {
        Intrinsics.checkNotNullParameter(adEntity, "adEntity");
        Intrinsics.checkNotNullParameter(videoWidgetQuartile, "videoWidgetQuartile");
        getEvtManager().submitItemForQuartileForVideoPlayer(adEntity, pos, videoWidgetQuartile);
    }

    public final void updateImageLoadedFlagInViewabilityTaskList(String adId, boolean isImageLoaded, String screenName) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        LogUtils.d("SFBaseViewHolder", "updateImageLoadedFlagInViewabilityTaskList2 " + adId + " || " + screenName);
        getAdsVisibility().updateImageLoadedFlagInViewabilityTaskList(adId, isImageLoaded, screenName);
    }
}
