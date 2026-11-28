package p269io.ktor.client.statement;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import p269io.ktor.utils.io.LNd998w;
import p409na.LksRT6;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.aXYSYCVY(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.eszJ2B0a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object aXYSYCVY(RFQ3AA8 rfq3aa8, Charset charset, Continuation continuation) {
        AAnYcst aAnYcst;
        KType kTypeTypeOf;
        CharsetDecoder charsetDecoder;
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
        Object objEszJ2B0a = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            Charset charsetEszJ2B0a = LksRT6.eszJ2B0a(rfq3aa8);
            if (charsetEszJ2B0a != null) {
                charset = charsetEszJ2B0a;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            p269io.ktor.client.call.AAnYcst aAnYcstD2pAT = rfq3aa8.d2pAT();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Gyx10a.class);
            try {
                kTypeTypeOf = Reflection.typeOf(Gyx10a.class);
            } catch (Throwable unused) {
                kTypeTypeOf = null;
            }
            p651va.MY3jR mY3jR = new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf);
            aAnYcst.L$0 = charsetDecoderNewDecoder;
            aAnYcst.label = 1;
            objEszJ2B0a = aAnYcstD2pAT.eszJ2B0a(mY3jR, aAnYcst);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charsetDecoder = (CharsetDecoder) aAnYcst.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        if (objEszJ2B0a == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.io.Source");
        }
        Intrinsics.checkNotNull(charsetDecoder);
        return p680wa.AAnYcst.aXYSYCVY(charsetDecoder, (Gyx10a) objEszJ2B0a, 0, 2, null);
    }

    public static /* synthetic */ Object eLbhX59K(RFQ3AA8 rfq3aa8, Charset charset, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return aXYSYCVY(rfq3aa8, charset, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eszJ2B0a(RFQ3AA8 rfq3aa8, Continuation continuation) {
        MY3jR mY3jR;
        KType kTypeTypeOf;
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
        Object objEszJ2B0a = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            p269io.ktor.client.call.AAnYcst aAnYcstD2pAT = rfq3aa8.d2pAT();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LNd998w.class);
            try {
                kTypeTypeOf = Reflection.typeOf(LNd998w.class);
            } catch (Throwable unused) {
                kTypeTypeOf = null;
            }
            p651va.MY3jR mY3jR2 = new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf);
            mY3jR.label = 1;
            objEszJ2B0a = aAnYcstD2pAT.eszJ2B0a(mY3jR2, mY3jR);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        if (objEszJ2B0a != null) {
            return (LNd998w) objEszJ2B0a;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
    }

    public static final p317ka.AAnYcst zDWsfFRp(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        return rfq3aa8.d2pAT().zDWsfFRp();
    }
}
