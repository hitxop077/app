package net.one97.storefront.mapper;

import android.content.Context;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.client.internal.ISFExtension;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFCacheManager;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003UVWB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ_\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00110\u00102\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00110\u00102\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00110\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J<\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u00110\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00110\u0010H\u0002¢\u0006\u0004\b!\u0010\u001dJ=\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b%\u0010$J=\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00120'j\b\u0012\u0004\u0012\u00020\u0012`(2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J?\u0010+\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00110\u00100\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J9\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u00100\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010,J?\u0010.\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u00110\u00100\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010,J+\u00101\u001a\u0002002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u0002002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\"2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J9\u0010;\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b09¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u00020\u0015*\u00020\u0006¢\u0006\u0004\b=\u0010>J\u0011\u0010=\u001a\u00020\u0015*\u00020\u0001¢\u0006\u0004\b=\u0010?J\u001f\u0010C\u001a\u00020\"2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\bH\u0000¢\u0006\u0004\bA\u0010BJ!\u0010F\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\bD\u0010ER\u0014\u0010G\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010HR\u0014\u0010J\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010HR\u0014\u0010K\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010HR\u0014\u0010L\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010HR\u0014\u0010M\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010HR\u0014\u0010N\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010HR\u0014\u0010O\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010HR\u0014\u0010P\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010HR\u0014\u0010Q\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010HR\u0014\u0010R\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010HR\u0014\u0010S\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010HR\u0014\u0010T\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010H¨\u0006X"}, d2 = {"Lnet/one97/storefront/mapper/SFAsyncDataSourceManager;", "", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lorg/json/JSONObject;", "config", "", "getCacheItem", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/HicDZW;", "handleVerticalFormattingSource", "(Lnet/one97/storefront/modal/sfcommon/View;Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "Lnet/one97/storefront/modal/sfcommon/Item;", "mainData", "additionalData", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "secondaryConfig", "mergeData", "(Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;Lnet/one97/storefront/modal/sfcommon/SFJsonObject;)Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "fetchAdditionalData", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/SFJsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "it", "processVerticalDataForView", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONObject;Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;)Ljava/util/List;", "processVerticalDataForCustomData", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONObject;)Ljava/util/List;", "response", "processVerticalData", "", "setDestinationDataView", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONObject;Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;)V", "setDestinationData", "verticalItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFinalList", "(Ljava/util/List;Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/View;)Ljava/util/ArrayList;", "connectWithVertical", "(Landroid/content/Context;Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/View;)Lkotlinx/coroutines/flow/HicDZW;", "connectWithVerticalForCustomData", "connectWithVerticalForView", "dummyView", "Lnet/one97/storefront/modal/SFVerticalDataModel;", "getVerticalDataModel", "(Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/modal/SFVerticalDataModel;", "getVerticalDataModelViews", "(Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/modal/SFVerticalDataModel;", "", "msg", "logMsg", "(Ljava/lang/String;)V", "Landroidx/lifecycle/ZKBAd;", "liveData", "handleExternalDataSource", "(Lnet/one97/storefront/modal/sfcommon/View;Landroid/content/Context;Lorg/json/JSONObject;Landroidx/lifecycle/ZKBAd;)V", "toSFJsonObject", "(Lorg/json/JSONObject;)Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "(Ljava/lang/Object;)Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "items", "markVerticalResolved$storefront_release", "(Ljava/util/List;)V", "markVerticalResolved", "getVerticalData$storefront_release", "(Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/View;)Ljava/lang/Object;", "getVerticalData", "CONFIG_API", "Ljava/lang/String;", "CONFIG_VERTICAL_FORMATTING", "CONFIG_VERTICAL_FETCHING", "DESTINATION_VIEWS", "SF_CACHE_MANAGER", "DESTINATION_VIEW_ITEMS", "DESTINATION_ITEMS", "DESTINATION_SUBVIEW", "STRATEGY_MERGE_START", "STRATEGY_MERGE_END", "STRATEGY_REPLACE", "DESTINATION_CUSTOM_DATA", "DESTINATION_HEADER", "Status", "Response", "VerticalData", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFAsyncDataSourceManager {
    public static final int $stable = 0;
    public static final String CONFIG_API = "api_config";
    public static final String CONFIG_VERTICAL_FETCHING = "vertical_data_fetching";
    public static final String CONFIG_VERTICAL_FORMATTING = "vertical_data_formatting";
    public static final String DESTINATION_CUSTOM_DATA = "customData";
    public static final String DESTINATION_HEADER = "header";
    public static final String DESTINATION_ITEMS = "items";
    public static final String DESTINATION_SUBVIEW = "sub_views";
    public static final String DESTINATION_VIEWS = "views";
    public static final String DESTINATION_VIEW_ITEMS = "view_items";
    public static final SFAsyncDataSourceManager INSTANCE = new SFAsyncDataSourceManager();
    public static final String SF_CACHE_MANAGER = "sf_cache_manager";
    public static final String STRATEGY_MERGE_END = "merge_end";
    public static final String STRATEGY_MERGE_START = "merge_start";
    public static final String STRATEGY_REPLACE = "replace";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "T", "", "status", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Status;", "data", "<init>", "(Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Status;Ljava/lang/Object;)V", "getStatus", "()Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Status;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Response<T> {
        public static final int $stable = 0;
        private final T data;
        private final Status status;

        public Response(Status status, T t10) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.data = t10;
        }

        public final T getData() {
            return this.data;
        }

        public final Status getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Status;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAILURE", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Status {
        SUCCESS,
        FAILURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "T", "", "listItems", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/storefront/modal/SFVerticalErrorModel;", "<init>", "(Ljava/lang/Object;Lnet/one97/storefront/modal/SFVerticalErrorModel;)V", "getListItems", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getError", "()Lnet/one97/storefront/modal/SFVerticalErrorModel;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VerticalData<T> {
        public static final int $stable = SFVerticalErrorModel.$stable;
        private final SFVerticalErrorModel error;
        private final T listItems;

        public VerticalData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public final SFVerticalErrorModel getError() {
            return this.error;
        }

        public final T getListItems() {
            return this.listItems;
        }

        public VerticalData(T t10, SFVerticalErrorModel sFVerticalErrorModel) {
            this.listItems = t10;
            this.error = sFVerticalErrorModel;
        }

        public /* synthetic */ VerticalData(Object obj, SFVerticalErrorModel sFVerticalErrorModel, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : sFVerticalErrorModel);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVertical$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/channels/JmXmcSi;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/JmXmcSi;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVertical$1", f = "SFAsyncDataSourceManager.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<JmXmcSi, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $config;
        final /* synthetic */ Context $context;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(JSONObject jSONObject, View view, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$config = jSONObject;
            this.$view = view;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4() {
            LogUtils.d("SFBaseViewHolder", "closing api channel on response");
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$config, this.$view, this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x008b A[Catch: Exception -> 0x0088, TRY_LEAVE, TryCatch #0 {Exception -> 0x0088, blocks: (B:9:0x0028, B:12:0x0035, B:14:0x0046, B:17:0x008b), top: B:26:0x0028 }] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int i11 = 1;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                String strOptString = this.$config.optString("method");
                try {
                    if (SFArtifact.isSFExtensionAvailable()) {
                        ISFExtension sfExtensionImpl = SFArtifact.getInstance().getSfExtensionImpl();
                        Intrinsics.checkNotNull(strOptString);
                        if (sfExtensionImpl.isMethodRegisteredForItemFormatting(strOptString)) {
                            ISFExtension sfExtensionImpl2 = SFArtifact.getInstance().getSfExtensionImpl();
                            SFVerticalDataModel verticalDataModel$default = SFAsyncDataSourceManager.getVerticalDataModel$default(SFAsyncDataSourceManager.INSTANCE, this.$config, this.$view, null, 4, null);
                            HashMap map = new HashMap();
                            View view = this.$view;
                            map.put("EventType", Boxing.boxInt(1));
                            HashMap map2 = new HashMap();
                            map2.put("refreshTag", view.getRefreshTag());
                            Unit unit = Unit.INSTANCE;
                            map.put("Payload", map2);
                            sfExtensionImpl2.getVerticalSFItems(strOptString, verticalDataModel$default, map, new IVerticalCallbackListener<List<? extends Item>>() { // from class: net.one97.storefront.mapper.SFAsyncDataSourceManager.connectWithVertical.1.2
                                @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                                public void onError(SFVerticalErrorModel errorModel) {
                                    Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                                    errorModel.getErrorMsg();
                                    DefaultConstructorMarker defaultConstructorMarker = null;
                                    jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, errorModel, 1, defaultConstructorMarker)));
                                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                                }

                                @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                                public void onSuccess(List<? extends Item> data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    SFAsyncDataSourceManager.INSTANCE.markVerticalResolved$storefront_release(data);
                                    jmXmcSi.eLbhX59K(new Response(Status.SUCCESS, new VerticalData(data, null, 2, 0 == true ? 1 : 0)));
                                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                                }
                            }, this.$context);
                        } else {
                            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                            Intrinsics.checkNotNull(strOptString);
                            SFVerticalDataModel verticalDataModel$default2 = SFAsyncDataSourceManager.getVerticalDataModel$default(SFAsyncDataSourceManager.INSTANCE, this.$config, this.$view, null, 4, null);
                            HashMap map3 = new HashMap();
                            View view2 = this.$view;
                            map3.put("EventType", Boxing.boxInt(1));
                            HashMap map4 = new HashMap();
                            map4.put("refreshTag", view2.getRefreshTag());
                            Unit unit2 = Unit.INSTANCE;
                            map3.put("Payload", map4);
                            communicationListener.getVerticalSFItems(strOptString, verticalDataModel$default2, map3, new IVerticalCallbackListener<List<? extends Item>>() { // from class: net.one97.storefront.mapper.SFAsyncDataSourceManager.connectWithVertical.1.4
                                @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                                public void onError(SFVerticalErrorModel errorModel) {
                                    Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                                    errorModel.getErrorMsg();
                                    DefaultConstructorMarker defaultConstructorMarker = null;
                                    jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, errorModel, 1, defaultConstructorMarker)));
                                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                                }

                                @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                                public void onSuccess(List<? extends Item> data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    SFAsyncDataSourceManager.INSTANCE.markVerticalResolved$storefront_release(data);
                                    jmXmcSi.eLbhX59K(new Response(Status.SUCCESS, new VerticalData(data, null, 2, 0 == true ? 1 : 0)));
                                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                                }
                            }, this.$context);
                        }
                    } else {
                        ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
                        Intrinsics.checkNotNull(strOptString);
                        SFVerticalDataModel verticalDataModel$default3 = SFAsyncDataSourceManager.getVerticalDataModel$default(SFAsyncDataSourceManager.INSTANCE, this.$config, this.$view, null, 4, null);
                        HashMap map5 = new HashMap();
                        View view3 = this.$view;
                        map5.put("EventType", Boxing.boxInt(1));
                        HashMap map6 = new HashMap();
                        map6.put("refreshTag", view3.getRefreshTag());
                        Unit unit3 = Unit.INSTANCE;
                        map5.put("Payload", map6);
                        communicationListener2.getVerticalSFItems(strOptString, verticalDataModel$default3, map5, new IVerticalCallbackListener<List<? extends Item>>() { // from class: net.one97.storefront.mapper.SFAsyncDataSourceManager.connectWithVertical.1.4
                            @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                            public void onError(SFVerticalErrorModel errorModel) {
                                Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                                errorModel.getErrorMsg();
                                DefaultConstructorMarker defaultConstructorMarker = null;
                                jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, errorModel, 1, defaultConstructorMarker)));
                                H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                            }

                            @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                            public void onSuccess(List<? extends Item> data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                SFAsyncDataSourceManager.INSTANCE.markVerticalResolved$storefront_release(data);
                                jmXmcSi.eLbhX59K(new Response(Status.SUCCESS, new VerticalData(data, null, 2, 0 == true ? 1 : 0)));
                                H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                            }
                        }, this.$context);
                    }
                } catch (Exception e10) {
                    e10.toString();
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, new SFVerticalErrorModel("Path parsing failed", null, null, e10, 6, null), i11, defaultConstructorMarker)));
                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                }
                Function0 function0 = new Function0() { // from class: net.one97.storefront.mapper.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SFAsyncDataSourceManager.AnonymousClass1.invokeSuspend$lambda$4();
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVerticalForCustomData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/channels/JmXmcSi;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "Lnet/one97/storefront/modal/sfcommon/View;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/JmXmcSi;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVerticalForCustomData$1", f = "SFAsyncDataSourceManager.kt", i = {}, l = {530}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27551 extends SuspendLambda implements Function2<JmXmcSi, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $config;
        final /* synthetic */ Context $context;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27551(JSONObject jSONObject, View view, Context context, Continuation<? super C27551> continuation) {
            super(2, continuation);
            this.$config = jSONObject;
            this.$view = view;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2() {
            LogUtils.d("SFBaseViewHolder", "closing api channel on response");
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C27551 c27551 = new C27551(this.$config, this.$view, this.$context, continuation);
            c27551.L$0 = obj;
            return c27551;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int i11 = 1;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                String strOptString = this.$config.optString("method");
                try {
                    HashMap map = new HashMap();
                    View view = this.$view;
                    map.put("EventType", Boxing.boxInt(1));
                    HashMap map2 = new HashMap();
                    map2.put("refreshTag", view.getRefreshTag());
                    Unit unit = Unit.INSTANCE;
                    map.put("Payload", map2);
                    IVerticalCallbackListener<View> iVerticalCallbackListener = new IVerticalCallbackListener<View>() { // from class: net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVerticalForCustomData$1$listener$1
                        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                        public void onError(SFVerticalErrorModel errorModel) {
                            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                            DefaultConstructorMarker defaultConstructorMarker = null;
                            jmXmcSi.eLbhX59K(new SFAsyncDataSourceManager.Response(SFAsyncDataSourceManager.Status.FAILURE, new SFAsyncDataSourceManager.VerticalData(defaultConstructorMarker, errorModel, 1, defaultConstructorMarker)));
                            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                        }

                        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                        public void onSuccess(View data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            jmXmcSi.eLbhX59K(new SFAsyncDataSourceManager.Response(SFAsyncDataSourceManager.Status.SUCCESS, new SFAsyncDataSourceManager.VerticalData(data, null, 2, 0 == true ? 1 : 0)));
                            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                        }
                    };
                    if (SFArtifact.isSFExtensionAvailable() && SFArtifact.getInstance().getSfExtensionImpl().isMethodRegisteredForViewFormatting(strOptString)) {
                        ISFExtension sfExtensionImpl = SFArtifact.getInstance().getSfExtensionImpl();
                        Intrinsics.checkNotNull(strOptString);
                        sfExtensionImpl.getVerticalCustomData(strOptString, SFAsyncDataSourceManager.getVerticalDataModel$default(SFAsyncDataSourceManager.INSTANCE, this.$config, this.$view, null, 4, null), map, iVerticalCallbackListener, this.$context);
                    } else {
                        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                        Intrinsics.checkNotNull(strOptString);
                        communicationListener.getVerticalCustomData(strOptString, SFAsyncDataSourceManager.getVerticalDataModel$default(SFAsyncDataSourceManager.INSTANCE, this.$config, this.$view, null, 4, null), map, iVerticalCallbackListener, this.$context);
                    }
                } catch (Exception e10) {
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, new SFVerticalErrorModel("Path parsing failed", null, null, e10, 6, null), i11, defaultConstructorMarker)));
                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                }
                Function0 function0 = new Function0() { // from class: net.one97.storefront.mapper.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SFAsyncDataSourceManager.C27551.invokeSuspend$lambda$2();
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((C27551) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVerticalForView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/channels/JmXmcSi;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "", "Lnet/one97/storefront/modal/sfcommon/View;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/JmXmcSi;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$connectWithVerticalForView$1", f = "SFAsyncDataSourceManager.kt", i = {}, l = {577}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27561 extends SuspendLambda implements Function2<JmXmcSi, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $config;
        final /* synthetic */ Context $context;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27561(JSONObject jSONObject, View view, Context context, Continuation<? super C27561> continuation) {
            super(2, continuation);
            this.$config = jSONObject;
            this.$view = view;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2() {
            LogUtils.d("SFBaseViewHolder", "closing api channel on response");
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C27561 c27561 = new C27561(this.$config, this.$view, this.$context, continuation);
            c27561.L$0 = obj;
            return c27561;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int i11 = 1;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                String strOptString = this.$config.optString("method");
                try {
                    ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                    Intrinsics.checkNotNull(strOptString);
                    SFVerticalDataModel verticalDataModelViews = SFAsyncDataSourceManager.INSTANCE.getVerticalDataModelViews(this.$config, this.$view);
                    HashMap map = new HashMap();
                    View view = this.$view;
                    map.put("EventType", Boxing.boxInt(1));
                    HashMap map2 = new HashMap();
                    map2.put("refreshTag", view.getRefreshTag());
                    Unit unit = Unit.INSTANCE;
                    map.put("Payload", map2);
                    communicationListener.getVerticalSFView(strOptString, verticalDataModelViews, map, new IVerticalCallbackListener<List<? extends View>>() { // from class: net.one97.storefront.mapper.SFAsyncDataSourceManager.connectWithVerticalForView.1.2
                        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                        public void onError(SFVerticalErrorModel errorModel) {
                            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                            DefaultConstructorMarker defaultConstructorMarker = null;
                            jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, errorModel, 1, defaultConstructorMarker)));
                            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                        }

                        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
                        public void onSuccess(List<? extends View> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            jmXmcSi.eLbhX59K(new Response(Status.SUCCESS, new VerticalData(data, null, 2, 0 == true ? 1 : 0)));
                            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                        }
                    }, this.$context);
                } catch (Exception e10) {
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    jmXmcSi.eLbhX59K(new Response(Status.FAILURE, new VerticalData(defaultConstructorMarker, new SFVerticalErrorModel("Path parsing failed", null, null, e10, 6, null), i11, defaultConstructorMarker)));
                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                }
                Function0 function0 = new Function0() { // from class: net.one97.storefront.mapper.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SFAsyncDataSourceManager.C27561.invokeSuspend$lambda$2();
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((C27561) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$fetchAdditionalData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager", f = "SFAsyncDataSourceManager.kt", i = {0}, l = {249}, m = "fetchAdditionalData", n = {"secondaryConfig"}, s = {"L$0"})
    public static final class C27571 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C27571(Continuation<? super C27571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFAsyncDataSourceManager.this.fetchAdditionalData(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$getCacheItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager", f = "SFAsyncDataSourceManager.kt", i = {0, 0, 0}, l = {109}, m = "getCacheItem", n = {"this", SFConstants.VIEW, "config"}, s = {"L$0", "L$1", "L$2"})
    public static final class C27581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C27581(Continuation<? super C27581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFAsyncDataSourceManager.this.getCacheItem(null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$handleExternalDataSource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$handleExternalDataSource$1", f = "SFAsyncDataSourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27591 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $config;
        final /* synthetic */ Context $context;
        final /* synthetic */ ZKBAd $liveData;
        final /* synthetic */ View $view;
        int label;

        /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$handleExternalDataSource$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$handleExternalDataSource$1$1", f = "SFAsyncDataSourceManager.kt", i = {0, 1, 2, 3, 4, 5}, l = {81, 84, 84, 87, 87, 89}, m = "invokeSuspend", n = {"ret", "ret", "ret", "ret", "ret", "ret"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
        public static final class C21181 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ JSONObject $config;
            final /* synthetic */ Context $context;
            final /* synthetic */ ZKBAd $liveData;
            final /* synthetic */ View $view;
            Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21181(JSONObject jSONObject, View view, Context context, ZKBAd zKBAd, Continuation<? super C21181> continuation) {
                super(2, continuation);
                this.$config = jSONObject;
                this.$view = view;
                this.$context = context;
                this.$liveData = zKBAd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C21181(this.$config, this.$view, this.$context, this.$liveData, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
            
                if (((kotlinx.coroutines.flow.HicDZW) r8).collect(r2, r7) == r1) goto L62;
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x00d5, code lost:
            
                r1 = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
            
                if (((kotlinx.coroutines.flow.HicDZW) r8).collect(r2, r7) == r1) goto L62;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.ArrayList] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    Method dump skipped, instruction units count: 352
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.mapper.SFAsyncDataSourceManager.C27591.C21181.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C21181) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27591(JSONObject jSONObject, View view, Context context, ZKBAd zKBAd, Continuation<? super C27591> continuation) {
            super(2, continuation);
            this.$config = jSONObject;
            this.$view = view;
            this.$context = context;
            this.$liveData = zKBAd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27591(this.$config, this.$view, this.$context, this.$liveData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new C21181(this.$config, this.$view, this.$context, this.$liveData, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27591) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.SFAsyncDataSourceManager$handleVerticalFormattingSource$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/JQAVH;", "", "Lnet/one97/storefront/modal/sfcommon/View;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/JQAVH;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$handleVerticalFormattingSource$2", f = "SFAsyncDataSourceManager.kt", i = {2, 2, 2, 3, 3, 3}, l = {BR.viewModel, 148, 177, 178, 181}, m = "invokeSuspend", n = {"$this$flow", "secondaryConfig", "additionalDataDeferred", "$this$flow", "secondaryConfig", "mainData"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<JQAVH, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $config;
        final /* synthetic */ Context $context;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JSONObject jSONObject, Context context, View view, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$config = jSONObject;
            this.$context = context;
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$config, this.$context, this.$view, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x010d  */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
        
            if (r1.collect(r2, r14) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a8, code lost:
        
            if (r1.collect(r2, r14) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x012e, code lost:
        
            if (r4.emit(r15, r14) == r0) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.mapper.SFAsyncDataSourceManager.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private SFAsyncDataSourceManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HicDZW connectWithVertical(Context context, JSONObject config, View view) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new AnonymousClass1(config, view, context, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HicDZW connectWithVerticalForCustomData(Context context, JSONObject config, View view) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new C27551(config, view, context, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HicDZW connectWithVerticalForView(Context context, JSONObject config, View view) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new C27561(config, view, context, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchAdditionalData(View view, JSONObject jSONObject, SFJsonObject sFJsonObject, Continuation<? super Response<VerticalData<List<Item>>>> continuation) throws JSONException {
        C27571 c27571;
        if (continuation instanceof C27571) {
            c27571 = (C27571) continuation;
            int i10 = c27571.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c27571.label = i10 - Integer.MIN_VALUE;
            } else {
                c27571 = new C27571(continuation);
            }
        } else {
            c27571 = new C27571(continuation);
        }
        Object mergedItemList = c27571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c27571.label;
        SFVerticalErrorModel sFVerticalErrorModel = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        int i12 = 1;
        if (i11 == 0) {
            ResultKt.throwOnFailure(mergedItemList);
            if (view.isCacheResponse() || sFJsonObject == null || !StringsKt.equals(SF_CACHE_MANAGER, sFJsonObject.getString(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), true) || !sFJsonObject.containsKey("method")) {
                return new Response(Status.FAILURE, new VerticalData(b11 == true ? 1 : 0, new SFVerticalErrorModel("No additional data found", null, null, null, 14, null), i12, b10 == true ? 1 : 0));
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "array");
            jSONObject2.put("source_field", "view.items");
            View view2 = new View();
            view2.setItems(new ArrayList());
            Unit unit = Unit.INSTANCE;
            SFVerticalDataModel verticalDataModel = getVerticalDataModel(jSONObject2, view, view2);
            String string = sFJsonObject.getString("method");
            SFCacheManager sfCacheManager = SFArtifact.getInstance().getSfCacheManager();
            Intrinsics.checkNotNull(string);
            String storefrontId = view.getStorefrontId();
            c27571.L$0 = sFJsonObject;
            c27571.label = 1;
            mergedItemList = sfCacheManager.getMergedItemList(string, verticalDataModel, storefrontId, c27571);
            if (mergedItemList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sFJsonObject = (SFJsonObject) c27571.L$0;
            ResultKt.throwOnFailure(mergedItemList);
        }
        List<? extends Item> list = (List) mergedItemList;
        List<Item> listFilterItems$storefront_release = RecoUtils.INSTANCE.filterItems$storefront_release(list, sFJsonObject);
        list.size();
        listFilterItems$storefront_release.size();
        return new Response(Status.SUCCESS, new VerticalData(listFilterItems$storefront_release, sFVerticalErrorModel, 2, b12 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCacheItem(View view, JSONObject jSONObject, Continuation<? super List<? extends View>> continuation) {
        C27581 c27581;
        SFAsyncDataSourceManager sFAsyncDataSourceManager;
        JSONObject jSONObject2;
        View view2;
        if (continuation instanceof C27581) {
            c27581 = (C27581) continuation;
            int i10 = c27581.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c27581.label = i10 - Integer.MIN_VALUE;
            } else {
                c27581 = new C27581(continuation);
            }
        } else {
            c27581 = new C27581(continuation);
        }
        Object mergedItemList = c27581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c27581.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(mergedItemList);
            String strOptString = jSONObject.optString("method");
            SFCacheManager sfCacheManager = SFArtifact.getInstance().getSfCacheManager();
            Intrinsics.checkNotNull(strOptString);
            SFVerticalDataModel verticalDataModel$default = getVerticalDataModel$default(this, jSONObject, view, null, 4, null);
            String storefrontId = view.getStorefrontId();
            c27581.L$0 = this;
            c27581.L$1 = view;
            c27581.L$2 = jSONObject;
            c27581.label = 1;
            mergedItemList = sfCacheManager.getMergedItemList(strOptString, verticalDataModel$default, storefrontId, c27581);
            if (mergedItemList == coroutine_suspended) {
                return coroutine_suspended;
            }
            sFAsyncDataSourceManager = this;
            jSONObject2 = jSONObject;
            view2 = view;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject2 = (JSONObject) c27581.L$2;
            view2 = (View) c27581.L$1;
            sFAsyncDataSourceManager = (SFAsyncDataSourceManager) c27581.L$0;
            ResultKt.throwOnFailure(mergedItemList);
        }
        return sFAsyncDataSourceManager.processVerticalData(view2, jSONObject2, new Response<>(Status.SUCCESS, new VerticalData(RecoUtils.INSTANCE.filterItems$storefront_release((List) mergedItemList, sFAsyncDataSourceManager.toSFJsonObject(jSONObject2)), null, 2, 0 == true ? 1 : 0)));
    }

    private final ArrayList<Item> getFinalList(List<? extends Item> verticalItems, JSONObject config, View view) {
        String strOptString = config.optString("strategy");
        ArrayList<Item> arrayList = new ArrayList<>();
        if (StringsKt.equals(STRATEGY_MERGE_START, strOptString, true)) {
            arrayList.addAll(verticalItems);
            Object obj = view.getStateMap().get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Collection<net.one97.storefront.modal.sfcommon.Item>");
            arrayList.addAll((Collection) obj);
            return arrayList;
        }
        if (!StringsKt.equals(STRATEGY_MERGE_END, strOptString, true)) {
            arrayList.addAll(verticalItems);
            return arrayList;
        }
        Object obj2 = view.getStateMap().get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Collection<net.one97.storefront.modal.sfcommon.Item>");
        arrayList.addAll((Collection) obj2);
        arrayList.addAll(verticalItems);
        return arrayList;
    }

    private final SFVerticalDataModel getVerticalDataModel(JSONObject config, View view, View dummyView) {
        SFJsonObject sFJsonObject;
        if (dummyView == null) {
            dummyView = view;
        }
        Object verticalData$storefront_release = getVerticalData$storefront_release(config, dummyView);
        String strOptString = config.optString("type");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Object obj = view.getStateMap().get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
        Properties properties = view.getProperties();
        if (properties == null || (sFJsonObject = properties.getVerticalProperties()) == null) {
            sFJsonObject = new SFJsonObject();
        }
        return new SFVerticalDataModel(verticalData$storefront_release, strOptString, obj, sFJsonObject, view);
    }

    public static /* synthetic */ SFVerticalDataModel getVerticalDataModel$default(SFAsyncDataSourceManager sFAsyncDataSourceManager, JSONObject jSONObject, View view, View view2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            view2 = null;
        }
        return sFAsyncDataSourceManager.getVerticalDataModel(jSONObject, view, view2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SFVerticalDataModel getVerticalDataModelViews(JSONObject config, View view) {
        SFJsonObject sFJsonObject;
        Object verticalData$storefront_release = getVerticalData$storefront_release(config, view);
        String strOptString = config.optString("type");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Object obj = view.getStateMap().get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
        Properties properties = view.getProperties();
        if (properties == null || (sFJsonObject = properties.getVerticalProperties()) == null) {
            sFJsonObject = new SFJsonObject();
        }
        return new SFVerticalDataModel(verticalData$storefront_release, strOptString, obj, sFJsonObject, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleVerticalFormattingSource(View view, Context context, JSONObject jSONObject, Continuation<? super HicDZW> continuation) {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new AnonymousClass2(jSONObject, context, view, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Response<VerticalData<List<Item>>> mergeData(Response<VerticalData<List<Item>>> mainData, Response<VerticalData<List<Item>>> additionalData, SFJsonObject secondaryConfig) {
        ArrayList arrayList = new ArrayList();
        Status status = additionalData.getStatus();
        Status status2 = Status.SUCCESS;
        SFVerticalErrorModel sFVerticalErrorModel = null;
        byte b10 = 0;
        if (status == status2) {
            List<Item> listItems = additionalData.getData().getListItems();
            Integer numValueOf = listItems != null ? Integer.valueOf(listItems.size()) : null;
            List<Item> listItems2 = mainData.getData().getListItems();
            logMsg("additional data is success going to add " + numValueOf + " items to main data sie = " + (listItems2 != null ? Integer.valueOf(listItems2.size()) : null));
            if (StringsKt.equals(STRATEGY_MERGE_END, secondaryConfig != null ? secondaryConfig.getString("strategy") : null, true)) {
                List<Item> listItems3 = mainData.getData().getListItems();
                if (listItems3 != null) {
                    arrayList.addAll(listItems3);
                }
                List<Item> listItems4 = additionalData.getData().getListItems();
                if (listItems4 != null) {
                    arrayList.addAll(listItems4);
                }
            } else {
                List<Item> listItems5 = additionalData.getData().getListItems();
                if (listItems5 != null) {
                    arrayList.addAll(listItems5);
                }
                List<Item> listItems6 = mainData.getData().getListItems();
                if (listItems6 != null) {
                    arrayList.addAll(listItems6);
                }
            }
        } else {
            List<Item> listItems7 = mainData.getData().getListItems();
            if (listItems7 != null) {
                arrayList.addAll(listItems7);
            }
            logMsg("additional data is failure returning " + arrayList.size() + " items from main data");
        }
        if (mainData.getStatus() != status2 && additionalData.getStatus() != status2) {
            status2 = Status.FAILURE;
        }
        return new Response<>(status2, new VerticalData(arrayList, sFVerticalErrorModel, 2, b10 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<View> processVerticalData(View view, JSONObject config, Response<VerticalData<List<Item>>> response) {
        INSTANCE.setDestinationData(view, config, response);
        return CollectionsKt.listOf(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<View> processVerticalDataForCustomData(View view, JSONObject config) {
        setDestinationData$default(INSTANCE, view, config, null, 4, null);
        return CollectionsKt.listOf(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<View> processVerticalDataForView(View view, JSONObject config, Response<VerticalData<List<View>>> it2) {
        INSTANCE.setDestinationDataView(view, config, it2);
        return CollectionsKt.listOf(view);
    }

    private final void setDestinationData(View view, JSONObject config, Response<VerticalData<List<Item>>> response) {
        ArrayList arrayList = new ArrayList();
        if (response != null) {
            if (StringsKt.equals(DESTINATION_VIEW_ITEMS, config.optString(SFConstants.DESTINATION_FIELD), true)) {
                if (response.getStatus() == Status.SUCCESS) {
                    List<Item> listItems = response.getData().getListItems();
                    if (listItems != null) {
                        arrayList.addAll(INSTANCE.getFinalList(listItems, config, view));
                    }
                    view.setmViewItems(arrayList);
                }
            } else if (StringsKt.equals("items", config.optString(SFConstants.DESTINATION_FIELD), true) && response.getStatus() == Status.SUCCESS) {
                List<Item> listItems2 = response.getData().getListItems();
                if (listItems2 != null) {
                    arrayList.addAll(INSTANCE.getFinalList(listItems2, config, view));
                }
                view.setItems(arrayList);
            }
            HashMap<Object, Object> stateMap = view.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.CONFIG_RESPONSE_STATUS, response.getStatus());
        }
        view.setItemData(view.isCacheResponse());
        HashMap<Object, Object> stateMap2 = view.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
        stateMap2.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setDestinationData$default(SFAsyncDataSourceManager sFAsyncDataSourceManager, View view, JSONObject jSONObject, Response response, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            response = null;
        }
        sFAsyncDataSourceManager.setDestinationData(view, jSONObject, response);
    }

    private final void setDestinationDataView(View view, JSONObject config, Response<VerticalData<List<View>>> response) {
        ArrayList<View> arrayList = new ArrayList<>();
        if (response != null) {
            if (StringsKt.equals(DESTINATION_VIEWS, config.optString(SFConstants.DESTINATION_FIELD), true) && response.getStatus() == Status.SUCCESS) {
                List<View> listItems = response.getData().getListItems();
                if (listItems != null) {
                    arrayList.addAll(listItems);
                }
                view.setSubViews(arrayList);
            }
            view.setItemData(view.isCacheResponse());
            HashMap<Object, Object> stateMap = view.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setDestinationDataView$default(SFAsyncDataSourceManager sFAsyncDataSourceManager, View view, JSONObject jSONObject, Response response, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            response = null;
        }
        sFAsyncDataSourceManager.setDestinationDataView(view, jSONObject, response);
    }

    public final Object getVerticalData$storefront_release(JSONObject config, View view) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(view, "view");
        String strOptString = config.optString("source_field");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strOptString, new String[]{"."}, false, 0, 6, (Object) null);
        if (view.getPageMeta() == null) {
            return null;
        }
        SFJsonObject pageMeta = view.getPageMeta();
        Intrinsics.checkNotNull(pageMeta, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        JSONObject jSONObject = new JSONObject(pageMeta);
        int i10 = 1;
        int size = listSplit$default.size() - 1;
        if (1 <= size) {
            while (i10 != size) {
                jSONObject = jSONObject != null ? jSONObject.optJSONObject((String) listSplit$default.get(i10)) : null;
                if (i10 != size) {
                    i10++;
                }
            }
            if (jSONObject != null) {
                return jSONObject.opt((String) listSplit$default.get(i10));
            }
            return null;
        }
        return jSONObject;
    }

    public final void handleExternalDataSource(View view, Context context, JSONObject config, ZKBAd liveData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        LogUtils.d("handleExternalDataSource", "Enter : " + Thread.currentThread());
        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new C27591(config, view, context, liveData, null), 3, null);
        LogUtils.d("handleExternalDataSource", "Exit : " + Thread.currentThread());
    }

    public final void markVerticalResolved$storefront_release(List<? extends Item> items) {
        if (items != null) {
            for (Item item : items) {
                if (item != null) {
                    item.setVerticalResolved(true);
                }
            }
        }
    }

    public final SFJsonObject toSFJsonObject(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        SFJsonObject sFJsonObject = new SFJsonObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj == null) {
                obj = new Object();
            }
            sFJsonObject.put(next, obj);
        }
        return sFJsonObject;
    }

    public final SFJsonObject toSFJsonObject(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Map) {
            SFJsonObject sFJsonObject = new SFJsonObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                String strValueOf = String.valueOf(key);
                if (value == null) {
                    value = new Object();
                }
                sFJsonObject.put(strValueOf, value);
            }
            return sFJsonObject;
        }
        return new SFJsonObject();
    }

    private final void logMsg(String msg) {
    }
}
