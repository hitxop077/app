package p269io.ktor.util.pipeline;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends N1vNRFSd {
    public final CoroutineContext gmzPK;
    public final List vo5p9AUA;
    public int xINpNt2d;
    public Object zYD7SXW6;

    /* JADX INFO: renamed from: io.ktor.util.pipeline.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1425MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1425MY3jR(Continuation<? super C1425MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.oZ7qYn(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Object context, List interceptors, Object subject, CoroutineContext coroutineContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.vo5p9AUA = interceptors;
        this.gmzPK = coroutineContext;
        this.zYD7SXW6 = subject;
    }

    public void dUI84() {
        this.xINpNt2d = -1;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object eLbhX59K() {
        return this.zYD7SXW6;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object eszJ2B0a(Object obj, Continuation continuation) {
        this.xINpNt2d = 0;
        rjljd6i(obj);
        return zDWsfFRp(continuation);
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.gmzPK;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object ivfTYNl(Object obj, Continuation continuation) {
        rjljd6i(obj);
        return zDWsfFRp(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(Continuation continuation) {
        C1425MY3jR c1425MY3jR;
        Function3 function3;
        Object objELbhX59K;
        if (continuation instanceof C1425MY3jR) {
            c1425MY3jR = (C1425MY3jR) continuation;
            int i10 = c1425MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1425MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1425MY3jR = new C1425MY3jR(continuation);
            }
        } else {
            c1425MY3jR = new C1425MY3jR(continuation);
        }
        Object obj = c1425MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1425MY3jR.label;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            int i12 = this.xINpNt2d;
            if (i12 != -1) {
                List list = this.vo5p9AUA;
                if (i12 >= list.size()) {
                    dUI84();
                } else {
                    function3 = (Function3) list.get(i12);
                    this.xINpNt2d = i12 + 1;
                    objELbhX59K = eLbhX59K();
                    c1425MY3jR.label = 1;
                }
            }
            return eLbhX59K();
        } while (function3.invoke(this, objELbhX59K, c1425MY3jR) != coroutine_suspended);
        return coroutine_suspended;
    }

    public void rjljd6i(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.zYD7SXW6 = obj;
    }

    @Override // p269io.ktor.util.pipeline.N1vNRFSd
    public Object zDWsfFRp(Continuation continuation) {
        int i10 = this.xINpNt2d;
        if (i10 < 0) {
            return eLbhX59K();
        }
        if (i10 < this.vo5p9AUA.size()) {
            return oZ7qYn(continuation);
        }
        dUI84();
        return eLbhX59K();
    }
}
