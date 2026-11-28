package St;

import Jk.lHPv.dmEsJK;
import com.paytm.network.utils.ErrorUtility;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class JmXmcSi {
    public static final String[] dUI84 = {"reserved", "CONNECT", "CONNACK", "PUBLISH", "PUBACK", "PUBREC", "PUBREL", "PUBCOMP", "SUBSCRIBE", "SUBACK", "UNSUBSCRIBE", "UNSUBACK", "PINGREQ", dmEsJK.fZTrpP, "DISCONNECT", ErrorUtility.AUTH};
    public static final byte[] oZ7qYn;
    public byte eszJ2B0a;
    public Lx1jI aXYSYCVY = new Lx1jI();
    public int[] zDWsfFRp = null;
    public int ivfTYNl = -1;
    public boolean osx7Pl0E = false;
    public int eLbhX59K = 0;

    public JmXmcSi(byte b10) {
        this.eszJ2B0a = b10;
    }

    public static JmXmcSi dUI84(Rt.LNd998w lNd998w) {
        byte[] bArrOsx7Pl0E = lNd998w.osx7Pl0E();
        if (bArrOsx7Pl0E == null) {
            bArrOsx7Pl0E = new byte[0];
        }
        return oZ7qYn(new Tt.AAnYcst(lNd998w.aXYSYCVY(), lNd998w.zDWsfFRp(), lNd998w.eLbhX59K(), bArrOsx7Pl0E, lNd998w.ivfTYNl(), lNd998w.eszJ2B0a()));
    }

    public static JmXmcSi oZ7qYn(InputStream inputStream) throws Rt.AAnYcst {
        try {
            Tt.MY3jR mY3jR = new Tt.MY3jR(inputStream);
            DataInputStream dataInputStream = new DataInputStream(mY3jR);
            int unsignedByte = dataInputStream.readUnsignedByte();
            byte b10 = (byte) (unsignedByte >> 4);
            byte b11 = (byte) (unsignedByte & 15);
            long jEszJ2B0a = (((long) mY3jR.eszJ2B0a()) + ((long) N1vNRFSd.osx7Pl0E(dataInputStream).eszJ2B0a())) - ((long) mY3jR.eszJ2B0a());
            byte[] bArr = new byte[0];
            if (jEszJ2B0a > 0) {
                int i10 = (int) jEszJ2B0a;
                byte[] bArr2 = new byte[i10];
                dataInputStream.readFully(bArr2, 0, i10);
                bArr = bArr2;
            }
            switch (b10) {
                case 1:
                    return new LNd998w(b11, bArr);
                case 2:
                    return new RFQ3AA8(bArr);
                case 3:
                    return new VI3TfJlk(b11, bArr);
                case 4:
                    return new Bv3FS(bArr);
                case 5:
                    return new SFMiYa(bArr);
                case 6:
                    return new U080F(bArr);
                case 7:
                    return new VVpVRy(bArr);
                case 8:
                    return new NUIvmoc(bArr);
                case 9:
                    return new Gyx10a(bArr);
                case 10:
                    return new AXWzg4r(bArr);
                case 11:
                    return new O5Z56VT6(bArr);
                case 12:
                    return new HicDZW();
                case 13:
                    return new JQAVH();
                case 14:
                    return new XbU7b(bArr);
                case 15:
                    return new AAnYcst(bArr);
                default:
                    throw Rt.MY3jR.eszJ2B0a(50002);
            }
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    public static JmXmcSi rjljd6i(byte[] bArr) {
        return oZ7qYn(new ByteArrayInputStream(bArr));
    }

    public static void sMxPLer(byte b10, byte b11) throws Rt.AAnYcst {
        if (b10 == 3) {
            return;
        }
        if (b10 > 15) {
            throw new IllegalArgumentException("Unrecognised Message Type.");
        }
        if (b11 != oZ7qYn[b10]) {
            throw new Rt.AAnYcst(50002);
        }
    }

    public static byte[] zPJpxWz(int i10) {
        long j10 = i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        do {
            byte b10 = (byte) (j10 % 128);
            j10 /= 128;
            if (j10 > 0) {
                b10 = (byte) (b10 | ByteCompanionObject.MIN_VALUE);
            }
            byteArrayOutputStream.write(b10);
            i11++;
            if (j10 <= 0) {
                break;
            }
        } while (i11 < 4);
        return byteArrayOutputStream.toByteArray();
    }

    public void bsO5Vo(int i10) {
        this.eLbhX59K = i10;
    }

    public void c1pvtY(int i10, int[] iArr) throws Rt.AAnYcst {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return;
            }
        }
        throw new Rt.AAnYcst(50001);
    }

    public byte jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public Lx1jI mTWLV() {
        return this.aXYSYCVY;
    }

    public void n84TFkA9(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public boolean oyaOvpOs() {
        return true;
    }

    public String q1ORKN() {
        return Integer.toString(uTIfLNK0());
    }

    public byte[] qLLw0g() {
        try {
            int iJAM6dcNA = ((jAM6dcNA() & 15) << 4) ^ (uYRSwDm() & 15);
            byte[] bArrRtsRj = rtsRj();
            int length = bArrRtsRj.length + yxejkub().length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(iJAM6dcNA);
            dataOutputStream.write(zPJpxWz(length));
            dataOutputStream.write(bArrRtsRj);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    public int[] rJCQt16() {
        int[] iArr = this.zDWsfFRp;
        if (iArr != null) {
            return iArr;
        }
        int i10 = this.ivfTYNl;
        if (i10 != -1) {
            return new int[]{i10};
        }
        return null;
    }

    public abstract byte[] rtsRj();

    public String toString() {
        return dUI84[this.eszJ2B0a];
    }

    public int uTIfLNK0() {
        return this.eLbhX59K;
    }

    public abstract byte uYRSwDm();

    public byte[] yxejkub() {
        return new byte[0];
    }

    static {
        byte[] bArr = new byte[16];
        bArr[6] = 2;
        bArr[8] = 2;
        bArr[10] = 2;
        oZ7qYn = bArr;
    }
}
