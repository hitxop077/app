package dyzrs;

import android.util.Size;
import com.google.android.exoplayer2.OTtpwH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {
    public static final Bv3FS aXYSYCVY;
    public static final Bv3FS dUI84;
    public static final Bv3FS eLbhX59K;
    public static final Bv3FS eszJ2B0a;
    public static final Bv3FS ivfTYNl;
    public static final Set oZ7qYn;
    public static final Bv3FS osx7Pl0E;
    public static final List rjljd6i;
    public static final Bv3FS zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends Bv3FS {
        public AAnYcst() {
            super();
        }

        public static AAnYcst oZ7qYn(int i10, int i11, String str, List list) {
            return new XbU7b(i10, i11, str, list);
        }

        public abstract int dUI84();

        public abstract int eLbhX59K();

        public int ivfTYNl(int i10) {
            if (i10 == 1) {
                return dUI84();
            }
            if (i10 == 2) {
                return eLbhX59K();
            }
            throw new AssertionError("Unknown quality source: " + i10);
        }

        public abstract List osx7Pl0E();

        public abstract String zDWsfFRp();
    }

    static {
        AAnYcst aAnYcstOZ7qYn = AAnYcst.oZ7qYn(4, 2002, "SD", Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        eszJ2B0a = aAnYcstOZ7qYn;
        AAnYcst aAnYcstOZ7qYn2 = AAnYcst.oZ7qYn(5, 2003, "HD", Collections.singletonList(new Size(1280, 720)));
        aXYSYCVY = aAnYcstOZ7qYn2;
        AAnYcst aAnYcstOZ7qYn3 = AAnYcst.oZ7qYn(6, OTtpwH.ERROR_CODE_IO_BAD_HTTP_STATUS, "FHD", Collections.singletonList(new Size(1920, 1080)));
        eLbhX59K = aAnYcstOZ7qYn3;
        AAnYcst aAnYcstOZ7qYn4 = AAnYcst.oZ7qYn(8, OTtpwH.ERROR_CODE_IO_FILE_NOT_FOUND, "UHD", Collections.singletonList(new Size(3840, 2160)));
        zDWsfFRp = aAnYcstOZ7qYn4;
        List list = Collections.EMPTY_LIST;
        AAnYcst aAnYcstOZ7qYn5 = AAnYcst.oZ7qYn(0, 2000, "LOWEST", list);
        ivfTYNl = aAnYcstOZ7qYn5;
        AAnYcst aAnYcstOZ7qYn6 = AAnYcst.oZ7qYn(1, 2001, "HIGHEST", list);
        osx7Pl0E = aAnYcstOZ7qYn6;
        dUI84 = AAnYcst.oZ7qYn(-1, -1, "NONE", list);
        oZ7qYn = new HashSet(Arrays.asList(aAnYcstOZ7qYn5, aAnYcstOZ7qYn6, aAnYcstOZ7qYn, aAnYcstOZ7qYn2, aAnYcstOZ7qYn3, aAnYcstOZ7qYn4));
        rjljd6i = Arrays.asList(aAnYcstOZ7qYn4, aAnYcstOZ7qYn3, aAnYcstOZ7qYn2, aAnYcstOZ7qYn);
    }

    public static List aXYSYCVY() {
        return new ArrayList(rjljd6i);
    }

    public static boolean eszJ2B0a(Bv3FS bv3FS) {
        return oZ7qYn.contains(bv3FS);
    }

    public Bv3FS() {
    }
}
