package St;

import easypay.manager.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends MY3jR {
    public Lx1jI rjljd6i;
    public static final int[] zPJpxWz = {0, 16, 128, 131, 135, 144, 145, Constants.ACTION_PASSWORD_VIEWER, Constants.ACTION_REMOVE_NB_LAYOUT};
    public static final Byte[] qLLw0g = {(byte) 31, (byte) 38};

    public SFMiYa(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 5);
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
        return "MqttPubRec [returnCode=" + this.ivfTYNl + ", properties=" + this.rjljd6i + "]";
    }

    public SFMiYa(int i10, int i11, Lx1jI lx1jI) throws Rt.AAnYcst {
        super((byte) 5);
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
