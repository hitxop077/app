package p263ii;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.Q5YIo;
import net.one97.paytm.passbook.utility.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static /* synthetic */ void aXYSYCVY(AAnYcst aAnYcst, MY3jR mY3jR, boolean z10, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = mY3jR.getExceptOffline();
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            bool = null;
        }
        aAnYcst.eszJ2B0a(mY3jR, z10, str, bool);
    }

    public final void eszJ2B0a(MY3jR source, boolean z10, String screen, Boolean bool) {
        String string;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screen, "screen");
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        String cm1 = source.getCm1();
        String strValueOf = String.valueOf(z10);
        if (bool == null || (string = bool.toString()) == null) {
            string = "";
        }
        rNKsLmd.rxiMtKDl(new Q5YIo.MY3jR("UTH_Cache", "Cache_Cleared", cm1, strValueOf, null, screen, string, 16, null));
    }
}
