package dyzrs;

import android.util.Range;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final Range aXYSYCVY;
    public static final MY3jR eLbhX59K;
    public static final Range eszJ2B0a;

    /* JADX INFO: renamed from: dyzrs.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC1333MY3jR {
        public abstract AbstractC1333MY3jR aXYSYCVY(Range range);

        public abstract AbstractC1333MY3jR eLbhX59K(int i10);

        public abstract MY3jR eszJ2B0a();

        public abstract AbstractC1333MY3jR ivfTYNl(int i10);

        public abstract AbstractC1333MY3jR zDWsfFRp(Range range);
    }

    static {
        Integer numValueOf = Integer.valueOf(IntCompanionObject.MAX_VALUE);
        eszJ2B0a = new Range(0, numValueOf);
        aXYSYCVY = new Range(0, numValueOf);
        eLbhX59K = eszJ2B0a().eLbhX59K(0).eszJ2B0a();
    }

    public static AbstractC1333MY3jR eszJ2B0a() {
        return new AAnYcst.C1332AAnYcst().osx7Pl0E(-1).ivfTYNl(-1).eLbhX59K(-1).aXYSYCVY(eszJ2B0a).zDWsfFRp(aXYSYCVY);
    }

    public abstract Range aXYSYCVY();

    public abstract int eLbhX59K();

    public abstract int ivfTYNl();

    public abstract int osx7Pl0E();

    public abstract Range zDWsfFRp();
}
