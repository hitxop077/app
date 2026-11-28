package net.one97.storefront.ads.utils;

import Ac.RFQ3AA8;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.AdsTaskModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\nJ\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010\nJ\u0017\u0010'\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\nR8\u0010+\u001a&\u0012\f\u0012\n )*\u0004\u0018\u00010\u000b0\u000b )*\u0012\u0012\f\u0012\n )*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R8\u0010-\u001a&\u0012\f\u0012\n )*\u0004\u0018\u00010\u000b0\u000b )*\u0012\u0012\f\u0012\n )*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R2\u00101\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040/j\b\u0012\u0004\u0012\u00020\u0004`00.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsViewability;", "", "<init>", "()V", "Lnet/one97/storefront/ads/modal/AdsTaskModel;", "task", "", "recheckViewabilityForTask", "(Lnet/one97/storefront/ads/modal/AdsTaskModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleTaskViewability", "(Lnet/one97/storefront/ads/modal/AdsTaskModel;)V", "", "screenName", "newTask", "addOrUpdateTaskInViewabilityList", "(Ljava/lang/String;Lnet/one97/storefront/ads/modal/AdsTaskModel;)V", "removeTaskFromRecyclerView", "msg", "logD", "(Ljava/lang/String;)V", "recheckViewabilityOnExistingAdsView$storefront_release", "recheckViewabilityOnExistingAdsView", "checkTaskForViewabiltyImpression$storefront_release", "checkTaskForViewabiltyImpression", "Landroid/view/View;", SFConstants.VIEW, "", "getViewVisibleAreaPercentage", "(Landroid/view/View;)D", "Lnet/one97/storefront/ads/modal/AdsEntity;", "adsEntity", "fireCustomViewableImpression", "(Lnet/one97/storefront/ads/modal/AdsEntity;)V", "adId", "", "isImageLoaded", "updateImageLoadedFlagInViewabilityTaskList", "(Ljava/lang/String;ZLjava/lang/String;)V", "startVideo", "stopVideo", "", "kotlin.jvm.PlatformType", "", "adViewableImpressionSet", "Ljava/util/Set;", "adsTaskInRun", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "viewabilityTaskList", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlinx/coroutines/QLaNltKD;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsViewability {
    public static final AdsViewability INSTANCE = new AdsViewability();
    private static final Set<String> adViewableImpressionSet = Collections.synchronizedSet(new LinkedHashSet());
    private static final Set<String> adsTaskInRun = Collections.synchronizedSet(new LinkedHashSet());
    private static ConcurrentHashMap<String, ArrayList<AdsTaskModel>> viewabilityTaskList = new ConcurrentHashMap<>();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static QLaNltKD coroutineScope = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K());
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdsSignalEventLogger.Companion.SfImpressionType.values().length];
            try {
                iArr[AdsSignalEventLogger.Companion.SfImpressionType.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdsSignalEventLogger.Companion.SfImpressionType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.ads.utils.AdsViewability$recheckViewabilityForTask$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.utils.AdsViewability$recheckViewabilityForTask$2", f = "AdsViewability.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdsTaskModel $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.storefront.ads.utils.AdsViewability$recheckViewabilityForTask$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.storefront.ads.utils.AdsViewability$recheckViewabilityForTask$2$1", f = "AdsViewability.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ AdsTaskModel $task;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AdsTaskModel adsTaskModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$task = adsTaskModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$task, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AdsViewability.INSTANCE.handleTaskViewability(this.$task);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdsTaskModel adsTaskModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$task = adsTaskModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$task, continuation);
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
            AdsViewability adsViewability = AdsViewability.INSTANCE;
            adsViewability.logD("rechecking for viewability " + this.$task);
            if (AdsViewability.adsTaskInRun.contains(this.$task.getAdsEntity().getAdId())) {
                adsViewability.logD("Already added in adsTaskInRun list " + this.$task.getAdsEntity().getAdId());
                return Unit.INSTANCE;
            }
            adsViewability.logD("Adding task in adsTaskInRun " + this.$task.getAdsEntity().getAdId());
            AdsViewability.adsTaskInRun.add(this.$task.getAdsEntity().getAdId());
            if (qLaNltKD != null) {
                Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new AnonymousClass1(this.$task, null), 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private AdsViewability() {
    }

    private final void addOrUpdateTaskInViewabilityList(String screenName, AdsTaskModel newTask) {
        if (screenName != null) {
            ArrayList<AdsTaskModel> arrayList = viewabilityTaskList.get(screenName);
            if (arrayList == null) {
                ConcurrentHashMap<String, ArrayList<AdsTaskModel>> concurrentHashMap = viewabilityTaskList;
                ArrayList<AdsTaskModel> arrayList2 = new ArrayList<>();
                arrayList2.add(newTask);
                concurrentHashMap.put(screenName, arrayList2);
                return;
            }
            Iterator<AdsTaskModel> it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                AdsTaskModel next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next.getAdsEntity().getAdId(), newTask.getAdsEntity().getAdId())) {
                    return;
                }
            }
            arrayList.add(newTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkTaskForViewabiltyImpression$lambda$0(AdsTaskModel adsTaskModel) {
        AdsViewability adsViewability = INSTANCE;
        adsViewability.logD("Post called for " + adsTaskModel.getAdsEntity().getAdId() + " of " + adsTaskModel.getView());
        adsViewability.handleTaskViewability(adsTaskModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleTaskViewability$lambda$2$lambda$1(AdsTaskModel adsTaskModel, long j10, View view) {
        AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType = adsTaskModel.getAdsEntity().getSfImpressionType();
        AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType2 = AdsSignalEventLogger.Companion.SfImpressionType.VIDEO;
        if (sfImpressionType == sfImpressionType2 && !adsTaskModel.getAdsEntity().isVideoPlaying()) {
            INSTANCE.logD(adsTaskModel.getView() + " is video but is not playing so returning from level 2");
            return;
        }
        boolean z10 = true;
        if (adsTaskModel.getAdsEntity().getSfImpressionType() == sfImpressionType2) {
            z10 = System.currentTimeMillis() - adsTaskModel.getAdsEntity().getVideoStartedAt() > j10;
            INSTANCE.logD(adsTaskModel.getView() + " is video & is playing so moving ahead for visibility check on level 2 || time ->>>> " + (System.currentTimeMillis() - adsTaskModel.getAdsEntity().getVideoStartedAt()) + " || videoDurationCheckFlag -> " + z10);
        }
        AdsViewability adsViewability = INSTANCE;
        double viewVisibleAreaPercentage = adsViewability.getViewVisibleAreaPercentage(view);
        adsViewability.logD("After " + j10 + " ms " + adsTaskModel.getAdsEntity().getAdId() + " is viewable with " + viewVisibleAreaPercentage + RFQ3AA8.GTM_LABEL_PERCENTAGE);
        if (viewVisibleAreaPercentage < 50.0d || !z10) {
            adsViewability.logD("❌❌❌❌❌ View is not viewable with more than 50 % visibility in " + j10 + " ms, so not firing custom event for " + adsTaskModel.getAdsEntity().getAdId() + ", retry will be preformed after any OnScroll callback is received using list " + viewabilityTaskList + " ❌❌❌❌❌");
        } else {
            adsViewability.logD("✅✅✅✅✅ View is viewable with more than 50 % visibility in " + j10 + " ms so firing custom event for " + adsTaskModel.getAdsEntity().getAdId() + ", and saving this in " + adViewableImpressionSet + " ✅✅✅✅✅");
            adsViewability.removeTaskFromRecyclerView(adsTaskModel);
            adsViewability.fireCustomViewableImpression(adsTaskModel.getAdsEntity());
        }
        adsTaskInRun.remove(adsTaskModel.getAdsEntity().getAdId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String msg) {
        INSTANCE.getClass();
        Thread.currentThread().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object recheckViewabilityForTask(AdsTaskModel adsTaskModel, Continuation<? super Unit> continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(adsTaskModel, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    private final void removeTaskFromRecyclerView(AdsTaskModel task) {
        String screenName = task.getAdsEntity().getScreenName();
        if (screenName == null) {
            logD("removeTaskFromRecyclerView: screenName is null for adId=" + task.getAdsEntity().getAdId() + ", skipping removal");
            return;
        }
        logD("Removing this " + task.getAdsEntity().getAdId() + " from viewabilityTaskList, as this was viewable defination pass and its custom event will be fired, remaining viewabilityTaskList are " + viewabilityTaskList);
        ArrayList<AdsTaskModel> arrayList = viewabilityTaskList.get(screenName);
        if (arrayList != null) {
            arrayList.remove(task);
            if (arrayList.isEmpty()) {
                viewabilityTaskList.remove(screenName);
            }
        }
    }

    public final void checkTaskForViewabiltyImpression$storefront_release(final AdsTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        logD("Starting Viewabilty for " + task.getAdsEntity().getAdId());
        if (task.getView() == null) {
            logD("Item not attached but pulse called, ignoring it. " + task);
            return;
        }
        Set<String> set = adViewableImpressionSet;
        logD("Viewable Impression fired for " + set);
        Set<String> set2 = adsTaskInRun;
        logD("Currently running task are " + set2);
        logD("Currently task for those method has been called but they are not able to meet viewable defination and waiting for retrigger " + viewabilityTaskList);
        if (set.contains(task.getAdsEntity().getAdId())) {
            logD("Already fired viewable impression for " + task.getAdsEntity().getAdId());
            return;
        }
        if (set2.contains(task.getAdsEntity().getAdId())) {
            logD("Already added in adsTaskInRun list " + task.getAdsEntity().getAdId());
            return;
        }
        logD("Adding task in adsTaskInRun " + task.getAdsEntity().getAdId());
        set2.add(task.getAdsEntity().getAdId());
        logD("After adding task in adsTaskInRun " + set2);
        logD("Before adding data in viewabilityTaskList " + viewabilityTaskList);
        addOrUpdateTaskInViewabilityList(task.getAdsEntity().getScreenName(), task);
        logD("After adding data in viewabilityTaskList " + viewabilityTaskList);
        task.getView().post(new Runnable() { // from class: net.one97.storefront.ads.utils.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AdsViewability.checkTaskForViewabiltyImpression$lambda$0(task);
            }
        });
    }

    public final void fireCustomViewableImpression(AdsEntity adsEntity) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        String adId = adsEntity.getAdId();
        Set<String> adViewableImpressionSet2 = adViewableImpressionSet;
        logD("Firing Viewable Impression custom event for " + adId + " || Already Fired are " + adViewableImpressionSet2);
        Intrinsics.checkNotNullExpressionValue(adViewableImpressionSet2, "adViewableImpressionSet");
        synchronized (adViewableImpressionSet2) {
            try {
                if (!adViewableImpressionSet2.contains(adsEntity.getAdId())) {
                    adViewableImpressionSet2.add(adsEntity.getAdId());
                    AdsSignalEventLogger.Companion.fireSignalEvents$default(AdsSignalEventLogger.INSTANCE, adsEntity, null, AdsSignalEventLogger.VIEWABLE_IMPRESSION, null, null, 24, null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final double getViewVisibleAreaPercentage(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        boolean localVisibleRect = view.getLocalVisibleRect(rect);
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect2);
        logD("Checking Item in ViewPort for " + view + " -> " + rect + " " + rect2);
        logD("Checking for visibility " + localVisibleRect + " " + globalVisibleRect + " isAttached " + view.isAttachedToWindow());
        if (rect2.equals(rect)) {
            logD("Item Not in ViewPort " + rect + " " + rect2);
            return -1.0d;
        }
        if (!localVisibleRect || !globalVisibleRect) {
            logD("some Rect is not visible");
            return -1.0d;
        }
        if (!view.isAttachedToWindow()) {
            logD("view was not AttachedToWindow " + view.isAttachedToWindow());
            return -1.0d;
        }
        logD("Rect unequal " + rect + " " + rect2);
        double dHeight = (((double) (rect2.height() * rect2.width())) / ((double) (view.getMeasuredHeight() * view.getMeasuredWidth()))) * ((double) 100);
        logD("Item is " + dHeight + " % of " + view);
        return dHeight;
    }

    public final void recheckViewabilityOnExistingAdsView$storefront_release(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        logD("executeOnScroll " + screenName + " && viewabilityTaskList is " + viewabilityTaskList);
        if (viewabilityTaskList.isEmpty()) {
            logD("Viewability list is empty");
        } else {
            Lx1jI.zDWsfFRp(coroutineScope, Q5YIo.aXYSYCVY(), null, new AdsViewability$recheckViewabilityOnExistingAdsView$1(screenName, null), 2, null);
        }
    }

    public final void startVideo(AdsTaskModel task) {
        if (task != null) {
            INSTANCE.logD("Attempting to start video for " + task.getAdsEntity().getAdId());
            if (Lx1jI.zDWsfFRp(coroutineScope, Q5YIo.aXYSYCVY(), null, new AdsViewability$startVideo$1$1(task, task, null), 2, null) != null) {
                return;
            }
        }
        logD("Task is null, cannot start video");
        Unit unit = Unit.INSTANCE;
    }

    public final void stopVideo(AdsTaskModel task) {
        if (task == null) {
            logD("Task is null, cannot stop video");
            return;
        }
        AdsViewability adsViewability = INSTANCE;
        adsViewability.logD("Attempting to stop video for " + task.getAdsEntity().getAdId());
        task.getAdsEntity().setVideoStartedAt(0L);
        Set<String> set = adsTaskInRun;
        if (set.contains(task.getAdsEntity().getAdId())) {
            adsViewability.logD("Removing " + task.getAdsEntity().getAdId() + " from adsTaskInRun");
            set.remove(task.getAdsEntity().getAdId());
            adsViewability.logD("After Removing from adsTaskInRun: " + set);
        } else {
            adsViewability.logD(task.getAdsEntity().getAdId() + " not found in adsTaskInRun");
        }
        String screenName = task.getAdsEntity().getScreenName();
        if (screenName == null) {
            adsViewability.logD("screenName is null for adId=" + task.getAdsEntity().getAdId() + ", skipping viewabilityTaskList removal");
            return;
        }
        ArrayList<AdsTaskModel> arrayList = viewabilityTaskList.get(screenName);
        if (arrayList == null) {
            adsViewability.logD("No tasks found for screen " + screenName + " in viewabilityTaskList");
            return;
        }
        if (!arrayList.remove(task)) {
            adsViewability.logD(task.getAdsEntity().getAdId() + " not found in viewabilityTaskList for screen " + screenName);
            return;
        }
        adsViewability.logD("Removed " + task.getAdsEntity().getAdId() + " from viewabilityTaskList for screen " + screenName);
        if (arrayList.isEmpty()) {
            viewabilityTaskList.remove(screenName);
            adsViewability.logD("No more tasks for screen " + screenName + ", removing entry from viewabilityTaskList");
        }
    }

    public final void updateImageLoadedFlagInViewabilityTaskList(String adId, boolean isImageLoaded, String screenName) {
        Object next;
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        logD("Updating image loaded flag for " + adId + " with " + isImageLoaded + " in " + screenName);
        if (viewabilityTaskList.isEmpty()) {
            logD("viewabilityTaskList data is empty");
            return;
        }
        logD("viewabilityTaskList data is " + viewabilityTaskList);
        ArrayList<AdsTaskModel> arrayList = viewabilityTaskList.get(screenName);
        if (arrayList != null) {
            Iterator<T> it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((AdsTaskModel) next).getAdsEntity().getAdId(), adId));
            AdsTaskModel adsTaskModel = (AdsTaskModel) next;
            if (adsTaskModel != null) {
                adsTaskModel.getAdsEntity().setAdsLoaded(isImageLoaded);
            }
            AdsViewability adsViewability = INSTANCE;
            adsViewability.logD("updated viewabilityTaskList data is " + viewabilityTaskList);
            adsViewability.recheckViewabilityOnExistingAdsView$storefront_release(screenName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTaskViewability(final AdsTaskModel task) {
        boolean z10;
        final long j10;
        logD("handleTaskViewability called for " + task.getAdsEntity().getAdId() + " of " + task.getView());
        try {
            final View view = task.getView();
            if (view == null) {
                logD("Item not attached but pulse called, ignoring it. " + task);
                adsTaskInRun.remove(task.getAdsEntity().getAdId());
                return;
            }
            if (!task.getAdsEntity().isAdsLoaded()) {
                logD("Image is not loaded, ignoring it. " + task);
                adsTaskInRun.remove(task.getAdsEntity().getAdId());
                return;
            }
            AdsViewability adsViewability = INSTANCE;
            adsViewability.logD("Checking if view " + task.getView() + " is viewable for starting time");
            double viewVisibleAreaPercentage = adsViewability.getViewVisibleAreaPercentage(view);
            if (viewVisibleAreaPercentage == -1.0d) {
                adsViewability.logD("Item is not viewable " + task.getView() + " so returning");
                adsTaskInRun.remove(task.getAdsEntity().getAdId());
                return;
            }
            adsViewability.logD(task.getView() + " is viewable with this " + viewVisibleAreaPercentage + aOrlEQzSQza.GtyOtGuFckRmDK);
            if (viewVisibleAreaPercentage >= 50.0d) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i10 = WhenMappings.$EnumSwitchMapping$0[task.getAdsEntity().getSfImpressionType().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    j10 = 2000;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                j10 = 1000;
            }
            if (z10) {
                adsViewability.logD("🟡🟡🟡🟡🟡 view is viewable, starting handler of " + j10 + " ms for " + task.getAdsEntity().getAdId() + " 🟡🟡🟡🟡🟡");
                AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType = task.getAdsEntity().getSfImpressionType();
                AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType2 = AdsSignalEventLogger.Companion.SfImpressionType.VIDEO;
                if (sfImpressionType == sfImpressionType2 && !task.getAdsEntity().isVideoPlaying()) {
                    adsViewability.logD(task.getView() + " is video but is not playing, so returning from level 1");
                    return;
                }
                if (task.getAdsEntity().getSfImpressionType() == sfImpressionType2) {
                    adsViewability.logD(task.getView() + " is video & is playing so moving ahead for visibility check on level 1");
                }
                handler.postDelayed(new Runnable() { // from class: net.one97.storefront.ads.utils.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdsViewability.handleTaskViewability$lambda$2$lambda$1(task, j10, view);
                    }
                }, j10);
                return;
            }
            adsViewability.logD("Item is not viewable " + task.getView());
            adsTaskInRun.remove(task.getAdsEntity().getAdId());
        } catch (Exception e10) {
            logD("Error in handleTaskViewability: " + e10.getMessage());
            adsTaskInRun.remove(task.getAdsEntity().getAdId());
        }
    }
}
