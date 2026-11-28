package besgcl9a;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static volatile boolean ivfTYNl;
    public static String zDWsfFRp;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final String aXYSYCVY = RFQ3AA8.class.getSimpleName();
    public static final ReentrantReadWriteLock eLbhX59K = new ReentrantReadWriteLock();

    public static final String aXYSYCVY() {
        if (!ivfTYNl) {
            eszJ2B0a.eLbhX59K();
        }
        eLbhX59K.readLock().lock();
        try {
            return zDWsfFRp;
        } finally {
            eLbhX59K.readLock().unlock();
        }
    }

    public static final void ivfTYNl() {
        eszJ2B0a.eLbhX59K();
    }

    public static final void zDWsfFRp() {
        if (ivfTYNl) {
            return;
        }
        Qq2TyU2J.aXYSYCVY.aXYSYCVY().execute(new Runnable() { // from class: besgcl9a.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.ivfTYNl();
            }
        });
    }

    public final void eLbhX59K() {
        if (ivfTYNl) {
            return;
        }
        eLbhX59K.writeLock().lock();
        try {
            if (!ivfTYNl) {
                zDWsfFRp = PreferenceManager.getDefaultSharedPreferences(ui8rywy.O5Z56VT6.q1ORKN()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                ivfTYNl = true;
            }
        } finally {
            eLbhX59K.writeLock().unlock();
        }
    }
}
