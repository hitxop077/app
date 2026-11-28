package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Kuh1mAB7 extends kotlinx.coroutines.flow.internal.LNd998w {
    public final AtomicReference eszJ2B0a = new AtomicReference(null);

    public final void dUI84() {
        AtomicReference atomicReference = this.eszJ2B0a;
        while (true) {
            Object objEszJ2B0a = p257ib.LNd998w.eszJ2B0a(atomicReference);
            if (objEszJ2B0a == null || objEszJ2B0a == FsJiNjAN.aXYSYCVY) {
                return;
            }
            if (objEszJ2B0a == FsJiNjAN.eszJ2B0a) {
                if (androidx.camera.view.H8UuVVi.eszJ2B0a(this.eszJ2B0a, objEszJ2B0a, FsJiNjAN.aXYSYCVY)) {
                    return;
                }
            } else if (androidx.camera.view.H8UuVVi.eszJ2B0a(this.eszJ2B0a, objEszJ2B0a, FsJiNjAN.eszJ2B0a)) {
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.VI3TfJlk) objEszJ2B0a).resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                return;
            }
        }
    }

    public final Object ivfTYNl(Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (!androidx.camera.view.H8UuVVi.eszJ2B0a(this.eszJ2B0a, FsJiNjAN.eszJ2B0a, vI3TfJlk)) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final boolean oZ7qYn() {
        Object andSet = this.eszJ2B0a.getAndSet(FsJiNjAN.eszJ2B0a);
        Intrinsics.checkNotNull(andSet);
        return andSet == FsJiNjAN.aXYSYCVY;
    }

    @Override // kotlinx.coroutines.flow.internal.LNd998w
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public Continuation[] aXYSYCVY(BgOcqi bgOcqi) {
        p257ib.LNd998w.aXYSYCVY(this.eszJ2B0a, null);
        return kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
    }

    @Override // kotlinx.coroutines.flow.internal.LNd998w
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(BgOcqi bgOcqi) {
        if (p257ib.LNd998w.eszJ2B0a(this.eszJ2B0a) != null) {
            return false;
        }
        p257ib.LNd998w.aXYSYCVY(this.eszJ2B0a, FsJiNjAN.eszJ2B0a);
        return true;
    }
}
