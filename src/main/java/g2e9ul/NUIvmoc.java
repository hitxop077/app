package g2e9ul;

import android.location.Location;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.identity.ZQB7k;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc {
    public static final DecimalFormat aXYSYCVY;
    public static final StringBuilder eLbhX59K;
    public static final DecimalFormat eszJ2B0a;

    static {
        Locale locale = Locale.ROOT;
        eszJ2B0a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        aXYSYCVY = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        eLbhX59K = new StringBuilder();
    }

    public static StringBuilder eszJ2B0a(Location location, StringBuilder sb2) {
        sb2.ensureCapacity(100);
        if (location == null) {
            sb2.append((String) null);
            return sb2;
        }
        sb2.append("{");
        sb2.append(location.getProvider());
        sb2.append(", ");
        if (kq7u0a.MY3jR.rjljd6i(location)) {
            sb2.append("mock, ");
        }
        DecimalFormat decimalFormat = eszJ2B0a;
        sb2.append(decimalFormat.format(location.getLatitude()));
        sb2.append(",");
        sb2.append(decimalFormat.format(location.getLongitude()));
        if (location.hasAccuracy()) {
            sb2.append("±");
            sb2.append(aXYSYCVY.format(location.getAccuracy()));
            sb2.append(p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE);
        }
        if (location.hasAltitude()) {
            sb2.append(", alt=");
            DecimalFormat decimalFormat2 = aXYSYCVY;
            sb2.append(decimalFormat2.format(location.getAltitude()));
            if (kq7u0a.MY3jR.oZ7qYn(location)) {
                sb2.append("±");
                sb2.append(decimalFormat2.format(kq7u0a.MY3jR.ivfTYNl(location)));
            }
            sb2.append(p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE);
        }
        if (location.hasSpeed()) {
            sb2.append(", spd=");
            DecimalFormat decimalFormat3 = aXYSYCVY;
            sb2.append(decimalFormat3.format(location.getSpeed()));
            if (kq7u0a.MY3jR.dUI84(location)) {
                sb2.append("±");
                sb2.append(decimalFormat3.format(kq7u0a.MY3jR.zDWsfFRp(location)));
            }
            sb2.append("m/s");
        }
        if (location.hasBearing()) {
            sb2.append(", brg=");
            DecimalFormat decimalFormat4 = aXYSYCVY;
            sb2.append(decimalFormat4.format(location.getBearing()));
            if (kq7u0a.MY3jR.osx7Pl0E(location)) {
                sb2.append("±");
                sb2.append(decimalFormat4.format(kq7u0a.MY3jR.aXYSYCVY(location)));
            }
            sb2.append("°");
        }
        Bundle extras = location.getExtras();
        String string = extras != null ? extras.getString("floorLabel") : null;
        if (string != null) {
            sb2.append(", fl=");
            sb2.append(string);
        }
        Bundle extras2 = location.getExtras();
        String string2 = extras2 != null ? extras2.getString("levelId") : null;
        if (string2 != null) {
            sb2.append(", lv=");
            sb2.append(string2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        sb2.append(", ert=");
        sb2.append(ZQB7k.eszJ2B0a(kq7u0a.MY3jR.eLbhX59K(location) + jCurrentTimeMillis));
        sb2.append('}');
        return sb2;
    }
}
