package androidx.camera.core.impl;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FtRxP0tp implements Sk4GIh {
    public static final FtRxP0tp aXYSYCVY = new FtRxP0tp(null);
    public final kh5243.N1vNRFSd eszJ2B0a;

    public FtRxP0tp(Object obj) {
        this.eszJ2B0a = z4yzqcs.SFMiYa.mTWLV(obj);
    }

    public static /* synthetic */ void eszJ2B0a(FtRxP0tp ftRxP0tp, Sk4GIh.MY3jR mY3jR) {
        ftRxP0tp.getClass();
        try {
            mY3jR.eszJ2B0a(ftRxP0tp.eszJ2B0a.get());
        } catch (InterruptedException | ExecutionException e10) {
            mY3jR.onError(e10);
        }
    }

    public static Sk4GIh ivfTYNl(Object obj) {
        return obj == null ? aXYSYCVY : new FtRxP0tp(obj);
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public kh5243.N1vNRFSd aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void eLbhX59K(Executor executor, final Sk4GIh.MY3jR mY3jR) {
        this.eszJ2B0a.yxejkub(new Runnable() { // from class: androidx.camera.core.impl.KpPYc30
            @Override // java.lang.Runnable
            public final void run() {
                FtRxP0tp.eszJ2B0a(this.njNibPNp, mY3jR);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void zDWsfFRp(Sk4GIh.MY3jR mY3jR) {
    }
}
