package zy642j;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class PGzD6265 {
    public static Pair aXYSYCVY(com.google.android.exoplayer2.drm.LNd998w lNd998w) {
        Map mapOsx7Pl0E = lNd998w.osx7Pl0E();
        if (mapOsx7Pl0E == null) {
            return null;
        }
        return new Pair(Long.valueOf(eszJ2B0a(mapOsx7Pl0E, "LicenseDurationRemaining")), Long.valueOf(eszJ2B0a(mapOsx7Pl0E, "PlaybackDurationRemaining")));
    }

    public static long eszJ2B0a(Map map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }
}
