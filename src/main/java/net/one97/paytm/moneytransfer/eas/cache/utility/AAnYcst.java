package net.one97.paytm.moneytransfer.eas.cache.utility;

import android.content.Context;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.eas.cache.db.CacheDatabase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.cache.utility.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(AAnYcst.zDWsfFRp());
        }
    });
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1649AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C1649AAnYcst(Continuation<? super C1649AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.aXYSYCVY(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.ivfTYNl(null, null, this);
        }
    }

    public static final int zDWsfFRp() {
        return SvaBAkIt.aXYSYCVY.eLbhX59K().getIntfromGTM("receiver_detail_count", 40);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0158, code lost:
    
        if (r0.zDWsfFRp(r2, r3) == r4) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aXYSYCVY(android.content.Context r19, p780zo.ValidateVpaResponse r20, java.lang.String r21, java.lang.String r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst.aXYSYCVY(android.content.Context, zo.N1vNRFSd, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int dUI84() {
        return ((Number) aXYSYCVY.getValue()).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00fe A[Catch: Exception -> 0x0039, TRY_ENTER, TryCatch #0 {Exception -> 0x0039, blocks: (B:15:0x0034, B:53:0x00e9, B:56:0x00fe, B:58:0x0104, B:61:0x0112, B:63:0x0118, B:68:0x0122, B:70:0x0128, B:74:0x0130, B:76:0x0136, B:78:0x013c, B:46:0x00b7, B:48:0x00c4, B:39:0x008e, B:41:0x0094, B:42:0x0097), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x0118 A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:15:0x0034, B:53:0x00e9, B:56:0x00fe, B:58:0x0104, B:61:0x0112, B:63:0x0118, B:68:0x0122, B:70:0x0128, B:74:0x0130, B:76:0x0136, B:78:0x013c, B:46:0x00b7, B:48:0x00c4, B:39:0x008e, B:41:0x0094, B:42:0x0097), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x011e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0121  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128 A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:15:0x0034, B:53:0x00e9, B:56:0x00fe, B:58:0x0104, B:61:0x0112, B:63:0x0118, B:68:0x0122, B:70:0x0128, B:74:0x0130, B:76:0x0136, B:78:0x013c, B:46:0x00b7, B:48:0x00c4, B:39:0x008e, B:41:0x0094, B:42:0x0097), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0136 A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:15:0x0034, B:53:0x00e9, B:56:0x00fe, B:58:0x0104, B:61:0x0112, B:63:0x0118, B:68:0x0122, B:70:0x0128, B:74:0x0130, B:76:0x0136, B:78:0x013c, B:46:0x00b7, B:48:0x00c4, B:39:0x008e, B:41:0x0094, B:42:0x0097), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0159, code lost:
    
        if (r0.ivfTYNl(r4, r8, r7, r5, r2, r10, r9) == r1) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eLbhX59K(android.content.Context r14, p780zo.ValidateVpaResponse r15, java.lang.String r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst.eLbhX59K(android.content.Context, zo.N1vNRFSd, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(Context context, String str, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objAXYSYCVY = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objAXYSYCVY);
                if (str != null && str.length() != 0) {
                    Se.MY3jR mY3jRRtsRj = CacheDatabase.INSTANCE.eszJ2B0a(context).rtsRj();
                    rfq3aa8.L$0 = context;
                    rfq3aa8.label = 1;
                    objAXYSYCVY = mY3jRRtsRj.aXYSYCVY(str, rfq3aa8);
                    if (objAXYSYCVY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = (Context) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
            Te.MY3jR mY3jR = (Te.MY3jR) objAXYSYCVY;
            Objects.toString(mY3jR);
            return mY3jR;
        } catch (Exception e10) {
            Context context2 = context;
            e10.getMessage();
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(SvaBAkIt.aXYSYCVY.eLbhX59K(), context2, "getCacheByMid :  " + e10.getMessage(), "EAS", "mt-db", null, 16, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(Context context, String str, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objEszJ2B0a = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objEszJ2B0a);
                if (str != null && str.length() != 0) {
                    Se.MY3jR mY3jRRtsRj = CacheDatabase.INSTANCE.eszJ2B0a(context).rtsRj();
                    lNd998w.L$0 = context;
                    lNd998w.label = 1;
                    objEszJ2B0a = mY3jRRtsRj.eszJ2B0a(str, lNd998w);
                    if (objEszJ2B0a == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = (Context) lNd998w.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
            Te.MY3jR mY3jR = (Te.MY3jR) objEszJ2B0a;
            Objects.toString(mY3jR);
            return mY3jR;
        } catch (Exception e10) {
            Context context2 = context;
            e10.getMessage();
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(SvaBAkIt.aXYSYCVY.eLbhX59K(), context2, "getCacheByVPA :  " + e10.getMessage(), "EAS", "mt-db", null, 16, null);
        }
    }
}
