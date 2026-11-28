package net.one97.storefront.mapper;

import android.content.Context;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$handleVerticalFormattingSource$2$mainDataDeferred$1", f = "SFAsyncDataSourceManager.kt", i = {}, l = {Constants.ACTION_INCORRECT_OTP}, m = "invokeSuspend", n = {}, s = {})
public final class SFAsyncDataSourceManager$handleVerticalFormattingSource$2$mainDataDeferred$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<? extends Item>>>>, Object> {
    final /* synthetic */ JSONObject $config;
    final /* synthetic */ Context $context;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFAsyncDataSourceManager$handleVerticalFormattingSource$2$mainDataDeferred$1(Context context, JSONObject jSONObject, View view, Continuation<? super SFAsyncDataSourceManager$handleVerticalFormattingSource$2$mainDataDeferred$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$config = jSONObject;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFAsyncDataSourceManager$handleVerticalFormattingSource$2$mainDataDeferred$1(this.$context, this.$config, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<? extends Item>>>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<Item>>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        HicDZW hicDZWConnectWithVertical = SFAsyncDataSourceManager.INSTANCE.connectWithVertical(this.$context, this.$config, this.$view);
        this.label = 1;
        Object objMK94T = Lx1jI.mK94T(hicDZWConnectWithVertical, this);
        return objMK94T == coroutine_suspended ? coroutine_suspended : objMK94T;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(QLaNltKD qLaNltKD, Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<Item>>>> continuation) {
        return ((SFAsyncDataSourceManager$handleVerticalFormattingSource$2$mainDataDeferred$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
