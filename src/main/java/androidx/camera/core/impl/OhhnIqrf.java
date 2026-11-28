package androidx.camera.core.impl;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface OhhnIqrf {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst implements OhhnIqrf {
        public static AAnYcst oZ7qYn(int i10, int i11, List list, List list2) {
            return new Lx1jI(i10, i11, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR eszJ2B0a(int i10, String str, int i11, int i12, int i13, int i14) {
            return new JQAVH(i10, str, i11, i12, i13, i14);
        }

        public abstract int aXYSYCVY();

        public abstract int dUI84();

        public abstract int eLbhX59K();

        public abstract String ivfTYNl();

        public abstract int osx7Pl0E();

        public abstract int zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public static RFQ3AA8 eszJ2B0a(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            return new Bv3FS(i10, str, i11, i12, i13, i14, i15, i16, i17, i18);
        }

        public abstract int aXYSYCVY();

        public abstract int dUI84();

        public abstract int eLbhX59K();

        public abstract int ivfTYNl();

        public abstract int oZ7qYn();

        public abstract int osx7Pl0E();

        public abstract int q1ORKN();

        public Size qLLw0g() {
            return new Size(q1ORKN(), oZ7qYn());
        }

        public abstract String rjljd6i();

        public abstract int zDWsfFRp();

        public abstract int zPJpxWz();
    }

    static String dUI84(int i10) {
        switch (i10) {
            case 1:
                return "audio/3gpp";
            case 2:
                return "audio/amr-wb";
            case 3:
            case 4:
            case 5:
                return "audio/mp4a-latm";
            case 6:
                return "audio/vorbis";
            case 7:
                return "audio/opus";
            default:
                return "audio/none";
        }
    }

    static int eszJ2B0a(int i10) {
        if (i10 == 3) {
            return 2;
        }
        if (i10 != 4) {
            return i10 != 5 ? -1 : 39;
        }
        return 5;
    }

    static String osx7Pl0E(int i10) {
        switch (i10) {
            case 1:
                return "video/3gpp";
            case 2:
                return "video/avc";
            case 3:
                return "video/mp4v-es";
            case 4:
                return "video/x-vnd.on2.vp8";
            case 5:
                return "video/hevc";
            case 6:
                return "video/x-vnd.on2.vp9";
            case 7:
                return "video/dolby-vision";
            case 8:
                return "video/av01";
            default:
                return "video/none";
        }
    }

    int aXYSYCVY();

    List eLbhX59K();

    List ivfTYNl();

    int zDWsfFRp();
}
