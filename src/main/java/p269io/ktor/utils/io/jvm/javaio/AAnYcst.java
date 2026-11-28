package p269io.ktor.utils.io.jvm.javaio;

import java.io.EOFException;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.O0DWnU;
import kotlinx.coroutines.QLaNltKD;
import p269io.ktor.utils.io.LNd998w;
import p269io.ktor.utils.io.U080F;
import p591tb.Gyx10a;
import p591tb.HicDZW;
import p709xa.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements LNd998w {
    public final HicDZW aXYSYCVY;
    public final CoroutineContext dUI84;
    public final CoroutineContext eLbhX59K;
    public final p591tb.MY3jR ivfTYNl;
    public final IMpOqqn osx7Pl0E;
    public U080F zDWsfFRp;

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1431AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ int $min;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1431AAnYcst(int i10, Continuation<? super C1431AAnYcst> continuation) {
            super(2, continuation);
            this.$min = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1431AAnYcst(this.$min, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long jRFPiQv6 = 0;
            while (N1vNRFSd.aXYSYCVY(AAnYcst.this.ivfTYNl) < this.$min && jRFPiQv6 >= 0) {
                try {
                    jRFPiQv6 = AAnYcst.this.aXYSYCVY.rFPiQv6(AAnYcst.this.ivfTYNl, LongCompanionObject.MAX_VALUE);
                } catch (EOFException unused) {
                    jRFPiQv6 = -1;
                }
            }
            if (jRFPiQv6 == -1) {
                AAnYcst.this.aXYSYCVY.close();
                AAnYcst.this.zDWsfFRp().ivfTYNl();
                AAnYcst.this.zDWsfFRp = new U080F(null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1431AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.oZ7qYn(0, this);
        }
    }

    public AAnYcst(HicDZW source, CoroutineContext parent) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.aXYSYCVY = source;
        this.eLbhX59K = parent;
        this.ivfTYNl = new p591tb.MY3jR();
        IMpOqqn iMpOqqnEszJ2B0a = FtzTzIH2.eszJ2B0a((IDClkQ0) parent.get(IDClkQ0.eTQUrp));
        this.osx7Pl0E = iMpOqqnEszJ2B0a;
        this.dUI84 = parent.plus(iMpOqqnEszJ2B0a).plus(new O0DWnU("RawSourceChannel"));
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Throwable dUI84() {
        U080F u080f = this.zDWsfFRp;
        if (u080f != null) {
            return U080F.eLbhX59K(u080f, null, 1, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p269io.ktor.utils.io.LNd998w
    public Object oZ7qYn(int i10, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i11 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zDWsfFRp != null) {
                return Boxing.boxBoolean(true);
            }
            CoroutineContext coroutineContext = this.dUI84;
            C1431AAnYcst c1431AAnYcst = new C1431AAnYcst(i10, null);
            mY3jR.I$0 = i10;
            mY3jR.label = 1;
            if (kotlinx.coroutines.HicDZW.dUI84(coroutineContext, c1431AAnYcst, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = mY3jR.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(N1vNRFSd.aXYSYCVY(this.ivfTYNl) >= ((long) i10));
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public void osx7Pl0E(Throwable th2) {
        String message;
        String message2;
        if (this.zDWsfFRp != null) {
            return;
        }
        IMpOqqn iMpOqqn = this.osx7Pl0E;
        String str = "Channel was cancelled";
        if (th2 == null || (message = th2.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        FtzTzIH2.zDWsfFRp(iMpOqqn, message, th2);
        this.aXYSYCVY.close();
        if (th2 != null && (message2 = th2.getMessage()) != null) {
            str = message2;
        }
        this.zDWsfFRp = new U080F(new IOException(str, th2));
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Gyx10a rjljd6i() {
        return this.ivfTYNl;
    }

    public final IMpOqqn zDWsfFRp() {
        return this.osx7Pl0E;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public boolean zPJpxWz() {
        return this.zDWsfFRp != null && this.ivfTYNl.d3penA();
    }
}
