package vtiwnr1;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final xxi6q.RFQ3AA8 aXYSYCVY;
    public final xxi6q.AAnYcst eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public final PendingIntent ivfTYNl;
    public final ComponentName zDWsfFRp;

    public Lx1jI(xxi6q.RFQ3AA8 rfq3aa8, xxi6q.AAnYcst aAnYcst, ComponentName componentName, PendingIntent pendingIntent) {
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = componentName;
        this.ivfTYNl = pendingIntent;
    }

    public final Bundle aXYSYCVY(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        eszJ2B0a(bundle2);
        return bundle2;
    }

    public boolean dUI84(Uri uri, int i10, Bundle bundle) {
        try {
            return this.aXYSYCVY.elpzZmY(this.eLbhX59K, uri, i10, aXYSYCVY(bundle));
        } catch (RemoteException unused) {
            return false;
        }
    }

    public IBinder eLbhX59K() {
        return this.eLbhX59K.asBinder();
    }

    public final void eszJ2B0a(Bundle bundle) {
        PendingIntent pendingIntent = this.ivfTYNl;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    public PendingIntent ivfTYNl() {
        return this.ivfTYNl;
    }

    public boolean oZ7qYn(int i10, Uri uri, Bundle bundle) {
        if (i10 >= 1 && i10 <= 2) {
            try {
                return this.aXYSYCVY.g6RGH0(this.eLbhX59K, i10, uri, aXYSYCVY(bundle));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    public boolean osx7Pl0E(Uri uri, Bundle bundle, List list) {
        try {
            return this.aXYSYCVY.hykDcAq(this.eLbhX59K, uri, aXYSYCVY(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public ComponentName zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
