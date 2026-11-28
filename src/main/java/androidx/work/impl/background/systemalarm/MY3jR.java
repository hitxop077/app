package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.H8UuVVi;
import androidx.work.impl.IMpOqqn;
import androidx.work.impl.RkdvoZ;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.XbU7b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import weea2.JmXmcSi;
import weea2.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR implements XbU7b {
    public static final String fdmP9GD = H8UuVVi.rjljd6i("CommandHandler");
    public final Context njNibPNp;
    public final IMpOqqn xINpNt2d;
    public final androidx.work.AAnYcst zYD7SXW6;
    public final Map vo5p9AUA = new HashMap();
    public final Object gmzPK = new Object();

    public MY3jR(Context context, androidx.work.AAnYcst aAnYcst, IMpOqqn iMpOqqn) {
        this.njNibPNp = context;
        this.zYD7SXW6 = aAnYcst;
        this.xINpNt2d = iMpOqqn;
    }

    public static Intent aXYSYCVY(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    public static Intent eLbhX59K(Context context, VVpVRy vVpVRy) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return rJCQt16(intent, vVpVRy);
    }

    public static Intent ivfTYNl(Context context, VVpVRy vVpVRy) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return rJCQt16(intent, vVpVRy);
    }

    public static VVpVRy mTWLV(Intent intent) {
        return new VVpVRy(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static Intent osx7Pl0E(Context context, VVpVRy vVpVRy) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return rJCQt16(intent, vVpVRy);
    }

    public static Intent rJCQt16(Intent intent, VVpVRy vVpVRy) {
        intent.putExtra("KEY_WORKSPEC_ID", vVpVRy.aXYSYCVY());
        intent.putExtra("KEY_WORKSPEC_GENERATION", vVpVRy.eszJ2B0a());
        return intent;
    }

    public static boolean uTIfLNK0(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    public static Intent zDWsfFRp(Context context, VVpVRy vVpVRy, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return rJCQt16(intent, vVpVRy);
    }

    public final void dUI84(Intent intent, int i10, LNd998w lNd998w) {
        H8UuVVi.ivfTYNl().eszJ2B0a(fdmP9GD, "Handling constraints changed " + intent);
        new AAnYcst(this.njNibPNp, this.zYD7SXW6, i10, lNd998w).eszJ2B0a();
    }

    @Override // androidx.work.impl.XbU7b
    public void eszJ2B0a(VVpVRy vVpVRy, boolean z10) {
        synchronized (this.gmzPK) {
            try {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.vo5p9AUA.remove(vVpVRy);
                this.xINpNt2d.zDWsfFRp(vVpVRy);
                if (rfq3aa8 != null) {
                    rfq3aa8.dUI84(z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oZ7qYn(Intent intent, int i10, LNd998w lNd998w) {
        synchronized (this.gmzPK) {
            try {
                VVpVRy vVpVRyMTWLV = mTWLV(intent);
                H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
                String str = fdmP9GD;
                h8UuVViIvfTYNl.eszJ2B0a(str, "Handing delay met for " + vVpVRyMTWLV);
                if (this.vo5p9AUA.containsKey(vVpVRyMTWLV)) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(str, "WorkSpec " + vVpVRyMTWLV + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.njNibPNp, i10, lNd998w, this.xINpNt2d.eLbhX59K(vVpVRyMTWLV));
                    this.vo5p9AUA.put(vVpVRyMTWLV, rfq3aa8);
                    rfq3aa8.osx7Pl0E();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q1ORKN(Intent intent, LNd998w lNd998w) {
        List<RkdvoZ> listRemove;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i10 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listRemove = new ArrayList(1);
            RkdvoZ rkdvoZZDWsfFRp = this.xINpNt2d.zDWsfFRp(new VVpVRy(string, i10));
            if (rkdvoZZDWsfFRp != null) {
                listRemove.add(rkdvoZZDWsfFRp);
            }
        } else {
            listRemove = this.xINpNt2d.remove(string);
        }
        for (RkdvoZ rkdvoZ : listRemove) {
            H8UuVVi.ivfTYNl().eszJ2B0a(fdmP9GD, "Handing stopWork work for " + string);
            lNd998w.rjljd6i().ivfTYNl(rkdvoZ);
            nedtf1r.MY3jR.eszJ2B0a(this.njNibPNp, lNd998w.dUI84().jdF33N(), rkdvoZ.eszJ2B0a());
            lNd998w.eszJ2B0a(rkdvoZ.eszJ2B0a(), false);
        }
    }

    public final void qLLw0g(Intent intent, int i10, LNd998w lNd998w) {
        VVpVRy vVpVRyMTWLV = mTWLV(intent);
        H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
        String str = fdmP9GD;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Handling schedule work for " + vVpVRyMTWLV);
        WorkDatabase workDatabaseJdF33N = lNd998w.dUI84().jdF33N();
        workDatabaseJdF33N.beginTransaction();
        try {
            JmXmcSi jmXmcSiSMxPLer = workDatabaseJdF33N.bsO5Vo().sMxPLer(vVpVRyMTWLV.aXYSYCVY());
            if (jmXmcSiSMxPLer == null) {
                H8UuVVi.ivfTYNl().qLLw0g(str, "Skipping scheduling " + vVpVRyMTWLV + " because it's no longer in the DB");
                return;
            }
            if (jmXmcSiSMxPLer.aXYSYCVY.isFinished()) {
                H8UuVVi.ivfTYNl().qLLw0g(str, "Skipping scheduling " + vVpVRyMTWLV + "because it is finished.");
                return;
            }
            long jELbhX59K = jmXmcSiSMxPLer.eLbhX59K();
            if (jmXmcSiSMxPLer.q1ORKN()) {
                H8UuVVi.ivfTYNl().eszJ2B0a(str, "Opportunistically setting an alarm for " + vVpVRyMTWLV + "at " + jELbhX59K);
                nedtf1r.MY3jR.eLbhX59K(this.njNibPNp, workDatabaseJdF33N, vVpVRyMTWLV, jELbhX59K);
                lNd998w.osx7Pl0E().eLbhX59K().execute(new LNd998w.AAnYcst(lNd998w, aXYSYCVY(this.njNibPNp), i10));
            } else {
                H8UuVVi.ivfTYNl().eszJ2B0a(str, "Setting up Alarms for " + vVpVRyMTWLV + "at " + jELbhX59K);
                nedtf1r.MY3jR.eLbhX59K(this.njNibPNp, workDatabaseJdF33N, vVpVRyMTWLV, jELbhX59K);
            }
            workDatabaseJdF33N.setTransactionSuccessful();
        } finally {
            workDatabaseJdF33N.endTransaction();
        }
    }

    public final void rjljd6i(Intent intent, int i10) {
        VVpVRy vVpVRyMTWLV = mTWLV(intent);
        boolean z10 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        H8UuVVi.ivfTYNl().eszJ2B0a(fdmP9GD, "Handling onExecutionCompleted " + intent + ", " + i10);
        eszJ2B0a(vVpVRyMTWLV, z10);
    }

    public boolean uYRSwDm() {
        boolean z10;
        synchronized (this.gmzPK) {
            z10 = !this.vo5p9AUA.isEmpty();
        }
        return z10;
    }

    public void yxejkub(Intent intent, int i10, LNd998w lNd998w) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            dUI84(intent, i10, lNd998w);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            zPJpxWz(intent, i10, lNd998w);
            return;
        }
        if (!uTIfLNK0(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            H8UuVVi.ivfTYNl().eLbhX59K(fdmP9GD, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            qLLw0g(intent, i10, lNd998w);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            oZ7qYn(intent, i10, lNd998w);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            q1ORKN(intent, lNd998w);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            rjljd6i(intent, i10);
            return;
        }
        H8UuVVi.ivfTYNl().qLLw0g(fdmP9GD, "Ignoring intent " + intent);
    }

    public final void zPJpxWz(Intent intent, int i10, LNd998w lNd998w) {
        H8UuVVi.ivfTYNl().eszJ2B0a(fdmP9GD, "Handling reschedule " + intent + ", " + i10);
        lNd998w.dUI84().z3luKc();
    }
}
