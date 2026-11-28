package p383me;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.LocationRequest;
import g2e9ul.N1vNRFSd;
import g2e9ul.XbU7b;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.app.CJRJarvisApplication;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR {
    public static final long dUI84 = TimeUnit.MINUTES.toMillis(10);
    public static volatile MY3jR osx7Pl0E;
    public N1vNRFSd aXYSYCVY;
    public LocationRequest eLbhX59K;
    public com.google.android.gms.common.api.N1vNRFSd eszJ2B0a;
    public com.google.android.gms.common.api.N1vNRFSd.AAnYcst zDWsfFRp = new C1565MY3jR();
    public com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 ivfTYNl = new AAnYcst();

    /* JADX INFO: renamed from: me.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1565MY3jR implements com.google.android.gms.common.api.N1vNRFSd.AAnYcst {
        public C1565MY3jR() {
        }

        @Override // jcwfs78.N1vNRFSd
        public void onConnected(Bundle bundle) {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.oZ7qYn(mY3jR.aXYSYCVY);
        }

        @Override // jcwfs78.N1vNRFSd
        public void onConnectionSuspended(int i10) {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.oZ7qYn(mY3jR.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RFQ3AA8 implements N1vNRFSd {
        public final /* synthetic */ N1vNRFSd njNibPNp;

        public RFQ3AA8(N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        @Override // g2e9ul.N1vNRFSd
        public void onLocationChanged(Location location) {
            if (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) {
                return;
            }
            this.njNibPNp.onLocationChanged(location);
            MY3jR.this.rjljd6i(location);
            MY3jR.this.zPJpxWz();
        }
    }

    public static MY3jR zDWsfFRp() {
        if (osx7Pl0E == null) {
            synchronized (MY3jR.class.getName()) {
                try {
                    if (osx7Pl0E == null) {
                        osx7Pl0E = new MY3jR();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return osx7Pl0E;
    }

    public final boolean dUI84() {
        com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        return n1vNRFSd != null && n1vNRFSd.q1ORKN();
    }

    public final LocationRequest eLbhX59K() {
        if (this.eLbhX59K == null) {
            LocationRequest locationRequest = new LocationRequest();
            this.eLbhX59K = locationRequest;
            long j10 = dUI84;
            locationRequest.mam7B(j10);
            this.eLbhX59K.c8t6q(j10);
            this.eLbhX59K.rJf1uA1G(102);
        }
        return this.eLbhX59K;
    }

    public void ivfTYNl() {
        osx7Pl0E();
        eLbhX59K();
    }

    public void oZ7qYn(N1vNRFSd n1vNRFSd) {
        if (p383me.AAnYcst.eszJ2B0a()) {
            if (n1vNRFSd == null) {
                zPJpxWz();
                return;
            }
            this.aXYSYCVY = n1vNRFSd;
            try {
                if (this.eszJ2B0a == null) {
                    osx7Pl0E();
                }
                if (dUI84()) {
                    if (p383me.AAnYcst.eszJ2B0a()) {
                        XbU7b.aXYSYCVY.aXYSYCVY(this.eszJ2B0a, eLbhX59K(), new RFQ3AA8(n1vNRFSd));
                        return;
                    }
                    return;
                }
                com.google.android.gms.common.api.N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
                if (n1vNRFSd2 == null || n1vNRFSd2.uTIfLNK0()) {
                    return;
                }
                this.eszJ2B0a.zDWsfFRp();
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public final void osx7Pl0E() {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        if (LNd998w.htsFy(appContext) && LNd998w.kOOHmYh(appContext)) {
            try {
                this.eszJ2B0a = new com.google.android.gms.common.api.N1vNRFSd.MY3jR(appContext).aXYSYCVY(this.zDWsfFRp).eLbhX59K(this.ivfTYNl).eszJ2B0a(XbU7b.eszJ2B0a).zDWsfFRp();
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public void qLLw0g() {
        try {
            com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            if (n1vNRFSd != null) {
                n1vNRFSd.rtsRj(this.ivfTYNl);
                com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst = this.zDWsfFRp;
                if (aAnYcst != null) {
                    this.eszJ2B0a.jAM6dcNA(aAnYcst);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void rjljd6i(Location location) {
        Intent intent = new Intent(SFMiYa.DEVICE_LOCATION_UPDATED);
        intent.putExtra("latitude", location.getLatitude());
        intent.putExtra("longitude", location.getLongitude());
        aedbszp.MY3jR.aXYSYCVY(CJRJarvisApplication.getAppContext()).zDWsfFRp(intent);
    }

    public void zPJpxWz() {
        com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        if (n1vNRFSd == null || !n1vNRFSd.q1ORKN()) {
            return;
        }
        try {
            XbU7b.aXYSYCVY.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY);
            this.eszJ2B0a.ivfTYNl();
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // jcwfs78.SFMiYa
        public void onConnectionFailed(ConnectionResult connectionResult) {
        }
    }
}
