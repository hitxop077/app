package nkz1yj2i;

import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.core.impl.S104V;
import androidx.camera.core.impl.UjGBKKw;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import dyzrs.Bv3FS;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd implements Ctz0A {
    public static final Map osx7Pl0E;
    public final Ctz0A eLbhX59K;
    public final DuA2vx ivfTYNl;
    public final UjGBKKw zDWsfFRp;

    static {
        HashMap map = new HashMap();
        osx7Pl0E = map;
        map.put(1, Bv3FS.osx7Pl0E);
        map.put(8, Bv3FS.zDWsfFRp);
        map.put(6, Bv3FS.eLbhX59K);
        map.put(5, Bv3FS.aXYSYCVY);
        map.put(4, Bv3FS.eszJ2B0a);
        map.put(0, Bv3FS.ivfTYNl);
    }

    public N1vNRFSd(Ctz0A ctz0A, UjGBKKw ujGBKKw, DuA2vx duA2vx) {
        this.eLbhX59K = ctz0A;
        this.zDWsfFRp = ujGBKKw;
        this.ivfTYNl = duA2vx;
    }

    public static boolean zDWsfFRp(S104V s104v) {
        return (s104v instanceof SurfaceProcessingQuirk) && ((SurfaceProcessingQuirk) s104v).aXYSYCVY();
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return this.eLbhX59K.aXYSYCVY(i10) && eLbhX59K(i10);
    }

    public final boolean eLbhX59K(int i10) {
        Bv3FS bv3FS = (Bv3FS) osx7Pl0E.get(Integer.valueOf(i10));
        if (bv3FS == null) {
            return true;
        }
        for (VideoQualityQuirk videoQualityQuirk : this.ivfTYNl.eLbhX59K(VideoQualityQuirk.class)) {
            if (videoQualityQuirk != null && videoQualityQuirk.zDWsfFRp(this.zDWsfFRp, bv3FS) && !zDWsfFRp(videoQualityQuirk)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        if (aXYSYCVY(i10)) {
            return this.eLbhX59K.eszJ2B0a(i10);
        }
        return null;
    }
}
