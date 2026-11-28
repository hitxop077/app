package St;

import easypay.manager.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import net.one97.paytm.scannpay.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends MY3jR {
    public boolean rjljd6i;
    public Lx1jI zPJpxWz;
    public static final int[] qLLw0g = {0, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, BR.view, BR.viewModel, 144, Constants.ACTION_CAPTCHA_VIEWER, Constants.ACTION_PASSWORD_VIEWER, Constants.ACTION_PASSWORD_FOUND, Constants.ACTION_DELAY_PASSWORD_FOUND, Constants.ACTION_SAVE_CUST_ID, Constants.ACTION_NB_NEXT_BTN_CLICKED};
    public static final Byte[] q1ORKN = {(byte) 17, (byte) 33, (byte) 36, (byte) 37, (byte) 39, (byte) 18, (byte) 34, (byte) 40, (byte) 41, (byte) 42, (byte) 19, (byte) 26, (byte) 28, (byte) 21, (byte) 22, (byte) 31, (byte) 38};

    public RFQ3AA8(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 2);
        this.zPJpxWz = new Lx1jI(q1ORKN);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        this.rjljd6i = (dataInputStream.readUnsignedByte() & 1) == 1;
        int unsignedByte = dataInputStream.readUnsignedByte();
        this.ivfTYNl = unsignedByte;
        c1pvtY(unsignedByte, qLLw0g);
        this.zPJpxWz.eszJ2B0a(dataInputStream);
        dataInputStream.close();
    }

    public int eImdmIyv() {
        return this.ivfTYNl;
    }

    @Override // St.JmXmcSi
    public Lx1jI mTWLV() {
        return this.zPJpxWz;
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
            dataOutputStream.write(this.rjljd6i ? (byte) 1 : (byte) 0);
            dataOutputStream.write((byte) this.ivfTYNl);
            dataOutputStream.write(this.zPJpxWz.aXYSYCVY());
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttConnAck [returnCode=" + this.ivfTYNl + ", sessionPresent=" + this.rjljd6i + ", properties=" + this.zPJpxWz + "]";
    }
}
