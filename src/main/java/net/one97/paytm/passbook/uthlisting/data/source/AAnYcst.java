package net.one97.paytm.passbook.uthlisting.data.source;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements net.one97.paytm.passbook.uthlisting.data.source.MY3jR {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.data.source.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1785AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1785AAnYcst(Continuation<? super C1785AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rJCQt16(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rjljd6i(this);
        }
    }

    public AAnYcst(net.one97.paytm.passbook.caching.db.uthListing.AAnYcst cacheRules) {
        Intrinsics.checkNotNullParameter(cacheRules, "cacheRules");
        this.eszJ2B0a = cacheRules;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object aXYSYCVY(long j10, long j11, Continuation continuation) {
        return this.eszJ2B0a.fk0tr(j10, j11, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object dUI84(long j10, long j11, Continuation continuation) {
        return this.eszJ2B0a.gA0EO(j10, j11, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object eLbhX59K(Continuation continuation) {
        return this.eszJ2B0a.bsO5Vo(continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        return this.eszJ2B0a.f4bPf(continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object ivfTYNl(Continuation continuation) {
        return this.eszJ2B0a.eTQUrp(continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object jAM6dcNA(HashMap map, boolean z10, long j10, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        return this.eszJ2B0a.yxejkub(map, z10, j10 * 1000, verticalId, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object mTWLV(HashMap map, boolean z10, Continuation continuation) {
        return this.eszJ2B0a.uYRSwDm(map, z10, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object oZ7qYn(Continuation continuation) {
        return this.eszJ2B0a.mK94T(continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object osx7Pl0E(Continuation continuation) {
        Object objDUI84 = this.eszJ2B0a.dUI84(continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object q1ORKN(List list, Continuation continuation) {
        return this.eszJ2B0a.aNB31q(list, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object qLLw0g(int i10, Continuation continuation) {
        return this.eszJ2B0a.osx7Pl0E(i10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object rJCQt16(List list, List list2, Continuation continuation) {
        C1785AAnYcst c1785AAnYcst;
        if (continuation instanceof C1785AAnYcst) {
            c1785AAnYcst = (C1785AAnYcst) continuation;
            int i10 = c1785AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1785AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c1785AAnYcst = new C1785AAnYcst(continuation);
            }
        } else {
            c1785AAnYcst = new C1785AAnYcst(continuation);
        }
        Object objSgXstV = c1785AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1785AAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSgXstV);
            net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.eszJ2B0a;
            c1785AAnYcst.label = 1;
            objSgXstV = aAnYcst.sgXstV(list, list2, c1785AAnYcst);
            if (objSgXstV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSgXstV);
        }
        List list3 = (List) objSgXstV;
        if (list3 != null) {
            return Boxing.boxInt(list3.size());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object rjljd6i(Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objMyMyVU = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMyMyVU);
            net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.eszJ2B0a;
            mY3jR.label = 1;
            objMyMyVU = aAnYcst.myMyVU(mY3jR);
            if (objMyMyVU == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objMyMyVU);
        }
        Integer num = (Integer) objMyMyVU;
        return Boxing.boxInt(num != null ? num.intValue() : 0);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object uTIfLNK0(HashMap map, boolean z10, int i10, int i11, long j10, Continuation continuation) {
        return this.eszJ2B0a.wtGiK9b(map, i10, i11, j10 * 1000, 1, z10, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object uYRSwDm(Function1 function1, Continuation continuation) {
        Object objFIz14cTt = this.eszJ2B0a.fIz14cTt(function1, continuation);
        return objFIz14cTt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFIz14cTt : Unit.INSTANCE;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object yxejkub(String str, Continuation continuation) {
        return this.eszJ2B0a.rjljd6i(str, continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object zDWsfFRp(Continuation continuation) {
        return this.eszJ2B0a.zPJpxWz(continuation);
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.MY3jR
    public Object zPJpxWz(long j10, long j11, String str, Continuation continuation) {
        return this.eszJ2B0a.c1pvtY(j10, j11, str, continuation);
    }
}
