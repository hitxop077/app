package p269io.ktor.utils.io;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Ref;
import p709xa.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        long J$0;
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
            return GU39Hcg.aXYSYCVY(null, null, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f5 -> B:45:0x00fc). Please report as a decompilation issue!!! */
    public static final Object aXYSYCVY(LNd998w lNd998w, final WritableByteChannel writableByteChannel, final long j10, Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        final Ref.LongRef longRef;
        Function1 function1;
        Throwable thDUI84;
        LNd998w lNd998w2;
        LNd998w lNd998w3;
        Function1 function2;
        Ref.LongRef longRef2;
        long j11;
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
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = mY3jR.I$0;
                long j12 = mY3jR.J$0;
                LNd998w lNd998w4 = (LNd998w) mY3jR.L$3;
                function1 = (Function1) mY3jR.L$2;
                Ref.LongRef longRef3 = (Ref.LongRef) mY3jR.L$1;
                LNd998w lNd998w5 = (LNd998w) mY3jR.L$0;
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    throw new EOFException("Not enough bytes available: required " + i12 + " but " + XbU7b.ivfTYNl(lNd998w4) + " available");
                }
                LNd998w.eszJ2B0a(lNd998w4.rjljd6i(), function1);
                j10 = j12;
                longRef = longRef3;
                lNd998w = lNd998w5;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = mY3jR.J$0;
                lNd998w3 = (LNd998w) mY3jR.L$3;
                function2 = (Function1) mY3jR.L$2;
                longRef2 = (Ref.LongRef) mY3jR.L$1;
                lNd998w2 = (LNd998w) mY3jR.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                LNd998w.eszJ2B0a(lNd998w3.rjljd6i(), function2);
            }
            longRef = longRef2;
            function1 = function2;
            j10 = j11;
            lNd998w = lNd998w2;
        } else {
            ResultKt.throwOnFailure(obj);
            if (j10 < 0) {
                throw new IllegalArgumentException(("Limit shouldn't be negative: " + j10).toString());
            }
            if ((writableByteChannel instanceof SelectableChannel) && !((SelectableChannel) writableByteChannel).isBlocking()) {
                throw new IllegalArgumentException("Non-blocking channels are not supported");
            }
            if (lNd998w.zPJpxWz()) {
                Throwable thDUI85 = lNd998w.dUI84();
                if (thDUI85 == null) {
                    return Boxing.boxLong(0L);
                }
                throw thDUI85;
            }
            longRef = new Ref.LongRef();
            function1 = new Function1() { // from class: io.ktor.utils.io.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GU39Hcg.zDWsfFRp(j10, longRef, writableByteChannel, (ByteBuffer) obj2);
                }
            };
        }
        if (longRef.element < j10 || lNd998w.zPJpxWz()) {
            thDUI84 = lNd998w.dUI84();
            if (thDUI84 == null) {
                return Boxing.boxLong(longRef.element);
            }
            throw thDUI84;
        }
        mY3jR.L$0 = lNd998w;
        mY3jR.L$1 = longRef;
        mY3jR.L$2 = function1;
        mY3jR.L$3 = lNd998w;
        mY3jR.J$0 = j10;
        mY3jR.label = 2;
        Object objEszJ2B0a = LNd998w.AAnYcst.eszJ2B0a(lNd998w, 0, mY3jR, 1, null);
        if (objEszJ2B0a == coroutine_suspended) {
            return coroutine_suspended;
        }
        lNd998w2 = lNd998w;
        long j13 = j10;
        lNd998w3 = lNd998w2;
        function2 = function1;
        longRef2 = longRef;
        obj = objEszJ2B0a;
        j11 = j13;
        if (((Boolean) obj).booleanValue()) {
            LNd998w.eszJ2B0a(lNd998w3.rjljd6i(), function2);
        }
        longRef = longRef2;
        function1 = function2;
        j10 = j11;
        lNd998w = lNd998w2;
        if (longRef.element < j10) {
        }
        thDUI84 = lNd998w.dUI84();
        if (thDUI84 == null) {
            return Boxing.boxLong(longRef.element);
        }
        throw thDUI84;
    }

    public static /* synthetic */ Object eLbhX59K(LNd998w lNd998w, WritableByteChannel writableByteChannel, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = LongCompanionObject.MAX_VALUE;
        }
        return aXYSYCVY(lNd998w, writableByteChannel, j10, continuation);
    }

    public static final Unit zDWsfFRp(long j10, Ref.LongRef longRef, WritableByteChannel writableByteChannel, ByteBuffer bb2) throws IOException {
        Intrinsics.checkNotNullParameter(bb2, "bb");
        long j11 = j10 - longRef.element;
        if (j11 < bb2.remaining()) {
            int iLimit = bb2.limit();
            bb2.limit(bb2.position() + ((int) j11));
            while (bb2.hasRemaining()) {
                writableByteChannel.write(bb2);
            }
            bb2.limit(iLimit);
            longRef.element += j11;
        } else {
            long jWrite = 0;
            while (bb2.hasRemaining()) {
                jWrite += (long) writableByteChannel.write(bb2);
            }
            longRef.element += jWrite;
        }
        return Unit.INSTANCE;
    }
}
