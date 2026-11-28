package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN extends kotlinx.coroutines.UjGBKKw {
    public boolean dNE3s;
    public List fdmP9GD;
    public final Handler gmzPK;
    public final LNd998w i2VlO;
    public boolean pz7TsV;
    public final Choreographer vo5p9AUA;
    public List vskcqLTQ;
    public final ArrayDeque xINpNt2d;
    public final Object zYD7SXW6;
    public final androidx.compose.runtime.D4KLUvX zigsCJW;
    public static final RFQ3AA8 ca3iT = new RFQ3AA8(null);
    public static final int bBHqyf = 8;
    public static final Lazy xnFvJEz = LazyKt.lazy(MY3jR.INSTANCE);
    public static final ThreadLocal cOkM2 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public CoroutineContext initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            YcaGN ycaGN = new YcaGN(choreographer, p4g65ppv.HicDZW.eszJ2B0a(looperMyLooper), null);
            return ycaGN.plus(ycaGN.rD35B());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Choreographer.FrameCallback, Runnable {
        public LNd998w() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            YcaGN.this.gmzPK.removeCallbacks(this);
            YcaGN.this.sxIF4R1();
            YcaGN.this.tV9jQB5(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            YcaGN.this.sxIF4R1();
            Object obj = YcaGN.this.zYD7SXW6;
            YcaGN ycaGN = YcaGN.this;
            synchronized (obj) {
                try {
                    if (ycaGN.fdmP9GD.isEmpty()) {
                        ycaGN.r5PETn().removeFrameCallback(this);
                        ycaGN.dNE3s = false;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: renamed from: androidx.compose.ui.platform.YcaGN$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0537MY3jR extends SuspendLambda implements Function2 {
            int label;

            public C0537MY3jR(Continuation<? super C0537MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0537MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Choreographer.getInstance();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Choreographer> continuation) {
                return ((C0537MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineContext invoke() {
            YcaGN ycaGN = new YcaGN(CWlPQz9u.aXYSYCVY() ? Choreographer.getInstance() : (Choreographer) kotlinx.coroutines.HicDZW.ivfTYNl(kotlinx.coroutines.Q5YIo.eLbhX59K(), new C0537MY3jR(null)), p4g65ppv.HicDZW.eszJ2B0a(Looper.getMainLooper()), null);
            return ycaGN.plus(ycaGN.rD35B());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CoroutineContext aXYSYCVY() {
            return (CoroutineContext) YcaGN.xnFvJEz.getValue();
        }

        public final CoroutineContext eszJ2B0a() {
            if (CWlPQz9u.aXYSYCVY()) {
                return aXYSYCVY();
            }
            CoroutineContext coroutineContext = (CoroutineContext) YcaGN.cOkM2.get();
            if (coroutineContext != null) {
                return coroutineContext;
            }
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }

        public RFQ3AA8() {
        }
    }

    public /* synthetic */ YcaGN(Choreographer choreographer, Handler handler, DefaultConstructorMarker defaultConstructorMarker) {
        this(choreographer, handler);
    }

    public final void hFmLjv(Choreographer.FrameCallback frameCallback) {
        synchronized (this.zYD7SXW6) {
            try {
                this.fdmP9GD.add(frameCallback);
                if (!this.dNE3s) {
                    this.dNE3s = true;
                    this.vo5p9AUA.postFrameCallback(this.i2VlO);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        synchronized (this.zYD7SXW6) {
            try {
                this.xINpNt2d.addLast(runnable);
                if (!this.pz7TsV) {
                    this.pz7TsV = true;
                    this.gmzPK.post(this.i2VlO);
                    if (!this.dNE3s) {
                        this.dNE3s = true;
                        this.vo5p9AUA.postFrameCallback(this.i2VlO);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void jQ1un5PA(Choreographer.FrameCallback frameCallback) {
        synchronized (this.zYD7SXW6) {
            this.fdmP9GD.remove(frameCallback);
        }
    }

    public final Runnable pwNLHN6() {
        Runnable runnable;
        synchronized (this.zYD7SXW6) {
            runnable = (Runnable) this.xINpNt2d.removeFirstOrNull();
        }
        return runnable;
    }

    public final Choreographer r5PETn() {
        return this.vo5p9AUA;
    }

    public final androidx.compose.runtime.D4KLUvX rD35B() {
        return this.zigsCJW;
    }

    public final void sxIF4R1() {
        boolean z10;
        do {
            Runnable runnablePwNLHN6 = pwNLHN6();
            while (runnablePwNLHN6 != null) {
                runnablePwNLHN6.run();
                runnablePwNLHN6 = pwNLHN6();
            }
            synchronized (this.zYD7SXW6) {
                if (this.xINpNt2d.isEmpty()) {
                    z10 = false;
                    this.pz7TsV = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    public final void tV9jQB5(long j10) {
        synchronized (this.zYD7SXW6) {
            if (this.dNE3s) {
                this.dNE3s = false;
                List list = this.fdmP9GD;
                this.fdmP9GD = this.vskcqLTQ;
                this.vskcqLTQ = list;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Choreographer.FrameCallback) list.get(i10)).doFrame(j10);
                }
                list.clear();
            }
        }
    }

    public YcaGN(Choreographer choreographer, Handler handler) {
        this.vo5p9AUA = choreographer;
        this.gmzPK = handler;
        this.zYD7SXW6 = new Object();
        this.xINpNt2d = new ArrayDeque();
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = new ArrayList();
        this.i2VlO = new LNd998w();
        this.zigsCJW = new BgOcqi(choreographer, this);
    }
}
