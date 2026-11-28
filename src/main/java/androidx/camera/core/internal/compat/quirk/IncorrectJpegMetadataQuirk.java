package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.LNd998w;
import androidx.camera.core.impl.S104V;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IncorrectJpegMetadataQuirk implements S104V {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("A24", "BEYOND0", "BEYOND2"));

    public static boolean qLLw0g() {
        return rjljd6i();
    }

    public static boolean rjljd6i() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && eszJ2B0a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    public final boolean dUI84(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & UByte.MAX_VALUE) << 8) | (bArr[i10 + 3] & UByte.MAX_VALUE)) + 2;
        }
        return false;
    }

    public final int oZ7qYn(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    public byte[] zPJpxWz(LNd998w lNd998w) {
        int iOZ7qYn = 0;
        ByteBuffer byteBufferZDWsfFRp = lNd998w.pv6OM()[0].zDWsfFRp();
        byte[] bArr = new byte[byteBufferZDWsfFRp.capacity()];
        byteBufferZDWsfFRp.rewind();
        byteBufferZDWsfFRp.get(bArr);
        return (dUI84(bArr) || (iOZ7qYn = oZ7qYn(bArr)) != -1) ? Arrays.copyOfRange(bArr, iOZ7qYn, byteBufferZDWsfFRp.limit()) : bArr;
    }
}
