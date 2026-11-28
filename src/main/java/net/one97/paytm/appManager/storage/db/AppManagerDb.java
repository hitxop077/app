package net.one97.paytm.appManager.storage.db;

import Yb.MY3jR;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AppManagerDb extends Qq2TyU2J {
    public static volatile AppManagerDb eszJ2B0a;

    public static AppManagerDb jAM6dcNA(Context context) {
        if (eszJ2B0a == null) {
            synchronized (AppManagerDb.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = (AppManagerDb) H8UuVVi.eszJ2B0a(context.getApplicationContext(), AppManagerDb.class, "appManagerDB").eLbhX59K().zDWsfFRp();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public abstract MY3jR rJCQt16();
}
