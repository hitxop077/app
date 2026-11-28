package p314k7;

import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public static final String uTIfLNK0 = HicDZW.class.getSimpleName();
    public Long qLLw0g;
    public Long zPJpxWz;
    public final String eszJ2B0a = "/proc/self/stat";
    public final int aXYSYCVY = 14;
    public final int eLbhX59K = 15;
    public final int zDWsfFRp = 16;
    public final int ivfTYNl = 17;
    public final int osx7Pl0E = 22;
    public final int dUI84 = 23;
    public final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: k7.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.oZ7qYn(this.njNibPNp);
        }
    });
    public final Lazy rjljd6i = LazyKt.lazy(new Function0() { // from class: k7.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(HicDZW.osx7Pl0E());
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return HicDZW.uTIfLNK0;
        }

        public MY3jR() {
        }
    }

    public HicDZW() {
        dUI84();
    }

    public static final List oZ7qYn(HicDZW hicDZW) {
        return p314k7.MY3jR.eszJ2B0a.eszJ2B0a(hicDZW.eszJ2B0a);
    }

    public static final long osx7Pl0E() {
        return p283j7.MY3jR.eszJ2B0a.eszJ2B0a();
    }

    public final void dUI84() {
        this.zPJpxWz = zDWsfFRp();
        this.qLLw0g = ivfTYNl();
    }

    public final Long ivfTYNl() {
        Long lYxejkub = yxejkub();
        if (lYxejkub == null) {
            return null;
        }
        return Long.valueOf(mTWLV() - lYxejkub.longValue());
    }

    public final long mTWLV() {
        return SystemClock.elapsedRealtime() / ((long) 1000);
    }

    public final List q1ORKN() {
        return (List) this.oZ7qYn.getValue();
    }

    public final Long qLLw0g() {
        return this.zPJpxWz;
    }

    public final long rjljd6i() {
        return ((Number) this.rjljd6i.getValue()).longValue();
    }

    public final Long uTIfLNK0() {
        try {
            List listQ1ORKN = q1ORKN();
            if (listQ1ORKN != null) {
                return Long.valueOf((Long.parseLong((String) listQ1ORKN.get(this.dUI84)) * Os.sysconf(OsConstants._SC_PAGESIZE)) / ((long) 1048576));
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final Long uYRSwDm() {
        return this.qLLw0g;
    }

    public final Long yxejkub() {
        long j10;
        List listQ1ORKN = q1ORKN();
        if (listQ1ORKN == null) {
            return null;
        }
        try {
            j10 = Long.parseLong((String) listQ1ORKN.get(this.osx7Pl0E - 1)) / rjljd6i();
        } catch (NumberFormatException e10) {
            e10.getMessage();
            j10 = -1;
        }
        return Long.valueOf(j10);
    }

    public final Long zDWsfFRp() {
        Long lZPJpxWz = zPJpxWz();
        if (lZPJpxWz != null) {
            return Long.valueOf(lZPJpxWz.longValue() / rjljd6i());
        }
        return null;
    }

    public final Long zPJpxWz() {
        List listQ1ORKN = q1ORKN();
        if (listQ1ORKN == null) {
            return null;
        }
        return Long.valueOf(Long.parseLong((String) listQ1ORKN.get(this.aXYSYCVY - 1)) + Long.parseLong((String) listQ1ORKN.get(this.eLbhX59K - 1)) + Long.parseLong((String) listQ1ORKN.get(this.zDWsfFRp - 1)) + Long.parseLong((String) listQ1ORKN.get(this.ivfTYNl - 1)));
    }
}
