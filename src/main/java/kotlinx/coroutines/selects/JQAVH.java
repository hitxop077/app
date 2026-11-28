package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.NUIvmoc;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.SvaBAkIt;
import kotlinx.coroutines.VI3TfJlk;
import p257ib.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JQAVH implements kotlinx.coroutines.VVpVRy, LNd998w, Lx1jI, SvaBAkIt {
    public static final /* synthetic */ AtomicReferenceFieldUpdater fdmP9GD = AtomicReferenceFieldUpdater.newUpdater(JQAVH.class, Object.class, "state$volatile");
    public Object gmzPK;
    public final CoroutineContext njNibPNp;
    private volatile /* synthetic */ Object state$volatile = Bv3FS.aXYSYCVY;
    public List vo5p9AUA = new ArrayList(2);
    public int zYD7SXW6 = -1;
    public Object xINpNt2d = Bv3FS.ivfTYNl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JQAVH.this.rJCQt16(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR {
        public final Function3 aXYSYCVY;
        public Object dUI84;
        public final Function3 eLbhX59K;
        public final Object eszJ2B0a;
        public final Object ivfTYNl;
        public int oZ7qYn = -1;
        public final Function3 osx7Pl0E;
        public final Object zDWsfFRp;

        public MY3jR(Object obj, Function3 function3, Function3 function4, Object obj2, Object obj3, Function3 function5) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = function3;
            this.eLbhX59K = function4;
            this.zDWsfFRp = obj2;
            this.ivfTYNl = obj3;
            this.osx7Pl0E = function5;
        }

        public final void aXYSYCVY() {
            Object obj = this.dUI84;
            JQAVH jqavh = JQAVH.this;
            if (obj instanceof ItX6BnZf) {
                ((ItX6BnZf) obj).rtsRj(this.oZ7qYn, null, jqavh.getContext());
                return;
            }
            IJQvNt iJQvNt = obj instanceof IJQvNt ? (IJQvNt) obj : null;
            if (iJQvNt != null) {
                iJQvNt.dispose();
            }
        }

        public final Object eLbhX59K(Object obj, Continuation continuation) {
            Object obj2 = this.ivfTYNl;
            if (this.zDWsfFRp == Bv3FS.rjljd6i()) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((Function1) obj2).invoke(continuation);
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) obj2).invoke(obj, continuation);
        }

        public final Function3 eszJ2B0a(Lx1jI lx1jI, Object obj) {
            Function3 function3 = this.osx7Pl0E;
            if (function3 != null) {
                return (Function3) function3.invoke(lx1jI, this.zDWsfFRp, obj);
            }
            return null;
        }

        public final boolean ivfTYNl(JQAVH jqavh) {
            this.aXYSYCVY.invoke(this.eszJ2B0a, jqavh, this.zDWsfFRp);
            return jqavh.xINpNt2d == Bv3FS.ivfTYNl;
        }

        public final Object zDWsfFRp(Object obj) {
            return this.eLbhX59K.invoke(this.eszJ2B0a, this.zDWsfFRp, obj);
        }
    }

    public JQAVH(CoroutineContext coroutineContext) {
        this.njNibPNp = coroutineContext;
    }

    public static /* synthetic */ void bsO5Vo(JQAVH jqavh, MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        jqavh.n84TFkA9(mY3jR, z10);
    }

    public static /* synthetic */ Object mTWLV(JQAVH jqavh, Continuation continuation) {
        return jqavh.oyaOvpOs() ? jqavh.uYRSwDm(continuation) : jqavh.rJCQt16(continuation);
    }

    private final boolean oyaOvpOs() {
        return fdmP9GD.get(this) instanceof MY3jR;
    }

    @Override // kotlinx.coroutines.VVpVRy
    public void aXYSYCVY(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fdmP9GD;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == Bv3FS.eLbhX59K) {
                return;
            }
        } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, obj, Bv3FS.zDWsfFRp));
        List list = this.vo5p9AUA;
        if (list == null) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((MY3jR) it2.next()).aXYSYCVY();
        }
        this.xINpNt2d = Bv3FS.ivfTYNl;
        this.vo5p9AUA = null;
    }

    public final VVpVRy c1pvtY(Object obj, Object obj2) {
        return Bv3FS.eszJ2B0a(eImdmIyv(obj, obj2));
    }

    @Override // kotlinx.coroutines.selects.LNd998w
    public void dUI84(W7Cnq5 w7Cnq5, Function2 function2) {
        bsO5Vo(this, new MY3jR(w7Cnq5.zDWsfFRp(), w7Cnq5.eLbhX59K(), w7Cnq5.aXYSYCVY(), null, function2, w7Cnq5.eszJ2B0a()), false, 1, null);
    }

    public final int eImdmIyv(Object obj, Object obj2) {
        while (true) {
            Object obj3 = fdmP9GD.get(this);
            if (obj3 instanceof SFMiYa) {
                MY3jR mY3jRJAM6dcNA = jAM6dcNA(obj);
                if (mY3jRJAM6dcNA == null) {
                    continue;
                } else {
                    Function3 function3EszJ2B0a = mY3jRJAM6dcNA.eszJ2B0a(this, obj2);
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, this, obj3, mY3jRJAM6dcNA)) {
                        this.xINpNt2d = obj2;
                        if (Bv3FS.zPJpxWz((SFMiYa) obj3, function3EszJ2B0a)) {
                            return 0;
                        }
                        this.xINpNt2d = Bv3FS.ivfTYNl;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.areEqual(obj3, Bv3FS.eLbhX59K) || (obj3 instanceof MY3jR)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, Bv3FS.zDWsfFRp)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, Bv3FS.aXYSYCVY)) {
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, this, obj3, CollectionsKt.listOf(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, this, obj3, CollectionsKt.plus((Collection<? extends Object>) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.selects.Lx1jI
    public void eLbhX59K(Object obj) {
        this.xINpNt2d = obj;
    }

    @Override // kotlinx.coroutines.selects.LNd998w
    public void eszJ2B0a(N1vNRFSd n1vNRFSd, Function1 function1) {
        bsO5Vo(this, new MY3jR(n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K(), n1vNRFSd.aXYSYCVY(), Bv3FS.rjljd6i(), function1, n1vNRFSd.eszJ2B0a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.Lx1jI
    public CoroutineContext getContext() {
        return this.njNibPNp;
    }

    @Override // kotlinx.coroutines.SvaBAkIt
    public void ivfTYNl(ItX6BnZf itX6BnZf, int i10) {
        this.gmzPK = itX6BnZf;
        this.zYD7SXW6 = i10;
    }

    public final MY3jR jAM6dcNA(Object obj) {
        List list = this.vo5p9AUA;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        for (Object obj3 : list) {
            if (((MY3jR) obj3).eszJ2B0a == obj) {
                obj2 = obj3;
                break;
            }
        }
        MY3jR mY3jR = (MY3jR) obj2;
        if (mY3jR != null) {
            return mY3jR;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final Object mK94T(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fdmP9GD;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == Bv3FS.aXYSYCVY) {
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, this, obj, vI3TfJlk)) {
                    NUIvmoc.eLbhX59K(vI3TfJlk, this);
                    break;
                }
            } else {
                if (!(obj instanceof List)) {
                    if (obj instanceof MY3jR) {
                        vI3TfJlk.oyaOvpOs(Unit.INSTANCE, ((MY3jR) obj).eszJ2B0a(this, this.xINpNt2d));
                        break;
                    }
                    throw new IllegalStateException(("unexpected state: " + obj).toString());
                }
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, this, obj, Bv3FS.aXYSYCVY)) {
                    Iterator it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        sMxPLer(it2.next());
                    }
                }
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final void n84TFkA9(MY3jR mY3jR, boolean z10) {
        if (fdmP9GD.get(this) instanceof MY3jR) {
            return;
        }
        if (!z10) {
            q1ORKN(mY3jR.eszJ2B0a);
        }
        if (!mY3jR.ivfTYNl(this)) {
            fdmP9GD.set(this, mY3jR);
            return;
        }
        if (!z10) {
            List list = this.vo5p9AUA;
            Intrinsics.checkNotNull(list);
            list.add(mY3jR);
        }
        mY3jR.dUI84 = this.gmzPK;
        mY3jR.oZ7qYn = this.zYD7SXW6;
        this.gmzPK = null;
        this.zYD7SXW6 = -1;
    }

    @Override // kotlinx.coroutines.selects.Lx1jI
    public boolean osx7Pl0E(Object obj, Object obj2) {
        return eImdmIyv(obj, obj2) == 0;
    }

    public final void q1ORKN(Object obj) {
        List list = this.vo5p9AUA;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (((MY3jR) it2.next()).eszJ2B0a == obj) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rJCQt16(Continuation continuation) {
        AAnYcst aAnYcst;
        JQAVH jqavh;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            if (mK94T(aAnYcst) != coroutine_suspended) {
                jqavh = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        jqavh = (JQAVH) aAnYcst.L$0;
        ResultKt.throwOnFailure(obj);
        aAnYcst.L$0 = null;
        aAnYcst.label = 2;
        Object objUYRSwDm = jqavh.uYRSwDm(aAnYcst);
        return objUYRSwDm == coroutine_suspended ? coroutine_suspended : objUYRSwDm;
    }

    public final void sMxPLer(Object obj) {
        MY3jR mY3jRJAM6dcNA = jAM6dcNA(obj);
        Intrinsics.checkNotNull(mY3jRJAM6dcNA);
        mY3jRJAM6dcNA.dUI84 = null;
        mY3jRJAM6dcNA.oZ7qYn = -1;
        n84TFkA9(mY3jRJAM6dcNA, true);
    }

    public final void uTIfLNK0(MY3jR mY3jR) {
        List<MY3jR> list = this.vo5p9AUA;
        if (list == null) {
            return;
        }
        for (MY3jR mY3jR2 : list) {
            if (mY3jR2 != mY3jR) {
                mY3jR2.aXYSYCVY();
            }
        }
        fdmP9GD.set(this, Bv3FS.eLbhX59K);
        this.xINpNt2d = Bv3FS.ivfTYNl;
        this.vo5p9AUA = null;
    }

    public final Object uYRSwDm(Continuation continuation) {
        Object obj = fdmP9GD.get(this);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        MY3jR mY3jR = (MY3jR) obj;
        Object obj2 = this.xINpNt2d;
        uTIfLNK0(mY3jR);
        return mY3jR.eLbhX59K(mY3jR.zDWsfFRp(obj2), continuation);
    }

    public Object yxejkub(Continuation continuation) {
        return mTWLV(this, continuation);
    }

    @Override // kotlinx.coroutines.selects.Lx1jI
    public void zDWsfFRp(IJQvNt iJQvNt) {
        this.gmzPK = iJQvNt;
    }
}
