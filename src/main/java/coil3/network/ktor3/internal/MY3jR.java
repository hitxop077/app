package coil3.network.ktor3.internal;

import coil3.network.HicDZW;
import coil3.network.SFMiYa;
import coil3.network.VI3TfJlk;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.statement.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements HicDZW {
    public final p269io.ktor.client.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<VI3TfJlk, Continuation<Object>, Object> $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super VI3TfJlk, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$block, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, Continuation<Object> continuation) {
            return ((AAnYcst) create(rfq3aa8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function2 function2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p269io.ktor.client.statement.RFQ3AA8 rfq3aa8 = (p269io.ktor.client.statement.RFQ3AA8) this.L$0;
                function2 = this.$block;
                this.L$0 = function2;
                this.label = 1;
                obj = LNd998w.osx7Pl0E(rfq3aa8, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            function2 = (Function2) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = null;
            this.label = 2;
            Object objInvoke = function2.invoke(obj, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: renamed from: coil3.network.ktor3.internal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0820MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C0820MY3jR(Continuation<? super C0820MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.ivfTYNl(null, null, null, this);
        }
    }

    public /* synthetic */ MY3jR(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    public static final /* synthetic */ MY3jR aXYSYCVY(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        return new MY3jR(rfq3aa8);
    }

    public static String dUI84(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        return "KtorNetworkClient(httpClient=" + rfq3aa8 + ')';
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object ivfTYNl(p269io.ktor.client.RFQ3AA8 rfq3aa8, SFMiYa sFMiYa, Function2 function2, Continuation continuation) {
        C0820MY3jR c0820MY3jR;
        if (continuation instanceof C0820MY3jR) {
            c0820MY3jR = (C0820MY3jR) continuation;
            int i10 = c0820MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0820MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c0820MY3jR = new C0820MY3jR(continuation);
            }
        } else {
            c0820MY3jR = new C0820MY3jR(continuation);
        }
        Object objZDWsfFRp = c0820MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0820MY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            c0820MY3jR.L$0 = function2;
            c0820MY3jR.L$1 = rfq3aa8;
            c0820MY3jR.label = 1;
            objZDWsfFRp = LNd998w.zDWsfFRp(sFMiYa, c0820MY3jR);
            if (objZDWsfFRp != coroutine_suspended) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZDWsfFRp);
            return objZDWsfFRp;
        }
        rfq3aa8 = (p269io.ktor.client.RFQ3AA8) c0820MY3jR.L$1;
        function2 = (Function2) c0820MY3jR.L$0;
        ResultKt.throwOnFailure(objZDWsfFRp);
        W7Cnq5 w7Cnq5 = new W7Cnq5((p317ka.LNd998w) objZDWsfFRp, rfq3aa8);
        AAnYcst aAnYcst = new AAnYcst(function2, null);
        c0820MY3jR.L$0 = null;
        c0820MY3jR.L$1 = null;
        c0820MY3jR.label = 2;
        Object objAXYSYCVY = w7Cnq5.aXYSYCVY(aAnYcst, c0820MY3jR);
        return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
    }

    public static int osx7Pl0E(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        return rfq3aa8.hashCode();
    }

    public static boolean zDWsfFRp(p269io.ktor.client.RFQ3AA8 rfq3aa8, Object obj) {
        return (obj instanceof MY3jR) && Intrinsics.areEqual(rfq3aa8, ((MY3jR) obj).oZ7qYn());
    }

    public boolean equals(Object obj) {
        return zDWsfFRp(this.eszJ2B0a, obj);
    }

    @Override // coil3.network.HicDZW
    public Object eszJ2B0a(SFMiYa sFMiYa, Function2 function2, Continuation continuation) {
        return ivfTYNl(this.eszJ2B0a, sFMiYa, function2, continuation);
    }

    public int hashCode() {
        return osx7Pl0E(this.eszJ2B0a);
    }

    public final /* synthetic */ p269io.ktor.client.RFQ3AA8 oZ7qYn() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return dUI84(this.eszJ2B0a);
    }

    public static p269io.ktor.client.RFQ3AA8 eLbhX59K(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        return rfq3aa8;
    }
}
