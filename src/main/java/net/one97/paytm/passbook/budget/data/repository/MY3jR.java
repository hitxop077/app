package net.one97.paytm.passbook.budget.data.repository;

import Qg.CategoryBudgetItem;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import p597th.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements Ug.MY3jR {
    public static final C1722MY3jR aXYSYCVY = new C1722MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Og.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<CategoryBudgetItem> $categoryBudget;
        final /* synthetic */ double $monthlyBudgetAmount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(double d10, List<CategoryBudgetItem> list, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$monthlyBudgetAmount = d10;
            this.$categoryBudget = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(this.$monthlyBudgetAmount, this.$categoryBudget, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Og.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
                double d10 = this.$monthlyBudgetAmount;
                List<CategoryBudgetItem> list = this.$categoryBudget;
                this.label = 1;
                obj = mY3jR.eszJ2B0a(d10, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p597th.AAnYcst aAnYcst = (p597th.AAnYcst) obj;
            if (aAnYcst.eLbhX59K() == XbU7b.SUCCESS) {
                Ng.MY3jR.eszJ2B0a.eszJ2B0a();
            }
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.budget.data.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1722MY3jR {
        public /* synthetic */ C1722MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1722MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $budgetMonth;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$budgetMonth = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(this.$budgetMonth, continuation);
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
            Og.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            String str = this.$budgetMonth;
            this.label = 1;
            Object objAXYSYCVY = mY3jR.aXYSYCVY(str, this);
            return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Og.MY3jR remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.eszJ2B0a = remoteDataSource;
    }

    @Override // Ug.MY3jR
    public Object aXYSYCVY(String str, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new RFQ3AA8(str, null), continuation);
    }

    @Override // Ug.MY3jR
    public Object eszJ2B0a(double d10, List list, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new AAnYcst(d10, list, null), continuation);
    }
}
