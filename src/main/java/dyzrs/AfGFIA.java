package dyzrs;

import androidx.camera.core.impl.FtRxP0tp;
import androidx.camera.core.impl.Sk4GIh;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AfGFIA {
    public static final AfGFIA eszJ2B0a = zDWsfFRp(0, MY3jR.INACTIVE);
    public static final Set aXYSYCVY = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));
    public static final Sk4GIh eLbhX59K = FtRxP0tp.ivfTYNl(zDWsfFRp(0, MY3jR.ACTIVE));

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        ACTIVE,
        INACTIVE
    }

    public static AfGFIA ivfTYNl(int i10, MY3jR mY3jR, Wl27nX2.GU39Hcg gU39Hcg) {
        return new W7Cnq5(i10, mY3jR, gU39Hcg);
    }

    public static AfGFIA zDWsfFRp(int i10, MY3jR mY3jR) {
        return new W7Cnq5(i10, mY3jR, null);
    }

    public abstract Wl27nX2.GU39Hcg aXYSYCVY();

    public abstract MY3jR eLbhX59K();

    public abstract int eszJ2B0a();
}
