package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends MY3jR {
    public Lx1jI rjljd6i;
    public static final int[] zPJpxWz = {0, 17, 128, 131, 135, 143, 145};
    public static final Byte[] qLLw0g = {(byte) 31, (byte) 38};

    public O5Z56VT6(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 11);
        this.rjljd6i = new Lx1jI(qLLw0g);
        Tt.MY3jR mY3jR = new Tt.MY3jR(new ByteArrayInputStream(bArr));
        DataInputStream dataInputStream = new DataInputStream(mY3jR);
        this.eLbhX59K = dataInputStream.readUnsignedShort();
        this.rjljd6i.eszJ2B0a(dataInputStream);
        int length = bArr.length - mY3jR.eszJ2B0a();
        this.zDWsfFRp = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            this.zDWsfFRp[i10] = dataInputStream.readUnsignedByte();
            c1pvtY(this.zDWsfFRp[i10], zPJpxWz);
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
            dataOutputStream.write(this.rjljd6i.aXYSYCVY());
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttUnsubAck [returnCodes=" + Arrays.toString(this.zDWsfFRp) + ", properties=" + this.rjljd6i + "]";
    }

    @Override // St.JmXmcSi
    public byte[] yxejkub() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            for (int i10 : this.zDWsfFRp) {
                dataOutputStream.writeByte(i10);
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }
}
