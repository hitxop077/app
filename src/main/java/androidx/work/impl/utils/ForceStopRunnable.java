package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.ZQB7k;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    public final ItX6BnZf gmzPK;
    public final Context njNibPNp;
    public final ZQB7k vo5p9AUA;
    public int zYD7SXW6 = 0;
    public static final String xINpNt2d = androidx.work.H8UuVVi.rjljd6i("ForceStopRunnable");
    public static final long fdmP9GD = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        public static final String eszJ2B0a = androidx.work.H8UuVVi.rjljd6i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            androidx.work.H8UuVVi.ivfTYNl().zPJpxWz(eszJ2B0a, tqdchUKWAvwgVj.kLtXedGbwuxPUn);
            ForceStopRunnable.dUI84(context);
        }
    }

    public ForceStopRunnable(Context context, ZQB7k zQB7k) {
        this.njNibPNp = context.getApplicationContext();
        this.vo5p9AUA = zQB7k;
        this.gmzPK = zQB7k.mK94T();
    }

    public static void dUI84(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentZDWsfFRp = zDWsfFRp(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + fdmP9GD;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentZDWsfFRp);
        }
    }

    public static Intent eLbhX59K(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    public static PendingIntent zDWsfFRp(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, eLbhX59K(context), i10);
    }

    public void aXYSYCVY() {
        boolean zEszJ2B0a = eszJ2B0a();
        if (oZ7qYn()) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Rescheduling Workers.");
            this.vo5p9AUA.z3luKc();
            this.vo5p9AUA.mK94T().osx7Pl0E(false);
        } else if (ivfTYNl()) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Application was force-stopped, rescheduling.");
            this.vo5p9AUA.z3luKc();
            this.gmzPK.ivfTYNl(this.vo5p9AUA.sMxPLer().eszJ2B0a().currentTimeMillis());
        } else if (zEszJ2B0a) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Found unfinished work, scheduling it.");
            androidx.work.impl.LksRT6.osx7Pl0E(this.vo5p9AUA.sMxPLer(), this.vo5p9AUA.jdF33N(), this.vo5p9AUA.nyeBEo());
        }
    }

    public boolean eszJ2B0a() {
        boolean zRjljd6i = m3u9lm.VVpVRy.rjljd6i(this.njNibPNp, this.vo5p9AUA.jdF33N());
        WorkDatabase workDatabaseJdF33N = this.vo5p9AUA.jdF33N();
        weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabaseJdF33N.bsO5Vo();
        weea2.NUIvmoc nUIvmocN84TFkA9 = workDatabaseJdF33N.n84TFkA9();
        workDatabaseJdF33N.beginTransaction();
        try {
            List<weea2.JmXmcSi> listJdF33N = jg4Z0Io9BsO5Vo.jdF33N();
            boolean z10 = (listJdF33N == null || listJdF33N.isEmpty()) ? false : true;
            if (z10) {
                for (weea2.JmXmcSi jmXmcSi : listJdF33N) {
                    jg4Z0Io9BsO5Vo.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED, jmXmcSi.eszJ2B0a);
                    jg4Z0Io9BsO5Vo.eLbhX59K(jmXmcSi.eszJ2B0a, -512);
                    jg4Z0Io9BsO5Vo.eImdmIyv(jmXmcSi.eszJ2B0a, -1L);
                }
            }
            nUIvmocN84TFkA9.eszJ2B0a();
            workDatabaseJdF33N.setTransactionSuccessful();
            workDatabaseJdF33N.endTransaction();
            return z10 || zRjljd6i;
        } catch (Throwable th2) {
            workDatabaseJdF33N.endTransaction();
            throw th2;
        }
    }

    public boolean ivfTYNl() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentZDWsfFRp = zDWsfFRp(this.njNibPNp, i10 >= 31 ? 570425344 : 536870912);
            if (i10 >= 30) {
                if (pendingIntentZDWsfFRp != null) {
                    pendingIntentZDWsfFRp.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.njNibPNp.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jEszJ2B0a = this.gmzPK.eszJ2B0a();
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfoEszJ2B0a = JQAVH.eszJ2B0a(historicalProcessExitReasons.get(i11));
                        if (applicationExitInfoEszJ2B0a.getReason() == 10 && applicationExitInfoEszJ2B0a.getTimestamp() >= jEszJ2B0a) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentZDWsfFRp == null) {
                dUI84(this.njNibPNp);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            androidx.work.H8UuVVi.ivfTYNl().q1ORKN(xINpNt2d, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            androidx.work.H8UuVVi.ivfTYNl().q1ORKN(xINpNt2d, "Ignoring exception", e);
            return true;
        }
    }

    public boolean oZ7qYn() {
        return this.vo5p9AUA.mK94T().aXYSYCVY();
    }

    public boolean osx7Pl0E() {
        androidx.work.RFQ3AA8 rfq3aa8SMxPLer = this.vo5p9AUA.sMxPLer();
        if (TextUtils.isEmpty(rfq3aa8SMxPLer.eLbhX59K())) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "The default process name was not specified.");
            return true;
        }
        boolean zAXYSYCVY = GMtmhHQ.aXYSYCVY(this.njNibPNp, rfq3aa8SMxPLer);
        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Is default app process = " + zAXYSYCVY);
        return zAXYSYCVY;
    }

    public void rjljd6i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (!osx7Pl0E()) {
                this.vo5p9AUA.fk0tr();
                return;
            }
            while (true) {
                try {
                    androidx.work.impl.RNKsLmd.zDWsfFRp(this.njNibPNp);
                    androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Performing cleanup operations.");
                    try {
                        aXYSYCVY();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                        i10 = this.zYD7SXW6 + 1;
                        this.zYD7SXW6 = i10;
                        if (i10 >= 3) {
                            String str = p4g65ppv.Gyx10a.eszJ2B0a(this.njNibPNp) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            androidx.work.H8UuVVi h8UuVViIvfTYNl = androidx.work.H8UuVVi.ivfTYNl();
                            String str2 = xINpNt2d;
                            h8UuVViIvfTYNl.zDWsfFRp(str2, str, e10);
                            IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                            wodoxfe.MY3jR mY3jRIvfTYNl = this.vo5p9AUA.sMxPLer().ivfTYNl();
                            if (mY3jRIvfTYNl == null) {
                                throw illegalStateException;
                            }
                            androidx.work.H8UuVVi.ivfTYNl().aXYSYCVY(str2, "Routing exception to the specified exception handler", illegalStateException);
                            mY3jRIvfTYNl.accept(illegalStateException);
                            break;
                        }
                        androidx.work.H8UuVVi.ivfTYNl().aXYSYCVY(xINpNt2d, "Retrying after " + (((long) i10) * 300), e10);
                        rjljd6i(((long) this.zYD7SXW6) * 300);
                    }
                    androidx.work.H8UuVVi.ivfTYNl().aXYSYCVY(xINpNt2d, "Retrying after " + (((long) i10) * 300), e10);
                    rjljd6i(((long) this.zYD7SXW6) * 300);
                } catch (SQLiteException e11) {
                    androidx.work.H8UuVVi.ivfTYNl().eLbhX59K(xINpNt2d, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    wodoxfe.MY3jR mY3jRIvfTYNl2 = this.vo5p9AUA.sMxPLer().ivfTYNl();
                    if (mY3jRIvfTYNl2 == null) {
                        throw illegalStateException2;
                    }
                    mY3jRIvfTYNl2.accept(illegalStateException2);
                }
            }
            this.vo5p9AUA.fk0tr();
        } catch (Throwable th2) {
            this.vo5p9AUA.fk0tr();
            throw th2;
        }
    }
}
