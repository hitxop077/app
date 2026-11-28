package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GAJbYy {
    public static final Range eszJ2B0a = new Range(0, 0);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(nuw20tz.AfGFIA afGFIA);

        public abstract MY3jR dUI84(int i10);

        public abstract MY3jR eLbhX59K(Range range);

        public abstract GAJbYy eszJ2B0a();

        public abstract MY3jR ivfTYNl(Size size);

        public abstract MY3jR oZ7qYn(boolean z10);

        public abstract MY3jR osx7Pl0E(Size size);

        public abstract MY3jR zDWsfFRp(D4KLUvX d4KLUvX);
    }

    public static MY3jR eszJ2B0a(Size size) {
        return new VI3TfJlk.AAnYcst().osx7Pl0E(size).ivfTYNl(size).dUI84(0).eLbhX59K(eszJ2B0a).aXYSYCVY(nuw20tz.AfGFIA.zDWsfFRp).oZ7qYn(false);
    }

    public abstract nuw20tz.AfGFIA aXYSYCVY();

    public abstract int dUI84();

    public abstract Range eLbhX59K();

    public abstract Size ivfTYNl();

    public abstract boolean oZ7qYn();

    public abstract Size osx7Pl0E();

    public abstract MY3jR rjljd6i();

    public abstract D4KLUvX zDWsfFRp();
}
