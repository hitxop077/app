package androidx.datastore.core;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa implements LksRT6 {
    public final IMpOqqn aXYSYCVY;
    public final AtomicBoolean eLbhX59K;
    public final File eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFMiYa.rjljd6i(SFMiYa.this, this);
        }
    }

    public SFMiYa(File file, IMpOqqn serializer) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.eszJ2B0a = file;
        this.aXYSYCVY = serializer;
        this.eLbhX59K = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.datastore.core.SFMiYa] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.SFMiYa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.datastore.core.SFMiYa] */
    public static /* synthetic */ Object rjljd6i(SFMiYa sFMiYa, Continuation continuation) {
        MY3jR mY3jR;
        Throwable th2;
        Closeable closeable;
        Closeable closeable2;
        Throwable th3;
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
        ?? r10 = mY3jR.label;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    closeable2 = (Closeable) mY3jR.L$1;
                    r10 = (SFMiYa) mY3jR.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        CloseableKt.closeFinally(closeable2, null);
                        return obj;
                    } catch (Throwable th4) {
                        th3 = th4;
                        try {
                            throw th3;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(closeable2, th3);
                            throw th5;
                        }
                    }
                }
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    CloseableKt.closeFinally(closeable, null);
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        CloseableKt.closeFinally(closeable, th2);
                        throw th7;
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            sFMiYa.osx7Pl0E();
            try {
                FileInputStream fileInputStream = new FileInputStream(sFMiYa.eszJ2B0a);
                try {
                    IMpOqqn iMpOqqn = sFMiYa.aXYSYCVY;
                    mY3jR.L$0 = sFMiYa;
                    mY3jR.L$1 = fileInputStream;
                    mY3jR.label = 1;
                    Object objELbhX59K = iMpOqqn.eLbhX59K(fileInputStream, mY3jR);
                    if (objELbhX59K != coroutine_suspended) {
                        closeable2 = fileInputStream;
                        obj = objELbhX59K;
                        CloseableKt.closeFinally(closeable2, null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th8) {
                    r10 = sFMiYa;
                    closeable2 = fileInputStream;
                    th3 = th8;
                    throw th3;
                }
            } catch (FileNotFoundException unused) {
                if (!sFMiYa.eszJ2B0a.exists()) {
                    return sFMiYa.aXYSYCVY.eszJ2B0a();
                }
                FileInputStream fileInputStream2 = new FileInputStream(sFMiYa.eszJ2B0a);
                try {
                    IMpOqqn iMpOqqn2 = sFMiYa.aXYSYCVY;
                    mY3jR.L$0 = fileInputStream2;
                    mY3jR.L$1 = null;
                    mY3jR.label = 2;
                    Object objELbhX59K2 = iMpOqqn2.eLbhX59K(fileInputStream2, mY3jR);
                    if (objELbhX59K2 != coroutine_suspended) {
                        obj = objELbhX59K2;
                        closeable = fileInputStream2;
                        CloseableKt.closeFinally(closeable, null);
                        return obj;
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    closeable = fileInputStream2;
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused2) {
            sFMiYa = r10;
        }
    }

    @Override // androidx.datastore.core.RFQ3AA8
    public void close() {
        this.eLbhX59K.set(true);
    }

    public final File dUI84() {
        return this.eszJ2B0a;
    }

    public final IMpOqqn oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final void osx7Pl0E() {
        if (this.eLbhX59K.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @Override // androidx.datastore.core.LksRT6
    public Object zDWsfFRp(Continuation continuation) {
        return rjljd6i(this, continuation);
    }
}
