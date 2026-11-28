package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static final void eLbhX59K(Context context, pg42gf77.RFQ3AA8 sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.ydGaB1bU();
            try {
                sqLiteDatabase.vZ7b2("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                sqLiteDatabase.vZ7b2("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.i8UtiT();
            } finally {
                sqLiteDatabase.pYrsb();
            }
        }
    }

    public static final void ivfTYNl(WorkDatabase workDatabase, String str, int i10) {
        workDatabase.jAM6dcNA().eszJ2B0a(new weea2.LNd998w(str, Long.valueOf(i10)));
    }

    public static final int zDWsfFRp(WorkDatabase workDatabase, String str) {
        Long lAXYSYCVY = workDatabase.jAM6dcNA().aXYSYCVY(str);
        int iLongValue = lAXYSYCVY != null ? (int) lAXYSYCVY.longValue() : 0;
        ivfTYNl(workDatabase, str, iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0);
        return iLongValue;
    }
}
