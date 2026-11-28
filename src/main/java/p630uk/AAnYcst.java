package p630uk;

import Gj.MY3jR;
import Ij.UpiAvailabilityRespDetails;
import Ij.UpiMultiPspAvailabilityModel;
import Zj.GU39Hcg;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst implements MY3jR {
    public static AAnYcst dUI84;
    public final MY3jR aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final List zDWsfFRp = Collections.synchronizedList(new ArrayList());
    public final AtomicBoolean ivfTYNl = new AtomicBoolean();
    public final boolean osx7Pl0E = false;

    public AAnYcst(MY3jR mY3jR, MY3jR mY3jR2, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
        this.eLbhX59K = w7Cnq5;
    }

    public static AAnYcst q1ORKN(MY3jR mY3jR, MY3jR mY3jR2, W7Cnq5 w7Cnq5) {
        if (dUI84 == null) {
            dUI84 = new AAnYcst(mY3jR, mY3jR2, w7Cnq5);
        }
        return dUI84;
    }

    @Override // p630uk.MY3jR
    public boolean aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // p630uk.MY3jR
    public void dUI84() {
        O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginRegistrationRepository:: togglePaytmAppVisibilityForIntent");
        this.eszJ2B0a.dUI84();
    }

    @Override // p630uk.MY3jR
    public void eLbhX59K(boolean z10) {
        this.eszJ2B0a.eLbhX59K(z10);
    }

    @Override // p630uk.MY3jR
    public void eszJ2B0a(String str) {
        this.aXYSYCVY.eszJ2B0a(str);
    }

    @Override // p630uk.MY3jR
    public String ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    @Override // p630uk.MY3jR
    public void oZ7qYn(String str, String str2, String str3, JQAVH jqavh, String str4) {
        this.aXYSYCVY.oZ7qYn(str, str2, str3, jqavh, str4);
    }

    @Override // p630uk.MY3jR
    public boolean osx7Pl0E() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    @Override // p630uk.MY3jR
    public void qLLw0g(MY3jR mY3jR) {
        this.aXYSYCVY.qLLw0g(mY3jR);
    }

    @Override // p630uk.MY3jR
    public boolean rjljd6i() {
        return this.eszJ2B0a.rjljd6i();
    }

    public boolean uTIfLNK0() {
        return true;
    }

    public void uYRSwDm(JQAVH jqavh, String str, String str2) {
        Context applicationContext = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E().getApplicationContext();
        boolean zRjljd6i = this.eszJ2B0a.rjljd6i();
        this.eszJ2B0a.zPJpxWz();
        boolean zOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
        boolean zAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.mTWLV().rtsRj();
        if (!zRjljd6i) {
            Vj.MY3jR.zDWsfFRp(null, null).uTIfLNK0(jqavh, str, str2);
            return;
        }
        UpiAvailabilityRespDetails upiAvailabilityRespDetails = new UpiAvailabilityRespDetails(false, false, false, false, new ArrayList(), new ArrayList(), false, Boolean.FALSE);
        upiAvailabilityRespDetails.setUpiUser(zRjljd6i);
        upiAvailabilityRespDetails.setBankAccountAdded(zOsx7Pl0E);
        upiAvailabilityRespDetails.setMPinSet(zAXYSYCVY);
        upiAvailabilityRespDetails.setLiteOnboardEligible(ujGBKKwRtsRj.zPJpxWz(applicationContext));
        upiAvailabilityRespDetails.setOnboardedPspName(ujGBKKwRtsRj.aXYSYCVY(applicationContext));
        upiAvailabilityRespDetails.setPrefferedPspList(ujGBKKwRtsRj.rjljd6i(applicationContext));
        upiAvailabilityRespDetails.setUpiCircleSecondaryUser(Boolean.valueOf(ujGBKKwRtsRj.ivfTYNl(applicationContext)));
        jqavh.eszJ2B0a(new UpiMultiPspAvailabilityModel(null, null, null, upiAvailabilityRespDetails));
    }

    @Override // p630uk.MY3jR
    public void zDWsfFRp(boolean z10) {
        this.eszJ2B0a.zDWsfFRp(z10);
    }

    @Override // p630uk.MY3jR
    public boolean zPJpxWz() {
        return this.eszJ2B0a.zPJpxWz();
    }
}
