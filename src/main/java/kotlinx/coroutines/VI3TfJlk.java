package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class VI3TfJlk extends B7egvu implements SFMiYa, CoroutineStackFrame, SvaBAkIt {
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final CoroutineContext xINpNt2d;
    public final Continuation zYD7SXW6;
    public static final /* synthetic */ AtomicIntegerFieldUpdater fdmP9GD = AtomicIntegerFieldUpdater.newUpdater(VI3TfJlk.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater vskcqLTQ = AtomicReferenceFieldUpdater.newUpdater(VI3TfJlk.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater pz7TsV = AtomicReferenceFieldUpdater.newUpdater(VI3TfJlk.class, Object.class, "_parentHandle$volatile");

    public VI3TfJlk(Continuation continuation, int i10) {
        super(i10);
        this.zYD7SXW6 = continuation;
        this.xINpNt2d = continuation.get$context();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = LNd998w.njNibPNp;
    }

    private final boolean gOqrBax() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fdmP9GD;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!fdmP9GD.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    public static /* synthetic */ void hOK23P5(VI3TfJlk vI3TfJlk, Object obj, int i10, Function3 function3, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            function3 = null;
        }
        vI3TfJlk.rrOpSI(obj, i10, function3);
    }

    private final boolean jNLC3lHE() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fdmP9GD;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!fdmP9GD.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    public static final Unit m7KrVcu(Function1 function1, Throwable th2, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th2);
        return Unit.INSTANCE;
    }

    public final void aNB31q(Throwable th2) {
        if (uYRSwDm(th2)) {
            return;
        }
        osx7Pl0E(th2);
        rJCQt16();
    }

    @Override // kotlinx.coroutines.B7egvu
    public final Continuation aXYSYCVY() {
        return this.zYD7SXW6;
    }

    public final IJQvNt bsO5Vo() {
        return (IJQvNt) pz7TsV.get(this);
    }

    public final p257ib.EY5bX bzHsCEa(Object obj, Object obj2, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vskcqLTQ;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof MkXy0K3)) {
                Object obj4 = obj2;
                if ((obj3 instanceof PGzD6265) && obj4 != null && ((PGzD6265) obj3).zDWsfFRp == obj4) {
                    return Gyx10a.eszJ2B0a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            Function3 function4 = function3;
            if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj3, yiLiUsMh((MkXy0K3) obj3, obj5, this.gmzPK, function4, obj6))) {
                rJCQt16();
                return Gyx10a.eszJ2B0a;
            }
            obj = obj5;
            function3 = function4;
            obj2 = obj6;
        }
    }

    public final Object c1pvtY() {
        return vskcqLTQ.get(this);
    }

    public final IJQvNt ceTXybVl() {
        IDClkQ0 iDClkQ0 = (IDClkQ0) get$context().get(IDClkQ0.eTQUrp);
        if (iDClkQ0 == null) {
            return null;
        }
        IJQvNt iJQvNtRJCQt16 = HUx1xD.rJCQt16(iDClkQ0, false, new AXWzg4r(this), 1, null);
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(pz7TsV, this, null, iJQvNtRJCQt16);
        return iJQvNtRJCQt16;
    }

    public final void d3penA(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vskcqLTQ;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof LNd998w) {
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof VVpVRy) || (obj2 instanceof p257ib.ItX6BnZf)) {
                sgXstV(obj, obj2);
            } else {
                if (obj2 instanceof AliKj1I) {
                    AliKj1I aliKj1I = (AliKj1I) obj2;
                    if (!aliKj1I.eLbhX59K()) {
                        sgXstV(obj, obj2);
                    }
                    if (obj2 instanceof O5Z56VT6) {
                        if (obj2 == null) {
                            aliKj1I = null;
                        }
                        Throwable th2 = aliKj1I != null ? aliKj1I.eszJ2B0a : null;
                        if (obj instanceof VVpVRy) {
                            qLLw0g((VVpVRy) obj, th2);
                            return;
                        } else {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            uTIfLNK0((p257ib.ItX6BnZf) obj, th2);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof PGzD6265) {
                    PGzD6265 pGzD6265 = (PGzD6265) obj2;
                    if (pGzD6265.aXYSYCVY != null) {
                        sgXstV(obj, obj2);
                    }
                    if (obj instanceof p257ib.ItX6BnZf) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    VVpVRy vVpVRy = (VVpVRy) obj;
                    if (pGzD6265.eLbhX59K()) {
                        qLLw0g(vVpVRy, pGzD6265.ivfTYNl);
                        return;
                    } else {
                        if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj2, PGzD6265.aXYSYCVY(pGzD6265, null, vVpVRy, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof p257ib.ItX6BnZf) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj2, new PGzD6265(obj2, (VVpVRy) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.SFMiYa
    public void eImdmIyv(Object obj) {
        rtsRj(this.gmzPK);
    }

    @Override // kotlinx.coroutines.B7egvu
    public Throwable eLbhX59K(Object obj) {
        Throwable thELbhX59K = super.eLbhX59K(obj);
        if (thELbhX59K != null) {
            return thELbhX59K;
        }
        return null;
    }

    @Override // kotlinx.coroutines.SFMiYa
    public Object egsKh(Object obj, Object obj2, Function3 function3) {
        return bzHsCEa(obj, obj2, function3);
    }

    @Override // kotlinx.coroutines.B7egvu
    public void eszJ2B0a(Object obj, Throwable th2) {
        Throwable th3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vskcqLTQ;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof MkXy0K3) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof AliKj1I) {
                return;
            }
            if (obj2 instanceof PGzD6265) {
                PGzD6265 pGzD6265 = (PGzD6265) obj2;
                if (pGzD6265.eLbhX59K()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th4 = th2;
                th3 = th4;
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj2, PGzD6265.aXYSYCVY(pGzD6265, null, null, null, null, th4, 15, null))) {
                    pGzD6265.zDWsfFRp(this, th3);
                    return;
                }
            } else {
                th3 = th2;
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj2, new PGzD6265(obj2, null, null, null, th3, 14, null))) {
                    return;
                }
            }
            th2 = th3;
        }
    }

    public final void f4bPf(VVpVRy vVpVRy) {
        d3penA(vVpVRy);
    }

    public final void fIz14cTt() {
        Throwable thRtsRj;
        Continuation continuation = this.zYD7SXW6;
        p257ib.HicDZW hicDZW = continuation instanceof p257ib.HicDZW ? (p257ib.HicDZW) continuation : null;
        if (hicDZW == null || (thRtsRj = hicDZW.rtsRj(this)) == null) {
            return;
        }
        mTWLV();
        osx7Pl0E(thRtsRj);
    }

    @Override // kotlinx.coroutines.SFMiYa
    public void fk0tr(UjGBKKw ujGBKKw, Object obj) {
        Continuation continuation = this.zYD7SXW6;
        p257ib.HicDZW hicDZW = continuation instanceof p257ib.HicDZW ? (p257ib.HicDZW) continuation : null;
        hOK23P5(this, obj, (hicDZW != null ? hicDZW.zYD7SXW6 : null) == ujGBKKw ? 4 : this.gmzPK, null, 4, null);
    }

    @Override // kotlinx.coroutines.SFMiYa
    public Object gA0EO(Throwable th2) {
        return bzHsCEa(new AliKj1I(th2, false, 2, null), null, null);
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.zYD7SXW6;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext get$context() {
        return this.xINpNt2d;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.SFMiYa
    public boolean isActive() {
        return c1pvtY() instanceof MkXy0K3;
    }

    @Override // kotlinx.coroutines.SvaBAkIt
    public void ivfTYNl(p257ib.ItX6BnZf itX6BnZf, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fdmP9GD;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        d3penA(itX6BnZf);
    }

    @Override // kotlinx.coroutines.SFMiYa
    public void jAM6dcNA(Object obj, final Function1 function1) {
        rrOpSI(obj, this.gmzPK, function1 != null ? new Function3() { // from class: kotlinx.coroutines.U080F
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return VI3TfJlk.m7KrVcu(function1, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        } : null);
    }

    public final String mK94T() {
        Object objC1pvtY = c1pvtY();
        if (objC1pvtY instanceof MkXy0K3) {
            return "Active";
        }
        return objC1pvtY instanceof O5Z56VT6 ? p497q7.SFMiYa.CST_MINIWIDGET_CANCELED : "Completed";
    }

    public final void mTWLV() {
        IJQvNt iJQvNtBsO5Vo = bsO5Vo();
        if (iJQvNtBsO5Vo == null) {
            return;
        }
        iJQvNtBsO5Vo.dispose();
        pz7TsV.set(this, CadWAic.njNibPNp);
    }

    public final boolean myMyVU() {
        if (!Db8eU7XV.eLbhX59K(this.gmzPK)) {
            return false;
        }
        Continuation continuation = this.zYD7SXW6;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((p257ib.HicDZW) continuation).uYRSwDm();
    }

    public Throwable n84TFkA9(IDClkQ0 iDClkQ0) {
        return iDClkQ0.eTQUrp();
    }

    @Override // kotlinx.coroutines.B7egvu
    public Object oZ7qYn() {
        return c1pvtY();
    }

    @Override // kotlinx.coroutines.SFMiYa
    public boolean osx7Pl0E(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vskcqLTQ;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof MkXy0K3)) {
                return false;
            }
        } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj, new O5Z56VT6(this, th2, (obj instanceof VVpVRy) || (obj instanceof p257ib.ItX6BnZf))));
        MkXy0K3 mkXy0K3 = (MkXy0K3) obj;
        if (mkXy0K3 instanceof VVpVRy) {
            qLLw0g((VVpVRy) obj, th2);
        } else if (mkXy0K3 instanceof p257ib.ItX6BnZf) {
            uTIfLNK0((p257ib.ItX6BnZf) obj, th2);
        }
        rJCQt16();
        rtsRj(this.gmzPK);
        return true;
    }

    @Override // kotlinx.coroutines.SFMiYa
    public void oyaOvpOs(Object obj, Function3 function3) {
        rrOpSI(obj, this.gmzPK, function3);
    }

    public final void q1ORKN(Function3 function3, Throwable th2, Object obj) {
        try {
            function3.invoke(th2, obj, get$context());
        } catch (Throwable th3) {
            UvR31Td.eszJ2B0a(get$context(), new ItX6BnZf("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void qLLw0g(VVpVRy vVpVRy, Throwable th2) {
        try {
            vVpVRy.aXYSYCVY(th2);
        } catch (Throwable th3) {
            UvR31Td.eszJ2B0a(get$context(), new ItX6BnZf("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void rJCQt16() {
        if (myMyVU()) {
            return;
        }
        mTWLV();
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        hOK23P5(this, GMtmhHQ.eLbhX59K(obj, this), this.gmzPK, null, 4, null);
    }

    public final void rrOpSI(Object obj, int i10, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vskcqLTQ;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof MkXy0K3)) {
                Object obj3 = obj;
                Function3 function4 = function3;
                if (obj2 instanceof O5Z56VT6) {
                    O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj2;
                    if (o5z56vt6.ivfTYNl()) {
                        if (function4 != null) {
                            q1ORKN(function4, o5z56vt6.eszJ2B0a, obj3);
                            return;
                        }
                        return;
                    }
                }
                zPJpxWz(obj3);
                throw new KotlinNothingValueException();
            }
            Object obj4 = obj;
            int i11 = i10;
            Function3 function5 = function3;
            if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, this, obj2, yiLiUsMh((MkXy0K3) obj2, obj4, i11, function5, null))) {
                rJCQt16();
                rtsRj(i11);
                return;
            } else {
                obj = obj4;
                i10 = i11;
                function3 = function5;
            }
        }
    }

    public final void rtsRj(int i10) {
        if (gOqrBax()) {
            return;
        }
        Db8eU7XV.eszJ2B0a(this, i10);
    }

    public final Object sMxPLer() throws Throwable {
        IDClkQ0 iDClkQ0;
        boolean zMyMyVU = myMyVU();
        if (jNLC3lHE()) {
            if (bsO5Vo() == null) {
                ceTXybVl();
            }
            if (zMyMyVU) {
                fIz14cTt();
            }
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (zMyMyVU) {
            fIz14cTt();
        }
        Object objC1pvtY = c1pvtY();
        if (objC1pvtY instanceof AliKj1I) {
            throw ((AliKj1I) objC1pvtY).eszJ2B0a;
        }
        if (!Db8eU7XV.aXYSYCVY(this.gmzPK) || (iDClkQ0 = (IDClkQ0) get$context().get(IDClkQ0.eTQUrp)) == null || iDClkQ0.isActive()) {
            return zDWsfFRp(objC1pvtY);
        }
        CancellationException cancellationExceptionETQUrp = iDClkQ0.eTQUrp();
        eszJ2B0a(objC1pvtY, cancellationExceptionETQUrp);
        throw cancellationExceptionETQUrp;
    }

    public final boolean sVizei() {
        Object obj = vskcqLTQ.get(this);
        if ((obj instanceof PGzD6265) && ((PGzD6265) obj).zDWsfFRp != null) {
            mTWLV();
            return false;
        }
        fdmP9GD.set(this, 536870911);
        vskcqLTQ.set(this, LNd998w.njNibPNp);
        return true;
    }

    public final void sgXstV(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public String toString() {
        return ydGaB1bU() + '(' + FsJiNjAN.eLbhX59K(this.zYD7SXW6) + "){" + mK94T() + "}@" + FsJiNjAN.aXYSYCVY(this);
    }

    public final void uTIfLNK0(p257ib.ItX6BnZf itX6BnZf, Throwable th2) {
        int i10 = fdmP9GD.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            itX6BnZf.rtsRj(i10, th2, get$context());
        } catch (Throwable th3) {
            UvR31Td.eszJ2B0a(get$context(), new ItX6BnZf("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final boolean uYRSwDm(Throwable th2) {
        if (!myMyVU()) {
            return false;
        }
        Continuation continuation = this.zYD7SXW6;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((p257ib.HicDZW) continuation).mTWLV(th2);
    }

    @Override // kotlinx.coroutines.SFMiYa
    public void wtGiK9b(Function1 function1) {
        NUIvmoc.eLbhX59K(this, new VVpVRy.MY3jR(function1));
    }

    public String ydGaB1bU() {
        return "CancellableContinuation";
    }

    public final Object yiLiUsMh(MkXy0K3 mkXy0K3, Object obj, int i10, Function3 function3, Object obj2) {
        if (obj instanceof AliKj1I) {
            return obj;
        }
        if ((Db8eU7XV.aXYSYCVY(i10) || obj2 != null) && !(function3 == null && !(mkXy0K3 instanceof VVpVRy) && obj2 == null)) {
            return new PGzD6265(obj, mkXy0K3 instanceof VVpVRy ? (VVpVRy) mkXy0K3 : null, function3, obj2, null, 16, null);
        }
        return obj;
    }

    @Override // kotlinx.coroutines.SFMiYa
    public boolean yxejkub() {
        return !(c1pvtY() instanceof MkXy0K3);
    }

    public void z3luKc() {
        IJQvNt iJQvNtCeTXybVl = ceTXybVl();
        if (iJQvNtCeTXybVl != null && yxejkub()) {
            iJQvNtCeTXybVl.dispose();
            pz7TsV.set(this, CadWAic.njNibPNp);
        }
    }

    @Override // kotlinx.coroutines.B7egvu
    public Object zDWsfFRp(Object obj) {
        return obj instanceof PGzD6265 ? ((PGzD6265) obj).eszJ2B0a : obj;
    }

    public final Void zPJpxWz(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }
}
