package p535rg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static final void aXYSYCVY(String stage, String detail, boolean z10) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        eszJ2B0a.eszJ2B0a("warmup", stage, detail, z10);
    }

    public static /* synthetic */ void eLbhX59K(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aXYSYCVY(str, str2, z10);
    }

    public final void eszJ2B0a(String str, String str2, String str3, boolean z10) {
        if (str.length() == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("stage=");
            sb2.append(str2);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append(" stage=");
            sb3.append(str2);
        }
        str3.length();
    }
}
