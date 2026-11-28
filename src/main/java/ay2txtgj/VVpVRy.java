package ay2txtgj;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.IGWlX;
import java.net.URLDecoder;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends XbU7b {
    public int dUI84;
    public NUIvmoc ivfTYNl;
    public int oZ7qYn;
    public byte[] osx7Pl0E;

    public VVpVRy() {
        super(false);
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws U080F, IGWlX {
        rJCQt16(nUIvmoc);
        this.ivfTYNl = nUIvmoc;
        Uri uri = nUIvmoc.eszJ2B0a;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        t3jmd7k.MY3jR.aXYSYCVY(zEquals, strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "));
        String[] strArrOG3PNj = YcaGN.oG3PNj(uri.getSchemeSpecificPart(), ",");
        if (strArrOG3PNj.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 23);
            sb2.append("Unexpected URI format: ");
            sb2.append(strValueOf2);
            throw IGWlX.createForMalformedDataOfUnknownType(sb2.toString(), null);
        }
        String str = strArrOG3PNj[1];
        if (strArrOG3PNj[0].contains(";base64")) {
            try {
                this.osx7Pl0E = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                String strValueOf3 = String.valueOf(str);
                throw IGWlX.createForMalformedDataOfUnknownType(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e10);
            }
        } else {
            this.osx7Pl0E = YcaGN.oFBLnx7(URLDecoder.decode(str, com.google.common.base.N1vNRFSd.eszJ2B0a.name()));
        }
        long j10 = nUIvmoc.dUI84;
        byte[] bArr = this.osx7Pl0E;
        if (j10 > bArr.length) {
            this.osx7Pl0E = null;
            throw new U080F(2008);
        }
        int i10 = (int) j10;
        this.dUI84 = i10;
        int length = bArr.length - i10;
        this.oZ7qYn = length;
        long j11 = nUIvmoc.oZ7qYn;
        if (j11 != -1) {
            this.oZ7qYn = (int) Math.min(length, j11);
        }
        jAM6dcNA(nUIvmoc);
        long j12 = nUIvmoc.oZ7qYn;
        return j12 != -1 ? j12 : this.oZ7qYn;
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        if (this.osx7Pl0E != null) {
            this.osx7Pl0E = null;
            mTWLV();
        }
        this.ivfTYNl = null;
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        NUIvmoc nUIvmoc = this.ivfTYNl;
        if (nUIvmoc != null) {
            return nUIvmoc.eszJ2B0a;
        }
        return null;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.oZ7qYn;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(YcaGN.zPJpxWz(this.osx7Pl0E), this.dUI84, bArr, i10, iMin);
        this.dUI84 += iMin;
        this.oZ7qYn -= iMin;
        yxejkub(iMin);
        return iMin;
    }
}
