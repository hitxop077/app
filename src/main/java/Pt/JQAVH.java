package Pt;

import Jt.SFMiYa;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends SFMiYa {
    public static final String c1pvtY = "Pt.JQAVH";
    public Map bsO5Vo;
    public HicDZW jAM6dcNA;
    public Kt.MY3jR mTWLV;
    public int n84TFkA9;
    public String oyaOvpOs;
    public PipedInputStream rJCQt16;
    public String rtsRj;
    public ByteArrayOutputStream sMxPLer;

    public JQAVH(SSLSocketFactory sSLSocketFactory, String str, String str2, int i10, String str3) {
        super(sSLSocketFactory, str2, i10, str3);
        this.mTWLV = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", c1pvtY);
        this.sMxPLer = new AAnYcst(this);
        this.rtsRj = str;
        this.oyaOvpOs = str2;
        this.n84TFkA9 = i10;
        this.rJCQt16 = new PipedInputStream();
        this.mTWLV.setResourceName(str3);
    }

    @Override // Jt.SFMiYa, Jt.VI3TfJlk, Jt.Bv3FS
    public String aXYSYCVY() {
        return "wss://" + this.oyaOvpOs + p497q7.SFMiYa.COLON + this.n84TFkA9;
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public InputStream eLbhX59K() {
        return this.rJCQt16;
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public OutputStream eszJ2B0a() {
        return this.sMxPLer;
    }

    public void qLLw0g(Map map) {
        this.bsO5Vo = map;
    }

    public InputStream rjljd6i() {
        return super.eLbhX59K();
    }

    @Override // Jt.SFMiYa, Jt.VI3TfJlk, Jt.Bv3FS
    public void start() throws IOException, Rt.AAnYcst {
        super.start();
        new XbU7b(super.eLbhX59K(), super.eszJ2B0a(), this.rtsRj, this.oyaOvpOs, this.n84TFkA9, this.bsO5Vo).aXYSYCVY();
        HicDZW hicDZW = new HicDZW(rjljd6i(), this.rJCQt16);
        this.jAM6dcNA = hicDZW;
        hicDZW.aXYSYCVY("WssSocketReceiver");
    }

    @Override // Jt.VI3TfJlk, Jt.Bv3FS
    public void stop() throws IOException {
        zPJpxWz().write(new LNd998w((byte) 8, true, "1000".getBytes()).zDWsfFRp());
        zPJpxWz().flush();
        HicDZW hicDZW = this.jAM6dcNA;
        if (hicDZW != null) {
            hicDZW.eLbhX59K();
        }
        super.stop();
    }

    public OutputStream zPJpxWz() {
        return super.eszJ2B0a();
    }
}
