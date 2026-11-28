package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class NUIvmoc {
    public static final VI3TfJlk aXYSYCVY(Continuation continuation) {
        if (!(continuation instanceof p257ib.HicDZW)) {
            return new VI3TfJlk(continuation, 1);
        }
        VI3TfJlk vI3TfJlkZPJpxWz = ((p257ib.HicDZW) continuation).zPJpxWz();
        if (vI3TfJlkZPJpxWz != null) {
            if (!vI3TfJlkZPJpxWz.sVizei()) {
                vI3TfJlkZPJpxWz = null;
            }
            if (vI3TfJlkZPJpxWz != null) {
                return vI3TfJlkZPJpxWz;
            }
        }
        return new VI3TfJlk(continuation, 2);
    }

    public static final void eLbhX59K(SFMiYa sFMiYa, VVpVRy vVpVRy) {
        if (!(sFMiYa instanceof VI3TfJlk)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((VI3TfJlk) sFMiYa).f4bPf(vVpVRy);
    }

    public static final void eszJ2B0a(SFMiYa sFMiYa, IJQvNt iJQvNt) {
        eLbhX59K(sFMiYa, new D4KLUvX(iJQvNt));
    }
}
