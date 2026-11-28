package bcbyb2;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S42ndFj extends GJMKnq {
    public XR9Xco ivfTYNl;
    public Integer osx7Pl0E;
    public final AlarmManager zDWsfFRp;

    public S42ndFj(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
        this.zDWsfFRp = (AlarmManager) zza().getSystemService("alarm");
    }

    private final void nyeBEo() {
        JobScheduler jobScheduler = (JobScheduler) zza().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(eImdmIyv());
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        AlarmManager alarmManager = this.zDWsfFRp;
        if (alarmManager != null) {
            alarmManager.cancel(mK94T());
        }
        nyeBEo();
        return false;
    }

    public final void c1pvtY() {
        rtsRj();
        dUI84().ceTXybVl().eszJ2B0a("Unscheduling upload");
        AlarmManager alarmManager = this.zDWsfFRp;
        if (alarmManager != null) {
            alarmManager.cancel(mK94T());
        }
        eTQUrp().eszJ2B0a();
        nyeBEo();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final int eImdmIyv() {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = Integer.valueOf(("measurement" + zza().getPackageName()).hashCode());
        }
        return this.osx7Pl0E.intValue();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final XR9Xco eTQUrp() {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new Q578wLb(this, this.aXYSYCVY.pGHyP());
        }
        return this.ivfTYNl;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ EAJDrZif jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final PendingIntent mK94T() {
        Context contextZza = zza();
        return com.google.android.gms.internal.measurement.HUwff.eszJ2B0a(contextZza, 0, new Intent().setClassName(contextZza, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.HUwff.eszJ2B0a);
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BUkEd mTWLV() {
        return super.mTWLV();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BCEZ1ax rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final void sMxPLer(long j10) {
        rtsRj();
        Context contextZza = zza();
        if (!UmEcNy.oqgjooY(contextZza)) {
            dUI84().jdF33N().eszJ2B0a("Receiver not registered/enabled");
        }
        if (!UmEcNy.htsFy(contextZza, false)) {
            dUI84().jdF33N().eszJ2B0a("Service not registered/enabled");
        }
        c1pvtY();
        dUI84().ceTXybVl().aXYSYCVY("Scheduling upload, millis", Long.valueOf(j10));
        zzb().eszJ2B0a();
        if (j10 < Math.max(0L, ((Long) Qq2TyU2J.mK94T.eszJ2B0a(null)).longValue()) && !eTQUrp().ivfTYNl()) {
            eTQUrp().aXYSYCVY(j10);
        }
        Context contextZza2 = zza();
        ComponentName componentName = new ComponentName(contextZza2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iEImdmIyv = eImdmIyv();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.CpUzy.eLbhX59K(contextZza2, new JobInfo.Builder(iEImdmIyv, componentName).setMinimumLatency(j10).setOverrideDeadline(j10 << 1).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ A7mylo uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ ZM7caB uYRSwDm() {
        return super.uYRSwDm();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ Bv3FS yxejkub() {
        return super.yxejkub();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
