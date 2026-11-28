package p470pb;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.N1vNRFSd;
import kotlinx.datetime.internal.format.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface RFQ3AA8 extends U080F.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void aXYSYCVY(RFQ3AA8 rfq3aa8, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            rfq3aa8.n84TFkA9(new N1vNRFSd(new Gyx10a(padding)));
        }

        public static void eLbhX59K(RFQ3AA8 rfq3aa8, O5Z56VT6 names) {
            Intrinsics.checkNotNullParameter(names, "names");
            rfq3aa8.n84TFkA9(new N1vNRFSd(new NUIvmoc(names)));
        }

        public static void eszJ2B0a(RFQ3AA8 rfq3aa8, SFMiYa format) {
            Intrinsics.checkNotNullParameter(format, "format");
            if (format instanceof RkdvoZ) {
                rfq3aa8.n84TFkA9(((RkdvoZ) format).aXYSYCVY());
            }
        }

        public static void ivfTYNl(RFQ3AA8 rfq3aa8, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            rfq3aa8.n84TFkA9(new N1vNRFSd(new EY5bX(padding)));
        }

        public static void osx7Pl0E(RFQ3AA8 rfq3aa8, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            rfq3aa8.n84TFkA9(new N1vNRFSd(new ECK8f(padding, false, 2, null)));
        }

        public static void zDWsfFRp(RFQ3AA8 rfq3aa8, AfGFIA names) {
            Intrinsics.checkNotNullParameter(names, "names");
            rfq3aa8.n84TFkA9(new N1vNRFSd(new Qq2TyU2J(names)));
        }
    }

    void n84TFkA9(U080F u080f);
}
