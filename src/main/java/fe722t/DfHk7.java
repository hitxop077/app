package fe722t;

import app.metrics.analytics.NativeSignal;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DfHk7 {
    public static byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10 % bArr2.length]);
        }
        return bArr3;
    }

    public final UhFXwfhx eszJ2B0a(String str, String str2, boolean z10) {
        if (str.length() > 0) {
            UhFXwfhx.qLLw0g = aXYSYCVY(str.getBytes(Charsets.UTF_8), UhFXwfhx.zPJpxWz);
        } else {
            byte[] bArr = UhFXwfhx.qLLw0g;
            str = bArr == null ? null : new String(aXYSYCVY(bArr, UhFXwfhx.zPJpxWz), Charsets.UTF_8);
            if (str == null) {
                str = NativeSignal.eszJ2B0a.kfpb();
                DfHk7 dfHk7 = UhFXwfhx.oZ7qYn;
                UhFXwfhx.qLLw0g = aXYSYCVY(str.getBytes(Charsets.UTF_8), UhFXwfhx.zPJpxWz);
            }
        }
        if (str2.length() > 0) {
            NativeSignal.eszJ2B0a.nsyd(str2);
        }
        if (z10) {
            try {
                NativeSignal.eszJ2B0a.xqrv(true);
            } catch (Throwable unused) {
            }
        }
        UhFXwfhx uhFXwfhx = UhFXwfhx.rjljd6i;
        if (uhFXwfhx == null) {
            synchronized (this) {
                uhFXwfhx = UhFXwfhx.rjljd6i;
                if (uhFXwfhx == null) {
                    uhFXwfhx = new UhFXwfhx(str);
                    UhFXwfhx.rjljd6i = uhFXwfhx;
                }
            }
        }
        return uhFXwfhx;
    }
}
