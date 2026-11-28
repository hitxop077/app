package com.paytm.network.download.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/QLaNltKD;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.utils.DatabaseQueryRunner$runQuery$result$1", f = "DatabaseQueryRunner.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
public final class DatabaseQueryRunner$runQuery$result$1<T> extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super T>, Object> {
    final /* synthetic */ Function2<QLaNltKD, Continuation<? super T>, Object> $query;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseQueryRunner$runQuery$result$1(Function2<? super QLaNltKD, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super DatabaseQueryRunner$runQuery$result$1> continuation) {
        super(2, continuation);
        this.$query = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DatabaseQueryRunner$runQuery$result$1 databaseQueryRunner$runQuery$result$1 = new DatabaseQueryRunner$runQuery$result$1(this.$query, continuation);
        databaseQueryRunner$runQuery$result$1.L$0 = obj;
        return databaseQueryRunner$runQuery$result$1;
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
        QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
        Function2<QLaNltKD, Continuation<? super T>, Object> function2 = this.$query;
        this.label = 1;
        Object objInvoke = function2.invoke(qLaNltKD, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super T> continuation) {
        return ((DatabaseQueryRunner$runQuery$result$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
