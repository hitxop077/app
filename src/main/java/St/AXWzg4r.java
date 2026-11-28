package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r extends GU39Hcg {
    public static final Byte[] qLLw0g = {(byte) 38};
    public String[] rjljd6i;
    public Lx1jI zPJpxWz;

    public AXWzg4r(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 10);
        this.zPJpxWz = new Lx1jI(qLLw0g);
        Tt.MY3jR mY3jR = new Tt.MY3jR(new ByteArrayInputStream(bArr));
        DataInputStream dataInputStream = new DataInputStream(mY3jR);
        this.eLbhX59K = dataInputStream.readUnsignedShort();
        this.zPJpxWz.eszJ2B0a(dataInputStream);
        ArrayList arrayList = new ArrayList();
        while (mY3jR.eszJ2B0a() < bArr.length) {
            arrayList.add(N1vNRFSd.eszJ2B0a(dataInputStream));
        }
        this.rjljd6i = (String[]) arrayList.toArray(new String[arrayList.size()]);
        dataInputStream.close();
    }

    @Override // St.JmXmcSi
    public Lx1jI mTWLV() {
        return this.zPJpxWz;
    }

    @Override // St.JmXmcSi
    public byte[] rtsRj() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeShort(this.eLbhX59K);
            dataOutputStream.write(this.zPJpxWz.aXYSYCVY());
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttUnsubscribe [topics=" + Arrays.toString(this.rjljd6i) + ", properties=" + this.zPJpxWz + "]";
    }

    @Override // St.JmXmcSi
    public byte uYRSwDm() {
        return (byte) ((this.osx7Pl0E ? 8 : 0) | 2);
    }

    @Override // St.JmXmcSi
    public byte[] yxejkub() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            for (String str : this.rjljd6i) {
                N1vNRFSd.aXYSYCVY(dataOutputStream, str);
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }
}
