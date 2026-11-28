package Zj;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.pluginupi.common.utils.UpiPluginSwipeRevealLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Lx1jI {
    public final Object eszJ2B0a = new Object();
    public Map aXYSYCVY = Collections.synchronizedMap(new HashMap());
    public final Map eLbhX59K = Collections.synchronizedMap(new HashMap());
    public final Set zDWsfFRp = Collections.synchronizedSet(new HashSet());
    public volatile boolean ivfTYNl = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements UpiPluginSwipeRevealLayout.RFQ3AA8 {
        public final /* synthetic */ UpiPluginSwipeRevealLayout aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str, UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = upiPluginSwipeRevealLayout;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.UpiPluginSwipeRevealLayout.RFQ3AA8
        public void eszJ2B0a(int i10) {
            Lx1jI.this.aXYSYCVY.put(this.eszJ2B0a, Integer.valueOf(i10));
            if (Lx1jI.this.ivfTYNl) {
                Lx1jI.this.osx7Pl0E(this.eszJ2B0a, this.aXYSYCVY);
            }
        }
    }

    public final int dUI84() {
        Iterator it2 = this.aXYSYCVY.values().iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            if (iIntValue == 2 || iIntValue == 3) {
                i10++;
            }
        }
        return i10;
    }

    public void ivfTYNl(String str) {
        synchronized (this.eszJ2B0a) {
            try {
                this.aXYSYCVY.put(str, 0);
                if (this.eLbhX59K.containsKey(str)) {
                    ((UpiPluginSwipeRevealLayout) this.eLbhX59K.get(str)).eTQUrp(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void oZ7qYn(boolean z10) {
        this.ivfTYNl = z10;
    }

    public final void osx7Pl0E(String str, UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout) {
        synchronized (this.eszJ2B0a) {
            try {
                if (dUI84() > 1) {
                    for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
                        if (!((String) entry.getKey()).equals(str)) {
                            entry.setValue(0);
                        }
                    }
                    for (UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout2 : this.eLbhX59K.values()) {
                        if (upiPluginSwipeRevealLayout2 != upiPluginSwipeRevealLayout) {
                            upiPluginSwipeRevealLayout2.eTQUrp(true);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void zDWsfFRp(UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout, String str) {
        if (upiPluginSwipeRevealLayout.f4bPf()) {
            upiPluginSwipeRevealLayout.requestLayout();
        }
        this.eLbhX59K.values().remove(upiPluginSwipeRevealLayout);
        this.eLbhX59K.put(str, upiPluginSwipeRevealLayout);
        upiPluginSwipeRevealLayout.eImdmIyv();
        upiPluginSwipeRevealLayout.setDragStateChangeListener(new MY3jR(str, upiPluginSwipeRevealLayout));
        if (this.aXYSYCVY.containsKey(str)) {
            int iIntValue = ((Integer) this.aXYSYCVY.get(str)).intValue();
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 4) {
                upiPluginSwipeRevealLayout.eTQUrp(false);
            } else {
                upiPluginSwipeRevealLayout.egsKh(false);
            }
        } else {
            this.aXYSYCVY.put(str, 0);
            upiPluginSwipeRevealLayout.eTQUrp(false);
        }
        upiPluginSwipeRevealLayout.setLockDrag(this.zDWsfFRp.contains(str));
    }
}
