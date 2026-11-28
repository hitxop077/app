package fshvj5bu;

import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w {
    public final IncorrectJpegMetadataQuirk eszJ2B0a;

    public LNd998w(DuA2vx duA2vx) {
        this.eszJ2B0a = (IncorrectJpegMetadataQuirk) duA2vx.aXYSYCVY(IncorrectJpegMetadataQuirk.class);
    }

    public byte[] eszJ2B0a(androidx.camera.core.LNd998w lNd998w) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.eszJ2B0a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.zPJpxWz(lNd998w);
        }
        ByteBuffer byteBufferZDWsfFRp = lNd998w.pv6OM()[0].zDWsfFRp();
        byte[] bArr = new byte[byteBufferZDWsfFRp.capacity()];
        byteBufferZDWsfFRp.rewind();
        byteBufferZDWsfFRp.get(bArr);
        return bArr;
    }
}
