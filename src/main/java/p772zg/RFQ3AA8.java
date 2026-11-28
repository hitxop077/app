package p772zg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final AAnYcst eszJ2B0a(int i10, CharSequence errString) {
        Intrinsics.checkNotNullParameter(errString, "errString");
        switch (i10) {
            case 5:
            case 10:
            case 13:
                return AAnYcst.LNd998w.eszJ2B0a;
            case 6:
            case 8:
            case 12:
            default:
                return new AAnYcst.MY3jR(i10, errString, false, false, 12, null);
            case 7:
            case 9:
                return new AAnYcst.MY3jR(i10, errString, true, false, 8, null);
            case 11:
            case 14:
                return new AAnYcst.MY3jR(i10, errString, false, true, 4, null);
        }
    }
}
