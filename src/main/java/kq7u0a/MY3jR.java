package kq7u0a;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static boolean eszJ2B0a(Location location) {
            return location.isMock();
        }
    }

    /* JADX INFO: renamed from: kq7u0a.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1531MY3jR {
        public static float aXYSYCVY(Location location) {
            return location.getSpeedAccuracyMetersPerSecond();
        }

        public static float eLbhX59K(Location location) {
            return location.getVerticalAccuracyMeters();
        }

        public static float eszJ2B0a(Location location) {
            return location.getBearingAccuracyDegrees();
        }

        public static boolean ivfTYNl(Location location) {
            return location.hasSpeedAccuracy();
        }

        public static boolean osx7Pl0E(Location location) {
            return location.hasVerticalAccuracy();
        }

        public static boolean zDWsfFRp(Location location) {
            return location.hasBearingAccuracy();
        }
    }

    public static float aXYSYCVY(Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1531MY3jR.eszJ2B0a(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat("bearingAccuracy", 0.0f);
    }

    public static boolean dUI84(Location location) {
        return Build.VERSION.SDK_INT >= 26 ? C1531MY3jR.ivfTYNl(location) : eszJ2B0a(location, "speedAccuracy");
    }

    public static long eLbhX59K(Location location) {
        return TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos());
    }

    public static boolean eszJ2B0a(Location location, String str) {
        Bundle extras = location.getExtras();
        return extras != null && extras.containsKey(str);
    }

    public static float ivfTYNl(Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1531MY3jR.eLbhX59K(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat("verticalAccuracy", 0.0f);
    }

    public static boolean oZ7qYn(Location location) {
        return Build.VERSION.SDK_INT >= 26 ? C1531MY3jR.osx7Pl0E(location) : eszJ2B0a(location, "verticalAccuracy");
    }

    public static boolean osx7Pl0E(Location location) {
        return Build.VERSION.SDK_INT >= 26 ? C1531MY3jR.zDWsfFRp(location) : eszJ2B0a(location, "bearingAccuracy");
    }

    public static boolean rjljd6i(Location location) {
        return Build.VERSION.SDK_INT >= 31 ? AAnYcst.eszJ2B0a(location) : location.isFromMockProvider();
    }

    public static float zDWsfFRp(Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1531MY3jR.aXYSYCVY(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat("speedAccuracy", 0.0f);
    }
}
