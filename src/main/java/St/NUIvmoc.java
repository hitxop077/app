package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends GU39Hcg {
    public static final Byte[] qLLw0g = {(byte) 11, Byte.valueOf(ByteCompanionObject.MAX_VALUE), (byte) 38};
    public Lx1jI rjljd6i;
    public Rt.W7Cnq5[] zPJpxWz;

    public NUIvmoc(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 8);
        this.rjljd6i = new Lx1jI(qLLw0g);
        Tt.MY3jR mY3jR = new Tt.MY3jR(new ByteArrayInputStream(bArr));
        DataInputStream dataInputStream = new DataInputStream(mY3jR);
        this.eLbhX59K = dataInputStream.readUnsignedShort();
        this.rjljd6i.eszJ2B0a(dataInputStream);
        ArrayList arrayList = new ArrayList();
        while (mY3jR.eszJ2B0a() < bArr.length) {
            arrayList.add(eImdmIyv(N1vNRFSd.eszJ2B0a(dataInputStream), dataInputStream.readByte()));
        }
        this.zPJpxWz = (Rt.W7Cnq5[]) arrayList.toArray(new Rt.W7Cnq5[arrayList.size()]);
        dataInputStream.close();
    }

    public final Rt.W7Cnq5 eImdmIyv(String str, byte b10) {
        Rt.W7Cnq5 w7Cnq5 = new Rt.W7Cnq5(str);
        w7Cnq5.oZ7qYn(b10 & 3);
        w7Cnq5.dUI84((b10 & 4) != 0);
        w7Cnq5.rjljd6i((b10 & 8) != 0);
        w7Cnq5.zPJpxWz((b10 >> 4) & 3);
        return w7Cnq5;
    }

    public final byte[] mK94T(Rt.W7Cnq5 w7Cnq5) throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            N1vNRFSd.aXYSYCVY(dataOutputStream, w7Cnq5.zDWsfFRp());
            byte bAXYSYCVY = (byte) w7Cnq5.aXYSYCVY();
            if (w7Cnq5.ivfTYNl()) {
                bAXYSYCVY = (byte) (bAXYSYCVY | 4);
            }
            if (w7Cnq5.osx7Pl0E()) {
                bAXYSYCVY = (byte) (bAXYSYCVY | 8);
            }
            dataOutputStream.write((byte) ((w7Cnq5.eLbhX59K() << 4) | bAXYSYCVY));
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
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
        return "MqttSubscribe [properties=" + this.rjljd6i + ", subscriptions=" + Arrays.toString(this.zPJpxWz) + "]";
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
            for (Rt.W7Cnq5 w7Cnq5 : this.zPJpxWz) {
                dataOutputStream.write(mK94T(w7Cnq5));
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    public NUIvmoc(Rt.W7Cnq5[] w7Cnq5Arr, Lx1jI lx1jI) {
        super((byte) 8);
        this.zPJpxWz = w7Cnq5Arr;
        if (lx1jI != null) {
            this.rjljd6i = lx1jI;
        } else {
            this.rjljd6i = new Lx1jI();
        }
        this.rjljd6i.wtGiK9b(qLLw0g);
    }
}
