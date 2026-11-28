package net.one97.paytm.homepage.utils;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import net.one97.paytm.homepage.helper.H8UuVVi;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class MY3jR {
    public static MY3jR zDWsfFRp;
    public H8UuVVi aXYSYCVY;
    public boolean eLbhX59K = false;
    public HomeResponse eszJ2B0a;

    public static MY3jR eLbhX59K() {
        if (zDWsfFRp == null) {
            zDWsfFRp = new MY3jR();
        }
        return zDWsfFRp;
    }

    public HomeResponse aXYSYCVY() {
        if (this.eszJ2B0a != null) {
            this.eszJ2B0a.getDataSource();
            this.eszJ2B0a.setDataSource(Lx1jI.ivfTYNl.q1ORKN());
        }
        return this.eszJ2B0a;
    }

    public synchronized void dUI84(boolean z10) {
        this.eLbhX59K = z10;
    }

    public void eszJ2B0a() {
        this.eszJ2B0a = null;
    }

    public synchronized boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public synchronized void oZ7qYn(H8UuVVi h8UuVVi, boolean z10) {
        Lx1jI.q1ORKN("setSFPrewarmedResponseAvailableListener called", true);
        Lx1jI.q1ORKN("setSFPrewarmedResponseAvailableListener sharedSavedResponseIfNotNull " + z10, true);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setSFPrewarmedResponseAvailableListener sfPrewarmedResponseAvailableListener");
        sb2.append(h8UuVVi != null);
        Lx1jI.q1ORKN(sb2.toString(), true);
        Lx1jI.q1ORKN("setSFPrewarmedResponseAvailableListener isPreWarmingInProgress" + ivfTYNl(), true);
        this.aXYSYCVY = h8UuVVi;
        if (z10 && !ivfTYNl() && h8UuVVi != null) {
            h8UuVVi.eszJ2B0a(this.eszJ2B0a);
        }
    }

    public synchronized void osx7Pl0E(HomeResponse homeResponse) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(YXAkFhvmrjl.BaMMDDUmJbYjo);
            sb2.append(homeResponse == null);
            Lx1jI.q1ORKN(sb2.toString(), false);
            this.eszJ2B0a = homeResponse;
            if (this.aXYSYCVY != null) {
                if (homeResponse != null) {
                    homeResponse.setDataSource(Lx1jI.ivfTYNl.q1ORKN());
                }
                this.aXYSYCVY.eszJ2B0a(homeResponse);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean zDWsfFRp() {
        HomeResponse homeResponse = this.eszJ2B0a;
        return (homeResponse == null || an89d.W7Cnq5.eszJ2B0a(homeResponse.getPage())) ? false : true;
    }
}
