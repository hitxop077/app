package a9xhjro;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class NUIvmoc {
    public final IntentFilter aXYSYCVY;
    public final Context eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;
    public final Set zDWsfFRp = new HashSet();
    public Gyx10a ivfTYNl = null;
    public volatile boolean osx7Pl0E = false;

    public NUIvmoc(O5Z56VT6 o5z56vt6, IntentFilter intentFilter, Context context) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = intentFilter;
        this.eLbhX59K = ZKBAd.eszJ2B0a(context);
    }

    public final synchronized void aXYSYCVY(nmla0hp.MY3jR mY3jR) {
        this.eszJ2B0a.zDWsfFRp("registerListener", new Object[0]);
        LNd998w.eszJ2B0a(mY3jR, "Registered Play Core listener should not be null.");
        this.zDWsfFRp.add(mY3jR);
        ivfTYNl();
    }

    public final synchronized void eLbhX59K(nmla0hp.MY3jR mY3jR) {
        this.eszJ2B0a.zDWsfFRp("unregisterListener", new Object[0]);
        LNd998w.eszJ2B0a(mY3jR, "Unregistered Play Core listener should not be null.");
        this.zDWsfFRp.remove(mY3jR);
        ivfTYNl();
    }

    public abstract void eszJ2B0a(Context context, Intent intent);

    public final void ivfTYNl() {
        Gyx10a gyx10a;
        if (!this.zDWsfFRp.isEmpty() && this.ivfTYNl == null) {
            Gyx10a gyx10a2 = new Gyx10a(this, null);
            this.ivfTYNl = gyx10a2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.eLbhX59K.registerReceiver(gyx10a2, this.aXYSYCVY, 2);
            } else {
                this.eLbhX59K.registerReceiver(gyx10a2, this.aXYSYCVY);
            }
        }
        if (!this.zDWsfFRp.isEmpty() || (gyx10a = this.ivfTYNl) == null) {
            return;
        }
        this.eLbhX59K.unregisterReceiver(gyx10a);
        this.ivfTYNl = null;
    }

    public final synchronized void zDWsfFRp(Object obj) {
        Iterator it2 = new HashSet(this.zDWsfFRp).iterator();
        while (it2.hasNext()) {
            ((nmla0hp.MY3jR) it2.next()).eszJ2B0a(obj);
        }
    }
}
