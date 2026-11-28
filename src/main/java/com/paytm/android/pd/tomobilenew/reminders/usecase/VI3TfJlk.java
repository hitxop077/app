package com.paytm.android.pd.tomobilenew.reminders.usecase;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk implements U080F {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objEszJ2B0a = VI3TfJlk.this.eszJ2B0a(null, null, this);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Result.m428boximpl(objEszJ2B0a);
        }
    }

    public VI3TfJlk(com.paytm.android.pd.common.repo.MY3jR pdRepo, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(pdRepo, "pdRepo");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = pdRepo;
        this.aXYSYCVY = communicator;
    }

    public static /* synthetic */ void eLbhX59K(VI3TfJlk vI3TfJlk, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "ReminderMarkAsPaidUseCase";
        }
        vI3TfJlk.aXYSYCVY(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x005e, Exception -> 0x0064, TryCatch #2 {Exception -> 0x0064, blocks: (B:21:0x005a, B:32:0x0080, B:34:0x0086, B:35:0x0092, B:37:0x0096, B:42:0x00df, B:43:0x00e4), top: B:58:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[Catch: all -> 0x005e, Exception -> 0x0064, TryCatch #2 {Exception -> 0x0064, blocks: (B:21:0x005a, B:32:0x0080, B:34:0x0086, B:35:0x0092, B:37:0x0096, B:42:0x00df, B:43:0x00e4), top: B:58:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[Catch: all -> 0x005e, Exception -> 0x0064, TRY_LEAVE, TryCatch #2 {Exception -> 0x0064, blocks: (B:21:0x005a, B:32:0x0080, B:34:0x0086, B:35:0x0092, B:37:0x0096, B:42:0x00df, B:43:0x00e4), top: B:58:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00df A[Catch: all -> 0x005e, Exception -> 0x0064, TRY_ENTER, TryCatch #2 {Exception -> 0x0064, blocks: (B:21:0x005a, B:32:0x0080, B:34:0x0086, B:35:0x0092, B:37:0x0096, B:42:0x00df, B:43:0x00e4), top: B:58:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0096, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.U080F
    public Object eszJ2B0a(String str, String str2, Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        Throwable th2;
        VI3TfJlk vI3TfJlk;
        VI3TfJlk vI3TfJlk2;
        Object objM429constructorimpl;
        O3.RFQ3AA8 rfq3aa8;
        List listListOf;
        com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd;
        Object objM429constructorimpl2;
        O3.RFQ3AA8 rfq3aa9;
        List listListOf2;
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
        Object objRjljd6i = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objRjljd6i);
                try {
                    osx7Pl0E(str, str2);
                    com.paytm.android.pd.common.repo.MY3jR mY3jR2 = this.eszJ2B0a;
                    mY3jR.L$0 = this;
                    mY3jR.L$1 = str;
                    mY3jR.L$2 = str2;
                    mY3jR.label = 1;
                    objRjljd6i = mY3jR2.rjljd6i(str, str2, mY3jR);
                    if (objRjljd6i != coroutine_suspended) {
                        vI3TfJlk2 = this;
                        n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) objRjljd6i;
                        if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) {
                            vI3TfJlk2.ivfTYNl(str, str2);
                            Result.Companion companion = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(Unit.INSTANCE);
                        } else {
                            if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String str3 = ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eszJ2B0a() + " => " + ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eLbhX59K();
                            vI3TfJlk2.zDWsfFRp(str, str2, str3);
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(new Exception(str3)));
                        }
                        rfq3aa9 = vI3TfJlk2.aXYSYCVY;
                        listListOf2 = CollectionsKt.listOf(str);
                        mY3jR.L$0 = objM429constructorimpl2;
                        mY3jR.L$1 = null;
                        mY3jR.L$2 = null;
                        mY3jR.label = 2;
                        if (rfq3aa9.f4bPf(listListOf2, mY3jR) == coroutine_suspended) {
                            return objM429constructorimpl2;
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    vI3TfJlk2 = this;
                    vI3TfJlk2.zDWsfFRp(str, str2, e.getMessage());
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(e));
                    rfq3aa8 = vI3TfJlk2.aXYSYCVY;
                    listListOf = CollectionsKt.listOf(str);
                    mY3jR.L$0 = objM429constructorimpl;
                    mY3jR.L$1 = null;
                    mY3jR.L$2 = null;
                    mY3jR.label = 3;
                    if (rfq3aa8.f4bPf(listListOf, mY3jR) != coroutine_suspended) {
                        return objM429constructorimpl;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    vI3TfJlk = this;
                    O3.RFQ3AA8 rfq3aa10 = vI3TfJlk.aXYSYCVY;
                    List listListOf3 = CollectionsKt.listOf(str);
                    mY3jR.L$0 = th2;
                    mY3jR.L$1 = null;
                    mY3jR.L$2 = null;
                    mY3jR.label = 4;
                    if (rfq3aa10.f4bPf(listListOf3, mY3jR) != coroutine_suspended) {
                        throw th2;
                    }
                }
            } else {
                if (i11 != 1) {
                    if (i11 == 2) {
                        Object obj = mY3jR.L$0;
                        ResultKt.throwOnFailure(objRjljd6i);
                        return obj;
                    }
                    if (i11 == 3) {
                        Object obj2 = mY3jR.L$0;
                        ResultKt.throwOnFailure(objRjljd6i);
                        return obj2;
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th4 = (Throwable) mY3jR.L$0;
                    ResultKt.throwOnFailure(objRjljd6i);
                    throw th4;
                }
                str2 = (String) mY3jR.L$2;
                str = (String) mY3jR.L$1;
                vI3TfJlk2 = (VI3TfJlk) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(objRjljd6i);
                    n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) objRjljd6i;
                    if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) {
                        vI3TfJlk2.ivfTYNl(str, str2);
                        Result.Companion companion4 = Result.INSTANCE;
                        objM429constructorimpl2 = Result.m429constructorimpl(Unit.INSTANCE);
                    } else {
                        if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String str4 = ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eszJ2B0a() + " => " + ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eLbhX59K();
                        vI3TfJlk2.zDWsfFRp(str, str2, str4);
                        Result.Companion companion5 = Result.INSTANCE;
                        objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(new Exception(str4)));
                    }
                    rfq3aa9 = vI3TfJlk2.aXYSYCVY;
                    listListOf2 = CollectionsKt.listOf(str);
                    mY3jR.L$0 = objM429constructorimpl2;
                    mY3jR.L$1 = null;
                    mY3jR.L$2 = null;
                    mY3jR.label = 2;
                    if (rfq3aa9.f4bPf(listListOf2, mY3jR) == coroutine_suspended) {
                        return objM429constructorimpl2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    vI3TfJlk2.zDWsfFRp(str, str2, e.getMessage());
                    Result.Companion companion6 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(e));
                    rfq3aa8 = vI3TfJlk2.aXYSYCVY;
                    listListOf = CollectionsKt.listOf(str);
                    mY3jR.L$0 = objM429constructorimpl;
                    mY3jR.L$1 = null;
                    mY3jR.L$2 = null;
                    mY3jR.label = 3;
                    if (rfq3aa8.f4bPf(listListOf, mY3jR) != coroutine_suspended) {
                        return objM429constructorimpl;
                    }
                }
            }
        } catch (Throwable th5) {
            th2 = th5;
            vI3TfJlk = i11;
        }
        return coroutine_suspended;
    }

    public final void ivfTYNl(String str, String str2) {
        eLbhX59K(this, "Reminder Mark as Paid Success: recPayId = " + str + ", source = " + str2, null, 2, null);
    }

    public final void osx7Pl0E(String str, String str2) {
        eLbhX59K(this, "Reminder Mark as Paid Triggered: recPayId = " + str + ", source = " + str2, null, 2, null);
    }

    public final void zDWsfFRp(String str, String str2, String str3) {
        eLbhX59K(this, "Reminder Mark as Paid Failure: recPayId = " + str + ", source = " + str2 + ", reason = " + str3, null, 2, null);
    }

    public final void aXYSYCVY(String str, String str2) {
    }
}
