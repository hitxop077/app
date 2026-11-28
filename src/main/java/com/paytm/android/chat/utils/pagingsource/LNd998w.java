package com.paytm.android.chat.utils.pagingsource;

import androidx.paging.ECK8f;
import androidx.paging.ZTkvew3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w extends ECK8f {
    public final ECK8f aXYSYCVY;
    public final Map eLbhX59K;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.osx7Pl0E(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LNd998w(ECK8f channelPS, Map adMap) {
        Intrinsics.checkNotNullParameter(channelPS, "channelPS");
        Intrinsics.checkNotNullParameter(adMap, "adMap");
        this.aXYSYCVY = channelPS;
        this.eLbhX59K = adMap;
        channelPS.dUI84(new Function0() { // from class: com.paytm.android.chat.utils.pagingsource.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.qLLw0g(this.njNibPNp);
            }
        });
        dUI84(new Function0() { // from class: com.paytm.android.chat.utils.pagingsource.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.q1ORKN(this.njNibPNp);
            }
        });
    }

    public static final Unit q1ORKN(LNd998w lNd998w) {
        lNd998w.aXYSYCVY.ivfTYNl();
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(LNd998w lNd998w) {
        lNd998w.ivfTYNl();
        return Unit.INSTANCE;
    }

    @Override // androidx.paging.ECK8f
    public boolean aXYSYCVY() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.paging.ECK8f
    public Object osx7Pl0E(ECK8f.MY3jR mY3jR, Continuation continuation) {
        AAnYcst aAnYcst;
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
        Object objOsx7Pl0E = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objOsx7Pl0E);
                ECK8f eCK8f = this.aXYSYCVY;
                aAnYcst.label = 1;
                objOsx7Pl0E = eCK8f.osx7Pl0E(mY3jR, aAnYcst);
                if (objOsx7Pl0E == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOsx7Pl0E);
            }
            ECK8f.AAnYcst aAnYcst2 = (ECK8f.AAnYcst) objOsx7Pl0E;
            ArrayList arrayList = new ArrayList();
            if (aAnYcst2 instanceof ECK8f.AAnYcst.MY3jR) {
                return new ECK8f.AAnYcst.MY3jR(((ECK8f.AAnYcst.MY3jR) aAnYcst2).eLbhX59K());
            }
            if (aAnYcst2 instanceof ECK8f.AAnYcst.C0639AAnYcst) {
                return new ECK8f.AAnYcst.C0639AAnYcst();
            }
            if (!(aAnYcst2 instanceof ECK8f.AAnYcst.RFQ3AA8)) {
                throw new NoWhenBranchMatchedException();
            }
            Integer num = (Integer) ((ECK8f.AAnYcst.RFQ3AA8) aAnYcst2).q1ORKN();
            int i12 = 0;
            int iIntValue = num != null ? num.intValue() : 0;
            for (Object obj : ((ECK8f.AAnYcst.RFQ3AA8) aAnYcst2).eLbhX59K()) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                p613u2.MY3jR mY3jR2 = (p613u2.MY3jR) obj;
                int i14 = i12 + iIntValue;
                List list = (List) this.eLbhX59K.get(Boxing.boxInt(i14));
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    arrayList.add(new com.paytm.android.chat.utils.pagingsource.MY3jR.C1046MY3jR(i14, list));
                }
                arrayList.add(new com.paytm.android.chat.utils.pagingsource.MY3jR.AAnYcst(mY3jR2));
                i12 = i13;
            }
            Integer num2 = (Integer) ((ECK8f.AAnYcst.RFQ3AA8) aAnYcst2).q1ORKN();
            return new ECK8f.AAnYcst.RFQ3AA8(arrayList, (Integer) ((ECK8f.AAnYcst.RFQ3AA8) aAnYcst2).q1ORKN(), (Integer) ((ECK8f.AAnYcst.RFQ3AA8) aAnYcst2).qLLw0g(), num2 != null ? num2.intValue() : Integer.MIN_VALUE, 0, 16, null);
        } catch (Exception e10) {
            return new ECK8f.AAnYcst.MY3jR(e10);
        }
    }

    public final Integer uTIfLNK0(ZTkvew3 zTkvew3) {
        Integer numEszJ2B0a = zTkvew3.eszJ2B0a();
        if (numEszJ2B0a != null) {
            return Integer.valueOf(Math.max(0, numEszJ2B0a.intValue() - (zTkvew3.aXYSYCVY().zDWsfFRp / 2)));
        }
        return null;
    }

    @Override // androidx.paging.ECK8f
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public Integer zDWsfFRp(ZTkvew3 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return uTIfLNK0(state);
    }
}
