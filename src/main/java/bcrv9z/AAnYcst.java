package bcrv9z;

import android.app.PendingIntent;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final PendingIntent aXYSYCVY;
    public final bcrv9z.MY3jR eLbhX59K;
    public final xxi6q.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements bcrv9z.MY3jR {
        public MY3jR() {
        }
    }

    public AAnYcst(xxi6q.MY3jR mY3jR, PendingIntent pendingIntent) {
        if (mY3jR == null && pendingIntent == null) {
            throw new IllegalStateException("AuthTabSessionToken must have either a session id or a callback (or both).");
        }
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = pendingIntent;
        this.eLbhX59K = mY3jR == null ? null : new MY3jR();
    }

    public final IBinder aXYSYCVY() {
        xxi6q.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            return mY3jR.asBinder();
        }
        throw new IllegalStateException("AuthTabSessionToken must have valid binder or pending session");
    }

    public PendingIntent eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        PendingIntent pendingIntentELbhX59K = aAnYcst.eLbhX59K();
        PendingIntent pendingIntent = this.aXYSYCVY;
        if ((pendingIntent == null) != (pendingIntentELbhX59K == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentELbhX59K) : aXYSYCVY().equals(aAnYcst.aXYSYCVY());
    }

    public IBinder eszJ2B0a() {
        xxi6q.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null) {
            return null;
        }
        return mY3jR.asBinder();
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.aXYSYCVY;
        return pendingIntent != null ? pendingIntent.hashCode() : aXYSYCVY().hashCode();
    }
}
