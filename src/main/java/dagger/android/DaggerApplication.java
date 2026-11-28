package dagger.android;

import W9.AAnYcst;
import W9.RFQ3AA8;
import android.app.Application;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class DaggerApplication extends Application implements RFQ3AA8 {
    public abstract AAnYcst aXYSYCVY();

    public final void eLbhX59K() {
        synchronized (this) {
            aXYSYCVY();
            throw null;
        }
    }

    @Override // W9.RFQ3AA8
    public AAnYcst eszJ2B0a() {
        eLbhX59K();
        return null;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        eLbhX59K();
    }
}
