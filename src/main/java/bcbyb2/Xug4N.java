package bcbyb2;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xug4N {
    public final /* synthetic */ IeaDhWyT eszJ2B0a;

    public Xug4N(IeaDhWyT ieaDhWyT) {
        this.eszJ2B0a = ieaDhWyT;
    }

    public final void aXYSYCVY(long j10, boolean z10) {
        this.eszJ2B0a.q1ORKN();
        this.eszJ2B0a.gA0EO();
        if (this.eszJ2B0a.osx7Pl0E().c1pvtY(j10)) {
            this.eszJ2B0a.osx7Pl0E().uYRSwDm.eszJ2B0a(true);
            this.eszJ2B0a.uYRSwDm().z3luKc();
        }
        this.eszJ2B0a.osx7Pl0E().jAM6dcNA.aXYSYCVY(j10);
        if (this.eszJ2B0a.osx7Pl0E().uYRSwDm.aXYSYCVY()) {
            eLbhX59K(j10, z10);
        }
    }

    public final void eLbhX59K(long j10, boolean z10) {
        this.eszJ2B0a.q1ORKN();
        if (this.eszJ2B0a.eszJ2B0a.uYRSwDm()) {
            this.eszJ2B0a.osx7Pl0E().jAM6dcNA.aXYSYCVY(j10);
            this.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("Session started, time", Long.valueOf(this.eszJ2B0a.zzb().eszJ2B0a()));
            long j11 = j10 / 1000;
            this.eszJ2B0a.mTWLV().gbFHS2("auto", "_sid", Long.valueOf(j11), j10);
            this.eszJ2B0a.osx7Pl0E().rtsRj.aXYSYCVY(j11);
            this.eszJ2B0a.osx7Pl0E().uYRSwDm.eszJ2B0a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j11);
            this.eszJ2B0a.mTWLV().htsFy("auto", "_s", j10, bundle);
            String strEszJ2B0a = this.eszJ2B0a.osx7Pl0E().c1pvtY.eszJ2B0a();
            if (TextUtils.isEmpty(strEszJ2B0a)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strEszJ2B0a);
            this.eszJ2B0a.mTWLV().htsFy("auto", "_ssr", j10, bundle2);
        }
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.q1ORKN();
        if (this.eszJ2B0a.osx7Pl0E().c1pvtY(this.eszJ2B0a.zzb().currentTimeMillis())) {
            this.eszJ2B0a.osx7Pl0E().uYRSwDm.eszJ2B0a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.eszJ2B0a.dUI84().ceTXybVl().eszJ2B0a("Detected application was in foreground");
                eLbhX59K(this.eszJ2B0a.zzb().currentTimeMillis(), false);
            }
        }
    }
}
