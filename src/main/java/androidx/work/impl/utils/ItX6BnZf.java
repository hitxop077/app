package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ItX6BnZf {
    public final WorkDatabase eszJ2B0a;

    public ItX6BnZf(WorkDatabase workDatabase) {
        this.eszJ2B0a = workDatabase;
    }

    public static void eLbhX59K(Context context, pg42gf77.RFQ3AA8 rfq3aa8) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            rfq3aa8.ydGaB1bU();
            try {
                rfq3aa8.vZ7b2("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                rfq3aa8.vZ7b2("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                rfq3aa8.i8UtiT();
            } finally {
                rfq3aa8.pYrsb();
            }
        }
    }

    public boolean aXYSYCVY() {
        Long lAXYSYCVY = this.eszJ2B0a.jAM6dcNA().aXYSYCVY("reschedule_needed");
        return lAXYSYCVY != null && lAXYSYCVY.longValue() == 1;
    }

    public long eszJ2B0a() {
        Long lAXYSYCVY = this.eszJ2B0a.jAM6dcNA().aXYSYCVY("last_force_stop_ms");
        if (lAXYSYCVY != null) {
            return lAXYSYCVY.longValue();
        }
        return 0L;
    }

    public void ivfTYNl(long j10) {
        this.eszJ2B0a.jAM6dcNA().eszJ2B0a(new weea2.LNd998w("last_force_stop_ms", Long.valueOf(j10)));
    }

    public void osx7Pl0E(boolean z10) {
        this.eszJ2B0a.jAM6dcNA().eszJ2B0a(new weea2.LNd998w("reschedule_needed", z10));
    }

    public void zDWsfFRp(long j10) {
        this.eszJ2B0a.jAM6dcNA().eszJ2B0a(new weea2.LNd998w("last_cancel_all_time_ms", Long.valueOf(j10)));
    }
}
