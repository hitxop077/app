package coil.decode;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {
    public static final Set eszJ2B0a = SetsKt.setOf((Object[]) new String[]{"image/jpeg", "image/webp", "image/heic", "image/heif"});

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            try {
                iArr[Bv3FS.RESPECT_PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bv3FS.IGNORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bv3FS.RESPECT_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(JQAVH jqavh) {
        return jqavh.eszJ2B0a() == 90 || jqavh.eszJ2B0a() == 270;
    }

    public static final boolean eLbhX59K(Bv3FS bv3FS, String str) {
        int i10 = MY3jR.eszJ2B0a[bv3FS.ordinal()];
        if (i10 == 1) {
            return str != null && eszJ2B0a.contains(str);
        }
        if (i10 == 2) {
            return false;
        }
        if (i10 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean eszJ2B0a(JQAVH jqavh) {
        return jqavh.eszJ2B0a() > 0;
    }
}
