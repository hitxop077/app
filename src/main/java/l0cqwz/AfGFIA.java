package l0cqwz;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.IGmZk;
import androidx.camera.core.impl.JnxaAci;
import java.util.concurrent.Executor;
import nuw20tz.FtzTzIH2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AfGFIA implements IGmZk {
    public Kuh1mAB7 aXYSYCVY;
    public final IGmZk eszJ2B0a;

    public AfGFIA(IGmZk iGmZk) {
        this.eszJ2B0a = iGmZk;
    }

    public static /* synthetic */ void osx7Pl0E(AfGFIA afGFIA, IGmZk.MY3jR mY3jR, IGmZk iGmZk) {
        afGFIA.getClass();
        mY3jR.eszJ2B0a(afGFIA);
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void close() {
        this.eszJ2B0a.close();
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void dUI84(final IGmZk.MY3jR mY3jR, Executor executor) {
        this.eszJ2B0a.dUI84(new IGmZk.MY3jR() { // from class: l0cqwz.Qq2TyU2J
            @Override // androidx.camera.core.impl.IGmZk.MY3jR
            public final void eszJ2B0a(IGmZk iGmZk) {
                AfGFIA.osx7Pl0E(this.eszJ2B0a, mY3jR, iGmZk);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.IGmZk
    public androidx.camera.core.LNd998w eLbhX59K() {
        return zPJpxWz(this.eszJ2B0a.eLbhX59K());
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getHeight() {
        return this.eszJ2B0a.getHeight();
    }

    @Override // androidx.camera.core.impl.IGmZk
    public Surface getSurface() {
        return this.eszJ2B0a.getSurface();
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getWidth() {
        return this.eszJ2B0a.getWidth();
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void ivfTYNl() {
        this.eszJ2B0a.ivfTYNl();
    }

    public void oZ7qYn(Kuh1mAB7 kuh1mAB7) {
        wodoxfe.HicDZW.zPJpxWz(this.aXYSYCVY == null, "Pending request should be null");
        this.aXYSYCVY = kuh1mAB7;
    }

    public void rjljd6i() {
        this.aXYSYCVY = null;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public androidx.camera.core.LNd998w zDWsfFRp() {
        return zPJpxWz(this.eszJ2B0a.zDWsfFRp());
    }

    public final androidx.camera.core.LNd998w zPJpxWz(androidx.camera.core.LNd998w lNd998w) {
        if (lNd998w == null) {
            return null;
        }
        JnxaAci jnxaAciAXYSYCVY = this.aXYSYCVY == null ? JnxaAci.aXYSYCVY() : JnxaAci.eszJ2B0a(new Pair(this.aXYSYCVY.zPJpxWz(), this.aXYSYCVY.rjljd6i().get(0)));
        this.aXYSYCVY = null;
        return new FtzTzIH2(lNd998w, new Size(lNd998w.getWidth(), lNd998w.getHeight()), new o6e1e5.RFQ3AA8(new n71byuu.Bv3FS(jnxaAciAXYSYCVY, lNd998w.nCkWf().eszJ2B0a())));
    }
}
