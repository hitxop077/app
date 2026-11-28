package p269io.ktor.util.pipeline;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F extends N1vNRFSd {
    public int fdmP9GD;
    public final Continuation gmzPK;
    public final List vo5p9AUA;
    public int vskcqLTQ;
    public final Continuation[] xINpNt2d;
    public Object zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Continuation, CoroutineStackFrame {
        public int njNibPNp = Integer.MIN_VALUE;

        public MY3jR() {
        }

        public final Continuation eszJ2B0a() {
            if (this.njNibPNp == Integer.MIN_VALUE) {
                this.njNibPNp = U080F.this.fdmP9GD;
            }
            if (this.njNibPNp < 0) {
                this.njNibPNp = Integer.MIN_VALUE;
                return null;
            }
            try {
                Continuation[] continuationArr = U080F.this.xINpNt2d;
                int i10 = this.njNibPNp;
                Continuation continuation = continuationArr[i10];
                if (continuation == null) {
                    return SFMiYa.njNibPNp;
                }
                this.njNibPNp = i10 - 1;
                return continuation;
            } catch (Throwable unused) {
                return SFMiYa.njNibPNp;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        public CoroutineStackFrame getCallerFrame() {
            Continuation continuationEszJ2B0a = eszJ2B0a();
            if (continuationEszJ2B0a instanceof CoroutineStackFrame) {
                return (CoroutineStackFrame) continuationEszJ2B0a;
            }
            return null;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            Continuation continuation = U080F.this.xINpNt2d[U080F.this.fdmP9GD];
            if (continuation != this && continuation != null) {
                return continuation.getContext();
            }
            int i10 = U080F.this.fdmP9GD - 1;
            while (i10 >= 0) {
                int i11 = i10 - 1;
                Continuation continuation2 = U080F.this.xINpNt2d[i10];
                if (continuation2 != this && continuation2 != null) {
                    return continuation2.getContext();
                }
                i10 = i11;
            }
            throw new IllegalStateException("Not started");
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        public StackTraceElement getStackTraceElement() {
            return null;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (!Result.m435isFailureimpl(obj)) {
                U080F.this.q1ORKN(false);
                return;
            }
            U080F u080f = U080F.this;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj);
            Intrinsics.checkNotNull(thM432exceptionOrNullimpl);
            u080f.uTIfLNK0(Result.m429constructorimpl(ResultKt.createFailure(thM432exceptionOrNullimpl)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(Object initial, Object context, List blocks) {
        super(context);
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        this.vo5p9AUA = blocks;
        this.gmzPK = new MY3jR();
        this.zYD7SXW6 = initial;
        this.xINpNt2d = new Continuation[blocks.size()];
        this.fdmP9GD = -1;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object eLbhX59K() {
        return this.zYD7SXW6;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object eszJ2B0a(Object obj, Continuation continuation) {
        this.vskcqLTQ = 0;
        if (this.vo5p9AUA.size() == 0) {
            return obj;
        }
        uYRSwDm(obj);
        if (this.fdmP9GD < 0) {
            return zDWsfFRp(continuation);
        }
        throw new IllegalStateException("Already started");
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.gmzPK.getContext();
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object ivfTYNl(Object obj, Continuation continuation) {
        uYRSwDm(obj);
        return zDWsfFRp(continuation);
    }

    public final boolean q1ORKN(boolean z10) {
        int i10;
        do {
            i10 = this.vskcqLTQ;
            if (i10 == this.vo5p9AUA.size()) {
                if (z10) {
                    return true;
                }
                Result.Companion companion = Result.INSTANCE;
                uTIfLNK0(Result.m429constructorimpl(eLbhX59K()));
                return false;
            }
            this.vskcqLTQ = i10 + 1;
            try {
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                uTIfLNK0(Result.m429constructorimpl(ResultKt.createFailure(th2)));
                return false;
            }
        } while (GU39Hcg.eszJ2B0a((Function3) this.vo5p9AUA.get(i10), this, eLbhX59K(), this.gmzPK) != IntrinsicsKt.getCOROUTINE_SUSPENDED());
        return false;
    }

    public final void qLLw0g() {
        int i10 = this.fdmP9GD;
        if (i10 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        Continuation[] continuationArr = this.xINpNt2d;
        this.fdmP9GD = i10 - 1;
        continuationArr[i10] = null;
    }

    public final void uTIfLNK0(Object obj) {
        int i10 = this.fdmP9GD;
        if (i10 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        Continuation continuation = this.xINpNt2d[i10];
        Intrinsics.checkNotNull(continuation);
        Continuation[] continuationArr = this.xINpNt2d;
        int i11 = this.fdmP9GD;
        this.fdmP9GD = i11 - 1;
        continuationArr[i11] = null;
        if (!Result.m435isFailureimpl(obj)) {
            continuation.resumeWith(obj);
            return;
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj);
        Intrinsics.checkNotNull(thM432exceptionOrNullimpl);
        continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(Bv3FS.eszJ2B0a(thM432exceptionOrNullimpl, continuation))));
    }

    public void uYRSwDm(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.zYD7SXW6 = obj;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object zDWsfFRp(Continuation continuation) {
        Object coroutine_suspended;
        if (this.vskcqLTQ == this.vo5p9AUA.size()) {
            coroutine_suspended = eLbhX59K();
        } else {
            zPJpxWz(IntrinsicsKt.intercepted(continuation));
            if (q1ORKN(true)) {
                qLLw0g();
                coroutine_suspended = eLbhX59K();
            } else {
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended;
    }

    public final void zPJpxWz(Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        Continuation[] continuationArr = this.xINpNt2d;
        int i10 = this.fdmP9GD + 1;
        this.fdmP9GD = i10;
        continuationArr[i10] = continuation;
    }
}
