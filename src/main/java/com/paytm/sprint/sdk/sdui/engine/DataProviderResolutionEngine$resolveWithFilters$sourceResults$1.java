package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "Lkotlinx/serialization/json/JsonElement;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine$resolveWithFilters$sourceResults$1", f = "DataProviderResolutionEngine.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
public final class DataProviderResolutionEngine$resolveWithFilters$sourceResults$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Map<DataProviderSourceConfig, ? extends JsonElement>>, Object> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ DataProviderCache $cache;
    final /* synthetic */ String $localScopeId;
    final /* synthetic */ PlatformContext $platformContext;
    final /* synthetic */ BindsValue $rootBind;
    final /* synthetic */ List<DataProviderSourceConfig> $sources;
    final /* synthetic */ Map<DataProviderSourceConfig, JsonArray> $split;
    final /* synthetic */ String $storeAt;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataProviderResolutionEngine$resolveWithFilters$sourceResults$1(List<DataProviderSourceConfig> list, Map<DataProviderSourceConfig, JsonArray> map, BindsValue bindsValue, PlatformContext platformContext, BindsValue bindsValue2, DataProviderCache dataProviderCache, String str, String str2, Continuation<? super DataProviderResolutionEngine$resolveWithFilters$sourceResults$1> continuation) {
        super(2, continuation);
        this.$sources = list;
        this.$split = map;
        this.$bindValue = bindsValue;
        this.$platformContext = platformContext;
        this.$rootBind = bindsValue2;
        this.$cache = dataProviderCache;
        this.$storeAt = str;
        this.$localScopeId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DataProviderResolutionEngine$resolveWithFilters$sourceResults$1 dataProviderResolutionEngine$resolveWithFilters$sourceResults$1 = new DataProviderResolutionEngine$resolveWithFilters$sourceResults$1(this.$sources, this.$split, this.$bindValue, this.$platformContext, this.$rootBind, this.$cache, this.$storeAt, this.$localScopeId, continuation);
        dataProviderResolutionEngine$resolveWithFilters$sourceResults$1.L$0 = obj;
        return dataProviderResolutionEngine$resolveWithFilters$sourceResults$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEszJ2B0a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            List<DataProviderSourceConfig> list = this.$sources;
            Map<DataProviderSourceConfig, JsonArray> map = this.$split;
            BindsValue bindsValue = this.$bindValue;
            PlatformContext platformContext = this.$platformContext;
            BindsValue bindsValue2 = this.$rootBind;
            DataProviderCache dataProviderCache = this.$cache;
            String str = this.$storeAt;
            String str2 = this.$localScopeId;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                DataProviderResolutionEngine$resolveWithFilters$sourceResults$1$1$1 dataProviderResolutionEngine$resolveWithFilters$sourceResults$1$1$1 = new DataProviderResolutionEngine$resolveWithFilters$sourceResults$1$1$1(map, (DataProviderSourceConfig) it2.next(), bindsValue, platformContext, bindsValue2, dataProviderCache, str, str2, null);
                String str3 = str2;
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, dataProviderResolutionEngine$resolveWithFilters$sourceResults$1$1$1, 3, null));
                map = map;
                bindsValue = bindsValue;
                platformContext = platformContext;
                bindsValue2 = bindsValue2;
                dataProviderCache = dataProviderCache;
                str = str;
                str2 = str3;
            }
            this.label = 1;
            objEszJ2B0a = kotlinx.coroutines.XbU7b.eszJ2B0a(arrayList, this);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objEszJ2B0a = obj;
        }
        return MapsKt.toMap((Iterable) objEszJ2B0a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Map<DataProviderSourceConfig, ? extends JsonElement>> continuation) {
        return ((DataProviderResolutionEngine$resolveWithFilters$sourceResults$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
