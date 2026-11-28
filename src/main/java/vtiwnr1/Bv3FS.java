package vtiwnr1;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS {
    public final PendingIntent aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final xxi6q.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RFQ3AA8 {
        public MY3jR() {
        }

        @Override // vtiwnr1.RFQ3AA8
        public void extraCallback(String str, Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.iQJlO(str, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public Bundle extraCallbackWithResult(String str, Bundle bundle) {
            try {
                return Bv3FS.this.eszJ2B0a.f4bPf(str, bundle);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onActivityLayout(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.eImdmIyv(i10, i11, i12, i13, i14, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onActivityResized(int i10, int i11, Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.zgyCN88q(i10, i11, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onMessageChannelReady(Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.kYt7w(bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onMinimized(Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.xaBTL6e(bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onNavigationEvent(int i10, Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.oG3PNj(i10, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onPostMessage(String str, Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.gUh8W(str, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onRelationshipValidationResult(int i10, Uri uri, boolean z10, Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.eeGvX4e(i10, uri, z10, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onUnminimized(Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.lAA5v0F(bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // vtiwnr1.RFQ3AA8
        public void onWarmupCompleted(Bundle bundle) {
            try {
                Bv3FS.this.eszJ2B0a.yRR2N(bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    public Bv3FS(xxi6q.AAnYcst aAnYcst, PendingIntent pendingIntent) {
        if (aAnYcst == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = pendingIntent;
        this.eLbhX59K = aAnYcst == null ? null : new MY3jR();
    }

    public final IBinder aXYSYCVY() {
        xxi6q.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            return aAnYcst.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    public PendingIntent eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        PendingIntent pendingIntentELbhX59K = bv3FS.eLbhX59K();
        PendingIntent pendingIntent = this.aXYSYCVY;
        if ((pendingIntent == null) != (pendingIntentELbhX59K == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentELbhX59K) : aXYSYCVY().equals(bv3FS.aXYSYCVY());
    }

    public IBinder eszJ2B0a() {
        xxi6q.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst == null) {
            return null;
        }
        return aAnYcst.asBinder();
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.aXYSYCVY;
        return pendingIntent != null ? pendingIntent.hashCode() : aXYSYCVY().hashCode();
    }
}
