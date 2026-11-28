package net.one97.paytm.quickpay.utilities;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR {
    public Map eszJ2B0a = Collections.synchronizedMap(new HashMap());
    public Map aXYSYCVY = Collections.synchronizedMap(new HashMap());
    public Set eLbhX59K = Collections.synchronizedSet(new HashSet());
    public volatile boolean zDWsfFRp = false;
    public final Object ivfTYNl = new Object();

    /* JADX INFO: renamed from: net.one97.paytm.quickpay.utilities.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1950MY3jR implements SwipeRevealLayout.RFQ3AA8 {
        public final /* synthetic */ SwipeRevealLayout aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public C1950MY3jR(String str, SwipeRevealLayout swipeRevealLayout) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = swipeRevealLayout;
        }

        @Override // net.one97.paytm.quickpay.utilities.SwipeRevealLayout.RFQ3AA8
        public void eszJ2B0a(int i10) {
            MY3jR.this.eszJ2B0a.put(this.eszJ2B0a, Integer.valueOf(i10));
            if (MY3jR.this.zDWsfFRp) {
                MY3jR.this.osx7Pl0E(this.eszJ2B0a, this.aXYSYCVY);
            }
        }
    }

    public final int dUI84() {
        Iterator it2 = this.eszJ2B0a.values().iterator();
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
        synchronized (this.ivfTYNl) {
            try {
                this.eszJ2B0a.put(str, 0);
                if (this.aXYSYCVY.containsKey(str)) {
                    ((SwipeRevealLayout) this.aXYSYCVY.get(str)).eTQUrp(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void oZ7qYn(String str) {
        synchronized (this.ivfTYNl) {
            try {
                this.eszJ2B0a.put(str, 2);
                if (this.aXYSYCVY.containsKey(str)) {
                    ((SwipeRevealLayout) this.aXYSYCVY.get(str)).egsKh(true);
                } else if (this.zDWsfFRp) {
                    osx7Pl0E(str, (SwipeRevealLayout) this.aXYSYCVY.get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void osx7Pl0E(String str, SwipeRevealLayout swipeRevealLayout) {
        synchronized (this.ivfTYNl) {
            try {
                if (dUI84() > 1) {
                    for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
                        if (!((String) entry.getKey()).equals(str)) {
                            entry.setValue(0);
                        }
                    }
                    for (SwipeRevealLayout swipeRevealLayout2 : this.aXYSYCVY.values()) {
                        if (swipeRevealLayout2 != swipeRevealLayout) {
                            swipeRevealLayout2.eTQUrp(true);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void qLLw0g(String... strArr) {
        rjljd6i(false, strArr);
    }

    public final void rjljd6i(boolean z10, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        if (z10) {
            this.eLbhX59K.addAll(Arrays.asList(strArr));
        } else {
            this.eLbhX59K.removeAll(Arrays.asList(strArr));
        }
        for (String str : strArr) {
            SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) this.aXYSYCVY.get(str);
            if (swipeRevealLayout != null) {
                swipeRevealLayout.setLockDrag(z10);
            }
        }
    }

    public void zDWsfFRp(SwipeRevealLayout swipeRevealLayout, String str) {
        if (swipeRevealLayout.f4bPf()) {
            swipeRevealLayout.requestLayout();
        }
        this.aXYSYCVY.values().remove(swipeRevealLayout);
        this.aXYSYCVY.put(str, swipeRevealLayout);
        swipeRevealLayout.eImdmIyv();
        swipeRevealLayout.setDragStateChangeListener(new C1950MY3jR(str, swipeRevealLayout));
        if (this.eszJ2B0a.containsKey(str)) {
            int iIntValue = ((Integer) this.eszJ2B0a.get(str)).intValue();
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 4) {
                swipeRevealLayout.eTQUrp(false);
            } else {
                swipeRevealLayout.egsKh(false);
            }
        } else {
            this.eszJ2B0a.put(str, 0);
            swipeRevealLayout.eTQUrp(false);
        }
        swipeRevealLayout.setLockDrag(this.eLbhX59K.contains(str));
    }

    public void zPJpxWz(boolean z10) {
        this.zDWsfFRp = z10;
    }
}
