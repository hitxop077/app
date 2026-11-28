package Qs;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements wt.N1vNRFSd {
    public final SFMiYa gmzPK;
    public final int njNibPNp;
    public final W7Cnq5 vo5p9AUA;
    public final byte[][] zYD7SXW6;

    public VVpVRy(int i10, W7Cnq5 w7Cnq5, SFMiYa sFMiYa, byte[][] bArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = w7Cnq5;
        this.gmzPK = sFMiYa;
        this.zYD7SXW6 = bArr;
    }

    public static VVpVRy eszJ2B0a(Object obj) throws Throwable {
        if (obj instanceof VVpVRy) {
            return (VVpVRy) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i10 = dataInputStream.readInt();
            W7Cnq5 w7Cnq5EszJ2B0a = W7Cnq5.eszJ2B0a(obj);
            SFMiYa sFMiYaIvfTYNl = SFMiYa.ivfTYNl(dataInputStream.readInt());
            int iELbhX59K = sFMiYaIvfTYNl.eLbhX59K();
            byte[][] bArr = new byte[iELbhX59K][];
            for (int i11 = 0; i11 < iELbhX59K; i11++) {
                byte[] bArr2 = new byte[sFMiYaIvfTYNl.zDWsfFRp()];
                bArr[i11] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new VVpVRy(i10, w7Cnq5EszJ2B0a, sFMiYaIvfTYNl, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return eszJ2B0a(yt.AAnYcst.zDWsfFRp((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                VVpVRy vVpVRyEszJ2B0a = eszJ2B0a(dataInputStream3);
                dataInputStream3.close();
                return vVpVRyEszJ2B0a;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        if (this.njNibPNp != vVpVRy.njNibPNp) {
            return false;
        }
        W7Cnq5 w7Cnq5 = this.vo5p9AUA;
        if (w7Cnq5 == null ? vVpVRy.vo5p9AUA != null : !w7Cnq5.equals(vVpVRy.vo5p9AUA)) {
            return false;
        }
        SFMiYa sFMiYa = this.gmzPK;
        if (sFMiYa == null ? vVpVRy.gmzPK == null : sFMiYa.equals(vVpVRy.gmzPK)) {
            return Arrays.deepEquals(this.zYD7SXW6, vVpVRy.zYD7SXW6);
        }
        return false;
    }

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        return MY3jR.osx7Pl0E().rjljd6i(this.njNibPNp).zDWsfFRp(this.vo5p9AUA.getEncoded()).rjljd6i(this.gmzPK.osx7Pl0E()).ivfTYNl(this.zYD7SXW6).aXYSYCVY();
    }

    public int hashCode() {
        int i10 = this.njNibPNp * 31;
        W7Cnq5 w7Cnq5 = this.vo5p9AUA;
        int iHashCode = (i10 + (w7Cnq5 != null ? w7Cnq5.hashCode() : 0)) * 31;
        SFMiYa sFMiYa = this.gmzPK;
        return ((iHashCode + (sFMiYa != null ? sFMiYa.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.zYD7SXW6);
    }
}
