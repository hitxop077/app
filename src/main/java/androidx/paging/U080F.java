package androidx.paging;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public final p349lb.MY3jR aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public int eLbhX59K = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return U080F.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            return U080F.this.aXYSYCVY(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Continuation continuation) {
        MY3jR mY3jR;
        U080F u080f;
        p349lb.MY3jR mY3jR2;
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
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR3 = this.aXYSYCVY;
            mY3jR.L$0 = this;
            mY3jR.L$1 = mY3jR3;
            mY3jR.label = 1;
            if (mY3jR3.osx7Pl0E(null, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            u080f = this;
            mY3jR2 = mY3jR3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR2 = (p349lb.MY3jR) mY3jR.L$1;
            u080f = (U080F) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            List listAXYSYCVY = u080f.eszJ2B0a.aXYSYCVY();
            int size = (u080f.eLbhX59K - listAXYSYCVY.size()) + 1;
            List list = listAXYSYCVY;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i12 = 0;
            for (Object obj2 : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new IndexedValue(i12 + size, (RNKsLmd) obj2));
                i12 = i13;
            }
            return arrayList;
        } finally {
            mY3jR2.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(IndexedValue indexedValue, Continuation continuation) {
        AAnYcst aAnYcst;
        p349lb.MY3jR mY3jR;
        U080F u080f;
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = this.aXYSYCVY;
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = indexedValue;
            aAnYcst.L$2 = mY3jR;
            aAnYcst.label = 1;
            if (mY3jR.osx7Pl0E(null, aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            u080f = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) aAnYcst.L$2;
            IndexedValue indexedValue2 = (IndexedValue) aAnYcst.L$1;
            u080f = (U080F) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            indexedValue = indexedValue2;
        }
        try {
            u080f.eLbhX59K = indexedValue.getIndex();
            u080f.eszJ2B0a.eszJ2B0a((RNKsLmd) indexedValue.getValue());
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    public final RNKsLmd.AAnYcst eszJ2B0a() {
        RNKsLmd rNKsLmd = (RNKsLmd) CollectionsKt.firstOrNull(this.eszJ2B0a.aXYSYCVY());
        if (rNKsLmd != null && (rNKsLmd instanceof RNKsLmd.AAnYcst)) {
            RNKsLmd.AAnYcst aAnYcst = (RNKsLmd.AAnYcst) rNKsLmd;
            if (aAnYcst.oZ7qYn() == RkdvoZ.REFRESH) {
                return aAnYcst;
            }
        }
        return null;
    }
}
