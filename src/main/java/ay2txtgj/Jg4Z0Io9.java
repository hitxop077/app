package ay2txtgj;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 implements SFMiYa {
    public final List aXYSYCVY = new ArrayList();
    public SFMiYa dUI84;
    public final SFMiYa eLbhX59K;
    public final Context eszJ2B0a;
    public SFMiYa ivfTYNl;
    public SFMiYa oZ7qYn;
    public SFMiYa osx7Pl0E;
    public SFMiYa qLLw0g;
    public SFMiYa rjljd6i;
    public SFMiYa zDWsfFRp;
    public SFMiYa zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SFMiYa.MY3jR {
        public final SFMiYa.MY3jR aXYSYCVY;
        public I1KGSb0S eLbhX59K;
        public final Context eszJ2B0a;

        public MY3jR(Context context) {
            this(context, new XR9Xco.AAnYcst());
        }

        @Override // ay2txtgj.SFMiYa.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Jg4Z0Io9 eszJ2B0a() {
            Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.eszJ2B0a, this.aXYSYCVY.eszJ2B0a());
            I1KGSb0S i1KGSb0S = this.eLbhX59K;
            if (i1KGSb0S != null) {
                jg4Z0Io9.zDWsfFRp(i1KGSb0S);
            }
            return jg4Z0Io9;
        }

        public MY3jR(Context context, SFMiYa.MY3jR mY3jR) {
            this.eszJ2B0a = context.getApplicationContext();
            this.aXYSYCVY = mY3jR;
        }
    }

    public Jg4Z0Io9(Context context, SFMiYa sFMiYa) {
        this.eszJ2B0a = context.getApplicationContext();
        this.eLbhX59K = (SFMiYa) t3jmd7k.MY3jR.ivfTYNl(sFMiYa);
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) {
        t3jmd7k.MY3jR.osx7Pl0E(this.qLLw0g == null);
        String scheme = nUIvmoc.eszJ2B0a.getScheme();
        if (YcaGN.rCZ0V(nUIvmoc.eszJ2B0a)) {
            String path = nUIvmoc.eszJ2B0a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.qLLw0g = rtsRj();
            } else {
                this.qLLw0g = mTWLV();
            }
        } else if ("asset".equals(scheme)) {
            this.qLLw0g = mTWLV();
        } else if ("content".equals(scheme)) {
            this.qLLw0g = rJCQt16();
        } else if ("rtmp".equals(scheme)) {
            this.qLLw0g = n84TFkA9();
        } else if ("udp".equals(scheme)) {
            this.qLLw0g = bsO5Vo();
        } else if ("data".equals(scheme)) {
            this.qLLw0g = jAM6dcNA();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.qLLw0g = oyaOvpOs();
        } else {
            this.qLLw0g = this.eLbhX59K;
        }
        return this.qLLw0g.aXYSYCVY(nUIvmoc);
    }

    public final SFMiYa bsO5Vo() {
        if (this.oZ7qYn == null) {
            UjGBKKw ujGBKKw = new UjGBKKw();
            this.oZ7qYn = ujGBKKw;
            yxejkub(ujGBKKw);
        }
        return this.oZ7qYn;
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        SFMiYa sFMiYa = this.qLLw0g;
        if (sFMiYa != null) {
            try {
                sFMiYa.close();
            } finally {
                this.qLLw0g = null;
            }
        }
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        SFMiYa sFMiYa = this.qLLw0g;
        if (sFMiYa == null) {
            return null;
        }
        return sFMiYa.dUI84();
    }

    @Override // ay2txtgj.SFMiYa
    public Map eLbhX59K() {
        SFMiYa sFMiYa = this.qLLw0g;
        return sFMiYa == null ? Collections.EMPTY_MAP : sFMiYa.eLbhX59K();
    }

    public final SFMiYa jAM6dcNA() {
        if (this.rjljd6i == null) {
            VVpVRy vVpVRy = new VVpVRy();
            this.rjljd6i = vVpVRy;
            yxejkub(vVpVRy);
        }
        return this.rjljd6i;
    }

    public final SFMiYa mTWLV() {
        if (this.ivfTYNl == null) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.eszJ2B0a);
            this.ivfTYNl = rfq3aa8;
            yxejkub(rfq3aa8);
        }
        return this.ivfTYNl;
    }

    public final SFMiYa n84TFkA9() {
        if (this.dUI84 == null) {
            try {
                SFMiYa sFMiYa = (SFMiYa) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.dUI84 = sFMiYa;
                yxejkub(sFMiYa);
            } catch (ClassNotFoundException unused) {
                t3jmd7k.O5Z56VT6.rjljd6i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.dUI84 == null) {
                this.dUI84 = this.eLbhX59K;
            }
        }
        return this.dUI84;
    }

    public final SFMiYa oyaOvpOs() {
        if (this.zPJpxWz == null) {
            ZKBAd zKBAd = new ZKBAd(this.eszJ2B0a);
            this.zPJpxWz = zKBAd;
            yxejkub(zKBAd);
        }
        return this.zPJpxWz;
    }

    public final SFMiYa rJCQt16() {
        if (this.osx7Pl0E == null) {
            Lx1jI lx1jI = new Lx1jI(this.eszJ2B0a);
            this.osx7Pl0E = lx1jI;
            yxejkub(lx1jI);
        }
        return this.osx7Pl0E;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) {
        return ((SFMiYa) t3jmd7k.MY3jR.ivfTYNl(this.qLLw0g)).read(bArr, i10, i11);
    }

    public final SFMiYa rtsRj() {
        if (this.zDWsfFRp == null) {
            IMpOqqn iMpOqqn = new IMpOqqn();
            this.zDWsfFRp = iMpOqqn;
            yxejkub(iMpOqqn);
        }
        return this.zDWsfFRp;
    }

    public final void sMxPLer(SFMiYa sFMiYa, I1KGSb0S i1KGSb0S) {
        if (sFMiYa != null) {
            sFMiYa.zDWsfFRp(i1KGSb0S);
        }
    }

    public final void yxejkub(SFMiYa sFMiYa) {
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            sFMiYa.zDWsfFRp((I1KGSb0S) this.aXYSYCVY.get(i10));
        }
    }

    @Override // ay2txtgj.SFMiYa
    public void zDWsfFRp(I1KGSb0S i1KGSb0S) {
        t3jmd7k.MY3jR.ivfTYNl(i1KGSb0S);
        this.eLbhX59K.zDWsfFRp(i1KGSb0S);
        this.aXYSYCVY.add(i1KGSb0S);
        sMxPLer(this.zDWsfFRp, i1KGSb0S);
        sMxPLer(this.ivfTYNl, i1KGSb0S);
        sMxPLer(this.osx7Pl0E, i1KGSb0S);
        sMxPLer(this.dUI84, i1KGSb0S);
        sMxPLer(this.oZ7qYn, i1KGSb0S);
        sMxPLer(this.rjljd6i, i1KGSb0S);
        sMxPLer(this.zPJpxWz, i1KGSb0S);
    }
}
