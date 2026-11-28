package p269io.ktor.client.engine.android;

import java.io.Closeable;
import java.io.OutputStream;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import p269io.ktor.utils.io.LNd998w;
import p409na.RkdvoZ;
import p469pa.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static final List eszJ2B0a;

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
            return N1vNRFSd.aXYSYCVY(null, null, null, this);
        }
    }

    static {
        RkdvoZ.MY3jR mY3jR = RkdvoZ.aXYSYCVY;
        eszJ2B0a = CollectionsKt.listOf((Object[]) new RkdvoZ[]{mY3jR.eLbhX59K(), mY3jR.zDWsfFRp()});
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.OutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.Closeable] */
    public static final Object aXYSYCVY(RFQ3AA8 rfq3aa8, OutputStream outputStream, CoroutineContext coroutineContext, Continuation continuation) {
        MY3jR mY3jR;
        Throwable th2;
        ?? r10;
        ?? r11;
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
        MY3jR mY3jR2 = mY3jR;
        Object obj = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    if (!(rfq3aa8 instanceof RFQ3AA8.MY3jR)) {
                        try {
                            if (rfq3aa8 instanceof RFQ3AA8.AbstractC2160RFQ3AA8) {
                                LNd998w lNd998wZDWsfFRp = ((RFQ3AA8.AbstractC2160RFQ3AA8) rfq3aa8).zDWsfFRp();
                                mY3jR2.L$0 = outputStream;
                                mY3jR2.label = 1;
                                if (p269io.ktor.utils.io.jvm.javaio.LNd998w.aXYSYCVY(lNd998wZDWsfFRp, outputStream, 0L, mY3jR2, 2, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r11 = outputStream;
                                Unit unit = Unit.INSTANCE;
                                outputStream = r11;
                            } else {
                                if (!(rfq3aa8 instanceof RFQ3AA8.AAnYcst)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            r10 = 1;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(r10, th2);
                            throw th4;
                        }
                    }
                    outputStream.write(((RFQ3AA8.MY3jR) rfq3aa8).zDWsfFRp());
                    Unit unit3 = Unit.INSTANCE;
                    outputStream = outputStream;
                } catch (Throwable th5) {
                    th = th5;
                    th2 = th;
                    r10 = outputStream;
                }
            } else if (i11 == 1) {
                Closeable closeable = (Closeable) mY3jR2.L$0;
                ResultKt.throwOnFailure(obj);
                r11 = closeable;
                Unit unit4 = Unit.INSTANCE;
                outputStream = r11;
            } else if (i11 == 2) {
                Closeable closeable2 = (Closeable) mY3jR2.L$0;
                ResultKt.throwOnFailure(obj);
                outputStream = closeable2;
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable3 = (Closeable) mY3jR2.L$0;
                ResultKt.throwOnFailure(obj);
                Unit unit5 = Unit.INSTANCE;
                outputStream = closeable3;
            }
            Unit unit6 = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, null);
            return Unit.INSTANCE;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
