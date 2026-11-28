package plbwg9;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class Gyx10a {
    public boolean eLbhX59K;
    public final Set eszJ2B0a = Collections.newSetFromMap(new WeakHashMap());
    public final Set aXYSYCVY = new HashSet();

    public void aXYSYCVY() {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.eszJ2B0a).iterator();
        while (it2.hasNext()) {
            eszJ2B0a((m4vzy.LNd998w) it2.next());
        }
        this.aXYSYCVY.clear();
    }

    public void dUI84(m4vzy.LNd998w lNd998w) {
        this.eszJ2B0a.add(lNd998w);
        if (!this.eLbhX59K) {
            lNd998w.qLLw0g();
            return;
        }
        lNd998w.clear();
        Log.isLoggable("RequestTracker", 2);
        this.aXYSYCVY.add(lNd998w);
    }

    public void eLbhX59K() {
        this.eLbhX59K = true;
        for (m4vzy.LNd998w lNd998w : wjvz9nzo.Bv3FS.qLLw0g(this.eszJ2B0a)) {
            if (lNd998w.isRunning() || lNd998w.oZ7qYn()) {
                lNd998w.clear();
                this.aXYSYCVY.add(lNd998w);
            }
        }
    }

    public boolean eszJ2B0a(m4vzy.LNd998w lNd998w) {
        boolean z10 = true;
        if (lNd998w == null) {
            return true;
        }
        boolean zRemove = this.eszJ2B0a.remove(lNd998w);
        if (!this.aXYSYCVY.remove(lNd998w) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            lNd998w.clear();
        }
        return z10;
    }

    public void ivfTYNl() {
        for (m4vzy.LNd998w lNd998w : wjvz9nzo.Bv3FS.qLLw0g(this.eszJ2B0a)) {
            if (!lNd998w.oZ7qYn() && !lNd998w.dUI84()) {
                lNd998w.clear();
                if (this.eLbhX59K) {
                    this.aXYSYCVY.add(lNd998w);
                } else {
                    lNd998w.qLLw0g();
                }
            }
        }
    }

    public void osx7Pl0E() {
        this.eLbhX59K = false;
        for (m4vzy.LNd998w lNd998w : wjvz9nzo.Bv3FS.qLLw0g(this.eszJ2B0a)) {
            if (!lNd998w.oZ7qYn() && !lNd998w.isRunning()) {
                lNd998w.qLLw0g();
            }
        }
        this.aXYSYCVY.clear();
    }

    public void zDWsfFRp() {
        this.eLbhX59K = true;
        for (m4vzy.LNd998w lNd998w : wjvz9nzo.Bv3FS.qLLw0g(this.eszJ2B0a)) {
            if (lNd998w.isRunning()) {
                lNd998w.eszJ2B0a();
                this.aXYSYCVY.add(lNd998w);
            }
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.eszJ2B0a.size() + ", isPaused=" + this.eLbhX59K + lqJkkIVotwJU.FZNyHbdrBcRPlUn;
    }
}
