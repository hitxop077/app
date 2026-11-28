package p470pb;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.N1vNRFSd;
import kotlinx.datetime.internal.format.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface XbU7b extends U080F.LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void aXYSYCVY(XbU7b xbU7b, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            xbU7b.osx7Pl0E(new N1vNRFSd(new ZKBAd(padding)));
        }

        public static void eLbhX59K(XbU7b xbU7b, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            xbU7b.osx7Pl0E(new N1vNRFSd(new UjGBKKw(padding)));
        }

        public static void eszJ2B0a(XbU7b xbU7b, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            xbU7b.osx7Pl0E(new N1vNRFSd(new JmXmcSi(padding)));
        }

        public static void ivfTYNl(XbU7b xbU7b, SFMiYa format) {
            Intrinsics.checkNotNullParameter(format, "format");
            if (format instanceof ItX6BnZf) {
                xbU7b.osx7Pl0E(((ItX6BnZf) format).aXYSYCVY());
            }
        }

        public static void zDWsfFRp(XbU7b xbU7b, int i10, int i11) {
            xbU7b.osx7Pl0E(new N1vNRFSd(new AXWzg4r(i10, i11, null, 4, null)));
        }
    }

    void osx7Pl0E(U080F u080f);
}
