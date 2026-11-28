package ap6shhu;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class H8UuVVi {
    public final a4dh7ol.HicDZW aXYSYCVY = new a4dh7ol.HicDZW();
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final Bundle zDWsfFRp;

    public H8UuVVi(int i10, int i11, Bundle bundle) {
        this.eszJ2B0a = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = bundle;
    }

    public abstract boolean aXYSYCVY();

    public final void eLbhX59K(LksRT6 lksRT6) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            lksRT6.toString();
        }
        this.aXYSYCVY.aXYSYCVY(lksRT6);
    }

    public abstract void eszJ2B0a(Bundle bundle);

    public final String toString() {
        return "Request { what=" + this.eLbhX59K + " id=" + this.eszJ2B0a + " oneWay=" + aXYSYCVY() + "}";
    }

    public final void zDWsfFRp(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            String.valueOf(obj);
        }
        this.aXYSYCVY.eLbhX59K(obj);
    }
}
