package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends GU39Hcg {
    public static final Byte[] yxejkub = {(byte) 1, (byte) 2, (byte) 35, (byte) 8, (byte) 9, (byte) 38, (byte) 3, (byte) 126, (byte) 11};
    public boolean q1ORKN;
    public int qLLw0g;
    public Lx1jI rjljd6i;
    public boolean uTIfLNK0;
    public String uYRSwDm;
    public byte[] zPJpxWz;

    public VI3TfJlk(byte b10, byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 3);
        this.qLLw0g = 1;
        this.q1ORKN = false;
        this.uTIfLNK0 = false;
        this.rjljd6i = new Lx1jI(yxejkub);
        this.qLLw0g = 3 & (b10 >> 1);
        if ((b10 & 1) == 1) {
            this.q1ORKN = true;
        }
        if ((b10 & 8) == 8) {
            this.uTIfLNK0 = true;
        }
        Tt.MY3jR mY3jR = new Tt.MY3jR(new ByteArrayInputStream(bArr));
        DataInputStream dataInputStream = new DataInputStream(mY3jR);
        this.uYRSwDm = N1vNRFSd.eszJ2B0a(dataInputStream);
        if (this.qLLw0g > 0) {
            this.eLbhX59K = dataInputStream.readUnsignedShort();
        }
        this.rjljd6i.eszJ2B0a(dataInputStream);
        byte[] bArr2 = new byte[bArr.length - mY3jR.eszJ2B0a()];
        this.zPJpxWz = bArr2;
        dataInputStream.readFully(bArr2);
        dataInputStream.close();
    }

    public Rt.RFQ3AA8 eImdmIyv() {
        return new Rt.RFQ3AA8(this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.rjljd6i);
    }

    public void eTQUrp(Rt.RFQ3AA8 rfq3aa8) {
        this.zPJpxWz = rfq3aa8.aXYSYCVY();
        this.qLLw0g = rfq3aa8.zDWsfFRp();
        this.uTIfLNK0 = rfq3aa8.ivfTYNl();
        this.q1ORKN = rfq3aa8.osx7Pl0E();
    }

    @Override // St.GU39Hcg, Rt.LNd998w
    public int eszJ2B0a() {
        byte[] bArr = this.zPJpxWz;
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    public String mK94T() {
        return this.uYRSwDm;
    }

    @Override // St.JmXmcSi
    public Lx1jI mTWLV() {
        return this.rjljd6i;
    }

    public void nyeBEo(String str) {
        this.uYRSwDm = str;
    }

    @Override // St.JmXmcSi
    public boolean oyaOvpOs() {
        return true;
    }

    @Override // St.JmXmcSi
    public byte[] rtsRj() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            String str = this.uYRSwDm;
            if (str != null) {
                N1vNRFSd.aXYSYCVY(dataOutputStream, str);
            } else {
                N1vNRFSd.aXYSYCVY(dataOutputStream, "");
            }
            if (this.qLLw0g > 0) {
                dataOutputStream.writeShort(this.eLbhX59K);
            }
            dataOutputStream.write(this.rjljd6i.aXYSYCVY());
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(this.zPJpxWz.length, 20);
        for (int i10 = 0; i10 < iMin; i10++) {
            String hexString = Integer.toHexString(this.zPJpxWz[i10]);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb2.append(hexString);
        }
        try {
            str = new String(this.zPJpxWz, 0, iMin, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            str = "?";
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("MqttPublish [");
        sb3.append(", qos=");
        sb3.append(this.qLLw0g);
        if (this.qLLw0g > 0) {
            sb3.append(", messageId=");
            sb3.append(this.eLbhX59K);
        }
        sb3.append(", retained=");
        sb3.append(this.q1ORKN);
        sb3.append(", duplicate=");
        sb3.append(this.osx7Pl0E);
        sb3.append(", topic=");
        sb3.append(this.uYRSwDm);
        sb3.append(", payload=[hex=");
        sb3.append((CharSequence) sb2);
        sb3.append(", utf8=");
        sb3.append(str);
        sb3.append(", length=");
        sb3.append(this.zPJpxWz.length);
        sb3.append("]");
        sb3.append(", properties=");
        sb3.append(this.rjljd6i.toString());
        return sb3.toString();
    }

    @Override // St.JmXmcSi
    public byte uYRSwDm() {
        byte b10 = (byte) (this.qLLw0g << 1);
        if (this.q1ORKN) {
            b10 = (byte) (b10 | 1);
        }
        return (this.uTIfLNK0 || this.osx7Pl0E) ? (byte) (b10 | 8) : b10;
    }

    @Override // St.JmXmcSi
    public byte[] yxejkub() {
        return this.zPJpxWz;
    }
}
