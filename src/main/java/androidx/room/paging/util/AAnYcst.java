package androidx.room.paging.util;

import androidx.paging.ECK8f;
import androidx.paging.ZTkvew3;
import androidx.room.AfGFIA;
import androidx.room.B7egvu;
import androidx.room.CWlPQz9u;
import androidx.room.Qq2TyU2J;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AAnYcst {

    /* JADX INFO: renamed from: androidx.room.paging.util.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0701AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $countQuery;
        final /* synthetic */ CWlPQz9u $sourceQuery;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0701AAnYcst(String str, CWlPQz9u cWlPQz9u, Continuation<? super C0701AAnYcst> continuation) {
            super(2, continuation);
            this.$countQuery = str;
            this.$sourceQuery = cWlPQz9u;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invokeSuspend$lambda$0(CWlPQz9u cWlPQz9u, LNd998w lNd998w) {
            cWlPQz9u.eLbhX59K().invoke(lNd998w);
            if (lNd998w.iQJlO()) {
                return lNd998w.getInt(0);
            }
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0701AAnYcst c0701AAnYcst = new C0701AAnYcst(this.$countQuery, this.$sourceQuery, continuation);
            c0701AAnYcst.L$0 = obj;
            return c0701AAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B7egvu b7egvu, Continuation<? super Integer> continuation) {
            return ((C0701AAnYcst) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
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
            B7egvu b7egvu = (B7egvu) this.L$0;
            String str = this.$countQuery;
            final CWlPQz9u cWlPQz9u = this.$sourceQuery;
            Function1 function1 = new Function1() { // from class: androidx.room.paging.util.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Integer.valueOf(AAnYcst.C0701AAnYcst.invokeSuspend$lambda$0(cWlPQz9u, (LNd998w) obj2));
                }
            };
            this.label = 1;
            Object objAXYSYCVY = b7egvu.aXYSYCVY(str, function1, this);
            return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.room.paging.util.MY3jR.zDWsfFRp(null, null, 0, null, this);
        }
    }

    public static final int aXYSYCVY(ECK8f.MY3jR params, int i10) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof ECK8f.MY3jR.RFQ3AA8)) {
            return params.aXYSYCVY();
        }
        ECK8f.MY3jR.RFQ3AA8 rfq3aa8 = (ECK8f.MY3jR.RFQ3AA8) params;
        return i10 < rfq3aa8.aXYSYCVY() ? i10 : rfq3aa8.aXYSYCVY();
    }

    public static final int eLbhX59K(ECK8f.MY3jR params, int i10, int i11) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof ECK8f.MY3jR.RFQ3AA8) {
            ECK8f.MY3jR.RFQ3AA8 rfq3aa8 = (ECK8f.MY3jR.RFQ3AA8) params;
            if (i10 < rfq3aa8.aXYSYCVY()) {
                return 0;
            }
            return i10 - rfq3aa8.aXYSYCVY();
        }
        if (params instanceof ECK8f.MY3jR.C0641MY3jR) {
            return i10;
        }
        if (!(params instanceof ECK8f.MY3jR.LNd998w)) {
            throw new NoWhenBranchMatchedException();
        }
        ECK8f.MY3jR.LNd998w lNd998w = (ECK8f.MY3jR.LNd998w) params;
        return i10 >= i11 - lNd998w.aXYSYCVY() ? Math.max(0, i11 - lNd998w.aXYSYCVY()) : i10;
    }

    public static final Integer eszJ2B0a(ZTkvew3 zTkvew3) {
        Intrinsics.checkNotNullParameter(zTkvew3, "<this>");
        Integer numEszJ2B0a = zTkvew3.eszJ2B0a();
        if (numEszJ2B0a != null) {
            return Integer.valueOf(Math.max(0, numEszJ2B0a.intValue() - (zTkvew3.aXYSYCVY().zDWsfFRp / 2)));
        }
        return null;
    }

    public static final Object ivfTYNl(CWlPQz9u cWlPQz9u, Qq2TyU2J qq2TyU2J, Continuation continuation) {
        return AfGFIA.eszJ2B0a(qq2TyU2J, new C0701AAnYcst("SELECT COUNT(*) FROM ( " + cWlPQz9u.zDWsfFRp() + " )", cWlPQz9u, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zDWsfFRp(ECK8f.MY3jR mY3jR, CWlPQz9u cWlPQz9u, int i10, Function3 function3, Continuation continuation) {
        MY3jR mY3jR2;
        int iELbhX59K;
        int i11;
        if (continuation instanceof MY3jR) {
            mY3jR2 = (MY3jR) continuation;
            int i12 = mY3jR2.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                mY3jR2.label = i12 - Integer.MIN_VALUE;
            } else {
                mY3jR2 = new MY3jR(continuation);
            }
        } else {
            mY3jR2 = new MY3jR(continuation);
        }
        Object objInvoke = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = mY3jR2.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Integer num = (Integer) mY3jR.eszJ2B0a();
            int iIntValue = num != null ? num.intValue() : 0;
            int iAXYSYCVY = androidx.room.paging.util.MY3jR.aXYSYCVY(mY3jR, iIntValue);
            iELbhX59K = androidx.room.paging.util.MY3jR.eLbhX59K(mY3jR, iIntValue, i10);
            int i14 = iAXYSYCVY + iELbhX59K > i10 ? i10 - iELbhX59K : iAXYSYCVY;
            CWlPQz9u cWlPQz9u2 = new CWlPQz9u("SELECT * FROM ( " + cWlPQz9u.zDWsfFRp() + " ) LIMIT " + iAXYSYCVY + " OFFSET " + iELbhX59K, cWlPQz9u.eLbhX59K());
            Integer numBoxInt = Boxing.boxInt(i14);
            mY3jR2.I$0 = i10;
            mY3jR2.I$1 = iAXYSYCVY;
            mY3jR2.I$2 = iELbhX59K;
            mY3jR2.label = 1;
            objInvoke = function3.invoke(cWlPQz9u2, numBoxInt, mY3jR2);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            i11 = iAXYSYCVY;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iELbhX59K = mY3jR2.I$2;
            i11 = mY3jR2.I$1;
            i10 = mY3jR2.I$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        int i15 = iELbhX59K;
        List list = (List) objInvoke;
        int size = list.size() + i15;
        Integer numBoxInt2 = null;
        Integer numBoxInt3 = (list.isEmpty() || list.size() < i11 || size >= i10) ? null : Boxing.boxInt(size);
        if (i15 > 0 && !list.isEmpty()) {
            numBoxInt2 = Boxing.boxInt(i15);
        }
        return new ECK8f.AAnYcst.RFQ3AA8(list, numBoxInt2, numBoxInt3, i15, Math.max(0, i10 - size));
    }
}
