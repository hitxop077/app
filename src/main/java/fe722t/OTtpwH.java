package fe722t;

import android.content.Context;
import app.metrics.analytics.NativeCrypto;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class OTtpwH extends SuspendLambda implements Function2 {
    public int IIO011l0l1;
    public final /* synthetic */ RNKsLmd IIllllIO;
    public String O010OlO1O1;
    public String OI0Ol00lIIll;
    public final /* synthetic */ GAJbYy OIII1llI0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTtpwH(RNKsLmd rNKsLmd, GAJbYy gAJbYy, Continuation continuation) {
        super(2, continuation);
        this.IIllllIO = rNKsLmd;
        this.OIII1llI0 = gAJbYy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OTtpwH(this.IIllllIO, this.OIII1llI0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new OTtpwH(this.IIllllIO, this.OIII1llI0, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strAXYSYCVY;
        Object objOZ7qYn;
        String str7;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.IIO011l0l1;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            String strQ1ORKN = RNKsLmd.q1ORKN(this.IIllllIO, this.OIII1llI0.zDWsfFRp());
            String strAXYSYCVY2 = HicDZW.aXYSYCVY(this.OIII1llI0.eszJ2B0a());
            String strAXYSYCVY3 = this.OIII1llI0.aXYSYCVY();
            if (strAXYSYCVY3 == null) {
                strAXYSYCVY3 = "";
            }
            String strOsx7Pl0E = this.OIII1llI0.osx7Pl0E();
            if (strOsx7Pl0E == null) {
                strOsx7Pl0E = "";
            }
            String strIvfTYNl = this.OIII1llI0.ivfTYNl();
            if (strIvfTYNl == null) {
                strIvfTYNl = "";
            }
            String strELbhX59K = this.OIII1llI0.eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            str = strAXYSYCVY3 + strOsx7Pl0E + strIvfTYNl + strELbhX59K + strAXYSYCVY2 + strQ1ORKN;
            ZKBAd zKBAd = ZKBAd.eszJ2B0a;
            Context context = this.IIllllIO.aXYSYCVY;
            this.OI0Ol00lIIll = str;
            this.IIO011l0l1 = 1;
            obj = zKBAd.eszJ2B0a(context, str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i10 == 1) {
            str = this.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i10 == 2) {
                str2 = this.O010OlO1O1;
                str3 = this.OI0Ol00lIIll;
                ResultKt.throwOnFailure(obj);
                str4 = (String) obj;
                if (str4 != null) {
                    throw new IllegalStateException(NativeCrypto.gA0EO());
                }
                O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
                Context context2 = this.IIllllIO.aXYSYCVY;
                this.OI0Ol00lIIll = str3;
                this.O010OlO1O1 = str2;
                this.IIO011l0l1 = 3;
                obj = o4Wup9pT.eszJ2B0a(context2, str4, this);
                if (obj != coroutine_suspended) {
                    str5 = str3;
                    str6 = (String) obj;
                    if (str6.length() == 0) {
                        throw new IllegalStateException(NativeCrypto.rrOpSI());
                    }
                    strAXYSYCVY = CkUmZ9.aXYSYCVY(str6, str5);
                    RNKsLmd rNKsLmd = this.IIllllIO;
                    this.OI0Ol00lIIll = str2;
                    this.O010OlO1O1 = strAXYSYCVY;
                    this.IIO011l0l1 = 4;
                    objOZ7qYn = RNKsLmd.oZ7qYn(rNKsLmd, this);
                    if (objOZ7qYn != coroutine_suspended) {
                        str7 = strAXYSYCVY;
                        obj = objOZ7qYn;
                    }
                }
                return coroutine_suspended;
            }
            if (i10 == 3) {
                str2 = this.O010OlO1O1;
                str5 = this.OI0Ol00lIIll;
                ResultKt.throwOnFailure(obj);
                str6 = (String) obj;
                if (str6.length() == 0) {
                    throw new IllegalStateException(NativeCrypto.rrOpSI());
                }
                strAXYSYCVY = CkUmZ9.aXYSYCVY(str6, str5);
                RNKsLmd rNKsLmd2 = this.IIllllIO;
                this.OI0Ol00lIIll = str2;
                this.O010OlO1O1 = strAXYSYCVY;
                this.IIO011l0l1 = 4;
                objOZ7qYn = RNKsLmd.oZ7qYn(rNKsLmd2, this);
                if (objOZ7qYn != coroutine_suspended) {
                    str7 = strAXYSYCVY;
                    obj = objOZ7qYn;
                }
                return coroutine_suspended;
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str7 = this.O010OlO1O1;
            str2 = this.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
        }
        String str8 = (String) obj;
        return new PxxW8Q1(str2, str7, str8 != null ? str8 : "");
        String str9 = (String) obj;
        RNKsLmd rNKsLmd3 = this.IIllllIO;
        this.OI0Ol00lIIll = str;
        this.O010OlO1O1 = str9;
        this.IIO011l0l1 = 2;
        Object objDUI84 = RNKsLmd.dUI84(rNKsLmd3, this);
        if (objDUI84 != coroutine_suspended) {
            String str10 = str;
            str2 = str9;
            obj = objDUI84;
            str3 = str10;
            str4 = (String) obj;
            if (str4 != null) {
                throw new IllegalStateException(NativeCrypto.gA0EO());
            }
            O4Wup9pT o4Wup9pT2 = O4Wup9pT.eszJ2B0a;
            Context context3 = this.IIllllIO.aXYSYCVY;
            this.OI0Ol00lIIll = str3;
            this.O010OlO1O1 = str2;
            this.IIO011l0l1 = 3;
            obj = o4Wup9pT2.eszJ2B0a(context3, str4, this);
            if (obj != coroutine_suspended) {
                str5 = str3;
                str6 = (String) obj;
                if (str6.length() == 0) {
                    throw new IllegalStateException(NativeCrypto.rrOpSI());
                }
                strAXYSYCVY = CkUmZ9.aXYSYCVY(str6, str5);
                RNKsLmd rNKsLmd4 = this.IIllllIO;
                this.OI0Ol00lIIll = str2;
                this.O010OlO1O1 = strAXYSYCVY;
                this.IIO011l0l1 = 4;
                objOZ7qYn = RNKsLmd.oZ7qYn(rNKsLmd4, this);
                if (objOZ7qYn != coroutine_suspended) {
                    str7 = strAXYSYCVY;
                    obj = objOZ7qYn;
                    String str11 = (String) obj;
                    return new PxxW8Q1(str2, str7, str11 != null ? str11 : "");
                }
            }
        }
        return coroutine_suspended;
    }
}
