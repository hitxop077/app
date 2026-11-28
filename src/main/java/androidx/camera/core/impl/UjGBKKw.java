package androidx.camera.core.impl;

import android.graphics.Rect;
import android.util.Range;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface UjGBKKw extends nuw20tz.AXWzg4r {
    Set aXYSYCVY();

    boolean bsO5Vo();

    default void dUI84(nuw20tz.H8UuVVi h8UuVVi) {
        A1EmNsWL.aXYSYCVY(h8UuVVi);
    }

    String ivfTYNl();

    Object jAM6dcNA();

    DfHk7 mK94T();

    Rect mTWLV();

    Set n84TFkA9();

    List nyeBEo();

    void oZ7qYn(NUIvmoc nUIvmoc);

    void osx7Pl0E(Executor executor, NUIvmoc nUIvmoc);

    List oyaOvpOs(int i10);

    boolean qLLw0g();

    List rJCQt16(int i10);

    default boolean rjljd6i(knkelhif.AAnYcst aAnYcst, nuw20tz.IGmZk iGmZk) {
        for (j0ovot.AAnYcst aAnYcst2 : aAnYcst.eszJ2B0a()) {
            if (!aAnYcst2.zDWsfFRp(this, iGmZk)) {
                nuw20tz.BcXKTU.eszJ2B0a("CameraInfoInternal", aAnYcst2 + " is not supported.");
                return false;
            }
        }
        try {
            A1EmNsWL.eLbhX59K(this, iGmZk, false, aAnYcst);
            return true;
        } catch (IllegalArgumentException | o6e1e5.XbU7b.MY3jR e10) {
            nuw20tz.BcXKTU.aXYSYCVY("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e10);
            return false;
        }
    }

    DuA2vx rtsRj();

    Ctz0A uTIfLNK0();

    Set zDWsfFRp();

    List zPJpxWz(Range range);

    default UjGBKKw c1pvtY() {
        return this;
    }
}
