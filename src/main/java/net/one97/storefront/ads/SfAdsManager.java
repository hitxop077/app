package net.one97.storefront.ads;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.network.CJRCommonNetworkCall;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.AdsEntityKt;
import net.one97.storefront.ads.modal.SfMetadata;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.ads.utils.OmFlowResolver;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\"\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ4\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001cJ2\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001cJ4\u0010 \u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001cJ\u000e\u0010!\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u0005J\u001e\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005J\u0010\u0010-\u001a\u00020'2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010-\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010.\u001a\u00020'2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006/"}, d2 = {"Lnet/one97/storefront/ads/SfAdsManager;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "init", "", "adsManager", "Lnet/one97/storefront/ads/AdsManager;", "getAdsManager", "()Lnet/one97/storefront/ads/AdsManager;", "adsManager$delegate", "Lkotlin/Lazy;", "submitItemForAdImpressionPixel", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "pos", "", "submitItemForAdClickPixel", "submitItemForSfOmSDK", SFConstants.VIEW, "Landroid/view/View;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "obstructionsViews", "", "submitAdsEntityForSfOmSDK", "adsEntity", "Lnet/one97/storefront/ads/modal/AdsEntity;", "submitItemForSfOmAndEVTForVideoWidget", "finishAllAdSessions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRequestId", "context", "Landroid/content/Context;", "isNotVideoWidget", "", "recheckViewabilityOnExistingAdsView", "screenName", "updateImageLoadedFlagInViewabilityTaskList", "adId", "isImageLoaded", "isValidOmDataPresent", "isValidAdsDataPresent", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SfAdsManager {
    public static final SfAdsManager INSTANCE = new SfAdsManager();
    private static final String TAG = SfAdsManager.class.getSimpleName();

    /* JADX INFO: renamed from: adsManager$delegate, reason: from kotlin metadata */
    private static final Lazy adsManager = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.ads.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AdsManager.INSTANCE;
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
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

    /* JADX INFO: renamed from: net.one97.storefront.ads.SfAdsManager$submitAdsEntityForSfOmSDK$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.SfAdsManager$submitAdsEntityForSfOmSDK$1", f = "SfAdsManager.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdsEntity $adsEntity;
        final /* synthetic */ CustomAction $customAction;
        final /* synthetic */ AdsSignalEventLogger.Companion.SfImpressionType $impressionType;
        final /* synthetic */ List<View> $obstructionsViews;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType, AdsEntity adsEntity, List<? extends View> list, CustomAction customAction, View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$impressionType = sfImpressionType;
            this.$adsEntity = adsEntity;
            this.$obstructionsViews = list;
            this.$customAction = customAction;
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$impressionType, this.$adsEntity, this.$obstructionsViews, this.$customAction, this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RkdvoZ lifeCycleOwner;
            ISFContainerDataProvider isfContainerDataProvider;
            Function0<List<View>> pageObstructions;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String unused = SfAdsManager.TAG;
                this.$impressionType.getValue();
                AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType = this.$adsEntity.getSfImpressionType();
                this.$adsEntity.getHtmlContent();
                Objects.toString(sfImpressionType);
                List<View> arrayList = this.$obstructionsViews;
                if (arrayList == null && ((isfContainerDataProvider = this.$customAction.getIsfContainerDataProvider()) == null || (pageObstructions = isfContainerDataProvider.getPageObstructions()) == null || (arrayList = pageObstructions.invoke()) == null)) {
                    arrayList = new ArrayList<>();
                }
                List<View> list = arrayList;
                LifeCycleModelListener lifeCycleOwnerListener = this.$customAction.getLifeCycleOwnerListener();
                VI3TfJlk lifecycle = (lifeCycleOwnerListener == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null) ? null : lifeCycleOwner.getLifecycle();
                String unused2 = SfAdsManager.TAG;
                this.$impressionType.getValue();
                AdsManager adsManager = SfAdsManager.INSTANCE.getAdsManager();
                View view = this.$view;
                AdsEntity adsEntity = this.$adsEntity;
                this.label = 1;
                if (adsManager.callSfOmSDK(view, adsEntity, list, lifecycle, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: net.one97.storefront.ads.SfAdsManager$submitItemForSfOmAndEVTForVideoWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.ads.SfAdsManager$submitItemForSfOmAndEVTForVideoWidget$1", f = "SfAdsManager.kt", i = {0, 0, 1, 1}, l = {Constants.ACTION_INCORRECT_OTP, Constants.ACTION_NB_WV_LOGIN_CLICKED, 182}, m = "invokeSuspend", n = {"sfAdEntity", "adsTaskModel", "sfAdEntity", "adsTaskModel"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C27221 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ CustomAction $customAction;
        final /* synthetic */ Item $item;
        final /* synthetic */ List<View> $obstructionsViews;
        final /* synthetic */ View $view;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27221(Item item, View view, CustomAction customAction, List<? extends View> list, Continuation<? super C27221> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$view = view;
            this.$customAction = customAction;
            this.$obstructionsViews = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27221(this.$item, this.$view, this.$customAction, this.$obstructionsViews, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008c A[Catch: Exception -> 0x0017, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0017, blocks: (B:7:0x0011, B:27:0x008c, B:31:0x0098, B:33:0x009e, B:38:0x00b1, B:40:0x00b9, B:42:0x00bf, B:45:0x00c9, B:49:0x00d3, B:51:0x00d9, B:53:0x00df), top: B:76:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:69:0x010f  */
        /* JADX WARN: Code duplicated, block: B:72:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00f8, code lost:
        
            if (r4.callSfOmSDKForVideoWidget(r5, r6, r7, r8, r9) == r0) goto L60;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 278
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.ads.SfAdsManager.C27221.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27221) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private SfAdsManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdsManager getAdsManager() {
        return (AdsManager) adsManager.getValue();
    }

    private final boolean isNotVideoWidget(Item item) {
        return !ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE.equals(item.getParentType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void submitAdsEntityForSfOmSDK$default(SfAdsManager sfAdsManager, View view, AdsEntity adsEntity, CustomAction customAction, List list, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            list = null;
        }
        sfAdsManager.submitAdsEntityForSfOmSDK(view, adsEntity, customAction, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void submitItemForSfOmAndEVTForVideoWidget$default(SfAdsManager sfAdsManager, View view, Item item, CustomAction customAction, List list, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            list = null;
        }
        sfAdsManager.submitItemForSfOmAndEVTForVideoWidget(view, item, customAction, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void submitItemForSfOmSDK$default(SfAdsManager sfAdsManager, View view, Item item, CustomAction customAction, List list, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            list = null;
        }
        sfAdsManager.submitItemForSfOmSDK(view, item, customAction, list);
    }

    public final Object finishAllAdSessions(Continuation<? super Unit> continuation) {
        Object objFinishAllAdSessions = getAdsManager().finishAllAdSessions(continuation);
        return objFinishAllAdSessions == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishAllAdSessions : Unit.INSTANCE;
    }

    public final String getRequestId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.osx7Pl0E(applicationContext, CJRCommonNetworkCall.VerticalId.HOME).bsO5Vo(SFConstants.ADSSDKREQUESTID, null, true);
    }

    public final void init() {
        getAdsManager().init();
    }

    public final boolean isValidAdsDataPresent(Item item) {
        SFJsonObject jsonObject;
        return (item == null || item.isCacheResponse() || item.getMdisplaymetadata() == null || (jsonObject = item.getMdisplaymetadata().getJsonObject("metadata")) == null || jsonObject.getString(SFConstants.VENDOR_KEY) == null || jsonObject.getString(SFConstants.VERIFICATION_PARAMETERS) == null || jsonObject.getString(SFConstants.JAVASCRIPT_RESOURCE_URL) == null) ? false : true;
    }

    public final boolean isValidOmDataPresent(Item item) {
        if (item != null && !item.isCacheResponse()) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[OmFlowResolver.INSTANCE.resolveSfImpressionType(item).ordinal()];
            if (i10 != 1) {
                if (i10 == 2 || i10 == 3) {
                    return isValidAdsDataPresent(item);
                }
                throw new NoWhenBranchMatchedException();
            }
            String iframe = item.getIframe();
            if (iframe != null && !StringsKt.isBlank(iframe)) {
                return true;
            }
        }
        return false;
    }

    public final void recheckViewabilityOnExistingAdsView(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        getAdsManager().recheckViewabilityOnExistingAdsView(screenName);
    }

    public final void submitAdsEntityForSfOmSDK(View view, AdsEntity adsEntity, CustomAction customAction, List<? extends View> obstructionsViews) {
        RkdvoZ lifeCycleOwner;
        O5Z56VT6 o5z56vt6EszJ2B0a;
        RkdvoZ lifeCycleOwner2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        Objects.toString(adsEntity.getSfImpressionType());
        Objects.toString(customAction);
        if (!isValidOmDataPresent(adsEntity) || customAction == null) {
            isValidOmDataPresent(adsEntity);
            return;
        }
        try {
            AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType = adsEntity.getSfImpressionType();
            sfImpressionType.getValue();
            adsEntity.getViewId();
            LifeCycleModelListener lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener();
            Objects.toString((lifeCycleOwnerListener == null || (lifeCycleOwner2 = lifeCycleOwnerListener.getLifeCycleOwner()) == null) ? null : IMpOqqn.eszJ2B0a(lifeCycleOwner2));
            LifeCycleModelListener lifeCycleOwnerListener2 = customAction.getLifeCycleOwnerListener();
            if (lifeCycleOwnerListener2 == null || (lifeCycleOwner = lifeCycleOwnerListener2.getLifeCycleOwner()) == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(lifeCycleOwner)) == null) {
                return;
            }
            Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new AnonymousClass1(sfImpressionType, adsEntity, obstructionsViews, customAction, view, null), 3, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void submitItemForAdClickPixel(Item item, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isNotVideoWidget(item)) {
            getAdsManager().submitItemForAdClickPixel(ExtensionUtils.INSTANCE.toAdsData(item), pos);
        }
    }

    public final void submitItemForAdImpressionPixel(Item item, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isNotVideoWidget(item)) {
            getAdsManager().submitItemForAdImpressionPixel(ExtensionUtils.INSTANCE.toAdsData(item), pos);
        }
    }

    public final void submitItemForSfOmAndEVTForVideoWidget(View view, Item item, CustomAction customAction, List<? extends View> obstructionsViews) {
        LifeCycleModelListener lifeCycleOwnerListener;
        RkdvoZ lifeCycleOwner;
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Intrinsics.checkNotNullParameter(view, "view");
        if (item != null) {
            item.getParentType();
        }
        if (item != null) {
            item.isCacheResponse();
        }
        Objects.toString(customAction);
        if (item == null || customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(lifeCycleOwner)) == null) {
            return;
        }
        Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new C27221(item, view, customAction, obstructionsViews, null), 3, null);
    }

    public final void submitItemForSfOmSDK(View view, Item item, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(view, "view");
        submitItemForSfOmSDK(view, item, customAction, null);
    }

    public final void updateImageLoadedFlagInViewabilityTaskList(String adId, boolean isImageLoaded, String screenName) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        LogUtils.d("SFBaseViewHolder", "updateImageLoadedFlagInViewabilityTaskList " + adId + " || " + screenName);
        getAdsManager().updateImageLoadedFlagInViewabilityTaskList(adId, isImageLoaded, screenName);
    }

    public final void submitItemForSfOmSDK(View view, Item item, CustomAction customAction, List<? extends View> obstructionsViews) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (item != null) {
            item.getParentType();
        }
        if (item != null) {
            item.isCacheResponse();
        }
        Objects.toString(customAction);
        if (item != null && isValidOmDataPresent(item) && customAction != null) {
            submitAdsEntityForSfOmSDK(view, ExtensionUtils.INSTANCE.toAdsData(item), customAction, obstructionsViews);
        } else if (item != null) {
            INSTANCE.isValidOmDataPresent(item);
        }
    }

    public final boolean isValidOmDataPresent(AdsEntity adsEntity) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        int i10 = WhenMappings.$EnumSwitchMapping$0[adsEntity.getSfImpressionType().ordinal()];
        if (i10 == 1) {
            String htmlContent = adsEntity.getHtmlContent();
            return (htmlContent == null || StringsKt.isBlank(htmlContent)) ? false : true;
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        SfMetadata adMetadata = AdsEntityKt.getAdMetadata(adsEntity);
        return (adMetadata != null ? adMetadata.getVerificationResources() : null) != null;
    }
}
