package It;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class HicDZW {
    public SocketFactory eTQUrp;
    public Map jdF33N;
    public String mTWLV;
    public byte[] rJCQt16;
    public String[] eszJ2B0a = null;
    public boolean aXYSYCVY = false;
    public int eLbhX59K = 1;
    public int zDWsfFRp = 120;
    public boolean ivfTYNl = true;
    public int osx7Pl0E = 60;
    public int dUI84 = 30;
    public boolean oZ7qYn = true;
    public int rjljd6i = 128000;
    public boolean zPJpxWz = false;
    public St.Lx1jI qLLw0g = new St.Lx1jI();
    public int q1ORKN = 5;
    public boolean uTIfLNK0 = true;
    public String uYRSwDm = null;
    public Rt.RFQ3AA8 yxejkub = null;
    public Long jAM6dcNA = null;
    public Integer rtsRj = null;
    public Long oyaOvpOs = null;
    public Integer n84TFkA9 = null;
    public Boolean bsO5Vo = null;
    public Boolean sMxPLer = null;
    public List c1pvtY = null;
    public String eImdmIyv = null;
    public byte[] mK94T = null;
    public Properties nyeBEo = null;
    public HostnameVerifier wtGiK9b = null;
    public int gA0EO = 1;

    public int aXYSYCVY() {
        return this.dUI84;
    }

    public boolean bsO5Vo() {
        return this.zPJpxWz;
    }

    public void c1pvtY(int i10, int i11) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
    }

    public Long dUI84() {
        return this.oyaOvpOs;
    }

    public void eImdmIyv(boolean z10) {
        this.uTIfLNK0 = z10;
    }

    public Map eLbhX59K() {
        return this.jdF33N;
    }

    public void eTQUrp(Map map) {
        this.jdF33N = Collections.unmodifiableMap(map);
    }

    public void egsKh(String str) {
        this.mTWLV = str;
    }

    public St.Lx1jI eszJ2B0a() {
        St.Lx1jI lx1jI = new St.Lx1jI();
        lx1jI.eImdmIyv(this.jAM6dcNA);
        lx1jI.bsO5Vo(this.rtsRj);
        lx1jI.oyaOvpOs(this.oyaOvpOs);
        lx1jI.eTQUrp(this.n84TFkA9);
        lx1jI.c1pvtY(this.bsO5Vo);
        lx1jI.sMxPLer(this.sMxPLer);
        lx1jI.nyeBEo(this.c1pvtY);
        lx1jI.rtsRj(this.eImdmIyv);
        lx1jI.jAM6dcNA(this.mK94T);
        return lx1jI;
    }

    public void fk0tr(Integer num) {
        if (num != null && (num.intValue() == 0 || num.intValue() > 65535)) {
            throw new IllegalArgumentException();
        }
        this.rtsRj = num;
    }

    public void gA0EO(byte[] bArr) {
        this.rJCQt16 = bArr;
    }

    public int ivfTYNl() {
        return this.osx7Pl0E;
    }

    public St.Lx1jI jAM6dcNA() {
        return this.qLLw0g;
    }

    public void jdF33N(Long l10) {
        this.oyaOvpOs = l10;
    }

    public void mK94T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        this.dUI84 = i10;
    }

    public String mTWLV() {
        return this.uYRSwDm;
    }

    public boolean n84TFkA9() {
        return this.oZ7qYn;
    }

    public void nyeBEo(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        this.osx7Pl0E = i10;
    }

    public int oZ7qYn() {
        return this.q1ORKN;
    }

    public int osx7Pl0E() {
        return this.rjljd6i;
    }

    public boolean oyaOvpOs() {
        return this.uTIfLNK0;
    }

    public String[] q1ORKN() {
        return this.eszJ2B0a;
    }

    public Properties qLLw0g() {
        return this.nyeBEo;
    }

    public Rt.RFQ3AA8 rJCQt16() {
        return this.yxejkub;
    }

    public byte[] rjljd6i() {
        return this.rJCQt16;
    }

    public boolean rtsRj() {
        return this.aXYSYCVY;
    }

    public void sMxPLer(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public String toString() {
        return Ot.MY3jR.eszJ2B0a(zDWsfFRp(), "Connection options");
    }

    public SocketFactory uTIfLNK0() {
        return this.eTQUrp;
    }

    public Integer uYRSwDm() {
        return this.n84TFkA9;
    }

    public void wtGiK9b(int i10) {
        this.rjljd6i = i10;
    }

    public String yxejkub() {
        return this.mTWLV;
    }

    public void z3luKc(Long l10) {
        this.jAM6dcNA = l10;
    }

    public Properties zDWsfFRp() {
        Properties properties = new Properties();
        properties.put("MqttVersion", Integer.valueOf(oZ7qYn()));
        properties.put("CleanStart", Boolean.valueOf(oyaOvpOs()));
        properties.put("ConTimeout", Integer.valueOf(aXYSYCVY()));
        properties.put("KeepAliveInterval", Integer.valueOf(ivfTYNl()));
        properties.put("UserName", yxejkub() == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : yxejkub());
        properties.put("WillDestination", mTWLV() == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : mTWLV());
        if (uTIfLNK0() == null) {
            properties.put("SocketFactory", SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        } else {
            properties.put("SocketFactory", uTIfLNK0());
        }
        if (qLLw0g() == null) {
            properties.put("SSLProperties", SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            return properties;
        }
        properties.put("SSLProperties", qLLw0g());
        return properties;
    }

    public HostnameVerifier zPJpxWz() {
        return this.wtGiK9b;
    }
}
