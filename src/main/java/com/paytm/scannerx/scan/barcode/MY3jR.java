package com.paytm.scannerx.scan.barcode;

import J6.RFQ3AA8;
import M6.LNd998w;
import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C1214MY3jR zDWsfFRp = new C1214MY3jR(null);
    public LNd998w.RFQ3AA8 aXYSYCVY;
    public /* synthetic */ D0.MY3jR eLbhX59K;
    public final K6.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAXYSYCVY = MY3jR.this.aXYSYCVY(null, null, this);
            return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Result.m428boximpl(objAXYSYCVY);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.scan.barcode.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1214MY3jR {
        public /* synthetic */ C1214MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1214MY3jR() {
        }
    }

    public MY3jR(K6.MY3jR scannerFactory) {
        Intrinsics.checkNotNullParameter(scannerFactory, "scannerFactory");
        this.eszJ2B0a = scannerFactory;
        LNd998w.RFQ3AA8 rfq3aa8 = LNd998w.RFQ3AA8.QR_CODE;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = scannerFactory.eszJ2B0a(rfq3aa8);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(I0.MY3jR mY3jR, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        AAnYcst aAnYcst;
        long j10;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                eszJ2B0a(rfq3aa8);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Task taskBzHsCEa = this.eLbhX59K.bzHsCEa(mY3jR);
                Intrinsics.checkNotNullExpressionValue(taskBzHsCEa, "process(...)");
                aAnYcst.J$0 = jCurrentTimeMillis;
                aAnYcst.label = 1;
                Object objEszJ2B0a = p380mb.AAnYcst.eszJ2B0a(taskBzHsCEa, aAnYcst);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objEszJ2B0a;
                j10 = jCurrentTimeMillis;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = aAnYcst.J$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            RFQ3AA8 rfq3aa9 = null;
            Pair pair = new Pair(list != null ? CollectionsKt.filterNotNull(list) : null, Boxing.boxLong(System.currentTimeMillis() - j10));
            List list2 = (List) pair.component1();
            long jLongValue = ((Number) pair.component2()).longValue();
            if (list2 != null && !list2.isEmpty() && CollectionsKt.firstOrNull(list2) != null) {
                rfq3aa9 = new RFQ3AA8(list2, jLongValue);
            }
            return Result.m429constructorimpl(rfq3aa9);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void eszJ2B0a(LNd998w.RFQ3AA8 rfq3aa8) {
        LNd998w.RFQ3AA8 rfq3aa9 = this.aXYSYCVY;
        if (rfq3aa9 != rfq3aa8) {
            Objects.toString(rfq3aa8);
            Objects.toString(rfq3aa9);
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K.close();
            this.eLbhX59K = this.eszJ2B0a.eszJ2B0a(rfq3aa8);
        }
    }
}
