package p257ib;

import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.B7egvu;
import kotlinx.coroutines.DuA2vx;
import kotlinx.coroutines.FsJiNjAN;
import kotlinx.coroutines.GMtmhHQ;
import kotlinx.coroutines.PNhZ1c;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends B7egvu implements CoroutineStackFrame, Continuation {
    public static final /* synthetic */ AtomicReferenceFieldUpdater pz7TsV = AtomicReferenceFieldUpdater.newUpdater(HicDZW.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public Object fdmP9GD;
    public final Object vskcqLTQ;
    public final Continuation xINpNt2d;
    public final UjGBKKw zYD7SXW6;

    public HicDZW(UjGBKKw ujGBKKw, Continuation continuation) {
        super(-1);
        this.zYD7SXW6 = ujGBKKw;
        this.xINpNt2d = continuation;
        this.fdmP9GD = JQAVH.eszJ2B0a;
        this.vskcqLTQ = UvR31Td.dUI84(get$context());
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.xINpNt2d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext get$context() {
        return this.xINpNt2d.get$context();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final boolean mTWLV(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pz7TsV;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            EY5bX eY5bX = JQAVH.aXYSYCVY;
            if (Intrinsics.areEqual(obj, eY5bX)) {
                if (AAnYcst.eszJ2B0a(pz7TsV, this, eY5bX, th2)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (AAnYcst.eszJ2B0a(pz7TsV, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.B7egvu
    public Object oZ7qYn() {
        Object obj = this.fdmP9GD;
        this.fdmP9GD = JQAVH.eszJ2B0a;
        return obj;
    }

    public final VI3TfJlk q1ORKN() {
        Object obj = pz7TsV.get(this);
        if (obj instanceof VI3TfJlk) {
            return (VI3TfJlk) obj;
        }
        return null;
    }

    public final void qLLw0g(CoroutineContext coroutineContext, Object obj) {
        this.fdmP9GD = obj;
        this.gmzPK = 1;
        this.zYD7SXW6.oyaOvpOs(coroutineContext, this);
    }

    public final void rJCQt16() {
        rjljd6i();
        VI3TfJlk vI3TfJlkQ1ORKN = q1ORKN();
        if (vI3TfJlkQ1ORKN != null) {
            vI3TfJlkQ1ORKN.mTWLV();
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        Object objAXYSYCVY = GMtmhHQ.aXYSYCVY(obj);
        if (JQAVH.zDWsfFRp(this.zYD7SXW6, get$context())) {
            this.fdmP9GD = objAXYSYCVY;
            this.gmzPK = 0;
            JQAVH.eLbhX59K(this.zYD7SXW6, get$context(), this);
            return;
        }
        PNhZ1c pNhZ1cAXYSYCVY = DuA2vx.eszJ2B0a.aXYSYCVY();
        if (pNhZ1cAXYSYCVY.nZaGFW()) {
            this.fdmP9GD = objAXYSYCVY;
            this.gmzPK = 0;
            pNhZ1cAXYSYCVY.iQPti(this);
            return;
        }
        pNhZ1cAXYSYCVY.pIeOLUO0(true);
        try {
            CoroutineContext context = get$context();
            Object objRjljd6i = UvR31Td.rjljd6i(context, this.vskcqLTQ);
            try {
                this.xINpNt2d.resumeWith(obj);
                Unit unit = Unit.INSTANCE;
                UvR31Td.osx7Pl0E(context, objRjljd6i);
                while (pNhZ1cAXYSYCVY.pwNLHN6()) {
                }
            } catch (Throwable th2) {
                UvR31Td.osx7Pl0E(context, objRjljd6i);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                dUI84(th3);
            } finally {
                pNhZ1cAXYSYCVY.cn2fu(true);
            }
        }
    }

    public final void rjljd6i() {
        while (pz7TsV.get(this) == JQAVH.aXYSYCVY) {
        }
    }

    public final Throwable rtsRj(SFMiYa sFMiYa) {
        EY5bX eY5bX;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pz7TsV;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            eY5bX = JQAVH.aXYSYCVY;
            if (obj != eY5bX) {
                if (obj instanceof Throwable) {
                    if (AAnYcst.eszJ2B0a(pz7TsV, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!AAnYcst.eszJ2B0a(pz7TsV, this, eY5bX, sFMiYa));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.zYD7SXW6 + ", " + FsJiNjAN.eLbhX59K(this.xINpNt2d) + ']';
    }

    public final boolean uYRSwDm() {
        return pz7TsV.get(this) != null;
    }

    public final VI3TfJlk zPJpxWz() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pz7TsV;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                pz7TsV.set(this, JQAVH.aXYSYCVY);
                return null;
            }
            if (obj instanceof VI3TfJlk) {
                if (AAnYcst.eszJ2B0a(pz7TsV, this, obj, JQAVH.aXYSYCVY)) {
                    return (VI3TfJlk) obj;
                }
            } else if (obj != JQAVH.aXYSYCVY && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    @Override // kotlinx.coroutines.B7egvu
    public Continuation aXYSYCVY() {
        return this;
    }
}
