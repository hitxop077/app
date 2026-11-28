package org.bouncycastle.openpgp;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ZKBAd {

    public static class MY3jR extends BufferedInputStream {
        public MY3jR(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
        public synchronized int available() {
            int iAvailable;
            iAvailable = super.available();
            if (iAvailable < 0) {
                iAvailable = IntCompanionObject.MAX_VALUE;
            }
            return iAvailable;
        }
    }

    public static InputStream aXYSYCVY(InputStream inputStream) throws IOException {
        if (!inputStream.markSupported()) {
            inputStream = new MY3jR(inputStream);
        }
        inputStream.mark(60);
        int i10 = inputStream.read();
        if ((i10 & 128) != 0) {
            inputStream.reset();
            return inputStream;
        }
        if (!eLbhX59K(i10)) {
            inputStream.reset();
            return new p754yr.MY3jR(inputStream);
        }
        byte[] bArr = new byte[60];
        bArr[0] = (byte) i10;
        int i11 = 1;
        int i12 = 1;
        while (i11 != 60) {
            int i13 = inputStream.read();
            if (i13 < 0) {
                break;
            }
            if (!eLbhX59K(i13)) {
                inputStream.reset();
                return new p754yr.MY3jR(inputStream);
            }
            if (i13 != 10 && i13 != 13) {
                bArr[i12] = (byte) i13;
                i12++;
            }
            i11++;
        }
        inputStream.reset();
        if (i11 < 4) {
            return new p754yr.MY3jR(inputStream);
        }
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, 0, bArr2, 0, 8);
        try {
            return (xt.MY3jR.aXYSYCVY(bArr2)[0] & ByteCompanionObject.MIN_VALUE) != 0 ? new p754yr.MY3jR(inputStream, false) : new p754yr.MY3jR(inputStream);
        } catch (xt.RFQ3AA8 e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public static boolean eLbhX59K(int i10) {
        if (i10 >= 65 && i10 <= 90) {
            return true;
        }
        if (i10 < 97 || i10 > 122) {
            return (i10 >= 48 && i10 <= 57) || i10 == 43 || i10 == 47 || i10 == 13 || i10 == 10;
        }
        return true;
    }

    public static p754yr.XR9Xco[] eszJ2B0a(byte[] bArr) throws XbU7b {
        try {
            p211gr.AliKj1I aliKj1IEgsKh = p211gr.AliKj1I.egsKh(bArr);
            return new p754yr.XR9Xco[]{new p754yr.XR9Xco(p211gr.VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(0)).ceTXybVl()), new p754yr.XR9Xco(p211gr.VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(1)).ceTXybVl())};
        } catch (RuntimeException e10) {
            throw new XbU7b("exception decoding signature", e10);
        }
    }

    public static byte[] zDWsfFRp(int i10, SecureRandom secureRandom) throws XbU7b {
        int i11 = 192;
        switch (i10) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 7:
            case 11:
                i11 = 128;
                break;
            case 2:
            case 8:
            case 12:
                break;
            case 6:
                i11 = 64;
                break;
            case 9:
            case 10:
            case 13:
                i11 = 256;
                break;
            default:
                throw new XbU7b("unknown symmetric algorithm: " + i10);
        }
        byte[] bArr = new byte[(i11 + 7) / 8];
        secureRandom.nextBytes(bArr);
        return bArr;
    }
}
