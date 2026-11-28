package p349lb;

import X7.bmQ.LXsi;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.NUIvmoc;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.SvaBAkIt;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.selects.Lx1jI;
import p257ib.GMtmhHQ;
import p257ib.ItX6BnZf;
import p738ya.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class JQAVH {
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    public final int njNibPNp;
    private volatile /* synthetic */ Object tail$volatile;
    public final Function3 vo5p9AUA;
    public static final /* synthetic */ AtomicReferenceFieldUpdater gmzPK = AtomicReferenceFieldUpdater.newUpdater(JQAVH.class, Object.class, LXsi.FvhfMYlSLu);
    public static final /* synthetic */ AtomicLongFieldUpdater zYD7SXW6 = AtomicLongFieldUpdater.newUpdater(JQAVH.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater xINpNt2d = AtomicReferenceFieldUpdater.newUpdater(JQAVH.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater fdmP9GD = AtomicLongFieldUpdater.newUpdater(JQAVH.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater vskcqLTQ = AtomicIntegerFieldUpdater.newUpdater(JQAVH.class, "_availablePermits$volatile");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function2 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(2, Bv3FS.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (VVpVRy) obj2);
        }

        public final VVpVRy invoke(long j10, VVpVRy vVpVRy) {
            return Bv3FS.zPJpxWz(j10, vVpVRy);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2, Bv3FS.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (VVpVRy) obj2);
        }

        public final VVpVRy invoke(long j10, VVpVRy vVpVRy) {
            return Bv3FS.zPJpxWz(j10, vVpVRy);
        }
    }

    public JQAVH(int i10, int i11) {
        this.njNibPNp = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        VVpVRy vVpVRy = new VVpVRy(0L, null, 2);
        this.head$volatile = vVpVRy;
        this.tail$volatile = vVpVRy;
        this._availablePermits$volatile = i10 - i11;
        this.vo5p9AUA = new Function3() { // from class: lb.HicDZW
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return JQAVH.rtsRj(this.njNibPNp, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    public static final Unit rtsRj(JQAVH jqavh, Throwable th2, Unit unit, CoroutineContext coroutineContext) {
        jqavh.release();
        return Unit.INSTANCE;
    }

    public final int aXYSYCVY() {
        return Math.max(vskcqLTQ.get(this), 0);
    }

    public final boolean bsO5Vo() {
        Object objELbhX59K;
        VVpVRy vVpVRy = (VVpVRy) gmzPK.get(this);
        long andIncrement = zYD7SXW6.getAndIncrement(this);
        long j10 = andIncrement / ((long) Bv3FS.osx7Pl0E);
        AAnYcst aAnYcst = AAnYcst.INSTANCE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gmzPK;
        loop0: while (true) {
            objELbhX59K = p257ib.AAnYcst.eLbhX59K(vVpVRy, j10, aAnYcst);
            if (GMtmhHQ.eLbhX59K(objELbhX59K)) {
                break;
            }
            ItX6BnZf itX6BnZfAXYSYCVY = GMtmhHQ.aXYSYCVY(objELbhX59K);
            while (true) {
                ItX6BnZf itX6BnZf = (ItX6BnZf) atomicReferenceFieldUpdater.get(this);
                if (itX6BnZf.gmzPK >= itX6BnZfAXYSYCVY.gmzPK) {
                    break loop0;
                }
                if (!itX6BnZfAXYSYCVY.n84TFkA9()) {
                    break;
                }
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, itX6BnZf, itX6BnZfAXYSYCVY)) {
                    if (!itX6BnZf.mTWLV()) {
                        break loop0;
                    }
                    itX6BnZf.uYRSwDm();
                    break loop0;
                }
                if (itX6BnZfAXYSYCVY.mTWLV()) {
                    itX6BnZfAXYSYCVY.uYRSwDm();
                }
            }
        }
        VVpVRy vVpVRy2 = (VVpVRy) GMtmhHQ.aXYSYCVY(objELbhX59K);
        vVpVRy2.eLbhX59K();
        if (vVpVRy2.gmzPK > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) Bv3FS.osx7Pl0E));
        Object andSet = vVpVRy2.bsO5Vo().getAndSet(i10, Bv3FS.aXYSYCVY);
        if (andSet != null) {
            if (andSet == Bv3FS.ivfTYNl) {
                return false;
            }
            return n84TFkA9(andSet);
        }
        int i11 = Bv3FS.eszJ2B0a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (vVpVRy2.bsO5Vo().get(i10) == Bv3FS.eLbhX59K) {
                return true;
            }
        }
        return !RFQ3AA8.eszJ2B0a(vVpVRy2.bsO5Vo(), i10, Bv3FS.aXYSYCVY, Bv3FS.zDWsfFRp);
    }

    public final Object eLbhX59K(Continuation continuation) throws Throwable {
        if (uTIfLNK0() > 0) {
            return Unit.INSTANCE;
        }
        Object objZPJpxWz = zPJpxWz(continuation);
        return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
    }

    public final boolean n84TFkA9(Object obj) {
        if (!(obj instanceof SFMiYa)) {
            if (obj instanceof Lx1jI) {
                return ((Lx1jI) obj).osx7Pl0E(this, Unit.INSTANCE);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        SFMiYa sFMiYa = (SFMiYa) obj;
        Object objEgsKh = sFMiYa.egsKh(Unit.INSTANCE, null, this.vo5p9AUA);
        if (objEgsKh == null) {
            return false;
        }
        sFMiYa.eImdmIyv(objEgsKh);
        return true;
    }

    public final boolean oyaOvpOs() {
        while (true) {
            int i10 = vskcqLTQ.get(this);
            if (i10 > this.njNibPNp) {
                q1ORKN();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (vskcqLTQ.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    public final void q1ORKN() {
        int i10;
        do {
            i10 = vskcqLTQ.get(this);
            if (i10 <= this.njNibPNp) {
                return;
            }
        } while (!vskcqLTQ.compareAndSet(this, i10, this.njNibPNp));
    }

    public final boolean qLLw0g(SvaBAkIt svaBAkIt) {
        Object objELbhX59K;
        VVpVRy vVpVRy = (VVpVRy) xINpNt2d.get(this);
        long andIncrement = fdmP9GD.getAndIncrement(this);
        MY3jR mY3jR = MY3jR.INSTANCE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xINpNt2d;
        long j10 = andIncrement / ((long) Bv3FS.osx7Pl0E);
        loop0: while (true) {
            objELbhX59K = p257ib.AAnYcst.eLbhX59K(vVpVRy, j10, mY3jR);
            if (!GMtmhHQ.eLbhX59K(objELbhX59K)) {
                ItX6BnZf itX6BnZfAXYSYCVY = GMtmhHQ.aXYSYCVY(objELbhX59K);
                while (true) {
                    ItX6BnZf itX6BnZf = (ItX6BnZf) atomicReferenceFieldUpdater.get(this);
                    if (itX6BnZf.gmzPK >= itX6BnZfAXYSYCVY.gmzPK) {
                        break loop0;
                    }
                    if (!itX6BnZfAXYSYCVY.n84TFkA9()) {
                        break;
                    }
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, itX6BnZf, itX6BnZfAXYSYCVY)) {
                        if (!itX6BnZf.mTWLV()) {
                            break loop0;
                        }
                        itX6BnZf.uYRSwDm();
                        break loop0;
                    }
                    if (itX6BnZfAXYSYCVY.mTWLV()) {
                        itX6BnZfAXYSYCVY.uYRSwDm();
                    }
                }
            } else {
                break;
            }
        }
        VVpVRy vVpVRy2 = (VVpVRy) GMtmhHQ.aXYSYCVY(objELbhX59K);
        int i10 = (int) (andIncrement % ((long) Bv3FS.osx7Pl0E));
        if (RFQ3AA8.eszJ2B0a(vVpVRy2.bsO5Vo(), i10, null, svaBAkIt)) {
            svaBAkIt.ivfTYNl(vVpVRy2, i10);
            return true;
        }
        if (!RFQ3AA8.eszJ2B0a(vVpVRy2.bsO5Vo(), i10, Bv3FS.aXYSYCVY, Bv3FS.eLbhX59K)) {
            return false;
        }
        if (svaBAkIt instanceof SFMiYa) {
            Intrinsics.checkNotNull(svaBAkIt, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((SFMiYa) svaBAkIt).oyaOvpOs(Unit.INSTANCE, this.vo5p9AUA);
        } else {
            if (!(svaBAkIt instanceof Lx1jI)) {
                throw new IllegalStateException(("unexpected: " + svaBAkIt).toString());
            }
            ((Lx1jI) svaBAkIt).eLbhX59K(Unit.INSTANCE);
        }
        return true;
    }

    public final void release() {
        do {
            int andIncrement = vskcqLTQ.getAndIncrement(this);
            if (andIncrement >= this.njNibPNp) {
                q1ORKN();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.njNibPNp).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!bsO5Vo());
    }

    public final void rjljd6i(SFMiYa sFMiYa) {
        while (uTIfLNK0() <= 0) {
            Intrinsics.checkNotNull(sFMiYa, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (qLLw0g((SvaBAkIt) sFMiYa)) {
                return;
            }
        }
        sFMiYa.oyaOvpOs(Unit.INSTANCE, this.vo5p9AUA);
    }

    public final int uTIfLNK0() {
        int andDecrement;
        do {
            andDecrement = vskcqLTQ.getAndDecrement(this);
        } while (andDecrement > this.njNibPNp);
        return andDecrement;
    }

    public final Object zPJpxWz(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlkAXYSYCVY = NUIvmoc.aXYSYCVY(IntrinsicsKt.intercepted(continuation));
        try {
            if (!qLLw0g(vI3TfJlkAXYSYCVY)) {
                rjljd6i(vI3TfJlkAXYSYCVY);
            }
            Object objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        } catch (Throwable th2) {
            vI3TfJlkAXYSYCVY.fIz14cTt();
            throw th2;
        }
    }
}
