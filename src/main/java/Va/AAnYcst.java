package Va;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final Ta.AAnYcst eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ta.AAnYcst {
        @Override // Ta.AAnYcst
        public boolean eszJ2B0a(Object obj, Object obj2) {
            return Objects.equals(obj, obj2);
        }
    }

    public static int aXYSYCVY(int i10, String str) {
        if (i10 > 0) {
            return i10;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }

    public static Ta.AAnYcst eszJ2B0a() {
        return eszJ2B0a;
    }
}
