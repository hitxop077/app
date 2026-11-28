package wjvz9nzo;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final long aXYSYCVY;
    public long eLbhX59K;
    public final Map eszJ2B0a = new LinkedHashMap(100, 0.75f, true);
    public long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public MY3jR(Object obj, int i10) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = i10;
        }
    }

    public GU39Hcg(long j10) {
        this.aXYSYCVY = j10;
        this.eLbhX59K = j10;
    }

    public void aXYSYCVY() {
        uTIfLNK0(0L);
    }

    public synchronized Object dUI84(Object obj) {
        MY3jR mY3jR;
        mY3jR = (MY3jR) this.eszJ2B0a.get(obj);
        return mY3jR != null ? mY3jR.eszJ2B0a : null;
    }

    public synchronized long oZ7qYn() {
        return this.eLbhX59K;
    }

    public final void osx7Pl0E() {
        uTIfLNK0(this.eLbhX59K);
    }

    public synchronized Object q1ORKN(Object obj) {
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.remove(obj);
        if (mY3jR == null) {
            return null;
        }
        this.zDWsfFRp -= (long) mY3jR.aXYSYCVY;
        return mY3jR.eszJ2B0a;
    }

    public synchronized Object qLLw0g(Object obj, Object obj2) {
        int iRjljd6i = rjljd6i(obj2);
        long j10 = iRjljd6i;
        if (j10 >= this.eLbhX59K) {
            zPJpxWz(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.zDWsfFRp += j10;
        }
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.put(obj, obj2 == null ? null : new MY3jR(obj2, iRjljd6i));
        if (mY3jR != null) {
            this.zDWsfFRp -= (long) mY3jR.aXYSYCVY;
            if (!mY3jR.eszJ2B0a.equals(obj2)) {
                zPJpxWz(obj, mY3jR.eszJ2B0a);
            }
        }
        osx7Pl0E();
        return mY3jR != null ? mY3jR.eszJ2B0a : null;
    }

    public int rjljd6i(Object obj) {
        return 1;
    }

    public synchronized void uTIfLNK0(long j10) {
        while (this.zDWsfFRp > j10) {
            Iterator it2 = this.eszJ2B0a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it2.next();
            MY3jR mY3jR = (MY3jR) entry.getValue();
            this.zDWsfFRp -= (long) mY3jR.aXYSYCVY;
            Object key = entry.getKey();
            it2.remove();
            zPJpxWz(key, mY3jR.eszJ2B0a);
        }
    }

    public void zPJpxWz(Object obj, Object obj2) {
    }
}
