package androidx.room.support;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public pg42gf77.LNd998w aXYSYCVY;
    public final AtomicInteger dUI84;
    public QLaNltKD eLbhX59K;
    public final InterfaceC0702AAnYcst eszJ2B0a;
    public final Object ivfTYNl;
    public AtomicLong oZ7qYn;
    public final long osx7Pl0E;
    public IDClkQ0 qLLw0g;
    public pg42gf77.RFQ3AA8 rjljd6i;
    public Function0 zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: renamed from: androidx.room.support.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0702AAnYcst {
        long eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = AAnYcst.this.osx7Pl0E;
                this.label = 1;
                if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AAnYcst.this.ivfTYNl();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(long j10, TimeUnit timeUnit, InterfaceC0702AAnYcst watch) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(watch, "watch");
        this.eszJ2B0a = watch;
        this.ivfTYNl = new Object();
        this.osx7Pl0E = timeUnit.toMillis(j10);
        this.dUI84 = new AtomicInteger(0);
        this.oZ7qYn = new AtomicLong(watch.eszJ2B0a());
    }

    public static final long aXYSYCVY() {
        return SystemClock.uptimeMillis();
    }

    public final void dUI84() {
        QLaNltKD qLaNltKD;
        int iDecrementAndGet = this.dUI84.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.oZ7qYn.set(this.eszJ2B0a.eszJ2B0a());
        if (iDecrementAndGet == 0) {
            QLaNltKD qLaNltKD2 = this.eLbhX59K;
            if (qLaNltKD2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                qLaNltKD = null;
            } else {
                qLaNltKD = qLaNltKD2;
            }
            this.qLLw0g = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new RFQ3AA8(null), 3, null);
        }
    }

    public final void ivfTYNl() {
        synchronized (this.ivfTYNl) {
            try {
                if (this.eszJ2B0a.eszJ2B0a() - this.oZ7qYn.get() < this.osx7Pl0E) {
                    return;
                }
                if (this.dUI84.get() != 0) {
                    return;
                }
                Function0 function0 = this.zDWsfFRp;
                if (function0 == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                function0.invoke();
                pg42gf77.RFQ3AA8 rfq3aa8 = this.rjljd6i;
                if (rfq3aa8 != null && rfq3aa8.isOpen()) {
                    rfq3aa8.close();
                }
                this.rjljd6i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object oZ7qYn(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(zPJpxWz());
        } finally {
            dUI84();
        }
    }

    public final void osx7Pl0E() {
        synchronized (this.ivfTYNl) {
            try {
                this.zPJpxWz = true;
                IDClkQ0 iDClkQ0 = this.qLLw0g;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                this.qLLw0g = null;
                pg42gf77.RFQ3AA8 rfq3aa8 = this.rjljd6i;
                if (rfq3aa8 != null) {
                    rfq3aa8.close();
                }
                this.rjljd6i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q1ORKN(pg42gf77.LNd998w delegateOpenHelper) {
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        if (delegateOpenHelper instanceof W7Cnq5) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.aXYSYCVY = delegateOpenHelper;
    }

    public final void qLLw0g(QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.eLbhX59K = coroutineScope;
    }

    public final pg42gf77.RFQ3AA8 rjljd6i() {
        return this.rjljd6i;
    }

    public final boolean uTIfLNK0() {
        return !this.zPJpxWz;
    }

    public final void uYRSwDm(Function0 onAutoClose) {
        Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
        this.zDWsfFRp = onAutoClose;
    }

    public final pg42gf77.RFQ3AA8 zPJpxWz() {
        IDClkQ0 iDClkQ0 = this.qLLw0g;
        pg42gf77.LNd998w lNd998w = null;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.qLLw0g = null;
        this.dUI84.incrementAndGet();
        if (this.zPJpxWz) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.ivfTYNl) {
            pg42gf77.RFQ3AA8 rfq3aa8 = this.rjljd6i;
            if (rfq3aa8 != null && rfq3aa8.isOpen()) {
                return rfq3aa8;
            }
            pg42gf77.LNd998w lNd998w2 = this.aXYSYCVY;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegateOpenHelper");
            } else {
                lNd998w = lNd998w2;
            }
            pg42gf77.RFQ3AA8 rfq3aa8ElpzZmY = lNd998w.elpzZmY();
            this.rjljd6i = rfq3aa8ElpzZmY;
            return rfq3aa8ElpzZmY;
        }
    }

    public /* synthetic */ AAnYcst(long j10, TimeUnit timeUnit, InterfaceC0702AAnYcst interfaceC0702AAnYcst, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, timeUnit, (i10 & 4) != 0 ? new InterfaceC0702AAnYcst() { // from class: androidx.room.support.MY3jR
            @Override // androidx.room.support.AAnYcst.InterfaceC0702AAnYcst
            public final long eszJ2B0a() {
                return AAnYcst.aXYSYCVY();
            }
        } : interfaceC0702AAnYcst);
    }
}
