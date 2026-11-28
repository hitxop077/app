package muq3905x;

import android.content.Context;
import com.google.android.exoplayer2.HUx1xD;
import com.google.android.exoplayer2.LzHtV;
import com.google.common.collect.UhFXwfhx;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a implements IMpOqqn.MY3jR {
    public final MY3jR aXYSYCVY;
    public long dUI84;
    public IMpOqqn.MY3jR eLbhX59K;
    public final ay2txtgj.SFMiYa.MY3jR eszJ2B0a;
    public long ivfTYNl;
    public float oZ7qYn;
    public long osx7Pl0E;
    public float rjljd6i;
    public ay2txtgj.ItX6BnZf zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final l1vhbl.VVpVRy aXYSYCVY;
        public ay2txtgj.ItX6BnZf dUI84;
        public final ay2txtgj.SFMiYa.MY3jR eszJ2B0a;
        public zy642j.Gyx10a osx7Pl0E;
        public final Map eLbhX59K = new HashMap();
        public final Set zDWsfFRp = new HashSet();
        public final Map ivfTYNl = new HashMap();

        public MY3jR(ay2txtgj.SFMiYa.MY3jR mY3jR, l1vhbl.VVpVRy vVpVRy) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = vVpVRy;
        }

        public static /* synthetic */ IMpOqqn.MY3jR aXYSYCVY(MY3jR mY3jR) {
            return new O0DWnU.AAnYcst(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x007e  */
        public final com.google.common.base.RkdvoZ dUI84(int i10) {
            com.google.common.base.RkdvoZ rkdvoZ;
            if (this.eLbhX59K.containsKey(Integer.valueOf(i10))) {
                return (com.google.common.base.RkdvoZ) this.eLbhX59K.get(Integer.valueOf(i10));
            }
            com.google.common.base.RkdvoZ rkdvoZ2 = null;
            try {
                if (i10 == 0) {
                    final Class<? extends U> clsAsSubclass = Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(IMpOqqn.MY3jR.class);
                    rkdvoZ = new com.google.common.base.RkdvoZ() { // from class: muq3905x.Bv3FS
                        @Override // com.google.common.base.RkdvoZ
                        public final Object get() {
                            return Gyx10a.zPJpxWz(clsAsSubclass, this.njNibPNp.eszJ2B0a);
                        }
                    };
                } else if (i10 == 1) {
                    final Class<? extends U> clsAsSubclass2 = Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(IMpOqqn.MY3jR.class);
                    rkdvoZ = new com.google.common.base.RkdvoZ() { // from class: muq3905x.VVpVRy
                        @Override // com.google.common.base.RkdvoZ
                        public final Object get() {
                            return Gyx10a.zPJpxWz(clsAsSubclass2, this.njNibPNp.eszJ2B0a);
                        }
                    };
                } else {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            final Class<? extends U> clsAsSubclass3 = Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(IMpOqqn.MY3jR.class);
                            rkdvoZ = new com.google.common.base.RkdvoZ() { // from class: muq3905x.U080F
                                @Override // com.google.common.base.RkdvoZ
                                public final Object get() {
                                    return Gyx10a.rjljd6i(clsAsSubclass3);
                                }
                            };
                        } else if (i10 == 4) {
                            rkdvoZ2 = new com.google.common.base.RkdvoZ() { // from class: muq3905x.VI3TfJlk
                                @Override // com.google.common.base.RkdvoZ
                                public final Object get() {
                                    return Gyx10a.MY3jR.aXYSYCVY(this.njNibPNp);
                                }
                            };
                        }
                        this.eLbhX59K.put(Integer.valueOf(i10), rkdvoZ2);
                        if (rkdvoZ2 != null) {
                            this.zDWsfFRp.add(Integer.valueOf(i10));
                        }
                        return rkdvoZ2;
                    }
                    final Class<? extends U> clsAsSubclass4 = Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(IMpOqqn.MY3jR.class);
                    rkdvoZ = new com.google.common.base.RkdvoZ() { // from class: muq3905x.SFMiYa
                        @Override // com.google.common.base.RkdvoZ
                        public final Object get() {
                            return Gyx10a.zPJpxWz(clsAsSubclass4, this.njNibPNp.eszJ2B0a);
                        }
                    };
                }
                rkdvoZ2 = rkdvoZ;
            } catch (ClassNotFoundException unused) {
            }
            this.eLbhX59K.put(Integer.valueOf(i10), rkdvoZ2);
            if (rkdvoZ2 != null) {
                this.zDWsfFRp.add(Integer.valueOf(i10));
            }
            return rkdvoZ2;
        }

        public void oZ7qYn(zy642j.Gyx10a gyx10a) {
            this.osx7Pl0E = gyx10a;
            Iterator it2 = this.ivfTYNl.values().iterator();
            while (it2.hasNext()) {
                ((IMpOqqn.MY3jR) it2.next()).eszJ2B0a(gyx10a);
            }
        }

        public IMpOqqn.MY3jR osx7Pl0E(int i10) {
            IMpOqqn.MY3jR mY3jR = (IMpOqqn.MY3jR) this.ivfTYNl.get(Integer.valueOf(i10));
            if (mY3jR != null) {
                return mY3jR;
            }
            com.google.common.base.RkdvoZ rkdvoZDUI84 = dUI84(i10);
            if (rkdvoZDUI84 == null) {
                return null;
            }
            IMpOqqn.MY3jR mY3jR2 = (IMpOqqn.MY3jR) rkdvoZDUI84.get();
            zy642j.Gyx10a gyx10a = this.osx7Pl0E;
            if (gyx10a != null) {
                mY3jR2.eszJ2B0a(gyx10a);
            }
            ay2txtgj.ItX6BnZf itX6BnZf = this.dUI84;
            if (itX6BnZf != null) {
                mY3jR2.aXYSYCVY(itX6BnZf);
            }
            this.ivfTYNl.put(Integer.valueOf(i10), mY3jR2);
            return mY3jR2;
        }

        public void rjljd6i(ay2txtgj.ItX6BnZf itX6BnZf) {
            this.dUI84 = itX6BnZf;
            Iterator it2 = this.ivfTYNl.values().iterator();
            while (it2.hasNext()) {
                ((IMpOqqn.MY3jR) it2.next()).aXYSYCVY(itX6BnZf);
            }
        }
    }

    public Gyx10a(Context context, l1vhbl.VVpVRy vVpVRy) {
        this(new ay2txtgj.Jg4Z0Io9.MY3jR(context), vVpVRy);
    }

    public static IMpOqqn dUI84(HUx1xD hUx1xD, IMpOqqn iMpOqqn) {
        HUx1xD.LNd998w lNd998w = hUx1xD.fdmP9GD;
        long j10 = lNd998w.njNibPNp;
        if (j10 == 0 && lNd998w.vo5p9AUA == Long.MIN_VALUE && !lNd998w.zYD7SXW6) {
            return iMpOqqn;
        }
        long jAsrpyB = t3jmd7k.YcaGN.asrpyB(j10);
        long jAsrpyB2 = t3jmd7k.YcaGN.asrpyB(hUx1xD.fdmP9GD.vo5p9AUA);
        HUx1xD.LNd998w lNd998w2 = hUx1xD.fdmP9GD;
        return new N1vNRFSd(iMpOqqn, jAsrpyB, jAsrpyB2, !lNd998w2.xINpNt2d, lNd998w2.gmzPK, lNd998w2.zYD7SXW6);
    }

    public static IMpOqqn.MY3jR rjljd6i(Class cls) {
        try {
            return (IMpOqqn.MY3jR) cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] zDWsfFRp(LzHtV lzHtV) {
        ce98vs.JQAVH jqavh = ce98vs.JQAVH.eszJ2B0a;
        return new l1vhbl.GU39Hcg[]{jqavh.aXYSYCVY(lzHtV) ? new ce98vs.Lx1jI(jqavh.eLbhX59K(lzHtV), lzHtV) : new AAnYcst(lzHtV)};
    }

    public static IMpOqqn.MY3jR zPJpxWz(Class cls, ay2txtgj.SFMiYa.MY3jR mY3jR) {
        try {
            return (IMpOqqn.MY3jR) cls.getConstructor(ay2txtgj.SFMiYa.MY3jR.class).newInstance(mY3jR);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // muq3905x.IMpOqqn.MY3jR
    public IMpOqqn eLbhX59K(HUx1xD hUx1xD) {
        t3jmd7k.MY3jR.ivfTYNl(hUx1xD.vo5p9AUA);
        String scheme = hUx1xD.vo5p9AUA.eszJ2B0a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((IMpOqqn.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).eLbhX59K(hUx1xD);
        }
        HUx1xD.GU39Hcg gU39Hcg = hUx1xD.vo5p9AUA;
        int iCn2fu = t3jmd7k.YcaGN.cn2fu(gU39Hcg.eszJ2B0a, gU39Hcg.aXYSYCVY);
        IMpOqqn.MY3jR mY3jROsx7Pl0E = this.aXYSYCVY.osx7Pl0E(iCn2fu);
        StringBuilder sb2 = new StringBuilder(68);
        sb2.append("No suitable media source factory found for content type: ");
        sb2.append(iCn2fu);
        t3jmd7k.MY3jR.rjljd6i(mY3jROsx7Pl0E, sb2.toString());
        HUx1xD.W7Cnq5.MY3jR mY3jRAXYSYCVY = hUx1xD.zYD7SXW6.aXYSYCVY();
        if (hUx1xD.zYD7SXW6.njNibPNp == -9223372036854775807L) {
            mY3jRAXYSYCVY.qLLw0g(this.ivfTYNl);
        }
        if (hUx1xD.zYD7SXW6.zYD7SXW6 == -3.4028235E38f) {
            mY3jRAXYSYCVY.zPJpxWz(this.oZ7qYn);
        }
        if (hUx1xD.zYD7SXW6.xINpNt2d == -3.4028235E38f) {
            mY3jRAXYSYCVY.oZ7qYn(this.rjljd6i);
        }
        if (hUx1xD.zYD7SXW6.vo5p9AUA == -9223372036854775807L) {
            mY3jRAXYSYCVY.rjljd6i(this.osx7Pl0E);
        }
        if (hUx1xD.zYD7SXW6.gmzPK == -9223372036854775807L) {
            mY3jRAXYSYCVY.dUI84(this.dUI84);
        }
        HUx1xD.W7Cnq5 w7Cnq5Osx7Pl0E = mY3jRAXYSYCVY.osx7Pl0E();
        if (!w7Cnq5Osx7Pl0E.equals(hUx1xD.zYD7SXW6)) {
            hUx1xD = hUx1xD.aXYSYCVY().eLbhX59K(w7Cnq5Osx7Pl0E).eszJ2B0a();
        }
        IMpOqqn iMpOqqnELbhX59K = mY3jROsx7Pl0E.eLbhX59K(hUx1xD);
        UhFXwfhx uhFXwfhx = ((HUx1xD.GU39Hcg) t3jmd7k.YcaGN.zPJpxWz(hUx1xD.vo5p9AUA)).osx7Pl0E;
        if (!uhFXwfhx.isEmpty()) {
            IMpOqqn[] iMpOqqnArr = new IMpOqqn[uhFXwfhx.size() + 1];
            iMpOqqnArr[0] = iMpOqqnELbhX59K;
            for (int i10 = 0; i10 < uhFXwfhx.size(); i10++) {
                if (this.zPJpxWz) {
                    final LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().pXVfQS(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).aXYSYCVY).gOqrBax(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).eLbhX59K).zlPyDfl(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).zDWsfFRp).htsFy(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).ivfTYNl).yiLiUsMh(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).osx7Pl0E).rrOpSI(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).dUI84).gA0EO();
                    iMpOqqnArr[i10 + 1] = new O0DWnU.AAnYcst(this.eszJ2B0a, new l1vhbl.VVpVRy() { // from class: muq3905x.Lx1jI
                        @Override // l1vhbl.VVpVRy
                        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
                            return Gyx10a.zDWsfFRp(lzHtVGA0EO);
                        }
                    }).aXYSYCVY(this.zDWsfFRp).eLbhX59K(HUx1xD.ivfTYNl(((HUx1xD.Lx1jI) uhFXwfhx.get(i10)).eszJ2B0a.toString()));
                } else {
                    iMpOqqnArr[i10 + 1] = new AL02fFI.AAnYcst(this.eszJ2B0a).aXYSYCVY(this.zDWsfFRp).eszJ2B0a((HUx1xD.Lx1jI) uhFXwfhx.get(i10), -9223372036854775807L);
                }
            }
            iMpOqqnELbhX59K = new AfGFIA(iMpOqqnArr);
        }
        return oZ7qYn(hUx1xD, dUI84(hUx1xD, iMpOqqnELbhX59K));
    }

    public final IMpOqqn oZ7qYn(HUx1xD hUx1xD, IMpOqqn iMpOqqn) {
        t3jmd7k.MY3jR.ivfTYNl(hUx1xD.vo5p9AUA);
        hUx1xD.vo5p9AUA.getClass();
        return iMpOqqn;
    }

    @Override // muq3905x.IMpOqqn.MY3jR
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public Gyx10a aXYSYCVY(ay2txtgj.ItX6BnZf itX6BnZf) {
        this.zDWsfFRp = itX6BnZf;
        this.aXYSYCVY.rjljd6i(itX6BnZf);
        return this;
    }

    @Override // muq3905x.IMpOqqn.MY3jR
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public Gyx10a eszJ2B0a(zy642j.Gyx10a gyx10a) {
        this.aXYSYCVY.oZ7qYn(gyx10a);
        return this;
    }

    public Gyx10a(ay2txtgj.SFMiYa.MY3jR mY3jR, l1vhbl.VVpVRy vVpVRy) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = new MY3jR(mY3jR, vVpVRy);
        this.ivfTYNl = -9223372036854775807L;
        this.osx7Pl0E = -9223372036854775807L;
        this.dUI84 = -9223372036854775807L;
        this.oZ7qYn = -3.4028235E38f;
        this.rjljd6i = -3.4028235E38f;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements l1vhbl.GU39Hcg {
        public final LzHtV eszJ2B0a;

        public AAnYcst(LzHtV lzHtV) {
            this.eszJ2B0a = lzHtV;
        }

        @Override // l1vhbl.GU39Hcg
        public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
            l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(0, 3);
            jqavh.osx7Pl0E(new l1vhbl.XR9Xco.AAnYcst(-9223372036854775807L));
            jqavh.uYRSwDm();
            lksRT6RJCQt16.aXYSYCVY(this.eszJ2B0a.aXYSYCVY().pXVfQS("text/x-unknown").ceTXybVl(this.eszJ2B0a.ca3iT).gA0EO());
        }

        @Override // l1vhbl.GU39Hcg
        public int ivfTYNl(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
            return hicDZW.eszJ2B0a(IntCompanionObject.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // l1vhbl.GU39Hcg
        public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
            return true;
        }

        @Override // l1vhbl.GU39Hcg
        public void release() {
        }

        @Override // l1vhbl.GU39Hcg
        public void eszJ2B0a(long j10, long j11) {
        }
    }
}
