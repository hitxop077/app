package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final /* synthetic */ AtomicIntegerFieldUpdater aXYSYCVY = AtomicIntegerFieldUpdater.newUpdater(N1vNRFSd.class, "notCompletedCount$volatile");
    public final ZTkvew3[] eszJ2B0a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements VVpVRy {
        public final MY3jR[] njNibPNp;

        public AAnYcst(MY3jR[] mY3jRArr) {
            this.njNibPNp = mY3jRArr;
        }

        @Override // kotlinx.coroutines.VVpVRy
        public void aXYSYCVY(Throwable th2) {
            eszJ2B0a();
        }

        public final void eszJ2B0a() {
            for (MY3jR mY3jR : this.njNibPNp) {
                mY3jR.eImdmIyv().dispose();
            }
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.njNibPNp + ']';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends HTDmd {
        public static final /* synthetic */ AtomicReferenceFieldUpdater pz7TsV = AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;
        public IJQvNt fdmP9GD;
        public final SFMiYa xINpNt2d;

        public MY3jR(SFMiYa sFMiYa) {
            this.xINpNt2d = sFMiYa;
        }

        @Override // kotlinx.coroutines.HTDmd
        public void bsO5Vo(Throwable th2) {
            if (th2 != null) {
                Object objGA0EO = this.xINpNt2d.gA0EO(th2);
                if (objGA0EO != null) {
                    this.xINpNt2d.eImdmIyv(objGA0EO);
                    AAnYcst aAnYcstC1pvtY = c1pvtY();
                    if (aAnYcstC1pvtY != null) {
                        aAnYcstC1pvtY.eszJ2B0a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (N1vNRFSd.zDWsfFRp().decrementAndGet(N1vNRFSd.this) == 0) {
                SFMiYa sFMiYa = this.xINpNt2d;
                ZTkvew3[] zTkvew3Arr = N1vNRFSd.this.eszJ2B0a;
                ArrayList arrayList = new ArrayList(zTkvew3Arr.length);
                for (ZTkvew3 zTkvew3 : zTkvew3Arr) {
                    arrayList.add(zTkvew3.oZ7qYn());
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(arrayList));
            }
        }

        public final AAnYcst c1pvtY() {
            return (AAnYcst) pz7TsV.get(this);
        }

        public final IJQvNt eImdmIyv() {
            IJQvNt iJQvNt = this.fdmP9GD;
            if (iJQvNt != null) {
                return iJQvNt;
            }
            Intrinsics.throwUninitializedPropertyAccessException("handle");
            return null;
        }

        public final void eTQUrp(AAnYcst aAnYcst) {
            pz7TsV.set(this, aAnYcst);
        }

        @Override // kotlinx.coroutines.HTDmd
        public boolean n84TFkA9() {
            return false;
        }

        public final void nyeBEo(IJQvNt iJQvNt) {
            this.fdmP9GD = iJQvNt;
        }
    }

    public N1vNRFSd(ZTkvew3[] zTkvew3Arr) {
        this.eszJ2B0a = zTkvew3Arr;
        this.notCompletedCount$volatile = zTkvew3Arr.length;
    }

    public static final /* synthetic */ AtomicIntegerFieldUpdater zDWsfFRp() {
        return aXYSYCVY;
    }

    public final Object eLbhX59K(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        int length = this.eszJ2B0a.length;
        MY3jR[] mY3jRArr = new MY3jR[length];
        for (int i10 = 0; i10 < length; i10++) {
            ZTkvew3 zTkvew3 = this.eszJ2B0a[i10];
            zTkvew3.start();
            MY3jR mY3jR = new MY3jR(vI3TfJlk);
            mY3jR.nyeBEo(HUx1xD.rJCQt16(zTkvew3, false, mY3jR, 1, null));
            Unit unit = Unit.INSTANCE;
            mY3jRArr[i10] = mY3jR;
        }
        AAnYcst aAnYcst = new AAnYcst(mY3jRArr);
        for (int i11 = 0; i11 < length; i11++) {
            mY3jRArr[i11].eTQUrp(aAnYcst);
        }
        if (vI3TfJlk.yxejkub()) {
            aAnYcst.eszJ2B0a();
        } else {
            NUIvmoc.eLbhX59K(vI3TfJlk, aAnYcst);
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
