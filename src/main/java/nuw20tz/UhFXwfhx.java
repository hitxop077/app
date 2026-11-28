package nuw20tz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UhFXwfhx {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final OTtpwH eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final List zDWsfFRp = Arrays.asList(1, 2, 4, 3, 7);
        public final List aXYSYCVY = new ArrayList();
        public final List eLbhX59K = new ArrayList();
        public OTtpwH eszJ2B0a;

        public MY3jR aXYSYCVY(Sk4GIh sk4GIh) {
            this.aXYSYCVY.add(sk4GIh);
            return this;
        }

        public UhFXwfhx eLbhX59K() {
            wodoxfe.HicDZW.aXYSYCVY(!this.aXYSYCVY.isEmpty(), "UseCase must not be empty.");
            zDWsfFRp();
            return new UhFXwfhx(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public MY3jR eszJ2B0a(SFMiYa sFMiYa) {
            this.eLbhX59K.add(sFMiYa);
            return this;
        }

        public MY3jR ivfTYNl(OTtpwH oTtpwH) {
            this.eszJ2B0a = oTtpwH;
            return this;
        }

        public final void zDWsfFRp() {
            Iterator it2 = this.eLbhX59K.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                throw null;
            }
        }
    }

    public UhFXwfhx(OTtpwH oTtpwH, List list, List list2) {
        this.eszJ2B0a = oTtpwH;
        this.aXYSYCVY = list;
        this.eLbhX59K = list2;
    }

    public List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public OTtpwH eLbhX59K() {
        return this.eszJ2B0a;
    }

    public List eszJ2B0a() {
        return this.eLbhX59K;
    }
}
