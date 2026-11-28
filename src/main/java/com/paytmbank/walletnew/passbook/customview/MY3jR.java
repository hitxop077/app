package com.paytmbank.walletnew.passbook.customview;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR {
    public Map eszJ2B0a = Collections.synchronizedMap(new HashMap());
    public Map aXYSYCVY = Collections.synchronizedMap(new HashMap());
    public Set eLbhX59K = Collections.synchronizedSet(new HashSet());
    public volatile boolean zDWsfFRp = false;
    public final Object ivfTYNl = new Object();

    /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.customview.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1294MY3jR implements SwipeRevealLayoutPassbook.RFQ3AA8 {
        public final /* synthetic */ SwipeRevealLayoutPassbook aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public C1294MY3jR(String str, SwipeRevealLayoutPassbook swipeRevealLayoutPassbook) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = swipeRevealLayoutPassbook;
        }

        @Override // com.paytmbank.walletnew.passbook.customview.SwipeRevealLayoutPassbook.RFQ3AA8
        public void a(int i10) {
            MY3jR.this.eszJ2B0a.put(this.eszJ2B0a, Integer.valueOf(i10));
            if (MY3jR.this.zDWsfFRp) {
                MY3jR.this.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY);
            }
        }
    }

    public void aXYSYCVY(SwipeRevealLayoutPassbook swipeRevealLayoutPassbook, String str) {
        if (swipeRevealLayoutPassbook.mTWLV()) {
            swipeRevealLayoutPassbook.requestLayout();
        }
        this.aXYSYCVY.values().remove(swipeRevealLayoutPassbook);
        this.aXYSYCVY.put(str, swipeRevealLayoutPassbook);
        swipeRevealLayoutPassbook.ivfTYNl();
        swipeRevealLayoutPassbook.setDragStateChangeListener(new C1294MY3jR(str, swipeRevealLayoutPassbook));
        if (this.eszJ2B0a.containsKey(str)) {
            int iIntValue = ((Integer) this.eszJ2B0a.get(str)).intValue();
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 4) {
                swipeRevealLayoutPassbook.oZ7qYn(false);
            } else {
                swipeRevealLayoutPassbook.qLLw0g(false);
            }
        } else {
            this.eszJ2B0a.put(str, 0);
            swipeRevealLayoutPassbook.oZ7qYn(false);
        }
        swipeRevealLayoutPassbook.setLockDrag(this.eLbhX59K.contains(str));
    }

    public void eLbhX59K(String str) {
        synchronized (this.ivfTYNl) {
            try {
                this.eszJ2B0a.put(str, 0);
                if (this.aXYSYCVY.containsKey(str)) {
                    ((SwipeRevealLayoutPassbook) this.aXYSYCVY.get(str)).oZ7qYn(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int eszJ2B0a() {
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

    public void ivfTYNl(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public void osx7Pl0E(String str) {
        synchronized (this.ivfTYNl) {
            try {
                this.eszJ2B0a.put(str, 2);
                if (this.aXYSYCVY.containsKey(str)) {
                    ((SwipeRevealLayoutPassbook) this.aXYSYCVY.get(str)).qLLw0g(true);
                } else if (this.zDWsfFRp) {
                    zDWsfFRp(str, (SwipeRevealLayoutPassbook) this.aXYSYCVY.get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zDWsfFRp(String str, SwipeRevealLayoutPassbook swipeRevealLayoutPassbook) {
        synchronized (this.ivfTYNl) {
            try {
                if (eszJ2B0a() > 1) {
                    for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
                        if (!((String) entry.getKey()).equals(str)) {
                            entry.setValue(0);
                        }
                    }
                    for (SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 : this.aXYSYCVY.values()) {
                        if (swipeRevealLayoutPassbook2 != swipeRevealLayoutPassbook) {
                            swipeRevealLayoutPassbook2.oZ7qYn(true);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
