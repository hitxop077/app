package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class U080F extends GU39Hcg {
    public Lx1jI rjljd6i;
    public static final int[] zPJpxWz = {0, 146};
    public static final Byte[] qLLw0g = {(byte) 31, (byte) 38};

    public U080F(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 6);
        this.rjljd6i = new Lx1jI(qLLw0g);
        Tt.MY3jR mY3jR = new Tt.MY3jR(new ByteArrayInputStream(bArr));
        DataInputStream dataInputStream = new DataInputStream(mY3jR);
        this.eLbhX59K = dataInputStream.readUnsignedShort();
        long length = ((long) bArr.length) - ((long) mY3jR.eszJ2B0a());
        if (length >= 1) {
            int unsignedByte = dataInputStream.readUnsignedByte();
            this.ivfTYNl = unsignedByte;
            c1pvtY(unsignedByte, zPJpxWz);
        } else {
            this.ivfTYNl = 0;
        }
        if (length >= 4) {
            this.rjljd6i.eszJ2B0a(dataInputStream);
        }
        dataInputStream.close();
    }

    @Override // St.JmXmcSi
    public Lx1jI mTWLV() {
        return this.rjljd6i;
    }

    @Override // St.JmXmcSi
    public byte[] rtsRj() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeShort(this.eLbhX59K);
            byte[] bArrAXYSYCVY = this.rjljd6i.aXYSYCVY();
            int i10 = this.ivfTYNl;
            if (i10 != 0 && bArrAXYSYCVY.length == 1) {
                dataOutputStream.write((byte) i10);
            } else if (i10 != 0 || bArrAXYSYCVY.length > 1) {
                dataOutputStream.write((byte) i10);
                dataOutputStream.write(bArrAXYSYCVY);
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttPubRel [returnCode=" + this.ivfTYNl + ", properties=" + this.rjljd6i + "]";
    }

    @Override // St.JmXmcSi
    public byte uYRSwDm() {
        return (byte) ((this.osx7Pl0E ? 8 : 0) | 2);
    }

    public U080F(int i10, int i11, Lx1jI lx1jI) throws Rt.AAnYcst {
        super((byte) 6);
        c1pvtY(i10, zPJpxWz);
        this.ivfTYNl = i10;
        this.eLbhX59K = i11;
        if (lx1jI != null) {
            this.rjljd6i = lx1jI;
        } else {
            this.rjljd6i = new Lx1jI();
        }
        this.rjljd6i.wtGiK9b(qLLw0g);
    }
}
