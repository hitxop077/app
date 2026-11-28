package b9h6jsx2;

import com.google.crypto.tink.shaded.protobuf.QLaNltKD;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p122e.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public final Map aXYSYCVY;
    public final Class eLbhX59K;
    public final Class eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public final Class eszJ2B0a;

        public AAnYcst(Class cls) {
            this.eszJ2B0a = cls;
        }

        public final Class aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public abstract Object eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public final Class eszJ2B0a;

        public MY3jR(Class cls) {
            this.eszJ2B0a = cls;
        }

        public final Class aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public abstract QLaNltKD eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW);

        public abstract Object eszJ2B0a(QLaNltKD qLaNltKD);

        public abstract void zDWsfFRp(QLaNltKD qLaNltKD);
    }

    public GU39Hcg(Class cls, AAnYcst... aAnYcstArr) {
        this.eszJ2B0a = cls;
        HashMap map = new HashMap();
        for (AAnYcst aAnYcst : aAnYcstArr) {
            if (map.containsKey(aAnYcst.aXYSYCVY())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + aAnYcst.aXYSYCVY().getCanonicalName());
            }
            map.put(aAnYcst.aXYSYCVY(), aAnYcst);
        }
        if (aAnYcstArr.length > 0) {
            this.eLbhX59K = aAnYcstArr[0].aXYSYCVY();
        } else {
            this.eLbhX59K = Void.class;
        }
        this.aXYSYCVY = Collections.unmodifiableMap(map);
    }

    public final Class aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public abstract QLaNltKD dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW);

    public abstract String eLbhX59K();

    public final Class eszJ2B0a() {
        return this.eLbhX59K;
    }

    public abstract MY3jR ivfTYNl();

    public final Set oZ7qYn() {
        return this.aXYSYCVY.keySet();
    }

    public abstract LksRT6.RFQ3AA8 osx7Pl0E();

    public abstract void rjljd6i(QLaNltKD qLaNltKD);

    public final Object zDWsfFRp(QLaNltKD qLaNltKD, Class cls) {
        AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(cls);
        if (aAnYcst != null) {
            return aAnYcst.eszJ2B0a(qLaNltKD);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }
}
