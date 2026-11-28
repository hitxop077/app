package net.one97.paytm.phoenix;

import android.os.SystemClock;
import androidx.lifecycle.RkdvoZ;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements androidx.lifecycle.N1vNRFSd, Ji.MY3jR.InterfaceC0095MY3jR {
    public int fdmP9GD;
    public long gmzPK;
    public final Yi.O5Z56VT6.MY3jR njNibPNp;
    public long vo5p9AUA;
    public final HashSet vskcqLTQ;
    public long xINpNt2d;
    public double zYD7SXW6;

    public N1vNRFSd(Yi.O5Z56VT6.MY3jR phoenixContainerData) {
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        this.njNibPNp = phoenixContainerData;
        this.fdmP9GD = 1800;
        this.vskcqLTQ = new HashSet();
    }

    public final void aXYSYCVY(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.vskcqLTQ.add(url);
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void baCZg(int i10, boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.eLbhX59K(this, i10, z10);
    }

    public final void dUI84(net.one97.paytm.phoenix.analytics.W7Cnq5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixAnalyticsManager", "sendEvent appType merchant " + this.njNibPNp.gA0EO());
        if (this.njNibPNp.k1RnCK1W()) {
            net.one97.paytm.phoenix.analytics.JQAVH.eszJ2B0a.dUI84(data);
        }
    }

    public final void eLbhX59K(String str) {
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, str, this.njNibPNp.wtGiK9b(), this.njNibPNp.nyeBEo(), this.njNibPNp.fk0tr(), this.njNibPNp.kOOHmYh(), null, this.njNibPNp.aNB31q(), 32, null);
        mapUTIfLNK0.put("customMessage1", this.njNibPNp.eImdmIyv());
        eszJ2B0a(mapUTIfLNK0);
        O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void egwiL(boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.eszJ2B0a(this, z10);
    }

    public final void eszJ2B0a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider != null) {
            if (phoenixAppUtilityProvider.isUserSignedIn(PhoenixManager.getContext())) {
            }
        }
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void mVdmkF(boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.aXYSYCVY(this, z10);
    }

    public final void oZ7qYn() {
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5ELbhX59K = new net.one97.paytm.phoenix.analytics.W7Cnq5("HTML Picker", net.one97.paytm.phoenix.analytics.GU39Hcg.eLbhX59K() + " - HTML Picker", this.njNibPNp.aNB31q()).eLbhX59K(this.njNibPNp.fk0tr());
        String strKOOHmYh = this.njNibPNp.kOOHmYh();
        if (strKOOHmYh != null) {
            w7Cnq5ELbhX59K.q1ORKN(strKOOHmYh);
        }
        String strSgXstV = this.njNibPNp.sgXstV();
        if (strSgXstV != null) {
            w7Cnq5ELbhX59K.uTIfLNK0(strSgXstV);
        }
        dUI84(w7Cnq5ELbhX59K);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onCreate(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onCreate(owner);
        this.vo5p9AUA = SystemClock.elapsedRealtime();
        eLbhX59K("App Opened");
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onResume(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.gmzPK = jElapsedRealtime;
        long j10 = this.xINpNt2d;
        if (j10 <= 0 || jElapsedRealtime - j10 <= this.fdmP9GD * 1000) {
            if (j10 > 0) {
                this.vo5p9AUA = SystemClock.elapsedRealtime();
            }
        } else {
            rjljd6i("Paytm App Minimised");
            this.vo5p9AUA = SystemClock.elapsedRealtime();
            this.zYD7SXW6 = 0.0d;
        }
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onStop(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStop(owner);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.xINpNt2d = jElapsedRealtime;
        this.zYD7SXW6 += (jElapsedRealtime - this.vo5p9AUA) * 0.001d;
    }

    public final void osx7Pl0E(String outcome, String durationElapsed) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(durationElapsed, "durationElapsed");
        YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[hawkeye] pushSwitchMobileNetworkHawkeye legacy process-bind outcome=" + outcome + " responseTimeMs=" + durationElapsed + " app=" + this.njNibPNp.fk0tr());
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "cellular switch", this.njNibPNp.wtGiK9b(), this.njNibPNp.nyeBEo(), this.njNibPNp.fk0tr(), this.njNibPNp.kOOHmYh(), null, this.njNibPNp.aNB31q(), 32, null);
        mapUTIfLNK0.put("customMessage", "switch triggered - paytmSwitchMobileNetwork");
        mapUTIfLNK0.put("customMessage1", outcome);
        mapUTIfLNK0.put("responseTime", durationElapsed);
        O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void rGuJugJ(boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.zDWsfFRp(this, z10);
    }

    public final void rjljd6i(String str) {
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5MTWLV = new net.one97.paytm.phoenix.analytics.W7Cnq5("SessionTimeTracker", this.njNibPNp.fk0tr(), this.njNibPNp.aNB31q()).eLbhX59K(this.njNibPNp.wtGiK9b()).osx7Pl0E(this.njNibPNp.eTQUrp()).dUI84(this.njNibPNp.jdF33N()).oZ7qYn(String.valueOf(this.njNibPNp.nZaGFW())).rjljd6i(String.valueOf(this.njNibPNp.kOOHmYh())).zPJpxWz(str).eTQUrp(String.valueOf(Math.round(this.zYD7SXW6))).eszJ2B0a("SessionTimeTracker").mTWLV("SessionTimeTracker");
        if (this.njNibPNp.iQPti() != null) {
            w7Cnq5MTWLV.uYRSwDm(String.valueOf(this.njNibPNp.iQPti()));
        }
        dUI84(w7Cnq5MTWLV);
    }

    public final void zDWsfFRp(QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        net.one97.paytm.phoenix.util.RFQ3AA8.eszJ2B0a.eszJ2B0a(this.vskcqLTQ, PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Error BS", this.njNibPNp.wtGiK9b(), this.njNibPNp.nyeBEo(), this.njNibPNp.fk0tr(), this.njNibPNp.kOOHmYh(), null, this.njNibPNp.aNB31q(), 32, null), scope);
    }
}
