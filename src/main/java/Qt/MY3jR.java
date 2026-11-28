package Qt;

import Jt.Lx1jI;
import St.JmXmcSi;
import St.N1vNRFSd;
import St.W7Cnq5;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends InputStream implements AutoCloseable {
    public static final String pz7TsV = "Qt.MY3jR";
    public int fdmP9GD;
    public DataInputStream gmzPK;
    public Lx1jI vo5p9AUA;
    public byte[] vskcqLTQ;
    public Kt.MY3jR njNibPNp = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", pz7TsV);
    public ByteArrayOutputStream zYD7SXW6 = new ByteArrayOutputStream();
    public int xINpNt2d = -1;

    public MY3jR(Lx1jI lx1jI, InputStream inputStream, String str) {
        this.vo5p9AUA = lx1jI;
        this.gmzPK = new DataInputStream(inputStream);
        this.njNibPNp.setResourceName(str);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.gmzPK.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.gmzPK.close();
    }

    public final void eszJ2B0a() throws IOException {
        int size = this.zYD7SXW6.size();
        int i10 = this.fdmP9GD;
        int i11 = size + i10;
        int i12 = this.xINpNt2d - i10;
        if (i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i13 = 0;
        while (i13 < i12) {
            try {
                int i14 = this.gmzPK.read(this.vskcqLTQ, i11 + i13, i12 - i13);
                if (i14 < 0) {
                    throw new EOFException();
                }
                this.vo5p9AUA.zDWsfFRp(i14);
                i13 += i14;
            } catch (SocketTimeoutException e10) {
                this.fdmP9GD += i13;
                throw e10;
            }
        }
    }

    public JmXmcSi ivfTYNl() throws IOException, Rt.AAnYcst {
        try {
            if (this.xINpNt2d < 0) {
                this.zYD7SXW6.reset();
                byte b10 = this.gmzPK.readByte();
                this.vo5p9AUA.zDWsfFRp(1);
                byte b11 = (byte) ((b10 >>> 4) & 15);
                if (b11 < 1 || b11 > 15) {
                    throw Rt.MY3jR.eszJ2B0a(32108);
                }
                JmXmcSi.sMxPLer(b11, (byte) (b10 & 15));
                this.xINpNt2d = N1vNRFSd.osx7Pl0E(this.gmzPK).eszJ2B0a();
                this.zYD7SXW6.write(b10);
                this.zYD7SXW6.write(JmXmcSi.zPJpxWz(this.xINpNt2d));
                this.vskcqLTQ = new byte[this.zYD7SXW6.size() + this.xINpNt2d];
                if (this.vo5p9AUA.aXYSYCVY() != null && this.zYD7SXW6.size() + this.xINpNt2d > this.vo5p9AUA.aXYSYCVY().longValue()) {
                    throw Rt.MY3jR.eszJ2B0a(W7Cnq5.PACKET_CONNECT_ERROR_UNSUPPORTED_PROTOCOL_VERSION);
                }
                this.fdmP9GD = 0;
            }
            if (this.xINpNt2d < 0) {
                return null;
            }
            eszJ2B0a();
            this.xINpNt2d = -1;
            byte[] byteArray = this.zYD7SXW6.toByteArray();
            System.arraycopy(byteArray, 0, this.vskcqLTQ, 0, byteArray.length);
            JmXmcSi jmXmcSiRjljd6i = JmXmcSi.rjljd6i(this.vskcqLTQ);
            this.njNibPNp.fine(pz7TsV, "readMqttWireMessage", "530", new Object[]{jmXmcSiRjljd6i});
            return jmXmcSiRjljd6i;
        } catch (SocketTimeoutException unused) {
            return null;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        return this.gmzPK.read();
    }
}
