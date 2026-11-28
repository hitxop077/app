package Qt;

import Jt.Lx1jI;
import St.JmXmcSi;
import St.W7Cnq5;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends OutputStream implements AutoCloseable {
    public static final String zYD7SXW6 = "Qt.AAnYcst";
    public BufferedOutputStream gmzPK;
    public Kt.MY3jR njNibPNp = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", zYD7SXW6);
    public Lx1jI vo5p9AUA;

    public AAnYcst(Lx1jI lx1jI, OutputStream outputStream, String str) {
        this.vo5p9AUA = lx1jI;
        this.gmzPK = new BufferedOutputStream(outputStream);
        this.njNibPNp.setResourceName(str);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.gmzPK.close();
    }

    public void eszJ2B0a(JmXmcSi jmXmcSi) throws IOException, Rt.AAnYcst {
        byte[] bArrQLLw0g = jmXmcSi.qLLw0g();
        byte[] bArrYxejkub = jmXmcSi.yxejkub();
        if (this.vo5p9AUA.eLbhX59K() != null && bArrQLLw0g.length + bArrYxejkub.length > this.vo5p9AUA.eLbhX59K().longValue()) {
            throw Rt.MY3jR.eszJ2B0a(W7Cnq5.PACKET_CONNECT_ERROR_INVALID_RESERVE_FLAG);
        }
        int i10 = 0;
        this.gmzPK.write(bArrQLLw0g, 0, bArrQLLw0g.length);
        this.vo5p9AUA.eszJ2B0a(bArrQLLw0g.length);
        while (i10 < bArrYxejkub.length) {
            int iMin = Math.min(RedirectTrail.MAX_SERIALIZED_LEN, bArrYxejkub.length - i10);
            this.gmzPK.write(bArrYxejkub, i10, iMin);
            i10 += RedirectTrail.MAX_SERIALIZED_LEN;
            this.vo5p9AUA.eszJ2B0a(iMin);
        }
        this.njNibPNp.fine(zYD7SXW6, SFMiYa.WRITE, "529", new Object[]{jmXmcSi});
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.gmzPK.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.gmzPK.write(bArr);
        this.vo5p9AUA.eszJ2B0a(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.gmzPK.write(bArr, i10, i11);
        this.vo5p9AUA.eszJ2B0a(i11);
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.gmzPK.write(i10);
    }
}
