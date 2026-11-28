package dyzrs;

import android.util.Range;
import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Db8eU7XV {
    public static final U080F aXYSYCVY;
    public static final Range eszJ2B0a = new Range(0, Integer.valueOf(IntCompanionObject.MAX_VALUE));

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(int i10);

        public abstract MY3jR eLbhX59K(Range range);

        public abstract Db8eU7XV eszJ2B0a();

        public abstract MY3jR ivfTYNl(U080F u080f);

        public abstract MY3jR zDWsfFRp(int i10);
    }

    static {
        Bv3FS bv3FS = Bv3FS.eLbhX59K;
        aXYSYCVY = U080F.eLbhX59K(Arrays.asList(bv3FS, Bv3FS.aXYSYCVY, Bv3FS.eszJ2B0a), JQAVH.eszJ2B0a(bv3FS));
    }

    public static MY3jR eszJ2B0a() {
        return new GU39Hcg.AAnYcst().ivfTYNl(aXYSYCVY).zDWsfFRp(0).eLbhX59K(eszJ2B0a).aXYSYCVY(-1);
    }

    public abstract int aXYSYCVY();

    public abstract Range eLbhX59K();

    public abstract U080F ivfTYNl();

    public abstract MY3jR osx7Pl0E();

    public abstract int zDWsfFRp();
}
