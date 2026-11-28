package coil3.network.ktor3.internal;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import p090cr.Bv3FS;
import p090cr.UjGBKKw;
import p090cr.XbU7b;
import p090cr.ZKBAd;
import p269io.ktor.utils.io.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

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

    /* JADX WARN: Code duplicated, block: B:64:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v3, types: [cr.XbU7b, java.lang.Object, java.nio.channels.WritableByteChannel] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Throwable] */
    public static final Object aXYSYCVY(p269io.ktor.utils.io.LNd998w lNd998w, Bv3FS bv3FS, UjGBKKw ujGBKKw, Continuation continuation) {
        MY3jR mY3jR;
        ?? AXYSYCVY;
        ?? r11;
        ?? r10;
        Throwable th2;
        Closeable closeable;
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
        Object objELbhX59K = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        Long l10 = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            if (bv3FS == Bv3FS.vo5p9AUA) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(ujGBKKw.jAM6dcNA(), "rw");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    mY3jR2.L$0 = randomAccessFile;
                    mY3jR2.label = 1;
                    objELbhX59K = GU39Hcg.eLbhX59K(lNd998w, channel, 0L, mY3jR2, 2, null);
                    if (objELbhX59K != coroutine_suspended) {
                        closeable = randomAccessFile;
                        ((Number) objELbhX59K).longValue();
                        CloseableKt.closeFinally(closeable, null);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    closeable = randomAccessFile;
                    throw th2;
                }
            } else {
                AXYSYCVY = ZKBAd.aXYSYCVY(bv3FS.oyaOvpOs(ujGBKKw, false));
                try {
                    mY3jR2.L$0 = AXYSYCVY;
                    mY3jR2.label = 2;
                    try {
                        objELbhX59K = GU39Hcg.eLbhX59K(lNd998w, AXYSYCVY, 0L, mY3jR2, 2, null);
                        if (objELbhX59K != coroutine_suspended) {
                            AXYSYCVY = AXYSYCVY;
                            Long lBoxLong = Boxing.boxLong(((Number) objELbhX59K).longValue());
                            if (AXYSYCVY != 0) {
                                AXYSYCVY.close();
                            }
                            Long l11 = l10;
                            l10 = lBoxLong;
                            r11 = l11;
                            if (r11 != 0) {
                                throw r11;
                            }
                            l10.longValue();
                        }
                    } catch (Throwable th4) {
                        r11 = th4;
                        r10 = AXYSYCVY;
                        if (r10 != 0) {
                            r10.close();
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r11 = th;
                    r10 = AXYSYCVY;
                    if (r10 != 0) {
                        r10.close();
                    }
                    if (r11 != 0) {
                        throw r11;
                    }
                    l10.longValue();
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            closeable = (Closeable) mY3jR2.L$0;
            try {
                ResultKt.throwOnFailure(objELbhX59K);
                ((Number) objELbhX59K).longValue();
                CloseableKt.closeFinally(closeable, null);
            } catch (Throwable th6) {
                th2 = th6;
                try {
                    throw th2;
                } catch (Throwable th7) {
                    CloseableKt.closeFinally(closeable, th2);
                    throw th7;
                }
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AXYSYCVY = (Closeable) mY3jR2.L$0;
            try {
                ResultKt.throwOnFailure(objELbhX59K);
                AXYSYCVY = AXYSYCVY;
                Long lBoxLong2 = Boxing.boxLong(((Number) objELbhX59K).longValue());
                if (AXYSYCVY != 0) {
                    try {
                        AXYSYCVY.close();
                    } catch (Throwable th8) {
                        l10 = th8;
                    }
                }
                Long l12 = l10;
                l10 = lBoxLong2;
                r11 = l12;
            } catch (Throwable th9) {
                th = th9;
                r11 = th;
                r10 = AXYSYCVY;
                if (r10 != 0) {
                    try {
                        r10.close();
                    } catch (Throwable th10) {
                        ExceptionsKt.addSuppressed(r11, th10);
                    }
                }
            }
            if (r11 != 0) {
                throw r11;
            }
            l10.longValue();
        }
        return Unit.INSTANCE;
    }

    public static final Object eszJ2B0a(p269io.ktor.utils.io.LNd998w lNd998w, XbU7b xbU7b, Continuation continuation) {
        Object objELbhX59K = GU39Hcg.eLbhX59K(lNd998w, xbU7b, 0L, continuation, 2, null);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }
}
