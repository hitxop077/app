package Pt;

import Jt.VI3TfJlk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.util.Map;
import javax.net.SocketFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends VI3TfJlk {
    public static final String mTWLV = "Pt.W7Cnq5";
    public Kt.MY3jR oZ7qYn;
    public PipedInputStream q1ORKN;
    public int qLLw0g;
    public String rjljd6i;
    public HicDZW uTIfLNK0;
    public Map uYRSwDm;
    public ByteArrayOutputStream yxejkub;
    public String zPJpxWz;

    public W7Cnq5(SocketFactory socketFactory, String str, String str2, int i10, String str3) {
        super(socketFactory, str2, i10, str3);
        this.oZ7qYn = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", mTWLV);
        this.yxejkub = new AAnYcst(this);
        this.rjljd6i = str;
        this.zPJpxWz = str2;
        this.qLLw0g = i10;
        this.q1ORKN = new PipedInputStream();
        this.oZ7qYn.setResourceName(str3);
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public String aXYSYCVY() {
        return "ws://" + this.zPJpxWz + SFMiYa.COLON + this.qLLw0g;
    }

    public void dUI84(Map map) {
        this.uYRSwDm = map;
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public InputStream eLbhX59K() {
        return this.q1ORKN;
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public OutputStream eszJ2B0a() {
        return this.yxejkub;
    }

    public InputStream ivfTYNl() {
        return super.eLbhX59K();
    }

    public OutputStream osx7Pl0E() {
        return super.eszJ2B0a();
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public void start() throws IOException, Rt.AAnYcst {
        super.start();
        new XbU7b(ivfTYNl(), osx7Pl0E(), this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.uYRSwDm).aXYSYCVY();
        HicDZW hicDZW = new HicDZW(ivfTYNl(), this.q1ORKN);
        this.uTIfLNK0 = hicDZW;
        hicDZW.aXYSYCVY("webSocketReceiver");
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public void stop() throws IOException {
        osx7Pl0E().write(new LNd998w((byte) 8, true, "1000".getBytes()).zDWsfFRp());
        osx7Pl0E().flush();
        HicDZW hicDZW = this.uTIfLNK0;
        if (hicDZW != null) {
            hicDZW.eLbhX59K();
        }
        super.stop();
    }
}
