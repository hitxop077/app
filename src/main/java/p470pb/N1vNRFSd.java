package p470pb;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.LksRT6;
import kotlinx.datetime.internal.format.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface N1vNRFSd extends U080F.N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void aXYSYCVY(N1vNRFSd n1vNRFSd, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            n1vNRFSd.zDWsfFRp(new LksRT6(new kotlinx.datetime.internal.format.N1vNRFSd(new Kuh1mAB7(padding)), true));
        }

        public static void eLbhX59K(N1vNRFSd n1vNRFSd, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            n1vNRFSd.zDWsfFRp(new kotlinx.datetime.internal.format.N1vNRFSd(new BgOcqi(padding)));
        }

        public static void eszJ2B0a(N1vNRFSd n1vNRFSd, SFMiYa format) {
            Intrinsics.checkNotNullParameter(format, "format");
            if (format instanceof YcaGN) {
                n1vNRFSd.zDWsfFRp(((YcaGN) format).aXYSYCVY());
            }
        }

        public static void zDWsfFRp(N1vNRFSd n1vNRFSd, I1KGSb0S padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            n1vNRFSd.zDWsfFRp(new kotlinx.datetime.internal.format.N1vNRFSd(new FsJiNjAN(padding)));
        }
    }

    void zDWsfFRp(U080F u080f);
}
