package net.one97.paytm.pps;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements IMpOqqn {
    public final CJRJarvisApplication eszJ2B0a;

    public LNd998w(CJRJarvisApplication app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.eszJ2B0a = app2;
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public int aXYSYCVY() {
        return this.eszJ2B0a.pchannelId();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public String dUI84() {
        return this.eszJ2B0a.channelLicenseKey();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public int eLbhX59K() {
        return this.eszJ2B0a.channelId();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public int eszJ2B0a() {
        return this.eszJ2B0a.clientId();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public String ivfTYNl() {
        return this.eszJ2B0a.appName();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public String oZ7qYn() {
        return this.eszJ2B0a.password();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public String osx7Pl0E() {
        return this.eszJ2B0a.pchannelLicenseKey();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public String rjljd6i() {
        return this.eszJ2B0a.appPackageName();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public String zDWsfFRp() {
        return this.eszJ2B0a.ppassword();
    }

    @Override // net.one97.paytm.pps.IMpOqqn
    public int zPJpxWz() {
        return this.eszJ2B0a.pclientId();
    }
}
