package com.airbnb.lottie;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZQB7k {
    public boolean eszJ2B0a = false;
    public final Set aXYSYCVY = new androidx.collection.AAnYcst();
    public final Map eLbhX59K = new HashMap();
    public final Comparator zDWsfFRp = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        public MY3jR() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(wodoxfe.N1vNRFSd n1vNRFSd, wodoxfe.N1vNRFSd n1vNRFSd2) {
            float fFloatValue = ((Float) n1vNRFSd.aXYSYCVY).floatValue();
            float fFloatValue2 = ((Float) n1vNRFSd2.aXYSYCVY).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public void aXYSYCVY(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public void eszJ2B0a(String str, float f10) {
        if (this.eszJ2B0a) {
            j05nfv3.JQAVH jqavh = (j05nfv3.JQAVH) this.eLbhX59K.get(str);
            if (jqavh == null) {
                jqavh = new j05nfv3.JQAVH();
                this.eLbhX59K.put(str, jqavh);
            }
            jqavh.eszJ2B0a(f10);
            if (str.equals("__container")) {
                Iterator it2 = this.aXYSYCVY.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                    throw null;
                }
            }
        }
    }
}
