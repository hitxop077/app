package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZTkvew3 {
    public final pahtxf.SFMiYa aXYSYCVY;
    public final MY3jR eszJ2B0a;
    public final Map eLbhX59K = new HashMap();
    public final Map zDWsfFRp = new HashMap();
    public final Map ivfTYNl = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        long aXYSYCVY(int i10, Size size);

        Size[] dUI84(int i10);

        Size[] eLbhX59K(int i10);

        StreamConfigurationMap eszJ2B0a();

        Size[] ivfTYNl();

        Size[] oZ7qYn(Range range);

        Range[] osx7Pl0E(Size size);

        int[] zDWsfFRp();
    }

    public ZTkvew3(StreamConfigurationMap streamConfigurationMap, pahtxf.SFMiYa sFMiYa) {
        this.eszJ2B0a = new ZQB7k(streamConfigurationMap);
        this.aXYSYCVY = sFMiYa;
    }

    public static ZTkvew3 rjljd6i(StreamConfigurationMap streamConfigurationMap, pahtxf.SFMiYa sFMiYa) {
        return new ZTkvew3(streamConfigurationMap, sFMiYa);
    }

    public Range[] aXYSYCVY(Size size) {
        return this.eszJ2B0a.osx7Pl0E(size);
    }

    public Size[] dUI84(int i10) {
        Size[] sizeArrELbhX59K = null;
        if (this.eLbhX59K.containsKey(Integer.valueOf(i10))) {
            if (((Size[]) this.eLbhX59K.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.eLbhX59K.get(Integer.valueOf(i10))).clone();
        }
        try {
            sizeArrELbhX59K = this.eszJ2B0a.eLbhX59K(i10);
        } catch (Throwable th2) {
            BcXKTU.uTIfLNK0("StreamConfigurationMapCompat", "Failed to get output sizes for " + i10, th2);
        }
        if (sizeArrELbhX59K != null && sizeArrELbhX59K.length != 0) {
            Size[] sizeArrAXYSYCVY = this.aXYSYCVY.aXYSYCVY(sizeArrELbhX59K, i10);
            this.eLbhX59K.put(Integer.valueOf(i10), sizeArrAXYSYCVY);
            return (Size[]) sizeArrAXYSYCVY.clone();
        }
        BcXKTU.q1ORKN("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArrELbhX59K;
    }

    public Size[] eLbhX59K() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public Size[] eszJ2B0a(int i10) {
        if (this.zDWsfFRp.containsKey(Integer.valueOf(i10))) {
            if (((Size[]) this.zDWsfFRp.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.zDWsfFRp.get(Integer.valueOf(i10))).clone();
        }
        Size[] sizeArrDUI84 = this.eszJ2B0a.dUI84(i10);
        if (sizeArrDUI84 != null && sizeArrDUI84.length > 0) {
            sizeArrDUI84 = this.aXYSYCVY.aXYSYCVY(sizeArrDUI84, i10);
        }
        this.zDWsfFRp.put(Integer.valueOf(i10), sizeArrDUI84);
        if (sizeArrDUI84 != null) {
            return (Size[]) sizeArrDUI84.clone();
        }
        return null;
    }

    public int[] ivfTYNl() {
        int[] iArrZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (iArrZDWsfFRp == null) {
            return null;
        }
        return (int[]) iArrZDWsfFRp.clone();
    }

    public StreamConfigurationMap oZ7qYn() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public long osx7Pl0E(int i10, Size size) {
        try {
            return this.eszJ2B0a.aXYSYCVY(i10, size);
        } catch (RuntimeException e10) {
            BcXKTU.uTIfLNK0("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i10 + " and size = " + size, e10);
            return 0L;
        }
    }

    public Size[] zDWsfFRp(Range range) {
        return this.eszJ2B0a.oZ7qYn(range);
    }
}
