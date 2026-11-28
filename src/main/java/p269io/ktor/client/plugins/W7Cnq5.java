package p269io.ktor.client.plugins;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import ku.RFQ3AA8;
import p269io.ktor.client.HicDZW;
import p269io.ktor.client.call.AAnYcst;
import p269io.ktor.client.call.LNd998w;
import p269io.ktor.client.statement.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 {
    public static final RFQ3AA8 aXYSYCVY;
    public static final p499qa.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(rfq3aa8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:44:0x00ef A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int iCn2fu;
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa8;
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa8IvfTYNl;
            int i10;
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa9;
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa10;
            String str;
            Throwable o0DWnU;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p269io.ktor.client.statement.RFQ3AA8 rfq3aa11 = (p269io.ktor.client.statement.RFQ3AA8) this.L$0;
                    if (!((Boolean) rfq3aa11.d2pAT().xh7Miikf().ivfTYNl(VI3TfJlk.zPJpxWz())).booleanValue()) {
                        W7Cnq5.aXYSYCVY.trace("Skipping default response validation for " + rfq3aa11.d2pAT().zDWsfFRp().getUrl());
                        return Unit.INSTANCE;
                    }
                    iCn2fu = rfq3aa11.ivfTYNl().cn2fu();
                    AAnYcst aAnYcstD2pAT = rfq3aa11.d2pAT();
                    if (iCn2fu < 300 || aAnYcstD2pAT.xh7Miikf().eszJ2B0a(W7Cnq5.eszJ2B0a)) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = rfq3aa11;
                    this.I$0 = iCn2fu;
                    this.label = 1;
                    Object objEszJ2B0a = LNd998w.eszJ2B0a(aAnYcstD2pAT, this);
                    if (objEszJ2B0a != coroutine_suspended) {
                        rfq3aa8 = rfq3aa11;
                        obj = objEszJ2B0a;
                    }
                    return coroutine_suspended;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.I$0;
                    rfq3aa10 = (p269io.ktor.client.statement.RFQ3AA8) this.L$1;
                    rfq3aa9 = (p269io.ktor.client.statement.RFQ3AA8) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        str = (String) obj;
                    } catch (p680wa.RFQ3AA8 unused) {
                        str = "<body failed decoding>";
                    }
                    if (300 > i10 && i10 < 400) {
                        o0DWnU = new UjGBKKw(rfq3aa10, str);
                    } else if (400 > i10 && i10 < 500) {
                        o0DWnU = new N1vNRFSd(rfq3aa10, str);
                    } else if (500 <= i10 || i10 >= 600) {
                        o0DWnU = new O0DWnU(rfq3aa10, str);
                    } else {
                        o0DWnU = new BgOcqi(rfq3aa10, str);
                    }
                    W7Cnq5.aXYSYCVY.trace("Default response validation for " + rfq3aa9.d2pAT().zDWsfFRp().getUrl() + " failed with " + o0DWnU);
                    throw o0DWnU;
                }
                iCn2fu = this.I$0;
                rfq3aa8 = (p269io.ktor.client.statement.RFQ3AA8) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = rfq3aa8;
                this.L$1 = rfq3aa8IvfTYNl;
                this.I$0 = iCn2fu;
                this.label = 2;
                Object objELbhX59K = N1vNRFSd.eLbhX59K(rfq3aa8IvfTYNl, null, this, 1, null);
                if (objELbhX59K != coroutine_suspended) {
                    i10 = iCn2fu;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                    obj = objELbhX59K;
                    rfq3aa9 = rfq3aa8;
                    str = (String) obj;
                    if (300 > i10) {
                        if (400 > i10) {
                            if (500 <= i10) {
                                o0DWnU = new O0DWnU(rfq3aa10, str);
                            } else {
                                o0DWnU = new O0DWnU(rfq3aa10, str);
                            }
                        } else if (500 <= i10) {
                            o0DWnU = new O0DWnU(rfq3aa10, str);
                        } else {
                            o0DWnU = new O0DWnU(rfq3aa10, str);
                        }
                    } else if (400 > i10) {
                        if (500 <= i10) {
                            o0DWnU = new O0DWnU(rfq3aa10, str);
                        } else {
                            o0DWnU = new O0DWnU(rfq3aa10, str);
                        }
                    } else if (500 <= i10) {
                        o0DWnU = new O0DWnU(rfq3aa10, str);
                    } else {
                        o0DWnU = new O0DWnU(rfq3aa10, str);
                    }
                    W7Cnq5.aXYSYCVY.trace("Default response validation for " + rfq3aa9.d2pAT().zDWsfFRp().getUrl() + " failed with " + o0DWnU);
                    throw o0DWnU;
                }
                return coroutine_suspended;
            } catch (p680wa.RFQ3AA8 unused2) {
                i10 = iCn2fu;
                rfq3aa9 = rfq3aa8;
                rfq3aa10 = rfq3aa8IvfTYNl;
                str = "<body failed decoding>";
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            aAnYcst.xh7Miikf().eLbhX59K(W7Cnq5.eszJ2B0a, Unit.INSTANCE);
            rfq3aa8IvfTYNl = aAnYcst.ivfTYNl();
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Unit.class);
        try {
            kTypeTypeOf = Reflection.typeOf(Unit.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eszJ2B0a = new p499qa.MY3jR("ValidateMark", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
        aXYSYCVY = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.DefaultResponseValidation");
    }

    public static final Unit ivfTYNl(HicDZW hicDZW, SFMiYa HttpResponseValidator) {
        Intrinsics.checkNotNullParameter(HttpResponseValidator, "$this$HttpResponseValidator");
        HttpResponseValidator.zDWsfFRp(hicDZW.oZ7qYn());
        HttpResponseValidator.ivfTYNl(new MY3jR(null));
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(final HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        VI3TfJlk.osx7Pl0E(hicDZW, new Function1() { // from class: io.ktor.client.plugins.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.ivfTYNl(hicDZW, (SFMiYa) obj);
            }
        });
    }
}
