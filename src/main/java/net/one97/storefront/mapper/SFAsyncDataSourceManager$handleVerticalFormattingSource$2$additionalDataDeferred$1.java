package net.one97.storefront.mapper;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$VerticalData;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.mapper.SFAsyncDataSourceManager$handleVerticalFormattingSource$2$additionalDataDeferred$1", f = "SFAsyncDataSourceManager.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
public final class SFAsyncDataSourceManager$handleVerticalFormattingSource$2$additionalDataDeferred$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<? extends Item>>>>, Object> {
    final /* synthetic */ JSONObject $config;
    final /* synthetic */ SFJsonObject $secondaryConfig;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFAsyncDataSourceManager$handleVerticalFormattingSource$2$additionalDataDeferred$1(View view, JSONObject jSONObject, SFJsonObject sFJsonObject, Continuation<? super SFAsyncDataSourceManager$handleVerticalFormattingSource$2$additionalDataDeferred$1> continuation) {
        super(2, continuation);
        this.$view = view;
        this.$config = jSONObject;
        this.$secondaryConfig = sFJsonObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFAsyncDataSourceManager$handleVerticalFormattingSource$2$additionalDataDeferred$1(this.$view, this.$config, this.$secondaryConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<? extends Item>>>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<Item>>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM429constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                View view = this.$view;
                JSONObject jSONObject = this.$config;
                SFJsonObject sFJsonObject = this.$secondaryConfig;
                Result.Companion companion = Result.INSTANCE;
                SFAsyncDataSourceManager sFAsyncDataSourceManager = SFAsyncDataSourceManager.INSTANCE;
                this.label = 1;
                obj = sFAsyncDataSourceManager.fetchAdditionalData(view, jSONObject, sFJsonObject, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM429constructorimpl = Result.m429constructorimpl((SFAsyncDataSourceManager.Response) obj);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            SFAsyncDataSourceManager.Status status = SFAsyncDataSourceManager.Status.FAILURE;
            String message = thM432exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Exception Encountered";
            }
            objM429constructorimpl = new SFAsyncDataSourceManager.Response(status, new SFAsyncDataSourceManager.VerticalData(null, new SFVerticalErrorModel(message, null, null, null, 14, null), 1, null));
        }
        return objM429constructorimpl;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(QLaNltKD qLaNltKD, Continuation<? super SFAsyncDataSourceManager.Response<SFAsyncDataSourceManager.VerticalData<List<Item>>>> continuation) {
        return ((SFAsyncDataSourceManager$handleVerticalFormattingSource$2$additionalDataDeferred$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
