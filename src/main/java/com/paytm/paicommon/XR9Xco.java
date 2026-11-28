package com.paytm.paicommon;

import android.content.Context;
import com.paytm.paicommon.schedulers.SyncEventJob;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XR9Xco.this.eszJ2B0a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00d6: MOVE (r13 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:215), block:B:51:0x00d5 */
    public final Object eszJ2B0a(Context context, p6.LNd998w.MY3jR mY3jR, Continuation continuation) {
        MY3jR mY3jR2;
        Exception exc;
        p6.LNd998w.MY3jR mY3jR3;
        if (continuation instanceof MY3jR) {
            mY3jR2 = (MY3jR) continuation;
            int i10 = mY3jR2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR2.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR2 = new MY3jR(continuation);
            }
        } else {
            mY3jR2 = new MY3jR(continuation);
        }
        MY3jR mY3jR4 = mY3jR2;
        Object objZDWsfFRp = mY3jR4.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR4.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZDWsfFRp);
                try {
                    p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
                    bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("Sync Event Job has started.. ", new Object[0]);
                    HicDZW hicDZWEImdmIyv = HicDZW.bsO5Vo.eImdmIyv(context != null ? context.getApplicationContext() : null, mY3jR);
                    try {
                        if (hicDZWEImdmIyv == null) {
                            SyncEventJob.INSTANCE.eLbhX59K(0);
                            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("SDK Disabled state!!!! Canceling job", new Object[0]);
                            androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                            return mY3jREszJ2B0a;
                        }
                        p466p6.RFQ3AA8 rfq3aa8AXYSYCVY = hicDZWEImdmIyv.kOOHmYh().eLbhX59K().aXYSYCVY();
                        p282j6.MY3jR mY3jRAXYSYCVY = hicDZWEImdmIyv.kOOHmYh().aXYSYCVY();
                        if ((rfq3aa8AXYSYCVY != null ? rfq3aa8AXYSYCVY.getServerEndPoints() : null) == null || mY3jRAXYSYCVY == null) {
                            SyncEventJob.INSTANCE.eLbhX59K(0);
                            androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a2 = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure(...)");
                            return mY3jREszJ2B0a2;
                        }
                        try {
                            com.paytm.paicommon.schedulers.AAnYcst aAnYcst = com.paytm.paicommon.schedulers.AAnYcst.eszJ2B0a;
                            com.paytm.paicommon.schedulers.MY3jR mY3jREszJ2B0a3 = hicDZWEImdmIyv.kOOHmYh().eszJ2B0a();
                            mY3jR4.L$0 = mY3jR;
                            mY3jR4.label = 1;
                            try {
                                objZDWsfFRp = aAnYcst.zDWsfFRp(rfq3aa8AXYSYCVY, mY3jRAXYSYCVY, mY3jREszJ2B0a3, false, mY3jR, mY3jR4);
                                if (objZDWsfFRp == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mY3jR = mY3jR;
                            } catch (p344l6.MY3jR unused) {
                                mY3jR = mY3jR;
                                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).eszJ2B0a("Do not retry exception rescheduling cancelled", new Object[0]);
                                SyncEventJob.INSTANCE.eLbhX59K(0);
                                androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a4 = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a4, "failure(...)");
                                return mY3jREszJ2B0a4;
                            }
                        } catch (p344l6.MY3jR unused2) {
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        mY3jR = mY3jR3;
                    }
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                }
                exc.getMessage();
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).eLbhX59K(exc);
                androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a5 = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a5, "failure(...)");
                return mY3jREszJ2B0a5;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p6.LNd998w.MY3jR) mY3jR4.L$0;
            try {
                ResultKt.throwOnFailure(objZDWsfFRp);
            } catch (p344l6.MY3jR unused3) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).eszJ2B0a("Do not retry exception rescheduling cancelled", new Object[0]);
                SyncEventJob.INSTANCE.eLbhX59K(0);
                androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a6 = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a6, "failure(...)");
                return mY3jREszJ2B0a6;
            }
            if (((Boolean) objZDWsfFRp).booleanValue()) {
                SyncEventJob.INSTANCE.eLbhX59K(0);
                androidx.work.XR9Xco.MY3jR mY3jRELbhX59K = androidx.work.XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNull(mY3jRELbhX59K);
                return mY3jRELbhX59K;
            }
            SyncEventJob.Companion companion = SyncEventJob.INSTANCE;
            if (companion.aXYSYCVY() < 3) {
                companion.eLbhX59K(companion.aXYSYCVY() + 1);
                androidx.work.XR9Xco.MY3jR mY3jRAXYSYCVY2 = androidx.work.XR9Xco.MY3jR.aXYSYCVY();
                Intrinsics.checkNotNull(mY3jRAXYSYCVY2);
                return mY3jRAXYSYCVY2;
            }
            companion.eLbhX59K(0);
            androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a7 = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a7);
            return mY3jREszJ2B0a7;
        } catch (Exception e12) {
            e = e12;
        }
    }
}
