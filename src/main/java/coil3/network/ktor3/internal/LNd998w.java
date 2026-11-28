package coil3.network.ktor3.internal;

import coil3.network.SFMiYa;
import coil3.network.VVpVRy;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p409na.CWlPQz9u;
import p409na.RkdvoZ;
import p409na.U080F;
import p409na.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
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
            return LNd998w.osx7Pl0E(null, this);
        }
    }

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
            return LNd998w.zDWsfFRp(null, this);
        }
    }

    public static final void eLbhX59K(VI3TfJlk vI3TfJlk, VVpVRy vVpVRy) {
        for (Map.Entry entry : vVpVRy.aXYSYCVY().entrySet()) {
            vI3TfJlk.eLbhX59K((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static final VVpVRy ivfTYNl(U080F u080f) {
        VVpVRy.MY3jR mY3jR = new VVpVRy.MY3jR();
        for (Map.Entry entry : u080f.entries()) {
            mY3jR.zDWsfFRp((String) entry.getKey(), (List) entry.getValue());
        }
        return mY3jR.aXYSYCVY();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object osx7Pl0E(p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, Continuation continuation) {
        AAnYcst aAnYcst;
        p269io.ktor.client.statement.RFQ3AA8 rfq3aa9;
        int i10;
        VVpVRy vVpVRy;
        long j10;
        long j11;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i11 = aAnYcst.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i11 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = aAnYcst.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            int iCn2fu = rfq3aa8.ivfTYNl().cn2fu();
            long timestamp = rfq3aa8.eLbhX59K().getTimestamp();
            long timestamp2 = rfq3aa8.zDWsfFRp().getTimestamp();
            VVpVRy vVpVRyIvfTYNl = ivfTYNl(rfq3aa8.eszJ2B0a());
            aAnYcst.L$0 = rfq3aa8;
            aAnYcst.L$1 = vVpVRyIvfTYNl;
            aAnYcst.I$0 = iCn2fu;
            aAnYcst.J$0 = timestamp;
            aAnYcst.J$1 = timestamp2;
            aAnYcst.label = 1;
            Object objEszJ2B0a = p269io.ktor.client.statement.N1vNRFSd.eszJ2B0a(rfq3aa8, aAnYcst);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa9 = rfq3aa8;
            i10 = iCn2fu;
            obj = objEszJ2B0a;
            vVpVRy = vVpVRyIvfTYNl;
            j10 = timestamp;
            j11 = timestamp2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j12 = aAnYcst.J$1;
            long j13 = aAnYcst.J$0;
            int i13 = aAnYcst.I$0;
            VVpVRy vVpVRy2 = (VVpVRy) aAnYcst.L$1;
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa10 = (p269io.ktor.client.statement.RFQ3AA8) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            i10 = i13;
            rfq3aa9 = rfq3aa10;
            j11 = j12;
            j10 = j13;
            vVpVRy = vVpVRy2;
        }
        return new coil3.network.VI3TfJlk(i10, j10, j11, vVpVRy, RFQ3AA8.eszJ2B0a(RFQ3AA8.osx7Pl0E((p269io.ktor.utils.io.LNd998w) obj)), rfq3aa9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zDWsfFRp(SFMiYa sFMiYa, Continuation continuation) {
        MY3jR mY3jR;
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
        Object obj = mY3jR.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p317ka.LNd998w lNd998w = new p317ka.LNd998w();
            CWlPQz9u.q1ORKN(lNd998w.zPJpxWz(), sFMiYa.zDWsfFRp());
            lNd998w.mTWLV(RkdvoZ.aXYSYCVY.rjljd6i(sFMiYa.eLbhX59K()));
            eLbhX59K(lNd998w.eszJ2B0a(), sFMiYa.aXYSYCVY());
            sFMiYa.eszJ2B0a();
            return lNd998w;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p317ka.LNd998w lNd998w2 = (p317ka.LNd998w) mY3jR.L$0;
        ResultKt.throwOnFailure(obj);
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            KType kTypeTypeOf = null;
            if (bArr instanceof p469pa.RFQ3AA8) {
                lNd998w2.qLLw0g(bArr);
                lNd998w2.q1ORKN(null);
            } else {
                lNd998w2.qLLw0g(bArr);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(byte[].class);
                try {
                    kTypeTypeOf = Reflection.typeOf(byte[].class);
                } catch (Throwable unused) {
                }
                lNd998w2.q1ORKN(new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
            }
        }
        return lNd998w2;
    }
}
