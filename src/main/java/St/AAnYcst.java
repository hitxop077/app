package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends JmXmcSi {
    public Lx1jI rjljd6i;
    public static final int[] zPJpxWz = {0, 24, 25};
    public static final Byte[] qLLw0g = {(byte) 21, (byte) 22, (byte) 31, (byte) 38};

    public AAnYcst(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 15);
        this.rjljd6i = new Lx1jI(qLLw0g);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        int unsignedByte = dataInputStream.readUnsignedByte();
        this.ivfTYNl = unsignedByte;
        c1pvtY(unsignedByte, zPJpxWz);
        this.rjljd6i.eszJ2B0a(dataInputStream);
        dataInputStream.close();
    }

    public int eImdmIyv() {
        return this.ivfTYNl;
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
            dataOutputStream.writeByte(this.ivfTYNl);
            dataOutputStream.write(this.rjljd6i.aXYSYCVY());
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttAuth [returnCode=" + this.ivfTYNl + ", properties=" + this.rjljd6i + "]";
    }

    @Override // St.JmXmcSi
    public byte uYRSwDm() {
        return (byte) 1;
    }
}
