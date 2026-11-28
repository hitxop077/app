package com.paytm.android.chat.data.db.room.dao;

import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class PNhZ1c {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PNhZ1c.aXYSYCVY(PNhZ1c.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object aXYSYCVY(PNhZ1c pNhZ1c, List list, Continuation continuation) {
        MY3jR mY3jR;
        PNhZ1c pNhZ1c2;
        Iterator it2;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = pNhZ1c.new MY3jR(continuation);
            }
        } else {
            mY3jR = pNhZ1c.new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator it3 = list.iterator();
            pNhZ1c2 = pNhZ1c;
            it2 = it3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) mY3jR.L$1;
            pNhZ1c2 = (PNhZ1c) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            long jLongValue = ((Number) it2.next()).longValue();
            mY3jR.L$0 = pNhZ1c2;
            mY3jR.L$1 = it2;
            mY3jR.label = 1;
            if (pNhZ1c2.eLbhX59K(jLongValue, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public abstract Object dUI84(Continuation continuation);

    public abstract Object eLbhX59K(long j10, Continuation continuation);

    public Object eszJ2B0a(List list, Continuation continuation) {
        return aXYSYCVY(this, list, continuation);
    }

    public abstract Object ivfTYNl(List list, Continuation continuation);

    public abstract Object jAM6dcNA(long j10, Long l10, Continuation continuation);

    public abstract Object mTWLV(List list, Continuation continuation);

    public abstract Object n84TFkA9(long j10, boolean z10, Continuation continuation);

    public abstract Object oZ7qYn(String str, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW osx7Pl0E(String str, int i10);

    public abstract Object oyaOvpOs(long j10, String str, Continuation continuation);

    public abstract Object q1ORKN(String str, int i10, Continuation continuation);

    public abstract Object qLLw0g(long j10, Continuation continuation);

    public abstract Object rJCQt16(long j10, boolean z10, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW rjljd6i(String str, String str2);

    public abstract Object rtsRj(long j10, int i10, Continuation continuation);

    public abstract Object uTIfLNK0(p552s2.MY3jR mY3jR, Continuation continuation);

    public abstract Object uYRSwDm(long j10, boolean z10, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW yxejkub(String str);

    public abstract Object zDWsfFRp(String str, Continuation continuation);

    public abstract androidx.paging.ECK8f zPJpxWz(String str, String str2);
}
