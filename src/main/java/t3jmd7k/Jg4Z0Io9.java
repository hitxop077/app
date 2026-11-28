package t3jmd7k;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Jg4Z0Io9 {
    public static void aXYSYCVY(MediaFormat mediaFormat, tbabm.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 != null) {
            zDWsfFRp(mediaFormat, "color-transfer", rfq3aa8.gmzPK);
            zDWsfFRp(mediaFormat, "color-standard", rfq3aa8.njNibPNp);
            zDWsfFRp(mediaFormat, "color-range", rfq3aa8.vo5p9AUA);
            eszJ2B0a(mediaFormat, "hdr-static-info", rfq3aa8.zYD7SXW6);
        }
    }

    public static void eLbhX59K(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    public static void eszJ2B0a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void ivfTYNl(MediaFormat mediaFormat, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            StringBuilder sb2 = new StringBuilder(15);
            sb2.append("csd-");
            sb2.append(i10);
            mediaFormat.setByteBuffer(sb2.toString(), ByteBuffer.wrap((byte[]) list.get(i10)));
        }
    }

    public static void zDWsfFRp(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }
}
