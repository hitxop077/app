package p715xh;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import p289jd.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final String eszJ2B0a(VI3TfJlk vI3TfJlk) {
        if (Intrinsics.areEqual(vI3TfJlk, VI3TfJlk.MY3jR.eszJ2B0a)) {
            return "";
        }
        if (!(vI3TfJlk instanceof VI3TfJlk.AAnYcst)) {
            if (vI3TfJlk instanceof VI3TfJlk.LNd998w) {
                return ((VI3TfJlk.LNd998w) vI3TfJlk).eLbhX59K();
            }
            Intrinsics.areEqual(vI3TfJlk, VI3TfJlk.N1vNRFSd.eszJ2B0a);
            return "";
        }
        VI3TfJlk.AAnYcst aAnYcst = (VI3TfJlk.AAnYcst) vI3TfJlk;
        return StringsKt.takeLast(aAnYcst.eLbhX59K(), 4) + "_" + aAnYcst.zDWsfFRp();
    }

    public final String aXYSYCVY(VI3TfJlk vI3TfJlk) {
        Integer numAXYSYCVY;
        Object obj = aOrlEQzSQza.vHCwGPk;
        Object objValueOf = vI3TfJlk != null ? Integer.valueOf(vI3TfJlk.eszJ2B0a()) : obj;
        if (vI3TfJlk != null && (numAXYSYCVY = vI3TfJlk.aXYSYCVY()) != null) {
            obj = numAXYSYCVY;
        }
        return objValueOf + "_" + obj + "_" + eszJ2B0a(vI3TfJlk);
    }
}
