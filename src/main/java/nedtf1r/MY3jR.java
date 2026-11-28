package nedtf1r;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.H8UuVVi;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.U080F;
import weea2.Bv3FS;
import weea2.HicDZW;
import weea2.JQAVH;
import weea2.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final String eszJ2B0a = H8UuVVi.rjljd6i("Alarms");

    public static void aXYSYCVY(Context context, VVpVRy vVpVRy, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, androidx.work.impl.background.systemalarm.MY3jR.eLbhX59K(context, vVpVRy), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Cancelling existing alarm with (workSpecId, systemId) (" + vVpVRy + ", " + i10 + ")");
        alarmManager.cancel(service);
    }

    public static void eLbhX59K(Context context, WorkDatabase workDatabase, VVpVRy vVpVRy, long j10) {
        JQAVH jqavhRtsRj = workDatabase.rtsRj();
        HicDZW hicDZWELbhX59K = jqavhRtsRj.eLbhX59K(vVpVRy);
        if (hicDZWELbhX59K != null) {
            aXYSYCVY(context, vVpVRy, hicDZWELbhX59K.eLbhX59K);
            zDWsfFRp(context, vVpVRy, hicDZWELbhX59K.eLbhX59K, j10);
        } else {
            int iELbhX59K = new U080F(workDatabase).eLbhX59K();
            jqavhRtsRj.zDWsfFRp(Bv3FS.eszJ2B0a(vVpVRy, iELbhX59K));
            zDWsfFRp(context, vVpVRy, iELbhX59K, j10);
        }
    }

    public static void eszJ2B0a(Context context, WorkDatabase workDatabase, VVpVRy vVpVRy) {
        JQAVH jqavhRtsRj = workDatabase.rtsRj();
        HicDZW hicDZWELbhX59K = jqavhRtsRj.eLbhX59K(vVpVRy);
        if (hicDZWELbhX59K != null) {
            aXYSYCVY(context, vVpVRy, hicDZWELbhX59K.eLbhX59K);
            H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Removing SystemIdInfo for workSpecId (" + vVpVRy + ")");
            jqavhRtsRj.eszJ2B0a(vVpVRy);
        }
    }

    public static void zDWsfFRp(Context context, VVpVRy vVpVRy, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, androidx.work.impl.background.systemalarm.MY3jR.eLbhX59K(context, vVpVRy), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
