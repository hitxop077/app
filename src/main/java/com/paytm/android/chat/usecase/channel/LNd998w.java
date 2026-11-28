package com.paytm.android.chat.usecase.channel;

import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements RFQ3AA8 {
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.eszJ2B0a(null, null, false, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.android.chat.usecase.channel.AAnYcst.values().length];
            try {
                iArr[com.paytm.android.chat.usecase.channel.AAnYcst.BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.android.chat.usecase.channel.AAnYcst.UNBLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public LNd998w(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = sharedPrefs;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.RFQ3AA8
    public Object eszJ2B0a(String str, p672w2.U080F u080f, boolean z10, com.paytm.android.chat.usecase.channel.AAnYcst aAnYcst, String str2, Continuation continuation) {
        AAnYcst aAnYcst2;
        Object objM429constructorimpl;
        com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR;
        com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR2;
        Object c1015MY3jR;
        if (continuation instanceof AAnYcst) {
            aAnYcst2 = (AAnYcst) continuation;
            int i10 = aAnYcst2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst2.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst2 = new AAnYcst(continuation);
            }
        } else {
            aAnYcst2 = new AAnYcst(continuation);
        }
        Object obj = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                int i12 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
                if (i12 == 1) {
                    com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR3 = new com.paytm.android.chat.bean.jsonbean.MY3jR();
                    mY3jR3.setBlockUserId(x2.N1vNRFSd.MY3jR.eLbhX59K(u080f.oG3PNj(), null, 1, null));
                    mY3jR3.setUserId(this.aXYSYCVY.getUserId());
                    mY3jR3.setMarkAsFraud(z10);
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                    CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                    aAnYcst2.L$0 = aAnYcst;
                    aAnYcst2.L$1 = mY3jR3;
                    aAnYcst2.label = 1;
                    if (rfq3aa8.uTIfLNK0(mY3jR3, userFacing, str2, aAnYcst2) != coroutine_suspended) {
                        mY3jR = mY3jR3;
                        c1015MY3jR = new com.paytm.android.chat.usecase.channel.MY3jR.C1015MY3jR(mY3jR);
                    }
                } else {
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR4 = new com.paytm.android.chat.bean.jsonbean.MY3jR();
                    mY3jR4.setBlockUserId(x2.N1vNRFSd.MY3jR.eLbhX59K(u080f.oG3PNj(), null, 1, null));
                    mY3jR4.setUserId(this.aXYSYCVY.getUserId());
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
                    CJRCommonNetworkCall.UserFacing userFacing2 = CJRCommonNetworkCall.UserFacing.USER_FACING;
                    aAnYcst2.L$0 = aAnYcst;
                    aAnYcst2.L$1 = mY3jR4;
                    aAnYcst2.label = 2;
                    if (rfq3aa9.q1ORKN(mY3jR4, userFacing2, str2, aAnYcst2) != coroutine_suspended) {
                        mY3jR2 = mY3jR4;
                        c1015MY3jR = new com.paytm.android.chat.usecase.channel.MY3jR.LNd998w(mY3jR2);
                    }
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                mY3jR = (com.paytm.android.chat.bean.jsonbean.MY3jR) aAnYcst2.L$1;
                aAnYcst = (com.paytm.android.chat.usecase.channel.AAnYcst) aAnYcst2.L$0;
                ResultKt.throwOnFailure(obj);
                c1015MY3jR = new com.paytm.android.chat.usecase.channel.MY3jR.C1015MY3jR(mY3jR);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR2 = (com.paytm.android.chat.bean.jsonbean.MY3jR) aAnYcst2.L$1;
                aAnYcst = (com.paytm.android.chat.usecase.channel.AAnYcst) aAnYcst2.L$0;
                ResultKt.throwOnFailure(obj);
                c1015MY3jR = new com.paytm.android.chat.usecase.channel.MY3jR.LNd998w(mY3jR2);
            }
            objM429constructorimpl = Result.m429constructorimpl(c1015MY3jR);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            U2.MY3jR mY3jRDUI84 = AppUtilKt.dUI84(thM432exceptionOrNullimpl);
            if (mY3jRDUI84 != null && (mY3jRDUI84.getErrorCode() == 410 || mY3jRDUI84.getErrorCode() == 401 || mY3jRDUI84.getErrorCode() == 403)) {
                return com.paytm.android.chat.usecase.channel.MY3jR.RFQ3AA8.eszJ2B0a;
            }
            new com.paytm.android.chat.usecase.channel.MY3jR.AAnYcst(aAnYcst);
        }
        com.paytm.android.chat.usecase.channel.MY3jR mY3jR5 = (com.paytm.android.chat.usecase.channel.MY3jR) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        return mY3jR5 == null ? new com.paytm.android.chat.usecase.channel.MY3jR.AAnYcst(aAnYcst) : mY3jR5;
    }
}
