package androidx.work;

import android.app.Notification;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public final int aXYSYCVY;
    public final Notification eLbhX59K;
    public final int eszJ2B0a;

    public Bv3FS(int i10, Notification notification, int i11) {
        this.eszJ2B0a = i10;
        this.eLbhX59K = notification;
        this.aXYSYCVY = i11;
    }

    public Notification aXYSYCVY() {
        return this.eLbhX59K;
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Bv3FS.class != obj.getClass()) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        if (this.eszJ2B0a == bv3FS.eszJ2B0a && this.aXYSYCVY == bv3FS.aXYSYCVY) {
            return this.eLbhX59K.equals(bv3FS.eLbhX59K);
        }
        return false;
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.eszJ2B0a + ", mForegroundServiceType=" + this.aXYSYCVY + ", mNotification=" + this.eLbhX59K + '}';
    }
}
