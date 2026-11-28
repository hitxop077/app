package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static XbU7b eszJ2B0a(S9Hj6Bxi s9Hj6Bxi, int i10, Size size, nuw20tz.AfGFIA afGFIA, List list, D4KLUvX d4KLUvX, int i11, Range range, boolean z10) {
        return new W7Cnq5(s9Hj6Bxi, i10, size, afGFIA, list, d4KLUvX, i11, range, z10);
    }

    public abstract List aXYSYCVY();

    public abstract Size dUI84();

    public abstract nuw20tz.AfGFIA eLbhX59K();

    public abstract D4KLUvX ivfTYNl();

    public abstract S9Hj6Bxi oZ7qYn();

    public abstract int osx7Pl0E();

    public GAJbYy qLLw0g(D4KLUvX d4KLUvX) {
        return GAJbYy.eszJ2B0a(dUI84()).dUI84(osx7Pl0E()).eLbhX59K(rjljd6i()).aXYSYCVY(eLbhX59K()).zDWsfFRp(d4KLUvX).eszJ2B0a();
    }

    public abstract Range rjljd6i();

    public abstract int zDWsfFRp();

    public abstract boolean zPJpxWz();
}
