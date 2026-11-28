package weea2;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface JQAVH {
    HicDZW aXYSYCVY(String str, int i10);

    void dUI84(String str);

    default HicDZW eLbhX59K(VVpVRy id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return aXYSYCVY(id2.aXYSYCVY(), id2.eszJ2B0a());
    }

    default void eszJ2B0a(VVpVRy id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        osx7Pl0E(id2.aXYSYCVY(), id2.eszJ2B0a());
    }

    List ivfTYNl();

    void osx7Pl0E(String str, int i10);

    void zDWsfFRp(HicDZW hicDZW);
}
