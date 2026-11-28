package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.delegates.DataProviderPayload;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/Pair;", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "Lkotlinx/serialization/json/JsonElement;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1", f = "DataProviderResolutionEngine.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
public final class DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Pair<? extends DataProviderSourceConfig, ? extends JsonElement>>, Object> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ DataProviderCache $cache;
    final /* synthetic */ String $localScopeId;
    final /* synthetic */ PlatformContext $platformContext;
    final /* synthetic */ BindsValue $rootBind;
    final /* synthetic */ DataProviderSourceConfig $source;
    final /* synthetic */ String $storeAt;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1(DataProviderSourceConfig dataProviderSourceConfig, BindsValue bindsValue, PlatformContext platformContext, BindsValue bindsValue2, DataProviderCache dataProviderCache, String str, String str2, Continuation<? super DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1> continuation) {
        super(2, continuation);
        this.$source = dataProviderSourceConfig;
        this.$bindValue = bindsValue;
        this.$platformContext = platformContext;
        this.$rootBind = bindsValue2;
        this.$cache = dataProviderCache;
        this.$storeAt = str;
        this.$localScopeId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1(this.$source, this.$bindValue, this.$platformContext, this.$rootBind, this.$cache, this.$storeAt, this.$localScopeId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Pair<? extends DataProviderSourceConfig, ? extends JsonElement>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super Pair<DataProviderSourceConfig, ? extends JsonElement>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JsonElement jsonElement;
        DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1 dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1;
        JsonElement jsonArray;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, String> args = this.$source.getArgs();
            BindsValue bindsValue = this.$bindValue;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(args.size()));
            Iterator<T> it2 = args.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), bindsValue.resolveString((String) entry.getValue()));
            }
            if (this.$source.getInput() != null) {
                JsonElement jsonElementResolveToJsonElement = this.$bindValue.resolveToJsonElement(this.$source.getInput());
                JsonArray jsonArrayExtractItemsArray = DataProviderResolutionEngine.INSTANCE.extractItemsArray(jsonElementResolveToJsonElement);
                jsonElement = jsonArrayExtractItemsArray != null ? jsonArrayExtractItemsArray : jsonElementResolveToJsonElement;
            } else {
                jsonElement = null;
            }
            DataProviderResolutionEngine dataProviderResolutionEngine = DataProviderResolutionEngine.INSTANCE;
            JsonElement jsonElementResolveSourcePayload = dataProviderResolutionEngine.resolveSourcePayload(this.$source, this.$bindValue);
            DataProviderSourceConfig dataProviderSourceConfig = this.$source;
            PlatformContext platformContext = this.$platformContext;
            BindsValue bindsValue2 = this.$bindValue;
            BindsValue bindsValue3 = this.$rootBind;
            this.label = 1;
            dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1 = this;
            obj = dataProviderResolutionEngine.fetchSource(dataProviderSourceConfig, platformContext, bindsValue2, bindsValue3, linkedHashMap, jsonElement, jsonElementResolveSourcePayload, dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1 = this;
        }
        DataProviderPayload dataProviderPayload = (DataProviderPayload) ((ResponseResult) obj).getOrNull();
        if ((dataProviderPayload != null ? dataProviderPayload.getReactive() : null) != null) {
            DataProviderResolutionEngine.INSTANCE.logIgnoredReactiveStream("multi-source merge");
        }
        if (dataProviderPayload == null || (jsonArray = dataProviderPayload.getMergeJson()) == null) {
            jsonArray = new JsonArray(CollectionsKt.emptyList());
        }
        JsonElement jsonElement2 = jsonArray;
        dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$cache.put(dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$source.getKey(), dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$source.getMethod(), dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$storeAt, jsonElement2, dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$source.getDatasourceType(), dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$localScopeId, DataProviderResolutionEngine.INSTANCE.apiCacheSignature(dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$source, dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$bindValue));
        return TuplesKt.to(dataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1.$source, jsonElement2);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Pair<DataProviderSourceConfig, ? extends JsonElement>> continuation) {
        return ((DataProviderResolutionEngine$resolveWithoutFilters$sourceResults$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
