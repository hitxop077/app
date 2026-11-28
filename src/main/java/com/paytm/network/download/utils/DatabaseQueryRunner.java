package com.paytm.network.download.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZIAa4n;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0002\b\u000bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/paytm/network/download/utils/DatabaseQueryRunner;", "", "Lkotlinx/coroutines/ZIAa4n;", "queryDispatcher", "Lkotlinx/coroutines/QLaNltKD;", "queryScope", "<init>", "(Lkotlinx/coroutines/ZIAa4n;Lkotlinx/coroutines/QLaNltKD;)V", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", SFMiYa.INTENT_QUERY, "runQuery", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", SFMiYa.CLOSE_ACTION, "()V", "Lkotlinx/coroutines/ZIAa4n;", "Lkotlinx/coroutines/QLaNltKD;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DatabaseQueryRunner {
    private final ZIAa4n queryDispatcher;
    private final QLaNltKD queryScope;

    public DatabaseQueryRunner() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final void close() {
        this.queryDispatcher.close();
    }

    public final <T> Object runQuery(Function2<? super QLaNltKD, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return Lx1jI.aXYSYCVY(this.queryScope, null, null, new DatabaseQueryRunner$runQuery$result$1(function2, null), 3, null).rjljd6i(continuation);
    }

    public DatabaseQueryRunner(ZIAa4n queryDispatcher, QLaNltKD queryScope) {
        Intrinsics.checkNotNullParameter(queryDispatcher, "queryDispatcher");
        Intrinsics.checkNotNullParameter(queryScope, "queryScope");
        this.queryDispatcher = queryDispatcher;
        this.queryScope = queryScope;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DatabaseQueryRunner(ZIAa4n zIAa4n, QLaNltKD qLaNltKD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            zIAa4n = Ctz0A.eLbhX59K(executorServiceNewSingleThreadExecutor);
        }
        this(zIAa4n, (i10 & 2) != 0 ? YcaGN.eszJ2B0a(zIAa4n) : qLaNltKD);
    }
}
