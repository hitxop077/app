package net.one97.paytm.passbook.budget.domain.usecase;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public final net.one97.paytm.passbook.budget.domain.usecase.MY3jR aXYSYCVY;
    public final Ug.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.eszJ2B0a(null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Pg.MY3jR.EnumC0157MY3jR.values().length];
            try {
                iArr[Pg.MY3jR.EnumC0157MY3jR.NO_BUDGET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Pg.MY3jR.EnumC0157MY3jR.SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public RFQ3AA8(Ug.MY3jR budgetRepository, net.one97.paytm.passbook.budget.domain.usecase.MY3jR budgetMonthProvider) {
        Intrinsics.checkNotNullParameter(budgetRepository, "budgetRepository");
        Intrinsics.checkNotNullParameter(budgetMonthProvider, "budgetMonthProvider");
        this.eszJ2B0a = budgetRepository;
        this.aXYSYCVY = budgetMonthProvider;
    }

    public static /* synthetic */ Object aXYSYCVY(RFQ3AA8 rfq3aa8, String str, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return rfq3aa8.eszJ2B0a(str, z10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(String str, boolean z10, Continuation continuation) {
        AAnYcst aAnYcst;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Object objM429constructorimpl3;
        boolean z11;
        Object objM429constructorimpl4;
        Object objM429constructorimpl5;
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
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(this.aXYSYCVY.eszJ2B0a());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str, objM429constructorimpl);
            if (zAreEqual) {
                try {
                    objM429constructorimpl2 = Result.m429constructorimpl(Pg.MY3jR.eszJ2B0a.osx7Pl0E());
                } catch (Throwable th3) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                    objM429constructorimpl2 = null;
                }
                Pg.MY3jR.EnumC0157MY3jR enumC0157MY3jR = (Pg.MY3jR.EnumC0157MY3jR) objM429constructorimpl2;
                int i12 = enumC0157MY3jR == null ? -1 : MY3jR.eszJ2B0a[enumC0157MY3jR.ordinal()];
                if (i12 == 1) {
                    return new Tg.MY3jR(true, 0.0d, CollectionsKt.emptyList());
                }
                if (i12 == 2 && !z10) {
                    try {
                        objM429constructorimpl3 = Result.m429constructorimpl(Boxing.boxDouble(Pg.MY3jR.eszJ2B0a.zDWsfFRp()));
                    } catch (Throwable th4) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM429constructorimpl3 = Result.m429constructorimpl(ResultKt.createFailure(th4));
                    }
                    Double dBoxDouble = Boxing.boxDouble(0.0d);
                    if (Result.m435isFailureimpl(objM429constructorimpl3)) {
                        objM429constructorimpl3 = dBoxDouble;
                    }
                    return new Tg.MY3jR(true, ((Number) objM429constructorimpl3).doubleValue(), CollectionsKt.emptyList());
                }
            }
            try {
                Ug.MY3jR mY3jR = this.eszJ2B0a;
                aAnYcst.L$0 = this;
                aAnYcst.Z$0 = zAreEqual;
                aAnYcst.label = 1;
                Object objAXYSYCVY = mY3jR.aXYSYCVY(str, aAnYcst);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAXYSYCVY;
                z11 = zAreEqual;
            } catch (Throwable th5) {
                th = th5;
                z11 = zAreEqual;
                Result.Companion companion5 = Result.INSTANCE;
                objM429constructorimpl4 = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = aAnYcst.Z$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th6) {
                th = th6;
                Result.Companion companion6 = Result.INSTANCE;
                objM429constructorimpl4 = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM429constructorimpl4 = Result.m429constructorimpl((p597th.AAnYcst) obj);
        p597th.AAnYcst aAnYcst2 = (p597th.AAnYcst) (Result.m435isFailureimpl(objM429constructorimpl4) ? null : objM429constructorimpl4);
        if (aAnYcst2 == null) {
            return Tg.MY3jR.zDWsfFRp.eszJ2B0a();
        }
        try {
            objM429constructorimpl5 = Result.m429constructorimpl(GTMLoader.eszJ2B0a.yiLiUsMh());
        } catch (Throwable th7) {
            Result.Companion companion7 = Result.INSTANCE;
            objM429constructorimpl5 = Result.m429constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl5)) {
            objM429constructorimpl5 = "4101";
        }
        Tg.MY3jR mY3jREszJ2B0a = Tg.AAnYcst.eszJ2B0a(aAnYcst2, (String) objM429constructorimpl5);
        if (z11 && mY3jREszJ2B0a.ivfTYNl()) {
            try {
                if (mY3jREszJ2B0a.osx7Pl0E()) {
                    Pg.MY3jR.eszJ2B0a.eLbhX59K(mY3jREszJ2B0a.zDWsfFRp());
                } else {
                    Pg.MY3jR.eszJ2B0a.aXYSYCVY();
                }
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th8) {
                Result.Companion companion8 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th8));
            }
        }
        return mY3jREszJ2B0a;
    }
}
