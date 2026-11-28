package bcbyb2;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.DGVjZrdA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RVm1H implements Runnable {
    public final /* synthetic */ TL9Sj gmzPK;
    public final /* synthetic */ com.google.android.gms.internal.measurement.B7egvu njNibPNp;
    public final /* synthetic */ ServiceConnection vo5p9AUA;

    public RVm1H(TL9Sj tL9Sj, com.google.android.gms.internal.measurement.B7egvu b7egvu, ServiceConnection serviceConnection) {
        this.njNibPNp = b7egvu;
        this.vo5p9AUA = serviceConnection;
        this.gmzPK = tL9Sj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TL9Sj tL9Sj = this.gmzPK;
        Qx6rZux1 qx6rZux1 = tL9Sj.vo5p9AUA;
        String str = tL9Sj.njNibPNp;
        com.google.android.gms.internal.measurement.B7egvu b7egvu = this.njNibPNp;
        ServiceConnection serviceConnection = this.vo5p9AUA;
        Bundle bundleEszJ2B0a = qx6rZux1.eszJ2B0a(str, b7egvu);
        qx6rZux1.eszJ2B0a.qLLw0g().q1ORKN();
        qx6rZux1.eszJ2B0a.aNB31q();
        if (bundleEszJ2B0a != null) {
            long j10 = bundleEszJ2B0a.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j10 == 0) {
                qx6rZux1.eszJ2B0a.dUI84().d3penA().eszJ2B0a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleEszJ2B0a.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    qx6rZux1.eszJ2B0a.dUI84().gA0EO().eszJ2B0a("No referrer defined in Install Referrer response");
                } else {
                    qx6rZux1.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("InstallReferrer API result", string);
                    boolean z10 = DGVjZrdA.eszJ2B0a() && qx6rZux1.eszJ2B0a.c1pvtY().jAM6dcNA(Qq2TyU2J.elpzZmY);
                    Bundle bundleETQUrp = qx6rZux1.eszJ2B0a.d3penA().eTQUrp(Uri.parse("?" + string), z10);
                    if (bundleETQUrp == null) {
                        qx6rZux1.eszJ2B0a.dUI84().gA0EO().eszJ2B0a("No campaign params defined in Install Referrer result");
                    } else {
                        if (!z10) {
                            String string2 = bundleETQUrp.getString("medium");
                            if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !p497q7.SFMiYa.SEARCH_URL_KEYWORD_ORGANIC.equalsIgnoreCase(string2)) {
                                long j11 = bundleEszJ2B0a.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                                if (j11 == 0) {
                                    qx6rZux1.eszJ2B0a.dUI84().gA0EO().eszJ2B0a("Install Referrer is missing click timestamp for ad campaign");
                                } else {
                                    bundleETQUrp.putLong("click_timestamp", j11);
                                }
                            }
                        } else if (bundleETQUrp.containsKey(p497q7.SFMiYa.GCLID) || bundleETQUrp.containsKey("gbraid")) {
                            long j12 = bundleEszJ2B0a.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                            if (j12 > 0) {
                                bundleETQUrp.putLong("click_timestamp", j12);
                            }
                        }
                        if (j10 == qx6rZux1.eszJ2B0a.jdF33N().oZ7qYn.eszJ2B0a()) {
                            qx6rZux1.eszJ2B0a.dUI84().ceTXybVl().eszJ2B0a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (qx6rZux1.eszJ2B0a.uYRSwDm()) {
                            qx6rZux1.eszJ2B0a.jdF33N().oZ7qYn.aXYSYCVY(j10);
                            qx6rZux1.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleETQUrp.putString("_cis", "referrer API v2");
                            qx6rZux1.eszJ2B0a.fk0tr().zlPyDfl("auto", "_cmp", bundleETQUrp, str);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            e6fh2.AAnYcst.aXYSYCVY().eLbhX59K(qx6rZux1.eszJ2B0a.zza(), serviceConnection);
        }
    }
}
