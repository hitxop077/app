package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends JmXmcSi {
    public int jAM6dcNA;
    public String mTWLV;
    public int oyaOvpOs;
    public String q1ORKN;
    public byte qLLw0g;
    public byte[] rJCQt16;
    public Lx1jI rjljd6i;
    public String rtsRj;
    public boolean uTIfLNK0;
    public boolean uYRSwDm;
    public Rt.RFQ3AA8 yxejkub;
    public Lx1jI zPJpxWz;
    public static final Byte[] n84TFkA9 = {(byte) 17, (byte) 24, (byte) 33, (byte) 39, (byte) 34, (byte) 25, (byte) 23, (byte) 38, (byte) 21, (byte) 22};
    public static final Byte[] bsO5Vo = {(byte) 24, (byte) 1, (byte) 2, (byte) 8, (byte) 9, (byte) 38, (byte) 3};

    public LNd998w(byte b10, byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 1);
        this.oyaOvpOs = 5;
        this.qLLw0g = b10;
        this.rjljd6i = new Lx1jI(n84TFkA9);
        this.zPJpxWz = new Lx1jI(bsO5Vo);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        if (!N1vNRFSd.eszJ2B0a(dataInputStream).equalsIgnoreCase("MQTT")) {
            throw new W7Cnq5(W7Cnq5.PACKET_CONNECT_ERROR_UNSUPPORTED_PROTOCOL_NAME);
        }
        byte b11 = dataInputStream.readByte();
        this.oyaOvpOs = b11;
        if (b11 != 5) {
            throw new W7Cnq5(W7Cnq5.PACKET_CONNECT_ERROR_UNSUPPORTED_PROTOCOL_VERSION);
        }
        byte b12 = dataInputStream.readByte();
        boolean z10 = (b12 & 1) != 0;
        this.uTIfLNK0 = z10;
        this.uYRSwDm = (b12 & 2) != 0;
        boolean z11 = (b12 & 4) != 0;
        int i10 = (b12 >> 3) & 3;
        boolean z12 = (b12 & 32) != 0;
        boolean z13 = (b12 & 64) != 0;
        boolean z14 = (b12 & ByteCompanionObject.MIN_VALUE) != 0;
        if (z10) {
            throw new W7Cnq5(W7Cnq5.PACKET_CONNECT_ERROR_INVALID_RESERVE_FLAG);
        }
        this.jAM6dcNA = dataInputStream.readUnsignedShort();
        this.rjljd6i.eszJ2B0a(dataInputStream);
        this.q1ORKN = N1vNRFSd.eszJ2B0a(dataInputStream);
        if (z11) {
            this.zPJpxWz.eszJ2B0a(dataInputStream);
            if (i10 == 3) {
                throw new W7Cnq5(W7Cnq5.PACKET_CONNECT_ERROR_INVALID_WILL_QOS);
            }
            this.rtsRj = N1vNRFSd.eszJ2B0a(dataInputStream);
            int i11 = dataInputStream.readShort();
            byte[] bArr2 = new byte[i11];
            dataInputStream.read(bArr2, 0, i11);
            Rt.RFQ3AA8 rfq3aa8 = new Rt.RFQ3AA8(bArr2);
            this.yxejkub = rfq3aa8;
            rfq3aa8.zPJpxWz(i10);
            this.yxejkub.qLLw0g(z12);
        }
        if (z14) {
            this.mTWLV = N1vNRFSd.eszJ2B0a(dataInputStream);
        }
        if (z13) {
            int i12 = dataInputStream.readShort();
            byte[] bArr3 = new byte[i12];
            this.rJCQt16 = bArr3;
            dataInputStream.read(bArr3, 0, i12);
        }
        dataInputStream.close();
    }

    public void eImdmIyv(byte[] bArr) {
        this.rJCQt16 = bArr;
    }

    public void eTQUrp(String str) {
        this.rtsRj = str;
    }

    public void mK94T(String str) {
        this.mTWLV = str;
    }

    @Override // St.JmXmcSi
    public Lx1jI mTWLV() {
        return this.rjljd6i;
    }

    public void nyeBEo(Rt.RFQ3AA8 rfq3aa8) {
        this.yxejkub = rfq3aa8;
    }

    @Override // St.JmXmcSi
    public boolean oyaOvpOs() {
        return false;
    }

    @Override // St.JmXmcSi
    public String q1ORKN() {
        return "Con";
    }

    @Override // St.JmXmcSi
    public byte[] rtsRj() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            N1vNRFSd.aXYSYCVY(dataOutputStream, "MQTT");
            dataOutputStream.write(this.oyaOvpOs);
            byte bZDWsfFRp = this.uYRSwDm ? (byte) 2 : (byte) 0;
            Rt.RFQ3AA8 rfq3aa8 = this.yxejkub;
            if (rfq3aa8 != null) {
                bZDWsfFRp = (byte) (((byte) (bZDWsfFRp | 4)) | (rfq3aa8.zDWsfFRp() << 3));
                if (this.yxejkub.osx7Pl0E()) {
                    bZDWsfFRp = (byte) (bZDWsfFRp | 32);
                }
            }
            if (this.mTWLV != null) {
                bZDWsfFRp = (byte) (bZDWsfFRp | ByteCompanionObject.MIN_VALUE);
            }
            if (this.rJCQt16 != null) {
                bZDWsfFRp = (byte) (bZDWsfFRp | 64);
            }
            dataOutputStream.write(bZDWsfFRp);
            dataOutputStream.writeShort(this.jAM6dcNA);
            dataOutputStream.write(this.rjljd6i.aXYSYCVY());
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttConnect [properties=" + this.rjljd6i + ", willProperties=" + this.zPJpxWz + ", info=" + ((int) this.qLLw0g) + ", clientId=" + this.q1ORKN + ", reservedByte=" + this.uTIfLNK0 + ", cleanStart=" + this.uYRSwDm + ", willMessage=" + this.yxejkub + ", userName=" + this.mTWLV + ", password=" + Arrays.toString(this.rJCQt16) + ", keepAliveInterval=" + this.jAM6dcNA + ", willDestination=" + this.rtsRj + ", mqttVersion=" + this.oyaOvpOs + "]";
    }

    @Override // St.JmXmcSi
    public byte uYRSwDm() {
        return (byte) 0;
    }

    @Override // St.JmXmcSi
    public byte[] yxejkub() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            N1vNRFSd.aXYSYCVY(dataOutputStream, this.q1ORKN);
            if (this.yxejkub != null) {
                dataOutputStream.write(this.zPJpxWz.aXYSYCVY());
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.rtsRj);
                dataOutputStream.writeShort(this.yxejkub.aXYSYCVY().length);
                dataOutputStream.write(this.yxejkub.aXYSYCVY());
            }
            String str = this.mTWLV;
            if (str != null) {
                N1vNRFSd.aXYSYCVY(dataOutputStream, str);
            }
            byte[] bArr = this.rJCQt16;
            if (bArr != null) {
                dataOutputStream.writeShort(bArr.length);
                dataOutputStream.write(this.rJCQt16);
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    public LNd998w(String str, int i10, boolean z10, int i11, Lx1jI lx1jI, Lx1jI lx1jI2) {
        super((byte) 1);
        this.q1ORKN = str;
        this.oyaOvpOs = i10;
        this.uYRSwDm = z10;
        this.jAM6dcNA = i11;
        if (lx1jI != null) {
            this.rjljd6i = lx1jI;
        } else {
            this.rjljd6i = new Lx1jI();
        }
        this.rjljd6i.wtGiK9b(n84TFkA9);
        this.zPJpxWz = lx1jI2;
        lx1jI2.wtGiK9b(bsO5Vo);
    }
}
