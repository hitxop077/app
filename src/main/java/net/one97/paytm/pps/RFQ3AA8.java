package net.one97.paytm.pps;

import fe722t.GAJbYy;
import fe722t.PxxW8Q1;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pps.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.qLLw0g();
        }
    });
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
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
            return RFQ3AA8.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR {
        public final Map aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String rjljd6i;
        public final String zDWsfFRp;

        public MY3jR(String payload, Map headers, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.eszJ2B0a = payload;
            this.aXYSYCVY = headers;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = str4;
            this.dUI84 = str5;
            this.oZ7qYn = str6;
            this.rjljd6i = str7;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i);
        }

        public final Map eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zDWsfFRp;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ivfTYNl;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.osx7Pl0E;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.dUI84;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.oZ7qYn;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.rjljd6i;
            return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.osx7Pl0E;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "ApiSignParams(payload=" + this.eszJ2B0a + ", headers=" + this.aXYSYCVY + ", url=" + this.eLbhX59K + ", method=" + this.zDWsfFRp + ", nonce=" + this.ivfTYNl + ", timestamp=" + this.osx7Pl0E + ", atsToken=" + this.dUI84 + ", clientSessionId=" + this.oZ7qYn + ", clientDeviceId=" + this.rjljd6i + ")";
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pps.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C1941RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1941RFQ3AA8(Continuation<? super C1941RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.oZ7qYn(null, this);
        }
    }

    public static final fe722t.AAnYcst qLLw0g() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        fe722t.AAnYcst.MY3jR mY3jR = fe722t.AAnYcst.eszJ2B0a;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        fe722t.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(companion.aXYSYCVY(), String.valueOf(Bv3FS.eszJ2B0a.rjljd6i(companion.aXYSYCVY())));
        LksRT6.eszJ2B0a.zPJpxWz("success", "0", "app_launch", System.currentTimeMillis() - jCurrentTimeMillis);
        return aAnYcstEszJ2B0a;
    }

    public final GAJbYy aXYSYCVY(MY3jR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        GAJbYy.MY3jR mY3jR = new GAJbYy.MY3jR(params.zDWsfFRp());
        for (Map.Entry entry : params.eszJ2B0a().entrySet()) {
            mY3jR.aXYSYCVY((String) entry.getKey(), (String) entry.getValue());
        }
        String strOsx7Pl0E = params.osx7Pl0E();
        if (strOsx7Pl0E != null) {
            mY3jR.osx7Pl0E(strOsx7Pl0E);
        }
        String strAXYSYCVY = params.aXYSYCVY();
        if (strAXYSYCVY != null) {
            mY3jR.eLbhX59K(strAXYSYCVY);
        }
        String strELbhX59K = params.eLbhX59K();
        if (strELbhX59K != null) {
            mY3jR.zDWsfFRp(strELbhX59K);
        }
        String strIvfTYNl = params.ivfTYNl();
        if (strIvfTYNl != null) {
            mY3jR.ivfTYNl(strIvfTYNl);
        }
        return mY3jR.eszJ2B0a();
    }

    public final Object dUI84(Continuation continuation) {
        return zDWsfFRp().zDWsfFRp(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [T] */
    public final Object eLbhX59K(Continuation continuation) throws Exception {
        AAnYcst aAnYcst;
        Ref.ObjectRef objectRef;
        Exception exc;
        Ref.ObjectRef objectRef2;
        String str;
        long j10;
        String message;
        ?? Take;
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
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = aAnYcst.J$0;
            objectRef2 = (Ref.ObjectRef) aAnYcst.L$2;
            objectRef = (Ref.ObjectRef) aAnYcst.L$1;
            String str2 = (String) aAnYcst.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                str = str2;
                LksRT6.eszJ2B0a.ivfTYNl((String) objectRef.element, (String) objectRef2.element, str, System.currentTimeMillis() - j10);
                return Unit.INSTANCE;
            } catch (Exception e10) {
                exc = e10;
                objectRef.element = "-2";
                message = exc.getMessage();
                if (message != null) {
                    Take = StringsKt.take(message, 90);
                } else {
                    Take = 0;
                }
                if (Take == 0) {
                    Take = "";
                }
                objectRef2.element = Take;
                throw exc;
            }
        }
        ResultKt.throwOnFailure(obj);
        String strELbhX59K = LksRT6.eszJ2B0a.eLbhX59K();
        objectRef = new Ref.ObjectRef();
        objectRef.element = "success";
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "0";
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            fe722t.AAnYcst aAnYcstZDWsfFRp = eszJ2B0a.zDWsfFRp();
            aAnYcst.L$0 = strELbhX59K;
            aAnYcst.L$1 = objectRef;
            aAnYcst.L$2 = objectRef3;
            aAnYcst.J$0 = jCurrentTimeMillis;
            aAnYcst.label = 1;
            if (aAnYcstZDWsfFRp.eLbhX59K(aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strELbhX59K;
            objectRef2 = objectRef3;
            j10 = jCurrentTimeMillis;
            LksRT6.eszJ2B0a.ivfTYNl((String) objectRef.element, (String) objectRef2.element, str, System.currentTimeMillis() - j10);
            return Unit.INSTANCE;
        } catch (Exception e11) {
            exc = e11;
            objectRef2 = objectRef3;
            objectRef.element = "-2";
            message = exc.getMessage();
            if (message != null) {
                Take = StringsKt.take(message, 90);
            } else {
                Take = 0;
            }
            if (Take == 0) {
                Take = "";
            }
            objectRef2.element = Take;
            throw exc;
        }
    }

    public final fe722t.AAnYcst ivfTYNl() {
        return (fe722t.AAnYcst) aXYSYCVY.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(MY3jR mY3jR, Continuation continuation) {
        C1941RFQ3AA8 c1941rfq3aa8;
        if (continuation instanceof C1941RFQ3AA8) {
            c1941rfq3aa8 = (C1941RFQ3AA8) continuation;
            int i10 = c1941rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1941rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c1941rfq3aa8 = new C1941RFQ3AA8(continuation);
            }
        } else {
            c1941rfq3aa8 = new C1941RFQ3AA8(continuation);
        }
        Object objIvfTYNl = c1941rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1941rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            XR9Xco.eLbhX59K("FdSignerUtils.verifySign url=" + mY3jR.osx7Pl0E() + " method=" + mY3jR.aXYSYCVY() + " " + XR9Xco.osx7Pl0E("payload", mY3jR.zDWsfFRp()));
            GAJbYy gAJbYyAXYSYCVY = aXYSYCVY(mY3jR);
            fe722t.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
            c1941rfq3aa8.L$0 = mY3jR;
            c1941rfq3aa8.label = 1;
            objIvfTYNl = aAnYcstZDWsfFRp.ivfTYNl(gAJbYyAXYSYCVY, c1941rfq3aa8);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (MY3jR) c1941rfq3aa8.L$0;
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        PxxW8Q1 pxxW8Q1 = (PxxW8Q1) objIvfTYNl;
        XR9Xco.zDWsfFRp("FdSignerUtils.verifySign done " + XR9Xco.osx7Pl0E("signedHash", pxxW8Q1.eLbhX59K()) + " " + XR9Xco.osx7Pl0E("hmac", pxxW8Q1.eszJ2B0a()) + " " + XR9Xco.osx7Pl0E("identityToken", pxxW8Q1.aXYSYCVY()));
        mY3jR.osx7Pl0E();
        mY3jR.aXYSYCVY();
        return pxxW8Q1;
    }

    public final Object osx7Pl0E(Continuation continuation) {
        return zDWsfFRp().eszJ2B0a(continuation);
    }

    public final Object rjljd6i(String str, Continuation continuation) {
        return zDWsfFRp().osx7Pl0E(str, continuation);
    }

    public final fe722t.AAnYcst zDWsfFRp() {
        return ivfTYNl();
    }

    public final Object zPJpxWz(String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        return zDWsfFRp().aXYSYCVY(str, str2, str3, str4, str5, continuation);
    }
}
