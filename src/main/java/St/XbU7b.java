package St;

import easypay.manager.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b extends JmXmcSi {
    public int rjljd6i;
    public Lx1jI zPJpxWz;
    public static final int[] qLLw0g = {0, 4, 128, 129, 130, 131, 135, 137, 139, 141, 142, 143, 144, 147, 148, Constants.ACTION_CAPTCHA_VIEWER, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, Constants.ACTION_PASSWORD_VIEWER, Constants.ACTION_UID_VIEWER, Constants.ACTION_REMOVE_NB_LAYOUT, Constants.ACTION_PASSWORD_FOUND, Constants.ACTION_START_NB_OTP, Constants.ACTION_DELAY_PASSWORD_FOUND, Constants.ACTION_SAVE_CUST_ID, Constants.ACTION_INCORRECT_OTP, Constants.ACTION_NB_NEXT_BTN_CLICKED, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, Constants.ACTION_NB_WV_LOGIN_CLICKED, 162};
    public static final Byte[] q1ORKN = {(byte) 17, (byte) 28, (byte) 31, (byte) 38};

    public XbU7b(byte[] bArr) throws IOException, Rt.AAnYcst {
        super((byte) 14);
        this.rjljd6i = 0;
        this.zPJpxWz = new Lx1jI(q1ORKN);
        Tt.MY3jR mY3jR = new Tt.MY3jR(new ByteArrayInputStream(bArr));
        DataInputStream dataInputStream = new DataInputStream(mY3jR);
        if (bArr.length - mY3jR.eszJ2B0a() >= 1) {
            int unsignedByte = dataInputStream.readUnsignedByte();
            this.rjljd6i = unsignedByte;
            c1pvtY(unsignedByte, qLLw0g);
        }
        if (((long) bArr.length) - ((long) mY3jR.eszJ2B0a()) >= 2) {
            this.zPJpxWz.eszJ2B0a(dataInputStream);
        }
        dataInputStream.close();
    }

    public int eImdmIyv() {
        return this.rjljd6i;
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
            dataOutputStream.writeByte(this.rjljd6i);
            byte[] bArrAXYSYCVY = this.zPJpxWz.aXYSYCVY();
            if (bArrAXYSYCVY.length != 0) {
                dataOutputStream.write(bArrAXYSYCVY);
                dataOutputStream.flush();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    @Override // St.JmXmcSi
    public String toString() {
        return "MqttDisconnect [returnCode=" + this.rjljd6i + ", properties=" + this.zPJpxWz + "]";
    }

    @Override // St.JmXmcSi
    public byte uYRSwDm() {
        return (byte) 0;
    }

    public XbU7b(int i10, Lx1jI lx1jI) throws Rt.AAnYcst {
        super((byte) 14);
        this.rjljd6i = 0;
        c1pvtY(i10, qLLw0g);
        this.rjljd6i = i10;
        if (lx1jI != null) {
            this.zPJpxWz = lx1jI;
        } else {
            this.zPJpxWz = new Lx1jI();
        }
        this.zPJpxWz.wtGiK9b(q1ORKN);
    }
}
