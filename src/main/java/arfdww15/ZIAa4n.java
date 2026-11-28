package arfdww15;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZIAa4n {
    public final IntentFilter aXYSYCVY;
    public final Context eLbhX59K;
    public final Ctz0A eszJ2B0a;
    public final Set zDWsfFRp = new HashSet();
    public Wg91SLQ ivfTYNl = null;
    public volatile boolean osx7Pl0E = false;

    public ZIAa4n(Ctz0A ctz0A, IntentFilter intentFilter, Context context) {
        this.eszJ2B0a = ctz0A;
        this.aXYSYCVY = intentFilter;
        this.eLbhX59K = CWlPQz9u.eszJ2B0a(context);
    }

    public final synchronized void aXYSYCVY(nmla0hp.MY3jR mY3jR) {
        this.eszJ2B0a.zDWsfFRp("registerListener", new Object[0]);
        ECK8f.eszJ2B0a(mY3jR, "Registered Play Core listener should not be null.");
        this.zDWsfFRp.add(mY3jR);
        ivfTYNl();
    }

    public final synchronized void eLbhX59K(boolean z10) {
        this.osx7Pl0E = true;
        ivfTYNl();
    }

    public abstract void eszJ2B0a(Context context, Intent intent);

    public final void ivfTYNl() {
        Wg91SLQ wg91SLQ;
        if ((this.osx7Pl0E || !this.zDWsfFRp.isEmpty()) && this.ivfTYNl == null) {
            Wg91SLQ wg91SLQ2 = new Wg91SLQ(this, null);
            this.ivfTYNl = wg91SLQ2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.eLbhX59K.registerReceiver(wg91SLQ2, this.aXYSYCVY, 2);
            } else {
                this.eLbhX59K.registerReceiver(wg91SLQ2, this.aXYSYCVY);
            }
        }
        if (this.osx7Pl0E || !this.zDWsfFRp.isEmpty() || (wg91SLQ = this.ivfTYNl) == null) {
            return;
        }
        this.eLbhX59K.unregisterReceiver(wg91SLQ);
        this.ivfTYNl = null;
    }

    public final synchronized void zDWsfFRp(Object obj) {
        Iterator it2 = new HashSet(this.zDWsfFRp).iterator();
        while (it2.hasNext()) {
            ((nmla0hp.MY3jR) it2.next()).eszJ2B0a(obj);
        }
    }
}
