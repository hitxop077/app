package coil3.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements IMpOqqn, ComponentCallbacks2 {
    public static final C0821MY3jR zYD7SXW6 = new C0821MY3jR(null);
    public boolean gmzPK;
    public final WeakReference njNibPNp;
    public Context vo5p9AUA;

    /* JADX INFO: renamed from: coil3.util.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0821MY3jR {
        public /* synthetic */ C0821MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0821MY3jR() {
        }
    }

    public MY3jR(coil3.Jg4Z0Io9 jg4Z0Io9) {
        this.njNibPNp = new WeakReference(jg4Z0Io9);
    }

    public synchronized void aXYSYCVY() {
        try {
            if (this.gmzPK) {
                return;
            }
            this.gmzPK = true;
            Context context = this.vo5p9AUA;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            this.njNibPNp.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // coil3.util.IMpOqqn
    public synchronized void eszJ2B0a() {
        try {
            coil3.Jg4Z0Io9 jg4Z0Io9 = (coil3.Jg4Z0Io9) this.njNibPNp.get();
            if (jg4Z0Io9 == null) {
                aXYSYCVY();
            } else if (this.vo5p9AUA == null) {
                Context contextEszJ2B0a = jg4Z0Io9.dUI84().eszJ2B0a();
                this.vo5p9AUA = contextEszJ2B0a;
                contextEszJ2B0a.registerComponentCallbacks(this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onConfigurationChanged(Configuration configuration) {
        if (((coil3.Jg4Z0Io9) this.njNibPNp.get()) == null) {
            aXYSYCVY();
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public synchronized void onTrimMemory(int i10) {
        b0p387t.LNd998w lNd998wELbhX59K;
        try {
            coil3.Jg4Z0Io9 jg4Z0Io9 = (coil3.Jg4Z0Io9) this.njNibPNp.get();
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.dUI84().osx7Pl0E();
                if (i10 >= 40) {
                    b0p387t.LNd998w lNd998wELbhX59K2 = jg4Z0Io9.eLbhX59K();
                    if (lNd998wELbhX59K2 != null) {
                        lNd998wELbhX59K2.clear();
                    }
                } else if (i10 >= 10 && (lNd998wELbhX59K = jg4Z0Io9.eLbhX59K()) != null) {
                    lNd998wELbhX59K.zDWsfFRp(lNd998wELbhX59K.aXYSYCVY() / ((long) 2));
                }
            } else {
                aXYSYCVY();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
