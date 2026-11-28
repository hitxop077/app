package Oq;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static final String[] ivfTYNl;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final p090cr.GU39Hcg aXYSYCVY = p090cr.GU39Hcg.Companion.zDWsfFRp("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] eLbhX59K = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] zDWsfFRp = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            Intrinsics.checkNotNullExpressionValue(binaryString, "toBinaryString(...)");
            strArr[i10] = StringsKt.replace$default(Hq.Lx1jI.qLLw0g("%8s", binaryString), ' ', '0', false, 4, (Object) null);
        }
        ivfTYNl = strArr;
        String[] strArr2 = zDWsfFRp;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = strArr2[i11] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = zDWsfFRp;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            strArr3[i15 | 8] = strArr3[i14] + '|' + strArr3[i13] + "|PADDED";
        }
        int length = zDWsfFRp.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = zDWsfFRp;
            if (strArr4[i16] == null) {
                strArr4[i16] = ivfTYNl[i16];
            }
        }
    }

    public final String aXYSYCVY(int i10) {
        String[] strArr = eLbhX59K;
        return i10 < strArr.length ? strArr[i10] : Hq.Lx1jI.qLLw0g("0x%02x", Integer.valueOf(i10));
    }

    public final String eLbhX59K(boolean z10, int i10, int i11, int i12, int i13) {
        return Hq.Lx1jI.qLLw0g("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), aXYSYCVY(i12), eszJ2B0a(i12, i13));
    }

    public final String eszJ2B0a(int i10, int i11) {
        String str;
        if (i11 == 0) {
            return "";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4 || i10 == 6) {
                return i11 == 1 ? "ACK" : ivfTYNl[i11];
            }
            if (i10 != 7 && i10 != 8) {
                String[] strArr = zDWsfFRp;
                if (i11 < strArr.length) {
                    str = strArr[i11];
                    Intrinsics.checkNotNull(str);
                } else {
                    str = ivfTYNl[i11];
                }
                String str2 = str;
                if (i10 != 5 || (i11 & 4) == 0) {
                    return (i10 != 0 || (i11 & 32) == 0) ? str2 : StringsKt.replace$default(str2, "PRIORITY", "COMPRESSED", false, 4, (Object) null);
                }
                return StringsKt.replace$default(str2, "HEADERS", "PUSH_PROMISE", false, 4, (Object) null);
            }
        }
        return ivfTYNl[i11];
    }

    public final String zDWsfFRp(boolean z10, int i10, int i11, long j10) {
        return Hq.Lx1jI.qLLw0g("%s 0x%08x %5d %-13s %d", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), aXYSYCVY(8), Long.valueOf(j10));
    }
}
