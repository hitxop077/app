package nuw20tz;

import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;
    public final long zDWsfFRp;

    public UjGBKKw(MY3jR mY3jR) {
        this.eszJ2B0a = Collections.unmodifiableList(mY3jR.eszJ2B0a);
        this.aXYSYCVY = Collections.unmodifiableList(mY3jR.aXYSYCVY);
        this.eLbhX59K = Collections.unmodifiableList(mY3jR.eLbhX59K);
        this.zDWsfFRp = mY3jR.zDWsfFRp;
    }

    public List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public long eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public boolean ivfTYNl() {
        return this.zDWsfFRp > 0;
    }

    public List zDWsfFRp() {
        return this.eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final List aXYSYCVY;
        public final List eLbhX59K;
        public final List eszJ2B0a;
        public long zDWsfFRp;

        public MY3jR(ZIAa4n zIAa4n, int i10) {
            this.eszJ2B0a = new ArrayList();
            this.aXYSYCVY = new ArrayList();
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = SprintConfig.DEFAULT_CACHE_TIMEOUT;
            eszJ2B0a(zIAa4n, i10);
        }

        public UjGBKKw aXYSYCVY() {
            return new UjGBKKw(this);
        }

        public MY3jR eLbhX59K() {
            this.zDWsfFRp = 0L;
            return this;
        }

        public MY3jR eszJ2B0a(ZIAa4n zIAa4n, int i10) {
            boolean z10 = false;
            wodoxfe.HicDZW.aXYSYCVY(zIAa4n != null, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z10 = true;
            }
            wodoxfe.HicDZW.aXYSYCVY(z10, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.eszJ2B0a.add(zIAa4n);
            }
            if ((i10 & 2) != 0) {
                this.aXYSYCVY.add(zIAa4n);
            }
            if ((i10 & 4) != 0) {
                this.eLbhX59K.add(zIAa4n);
            }
            return this;
        }

        public MY3jR ivfTYNl(long j10, TimeUnit timeUnit) {
            wodoxfe.HicDZW.aXYSYCVY(j10 >= 1, "autoCancelDuration must be at least 1");
            this.zDWsfFRp = timeUnit.toMillis(j10);
            return this;
        }

        public MY3jR zDWsfFRp(int i10) {
            if ((i10 & 1) != 0) {
                this.eszJ2B0a.clear();
            }
            if ((i10 & 2) != 0) {
                this.aXYSYCVY.clear();
            }
            if ((i10 & 4) != 0) {
                this.eLbhX59K.clear();
            }
            return this;
        }

        public MY3jR(UjGBKKw ujGBKKw) {
            ArrayList arrayList = new ArrayList();
            this.eszJ2B0a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.aXYSYCVY = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.eLbhX59K = arrayList3;
            this.zDWsfFRp = SprintConfig.DEFAULT_CACHE_TIMEOUT;
            arrayList.addAll(ujGBKKw.eLbhX59K());
            arrayList2.addAll(ujGBKKw.aXYSYCVY());
            arrayList3.addAll(ujGBKKw.zDWsfFRp());
            this.zDWsfFRp = ujGBKKw.eszJ2B0a();
        }
    }
}
