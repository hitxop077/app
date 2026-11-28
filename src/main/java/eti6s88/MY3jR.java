package eti6s88;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements eti6s88.XbU7b {
    public static final Set eLbhX59K = new HashSet();
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MY3jR {
        public AAnYcst(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends MY3jR {
        public GU39Hcg(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends MY3jR {
        public HicDZW(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends MY3jR {
        public JQAVH(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends MY3jR {
        public LNd998w(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return false;
        }
    }

    /* JADX INFO: renamed from: eti6s88.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1354MY3jR {
        public static final Set eszJ2B0a = new HashSet(Arrays.asList(U080F.eLbhX59K().eszJ2B0a()));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd extends MY3jR {
        public N1vNRFSd(String str) {
            super("IMPLEMENTATION_ONLY_FEATURE", str);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends MY3jR {
        public RFQ3AA8(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends MY3jR {
        public W7Cnq5(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends MY3jR {
        public XbU7b(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public final boolean eLbhX59K() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    public MY3jR(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        eLbhX59K.add(this);
    }

    public static Set ivfTYNl() {
        return Collections.unmodifiableSet(eLbhX59K);
    }

    @Override // eti6s88.XbU7b
    public boolean aXYSYCVY() {
        return eLbhX59K() || zDWsfFRp();
    }

    public abstract boolean eLbhX59K();

    @Override // eti6s88.XbU7b
    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public boolean zDWsfFRp() {
        return Ht.MY3jR.aXYSYCVY(C1354MY3jR.eszJ2B0a, this.aXYSYCVY);
    }
}
