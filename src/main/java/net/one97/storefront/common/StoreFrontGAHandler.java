package net.one97.storefront.common;

import android.content.Context;
import android.os.AsyncTask;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IClientDataListener;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.Promotion;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.HapticFeedbackManager;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.RecoUtilsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0010H\u0016J\"\u0010 \u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010&\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0010H\u0016J\b\u0010+\u001a\u00020\"H\u0016J\"\u0010,\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\"H\u0016J\u0018\u0010.\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0010H\u0016J\u0018\u0010.\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*2\u0006\u0010/\u001a\u00020\u0010H\u0016J2\u00100\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u00102\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`4H\u0002J8\u00105\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00102\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`4H\u0002J\u0018\u00106\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*2\u0006\u00107\u001a\u00020\u0010H\u0016J\u001a\u00108\u001a\u0004\u0018\u00010\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u00107\u001a\u00020\u0010H\u0002J\u0018\u00109\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*2\u0006\u00107\u001a\u00020\u0010H\u0016J4\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u001e2\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>0=j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>`?H\u0016J4\u0010@\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u001e2\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>0=j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>`?H\u0016J\u0010\u0010A\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R7\u0010\u0005\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007 \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\t0\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR7\u0010\r\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007 \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\t0\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006C"}, d2 = {"Lnet/one97/storefront/common/StoreFrontGAHandler;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/listeners/IClientDataListener;", "<init>", "()V", "duplicateIdMap", "", "", "kotlin.jvm.PlatformType", "", "getDuplicateIdMap", "()Ljava/util/Set;", "Ljava/util/Set;", "itemCreatedIdMap", "getItemCreatedIdMap", "SMART_HEADER_ROW_ITEMS", "", "getSMART_HEADER_ROW_ITEMS", "()I", "DEFAULT_ROW_ITEMS", "getDEFAULT_ROW_ITEMS", "sfAdapterManager", "Lnet/one97/storefront/ads/SfAdsManager;", "getSfAdapterManager", "()Lnet/one97/storefront/ads/SfAdsManager;", "sfAdapterManager$delegate", "Lkotlin/Lazy;", "fireImpression", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "handleImpression", "isFallbackImpression", "", "getItemUniqueIdentifier", "getActualItems", "", "fireItemImpression", "parentPostion", "itemPosition", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "isClickEnable", "onItemClick", "isCustomGA", "fireImpressionItemCreated", WXOAuthModule.OPEN_URL_PARAM_KEY_WIDGET_POSITION, "handleImpressionItemCreated", "promotionList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/Promotion;", "Lkotlin/collections/ArrayList;", "fireItemCreatedImpression", "fireClickForCustomWidget", "itemIndex", "getItemForIndex", "fireImpressionForCustomWidget", "fireCustomImpression", "sfItem", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "fireCustomClickImpression", "getItemUniqueIdentifierForCustomPulse", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class StoreFrontGAHandler implements IGAHandlerListener, IClientDataListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<Executor> threadPoolExecutor$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.common.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AsyncTask.THREAD_POOL_EXECUTOR;
        }
    });
    private static final String TAG = StoreFrontGAHandler.class.getSimpleName();
    private final Set<String> duplicateIdMap = Collections.synchronizedSet(new HashSet());
    private final Set<String> itemCreatedIdMap = Collections.synchronizedSet(new HashSet());
    private final int SMART_HEADER_ROW_ITEMS = 3;
    private final int DEFAULT_ROW_ITEMS = 1;

    /* JADX INFO: renamed from: sfAdapterManager$delegate, reason: from kotlin metadata */
    private final Lazy sfAdapterManager = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.common.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SfAdsManager.INSTANCE;
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fR#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/common/StoreFrontGAHandler$Companion;", "", "<init>", "()V", "threadPoolExecutor", "Ljava/util/concurrent/Executor;", "kotlin.jvm.PlatformType", "getThreadPoolExecutor", "()Ljava/util/concurrent/Executor;", "threadPoolExecutor$delegate", "Lkotlin/Lazy;", RkpDetection.RKP_TAG, "", "Ljava/lang/String;", "log", "", "msg", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Executor getThreadPoolExecutor() {
            return (Executor) StoreFrontGAHandler.threadPoolExecutor$delegate.getValue();
        }

        public final void log(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.d(StoreFrontGAHandler.TAG, msg);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.common.StoreFrontGAHandler$fireCustomClickImpression$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.common.StoreFrontGAHandler$fireCustomClickImpression$1", f = "StoreFrontGAHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, Object> $map;
        final /* synthetic */ Item $sfItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Item item, HashMap<String, Object> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sfItem = item;
            this.$map = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$sfItem, this.$map, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Item item = this.$sfItem;
            Promotion promotionBuildPromotion = GaBuilder.buildPromotion(item, item.getPosition(), this.$sfItem.getParentBindPosition());
            Gson mGson = SFGsonUtils.INSTANCE.getMGson();
            Object objFromJson = mGson.fromJson(mGson.toJson(promotionBuildPromotion), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.common.StoreFrontGAHandler$fireCustomClickImpression$1$type$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            HashMap<String, Object> map = (HashMap) objFromJson;
            map.put(GAUtil.KEY_CMP_SRC, this.$sfItem.getCmpSrc());
            map.put("screenName", this.$sfItem.getScreenName());
            map.put("vertical_name", this.$sfItem.getVerticalName());
            map.putAll(this.$map);
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.common.StoreFrontGAHandler$fireCustomImpression$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.common.StoreFrontGAHandler$fireCustomImpression$1", f = "StoreFrontGAHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27531 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, Object> $map;
        final /* synthetic */ Item $sfItem;
        int label;
        final /* synthetic */ StoreFrontGAHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27531(Item item, HashMap<String, Object> map, StoreFrontGAHandler storeFrontGAHandler, Continuation<? super C27531> continuation) {
            super(2, continuation);
            this.$sfItem = item;
            this.$map = map;
            this.this$0 = storeFrontGAHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27531(this.$sfItem, this.$map, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Item item = this.$sfItem;
            Promotion promotionBuildPromotion = GaBuilder.buildPromotion(item, item.getPosition(), this.$sfItem.getParentBindPosition());
            Gson mGson = SFGsonUtils.INSTANCE.getMGson();
            Object objFromJson = mGson.fromJson(mGson.toJson(promotionBuildPromotion), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.common.StoreFrontGAHandler$fireCustomImpression$1$type$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            HashMap<String, Object> map = (HashMap) objFromJson;
            map.put(GAUtil.KEY_CMP_SRC, this.$sfItem.getCmpSrc());
            map.put("screenName", this.$sfItem.getScreenName());
            map.put("vertical_name", this.$sfItem.getVerticalName());
            map.putAll(this.$map);
            String itemUniqueIdentifierForCustomPulse = this.this$0.getItemUniqueIdentifierForCustomPulse(this.$sfItem);
            StoreFrontGAHandler.INSTANCE.log("itemUniqueIdentifier : " + itemUniqueIdentifierForCustomPulse);
            if (itemUniqueIdentifierForCustomPulse != null && itemUniqueIdentifierForCustomPulse.length() != 0 && !this.this$0.getDuplicateIdMap().contains(itemUniqueIdentifierForCustomPulse)) {
                this.this$0.getDuplicateIdMap().add(itemUniqueIdentifierForCustomPulse);
                SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27531) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void fireItemCreatedImpression(Item item, int parentPostion, int itemPosition, ArrayList<Promotion> promotionList) {
        Promotion promotionBuildPromotionForItemCreated = GaBuilder.buildPromotionForItemCreated(item, itemPosition, parentPostion);
        promotionBuildPromotionForItemCreated.setName(GaBuilder.getPromotionName(item));
        promotionList.add(promotionBuildPromotionForItemCreated);
    }

    private final void fireItemImpression(final Item item, int parentPostion, int itemPosition, boolean isFallbackImpression) {
        Promotion promotionBuildPromotion = GaBuilder.buildPromotion(item, itemPosition, parentPostion);
        promotionBuildPromotion.setName(GaBuilder.getPromotionName(item));
        IClientDataListener iClientDataListener = new IClientDataListener() { // from class: net.one97.storefront.common.StoreFrontGAHandler$fireItemImpression$clientGaData$1
            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                return item.getScreenName();
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                return item.getVerticalName();
            }
        };
        if (isFallbackImpression) {
            promotionBuildPromotion.setEventLabel4("fallback");
        }
        GaHandler gaHandler = GaHandler.getInstance();
        ArrayList arrayList = new ArrayList();
        arrayList.add(promotionBuildPromotion);
        gaHandler.submitImpressionList(arrayList, null, iClientDataListener, item.getCmpSrc());
        getSfAdapterManager().submitItemForAdImpressionPixel(item, itemPosition);
    }

    private final List<Item> getActualItems(Item item) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(item);
        return arrayList;
    }

    private final Item getItemForIndex(View view, int itemIndex) throws Exception {
        try {
            if (an89d.W7Cnq5.eszJ2B0a(view.getItems())) {
                throw new SFIntegrationException("No Items in Item Array!! Have you added items in view.items ? for viewID -> " + view.getId());
            }
            if (!view.isViewAlreadyExpanded()) {
                view.setItemData(view.isCacheResponse());
                view.setViewAlreadyExpanded(true);
            }
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            Item item = (Item) CollectionsKt.getOrNull(items, itemIndex);
            if (item != null) {
                item.setGaData(view.getGaData());
            }
            if (item != null) {
                item.setParentPosition(view.getGaData());
            }
            if (item != null) {
                return item;
            }
            throw new SFIntegrationException("There is no item available for index " + itemIndex + " in Item Array for viewID -> " + view.getId());
        } catch (Exception e10) {
            if (SFArtifact.isDebug()) {
                throw e10;
            }
            return null;
        }
    }

    private final String getItemUniqueIdentifier(Item item) {
        if (!ViewHolderFactory.isReminderFamilyType(item.getParentType()) && !ViewHolderFactory.TYPE_RECO_RECHARGE.equals(item.getParentType()) && !"smart-icon-scroll-ticker".equals(item.getParentType())) {
            return ExtensionUtils.INSTANCE.getUniqueIdentifier(item);
        }
        return item.getAdRequestId() + "_" + RecoUtilsKt.uniqueId(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getItemUniqueIdentifierForCustomPulse(Item item) {
        return "custom_" + getItemUniqueIdentifier(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleImpression(Item item, int position, boolean isFallbackImpression) {
        if (item != null) {
            if (item.isCacheResponse()) {
                HashMap<Object, Object> stateMap = item.getStateMap();
                if (!(stateMap != null ? Intrinsics.areEqual(stateMap.get(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION), Boolean.TRUE) : false)) {
                    INSTANCE.log("Item is Cache Response, so not firing Impression for item: " + StoreFrontGAHandlerKt.getItemDetails(item) + " at position: " + position);
                    return;
                }
            }
            List<Item> actualItems = getActualItems(item);
            int i10 = actualItems.size() > 1 ? this.SMART_HEADER_ROW_ITEMS : this.DEFAULT_ROW_ITEMS;
            int i11 = 0;
            for (Item item2 : actualItems) {
                int i12 = i11 + 1;
                String itemUniqueIdentifier = getItemUniqueIdentifier(item2);
                Companion companion = INSTANCE;
                companion.log("itemUniqueIdentifier : " + itemUniqueIdentifier);
                if ((itemUniqueIdentifier == null || itemUniqueIdentifier.length() == 0) || this.duplicateIdMap.contains(itemUniqueIdentifier) || item2.getAddedtoGA().booleanValue()) {
                    companion.log("Item is already fired Impression for item: " + StoreFrontGAHandlerKt.getItemDetails(item) + " at position: " + position);
                } else {
                    this.duplicateIdMap.add(itemUniqueIdentifier);
                    companion.log("duplicateIdMap : " + this.duplicateIdMap);
                    item2.setAddedtoGA(Boolean.TRUE);
                    fireItemImpression(item2, item.getParentBindPosition(), i10 != this.DEFAULT_ROW_ITEMS ? (i10 * position) + i11 : position, isFallbackImpression);
                }
                i11 = i12;
            }
        }
    }

    private final void handleImpressionItemCreated(Item item, int position, ArrayList<Promotion> promotionList) {
        if (item == null || item.isCacheResponse()) {
            return;
        }
        List<Item> actualItems = getActualItems(item);
        int i10 = actualItems.size() > 1 ? this.SMART_HEADER_ROW_ITEMS : this.DEFAULT_ROW_ITEMS;
        int i11 = 0;
        for (Item item2 : actualItems) {
            int i12 = i11 + 1;
            String itemUniqueIdentifier = getItemUniqueIdentifier(item2);
            if (itemUniqueIdentifier != null && itemUniqueIdentifier.length() != 0 && !this.itemCreatedIdMap.contains(itemUniqueIdentifier)) {
                this.itemCreatedIdMap.add(itemUniqueIdentifier);
                fireItemCreatedImpression(item2, item.getParentBindPosition(), i10 != this.DEFAULT_ROW_ITEMS ? (i10 * position) + i11 : position, promotionList);
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onItemClick$lambda$8(boolean z10, final Item item, int i10, StoreFrontGAHandler storeFrontGAHandler) {
        ISFCommunicationListener communicationListener;
        ISFCommunicationListener communicationListener2;
        SFArtifact sFArtifact = SFArtifact.getInstance();
        Context context = sFArtifact != null ? sFArtifact.getContext() : null;
        IClientDataListener iClientDataListener = new IClientDataListener() { // from class: net.one97.storefront.common.StoreFrontGAHandler$onItemClick$1$clientGaData$1
            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                Item item2 = item;
                if (item2 != null) {
                    return item2.getScreenName();
                }
                return null;
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                Item item2 = item;
                if (item2 != null) {
                    return item2.getVerticalName();
                }
                return null;
            }
        };
        if (z10) {
            if (StringsKt.equals$default(item != null ? item.getUrlType() : null, "embed", false, 2, null)) {
                if (item != null ? item.isMore() : false) {
                    SFArtifact sFArtifact2 = SFArtifact.getInstance();
                    if (sFArtifact2 == null || (communicationListener2 = sFArtifact2.getCommunicationListener()) == null) {
                        return;
                    }
                    communicationListener2.sendCustomGTMEventsWithExpData(context, item != null ? item.getParentType() : null, (item != null ? item.getmName() : null) + "_clicked", item != null ? item.getTag() : null, null, iClientDataListener.getScreenName(), iClientDataListener.getVerticalID(), (item != null ? item.getPageExp() : null) != null ? item.getPageExp().toString() : null, (item != null ? item.getViewExp() : null) != null ? item.getViewExp().toString() : null, (item != null ? item.getItemExp() : null) != null ? item.getItemExp().toString() : null);
                    return;
                }
            }
            SFArtifact sFArtifact3 = SFArtifact.getInstance();
            if (sFArtifact3 == null || (communicationListener = sFArtifact3.getCommunicationListener()) == null) {
                return;
            }
            communicationListener.sendCustomGTMEventsWithExpData(context, SFConstants.GTM_SHORTCUT_MENU, (item != null ? item.getmName() : null) + "_clicked", null, null, iClientDataListener.getScreenName(), iClientDataListener.getVerticalID(), (item != null ? item.getPageExp() : null) != null ? item.getPageExp().toString() : null, (item != null ? item.getViewExp() : null) != null ? item.getViewExp().toString() : null, (item != null ? item.getItemExp() : null) != null ? item.getItemExp().toString() : null);
            return;
        }
        if (item != null) {
            if (!item.isCacheResponse() || Intrinsics.areEqual(item.getStateMap().get(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION), Boolean.TRUE)) {
                Item itemResolveItemForPromotion = ProgrammaticIconAdsHelper.resolveItemForPromotion(item);
                GaHandler gaHandler = GaHandler.getInstance();
                if (gaHandler != null) {
                    gaHandler.firePromotionClickEvent(item, i10, iClientDataListener);
                }
                storeFrontGAHandler.handleImpression(itemResolveItemForPromotion, i10, true);
                storeFrontGAHandler.getSfAdapterManager().submitItemForAdClickPixel(itemResolveItemForPromotion, i10);
            } else {
                INSTANCE.log("Item is Cache Response, so not firing Click for item: " + StoreFrontGAHandlerKt.getItemDetails(item) + " at position: " + i10);
            }
        }
        if (item == null) {
            INSTANCE.log("Item is null, so not firing Click for item: " + StoreFrontGAHandlerKt.getItemDetails(item) + " at position: " + i10);
        }
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireClickForCustomWidget(View view, int itemIndex) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        super.fireClickForCustomWidget(view, itemIndex);
        Item itemForIndex = getItemForIndex(view, itemIndex);
        if (itemForIndex != null) {
            onItemClick(itemForIndex, itemIndex);
        }
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireCustomClickImpression(Item sfItem, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(sfItem, "sfItem");
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(sfItem, map, null), 3, null);
        } catch (Exception e10) {
            TimerUtils.INSTANCE.timerLogs$storefront_release("TimerPulse", "Exception == " + e10.getMessage());
        }
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireCustomImpression(Item sfItem, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(sfItem, "sfItem");
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C27531(sfItem, map, this, null), 3, null);
        } catch (Exception e10) {
            TimerUtils.INSTANCE.timerLogs$storefront_release("TimerPulse", "Exception == " + e10.getMessage());
        }
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(View view, int position) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpressionForCustomWidget(View view, int itemIndex) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        super.fireImpressionForCustomWidget(view, itemIndex);
        Item itemForIndex = getItemForIndex(view, itemIndex);
        if (itemForIndex != null) {
            fireImpression(itemForIndex, itemIndex);
        }
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpressionItemCreated(final Item item, int itemPosition) {
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList<Promotion> arrayList = new ArrayList<>();
        IClientDataListener iClientDataListener = new IClientDataListener() { // from class: net.one97.storefront.common.StoreFrontGAHandler$fireImpressionItemCreated$clientGaData$1
            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                return item.getScreenName();
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                return item.getVerticalName();
            }
        };
        handleImpressionItemCreated(item, itemPosition, arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        GaHandler.getInstance().submitImpressionList(arrayList, null, iClientDataListener, GAUtil.EVENT_PROMOTION_ITEM_CREATED, item.getCmpSrc());
    }

    public final int getDEFAULT_ROW_ITEMS() {
        return this.DEFAULT_ROW_ITEMS;
    }

    public final Set<String> getDuplicateIdMap() {
        return this.duplicateIdMap;
    }

    public final Set<String> getItemCreatedIdMap() {
        return this.itemCreatedIdMap;
    }

    public final int getSMART_HEADER_ROW_ITEMS() {
        return this.SMART_HEADER_ROW_ITEMS;
    }

    public final SfAdsManager getSfAdapterManager() {
        return (SfAdsManager) this.sfAdapterManager.getValue();
    }

    @Override // net.one97.storefront.listeners.IGAClickListener
    public boolean isClickEnable() {
        return true;
    }

    @Override // net.one97.storefront.listeners.IGAClickListener
    public void onItemClick(final Item item, final int position, final boolean isCustomGA) {
        Companion companion = INSTANCE;
        companion.log("Scheduling Click for item: " + StoreFrontGAHandlerKt.getItemDetails(item) + " at position: " + position);
        companion.getThreadPoolExecutor().execute(new Runnable() { // from class: net.one97.storefront.common.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                StoreFrontGAHandler.onItemClick$lambda$8(isCustomGA, item, position, this);
            }
        });
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(final Item item, final int position) {
        Companion companion = INSTANCE;
        companion.log("Scheduling Impression for item: " + StoreFrontGAHandlerKt.getItemDetails(item) + " at position: " + position);
        if (SFUtils.INSTANCE.isHighPriorityItem(item)) {
            HapticFeedbackManager.getInstance().vibrate(SFArtifact.getInstance().getContext());
        }
        companion.getThreadPoolExecutor().execute(new Runnable() { // from class: net.one97.storefront.common.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.handleImpression(item, position, false);
            }
        });
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpressionItemCreated(final View view, int widgetPosition) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> items = view.getItems();
        if (items != null) {
            ArrayList<Item> arrayList = new ArrayList();
            arrayList.addAll(items);
            ArrayList<Promotion> arrayList2 = new ArrayList<>();
            IClientDataListener iClientDataListener = new IClientDataListener() { // from class: net.one97.storefront.common.StoreFrontGAHandler$fireImpressionItemCreated$1$clientGaData$1
                @Override // net.one97.storefront.listeners.IClientDataListener
                public String getScreenName() {
                    return view.getGaKey();
                }

                @Override // net.one97.storefront.listeners.IClientDataListener
                public String getVerticalID() {
                    return view.getVerticalName();
                }
            };
            if (view.getGaData() == null) {
                HashMap map = new HashMap();
                map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(widgetPosition));
                view.setGaData(map);
            }
            int i10 = 0;
            for (Item item : arrayList) {
                int i11 = i10 + 1;
                if (item != null) {
                    item.setParentPosition(view.getGaData());
                    item.setGaData(view.getGaData());
                    item.setItemListSize(arrayList.size());
                    handleImpressionItemCreated(item, i10, arrayList2);
                }
                i10 = i11;
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            GaHandler.getInstance().submitImpressionList(arrayList2, null, iClientDataListener, GAUtil.EVENT_PROMOTION_ITEM_CREATED, null);
        }
    }
}
