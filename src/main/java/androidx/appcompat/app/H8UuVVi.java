package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Calendar;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class H8UuVVi {
    public static H8UuVVi zDWsfFRp;
    public final LocationManager aXYSYCVY;
    public final MY3jR eLbhX59K = new MY3jR();
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public long aXYSYCVY;
        public boolean eszJ2B0a;
    }

    public H8UuVVi(Context context, LocationManager locationManager) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = locationManager;
    }

    public static H8UuVVi eszJ2B0a(Context context) {
        if (zDWsfFRp == null) {
            Context applicationContext = context.getApplicationContext();
            zDWsfFRp = new H8UuVVi(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return zDWsfFRp;
    }

    public final Location aXYSYCVY() {
        Location locationELbhX59K = fc6oya3h.W7Cnq5.aXYSYCVY(this.eszJ2B0a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? eLbhX59K("network") : null;
        Location locationELbhX59K2 = fc6oya3h.W7Cnq5.aXYSYCVY(this.eszJ2B0a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? eLbhX59K("gps") : null;
        if (locationELbhX59K2 == null || locationELbhX59K == null) {
            return locationELbhX59K2 != null ? locationELbhX59K2 : locationELbhX59K;
        }
        return locationELbhX59K2.getTime() > locationELbhX59K.getTime() ? locationELbhX59K2 : locationELbhX59K;
    }

    public final Location eLbhX59K(String str) {
        try {
            if (this.aXYSYCVY.isProviderEnabled(str)) {
                return this.aXYSYCVY.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K.aXYSYCVY > System.currentTimeMillis();
    }

    public final void osx7Pl0E(Location location) {
        long j10;
        MY3jR mY3jR = this.eLbhX59K;
        long jCurrentTimeMillis = System.currentTimeMillis();
        XR9Xco xR9XcoAXYSYCVY = XR9Xco.aXYSYCVY();
        xR9XcoAXYSYCVY.eszJ2B0a(jCurrentTimeMillis - BonusExtensionDefaults.MILLIS_PER_DAY, location.getLatitude(), location.getLongitude());
        xR9XcoAXYSYCVY.eszJ2B0a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = xR9XcoAXYSYCVY.eLbhX59K == 1;
        long j11 = xR9XcoAXYSYCVY.aXYSYCVY;
        long j12 = xR9XcoAXYSYCVY.eszJ2B0a;
        xR9XcoAXYSYCVY.eszJ2B0a(jCurrentTimeMillis + BonusExtensionDefaults.MILLIS_PER_DAY, location.getLatitude(), location.getLongitude());
        long j13 = xR9XcoAXYSYCVY.aXYSYCVY;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        mY3jR.eszJ2B0a = z10;
        mY3jR.aXYSYCVY = j10;
    }

    public boolean zDWsfFRp() {
        MY3jR mY3jR = this.eLbhX59K;
        if (ivfTYNl()) {
            return mY3jR.eszJ2B0a;
        }
        Location locationAXYSYCVY = aXYSYCVY();
        if (locationAXYSYCVY != null) {
            osx7Pl0E(locationAXYSYCVY);
            return mY3jR.eszJ2B0a;
        }
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
