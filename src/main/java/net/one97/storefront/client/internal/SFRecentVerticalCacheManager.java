package net.one97.storefront.client.internal;

import android.content.Context;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.room.CacheItemDatabase;
import net.one97.storefront.room.SFRecentCacheItemDao;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 W2\u00020\u0001:\u0002WXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00070\u0016j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007`\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&J-\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b+\u0010,J@\u00102\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0018\u00101\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u0004\u0012\u0004\u0012\u00020\u00100/H\u0086@¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u000e¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010;J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b<\u0010=J\u001a\u0010?\u001a\u0004\u0018\u00010\u00052\u0006\u0010>\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b?\u0010\u0012J\u0018\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0005H\u0086@¢\u0006\u0004\bA\u0010BJ\u001e\u0010D\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\bD\u0010\tJ\u0018\u0010E\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bE\u0010\u0012J\u001e\u0010G\u001a\u00020\u000b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0086@¢\u0006\u0004\bG\u0010\tJ\u0010\u0010H\u001a\u00020\u000bH\u0086@¢\u0006\u0004\bH\u0010=J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bI\u0010\u0012J\u0010\u0010J\u001a\u00020\u000bH\u0086@¢\u0006\u0004\bJ\u0010=J;\u0010N\u001a\u00020\u00052\u0006\u0010@\u001a\u00020)2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010L\u001a\u00020K2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020M¢\u0006\u0004\bN\u0010OJ\u0018\u0010P\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bP\u0010\u0012J\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u0010¢\u0006\u0004\bS\u0010\u0003J1\u0010U\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*\u0012\u0004\u0012\u00020\u000b0T2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lnet/one97/storefront/client/internal/SFRecentVerticalCacheManager;", "Lcom/paytm/eventflux/sdk/JQAVH;", "<init>", "()V", "", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "sfRecentCacheItemList", "", "updateCacheItem", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sfRecentCacheItem", "", "isValidItem", "(Lnet/one97/storefront/modal/SFRecentCacheItem;)Z", "", SFConstants.PAGE_ID, "", "updateMaxExpireDate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, "saveCacheItemMaxExpireDate", "(Ljava/lang/String;J)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getCacheItemMaxExpireDate", "()Ljava/util/HashMap;", "deleteCacheItem", "Lnet/one97/storefront/room/SFRecentCacheItemDao;", "getSFRecentCacheItemDao", "()Lnet/one97/storefront/room/SFRecentCacheItemDao;", "registerPublisher", "unRegisterPublisher", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "postEvent", "(Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "list", "filterItemByPage", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "sfCacheItemList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "getItemListFromSfCacheItemList", "(Ljava/util/List;)Ljava/util/ArrayList;", "Lnet/one97/storefront/constant/SFCacheOperation;", "operation", "Lkotlin/Function1;", "Lnet/one97/storefront/client/internal/SFRecentVerticalCacheManager$SFRecentCacheOperationResult;", "completionHandler", "updateItems", "(Lnet/one97/storefront/constant/SFCacheOperation;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCacheItemAvailable$storefront_release", "(Ljava/lang/String;)Z", "isCacheItemAvailable", "msg", "logMsg", "(Ljava/lang/String;)V", "getPublisherName", "()Ljava/lang/String;", "getAllSFRecentCacheItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uniqueId", "getSFRecentCacheItemByUniqueId", TooltipItemAddressModel.TYPE_ITEM, "insertSFRecentCacheItem", "(Lnet/one97/storefront/modal/SFRecentCacheItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "insertSFRecentCacheItems", "deleteSFRecentCacheItemByUniqueId", "uniqueIds", "deleteSFRecentCacheItemsByUniqueIds", "deleteAllSFRecentCacheItems", "getSFRecentCacheItemsByPageId", "deleteExpiredSFRecentCacheItems", "", "eventPriority", "Ljava/sql/Date;", "createSFRecentCacheItem", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;ILjava/lang/String;Ljava/sql/Date;)Lnet/one97/storefront/modal/SFRecentCacheItem;", "sfRecentCacheItemExists", "prefetchSFRecentCacheItems", "()Ljava/util/List;", "closeDB", "Lkotlin/Pair;", "fetchItemsSync", "(Ljava/lang/String;)Lkotlin/Pair;", "Companion", "SFRecentCacheOperationResult", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFRecentVerticalCacheManager implements com.paytm.eventflux.sdk.JQAVH {
    public static final int $stable = 0;
    private static boolean isRecentCacheItemDbReadDone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SFRecentVerticalCacheManager";
    private static final Lazy<Context> context$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.client.internal.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFRecentVerticalCacheManager.context_delegate$lambda$5();
        }
    });
    private static ArrayList<SFRecentCacheItem> sfRecentCacheDataList = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/client/internal/SFRecentVerticalCacheManager$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getTAG", "()Ljava/lang/String;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "sfRecentCacheDataList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "Lkotlin/collections/ArrayList;", "getSfRecentCacheDataList", "()Ljava/util/ArrayList;", "setSfRecentCacheDataList", "(Ljava/util/ArrayList;)V", "isRecentCacheItemDbReadDone", "", "()Z", "setRecentCacheItemDbReadDone", "(Z)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Context getContext() {
            return (Context) SFRecentVerticalCacheManager.context$delegate.getValue();
        }

        public final ArrayList<SFRecentCacheItem> getSfRecentCacheDataList() {
            return SFRecentVerticalCacheManager.sfRecentCacheDataList;
        }

        public final String getTAG() {
            return SFRecentVerticalCacheManager.TAG;
        }

        public final boolean isRecentCacheItemDbReadDone() {
            return SFRecentVerticalCacheManager.isRecentCacheItemDbReadDone;
        }

        public final void setRecentCacheItemDbReadDone(boolean z10) {
            SFRecentVerticalCacheManager.isRecentCacheItemDbReadDone = z10;
        }

        public final void setSfRecentCacheDataList(ArrayList<SFRecentCacheItem> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            SFRecentVerticalCacheManager.sfRecentCacheDataList = arrayList;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/client/internal/SFRecentVerticalCacheManager$SFRecentCacheOperationResult;", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/SFRecentCacheItem;", "success", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Ljava/lang/Error;", "Lkotlin/Error;", "<init>", "(Lnet/one97/storefront/modal/SFRecentCacheItem;ZLjava/lang/Error;)V", "getItem", "()Lnet/one97/storefront/modal/SFRecentCacheItem;", "getSuccess", "()Z", "getError", "()Ljava/lang/Error;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SFRecentCacheOperationResult {
        public static final int $stable = 8;
        private final Error error;
        private final SFRecentCacheItem item;
        private final boolean success;

        public SFRecentCacheOperationResult(SFRecentCacheItem item, boolean z10, Error error) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            this.success = z10;
            this.error = error;
        }

        public static /* synthetic */ SFRecentCacheOperationResult copy$default(SFRecentCacheOperationResult sFRecentCacheOperationResult, SFRecentCacheItem sFRecentCacheItem, boolean z10, Error error, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                sFRecentCacheItem = sFRecentCacheOperationResult.item;
            }
            if ((i10 & 2) != 0) {
                z10 = sFRecentCacheOperationResult.success;
            }
            if ((i10 & 4) != 0) {
                error = sFRecentCacheOperationResult.error;
            }
            return sFRecentCacheOperationResult.copy(sFRecentCacheItem, z10, error);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SFRecentCacheItem getItem() {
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

        public final SFRecentCacheOperationResult copy(SFRecentCacheItem item, boolean success, Error error) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new SFRecentCacheOperationResult(item, success, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SFRecentCacheOperationResult)) {
                return false;
            }
            SFRecentCacheOperationResult sFRecentCacheOperationResult = (SFRecentCacheOperationResult) other;
            return Intrinsics.areEqual(this.item, sFRecentCacheOperationResult.item) && this.success == sFRecentCacheOperationResult.success && Intrinsics.areEqual(this.error, sFRecentCacheOperationResult.error);
        }

        public final Error getError() {
            return this.error;
        }

        public final SFRecentCacheItem getItem() {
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
            return "SFRecentCacheOperationResult(item=" + this.item + ", success=" + this.success + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteAllSFRecentCacheItems$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteAllSFRecentCacheItems$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().deleteAllItem();
                SFRecentVerticalCacheManager.INSTANCE.getSfRecentCacheDataList().clear();
                SFRecentVerticalCacheManager.this.logMsg("All SFRecentCacheItems deleted successfully");
                z10 = true;
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error deleting all SFRecentCacheItems: " + e10.getMessage());
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteCacheItem$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteCacheItem$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27372 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Long>, Object> {
        final /* synthetic */ List<SFRecentCacheItem> $sfRecentCacheItemList;
        int label;
        final /* synthetic */ SFRecentVerticalCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27372(List<SFRecentCacheItem> list, SFRecentVerticalCacheManager sFRecentVerticalCacheManager, Continuation<? super C27372> continuation) {
            super(2, continuation);
            this.$sfRecentCacheItemList = list;
            this.this$0 = sFRecentVerticalCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27372(this.$sfRecentCacheItemList, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<SFRecentCacheItem> list = this.$sfRecentCacheItemList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((SFRecentCacheItem) it2.next()).getUniqueId());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((String) obj2).length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            LogUtils.d(SFRecentVerticalCacheManager.INSTANCE.getTAG(), "items size before deletion " + this.$sfRecentCacheItemList.size());
            if (arrayList2.isEmpty()) {
                j10 = 0;
            } else {
                int iDeleteByItemsByUniqueIds = this.this$0.getSFRecentCacheItemDao().deleteByItemsByUniqueIds(arrayList2);
                Set set = CollectionsKt.toSet(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (SFRecentCacheItem sFRecentCacheItem : this.$sfRecentCacheItemList) {
                    if (!set.contains(sFRecentCacheItem.getUniqueId())) {
                        arrayList3.add(sFRecentCacheItem);
                    }
                }
                Companion companion = SFRecentVerticalCacheManager.INSTANCE;
                LogUtils.d(companion.getTAG(), "items size after deletion " + companion.getSfRecentCacheDataList().size());
                companion.getTAG();
                companion.getSfRecentCacheDataList().size();
                j10 = (long) iDeleteByItemsByUniqueIds;
            }
            return Boxing.boxLong(j10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Long> continuation) {
            return ((C27372) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteExpiredSFRecentCacheItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteExpiredSFRecentCacheItems$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27382 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        int label;

        public C27382(Continuation<? super C27382> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27382(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFRecentCacheItemDao sFRecentCacheItemDao = SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao();
                Long paytmTrueTime = TimeUtils.getPaytmTrueTime();
                Intrinsics.checkNotNullExpressionValue(paytmTrueTime, "getPaytmTrueTime(...)");
                sFRecentCacheItemDao.deleteExpiredItem(paytmTrueTime.longValue());
                SFRecentVerticalCacheManager.this.logMsg("Expired SFRecentCacheItems deleted successfully");
                z10 = true;
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error deleting expired SFRecentCacheItems: " + e10.getMessage());
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27382) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteSFRecentCacheItemByUniqueId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteSFRecentCacheItemByUniqueId$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27392 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $uniqueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27392(String str, Continuation<? super C27392> continuation) {
            super(2, continuation);
            this.$uniqueId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27392(this.$uniqueId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().deleteByUniqueId(this.$uniqueId);
                SFRecentVerticalCacheManager.this.logMsg("SFRecentCacheItem deleted successfully: " + this.$uniqueId);
                z10 = true;
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error deleting SFRecentCacheItem by uniqueId " + this.$uniqueId + ": " + e10.getMessage());
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27392) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteSFRecentCacheItemsByUniqueIds$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$deleteSFRecentCacheItemsByUniqueIds$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27402 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<String> $uniqueIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27402(List<String> list, Continuation<? super C27402> continuation) {
            super(2, continuation);
            this.$uniqueIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27402(this.$uniqueIds, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = false;
            try {
                boolean z11 = SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().deleteByItemsByUniqueIds(this.$uniqueIds) > 0;
                if (z11) {
                    SFRecentVerticalCacheManager.this.logMsg(this.$uniqueIds.size() + " SFRecentCacheItems deleted successfully");
                } else {
                    SFRecentVerticalCacheManager.this.logMsg("Failed to delete some SFRecentCacheItems");
                }
                z10 = z11;
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error deleting SFRecentCacheItems by uniqueIds: " + e10.getMessage());
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27402) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getAllSFRecentCacheItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getAllSFRecentCacheItems$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27412 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super List<? extends SFRecentCacheItem>>, Object> {
        int label;

        public C27412(Continuation<? super C27412> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27412(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends SFRecentCacheItem>> continuation) {
            return invoke2(qLaNltKD, (Continuation<? super List<SFRecentCacheItem>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFRecentCacheItemDao sFRecentCacheItemDao = SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao();
                Long paytmTrueTime = TimeUtils.getPaytmTrueTime();
                Intrinsics.checkNotNullExpressionValue(paytmTrueTime, "getPaytmTrueTime(...)");
                return sFRecentCacheItemDao.getAllSFRecentCacheItems(paytmTrueTime.longValue());
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error getting all SFRecentCacheItems: " + e10.getMessage());
                return CollectionsKt.emptyList();
            }
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<? super List<SFRecentCacheItem>> continuation) {
            return ((C27412) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getSFRecentCacheItemByUniqueId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lnet/one97/storefront/modal/SFRecentCacheItem;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getSFRecentCacheItemByUniqueId$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27422 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super SFRecentCacheItem>, Object> {
        final /* synthetic */ String $uniqueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27422(String str, Continuation<? super C27422> continuation) {
            super(2, continuation);
            this.$uniqueId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27422(this.$uniqueId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().getSFRecentCacheItemByUniqueId(this.$uniqueId);
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error getting SFRecentCacheItem by uniqueId " + this.$uniqueId + ": " + e10.getMessage());
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super SFRecentCacheItem> continuation) {
            return ((C27422) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getSFRecentCacheItemsByPageId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getSFRecentCacheItemsByPageId$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27432 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super List<? extends SFRecentCacheItem>>, Object> {
        final /* synthetic */ String $pageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27432(String str, Continuation<? super C27432> continuation) {
            super(2, continuation);
            this.$pageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27432(this.$pageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends SFRecentCacheItem>> continuation) {
            return invoke2(qLaNltKD, (Continuation<? super List<SFRecentCacheItem>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFRecentCacheItemDao sFRecentCacheItemDao = SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao();
                String str = this.$pageId;
                Long paytmTrueTime = TimeUtils.getPaytmTrueTime();
                Intrinsics.checkNotNullExpressionValue(paytmTrueTime, "getPaytmTrueTime(...)");
                return sFRecentCacheItemDao.getAllSFRecentCacheItemsByPageId(str, paytmTrueTime.longValue());
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error getting SFRecentCacheItems by pageId " + this.$pageId + ": " + e10.getMessage());
                return CollectionsKt.emptyList();
            }
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<? super List<SFRecentCacheItem>> continuation) {
            return ((C27432) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$insertSFRecentCacheItem$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$insertSFRecentCacheItem$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27442 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        final /* synthetic */ SFRecentCacheItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27442(SFRecentCacheItem sFRecentCacheItem, Continuation<? super C27442> continuation) {
            super(2, continuation);
            this.$item = sFRecentCacheItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27442(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = false;
            try {
                boolean z11 = SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().insertSFRecentCacheItem(this.$item) > 0;
                if (z11) {
                    SFRecentVerticalCacheManager.this.logMsg("SFRecentCacheItem inserted successfully: " + this.$item.getUniqueId() + " , " + this.$item.getExpiryDate());
                } else {
                    SFRecentVerticalCacheManager.this.logMsg("Failed to insert SFRecentCacheItem: " + this.$item.getUniqueId());
                }
                z10 = z11;
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error inserting SFRecentCacheItem: " + e10.getMessage());
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27442) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$insertSFRecentCacheItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$insertSFRecentCacheItems$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27452 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<SFRecentCacheItem> $items;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27452(List<SFRecentCacheItem> list, Continuation<? super C27452> continuation) {
            super(2, continuation);
            this.$items = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27452(this.$items, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z11 = false;
            try {
                List<Long> listInsertSFRecentCacheItems = SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().insertSFRecentCacheItems(this.$items);
                if (listInsertSFRecentCacheItems.isEmpty()) {
                    z10 = false;
                } else {
                    List<Long> list = listInsertSFRecentCacheItems;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((Number) it2.next()).longValue() <= 0) {
                                    z10 = false;
                                }
                            }
                        }
                    }
                    z10 = true;
                }
                if (z10) {
                    SFRecentVerticalCacheManager.this.logMsg(this.$items.size() + " SFRecentCacheItems inserted successfully");
                } else {
                    SFRecentVerticalCacheManager.this.logMsg("Failed to insert some SFRecentCacheItems");
                }
                z11 = z10;
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error inserting SFRecentCacheItems: " + e10.getMessage());
            }
            return Boxing.boxBoolean(z11);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27452) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$sfRecentCacheItemExists$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$sfRecentCacheItemExists$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27462 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $uniqueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27462(String str, Continuation<? super C27462> continuation) {
            super(2, continuation);
            this.$uniqueId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRecentVerticalCacheManager.this.new C27462(this.$uniqueId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = false;
            try {
                if (SFRecentVerticalCacheManager.this.getSFRecentCacheItemDao().getSFRecentCacheItemByUniqueId(this.$uniqueId) != null) {
                    z10 = true;
                }
            } catch (Exception e10) {
                SFRecentVerticalCacheManager.this.logMsg("Error checking if SFRecentCacheItem exists: " + e10.getMessage());
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((C27462) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$updateCacheItem$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$updateCacheItem$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27472 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super List<? extends Long>>, Object> {
        final /* synthetic */ List<SFRecentCacheItem> $sfRecentCacheItemList;
        int label;
        final /* synthetic */ SFRecentVerticalCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27472(List<SFRecentCacheItem> list, SFRecentVerticalCacheManager sFRecentVerticalCacheManager, Continuation<? super C27472> continuation) {
            super(2, continuation);
            this.$sfRecentCacheItemList = list;
            this.this$0 = sFRecentVerticalCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27472(this.$sfRecentCacheItemList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends Long>> continuation) {
            return invoke2(qLaNltKD, (Continuation<? super List<Long>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<SFRecentCacheItem> list = this.$sfRecentCacheItemList;
            SFRecentVerticalCacheManager sFRecentVerticalCacheManager = this.this$0;
            ArrayList<SFRecentCacheItem> arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (sFRecentVerticalCacheManager.isValidItem((SFRecentCacheItem) obj2)) {
                    arrayList.add(obj2);
                }
            }
            List<Long> listInsertSFRecentCacheItems = this.this$0.getSFRecentCacheItemDao().insertSFRecentCacheItems(arrayList);
            for (SFRecentCacheItem sFRecentCacheItem : arrayList) {
                Companion companion = SFRecentVerticalCacheManager.INSTANCE;
                companion.getTAG();
                companion.getSfRecentCacheDataList().size();
                ListIterator<SFRecentCacheItem> listIterator = companion.getSfRecentCacheDataList().listIterator();
                Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
                while (true) {
                    if (!listIterator.hasNext()) {
                        Companion companion2 = SFRecentVerticalCacheManager.INSTANCE;
                        companion2.getSfRecentCacheDataList().add(sFRecentCacheItem);
                        companion2.getTAG();
                        companion2.getSfRecentCacheDataList().size();
                        break;
                    }
                    int iNextIndex = listIterator.nextIndex();
                    SFRecentCacheItem next = listIterator.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (Intrinsics.areEqual(next.getUniqueId(), sFRecentCacheItem.getUniqueId())) {
                        Companion companion3 = SFRecentVerticalCacheManager.INSTANCE;
                        companion3.getSfRecentCacheDataList().remove(iNextIndex);
                        companion3.getSfRecentCacheDataList().add(sFRecentCacheItem);
                        companion3.getTAG();
                        companion3.getSfRecentCacheDataList().size();
                        break;
                    }
                }
            }
            return listInsertSFRecentCacheItems;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<? super List<Long>> continuation) {
            return ((C27472) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$updateItems$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager", f = "SFRecentVerticalCacheManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {56, 66, 78}, m = "updateItems", n = {"this", "operation", "sfRecentCacheItemList", "completionHandler", "this", "operation", "sfRecentCacheItemList", "completionHandler", "this", "operation", "completionHandler", "results", "sfRecentCacheItem"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFRecentVerticalCacheManager.this.updateItems(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$updateMaxExpireDate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentVerticalCacheManager$updateMaxExpireDate$2", f = "SFRecentVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27482 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $pageId;
        int label;
        final /* synthetic */ SFRecentVerticalCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27482(String str, SFRecentVerticalCacheManager sFRecentVerticalCacheManager, Continuation<? super C27482> continuation) {
            super(2, continuation);
            this.$pageId = str;
            this.this$0 = sFRecentVerticalCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27482(this.$pageId, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0074  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$pageId;
            List<SFRecentCacheItem> maxExpireDateNullItems = (str == null || str.length() == 0) ? this.this$0.getSFRecentCacheItemDao().getMaxExpireDateNullItems() : this.this$0.getSFRecentCacheItemDao().getMaxExpireDateItems(this.$pageId);
            SFRecentVerticalCacheManager.INSTANCE.getTAG();
            maxExpireDateNullItems.size();
            if (maxExpireDateNullItems.size() == 1) {
                Date expiryDate = maxExpireDateNullItems.get(0).getExpiryDate();
                Long paytmTrueTime = TimeUtils.getPaytmTrueTime();
                Intrinsics.checkNotNullExpressionValue(paytmTrueTime, "getPaytmTrueTime(...)");
                if (expiryDate.compareTo((java.util.Date) new Date(paytmTrueTime.longValue())) > 0) {
                    this.this$0.saveCacheItemMaxExpireDate(this.$pageId, maxExpireDateNullItems.get(0).getExpiryDate().getTime());
                } else {
                    this.this$0.saveCacheItemMaxExpireDate(this.$pageId, 0L);
                }
            } else {
                this.this$0.saveCacheItemMaxExpireDate(this.$pageId, 0L);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27482) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context context_delegate$lambda$5() {
        return SFArtifact.getInstance().getContext();
    }

    public static /* synthetic */ SFRecentCacheItem createSFRecentCacheItem$default(SFRecentVerticalCacheManager sFRecentVerticalCacheManager, Item item, String str, int i10, String str2, Date date, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        String str3 = str;
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return sFRecentVerticalCacheManager.createSFRecentCacheItem(item, str3, i10, str2, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteCacheItem(List<SFRecentCacheItem> list, Continuation<? super Long> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27372(list, this, null), continuation);
    }

    private final List<SFRecentCacheItem> filterItemByPage(List<SFRecentCacheItem> list, String pageId) {
        String pageId2;
        ArrayList arrayList = new ArrayList();
        for (SFRecentCacheItem sFRecentCacheItem : list) {
            if (sFRecentCacheItem != null && ((pageId2 = sFRecentCacheItem.getPageId()) == null || pageId2.length() == 0 || Intrinsics.areEqual(sFRecentCacheItem.getPageId(), pageId))) {
                arrayList.add(sFRecentCacheItem);
            }
        }
        return arrayList;
    }

    private final HashMap<String, Long> getCacheItemMaxExpireDate() {
        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(SFConstants.SF_RECENT_CACHE_ITEM_MAX_EXPIRE_DATE);
        String str = verticalData instanceof String ? (String) verticalData : null;
        if (str == null || str.length() == 0) {
            return new HashMap<>();
        }
        Object objFromJson = new Gson().fromJson(str, new TypeToken<HashMap<String, Long>>() { // from class: net.one97.storefront.client.internal.SFRecentVerticalCacheManager$getCacheItemMaxExpireDate$type$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HashMap) objFromJson;
    }

    private final ArrayList<Item> getItemListFromSfCacheItemList(List<SFRecentCacheItem> sfCacheItemList) {
        ArrayList<Item> arrayList = new ArrayList<>();
        for (SFRecentCacheItem sFRecentCacheItem : sfCacheItemList) {
            if (!SFConstants.KIBANA_ID.equals(sFRecentCacheItem.getItem().getmId())) {
                Item item = sFRecentCacheItem.getItem();
                item.setAddedtoGA(Boolean.FALSE);
                arrayList.add(item);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SFRecentCacheItemDao getSFRecentCacheItemDao() {
        CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
        Context context = INSTANCE.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
        return companion.getInstance(context).sfRecentCacheItemDao();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    public final boolean isValidItem(SFRecentCacheItem sfRecentCacheItem) {
        boolean z10;
        if (sfRecentCacheItem.getItem() == null || sfRecentCacheItem.getUniqueId().length() <= 0) {
            z10 = false;
        } else {
            Date expiryDate = sfRecentCacheItem.getExpiryDate();
            Long paytmTrueTime = TimeUtils.getPaytmTrueTime();
            Intrinsics.checkNotNullExpressionValue(paytmTrueTime, "getPaytmTrueTime(...)");
            if (expiryDate.compareTo((java.util.Date) new Date(paytmTrueTime.longValue())) > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            Date expiryDate2 = sfRecentCacheItem.getExpiryDate();
            sfRecentCacheItem.getUniqueId();
            Objects.toString(expiryDate2);
            return z10;
        }
        String str = sfRecentCacheItem.getItem().getmCreationDate();
        if (str == null || str.length() == 0) {
            sfRecentCacheItem.getItem().setmCreationDate(p497q7.Lx1jI.rtsRj(TimeUtils.itemDateFormat, TimeUtils.getPaytmTrueTime().toString()));
        }
        sfRecentCacheItem.getItem().getmCreationDate();
        return z10;
    }

    private final void postEvent(SFEventModel sfEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, EventType.STOREFRONT_EVENT, sfEventModel);
        unRegisterPublisher();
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
        String string = new JSONObject(new Gson().toJson(cacheItemMaxExpireDate)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(SFConstants.SF_RECENT_CACHE_ITEM_MAX_EXPIRE_DATE, new SFCacheDataType.StringTypeSF(string), true), false);
    }

    private final void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateCacheItem(List<SFRecentCacheItem> list, Continuation<? super List<Long>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27472(list, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMaxExpireDate(String str, Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27482(str, this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void closeDB() {
        try {
            CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
            Context context = INSTANCE.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
            companion.getInstance(context).closeDB();
            logMsg("Database connection closed successfully");
        } catch (Exception e10) {
            logMsg("Error closing database: " + e10.getMessage());
        }
    }

    public final SFRecentCacheItem createSFRecentCacheItem(Item item, String pageId, int eventPriority, String uniqueId, Date expiryDate) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        return new SFRecentCacheItem(uniqueId, item, pageId, eventPriority, null, expiryDate, null, null, null);
    }

    public final Object deleteAllSFRecentCacheItems(Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(null), continuation);
    }

    public final Object deleteExpiredSFRecentCacheItems(Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27382(null), continuation);
    }

    public final Object deleteSFRecentCacheItemByUniqueId(String str, Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27392(str, null), continuation);
    }

    public final Object deleteSFRecentCacheItemsByUniqueIds(List<String> list, Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27402(list, null), continuation);
    }

    public final Pair<ArrayList<Item>, Boolean> fetchItemsSync(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        if (isRecentCacheItemDbReadDone) {
            sfRecentCacheDataList.size();
            Pair<ArrayList<Item>, Boolean> pair = new Pair<>(getItemListFromSfCacheItemList(filterItemByPage(sfRecentCacheDataList, pageId)), Boolean.valueOf(isRecentCacheItemDbReadDone));
            pair.toString();
            return pair;
        }
        List<SFRecentCacheItem> listPrefetchSFRecentCacheItems = prefetchSFRecentCacheItems();
        sfRecentCacheDataList.size();
        Pair<ArrayList<Item>, Boolean> pair2 = new Pair<>(getItemListFromSfCacheItemList(filterItemByPage(listPrefetchSFRecentCacheItems, pageId)), Boolean.valueOf(isRecentCacheItemDbReadDone));
        pair2.toString();
        return pair2;
    }

    public final Object getAllSFRecentCacheItems(Continuation<? super List<SFRecentCacheItem>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27412(null), continuation);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_RECENT_VERTICAL_CACHE_MANAGER;
    }

    public final Object getSFRecentCacheItemByUniqueId(String str, Continuation<? super SFRecentCacheItem> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27422(str, null), continuation);
    }

    public final Object getSFRecentCacheItemsByPageId(String str, Continuation<? super List<SFRecentCacheItem>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27432(str, null), continuation);
    }

    public final Object insertSFRecentCacheItem(SFRecentCacheItem sFRecentCacheItem, Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27442(sFRecentCacheItem, null), continuation);
    }

    public final Object insertSFRecentCacheItems(List<SFRecentCacheItem> list, Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27452(list, null), continuation);
    }

    public final boolean isCacheItemAvailable$storefront_release(String pageId) {
        try {
            HashMap<String, Long> cacheItemMaxExpireDate = getCacheItemMaxExpireDate();
            Long l10 = cacheItemMaxExpireDate.get(pageId);
            Long l11 = cacheItemMaxExpireDate.get("");
            cacheItemMaxExpireDate.toString();
            if (l10 != null && l10.longValue() > TimeUtils.getPaytmTrueTime().longValue()) {
                return true;
            }
            return l11 != null && l11.longValue() > TimeUtils.getPaytmTrueTime().longValue();
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return false;
        }
    }

    public final void logMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final List<SFRecentCacheItem> prefetchSFRecentCacheItems() {
        try {
            logMsg("prefetchSFRecentCacheItems() called for SFRecentCacheItems");
            List<SFRecentCacheItem> allSFRecentCacheItems$default = SFRecentCacheItemDao.DefaultImpls.getAllSFRecentCacheItems$default(getSFRecentCacheItemDao(), 0L, 1, null);
            sfRecentCacheDataList.clear();
            sfRecentCacheDataList.addAll(allSFRecentCacheItems$default);
            isRecentCacheItemDbReadDone = true;
            logMsg("SFRecentCacheItems prefetch completed, fetched " + allSFRecentCacheItems$default.size() + " items");
            return allSFRecentCacheItems$default;
        } catch (SQLiteCantOpenDatabaseException e10) {
            logMsg("prefetchSFRecentCacheItems() SQLiteCantOpenDatabaseException " + e10);
            return CollectionsKt.emptyList();
        } catch (Exception e11) {
            logMsg("prefetchSFRecentCacheItems() Exception " + e11);
            return CollectionsKt.emptyList();
        }
    }

    public final Object sfRecentCacheItemExists(String str, Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C27462(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0120  */
    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bb A[LOOP:0: B:74:0x01b5->B:76:0x01bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0145 A[SYNTHETIC] */
    public final Object updateItems(SFCacheOperation sFCacheOperation, List<SFRecentCacheItem> list, Function1<? super List<SFRecentCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        long j10;
        SFRecentVerticalCacheManager sFRecentVerticalCacheManager;
        List listEmptyList;
        List list2;
        int i10;
        Long l10;
        boolean z10;
        SFCacheOperation sFCacheOperation2;
        SFRecentCacheItem sFRecentCacheItem;
        SFRecentVerticalCacheManager sFRecentVerticalCacheManager2;
        List list3;
        boolean z11;
        int i11;
        ArrayList arrayList;
        Iterator it2;
        SFCacheOperation sFCacheOperation3 = sFCacheOperation;
        List<SFRecentCacheItem> list4 = list;
        Function1<? super List<SFRecentCacheOperationResult>, Unit> function2 = function1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i12 = anonymousClass1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i12 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objDeleteCacheItem = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = anonymousClass1.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objDeleteCacheItem);
            Objects.toString(list4);
            Objects.toString(sFCacheOperation3);
            int value = sFCacheOperation3.getValue();
            if (value == SFConstants.UPDATE_CACHE_ITEM) {
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = sFCacheOperation3;
                anonymousClass1.L$2 = list4;
                anonymousClass1.L$3 = function2;
                anonymousClass1.label = 1;
                objDeleteCacheItem = updateCacheItem(list4, anonymousClass1);
                if (objDeleteCacheItem != coroutine_suspended) {
                    sFRecentVerticalCacheManager = this;
                    list2 = (List) objDeleteCacheItem;
                    List<SFRecentCacheItem> list5 = list4;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                    i10 = 0;
                    for (Object obj : list5) {
                        int i14 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        SFRecentCacheItem sFRecentCacheItem2 = (SFRecentCacheItem) obj;
                        l10 = (Long) CollectionsKt.getOrNull(list2, i10);
                        if (l10 != null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        listEmptyList.add(new SFRecentCacheOperationResult(sFRecentCacheItem2, z10, null));
                        i10 = i14;
                    }
                }
            } else {
                j10 = 0;
                if (value == SFConstants.DELETE_CACHE_ITEM) {
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = sFCacheOperation3;
                    anonymousClass1.L$2 = list4;
                    anonymousClass1.L$3 = function2;
                    anonymousClass1.label = 2;
                    objDeleteCacheItem = deleteCacheItem(list4, anonymousClass1);
                    if (objDeleteCacheItem != coroutine_suspended) {
                        sFRecentVerticalCacheManager = this;
                        if (((Number) objDeleteCacheItem).longValue() > j10) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        List<SFRecentCacheItem> list6 = list4;
                        listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                        i11 = 0;
                        for (Object obj2 : list6) {
                            int i15 = i11 + 1;
                            if (i11 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            listEmptyList.add(new SFRecentCacheOperationResult((SFRecentCacheItem) obj2, z11, null));
                            i11 = i15;
                        }
                    }
                } else {
                    sFRecentVerticalCacheManager = this;
                    listEmptyList = CollectionsKt.emptyList();
                }
            }
            return coroutine_suspended;
        }
        if (i13 == 1) {
            Function1<? super List<SFRecentCacheOperationResult>, Unit> function3 = (Function1) anonymousClass1.L$3;
            list4 = (List) anonymousClass1.L$2;
            SFCacheOperation sFCacheOperation4 = (SFCacheOperation) anonymousClass1.L$1;
            sFRecentVerticalCacheManager = (SFRecentVerticalCacheManager) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDeleteCacheItem);
            function2 = function3;
            sFCacheOperation3 = sFCacheOperation4;
            list2 = (List) objDeleteCacheItem;
            List<SFRecentCacheItem> list7 = list4;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
            i10 = 0;
            while (r9.hasNext()) {
                int i16 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SFRecentCacheItem sFRecentCacheItem3 = (SFRecentCacheItem) obj;
                l10 = (Long) CollectionsKt.getOrNull(list2, i10);
                if (l10 != null || l10.longValue() <= 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                listEmptyList.add(new SFRecentCacheOperationResult(sFRecentCacheItem3, z10, null));
                i10 = i16;
            }
        } else if (i13 == 2) {
            Function1<? super List<SFRecentCacheOperationResult>, Unit> function4 = (Function1) anonymousClass1.L$3;
            list4 = (List) anonymousClass1.L$2;
            SFCacheOperation sFCacheOperation5 = (SFCacheOperation) anonymousClass1.L$1;
            sFRecentVerticalCacheManager = (SFRecentVerticalCacheManager) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDeleteCacheItem);
            function2 = function4;
            sFCacheOperation3 = sFCacheOperation5;
            j10 = 0;
            if (((Number) objDeleteCacheItem).longValue() > j10) {
                z11 = true;
            } else {
                z11 = false;
            }
            List<SFRecentCacheItem> list8 = list4;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            i11 = 0;
            while (r4.hasNext()) {
                int i17 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                listEmptyList.add(new SFRecentCacheOperationResult((SFRecentCacheItem) obj2, z11, null));
                i11 = i17;
            }
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sFRecentCacheItem = (SFRecentCacheItem) anonymousClass1.L$4;
            list3 = (List) anonymousClass1.L$3;
            function2 = (Function1) anonymousClass1.L$2;
            sFCacheOperation2 = (SFCacheOperation) anonymousClass1.L$1;
            sFRecentVerticalCacheManager2 = (SFRecentVerticalCacheManager) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDeleteCacheItem);
        }
        List list9 = list3;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
        it2 = list9.iterator();
        while (it2.hasNext()) {
            arrayList.add(((SFRecentCacheOperationResult) it2.next()).getItem().getUniqueId());
        }
        sFRecentVerticalCacheManager2.postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, sFRecentCacheItem != null ? sFRecentCacheItem.getPageId() : null, null, null, SFConstants.SF_REFRESH_PROGRESS, new HighOperationClassModelV2(sFCacheOperation2.getValue(), arrayList).toJson(), 12, null));
        if (sFRecentCacheItem != null) {
            sFRecentCacheItem.getPageId();
        }
        listEmptyList = list3;
        function2.invoke(listEmptyList);
        return Unit.INSTANCE;
        List list10 = listEmptyList;
        if (!(list10 instanceof Collection) || !list10.isEmpty()) {
            Iterator it3 = list10.iterator();
            do {
                if (it3.hasNext()) {
                }
            } while (!((SFRecentCacheOperationResult) it3.next()).getSuccess());
            SFRecentCacheItem sFRecentCacheItem4 = (SFRecentCacheItem) CollectionsKt.getOrNull(list4, 0);
            String pageId = sFRecentCacheItem4 != null ? sFRecentCacheItem4.getPageId() : null;
            anonymousClass1.L$0 = sFRecentVerticalCacheManager;
            anonymousClass1.L$1 = sFCacheOperation3;
            anonymousClass1.L$2 = function2;
            anonymousClass1.L$3 = listEmptyList;
            anonymousClass1.L$4 = sFRecentCacheItem4;
            anonymousClass1.label = 3;
            if (sFRecentVerticalCacheManager.updateMaxExpireDate(pageId, anonymousClass1) != coroutine_suspended) {
                sFCacheOperation2 = sFCacheOperation3;
                sFRecentCacheItem = sFRecentCacheItem4;
                sFRecentVerticalCacheManager2 = sFRecentVerticalCacheManager;
                list3 = listEmptyList;
                List list11 = list3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
                it2 = list11.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((SFRecentCacheOperationResult) it2.next()).getItem().getUniqueId());
                }
                sFRecentVerticalCacheManager2.postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, sFRecentCacheItem != null ? sFRecentCacheItem.getPageId() : null, null, null, SFConstants.SF_REFRESH_PROGRESS, new HighOperationClassModelV2(sFCacheOperation2.getValue(), arrayList).toJson(), 12, null));
                if (sFRecentCacheItem != null) {
                    sFRecentCacheItem.getPageId();
                }
                listEmptyList = list3;
            }
            return coroutine_suspended;
        }
        function2.invoke(listEmptyList);
        return Unit.INSTANCE;
    }
}
