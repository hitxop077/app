package net.one97.storefront.utils;

import android.content.Context;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.client.internal.ISFVerticalCacheDataManager;
import net.one97.storefront.client.internal.SFRecentVerticalCacheManager;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONArray;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/utils/SFCacheUtils;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCacheUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String SF_REMINDER = SFConstants.SF_REMINDER;
    private static final String TAG = "SFCacheUtils";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011J>\u0010\u000b\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0014\u0012\u0004\u0012\u00020\u00120\u0016H\u0087@¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0087@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u0012H\u0087@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010!\u001a\u00020\fJ\u000e\u0010\"\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u001eJ\b\u0010#\u001a\u00020\u0012H\u0007J$\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0&\u0012\u0004\u0012\u00020\f0%2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005J(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014J\u000e\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,J\u0016\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\fJ\u001c\u0010*\u001a\u00020\u00122\f\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u00142\u0006\u0010-\u001a\u00020\fJ\u000e\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0005J\u0016\u0010/\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\fJ\u001c\u0010/\u001a\u00020\u00122\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010-\u001a\u00020\fJ\u0010\u00103\u001a\u0004\u0018\u00010\u00012\u0006\u00100\u001a\u00020\u0005J\u0010\u00104\u001a\u0004\u0018\u0001052\u0006\u00100\u001a\u00020\u0005J\b\u00106\u001a\u00020\u0012H\u0007J$\u00106\u001a\u00020\u00122\u001c\b\u0002\u00107\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u000108j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`9J>\u0010:\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u0014\u0012\u0004\u0012\u00020\u00120\u0016H\u0087@¢\u0006\u0002\u0010\u0018J2\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010DJ\u000e\u0010E\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010F\u001a\u00020\u0012H\u0087@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006G"}, d2 = {"Lnet/one97/storefront/utils/SFCacheUtils$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "SF_REMINDER", "getSF_REMINDER", "()Ljava/lang/String;", "setSF_REMINDER", "(Ljava/lang/String;)V", p497q7.SFMiYa.PARAM_TYPE_UPDATE, "", "operation", "Lnet/one97/storefront/constant/SFCacheOperation;", "sfCacheItem", "Lnet/one97/storefront/modal/SFCacheItem;", "(Lnet/one97/storefront/constant/SFCacheOperation;Lnet/one97/storefront/modal/SFCacheItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sfCacheItems", "", "completionHandler", "Lkotlin/Function1;", "Lnet/one97/storefront/utils/SFCacheManager$SFCacheOperationResult;", "(Lnet/one97/storefront/constant/SFCacheOperation;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetch", "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.PAGE_ID, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCacheItemAvailable", "isRecentCacheItemAvailable", "isDbReadDone", "deleteExpiredItem", "closeDB", "fetchItemSync", "Lkotlin/Pair;", "Ljava/util/ArrayList;", "mergeCtAndCacheList", "ctList", "itemList", "updateVerticalData", "sfVerticalCacheData", "Lnet/one97/storefront/client/SFVerticalCacheData;", "fireEventFlux", "listOfSfVerticalCacheData", "removeVerticalData", "key", CJRConstants.KEY_KEYS, "listOfKeys", "getVerticalData", "getVerticalDataEnum", "Lnet/one97/storefront/client/SFCacheDataType;", "deleteAllVerticalCache", "excludedKeys", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "updateProgressItems", "sfRecentCacheItemList", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "Lnet/one97/storefront/client/internal/SFRecentVerticalCacheManager$SFRecentCacheOperationResult;", "updateProgressItemsFromH5", "context", "Landroid/content/Context;", "p0", "", "isRandomIsGenEnable", "(Landroid/content/Context;Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecentCacheExpiredItem", "deleteAllRecentCacheItems", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void deleteAllVerticalCache$default(Companion companion, HashSet hashSet, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                hashSet = null;
            }
            companion.deleteAllVerticalCache(hashSet);
        }

        public static /* synthetic */ Object fetch$default(Companion companion, String str, Continuation continuation, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return companion.fetch(str, continuation);
        }

        public static /* synthetic */ Pair fetchItemSync$default(Companion companion, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return companion.fetchItemSync(str);
        }

        public static /* synthetic */ Object updateProgressItemsFromH5$default(Companion companion, Context context, String str, int i10, boolean z10, Continuation continuation, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                z10 = false;
            }
            return companion.updateProgressItemsFromH5(context, str, i10, z10, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateProgressItemsFromH5$lambda$2(int i10, List results) {
            Intrinsics.checkNotNullParameter(results, "results");
            List list = results;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext() && !((SFRecentVerticalCacheManager.SFRecentCacheOperationResult) it2.next()).getSuccess()) {
                }
            }
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final void closeDB() {
            SFArtifact.getInstance().getSfCacheManager().closeDB();
        }

        @JvmStatic
        public final Object deleteAllItems(Continuation<? super Unit> continuation) {
            Object objDeleteAllItem = SFArtifact.getInstance().getSfCacheManager().deleteAllItem(continuation);
            return objDeleteAllItem == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteAllItem : Unit.INSTANCE;
        }

        @JvmStatic
        public final Object deleteAllRecentCacheItems(Continuation<? super Unit> continuation) {
            Object objDeleteAllSFRecentCacheItems = SFArtifact.getInstance().getSfRecentVerticalCacheManager().deleteAllSFRecentCacheItems(continuation);
            return objDeleteAllSFRecentCacheItems == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteAllSFRecentCacheItems : Unit.INSTANCE;
        }

        @Deprecated(message = "Some keys needs to be preserved until exp deleted, deleteAllVerticalCache(hashset) instead to exclude your keys")
        public final void deleteAllVerticalCache() {
            LevelUpUtils.INSTANCE.print("testing after clearing :::  deleteAllVerticalCache in cache utils");
            SFArtifact.getInstance().getSfVerticalCacheManager().deleteAllVerticalCache();
        }

        public final Object deleteExpiredItem(Continuation<? super Unit> continuation) {
            Object objDeleteExpiredItem = SFArtifact.getInstance().getSfCacheManager().deleteExpiredItem(continuation);
            return objDeleteExpiredItem == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteExpiredItem : Unit.INSTANCE;
        }

        public final Object deleteRecentCacheExpiredItem(Continuation<? super Unit> continuation) {
            Object objDeleteExpiredSFRecentCacheItems = SFArtifact.getInstance().getSfRecentVerticalCacheManager().deleteExpiredSFRecentCacheItems(continuation);
            return objDeleteExpiredSFRecentCacheItems == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteExpiredSFRecentCacheItems : Unit.INSTANCE;
        }

        @JvmStatic
        public final Object fetch(String str, Continuation<? super List<? extends Item>> continuation) {
            return SFArtifact.getInstance().getSfCacheManager().fetchItems(str, continuation);
        }

        public final Pair<ArrayList<Item>, Boolean> fetchItemSync(String pageId) {
            SFCacheManager sfCacheManager = SFArtifact.getInstance().getSfCacheManager();
            if (pageId == null) {
                pageId = "";
            }
            return sfCacheManager.fetchItemsSync(pageId);
        }

        public final String getSF_REMINDER() {
            return SFCacheUtils.SF_REMINDER;
        }

        public final Object getVerticalData(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return SFArtifact.getInstance().getSfVerticalCacheManager().getVerticalData(key);
        }

        public final SFCacheDataType getVerticalDataEnum(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return SFArtifact.getInstance().getSfVerticalCacheManager().getVerticalDataEnum(key);
        }

        public final boolean isCacheItemAvailable(String pageId) {
            return SFArtifact.getInstance().getSfCacheManager().isCacheItemAvailable$storefront_release(pageId);
        }

        public final boolean isDbReadDone() {
            return SFArtifact.getInstance().getSfCacheManager().getIsDbReadDone();
        }

        public final boolean isRecentCacheItemAvailable(String pageId) {
            return SFArtifact.getInstance().getSfRecentVerticalCacheManager().isCacheItemAvailable$storefront_release(pageId);
        }

        public final List<Item> mergeCtAndCacheList(List<? extends Item> ctList, List<? extends Item> itemList) {
            Intrinsics.checkNotNullParameter(ctList, "ctList");
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            return SFArtifact.getInstance().getSfCacheManager().mergeCtAndCacheList(ctList, itemList);
        }

        public final void removeVerticalData(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            removeVerticalData(key, false);
        }

        public final void setSF_REMINDER(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            SFCacheUtils.SF_REMINDER = str;
        }

        @JvmStatic
        public final Object update(SFCacheOperation sFCacheOperation, SFCacheItem sFCacheItem, Continuation<? super Boolean> continuation) {
            return SFArtifact.getInstance().getSfCacheManager().updateItems(sFCacheOperation, sFCacheItem, continuation);
        }

        @JvmStatic
        public final Object updateProgressItems(SFCacheOperation sFCacheOperation, List<SFRecentCacheItem> list, Function1<? super List<SFRecentVerticalCacheManager.SFRecentCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation) {
            Object objUpdateItems = SFArtifact.getInstance().getSfRecentVerticalCacheManager().updateItems(sFCacheOperation, list, function1, continuation);
            return objUpdateItems == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateItems : Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001e  */
        @JvmStatic
        public final Object updateProgressItemsFromH5(Context context, String str, final int i10, boolean z10, Continuation<? super Unit> continuation) {
            SFCacheUtils$Companion$updateProgressItemsFromH5$1 sFCacheUtils$Companion$updateProgressItemsFromH5$1;
            if (continuation instanceof SFCacheUtils$Companion$updateProgressItemsFromH5$1) {
                sFCacheUtils$Companion$updateProgressItemsFromH5$1 = (SFCacheUtils$Companion$updateProgressItemsFromH5$1) continuation;
                int i11 = sFCacheUtils$Companion$updateProgressItemsFromH5$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    sFCacheUtils$Companion$updateProgressItemsFromH5$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    sFCacheUtils$Companion$updateProgressItemsFromH5$1 = new SFCacheUtils$Companion$updateProgressItemsFromH5$1(this, continuation);
                }
            } else {
                sFCacheUtils$Companion$updateProgressItemsFromH5$1 = new SFCacheUtils$Companion$updateProgressItemsFromH5$1(this, continuation);
            }
            Object obj = sFCacheUtils$Companion$updateProgressItemsFromH5$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = sFCacheUtils$Companion$updateProgressItemsFromH5$1.label;
            int i13 = 1;
            try {
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONArray jSONArray = new JSONArray(str);
                    SFCacheOperation sFCacheOperation = SFCacheOperation.UPDATE;
                    if (i10 == 1) {
                        sFCacheOperation = SFCacheOperation.DELETE;
                    }
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray.length();
                    int i14 = 0;
                    while (i14 < length) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i14);
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SFRecentCacheItem sFRecentCacheItem = (SFRecentCacheItem) new Gson().fromJson(string, SFRecentCacheItem.class);
                        int i15 = jSONObject.has("eventPriority") ? jSONObject.getInt("eventPriority") : i13;
                        String strOptString = jSONObject.has(SFConstants.PAGE_ID) ? jSONObject.optString(SFConstants.PAGE_ID, null) : null;
                        sFRecentCacheItem.setUniqueId(sFRecentCacheItem.getItem().getUniqueId());
                        String uniqueId = sFRecentCacheItem.getUniqueId();
                        if (z10) {
                            uniqueId = String.valueOf(Random.INSTANCE.nextInt(100, 1000));
                        }
                        arrayList.add(new SFRecentCacheItem(sFRecentCacheItem.getItem(), uniqueId, i15, strOptString, null, 16, null));
                        i14++;
                        i13 = 1;
                    }
                    Companion companion = SFCacheUtils.INSTANCE;
                    Function1<? super List<SFRecentVerticalCacheManager.SFRecentCacheOperationResult>, Unit> function1 = new Function1() { // from class: net.one97.storefront.utils.VX4rr
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SFCacheUtils.Companion.updateProgressItemsFromH5$lambda$2(i10, (List) obj2);
                        }
                    };
                    sFCacheUtils$Companion$updateProgressItemsFromH5$1.label = 1;
                    if (companion.updateProgressItems(sFCacheOperation, arrayList, function1, sFCacheUtils$Companion$updateProgressItemsFromH5$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return Unit.INSTANCE;
        }

        public final void updateVerticalData(SFVerticalCacheData sfVerticalCacheData) {
            Intrinsics.checkNotNullParameter(sfVerticalCacheData, "sfVerticalCacheData");
            updateVerticalData(sfVerticalCacheData, false);
        }

        private Companion() {
        }

        public final void removeVerticalData(String keys, boolean fireEventFlux) {
            Intrinsics.checkNotNullParameter(keys, "keys");
            removeVerticalData(CollectionsKt.listOf(keys), fireEventFlux);
        }

        public final void updateVerticalData(SFVerticalCacheData sfVerticalCacheData, boolean fireEventFlux) {
            Intrinsics.checkNotNullParameter(sfVerticalCacheData, "sfVerticalCacheData");
            updateVerticalData(CollectionsKt.listOf(sfVerticalCacheData), fireEventFlux);
        }

        public final void deleteAllVerticalCache(HashSet<String> excludedKeys) {
            LevelUpUtils.INSTANCE.print("testing after clearing :::  deleteAllVerticalCache in cache utils");
            ISFVerticalCacheDataManager sfVerticalCacheManager = SFArtifact.getInstance().getSfVerticalCacheManager();
            if (excludedKeys == null) {
                excludedKeys = new HashSet<>();
            }
            sfVerticalCacheManager.deleteAllVerticalCache(excludedKeys);
        }

        public final void removeVerticalData(List<String> listOfKeys, boolean fireEventFlux) {
            Intrinsics.checkNotNullParameter(listOfKeys, "listOfKeys");
            SFArtifact.getInstance().getSfVerticalCacheManager().removeData(listOfKeys, Boolean.valueOf(fireEventFlux));
        }

        public final void updateVerticalData(List<SFVerticalCacheData> listOfSfVerticalCacheData, boolean fireEventFlux) {
            Intrinsics.checkNotNullParameter(listOfSfVerticalCacheData, "listOfSfVerticalCacheData");
            SFArtifact.getInstance().getSfVerticalCacheManager().updateVerticalData(listOfSfVerticalCacheData, Boolean.valueOf(fireEventFlux));
        }

        @JvmStatic
        public final Object update(SFCacheOperation sFCacheOperation, List<SFCacheItem> list, Function1<? super List<SFCacheManager.SFCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation) {
            LogUtils.d(SFCacheUtils.TAG, " inside sfcacheutils calling manager updateItems");
            for (SFCacheItem sFCacheItem : list) {
                Item item = sFCacheItem.getItem();
                String itemSubtitle = null;
                String str = item != null ? item.getmName() : null;
                Item item2 = sFCacheItem.getItem();
                if (item2 != null) {
                    itemSubtitle = item2.getItemSubtitle();
                }
                LogUtils.d(SFCacheUtils.TAG, " item in sfcacheutils updateItems name " + str + " subtitle " + itemSubtitle + " ");
            }
            Object objUpdateItems = SFArtifact.getInstance().getSfCacheManager().updateItems(sFCacheOperation, list, function1, continuation);
            return objUpdateItems == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateItems : Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void closeDB() {
        INSTANCE.closeDB();
    }

    @JvmStatic
    public static final Object deleteAllItems(Continuation<? super Unit> continuation) {
        return INSTANCE.deleteAllItems(continuation);
    }

    @JvmStatic
    public static final Object deleteAllRecentCacheItems(Continuation<? super Unit> continuation) {
        return INSTANCE.deleteAllRecentCacheItems(continuation);
    }

    @JvmStatic
    public static final Object fetch(String str, Continuation<? super List<? extends Item>> continuation) {
        return INSTANCE.fetch(str, continuation);
    }

    @JvmStatic
    public static final Object update(SFCacheOperation sFCacheOperation, List<SFCacheItem> list, Function1<? super List<SFCacheManager.SFCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation) {
        return INSTANCE.update(sFCacheOperation, list, function1, continuation);
    }

    @JvmStatic
    public static final Object updateProgressItems(SFCacheOperation sFCacheOperation, List<SFRecentCacheItem> list, Function1<? super List<SFRecentVerticalCacheManager.SFRecentCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation) {
        return INSTANCE.updateProgressItems(sFCacheOperation, list, function1, continuation);
    }

    @JvmStatic
    public static final Object updateProgressItemsFromH5(Context context, String str, int i10, boolean z10, Continuation<? super Unit> continuation) {
        return INSTANCE.updateProgressItemsFromH5(context, str, i10, z10, continuation);
    }

    @JvmStatic
    public static final Object update(SFCacheOperation sFCacheOperation, SFCacheItem sFCacheItem, Continuation<? super Boolean> continuation) {
        return INSTANCE.update(sFCacheOperation, sFCacheItem, continuation);
    }
}
