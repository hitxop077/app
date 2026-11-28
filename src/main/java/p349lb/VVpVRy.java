package p349lb;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import p257ib.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy extends ItX6BnZf {
    public final /* synthetic */ AtomicReferenceArray xINpNt2d;

    public VVpVRy(long j10, VVpVRy vVpVRy, int i10) {
        super(j10, vVpVRy, i10);
        this.xINpNt2d = new AtomicReferenceArray(Bv3FS.osx7Pl0E);
    }

    public final /* synthetic */ AtomicReferenceArray bsO5Vo() {
        return this.xINpNt2d;
    }

    @Override // p257ib.ItX6BnZf
    public int jAM6dcNA() {
        return Bv3FS.osx7Pl0E;
    }

    @Override // p257ib.ItX6BnZf
    public void rtsRj(int i10, Throwable th2, CoroutineContext coroutineContext) {
        bsO5Vo().set(i10, Bv3FS.ivfTYNl);
        oyaOvpOs();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.gmzPK + ", hashCode=" + hashCode() + ']';
    }
}
