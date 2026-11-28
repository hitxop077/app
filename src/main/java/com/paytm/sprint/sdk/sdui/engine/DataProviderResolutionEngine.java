package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.delegates.DataProviderPayload;
import com.paytm.sprint.sdk.delegates.DataProviderPayloadKt;
import com.paytm.sprint.sdk.delegates.DataProviderRegistry;
import com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream;
import com.paytm.sprint.sdk.delegates.SprintDataProvider;
import com.paytm.sprint.sdk.network.HttpMethod;
import com.paytm.sprint.sdk.network.NetworkManager;
import com.paytm.sprint.sdk.network.NetworkRequest;
import com.paytm.sprint.sdk.network.NetworkResponse;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.sdui.jql.JQLUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\u001aJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J(\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u0004\u0018\u00010(2\b\u0010'\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b)\u0010*JR\u00101\u001a\u00020\u00152\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+2\u0006\u0010-\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010\u00152\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b1\u00102JZ\u00106\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\r052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+2\b\u00103\u001a\u0004\u0018\u00010\u00152\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b8\u00109J`\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0>2\u0006\u0010\n\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040:2\b\u0010<\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0004\b?\u0010@JX\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0>2\u0006\u0010\n\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0014\u001a\u00020\u00122\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040:2\b\u0010<\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u0004\u0018\u00010C2\u0006\u0010I\u001a\u00020H2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010KJ%\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040:*\u00020H2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bL\u0010MJ\u001d\u0010O\u001a\u00020C2\u0006\u0010N\u001a\u00020C2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\u00020C2\u0006\u0010Q\u001a\u00020C2\u0006\u0010R\u001a\u00020C¢\u0006\u0004\bS\u0010TJX\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000b0>2\u0006\u0010\n\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040:2\b\u0010<\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0004\bU\u0010BJ\u001d\u0010V\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bV\u0010WJ\u001d\u0010X\u001a\u00020\u00042\u0006\u0010N\u001a\u00020C2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderResolutionEngine;", "", "<init>", "()V", "", "reason", "", "logIgnoredReactiveStream", "(Ljava/lang/String;)V", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "source", "Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;", "payload", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "gatedReactiveStream", "(Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;)Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "config", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "rootBind", "Lkotlinx/serialization/json/JsonElement;", "emittedMergeJson", "applyReactiveSingleSourceEmission", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlinx/serialization/json/JsonElement;)V", "resolveInitialData", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lkotlinx/serialization/json/JsonElement;", "storeAt", "existingMergedAtStoreAt", "(Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "", "shouldImmediateSeedRawItems", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Z", "buildCachedResult", "extractRawInputItems", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lkotlinx/serialization/json/JsonElement;", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderResolveOutcome;", "resolveAllSources", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "element", "Lkotlinx/serialization/json/JsonArray;", "extractItemsArray", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;", "", "sources", "inputItems", "fullInput", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "platformContext", "resolveWithFilters", "(Ljava/util/List;Lkotlinx/serialization/json/JsonArray;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/platform/PlatformContext;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolvedInput", "resolvedConfig", "Lkotlin/Pair;", "resolveWithoutFilters", "(Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/platform/PlatformContext;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveSourcePayload", "(Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lkotlinx/serialization/json/JsonElement;", "", "args", "input", "sourceJson", "Lcom/paytm/sprint/sdk/ResponseResult;", "fetchSource", "(Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Lcom/paytm/sprint/sdk/platform/PlatformContext;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLocalThenGlobal", "(Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Lcom/paytm/sprint/sdk/platform/PlatformContext;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "effectiveApiConfig", "(Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "apiCacheSignature", "(Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Ljava/lang/String;", "Lkotlinx/serialization/json/JsonObject;", "obj", "apiConfigFromDataJsonObject", "(Lkotlinx/serialization/json/JsonObject;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "toStringKeyMap", "(Lkotlinx/serialization/json/JsonObject;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Ljava/util/Map;", "api", "overlayInlineApiTemplates", "(Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "data", "layout", "mergeApiDataWithLayoutOverlay", "(Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;)Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "executeApiSource", "resolveJsonTemplates", "(Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Lkotlinx/serialization/json/JsonElement;", "buildApiRequestSignature", "(Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Ljava/lang/String;", "LDb/AAnYcst;", "apiJson", "LDb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataProviderResolutionEngine {
    public static final DataProviderResolutionEngine INSTANCE = new DataProviderResolutionEngine();
    private static final Db.AAnYcst apiJson = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.U080F
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return DataProviderResolutionEngine.apiJson$lambda$23((Db.N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$executeApiSource$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine", f = "DataProviderResolutionEngine.kt", i = {0}, l = {571}, m = "executeApiSource", n = {"api"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataProviderResolutionEngine.this.executeApiSource(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$fetchLocalThenGlobal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine", f = "DataProviderResolutionEngine.kt", i = {}, l = {431, 436}, m = "fetchLocalThenGlobal", n = {}, s = {})
    public static final class C25031 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C25031(Continuation<? super C25031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataProviderResolutionEngine.this.fetchLocalThenGlobal(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$resolveAllSources$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine", f = "DataProviderResolutionEngine.kt", i = {0, 1}, l = {211, p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY}, m = "resolveAllSources", n = {"config", "config"}, s = {"L$0", "L$0"})
    public static final class C25041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C25041(Continuation<? super C25041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataProviderResolutionEngine.this.resolveAllSources(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$resolveWithFilters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine", f = "DataProviderResolutionEngine.kt", i = {0, 0, 0}, l = {243}, m = "resolveWithFilters", n = {"sources", "inputItems", "unclaimedItems"}, s = {"L$0", "L$1", "L$2"})
    public static final class C25051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C25051(Continuation<? super C25051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataProviderResolutionEngine.this.resolveWithFilters(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$resolveWithoutFilters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine", f = "DataProviderResolutionEngine.kt", i = {0, 0, 0, 0, 0, 0, 1}, l = {304, 331}, m = "resolveWithoutFilters", n = {"this", "bindValue", p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "localScopeId", "storeAt", "source", "sources"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
    public static final class C25061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C25061(Continuation<? super C25061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataProviderResolutionEngine.this.resolveWithoutFilters(null, null, null, null, null, null, this);
        }
    }

    private DataProviderResolutionEngine() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit apiJson$lambda$23(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildApiRequestSignature$lambda$35(BindsValue bindsValue, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return ((String) pair.component1()) + p497q7.SFMiYa.EQUAL_TO + bindsValue.resolveString((String) pair.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildApiRequestSignature$lambda$37(BindsValue bindsValue, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return ((String) pair.component1()) + p497q7.SFMiYa.EQUAL_TO + bindsValue.resolveString((String) pair.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataProviderPayload executeApiSource$lambda$31(ApiRequestConfig apiRequestConfig, NetworkResponse resp) {
        JsonElement jsonElementELbhX59K;
        Intrinsics.checkNotNullParameter(resp, "resp");
        try {
            jsonElementELbhX59K = apiJson.oZ7qYn(resp.getBody());
        } catch (Exception unused) {
            jsonElementELbhX59K = Db.JQAVH.eLbhX59K(resp.getBody());
        }
        String responsePath = apiRequestConfig.getResponsePath();
        if (responsePath != null) {
            if (StringsKt.isBlank(responsePath)) {
                responsePath = null;
            }
            if (responsePath != null) {
                Object objResolve = JQLUtils.INSTANCE.resolve(jsonElementELbhX59K, responsePath, null);
                JsonElement jsonElement = objResolve instanceof JsonElement ? (JsonElement) objResolve : null;
                if (jsonElement == null) {
                    jsonElement = jsonElementELbhX59K;
                }
                if (jsonElement != null) {
                    jsonElementELbhX59K = jsonElement;
                }
            }
        }
        return DataProviderPayloadKt.toDataProviderPayload$default(jsonElementELbhX59K, null, 1, null);
    }

    private final PlatformReactiveJsonStream gatedReactiveStream(DataProviderSourceConfig source, DataProviderPayload payload) {
        if ((payload != null ? payload.getReactive() : null) == null) {
            return null;
        }
        String lowerCase = source.getDatasourceType().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, DataProviderConfigKt.DATASOURCE_TYPE_LOCAL) || Intrinsics.areEqual(lowerCase, DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL)) {
            DataProviderFilter filter = source.getFilter();
            if (filter == null || filter.getValues().isEmpty()) {
                return payload.getReactive();
            }
            logIgnoredReactiveStream("non-empty per-source filter");
            return null;
        }
        logIgnoredReactiveStream("datasource_type=" + lowerCase + " (only local/global support reactive in v1)");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logIgnoredReactiveStream(String reason) {
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "DataProviderResolutionEngine", "ignoring reactive stream (" + reason + ")");
        }
    }

    public final String apiCacheSignature(DataProviderSourceConfig source, BindsValue bindValue) {
        ApiRequestConfig apiRequestConfigEffectiveApiConfig;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (!StringsKt.equals(source.getDatasourceType(), "api", true) || (apiRequestConfigEffectiveApiConfig = effectiveApiConfig(source, bindValue)) == null) {
            return null;
        }
        return INSTANCE.buildApiRequestSignature(apiRequestConfigEffectiveApiConfig, bindValue);
    }

    public final ApiRequestConfig apiConfigFromDataJsonObject(JsonObject obj, BindsValue bindValue) {
        String strDUI84;
        Map<String, String> mapEmptyMap;
        Map<String, String> mapEmptyMap2;
        String strDUI85;
        String strDUI86;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Object obj2 = obj.get("url");
        String strResolveString = null;
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitive)) == null) {
            return null;
        }
        String string = StringsKt.trim((CharSequence) bindValue.resolveString(strDUI84)).toString();
        if (StringsKt.isBlank(string)) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("httpMethod");
        if (jsonElement == null) {
            jsonElement = (JsonElement) obj.get("method");
        }
        String str = "GET";
        if (jsonElement instanceof JsonPrimitive) {
            String strDUI87 = Db.JQAVH.dUI84((JsonPrimitive) jsonElement);
            if (strDUI87 == null) {
                strDUI87 = "GET";
            }
            String strResolveString2 = bindValue.resolveString(strDUI87);
            if (!StringsKt.isBlank(strResolveString2)) {
                str = strResolveString2;
            }
        }
        String str2 = str;
        Object obj3 = obj.get("headers");
        JsonObject jsonObject = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject == null || (mapEmptyMap = toStringKeyMap(jsonObject, bindValue)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map<String, String> map = mapEmptyMap;
        Object obj4 = obj.get("queryParams");
        JsonObject jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        if (jsonObject2 == null || (mapEmptyMap2 = toStringKeyMap(jsonObject2, bindValue)) == null) {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        Map<String, String> map2 = mapEmptyMap2;
        JsonElement jsonElement2 = (JsonElement) obj.get(ScanNPayPaymentsConstants.BODY);
        JsonElement jsonElementResolveJsonTemplates = jsonElement2 != null ? INSTANCE.resolveJsonTemplates(jsonElement2, bindValue) : null;
        Object obj5 = obj.get("timeoutMs");
        JsonPrimitive jsonPrimitive2 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        Long longOrNull = (jsonPrimitive2 == null || (strDUI86 = Db.JQAVH.dUI84(jsonPrimitive2)) == null) ? null : StringsKt.toLongOrNull(strDUI86);
        Object obj6 = obj.get("responsePath");
        JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
        if (jsonPrimitive3 != null && (strDUI85 = Db.JQAVH.dUI84(jsonPrimitive3)) != null) {
            strResolveString = bindValue.resolveString(strDUI85);
        }
        return new ApiRequestConfig(string, str2, map, map2, jsonElementResolveJsonTemplates, longOrNull, strResolveString);
    }

    public final void applyReactiveSingleSourceEmission(ResolvedDataProviderConfig config, BindsValue bindValue, BindsValue rootBind, JsonElement emittedMergeJson) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(rootBind, "rootBind");
        Intrinsics.checkNotNullParameter(emittedMergeJson, "emittedMergeJson");
        if (config.getSources().size() != 1) {
            return;
        }
        DataProviderSourceConfig dataProviderSourceConfig = (DataProviderSourceConfig) CollectionsKt.first((List) config.getSources());
        rootBind.getDataProviderCache().put(dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), emittedMergeJson, dataProviderSourceConfig.getDatasourceType(), rootBind.getLocalDataProviderScopeId(), apiCacheSignature(dataProviderSourceConfig, bindValue));
    }

    public final String buildApiRequestSignature(ApiRequestConfig api, final BindsValue bindValue) {
        String string;
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        String string2 = StringsKt.trim((CharSequence) bindValue.resolveString(api.getUrl())).toString();
        String upperCase = StringsKt.trim((CharSequence) api.getHttpMethod()).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sortedWith(MapsKt.toList(api.getHeaders()), new Comparator() { // from class: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$buildApiRequestSignature$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues((String) ((Pair) t10).getFirst(), (String) ((Pair) t11).getFirst());
            }
        }), "&", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataProviderResolutionEngine.buildApiRequestSignature$lambda$35(bindValue, (Pair) obj);
            }
        }, 30, null);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.sortedWith(MapsKt.toList(api.getQueryParams()), new Comparator() { // from class: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$buildApiRequestSignature$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues((String) ((Pair) t10).getFirst(), (String) ((Pair) t11).getFirst());
            }
        }), "&", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataProviderResolutionEngine.buildApiRequestSignature$lambda$37(bindValue, (Pair) obj);
            }
        }, 30, null);
        JsonElement body = api.getBody();
        if (body == null || (string = INSTANCE.resolveJsonTemplates(body, bindValue).toString()) == null) {
            string = "";
        }
        String responsePath = api.getResponsePath();
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{upperCase, string2, strJoinToString$default, strJoinToString$default2, string, responsePath == null ? "" : responsePath}), "|", null, null, 0, null, null, 62, null);
    }

    public final JsonElement buildCachedResult(ResolvedDataProviderConfig config, BindsValue bindValue, BindsValue rootBind) {
        JsonArray jsonArray;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(rootBind, "rootBind");
        DataProviderCache dataProviderCache = rootBind.getDataProviderCache();
        String localDataProviderScopeId = rootBind.getLocalDataProviderScopeId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DataProviderSourceConfig dataProviderSourceConfig : config.getSources()) {
            JsonElement jsonElement = dataProviderCache.get(dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), localDataProviderScopeId, apiCacheSignature(dataProviderSourceConfig, bindValue));
            if (jsonElement != null) {
                linkedHashMap.put(dataProviderSourceConfig, jsonElement);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        JsonElement jsonElementExtractRawInputItems = extractRawInputItems(config, bindValue);
        boolean z10 = jsonElementExtractRawInputItems instanceof JsonArray;
        if (!z10 || (jsonArray = DataProviderMergeEngine.INSTANCE.splitItemsByFilter((JsonArray) jsonElementExtractRawInputItems, config.getSources()).get(null)) == null) {
            jsonArray = new JsonArray(CollectionsKt.emptyList());
        }
        return DataProviderMergeEngine.INSTANCE.mergeResults(linkedHashMap, jsonArray, z10 ? (JsonArray) jsonElementExtractRawInputItems : null, config.getSources());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    public final ApiRequestConfig effectiveApiConfig(DataProviderSourceConfig source, BindsValue bindValue) {
        ApiRequestConfig apiRequestConfigApiConfigFromDataJsonObject;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (!StringsKt.equals(source.getDatasourceType(), "api", true)) {
            return null;
        }
        String apiTemplate = source.getApiTemplate();
        if (apiTemplate != null) {
            JsonElement jsonElementResolveToJsonElement = bindValue.resolveToJsonElement(StringsKt.trim((CharSequence) apiTemplate).toString());
            JsonObject jsonObject = jsonElementResolveToJsonElement instanceof JsonObject ? (JsonObject) jsonElementResolveToJsonElement : null;
            if (jsonObject != null) {
                apiRequestConfigApiConfigFromDataJsonObject = INSTANCE.apiConfigFromDataJsonObject(jsonObject, bindValue);
            } else {
                apiRequestConfigApiConfigFromDataJsonObject = null;
            }
        } else {
            apiRequestConfigApiConfigFromDataJsonObject = null;
        }
        ApiRequestConfig api = source.getApi();
        ApiRequestConfig apiRequestConfigOverlayInlineApiTemplates = api != null ? INSTANCE.overlayInlineApiTemplates(api, bindValue) : null;
        if (apiRequestConfigApiConfigFromDataJsonObject != null && apiRequestConfigOverlayInlineApiTemplates != null) {
            return mergeApiDataWithLayoutOverlay(apiRequestConfigApiConfigFromDataJsonObject, apiRequestConfigOverlayInlineApiTemplates);
        }
        if (apiRequestConfigApiConfigFromDataJsonObject != null) {
            return apiRequestConfigApiConfigFromDataJsonObject;
        }
        if (apiRequestConfigOverlayInlineApiTemplates == null) {
            return null;
        }
        return apiRequestConfigOverlayInlineApiTemplates;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeApiSource(DataProviderSourceConfig dataProviderSourceConfig, PlatformContext platformContext, BindsValue bindsValue, Map<String, String> map, JsonElement jsonElement, JsonElement jsonElement2, Continuation<? super ResponseResult<DataProviderPayload>> continuation) {
        AnonymousClass1 anonymousClass1;
        final ApiRequestConfig apiRequestConfig;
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
            ApiRequestConfig apiRequestConfigEffectiveApiConfig = effectiveApiConfig(dataProviderSourceConfig, bindsValue);
            if (apiRequestConfigEffectiveApiConfig == null) {
                return ResponseResult.INSTANCE.failure(new IllegalArgumentException("datasource_type=api requires inline 'api' and/or 'apiTemplate' (data JSON) for key='" + dataProviderSourceConfig.getKey() + "' method='" + dataProviderSourceConfig.getMethod() + "'"));
            }
            String string = StringsKt.trim((CharSequence) bindsValue.resolveString(apiRequestConfigEffectiveApiConfig.getUrl())).toString();
            if (StringsKt.isBlank(string)) {
                return ResponseResult.INSTANCE.failure(new IllegalArgumentException("api.url resolved blank"));
            }
            Map<String, String> headers = apiRequestConfigEffectiveApiConfig.getHeaders();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
            Iterator<T> it2 = headers.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), bindsValue.resolveString((String) entry.getValue()));
            }
            Map<String, String> queryParams = apiRequestConfigEffectiveApiConfig.getQueryParams();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(queryParams.size()));
            Iterator<T> it3 = queryParams.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                linkedHashMap2.put(entry2.getKey(), bindsValue.resolveString((String) entry2.getValue()));
            }
            JsonElement body = apiRequestConfigEffectiveApiConfig.getBody();
            String string2 = null;
            JsonElement jsonElementResolveJsonTemplates = body != null ? INSTANCE.resolveJsonTemplates(body, bindsValue) : null;
            if (jsonElementResolveJsonTemplates != null && !Intrinsics.areEqual(jsonElementResolveJsonTemplates, JsonNull.INSTANCE)) {
                if (jsonElementResolveJsonTemplates instanceof JsonPrimitive) {
                    JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementResolveJsonTemplates;
                    string2 = Db.JQAVH.dUI84(jsonPrimitive);
                    if (string2 == null) {
                        string2 = jsonPrimitive.toString();
                    }
                } else {
                    string2 = jsonElementResolveJsonTemplates.toString();
                }
            }
            NetworkRequest.Builder builderUrl = NetworkRequest.INSTANCE.builder().url(string);
            String httpMethod = apiRequestConfigEffectiveApiConfig.getHttpMethod();
            if (StringsKt.isBlank(httpMethod)) {
                httpMethod = "GET";
            }
            String upperCase = httpMethod.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            NetworkRequest.Builder builderBody = builderUrl.method(HttpMethod.valueOf(upperCase)).headers(linkedHashMap).queryParams(linkedHashMap2).body(string2);
            Long timeoutMs = apiRequestConfigEffectiveApiConfig.getTimeoutMs();
            if (timeoutMs != null) {
                builderBody.timeout(timeoutMs.longValue());
            }
            NetworkManager networkManager = NetworkManager.INSTANCE;
            NetworkRequest networkRequestBuild = builderBody.build();
            anonymousClass1.L$0 = apiRequestConfigEffectiveApiConfig;
            anonymousClass1.label = 1;
            Object objExecute = networkManager.execute(networkRequestBuild, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objExecute;
            apiRequestConfig = apiRequestConfigEffectiveApiConfig;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            apiRequestConfig = (ApiRequestConfig) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return ((ResponseResult) obj).map(new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DataProviderResolutionEngine.executeApiSource$lambda$31(apiRequestConfig, (NetworkResponse) obj2);
            }
        });
    }

    public final JsonElement existingMergedAtStoreAt(BindsValue rootBind, String storeAt) {
        Intrinsics.checkNotNullParameter(rootBind, "rootBind");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        JsonElement jsonRoot = rootBind.getJsonRoot();
        if (jsonRoot == null) {
            return null;
        }
        Object objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, storeAt, null);
        JsonElement jsonElement = objResolve instanceof JsonElement ? (JsonElement) objResolve : null;
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement instanceof JsonArray) {
            if (((Collection) jsonElement).isEmpty()) {
                return null;
            }
            return (JsonArray) jsonElement;
        }
        if (jsonElement instanceof JsonObject) {
            if (((Map) jsonElement).isEmpty()) {
                return null;
            }
            return (JsonObject) jsonElement;
        }
        if (Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return null;
        }
        return jsonElement;
    }

    public final JsonArray extractItemsArray(JsonElement element) {
        if (element instanceof JsonArray) {
            return (JsonArray) element;
        }
        return null;
    }

    public final JsonElement extractRawInputItems(ResolvedDataProviderConfig config, BindsValue bindValue) {
        Object next;
        String input;
        JsonElement jsonElementResolveToJsonElement;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Iterator<T> it2 = config.getSources().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((DataProviderSourceConfig) next).getInput() == null);
        DataProviderSourceConfig dataProviderSourceConfig = (DataProviderSourceConfig) next;
        if (dataProviderSourceConfig == null || (input = dataProviderSourceConfig.getInput()) == null || (jsonElementResolveToJsonElement = bindValue.resolveToJsonElement(input)) == null) {
            return null;
        }
        JsonArray jsonArrayExtractItemsArray = extractItemsArray(jsonElementResolveToJsonElement);
        return jsonArrayExtractItemsArray != null ? jsonArrayExtractItemsArray : jsonElementResolveToJsonElement;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object fetchLocalThenGlobal(DataProviderSourceConfig dataProviderSourceConfig, PlatformContext platformContext, BindsValue bindsValue, Map<String, String> map, JsonElement jsonElement, JsonElement jsonElement2, Continuation<? super ResponseResult<DataProviderPayload>> continuation) {
        C25031 c25031;
        Map<String, Function5<PlatformContext, Map<String, String>, JsonElement, JsonElement, Continuation<? super ResponseResult<DataProviderPayload>>, Object>> methodHandlers;
        if (continuation instanceof C25031) {
            c25031 = (C25031) continuation;
            int i10 = c25031.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25031.label = i10 - Integer.MIN_VALUE;
            } else {
                c25031 = new C25031(continuation);
            }
        } else {
            c25031 = new C25031(continuation);
        }
        C25031 c25032 = c25031;
        Object objInvoke = c25032.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25032.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                SprintDataProvider localDataProvider = bindsValue.getLocalDataProvider(dataProviderSourceConfig.getKey());
                Function5 function5 = (localDataProvider == null || (methodHandlers = localDataProvider.getMethodHandlers()) == null) ? null : methodHandlers.get(dataProviderSourceConfig.getMethod());
                if (function5 != null) {
                    c25032.label = 1;
                    objInvoke = function5.invoke(platformContext, map, jsonElement, jsonElement2, c25032);
                    if (objInvoke == coroutine_suspended) {
                    }
                } else {
                    DataProviderRegistry dataProviderRegistry = DataProviderRegistry.INSTANCE;
                    String key = dataProviderSourceConfig.getKey();
                    String method = dataProviderSourceConfig.getMethod();
                    c25032.label = 2;
                    Object objFetch = dataProviderRegistry.fetch(platformContext, key, method, map, jsonElement, jsonElement2, c25032);
                    if (objFetch != coroutine_suspended) {
                        return objFetch;
                    }
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
                return objInvoke;
            }
            ResultKt.throwOnFailure(objInvoke);
            return (ResponseResult) objInvoke;
        } catch (Exception e10) {
            return ResponseResult.INSTANCE.failure(e10);
        }
    }

    public final Object fetchSource(DataProviderSourceConfig dataProviderSourceConfig, PlatformContext platformContext, BindsValue bindsValue, BindsValue bindsValue2, Map<String, String> map, JsonElement jsonElement, JsonElement jsonElement2, Continuation<? super ResponseResult<DataProviderPayload>> continuation) {
        String lowerCase = dataProviderSourceConfig.getDatasourceType().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, DataProviderConfigKt.DATASOURCE_TYPE_LOCAL)) {
            return fetchLocalThenGlobal(dataProviderSourceConfig, platformContext, bindsValue2, map, jsonElement, jsonElement2, continuation);
        }
        return Intrinsics.areEqual(lowerCase, "api") ? executeApiSource(dataProviderSourceConfig, platformContext, bindsValue, map, jsonElement, jsonElement2, continuation) : DataProviderRegistry.INSTANCE.fetch(platformContext, dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), map, jsonElement, jsonElement2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    public final ApiRequestConfig mergeApiDataWithLayoutOverlay(ApiRequestConfig data, ApiRequestConfig layout) {
        String responsePath;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(layout, "layout");
        String url = layout.getUrl();
        if (StringsKt.isBlank(url)) {
            url = null;
        }
        if (url == null) {
            url = data.getUrl();
        }
        String str = url;
        String httpMethod = layout.getHttpMethod();
        if (StringsKt.isBlank(httpMethod)) {
            httpMethod = null;
        }
        if (httpMethod == null) {
            httpMethod = data.getHttpMethod();
        }
        String str2 = httpMethod;
        Map<String, String> mapPlus = MapsKt.plus(data.getHeaders(), layout.getHeaders());
        Map<String, String> mapPlus2 = MapsKt.plus(data.getQueryParams(), layout.getQueryParams());
        JsonElement body = layout.getBody();
        if (body == null) {
            body = data.getBody();
        }
        JsonElement jsonElement = body;
        Long timeoutMs = layout.getTimeoutMs();
        if (timeoutMs == null) {
            timeoutMs = data.getTimeoutMs();
        }
        Long l10 = timeoutMs;
        String responsePath2 = layout.getResponsePath();
        if (responsePath2 == null) {
            responsePath = data.getResponsePath();
        } else {
            responsePath = StringsKt.isBlank(responsePath2) ? null : responsePath2;
            if (responsePath == null) {
                responsePath = data.getResponsePath();
            }
        }
        return data.copy(str, str2, mapPlus, mapPlus2, jsonElement, l10, responsePath);
    }

    public final ApiRequestConfig overlayInlineApiTemplates(ApiRequestConfig api, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        String strResolveString = bindValue.resolveString(api.getUrl());
        String strResolveString2 = bindValue.resolveString(api.getHttpMethod());
        Map<String, String> headers = api.getHeaders();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
        Iterator<T> it2 = headers.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), bindValue.resolveString((String) entry.getValue()));
        }
        Map<String, String> queryParams = api.getQueryParams();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(queryParams.size()));
        Iterator<T> it3 = queryParams.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            linkedHashMap2.put(entry2.getKey(), bindValue.resolveString((String) entry2.getValue()));
        }
        JsonElement body = api.getBody();
        JsonElement jsonElementResolveJsonTemplates = body != null ? INSTANCE.resolveJsonTemplates(body, bindValue) : null;
        String responsePath = api.getResponsePath();
        return ApiRequestConfig.copy$default(api, strResolveString, strResolveString2, linkedHashMap, linkedHashMap2, jsonElementResolveJsonTemplates, null, responsePath != null ? bindValue.resolveString(responsePath) : null, 32, null);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00df, code lost:
    
        if (r15 == r0) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object resolveAllSources(com.paytm.sprint.sdk.sdui.engine.ResolvedDataProviderConfig r12, com.paytm.sprint.sdk.sdui.engine.BindsValue r13, com.paytm.sprint.sdk.sdui.engine.BindsValue r14, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.sdui.engine.DataProviderResolveOutcome> r15) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine.resolveAllSources(com.paytm.sprint.sdk.sdui.engine.ResolvedDataProviderConfig, com.paytm.sprint.sdk.sdui.engine.BindsValue, com.paytm.sprint.sdk.sdui.engine.BindsValue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final JsonElement resolveInitialData(ResolvedDataProviderConfig config, BindsValue bindValue, BindsValue rootBind) {
        JsonElement jsonElementExistingMergedAtStoreAt;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(rootBind, "rootBind");
        JsonElement jsonElementBuildCachedResult = buildCachedResult(config, bindValue, rootBind);
        if (jsonElementBuildCachedResult != null) {
            return jsonElementBuildCachedResult;
        }
        Long l10 = (Long) ((Map) rootBind.getDataProviderRevalidationRevisionsFlow().getValue()).get(config.getStoreAt());
        if ((l10 != null ? l10.longValue() : 0L) == 0 && (jsonElementExistingMergedAtStoreAt = existingMergedAtStoreAt(rootBind, config.getStoreAt())) != null) {
            return jsonElementExistingMergedAtStoreAt;
        }
        if (Intrinsics.areEqual(config.getRenderMode(), DataProviderConfig.RENDER_MODE_IMMEDIATE)) {
            return extractRawInputItems(config, bindValue);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JsonElement resolveJsonTemplates(JsonElement element, BindsValue bindValue) {
        String strDUI84;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (element instanceof JsonObject) {
            Map map = (Map) element;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.resolveJsonTemplates((JsonElement) entry.getValue(), bindValue));
            }
            return new JsonObject(linkedHashMap);
        }
        if (element instanceof JsonArray) {
            Iterable iterable = (Iterable) element;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(INSTANCE.resolveJsonTemplates((JsonElement) it2.next(), bindValue));
            }
            return new JsonArray(arrayList);
        }
        if (!(element instanceof JsonPrimitive) || (strDUI84 = Db.JQAVH.dUI84((JsonPrimitive) element)) == null || (!StringsKt.contains$default((CharSequence) strDUI84, (CharSequence) "{", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) strDUI84, (CharSequence) "$", false, 2, (Object) null))) {
            return element;
        }
        String strResolveString = bindValue.resolveString(strDUI84);
        if (StringsKt.startsWith$default(strResolveString, "{{", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strResolveString, (CharSequence) "{event.", false, 2, (Object) null)) {
            return Db.JQAVH.eLbhX59K(strResolveString);
        }
        try {
            return apiJson.oZ7qYn(strResolveString);
        } catch (Exception unused) {
            return Db.JQAVH.eLbhX59K(strResolveString);
        }
    }

    public final JsonElement resolveSourcePayload(DataProviderSourceConfig source, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        List<String> sourceTemplates = source.getSourceTemplates();
        List<String> list = sourceTemplates;
        if (list == null || list.isEmpty()) {
            String source2 = source.getSource();
            if (source2 != null) {
                return bindValue.resolveToJsonElement(source2);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = sourceTemplates.iterator();
        while (it2.hasNext()) {
            JsonElement jsonElementResolveToJsonElement = bindValue.resolveToJsonElement((String) it2.next());
            if (jsonElementResolveToJsonElement != null) {
                arrayList.add(jsonElementResolveToJsonElement);
            }
        }
        return new JsonArray(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object resolveWithFilters(List<DataProviderSourceConfig> list, JsonArray jsonArray, JsonElement jsonElement, PlatformContext platformContext, BindsValue bindsValue, BindsValue bindsValue2, String str, Continuation<? super JsonElement> continuation) {
        C25051 c25051;
        JsonArray jsonArray2;
        List<DataProviderSourceConfig> list2 = list;
        JsonArray jsonArray3 = jsonArray;
        if (continuation instanceof C25051) {
            c25051 = (C25051) continuation;
            int i10 = c25051.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25051.label = i10 - Integer.MIN_VALUE;
            } else {
                c25051 = new C25051(continuation);
            }
        } else {
            c25051 = new C25051(continuation);
        }
        C25051 c25052 = c25051;
        Object objDUI84 = c25052.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25052.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            DataProviderCache dataProviderCache = bindsValue2.getDataProviderCache();
            String localDataProviderScopeId = bindsValue2.getLocalDataProviderScopeId();
            Map<DataProviderSourceConfig, JsonArray> mapSplitItemsByFilter = DataProviderMergeEngine.INSTANCE.splitItemsByFilter(jsonArray3, list2);
            JsonArray jsonArray4 = mapSplitItemsByFilter.get(null);
            if (jsonArray4 == null) {
                jsonArray4 = new JsonArray(CollectionsKt.emptyList());
            }
            jsonArray2 = jsonArray4;
            DataProviderResolutionEngine$resolveWithFilters$sourceResults$1 dataProviderResolutionEngine$resolveWithFilters$sourceResults$1 = new DataProviderResolutionEngine$resolveWithFilters$sourceResults$1(list2, mapSplitItemsByFilter, bindsValue, platformContext, bindsValue2, dataProviderCache, str, localDataProviderScopeId, null);
            c25052.L$0 = list2;
            c25052.L$1 = jsonArray3;
            c25052.L$2 = jsonArray2;
            c25052.label = 1;
            objDUI84 = kotlinx.coroutines.YcaGN.dUI84(dataProviderResolutionEngine$resolveWithFilters$sourceResults$1, c25052);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JsonArray jsonArray5 = (JsonArray) c25052.L$2;
            JsonArray jsonArray6 = (JsonArray) c25052.L$1;
            List<DataProviderSourceConfig> list3 = (List) c25052.L$0;
            ResultKt.throwOnFailure(objDUI84);
            jsonArray2 = jsonArray5;
            jsonArray3 = jsonArray6;
            list2 = list3;
        }
        return DataProviderMergeEngine.INSTANCE.mergeResults((Map) objDUI84, jsonArray2, jsonArray3, list2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x013c, code lost:
    
        if (r3 == r9) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object resolveWithoutFilters(java.util.List<com.paytm.sprint.sdk.sdui.engine.DataProviderSourceConfig> r21, kotlinx.serialization.json.JsonElement r22, com.paytm.sprint.sdk.platform.PlatformContext r23, com.paytm.sprint.sdk.sdui.engine.BindsValue r24, com.paytm.sprint.sdk.sdui.engine.BindsValue r25, com.paytm.sprint.sdk.sdui.engine.ResolvedDataProviderConfig r26, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends kotlinx.serialization.json.JsonElement, ? extends com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream>> r27) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine.resolveWithoutFilters(java.util.List, kotlinx.serialization.json.JsonElement, com.paytm.sprint.sdk.platform.PlatformContext, com.paytm.sprint.sdk.sdui.engine.BindsValue, com.paytm.sprint.sdk.sdui.engine.BindsValue, com.paytm.sprint.sdk.sdui.engine.ResolvedDataProviderConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean shouldImmediateSeedRawItems(ResolvedDataProviderConfig config, BindsValue rootBind) {
        JsonElement jsonRoot;
        Object objResolve;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(rootBind, "rootBind");
        if (Intrinsics.areEqual(config.getRenderMode(), DataProviderConfig.RENDER_MODE_IMMEDIATE) && (jsonRoot = rootBind.getJsonRoot()) != null && (objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, config.getStoreAt(), null)) != null && (objResolve instanceof JsonArray)) {
            return ((JsonArray) objResolve).isEmpty();
        }
        return true;
    }

    public final Map<String, String> toStringKeyMap(JsonObject jsonObject, BindsValue bindValue) {
        String strResolveString;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement instanceof JsonPrimitive) {
                String strDUI84 = Db.JQAVH.dUI84((JsonPrimitive) jsonElement);
                if (strDUI84 == null) {
                    strDUI84 = "";
                }
                strResolveString = bindValue.resolveString(strDUI84);
            } else {
                strResolveString = bindValue.resolveString(jsonElement.toString());
            }
            Pair pair = TuplesKt.to(str, strResolveString);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
