package net.one97.storefront.utils;

import android.content.Context;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.test.AssertionsKt__AssertionsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.room.CTItem;
import net.one97.storefront.room.CTItemDao;
import net.one97.storefront.room.CacheItemCurdOperation;
import net.one97.storefront.room.CacheItemDao;
import net.one97.storefront.room.CacheItemDatabase;
import net.one97.storefront.threading.Task;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONArray;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 u2\u00020\u00012\u00020\u0002:\u0002uvB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\u00020)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b,\u0010-J/\u00100\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u000e0.j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u000e`/H\u0002¢\u0006\u0004\b0\u00101J?\u00104\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0005032\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020)H\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b7\u0010\u0004J\u0017\u0010:\u001a\u00020)2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020)¢\u0006\u0004\b?\u0010\u0004J \u0010@\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0004\b@\u0010-J1\u0010A\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n\u0012\u0004\u0012\u00020\u001f032\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bA\u0010BJ \u0010E\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020C2\u0006\u0010\u0011\u001a\u00020\u0006H\u0096@¢\u0006\u0004\bE\u0010FJ@\u0010E\u001a\u00020)2\u0006\u0010D\u001a\u00020C2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\u0010I\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u0005\u0012\u0004\u0012\u00020)0GH\u0096@¢\u0006\u0004\bE\u0010JJ\u0010\u0010K\u001a\u00020)H\u0086@¢\u0006\u0004\bK\u0010\u0019J\u0010\u0010L\u001a\u00020)H\u0096@¢\u0006\u0004\bL\u0010\u0019J\r\u0010M\u001a\u00020)¢\u0006\u0004\bM\u0010\u0004J\u0019\u0010P\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\bN\u0010OJ0\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010Q\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020R2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\bT\u0010UJ/\u0010X\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\bX\u0010YJ/\u0010\\\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\\\u0010YJ\u000f\u0010]\u001a\u00020\u001bH\u0016¢\u0006\u0004\b]\u0010^J\u0015\u0010`\u001a\u00020)2\u0006\u0010_\u001a\u00020\u001b¢\u0006\u0004\b`\u0010aJ\u0016\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u0005H\u0086@¢\u0006\u0004\bc\u0010\u0019J\u0018\u0010e\u001a\u00020)2\u0006\u0010d\u001a\u00020bH\u0086@¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020)H\u0086@¢\u0006\u0004\bg\u0010\u0019J\u001a\u0010h\u001a\u00020)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0004\bh\u0010iR\"\u0010j\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bj\u0010l\"\u0004\bm\u0010nR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020\t0o8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010q¨\u0006w"}, d2 = {"Lnet/one97/storefront/utils/SFCacheManager;", "Lnet/one97/storefront/utils/ISFCacheCrudOperations;", "Lcom/paytm/eventflux/sdk/JQAVH;", "<init>", "()V", "", "Lnet/one97/storefront/modal/SFCacheItem;", "sfCacheItemList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "getItemListFromSfCacheItemList", "(Ljava/util/List;)Ljava/util/ArrayList;", "items", "", "updateCacheItems", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sfCacheItem", "updateCacheItem", "(Lnet/one97/storefront/modal/SFCacheItem;)J", "sfCacheItems", "deleteCacheItems", "(Ljava/util/List;)J", "deleteCacheItem", "getItemList", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", SFConstants.PAGE_ID, "filterItemByPage", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "", "isValidItem", "(Lnet/one97/storefront/modal/SFCacheItem;)Z", "Lnet/one97/storefront/room/CacheItemDao;", "getCacheItemDao", "()Lnet/one97/storefront/room/CacheItemDao;", "LC6/AAnYcst;", "getCJRSecuredSharedPref", "()LC6/AAnYcst;", p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, "", "saveCacheItemMaxExpireDate", "(Ljava/lang/String;J)V", "updateMaxExpireDate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getCacheItemMaxExpireDate", "()Ljava/util/HashMap;", "mergeItemList", "Lkotlin/Pair;", "splitRemainders", "(Ljava/util/ArrayList;)Lkotlin/Pair;", "registerPublisher", "unRegisterPublisher", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "postEvent", "(Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "Lnet/one97/storefront/room/CTItemDao;", "getCTItemDao", "()Lnet/one97/storefront/room/CTItemDao;", "preFetchItems", "fetchItems", "fetchItemsSync", "(Ljava/lang/String;)Lkotlin/Pair;", "Lnet/one97/storefront/constant/SFCacheOperation;", "operation", "updateItems", "(Lnet/one97/storefront/constant/SFCacheOperation;Lnet/one97/storefront/modal/SFCacheItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lnet/one97/storefront/utils/SFCacheManager$SFCacheOperationResult;", "completionHandler", "(Lnet/one97/storefront/constant/SFCacheOperation;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteExpiredItem", "deleteAllItem", "closeDB", "isCacheItemAvailable$storefront_release", "(Ljava/lang/String;)Z", "isCacheItemAvailable", "verticalMethod", "Lnet/one97/storefront/modal/SFVerticalDataModel;", "verticalDataModel", "getMergedItemList", "(Ljava/lang/String;Lnet/one97/storefront/modal/SFVerticalDataModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ctItem", "cacheItem", "mergeCtAndCacheList", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "ctItems", "cacheItems", "deduplication", "getPublisherName", "()Ljava/lang/String;", "flowName", "fireCustomEventForDbFetching", "(Ljava/lang/String;)V", "Lnet/one97/storefront/room/CTItem;", "getCTItemList", TooltipItemAddressModel.TYPE_ITEM, "inserCTItemList", "(Lnet/one97/storefront/room/CTItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCTItems", "deleteCTItemForPageId", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDbReadDone", "Z", "()Z", "setDbReadDone", "(Z)V", "Ljava/util/Comparator;", "reccoItemComparatorCreationDate", "Ljava/util/Comparator;", "getReccoItemComparatorCreationDate", "()Ljava/util/Comparator;", "reccoItemComparatorDueDate", "Companion", "SFCacheOperationResult", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCacheManager implements ISFCacheCrudOperations, com.paytm.eventflux.sdk.JQAVH {
    private volatile boolean isDbReadDone;
    private final Comparator<Item> reccoItemComparatorCreationDate = new Comparator() { // from class: net.one97.storefront.utils.ZTkvew3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SFCacheManager.reccoItemComparatorCreationDate$lambda$18((Item) obj, (Item) obj2);
        }
    };
    private final Comparator<Item> reccoItemComparatorDueDate = new Comparator() { // from class: net.one97.storefront.utils.ZQB7k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SFCacheManager.reccoItemComparatorDueDate$lambda$19((Item) obj, (Item) obj2);
        }
    };

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static ArrayList<SFCacheItem> sfCacheDataList = new ArrayList<>();
    private static final String TAG = "SFCacheManager";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0013R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/utils/SFCacheManager$Companion;", "", "<init>", "()V", "sfCacheDataList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/SFCacheItem;", "Lkotlin/collections/ArrayList;", "getSfCacheDataList", "()Ljava/util/ArrayList;", "setSfCacheDataList", "(Ljava/util/ArrayList;)V", RkpDetection.RKP_TAG, "", "copyItemForView", "Lnet/one97/storefront/modal/sfcommon/Item;", "sfCacheItem", "deepCopyItem", TooltipItemAddressModel.TYPE_ITEM, "deepCopyItem$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Item copyItemForView(SFCacheItem sfCacheItem) {
            Intrinsics.checkNotNullParameter(sfCacheItem, "sfCacheItem");
            Item item = sfCacheItem.getItem();
            if (item == null || SFConstants.KIBANA_ID.equals(item.getmId())) {
                return null;
            }
            Item itemDeepCopyItem$storefront_release = deepCopyItem$storefront_release(item);
            Item item2 = itemDeepCopyItem$storefront_release == null ? item : itemDeepCopyItem$storefront_release;
            if (itemDeepCopyItem$storefront_release == null) {
                String unused = SFCacheManager.TAG;
                item.getmId();
            }
            item2.setAddedtoGA(Boolean.FALSE);
            HashMap<Object, Object> stateMap = item2.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.ORIGINAL_PAGE_ID, sfCacheItem.getPageId());
            return item2;
        }

        public final Item deepCopyItem$storefront_release(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                Item item2 = (Item) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(item, Item.class);
                if (item2 == null) {
                    return null;
                }
                Object obj = item.getStateMap().get(SFConstants.ORIGINAL_PAGE_ID);
                if (obj == null) {
                    return item2;
                }
                HashMap<Object, Object> stateMap = item2.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.ORIGINAL_PAGE_ID, obj);
                return item2;
            } catch (Throwable th2) {
                LogUtils.printStackTrace(th2);
                return null;
            }
        }

        public final ArrayList<SFCacheItem> getSfCacheDataList() {
            return SFCacheManager.sfCacheDataList;
        }

        public final void setSfCacheDataList(ArrayList<SFCacheItem> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            SFCacheManager.sfCacheDataList = arrayList;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/utils/SFCacheManager$SFCacheOperationResult;", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/SFCacheItem;", "success", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Ljava/lang/Error;", "Lkotlin/Error;", "<init>", "(Lnet/one97/storefront/modal/SFCacheItem;ZLjava/lang/Error;)V", "getItem", "()Lnet/one97/storefront/modal/SFCacheItem;", "getSuccess", "()Z", "getError", "()Ljava/lang/Error;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SFCacheOperationResult {
        public static final int $stable = 8;
        private final Error error;
        private final SFCacheItem item;
        private final boolean success;

        public SFCacheOperationResult(SFCacheItem item, boolean z10, Error error) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            this.success = z10;
            this.error = error;
        }

        public static /* synthetic */ SFCacheOperationResult copy$default(SFCacheOperationResult sFCacheOperationResult, SFCacheItem sFCacheItem, boolean z10, Error error, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                sFCacheItem = sFCacheOperationResult.item;
            }
            if ((i10 & 2) != 0) {
                z10 = sFCacheOperationResult.success;
            }
            if ((i10 & 4) != 0) {
                error = sFCacheOperationResult.error;
            }
            return sFCacheOperationResult.copy(sFCacheItem, z10, error);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SFCacheItem getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        public final SFCacheOperationResult copy(SFCacheItem item, boolean success, Error error) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new SFCacheOperationResult(item, success, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SFCacheOperationResult)) {
                return false;
            }
            SFCacheOperationResult sFCacheOperationResult = (SFCacheOperationResult) other;
            return Intrinsics.areEqual(this.item, sFCacheOperationResult.item) && this.success == sFCacheOperationResult.success && Intrinsics.areEqual(this.error, sFCacheOperationResult.error);
        }

        public final Error getError() {
            return this.error;
        }

        public final SFCacheItem getItem() {
            return this.item;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            int iHashCode = ((this.item.hashCode() * 31) + Boolean.hashCode(this.success)) * 31;
            Error error = this.error;
            return iHashCode + (error == null ? 0 : error.hashCode());
        }

        public String toString() {
            return "SFCacheOperationResult(item=" + this.item + ", success=" + this.success + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SFCacheOperation.values().length];
            try {
                iArr[SFCacheOperation.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SFCacheOperation.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$deleteAllItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$deleteAllItem$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LevelUpUtils.INSTANCE.print("deleteAllItem() called");
            AssertionsKt__AssertionsKt.assertNotNull$default(new SFCacheUtils(), null, 2, null);
            SFCacheManager.INSTANCE.getSfCacheDataList().clear();
            SFCacheManager.this.getCJRSecuredSharedPref().wtGiK9b(SFConstants.SF_CACHE_ITEM_MAX_EXPIRE_DATE, null, false);
            SFCacheManager.this.getCacheItemDao().deleteAllItem();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$deleteCTItemForPageId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$deleteCTItemForPageId$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27682 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $pageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27682(Long l10, Continuation<? super C27682> continuation) {
            super(2, continuation);
            this.$pageId = l10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27682(this.$pageId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFCacheManager.this.getCTItemDao().deleteItemForPageId(this.$pageId);
            } catch (Exception e10) {
                LogUtils.d("SFCacheManager", "deleteCTItemForPageId() Exception " + e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27682) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$deleteCTItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$deleteCTItems$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27692 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C27692(Continuation<? super C27692> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27692(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFCacheManager.this.getCTItemDao().deleteAllItem();
            } catch (Exception e10) {
                LogUtils.d("SFCacheManager", "deleteCTItems() Exception " + e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27692) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$deleteExpiredItem$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$deleteExpiredItem$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27702 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C27702(Continuation<? super C27702> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27702(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CacheItemCurdOperation.DefaultImpls.deleteExpiredItem$default(SFCacheManager.this.getCacheItemDao(), 0L, 1, null);
            String unused = SFCacheManager.TAG;
            System.currentTimeMillis();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27702) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$fetchItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/ArrayList;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$fetchItems$2", f = "SFCacheManager.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27712 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super ArrayList<Item>>, Object> {
        final /* synthetic */ String $pageId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27712(String str, Continuation<? super C27712> continuation) {
            super(2, continuation);
            this.$pageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27712(this.$pageId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<SFCacheItem> arrayList;
            Companion companion;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Companion companion2 = SFCacheManager.INSTANCE;
                ArrayList<SFCacheItem> sfCacheDataList = companion2.getSfCacheDataList();
                if (sfCacheDataList == null || sfCacheDataList.isEmpty()) {
                    ArrayList<SFCacheItem> sfCacheDataList2 = companion2.getSfCacheDataList();
                    SFCacheManager sFCacheManager = SFCacheManager.this;
                    this.L$0 = sfCacheDataList2;
                    this.label = 1;
                    Object itemList = sFCacheManager.getItemList(this);
                    if (itemList == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    arrayList = sfCacheDataList2;
                    obj = itemList;
                }
                String unused = SFCacheManager.TAG;
                companion = SFCacheManager.INSTANCE;
                companion.getSfCacheDataList().size();
                str = this.$pageId;
                if (str != null || str.length() == 0) {
                    return SFCacheManager.this.getItemListFromSfCacheItemList(companion.getSfCacheDataList());
                }
                SFCacheManager sFCacheManager2 = SFCacheManager.this;
                return sFCacheManager2.getItemListFromSfCacheItemList(sFCacheManager2.filterItemByPage(companion.getSfCacheDataList(), this.$pageId));
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (ArrayList) this.L$0;
            ResultKt.throwOnFailure(obj);
            arrayList.addAll((Collection) obj);
            String unused2 = SFCacheManager.TAG;
            companion = SFCacheManager.INSTANCE;
            companion.getSfCacheDataList().size();
            str = this.$pageId;
            if (str != null) {
            }
            return SFCacheManager.this.getItemListFromSfCacheItemList(companion.getSfCacheDataList());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super ArrayList<Item>> continuation) {
            return ((C27712) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$getCTItemList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lnet/one97/storefront/room/CTItem;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$getCTItemList$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27722 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super List<? extends CTItem>>, Object> {
        int label;

        public C27722(Continuation<? super C27722> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27722(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<? extends CTItem>> continuation) {
            return invoke2(qLaNltKD, (Continuation<? super List<CTItem>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SFCacheManager.this.getCTItemDao().getAllCTItems();
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<CTItem>> continuation) {
            return ((C27722) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$getItemList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lnet/one97/storefront/modal/SFCacheItem;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$getItemList$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27732 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super List<? extends SFCacheItem>>, Object> {
        int label;

        public C27732(Continuation<? super C27732> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27732(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<? extends SFCacheItem>> continuation) {
            return invoke2(qLaNltKD, (Continuation<? super List<SFCacheItem>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CacheItemCurdOperation.DefaultImpls.getAllCacheItem$default(SFCacheManager.this.getCacheItemDao(), 0L, 1, null);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<SFCacheItem>> continuation) {
            return ((C27732) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$getMergedItemList$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager", f = "SFCacheManager.kt", i = {0}, l = {533}, m = "getMergedItemList", n = {"mergeItemList"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFCacheManager.this.getMergedItemList(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$inserCTItemList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$inserCTItemList$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27742 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ CTItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27742(CTItem cTItem, Continuation<? super C27742> continuation) {
            super(2, continuation);
            this.$item = cTItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFCacheManager.this.new C27742(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFCacheManager.this.getCTItemDao().insertRecent(this.$item);
            } catch (Exception e10) {
                LogUtils.d("SFCacheManager", "insertCTItemList() Exception " + e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27742) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$updateCacheItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$updateCacheItems$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27752 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super List<? extends Long>>, Object> {
        final /* synthetic */ List<SFCacheItem> $items;
        int label;
        final /* synthetic */ SFCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27752(List<SFCacheItem> list, SFCacheManager sFCacheManager, Continuation<? super C27752> continuation) {
            super(2, continuation);
            this.$items = list;
            this.this$0 = sFCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27752(this.$items, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<? extends Long>> continuation) {
            return invoke2(qLaNltKD, (Continuation<? super List<Long>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<SFCacheItem> list = this.$items;
            SFCacheManager sFCacheManager = this.this$0;
            ArrayList<SFCacheItem> arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (sFCacheManager.isValidItem((SFCacheItem) obj2)) {
                    arrayList.add(obj2);
                }
            }
            List<Long> listInsertItems = this.this$0.getCacheItemDao().insertItems(arrayList);
            for (SFCacheItem sFCacheItem : arrayList) {
                ListIterator<SFCacheItem> listIterator = SFCacheManager.INSTANCE.getSfCacheDataList().listIterator();
                Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
                while (true) {
                    if (!listIterator.hasNext()) {
                        SFCacheManager.INSTANCE.getSfCacheDataList().add(sFCacheItem);
                        break;
                    }
                    int iNextIndex = listIterator.nextIndex();
                    SFCacheItem next = listIterator.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (Intrinsics.areEqual(next.getUniqueId(), sFCacheItem.getUniqueId())) {
                        Companion companion = SFCacheManager.INSTANCE;
                        companion.getSfCacheDataList().remove(iNextIndex);
                        companion.getSfCacheDataList().add(sFCacheItem);
                        break;
                    }
                }
            }
            return listInsertItems;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<Long>> continuation) {
            return ((C27752) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$updateItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$updateItems$2", f = "SFCacheManager.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27762 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Boolean>, Object> {
        final /* synthetic */ SFCacheOperation $operation;
        final /* synthetic */ SFCacheItem $sfCacheItem;
        int label;
        final /* synthetic */ SFCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27762(SFCacheItem sFCacheItem, SFCacheOperation sFCacheOperation, SFCacheManager sFCacheManager, Continuation<? super C27762> continuation) {
            super(2, continuation);
            this.$sfCacheItem = sFCacheItem;
            this.$operation = sFCacheOperation;
            this.this$0 = sFCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27762(this.$sfCacheItem, this.$operation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jDeleteCacheItem;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String unused = SFCacheManager.TAG;
                SFCacheItem sFCacheItem = this.$sfCacheItem;
                SFCacheOperation sFCacheOperation = this.$operation;
                Objects.toString(sFCacheItem);
                Objects.toString(sFCacheOperation);
                if (this.$sfCacheItem.getEventPriority() == 1) {
                    try {
                        SFPaytmTrace.INSTANCE.startHighPriorityItemTrace(this.$operation.getValue());
                    } catch (Exception e10) {
                        LogUtils.printStackTrace(e10);
                    }
                }
                int value = this.$operation.getValue();
                if (value == SFConstants.UPDATE_CACHE_ITEM) {
                    jDeleteCacheItem = this.this$0.updateCacheItem(this.$sfCacheItem);
                } else {
                    jDeleteCacheItem = value == SFConstants.DELETE_CACHE_ITEM ? this.this$0.deleteCacheItem(this.$sfCacheItem) : 0L;
                }
                if (0 >= jDeleteCacheItem) {
                    String unused2 = SFCacheManager.TAG;
                    return Boxing.boxBoolean(false);
                }
                SFCacheManager sFCacheManager = this.this$0;
                String pageId = this.$sfCacheItem.getPageId();
                this.label = 1;
                if (sFCacheManager.updateMaxExpireDate(pageId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List listListOf = CollectionsKt.listOf(this.$sfCacheItem.getUniqueId());
            if (this.$sfCacheItem.getEventPriority() == 1) {
                this.this$0.postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, this.$sfCacheItem.getPageId(), null, null, SFConstants.SF_REFRESH_LOCAL, new HighOperationClassModelV2(this.$operation.getValue(), listListOf).toJson(), 12, null));
            }
            String unused3 = SFCacheManager.TAG;
            return Boxing.boxBoolean(true);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27762) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$updateItems$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager", f = "SFCacheManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {211, 232}, m = "updateItems", n = {"this", "operation", "items", "completionHandler", "this", "operation", "completionHandler", "results", SFConstants.PAGE_ID}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFCacheManager.this.updateItems(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFCacheManager$updateMaxExpireDate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFCacheManager$updateMaxExpireDate$2", f = "SFCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27772 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $pageId;
        int label;
        final /* synthetic */ SFCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27772(String str, SFCacheManager sFCacheManager, Continuation<? super C27772> continuation) {
            super(2, continuation);
            this.$pageId = str;
            this.this$0 = sFCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27772(this.$pageId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$pageId;
            List<SFCacheItem> maxExpireDateNull = (str == null || str.length() == 0) ? this.this$0.getCacheItemDao().getMaxExpireDateNull() : this.this$0.getCacheItemDao().getMaxExpireDate(this.$pageId);
            maxExpireDateNull.size();
            if (maxExpireDateNull.size() != 1 || maxExpireDateNull.get(0).getExpiryDate().compareTo((Date) new java.sql.Date(TimeUtils.currentMillisec())) <= 0) {
                this.this$0.saveCacheItemMaxExpireDate(this.$pageId, 0L);
            } else {
                this.this$0.saveCacheItemMaxExpireDate(this.$pageId, maxExpireDateNull.get(0).getExpiryDate().getTime());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27772) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @JvmStatic
    public static final Item copyItemForView(SFCacheItem sFCacheItem) {
        return INSTANCE.copyItemForView(sFCacheItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long deleteCacheItem(SFCacheItem sfCacheItem) {
        if (sfCacheItem.getUniqueId().length() <= 0) {
            return 0L;
        }
        getCacheItemDao().deleteByUniqueId(sfCacheItem.getUniqueId());
        SFCacheItem cacheItemByUniqueId = getCacheItemDao().getCacheItemByUniqueId(sfCacheItem.getUniqueId());
        ArrayList<SFCacheItem> arrayList = new ArrayList<>();
        Iterator<SFCacheItem> it2 = sfCacheDataList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            SFCacheItem next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            SFCacheItem sFCacheItem = next;
            if (!Intrinsics.areEqual(sFCacheItem.getUniqueId(), sfCacheItem.getUniqueId())) {
                arrayList.add(sFCacheItem);
            }
        }
        sfCacheDataList = arrayList;
        return cacheItemByUniqueId != null ? 0L : 1L;
    }

    private final long deleteCacheItems(List<SFCacheItem> sfCacheItems) {
        List<SFCacheItem> list = sfCacheItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((SFCacheItem) it2.next()).getUniqueId());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        LogUtils.d(TAG, "items size before deletion " + sfCacheDataList.size());
        if (arrayList2.isEmpty()) {
            return 0L;
        }
        int iDeleteByItemsByUniqueIds = getCacheItemDao().deleteByItemsByUniqueIds(arrayList2);
        Set set = CollectionsKt.toSet(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = new ArrayList(sfCacheDataList).iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            SFCacheItem sFCacheItem = (SFCacheItem) it3.next();
            if (!set.contains(sFCacheItem.getUniqueId())) {
                arrayList3.add(sFCacheItem);
            }
        }
        LogUtils.d(TAG, "items size after deletion " + sfCacheDataList.size());
        sfCacheDataList.size();
        return iDeleteByItemsByUniqueIds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchItemsSync$lambda$1(SFCacheManager sFCacheManager) throws InterruptedException {
        Thread.sleep(2000L);
        sFCacheManager.fireCustomEventForDbFetching(SFConstants.DB_PRE_MISSED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SFCacheItem> filterItemByPage(List<SFCacheItem> list, String pageId) {
        String pageId2;
        ArrayList arrayList = new ArrayList();
        for (SFCacheItem sFCacheItem : list) {
            if (sFCacheItem != null && ((pageId2 = sFCacheItem.getPageId()) == null || pageId2.length() == 0 || Intrinsics.areEqual(sFCacheItem.getPageId(), pageId))) {
                arrayList.add(sFCacheItem);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C6.AAnYcst getCJRSecuredSharedPref() {
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return mY3jR.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CTItemDao getCTItemDao() {
        CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return companion.getInstance(context).ctItemDao();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CacheItemDao getCacheItemDao() {
        CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return companion.getInstance(context).cacheItemDao();
    }

    private final HashMap<String, Long> getCacheItemMaxExpireDate() {
        String strBsO5Vo = getCJRSecuredSharedPref().bsO5Vo(SFConstants.SF_CACHE_ITEM_MAX_EXPIRE_DATE, "", false);
        if (strBsO5Vo == null || strBsO5Vo.length() == 0) {
            return new HashMap<>();
        }
        Object objFromJson = new Gson().fromJson(strBsO5Vo, new TypeToken<HashMap<String, Long>>() { // from class: net.one97.storefront.utils.SFCacheManager$getCacheItemMaxExpireDate$type$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HashMap) objFromJson;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getItemList(Continuation<? super List<SFCacheItem>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27732(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<Item> getItemListFromSfCacheItemList(List<SFCacheItem> sfCacheItemList) {
        ArrayList<Item> arrayList = new ArrayList<>();
        Iterator<SFCacheItem> it2 = sfCacheItemList.iterator();
        while (it2.hasNext()) {
            Item itemCopyItemForView = INSTANCE.copyItemForView(it2.next());
            if (itemCopyItemForView != null) {
                arrayList.add(itemCopyItemForView);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidItem(SFCacheItem sfCacheItem) {
        String str;
        String itemType;
        return (sfCacheItem.getItem() == null || (str = sfCacheItem.getItem().getmId()) == null || str.length() == 0 || (itemType = sfCacheItem.getItem().getItemType()) == null || StringsKt.isBlank(itemType) || sfCacheItem.getUniqueId().length() <= 0 || sfCacheItem.getDueDate() == null || sfCacheItem.getExpiryDate().compareTo((Date) new java.sql.Date(TimeUtils.currentMillisec())) <= 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mergeCtAndCacheList$lambda$14(SFCacheManager sFCacheManager) throws InterruptedException {
        Thread.sleep(2000L);
        sFCacheManager.fireCustomEventForDbFetching(SFConstants.MERGE_ITEM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postEvent(SFEventModel sfEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, EventType.STOREFRONT_EVENT, sfEventModel);
        unRegisterPublisher();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preFetchItems$lambda$0(SFCacheManager sFCacheManager) {
        try {
            sfCacheDataList.clear();
            sfCacheDataList.addAll(CacheItemCurdOperation.DefaultImpls.getAllCacheItem$default(sFCacheManager.getCacheItemDao(), 0L, 1, null));
            sFCacheManager.isDbReadDone = true;
            sfCacheDataList.size();
            Thread.sleep(2000L);
            sFCacheManager.fireCustomEventForDbFetching(SFConstants.DB_PRE_FETCH_ITEM);
        } catch (SQLiteCantOpenDatabaseException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.toString();
        } catch (Exception e11) {
            e11.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int reccoItemComparatorCreationDate$lambda$18(Item item, Item item2) {
        long milliSecondFromDate = TimeUtils.getMilliSecondFromDate(item.getmCreationDate());
        long milliSecondFromDate2 = TimeUtils.getMilliSecondFromDate(item2.getmCreationDate());
        if (milliSecondFromDate == milliSecondFromDate2) {
            return 0;
        }
        return milliSecondFromDate < milliSecondFromDate2 ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int reccoItemComparatorDueDate$lambda$19(Item item, Item item2) {
        long futureTimeAfter10Years = TimeUtils.getFutureTimeAfter10Years();
        long milliSecondFromDate = item.getmDueDate() != null ? TimeUtils.getMilliSecondFromDate(item.getmDueDate()) : futureTimeAfter10Years;
        if (item2.getmDueDate() != null) {
            futureTimeAfter10Years = TimeUtils.getMilliSecondFromDate(item2.getmDueDate());
        }
        if (milliSecondFromDate != futureTimeAfter10Years) {
            return milliSecondFromDate < futureTimeAfter10Years ? -1 : 1;
        }
        if (Intrinsics.areEqual(item.getmReason(), SFConstants.CACHE_REMINDER_REASON) && Intrinsics.areEqual(item2.getmReason(), SFConstants.CACHE_REMINDER_REASON)) {
            return 0;
        }
        return Intrinsics.areEqual(item.getmReason(), SFConstants.CACHE_REMINDER_REASON) ? -1 : 1;
    }

    private final void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, CollectionsKt.listOf(EventType.STOREFRONT_EVENT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveCacheItemMaxExpireDate(String pageId, long expiryDate) {
        HashMap<String, Long> cacheItemMaxExpireDate = getCacheItemMaxExpireDate();
        if (pageId == null || pageId.length() == 0) {
            cacheItemMaxExpireDate.put("", Long.valueOf(expiryDate));
        } else {
            cacheItemMaxExpireDate.put(pageId, Long.valueOf(expiryDate));
        }
        getCJRSecuredSharedPref().wtGiK9b(SFConstants.SF_CACHE_ITEM_MAX_EXPIRE_DATE, new JSONObject(new Gson().toJson(cacheItemMaxExpireDate)).toString(), false);
    }

    private final Pair<List<Item>, List<Item>> splitRemainders(ArrayList<Item> mergeItemList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Item> it2 = mergeItemList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Item next = it2.next();
            if (StringsKt.equals(SFConstants.RECCO_TYPE, next.getItemType(), true) || StringsKt.equals("otp_recco", next.getItemType(), true)) {
                if (next.getmCreationDate() != null) {
                    arrayList.add(next);
                } else {
                    arrayList2.add(next);
                }
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    private final void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long updateCacheItem(SFCacheItem sfCacheItem) {
        if (!isValidItem(sfCacheItem)) {
            return 0L;
        }
        sfCacheDataList.size();
        long jInsertItem = getCacheItemDao().insertItem(sfCacheItem);
        ListIterator<SFCacheItem> listIterator = sfCacheDataList.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            SFCacheItem next = listIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(next.getUniqueId(), sfCacheItem.getUniqueId())) {
                sfCacheDataList.remove(iNextIndex);
                sfCacheDataList.add(sfCacheItem);
                sfCacheDataList.size();
                return jInsertItem;
            }
        }
        sfCacheDataList.add(sfCacheItem);
        sfCacheDataList.size();
        return jInsertItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateCacheItems(List<SFCacheItem> list, Continuation<? super List<Long>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27752(list, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMaxExpireDate(String str, Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27772(str, this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void closeDB() {
        CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.getInstance(context).closeDB();
    }

    public final List<Item> deduplication(List<? extends Item> ctItems, List<? extends Item> cacheItems) {
        Intrinsics.checkNotNullParameter(ctItems, "ctItems");
        Intrinsics.checkNotNullParameter(cacheItems, "cacheItems");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : ctItems) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Item item = (Item) obj;
            String uniqueId = item.getUniqueId();
            if (uniqueId == null || StringsKt.isBlank(uniqueId)) {
                arrayList.add(item);
            } else {
                map.put(item.getUniqueId(), item);
            }
            i10 = i11;
        }
        for (Item item2 : cacheItems) {
            map.put(item2.getUniqueId(), item2);
        }
        List list = MapsKt.toList(map);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add((Item) ((Pair) it2.next()).getSecond());
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @Override // net.one97.storefront.utils.ISFCacheCrudOperations
    public Object deleteAllItem(Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new AnonymousClass2(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object deleteCTItemForPageId(Long l10, Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27682(l10, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object deleteCTItems(Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27692(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object deleteExpiredItem(Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27702(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // net.one97.storefront.utils.ISFCacheCrudOperations
    public Object fetchItems(String str, Continuation<? super List<? extends Item>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27712(str, null), continuation);
    }

    public final Pair<ArrayList<Item>, Boolean> fetchItemsSync(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        if (this.isDbReadDone) {
            sfCacheDataList.size();
            return new Pair<>(getItemListFromSfCacheItemList(filterItemByPage(sfCacheDataList, pageId)), Boolean.valueOf(this.isDbReadDone));
        }
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.ECK8f
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                SFCacheManager.fetchItemsSync$lambda$1(this.njNibPNp);
            }
        });
        return new Pair<>(new ArrayList(), Boolean.valueOf(this.isDbReadDone));
    }

    public final void fireCustomEventForDbFetching(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        HashMap<String, Object> map = new HashMap<>();
        map.put("vertical_name", "/");
        map.put("event_category", SFConstants.STOREFRONT_CACHE_MANAGER);
        map.put("event_action", "storefront_cache_manager_" + flowName);
        map.put("event_label", Boolean.valueOf(SFArtifact.getInstance().getCommunicationListener().isDebug()));
        map.put("screenName", flowName);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final Object getCTItemList(Continuation<? super List<CTItem>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27722(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMergedItemList(String str, SFVerticalDataModel sFVerticalDataModel, String str2, Continuation<? super List<? extends Item>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM429constructorimpl;
        ArrayList arrayList;
        ArrayList arrayList2;
        List<? extends Item> list;
        SFCacheManager sFCacheManager;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList3 = new ArrayList();
            if (!Intrinsics.areEqual(str, SFCacheUtils.INSTANCE.getSF_REMINDER()) || !StringsKt.equals("array", sFVerticalDataModel.getDataType(), true)) {
                return arrayList3;
            }
            JSONArray jSONArray = (JSONArray) sFVerticalDataModel.getVerticalData();
            ArrayList arrayList4 = new ArrayList();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Boxing.boxBoolean(arrayList4.addAll((Collection) new Gson().fromJson(String.valueOf(jSONArray), new TypeToken<List<? extends Item>>() { // from class: net.one97.storefront.utils.SFCacheManager$getMergedItemList$2$1
                }.getType()))));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            anonymousClass1.L$0 = arrayList3;
            anonymousClass1.L$1 = arrayList3;
            anonymousClass1.L$2 = this;
            anonymousClass1.L$3 = arrayList4;
            anonymousClass1.label = 1;
            Object objFetchItems = fetchItems(str2, anonymousClass1);
            if (objFetchItems == coroutine_suspended) {
                return coroutine_suspended;
            }
            arrayList = arrayList3;
            arrayList2 = arrayList;
            obj = objFetchItems;
            list = arrayList4;
            sFCacheManager = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$3;
            sFCacheManager = (SFCacheManager) anonymousClass1.L$2;
            arrayList = (ArrayList) anonymousClass1.L$1;
            arrayList2 = (ArrayList) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        arrayList.addAll(sFCacheManager.mergeCtAndCacheList(list, (List) obj));
        return arrayList2;
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.STOREFRONT_CACHE_MANAGER;
    }

    public final Comparator<Item> getReccoItemComparatorCreationDate() {
        return this.reccoItemComparatorCreationDate;
    }

    public final Object inserCTItemList(CTItem cTItem, Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27742(cTItem, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean isCacheItemAvailable$storefront_release(String pageId) {
        try {
            HashMap<String, Long> cacheItemMaxExpireDate = getCacheItemMaxExpireDate();
            Long l10 = cacheItemMaxExpireDate.get(pageId);
            Long l11 = cacheItemMaxExpireDate.get("");
            cacheItemMaxExpireDate.toString();
            if (l10 != null && l10.longValue() > TimeUtils.currentMillisec()) {
                return true;
            }
            return l11 != null && l11.longValue() > TimeUtils.currentMillisec();
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: isDbReadDone, reason: from getter */
    public final boolean getIsDbReadDone() {
        return this.isDbReadDone;
    }

    public final List<Item> mergeCtAndCacheList(List<? extends Item> ctItem, List<? extends Item> cacheItem) {
        Intrinsics.checkNotNullParameter(ctItem, "ctItem");
        Intrinsics.checkNotNullParameter(cacheItem, "cacheItem");
        Task.runOnComputation(new Runnable() { // from class: net.one97.storefront.utils.FsJiNjAN
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                SFCacheManager.mergeCtAndCacheList$lambda$14(this.njNibPNp);
            }
        });
        ArrayList<Item> arrayList = new ArrayList<>();
        arrayList.addAll(deduplication(ctItem, cacheItem));
        Pair<List<Item>, List<Item>> pairSplitRemainders = splitRemainders(arrayList);
        arrayList.clear();
        arrayList.addAll(CollectionsKt.sortedWith(pairSplitRemainders.getFirst(), this.reccoItemComparatorCreationDate));
        arrayList.addAll(CollectionsKt.sortedWith(pairSplitRemainders.getSecond(), this.reccoItemComparatorDueDate));
        return arrayList;
    }

    public final void preFetchItems() {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.Kuh1mAB7
            @Override // java.lang.Runnable
            public final void run() {
                SFCacheManager.preFetchItems$lambda$0(this.njNibPNp);
            }
        });
    }

    public final void setDbReadDone(boolean z10) {
        this.isDbReadDone = z10;
    }

    @Override // net.one97.storefront.utils.ISFCacheCrudOperations
    public Object updateItems(SFCacheOperation sFCacheOperation, SFCacheItem sFCacheItem, Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new C27762(sFCacheItem, sFCacheOperation, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0185  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x0208 A[LOOP:1: B:85:0x0202->B:87:0x0208, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01cc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // net.one97.storefront.utils.ISFCacheCrudOperations
    public Object updateItems(SFCacheOperation sFCacheOperation, List<SFCacheItem> list, Function1<? super List<SFCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation) {
        AnonymousClass3 anonymousClass3;
        Object obj;
        Function1<? super List<SFCacheOperationResult>, Unit> function2;
        SFCacheOperation sFCacheOperation2;
        SFCacheManager sFCacheManager;
        List arrayList;
        Iterator it2;
        String pageId;
        Function1<? super List<SFCacheOperationResult>, Unit> function3;
        List list2;
        String str;
        SFCacheOperation sFCacheOperation3;
        SFCacheManager sFCacheManager2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it3;
        SFCacheOperationResult sFCacheOperationResult;
        List<SFCacheItem> list3 = list;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i10 = anonymousClass3.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object obj2 = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass3.label;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 == 1) {
                Function1<? super List<SFCacheOperationResult>, Unit> function4 = (Function1) anonymousClass3.L$3;
                List<SFCacheItem> list4 = (List) anonymousClass3.L$2;
                sFCacheOperation2 = (SFCacheOperation) anonymousClass3.L$1;
                sFCacheManager = (SFCacheManager) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
                function2 = function4;
                list3 = list4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) anonymousClass3.L$4;
                list2 = (List) anonymousClass3.L$3;
                function3 = (Function1) anonymousClass3.L$2;
                sFCacheOperation3 = (SFCacheOperation) anonymousClass3.L$1;
                sFCacheManager2 = (SFCacheManager) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj2);
                str = str2;
            }
            arrayList2 = new ArrayList();
            for (Object obj3 : list2) {
                sFCacheOperationResult = (SFCacheOperationResult) obj3;
                if (!sFCacheOperationResult.getSuccess() && sFCacheOperationResult.getItem().getEventPriority() == 1) {
                    arrayList2.add(obj3);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((SFCacheOperationResult) it3.next()).getItem().getUniqueId());
                }
                sFCacheManager2.postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, str, null, null, SFConstants.SF_REFRESH_LOCAL, new HighOperationClassModelV2(sFCacheOperation3.getValue(), arrayList3).toJson(), 12, null));
            }
            arrayList = list2;
            function2 = function3;
            function2.invoke(arrayList);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj2);
        LogUtils.d(TAG, " inside sfcachemanager updateItems function with operation = " + sFCacheOperation.getValue() + " and uniqueid size = " + list3.get(0).getUniqueId());
        List<SFCacheItem> list5 = list3;
        Iterator<T> it4 = list5.iterator();
        while (it4.hasNext()) {
            if (((SFCacheItem) it4.next()).getEventPriority() == 1) {
                try {
                    SFPaytmTrace.INSTANCE.startHighPriorityItemTrace(sFCacheOperation.getValue());
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                }
            }
        }
        int i13 = WhenMappings.$EnumSwitchMapping$0[sFCacheOperation.ordinal()];
        if (i13 != 1) {
            if (i13 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            boolean z10 = deleteCacheItems(list3) > 0;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (Object obj4 : list5) {
                int i14 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new SFCacheOperationResult((SFCacheItem) obj4, z10, null));
                i12 = i14;
            }
            sFCacheOperation2 = sFCacheOperation;
            function2 = function1;
            sFCacheManager = this;
            if (!arrayList.isEmpty()) {
                it2 = arrayList.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!((SFCacheOperationResult) it2.next()).getSuccess());
                SFCacheItem sFCacheItem = (SFCacheItem) CollectionsKt.firstOrNull((List) list3);
                pageId = sFCacheItem != null ? sFCacheItem.getPageId() : null;
                anonymousClass3.L$0 = sFCacheManager;
                anonymousClass3.L$1 = sFCacheOperation2;
                anonymousClass3.L$2 = function2;
                anonymousClass3.L$3 = arrayList;
                anonymousClass3.L$4 = pageId;
                anonymousClass3.label = 2;
                if (sFCacheManager.updateMaxExpireDate(pageId, anonymousClass3) != coroutine_suspended) {
                    function3 = function2;
                    list2 = arrayList;
                    str = pageId;
                    sFCacheOperation3 = sFCacheOperation2;
                    sFCacheManager2 = sFCacheManager;
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        sFCacheOperationResult = (SFCacheOperationResult) obj3;
                        if (!sFCacheOperationResult.getSuccess()) {
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(((SFCacheOperationResult) it3.next()).getItem().getUniqueId());
                        }
                        sFCacheManager2.postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, str, null, null, SFConstants.SF_REFRESH_LOCAL, new HighOperationClassModelV2(sFCacheOperation3.getValue(), arrayList3).toJson(), 12, null));
                    }
                    arrayList = list2;
                    function2 = function3;
                }
            }
            function2.invoke(arrayList);
            return Unit.INSTANCE;
        }
        anonymousClass3.L$0 = this;
        anonymousClass3.L$1 = sFCacheOperation;
        anonymousClass3.L$2 = list3;
        anonymousClass3.L$3 = function1;
        anonymousClass3.label = 1;
        Object objUpdateCacheItems = updateCacheItems(list3, anonymousClass3);
        if (objUpdateCacheItems != coroutine_suspended) {
            obj = objUpdateCacheItems;
            function2 = function1;
            sFCacheOperation2 = sFCacheOperation;
            sFCacheManager = this;
        }
        return coroutine_suspended;
        List list6 = (List) obj;
        List<SFCacheItem> list7 = list3;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
        int i15 = 0;
        for (Object obj5 : list7) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SFCacheItem sFCacheItem2 = (SFCacheItem) obj5;
            Long l10 = (Long) CollectionsKt.getOrNull(list6, i15);
            arrayList.add(new SFCacheOperationResult(sFCacheItem2, l10 != null && l10.longValue() > 0, null));
            i15 = i16;
        }
        if (!arrayList.isEmpty()) {
            it2 = arrayList.iterator();
            do {
                if (it2.hasNext()) {
                }
            } while (!((SFCacheOperationResult) it2.next()).getSuccess());
            SFCacheItem sFCacheItem3 = (SFCacheItem) CollectionsKt.firstOrNull((List) list3);
            if (sFCacheItem3 != null) {
            }
            anonymousClass3.L$0 = sFCacheManager;
            anonymousClass3.L$1 = sFCacheOperation2;
            anonymousClass3.L$2 = function2;
            anonymousClass3.L$3 = arrayList;
            anonymousClass3.L$4 = pageId;
            anonymousClass3.label = 2;
            if (sFCacheManager.updateMaxExpireDate(pageId, anonymousClass3) != coroutine_suspended) {
                function3 = function2;
                list2 = arrayList;
                str = pageId;
                sFCacheOperation3 = sFCacheOperation2;
                sFCacheManager2 = sFCacheManager;
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    sFCacheOperationResult = (SFCacheOperationResult) obj3;
                    if (!sFCacheOperationResult.getSuccess()) {
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((SFCacheOperationResult) it3.next()).getItem().getUniqueId());
                    }
                    sFCacheManager2.postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, str, null, null, SFConstants.SF_REFRESH_LOCAL, new HighOperationClassModelV2(sFCacheOperation3.getValue(), arrayList3).toJson(), 12, null));
                }
                arrayList = list2;
                function2 = function3;
            }
            return coroutine_suspended;
        }
        function2.invoke(arrayList);
        return Unit.INSTANCE;
    }
}
