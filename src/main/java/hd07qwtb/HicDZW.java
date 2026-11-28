package hd07qwtb;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public final MY3jR aXYSYCVY(String str, long j10) {
            ivfTYNl().put(str, String.valueOf(j10));
            return this;
        }

        public abstract MY3jR dUI84(Integer num);

        public final MY3jR eLbhX59K(String str, String str2) {
            ivfTYNl().put(str, str2);
            return this;
        }

        public final MY3jR eszJ2B0a(String str, int i10) {
            ivfTYNl().put(str, String.valueOf(i10));
            return this;
        }

        public abstract Map ivfTYNl();

        public abstract MY3jR oZ7qYn(GU39Hcg gU39Hcg);

        public abstract MY3jR osx7Pl0E(Map map);

        public abstract MY3jR q1ORKN(Integer num);

        public abstract MY3jR qLLw0g(byte[] bArr);

        public abstract MY3jR rjljd6i(long j10);

        public abstract MY3jR uTIfLNK0(String str);

        public abstract MY3jR uYRSwDm(String str);

        public abstract MY3jR yxejkub(long j10);

        public abstract HicDZW zDWsfFRp();

        public abstract MY3jR zPJpxWz(byte[] bArr);
    }

    public static MY3jR eszJ2B0a() {
        return new AAnYcst.C1396AAnYcst().osx7Pl0E(new HashMap());
    }

    public final String aXYSYCVY(String str) {
        String str2 = (String) eLbhX59K().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract byte[] dUI84();

    public abstract Map eLbhX59K();

    public abstract GU39Hcg ivfTYNl();

    public MY3jR mTWLV() {
        return new AAnYcst.C1396AAnYcst().uYRSwDm(uYRSwDm()).dUI84(zDWsfFRp()).q1ORKN(q1ORKN()).uTIfLNK0(uTIfLNK0()).zPJpxWz(dUI84()).qLLw0g(oZ7qYn()).oZ7qYn(ivfTYNl()).rjljd6i(osx7Pl0E()).yxejkub(yxejkub()).osx7Pl0E(new HashMap(eLbhX59K()));
    }

    public abstract byte[] oZ7qYn();

    public abstract long osx7Pl0E();

    public abstract Integer q1ORKN();

    public final Map qLLw0g() {
        return Collections.unmodifiableMap(eLbhX59K());
    }

    public final int rjljd6i(String str) {
        String str2 = (String) eLbhX59K().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract String uTIfLNK0();

    public abstract String uYRSwDm();

    public abstract long yxejkub();

    public abstract Integer zDWsfFRp();

    public final long zPJpxWz(String str) {
        String str2 = (String) eLbhX59K().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }
}
