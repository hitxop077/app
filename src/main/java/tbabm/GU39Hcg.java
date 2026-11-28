package tbabm;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.IMpOqqn;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.video.DummySurface;
import com.google.common.collect.UhFXwfhx;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import t3jmd7k.UvR31Td;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends caylqlz.VI3TfJlk {
    public static final int[] h8vFiYqL = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean nZssKt;
    public static boolean zJbzlQN;
    public int aYNvW;
    public int bHQIPFRl;
    public boolean baCZg;
    public boolean cVesuPTl;
    public final VVpVRy dJso1;
    public long dq5uT66;
    public int f6F84m;
    public AAnYcst fhuc3;
    public boolean fl0uGCpi;
    public long gTWZq6s;
    public final int gYrer6;
    public final boolean i1TWm;
    public long idA9qq;
    public long jHUNSAOY;
    public Surface jbJcSKo;
    public int jm5yZfKh;
    public int jpIDt;
    public int lCjgB6Qn;
    public DummySurface mC2esWGU;
    public long mOqPmzTu;
    public final long nQhc4EwB;
    public int oXeC8;
    public MY3jR pShAnnp;
    public int pWVfDNv;
    public boolean pnM8H;
    public float qg4zObi;
    public RkdvoZ rezJjFJo;
    public boolean rmtav5sj;
    public boolean s7zrvy2V;
    public final H8UuVVi.MY3jR sKXAQ1t;
    public int vjNfR5j;
    public final Context xcLzV;
    public JQAVH ymaVJO;
    public long z8FYmQ;
    public boolean zmu1x;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements caylqlz.Bv3FS.RFQ3AA8, Handler.Callback {
        public final Handler njNibPNp;

        public AAnYcst(caylqlz.Bv3FS bv3FS) {
            Handler handlerBsO5Vo = YcaGN.bsO5Vo(this);
            this.njNibPNp = handlerBsO5Vo;
            bv3FS.ivfTYNl(this, handlerBsO5Vo);
        }

        public final void aXYSYCVY(long j10) {
            GU39Hcg gU39Hcg = GU39Hcg.this;
            if (this != gU39Hcg.fhuc3) {
                return;
            }
            if (j10 == LongCompanionObject.MAX_VALUE) {
                gU39Hcg.fxjjp3L();
                return;
            }
            try {
                gU39Hcg.zY0gbzI(j10);
            } catch (IMpOqqn e10) {
                GU39Hcg.this.r1Qlf(e10);
            }
        }

        @Override // caylqlz.Bv3FS.RFQ3AA8
        public void eszJ2B0a(caylqlz.Bv3FS bv3FS, long j10, long j11) {
            if (YcaGN.eszJ2B0a >= 30) {
                aXYSYCVY(j10);
            } else {
                this.njNibPNp.sendMessageAtFrontOfQueue(Message.obtain(this.njNibPNp, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            aXYSYCVY(YcaGN.cSo0B(message.arg1, message.arg2));
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11, int i12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
        }
    }

    public GU39Hcg(Context context, caylqlz.Bv3FS.AAnYcst aAnYcst, caylqlz.NUIvmoc nUIvmoc, long j10, boolean z10, Handler handler, H8UuVVi h8UuVVi, int i10) {
        this(context, aAnYcst, nUIvmoc, j10, z10, handler, h8UuVVi, i10, 30.0f);
    }

    public static boolean i8UtiT(long j10) {
        return j10 < -30000;
    }

    public static void ksKCnVS(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    public static void lRish(caylqlz.Bv3FS bv3FS, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        bv3FS.setParameters(bundle);
    }

    public static Point mdZSo(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV) {
        int i10 = lzHtV.lw3QOa;
        int i11 = lzHtV.ytgMq;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : h8vFiYqL) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (YcaGN.eszJ2B0a >= 21) {
                int i15 = z10 ? i14 : i13;
                if (!z10) {
                    i13 = i14;
                }
                Point pointAXYSYCVY = sFMiYa.aXYSYCVY(i15, i13);
                if (sFMiYa.n84TFkA9(pointAXYSYCVY.x, pointAXYSYCVY.y, lzHtV.qLTwSRg)) {
                    return pointAXYSYCVY;
                }
            } else {
                try {
                    int iQ1ORKN = YcaGN.q1ORKN(i13, 16) * 16;
                    int iQ1ORKN2 = YcaGN.q1ORKN(i14, 16) * 16;
                    if (iQ1ORKN * iQ1ORKN2 <= caylqlz.IMpOqqn.d3penA()) {
                        int i16 = z10 ? iQ1ORKN2 : iQ1ORKN;
                        if (!z10) {
                            iQ1ORKN = iQ1ORKN2;
                        }
                        return new Point(i16, iQ1ORKN);
                    }
                } catch (caylqlz.IMpOqqn.RFQ3AA8 unused) {
                }
            }
        }
        return null;
    }

    public static List n40GqHTQ(caylqlz.NUIvmoc nUIvmoc, LzHtV lzHtV, boolean z10, boolean z11) {
        String str = lzHtV.ca3iT;
        if (str == null) {
            return UhFXwfhx.of();
        }
        List listEszJ2B0a = nUIvmoc.eszJ2B0a(str, z10, z11);
        String strUTIfLNK0 = caylqlz.IMpOqqn.uTIfLNK0(lzHtV);
        if (strUTIfLNK0 == null) {
            return UhFXwfhx.copyOf((Collection) listEszJ2B0a);
        }
        return UhFXwfhx.builder().q1ORKN(listEszJ2B0a).q1ORKN(nUIvmoc.eszJ2B0a(strUTIfLNK0, z10, z11)).ivfTYNl();
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean q621agW() {
        /*
            Method dump skipped, instruction units count: 3062
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tbabm.GU39Hcg.q621agW():boolean");
    }

    public static int ueK9oLv(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV) {
        if (lzHtV.bBHqyf == -1) {
            return wsnPLH(sFMiYa, lzHtV);
        }
        int size = lzHtV.xnFvJEz.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) lzHtV.xnFvJEz.get(i10)).length;
        }
        return lzHtV.bBHqyf + length;
    }

    public static boolean vBYu1() {
        return "NVIDIA".equals(YcaGN.eLbhX59K);
    }

    public static boolean vZ7b2(long j10) {
        return j10 < -500000;
    }

    private static int wsnPLH(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV) {
        int iQ1ORKN;
        int iIntValue;
        int i10 = 4;
        byte b10 = 1;
        int i11 = lzHtV.ytgMq;
        int i12 = lzHtV.lw3QOa;
        if (i11 == -1 || i12 == -1) {
            return -1;
        }
        String str = lzHtV.ca3iT;
        if ("video/dolby-vision".equals(str)) {
            Pair pairRJCQt16 = caylqlz.IMpOqqn.rJCQt16(lzHtV);
            str = (pairRJCQt16 == null || !((iIntValue = ((Integer) pairRJCQt16.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                b10 = !str.equals("video/3gpp") ? (byte) -1 : (byte) 0;
                break;
            case -1662541442:
                if (!str.equals("video/hevc")) {
                    b10 = -1;
                }
                break;
            case 1187890754:
                b10 = !str.equals("video/mp4v-es") ? (byte) -1 : (byte) 2;
                break;
            case 1331836730:
                b10 = !str.equals("video/avc") ? (byte) -1 : (byte) 3;
                break;
            case 1599127256:
                b10 = !str.equals("video/x-vnd.on2.vp8") ? (byte) -1 : (byte) 4;
                break;
            case 1599127257:
                b10 = !str.equals("video/x-vnd.on2.vp9") ? (byte) -1 : (byte) 5;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
            case 2:
            case 4:
                iQ1ORKN = i11 * i12;
                i10 = 2;
                return (iQ1ORKN * 3) / (i10 * 2);
            case 1:
            case 5:
                iQ1ORKN = i11 * i12;
                return (iQ1ORKN * 3) / (i10 * 2);
            case 3:
                String str2 = YcaGN.zDWsfFRp;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(YcaGN.eLbhX59K) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && sFMiYa.dUI84)))) {
                    return -1;
                }
                iQ1ORKN = YcaGN.q1ORKN(i11, 16) * YcaGN.q1ORKN(i12, 16) * 256;
                i10 = 2;
                return (iQ1ORKN * 3) / (i10 * 2);
            default:
                return -1;
        }
    }

    @Override // caylqlz.VI3TfJlk
    public float aB0u11(float f10, LzHtV lzHtV, LzHtV[] lzHtVArr) {
        float fMax = -1.0f;
        for (LzHtV lzHtV2 : lzHtVArr) {
            float f11 = lzHtV2.qLTwSRg;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void aNB31q() {
        iH2Sq1o7();
        jAMNa31d();
        this.s7zrvy2V = false;
        this.fhuc3 = null;
        try {
            super.aNB31q();
        } finally {
            this.sKXAQ1t.uTIfLNK0(this.cb8NZGY);
        }
    }

    public boolean aaT6EaG(long j10, long j11, boolean z10) {
        return i8UtiT(j10) && !z10;
    }

    @Override // caylqlz.VI3TfJlk
    public btej7.HicDZW akPTh9t(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV, LzHtV lzHtV2) {
        btej7.HicDZW hicDZWIvfTYNl = sFMiYa.ivfTYNl(lzHtV, lzHtV2);
        int i10 = hicDZWIvfTYNl.ivfTYNl;
        int i11 = lzHtV2.ytgMq;
        MY3jR mY3jR = this.pShAnnp;
        if (i11 > mY3jR.eszJ2B0a || lzHtV2.lw3QOa > mY3jR.aXYSYCVY) {
            i10 |= 256;
        }
        if (ueK9oLv(sFMiYa, lzHtV2) > this.pShAnnp.eLbhX59K) {
            i10 |= 64;
        }
        int i12 = i10;
        return new btej7.HicDZW(sFMiYa.eszJ2B0a, lzHtV, lzHtV2, i12 != 0 ? 0 : hicDZWIvfTYNl.zDWsfFRp, i12);
    }

    public final void bbHLTg0() {
        int i10 = this.vjNfR5j;
        if (i10 == -1 && this.jpIDt == -1) {
            return;
        }
        RkdvoZ rkdvoZ = this.rezJjFJo;
        if (rkdvoZ != null && rkdvoZ.njNibPNp == i10 && rkdvoZ.vo5p9AUA == this.jpIDt && rkdvoZ.gmzPK == this.jm5yZfKh && rkdvoZ.zYD7SXW6 == this.qg4zObi) {
            return;
        }
        RkdvoZ rkdvoZ2 = new RkdvoZ(this.vjNfR5j, this.jpIDt, this.jm5yZfKh, this.qg4zObi);
        this.rezJjFJo = rkdvoZ2;
        this.sKXAQ1t.oyaOvpOs(rkdvoZ2);
    }

    public boolean cS1hSU(long j10, long j11) {
        return i8UtiT(j10) && j11 > 100000;
    }

    @Override // caylqlz.VI3TfJlk
    public caylqlz.VVpVRy cn2fu(Throwable th2, caylqlz.SFMiYa sFMiYa) {
        return new W7Cnq5(th2, sFMiYa, this.jbJcSKo);
    }

    public void dQccS3(caylqlz.Bv3FS bv3FS, Surface surface) {
        bv3FS.dUI84(surface);
    }

    @Override // caylqlz.VI3TfJlk
    public void elpzZmY(LzHtV lzHtV, MediaFormat mediaFormat) {
        caylqlz.Bv3FS bv3FSPIeOLUO0 = pIeOLUO0();
        if (bv3FSPIeOLUO0 != null) {
            bv3FSPIeOLUO0.eszJ2B0a(this.lCjgB6Qn);
        }
        if (this.baCZg) {
            this.vjNfR5j = lzHtV.ytgMq;
            this.jpIDt = lzHtV.lw3QOa;
        } else {
            t3jmd7k.MY3jR.ivfTYNl(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.vjNfR5j = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(p497q7.SFMiYa.WIDTH);
            this.jpIDt = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f10 = lzHtV.nhkrxQ;
        this.qg4zObi = f10;
        if (YcaGN.eszJ2B0a >= 21) {
            int i10 = lzHtV.kEFka3;
            if (i10 == 90 || i10 == 270) {
                int i11 = this.vjNfR5j;
                this.vjNfR5j = this.jpIDt;
                this.jpIDt = i11;
                this.qg4zObi = 1.0f / f10;
            }
        } else {
            this.jm5yZfKh = lzHtV.kEFka3;
        }
        this.dJso1.dUI84(lzHtV.qLTwSRg);
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.LV4CzgpJ
    public boolean eszJ2B0a() {
        DummySurface dummySurface;
        if (super.eszJ2B0a() && (this.fl0uGCpi || (((dummySurface = this.mC2esWGU) != null && this.jbJcSKo == dummySurface) || pIeOLUO0() == null || this.baCZg))) {
            this.jHUNSAOY = -9223372036854775807L;
            return true;
        }
        if (this.jHUNSAOY == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.jHUNSAOY) {
            return true;
        }
        this.jHUNSAOY = -9223372036854775807L;
        return false;
    }

    @Override // caylqlz.VI3TfJlk
    public void fDw2PHn() {
        super.fDw2PHn();
        this.f6F84m = 0;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void fIz14cTt(boolean z10, boolean z11) {
        super.fIz14cTt(z10, z11);
        boolean z12 = ceTXybVl().eszJ2B0a;
        t3jmd7k.MY3jR.osx7Pl0E((z12 && this.bHQIPFRl == 0) ? false : true);
        if (this.baCZg != z12) {
            this.baCZg = z12;
            g6RGH0();
        }
        this.sKXAQ1t.yxejkub(this.cb8NZGY);
        this.cVesuPTl = z11;
        this.zmu1x = false;
    }

    public final void fxjjp3L() {
        k3b39g5();
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ, com.google.android.exoplayer2.GAJbYy
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // caylqlz.VI3TfJlk
    public btej7.HicDZW hFmLjv(ANa7XE aNa7XE) throws IMpOqqn {
        btej7.HicDZW hicDZWHFmLjv = super.hFmLjv(aNa7XE);
        this.sKXAQ1t.mTWLV(aNa7XE.aXYSYCVY, hicDZWHFmLjv);
        return hicDZWHFmLjv;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void hOK23P5() {
        this.jHUNSAOY = -9223372036854775807L;
        p5ixf7A();
        t6NhO2();
        this.dJso1.q1ORKN();
        super.hOK23P5();
    }

    public final boolean hOufK(caylqlz.SFMiYa sFMiYa) {
        if (YcaGN.eszJ2B0a < 23 || this.baCZg || hykDcAq(sFMiYa.eszJ2B0a)) {
            return false;
        }
        return !sFMiYa.dUI84 || DummySurface.aXYSYCVY(this.xcLzV);
    }

    public void hdY4U1I(caylqlz.Bv3FS bv3FS, int i10, long j10) {
        UvR31Td.eszJ2B0a("dropVideoBuffer");
        bv3FS.releaseOutputBuffer(i10, false);
        UvR31Td.eLbhX59K();
        lJEvO(0, 1);
    }

    public boolean hk3cm(long j10, boolean z10) throws IMpOqqn {
        int iJNLC3lHE = jNLC3lHE(j10);
        if (iJNLC3lHE == 0) {
            return false;
        }
        if (z10) {
            btej7.N1vNRFSd n1vNRFSd = this.cb8NZGY;
            n1vNRFSd.zDWsfFRp += iJNLC3lHE;
            n1vNRFSd.osx7Pl0E += this.f6F84m;
        } else {
            this.cb8NZGY.zPJpxWz++;
            lJEvO(iJNLC3lHE, this.f6F84m);
        }
        ax4dV();
        return true;
    }

    public boolean hykDcAq(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (GU39Hcg.class) {
            try {
                if (!zJbzlQN) {
                    nZssKt = q621agW();
                    zJbzlQN = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nZssKt;
    }

    public final void iH2Sq1o7() {
        this.rezJjFJo = null;
    }

    @Override // caylqlz.VI3TfJlk
    public boolean iqeJCB(caylqlz.SFMiYa sFMiYa) {
        return this.jbJcSKo != null || hOufK(sFMiYa);
    }

    @Override // caylqlz.VI3TfJlk
    public boolean ixFdeR(long j10, long j11, caylqlz.Bv3FS bv3FS, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, LzHtV lzHtV) {
        boolean z12;
        boolean z13;
        GU39Hcg gU39Hcg;
        t3jmd7k.MY3jR.ivfTYNl(bv3FS);
        if (this.idA9qq == -9223372036854775807L) {
            this.idA9qq = j10;
        }
        if (j12 != this.gTWZq6s) {
            this.dJso1.oZ7qYn(j12);
            this.gTWZq6s = j12;
        }
        long jOG3PNj = oG3PNj();
        long j13 = j12 - jOG3PNj;
        if (z10 && !z11) {
            m8rcW6(bv3FS, i10, j13);
            return true;
        }
        double dGGesuy64 = gGesuy64();
        boolean z14 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j14 = (long) ((j12 - j10) / dGGesuy64);
        if (z14) {
            j14 -= jElapsedRealtime - j11;
        }
        if (this.jbJcSKo == this.mC2esWGU) {
            if (!i8UtiT(j14)) {
                return false;
            }
            m8rcW6(bv3FS, i10, j13);
            nTsRtF9(j14);
            return true;
        }
        long j15 = jElapsedRealtime - this.z8FYmQ;
        if (this.zmu1x ? this.fl0uGCpi : !(z14 || this.cVesuPTl)) {
            z12 = true;
            z13 = false;
        } else {
            z12 = true;
            z13 = true;
        }
        if (this.jHUNSAOY == -9223372036854775807L && j10 >= jOG3PNj && (z13 || (z14 && cS1hSU(j14, j15)))) {
            long jNanoTime = System.nanoTime();
            kHUok5hr(j13, jNanoTime, lzHtV);
            if (YcaGN.eszJ2B0a >= 21) {
                lLajV96G(bv3FS, i10, j13, jNanoTime);
                gU39Hcg = this;
            } else {
                gU39Hcg = this;
                gU39Hcg.lAA5v0F(bv3FS, i10, j13);
            }
            gU39Hcg.nTsRtF9(j14);
            return z12;
        }
        if (z14 && j10 != this.idA9qq) {
            long jNanoTime2 = System.nanoTime();
            long jAXYSYCVY = this.dJso1.aXYSYCVY((j14 * 1000) + jNanoTime2);
            long j16 = (jAXYSYCVY - jNanoTime2) / 1000;
            boolean z15 = this.jHUNSAOY != -9223372036854775807L ? z12 : false;
            if (rGuJugJ(j16, j11, z11) && hk3cm(j10, z15)) {
                return false;
            }
            if (aaT6EaG(j16, j11, z11)) {
                if (z15) {
                    m8rcW6(bv3FS, i10, j13);
                } else {
                    hdY4U1I(bv3FS, i10, j13);
                }
                nTsRtF9(j16);
                return z12;
            }
            if (YcaGN.eszJ2B0a >= 21) {
                if (j16 < 50000) {
                    kHUok5hr(j13, jAXYSYCVY, lzHtV);
                    lLajV96G(bv3FS, i10, j13, jAXYSYCVY);
                    nTsRtF9(j16);
                    return z12;
                }
            } else if (j16 < 30000) {
                if (j16 > 11000) {
                    try {
                        Thread.sleep((j16 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                kHUok5hr(j13, jAXYSYCVY, lzHtV);
                lAA5v0F(bv3FS, i10, j13);
                nTsRtF9(j16);
                return z12;
            }
        }
        return false;
    }

    public final void jAMNa31d() {
        caylqlz.Bv3FS bv3FSPIeOLUO0;
        this.fl0uGCpi = false;
        if (YcaGN.eszJ2B0a < 23 || !this.baCZg || (bv3FSPIeOLUO0 = pIeOLUO0()) == null) {
            return;
        }
        this.fhuc3 = new AAnYcst(bv3FSPIeOLUO0);
    }

    @Override // caylqlz.VI3TfJlk
    public void jQ1un5PA() {
        super.jQ1un5PA();
        jAMNa31d();
    }

    @Override // caylqlz.VI3TfJlk
    public void jwHWK(btej7.W7Cnq5 w7Cnq5) {
        if (this.rmtav5sj) {
            ByteBuffer byteBuffer = (ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(w7Cnq5.fdmP9GD);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4 && b12 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    lRish(pIeOLUO0(), bArr);
                }
            }
        }
    }

    @Override // caylqlz.VI3TfJlk
    public void k85yoboL(btej7.W7Cnq5 w7Cnq5) {
        boolean z10 = this.baCZg;
        if (!z10) {
            this.f6F84m++;
        }
        if (YcaGN.eszJ2B0a >= 23 || !z10) {
            return;
        }
        zY0gbzI(w7Cnq5.xINpNt2d);
    }

    public final void kHUok5hr(long j10, long j11, LzHtV lzHtV) {
        JQAVH jqavh = this.ymaVJO;
        if (jqavh != null) {
            jqavh.aXYSYCVY(j10, j11, lzHtV, sgCXktTD());
        }
    }

    public void lAA5v0F(caylqlz.Bv3FS bv3FS, int i10, long j10) {
        bbHLTg0();
        UvR31Td.eszJ2B0a("releaseOutputBuffer");
        bv3FS.releaseOutputBuffer(i10, true);
        UvR31Td.eLbhX59K();
        this.z8FYmQ = SystemClock.elapsedRealtime() * 1000;
        this.cb8NZGY.ivfTYNl++;
        this.pWVfDNv = 0;
        pYrsb();
    }

    public void lJEvO(int i10, int i11) {
        btej7.N1vNRFSd n1vNRFSd = this.cb8NZGY;
        n1vNRFSd.oZ7qYn += i10;
        int i12 = i10 + i11;
        n1vNRFSd.dUI84 += i12;
        this.aYNvW += i12;
        int i13 = this.pWVfDNv + i12;
        this.pWVfDNv = i13;
        n1vNRFSd.rjljd6i = Math.max(i13, n1vNRFSd.rjljd6i);
        int i14 = this.gYrer6;
        if (i14 <= 0 || this.aYNvW < i14) {
            return;
        }
        p5ixf7A();
    }

    public void lLajV96G(caylqlz.Bv3FS bv3FS, int i10, long j10, long j11) {
        bbHLTg0();
        UvR31Td.eszJ2B0a("releaseOutputBuffer");
        bv3FS.eLbhX59K(i10, j11);
        UvR31Td.eLbhX59K();
        this.z8FYmQ = SystemClock.elapsedRealtime() * 1000;
        this.cb8NZGY.ivfTYNl++;
        this.pWVfDNv = 0;
        pYrsb();
    }

    @Override // caylqlz.VI3TfJlk
    public int leZeY(caylqlz.NUIvmoc nUIvmoc, LzHtV lzHtV) {
        boolean z10;
        int i10 = 0;
        if (!t3jmd7k.XR9Xco.yxejkub(lzHtV.ca3iT)) {
            return GAJbYy.oZ7qYn(0);
        }
        boolean z11 = lzHtV.cOkM2 != null;
        List listN40GqHTQ = n40GqHTQ(nUIvmoc, lzHtV, z11, false);
        if (z11 && listN40GqHTQ.isEmpty()) {
            listN40GqHTQ = n40GqHTQ(nUIvmoc, lzHtV, false, false);
        }
        if (listN40GqHTQ.isEmpty()) {
            return GAJbYy.oZ7qYn(1);
        }
        if (!caylqlz.VI3TfJlk.qTUhfZ(lzHtV)) {
            return GAJbYy.oZ7qYn(2);
        }
        caylqlz.SFMiYa sFMiYa = (caylqlz.SFMiYa) listN40GqHTQ.get(0);
        boolean zUTIfLNK0 = sFMiYa.uTIfLNK0(lzHtV);
        if (!zUTIfLNK0) {
            int i11 = 1;
            while (true) {
                if (i11 >= listN40GqHTQ.size()) {
                    z10 = true;
                    break;
                }
                caylqlz.SFMiYa sFMiYa2 = (caylqlz.SFMiYa) listN40GqHTQ.get(i11);
                if (sFMiYa2.uTIfLNK0(lzHtV)) {
                    z10 = false;
                    zUTIfLNK0 = true;
                    sFMiYa = sFMiYa2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = zUTIfLNK0 ? 4 : 3;
        int i13 = sFMiYa.mTWLV(lzHtV) ? 16 : 8;
        int i14 = sFMiYa.oZ7qYn ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if (zUTIfLNK0) {
            List listN40GqHTQ2 = n40GqHTQ(nUIvmoc, lzHtV, z11, true);
            if (!listN40GqHTQ2.isEmpty()) {
                caylqlz.SFMiYa sFMiYa3 = (caylqlz.SFMiYa) caylqlz.IMpOqqn.n84TFkA9(listN40GqHTQ2, lzHtV).get(0);
                if (sFMiYa3.uTIfLNK0(lzHtV) && sFMiYa3.mTWLV(lzHtV)) {
                    i10 = 32;
                }
            }
        }
        return GAJbYy.c1pvtY(i12, i13, i10, i14, i15);
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void m7KrVcu() {
        try {
            super.m7KrVcu();
        } finally {
            if (this.mC2esWGU != null) {
                xaBTL6e();
            }
        }
    }

    public void m8rcW6(caylqlz.Bv3FS bv3FS, int i10, long j10) {
        UvR31Td.eszJ2B0a("skipVideoBuffer");
        bv3FS.releaseOutputBuffer(i10, false);
        UvR31Td.eLbhX59K();
        this.cb8NZGY.osx7Pl0E++;
    }

    public final void mO2eijT() {
        RkdvoZ rkdvoZ = this.rezJjFJo;
        if (rkdvoZ != null) {
            this.sKXAQ1t.oyaOvpOs(rkdvoZ);
        }
    }

    public void nTsRtF9(long j10) {
        this.cb8NZGY.eszJ2B0a(j10);
        this.mOqPmzTu += j10;
        this.oXeC8++;
    }

    public final void p5ixf7A() {
        if (this.aYNvW > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.sKXAQ1t.uYRSwDm(this.aYNvW, jElapsedRealtime - this.dq5uT66);
            this.aYNvW = 0;
            this.dq5uT66 = jElapsedRealtime;
        }
    }

    public MY3jR pRC4y(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV, LzHtV[] lzHtVArr) {
        int iWsnPLH;
        int iMax = lzHtV.ytgMq;
        int iMax2 = lzHtV.lw3QOa;
        int iUeK9oLv = ueK9oLv(sFMiYa, lzHtV);
        if (lzHtVArr.length == 1) {
            if (iUeK9oLv != -1 && (iWsnPLH = wsnPLH(sFMiYa, lzHtV)) != -1) {
                iUeK9oLv = Math.min((int) (iUeK9oLv * 1.5f), iWsnPLH);
            }
            return new MY3jR(iMax, iMax2, iUeK9oLv);
        }
        int length = lzHtVArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            LzHtV lzHtVGA0EO = lzHtVArr[i10];
            if (lzHtV.lxTJQA != null && lzHtVGA0EO.lxTJQA == null) {
                lzHtVGA0EO = lzHtVGA0EO.aXYSYCVY().d3penA(lzHtV.lxTJQA).gA0EO();
            }
            if (sFMiYa.ivfTYNl(lzHtV, lzHtVGA0EO).zDWsfFRp != 0) {
                int i11 = lzHtVGA0EO.ytgMq;
                z10 |= i11 == -1 || lzHtVGA0EO.lw3QOa == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, lzHtVGA0EO.lw3QOa);
                iUeK9oLv = Math.max(iUeK9oLv, ueK9oLv(sFMiYa, lzHtVGA0EO));
            }
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Resolutions unknown. Codec max resolution: ");
            sb2.append(iMax);
            sb2.append("x");
            sb2.append(iMax2);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecVideoRenderer", sb2.toString());
            Point pointMdZSo = mdZSo(sFMiYa, lzHtV);
            if (pointMdZSo != null) {
                iMax = Math.max(iMax, pointMdZSo.x);
                iMax2 = Math.max(iMax2, pointMdZSo.y);
                iUeK9oLv = Math.max(iUeK9oLv, wsnPLH(sFMiYa, lzHtV.aXYSYCVY().supclA(iMax).sVizei(iMax2).gA0EO()));
                StringBuilder sb3 = new StringBuilder(57);
                sb3.append("Codec max resolution adjusted to: ");
                sb3.append(iMax);
                sb3.append("x");
                sb3.append(iMax2);
                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecVideoRenderer", sb3.toString());
            }
        }
        return new MY3jR(iMax, iMax2, iUeK9oLv);
    }

    public void pYrsb() {
        this.zmu1x = true;
        if (this.fl0uGCpi) {
            return;
        }
        this.fl0uGCpi = true;
        this.sKXAQ1t.rJCQt16(this.jbJcSKo);
        this.s7zrvy2V = true;
    }

    @Override // caylqlz.VI3TfJlk
    public List pv6OM(caylqlz.NUIvmoc nUIvmoc, LzHtV lzHtV, boolean z10) {
        return caylqlz.IMpOqqn.n84TFkA9(n40GqHTQ(nUIvmoc, lzHtV, z10, this.baCZg), lzHtV);
    }

    @Override // com.google.android.exoplayer2.U080F, com.google.android.exoplayer2.ANdw3bYe.AAnYcst
    public void q1ORKN(int i10, Object obj) throws IMpOqqn {
        if (i10 == 1) {
            rOicYIrx(obj);
            return;
        }
        if (i10 == 7) {
            this.ymaVJO = (JQAVH) obj;
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.bHQIPFRl != iIntValue) {
                this.bHQIPFRl = iIntValue;
                if (this.baCZg) {
                    g6RGH0();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                super.q1ORKN(i10, obj);
                return;
            } else {
                this.dJso1.yxejkub(((Integer) obj).intValue());
                return;
            }
        }
        this.lCjgB6Qn = ((Integer) obj).intValue();
        caylqlz.Bv3FS bv3FSPIeOLUO0 = pIeOLUO0();
        if (bv3FSPIeOLUO0 != null) {
            bv3FSPIeOLUO0.eszJ2B0a(this.lCjgB6Qn);
        }
    }

    @Override // caylqlz.VI3TfJlk
    public caylqlz.Bv3FS.MY3jR rE2D9ww(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV, MediaCrypto mediaCrypto, float f10) {
        DummySurface dummySurface = this.mC2esWGU;
        if (dummySurface != null && dummySurface.njNibPNp != sFMiYa.dUI84) {
            xaBTL6e();
        }
        String str = sFMiYa.eLbhX59K;
        MY3jR mY3jRPRC4y = pRC4y(sFMiYa, lzHtV, sgXstV());
        this.pShAnnp = mY3jRPRC4y;
        MediaFormat mediaFormatVY04b = vY04b(lzHtV, str, mY3jRPRC4y, f10, this.i1TWm, this.baCZg ? this.bHQIPFRl : 0);
        if (this.jbJcSKo == null) {
            if (!hOufK(sFMiYa)) {
                throw new IllegalStateException();
            }
            if (this.mC2esWGU == null) {
                this.mC2esWGU = DummySurface.eLbhX59K(this.xcLzV, sFMiYa.dUI84);
            }
            this.jbJcSKo = this.mC2esWGU;
        }
        return caylqlz.Bv3FS.MY3jR.aXYSYCVY(sFMiYa, mediaFormatVY04b, lzHtV, this.jbJcSKo, mediaCrypto);
    }

    public boolean rGuJugJ(long j10, long j11, boolean z10) {
        return vZ7b2(j10) && !z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [tbabm.VVpVRy] */
    /* JADX WARN: Type inference failed for: r4v0, types: [caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F, tbabm.GU39Hcg] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.video.DummySurface] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void rOicYIrx(Object obj) throws IMpOqqn {
        ?? ELbhX59K = obj instanceof Surface ? (Surface) obj : 0;
        if (ELbhX59K == 0) {
            DummySurface dummySurface = this.mC2esWGU;
            if (dummySurface != null) {
                ELbhX59K = dummySurface;
            } else {
                caylqlz.SFMiYa sFMiYaCNOKsX = cNOKsX();
                if (sFMiYaCNOKsX != null && hOufK(sFMiYaCNOKsX)) {
                    ELbhX59K = DummySurface.eLbhX59K(this.xcLzV, sFMiYaCNOKsX.dUI84);
                    this.mC2esWGU = ELbhX59K;
                }
            }
        }
        if (this.jbJcSKo == ELbhX59K) {
            if (ELbhX59K == 0 || ELbhX59K == this.mC2esWGU) {
                return;
            }
            mO2eijT();
            znIff();
            return;
        }
        this.jbJcSKo = ELbhX59K;
        this.dJso1.uTIfLNK0(ELbhX59K);
        this.s7zrvy2V = false;
        int state = getState();
        caylqlz.Bv3FS bv3FSPIeOLUO0 = pIeOLUO0();
        if (bv3FSPIeOLUO0 != null) {
            if (YcaGN.eszJ2B0a < 23 || ELbhX59K == 0 || this.pnM8H) {
                g6RGH0();
                pwNLHN6();
            } else {
                dQccS3(bv3FSPIeOLUO0, ELbhX59K);
            }
        }
        if (ELbhX59K == 0 || ELbhX59K == this.mC2esWGU) {
            iH2Sq1o7();
            jAMNa31d();
            return;
        }
        mO2eijT();
        jAMNa31d();
        if (state == 2) {
            vtWRdB6();
        }
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void rrOpSI() {
        super.rrOpSI();
        this.aYNvW = 0;
        this.dq5uT66 = SystemClock.elapsedRealtime();
        this.z8FYmQ = SystemClock.elapsedRealtime() * 1000;
        this.mOqPmzTu = 0L;
        this.oXeC8 = 0;
        this.dJso1.qLLw0g();
    }

    @Override // caylqlz.VI3TfJlk
    public void rxiMtKDl(long j10) {
        super.rxiMtKDl(j10);
        if (this.baCZg) {
            return;
        }
        this.f6F84m--;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void sVizei(long j10, boolean z10) throws IMpOqqn {
        super.sVizei(j10, z10);
        jAMNa31d();
        this.dJso1.zPJpxWz();
        this.gTWZq6s = -9223372036854775807L;
        this.idA9qq = -9223372036854775807L;
        this.pWVfDNv = 0;
        if (z10) {
            vtWRdB6();
        } else {
            this.jHUNSAOY = -9223372036854775807L;
        }
    }

    @Override // caylqlz.VI3TfJlk
    public void sxIF4R1(String str) {
        this.sKXAQ1t.q1ORKN(str);
    }

    public final void t6NhO2() {
        int i10 = this.oXeC8;
        if (i10 != 0) {
            this.sKXAQ1t.jAM6dcNA(this.mOqPmzTu, i10);
            this.mOqPmzTu = 0L;
            this.oXeC8 = 0;
        }
    }

    @Override // caylqlz.VI3TfJlk
    public void tV9jQB5(String str, caylqlz.Bv3FS.MY3jR mY3jR, long j10, long j11) {
        this.sKXAQ1t.qLLw0g(str, j10, j11);
        this.pnM8H = hykDcAq(str);
        this.rmtav5sj = ((caylqlz.SFMiYa) t3jmd7k.MY3jR.ivfTYNl(cNOKsX())).uYRSwDm();
        if (YcaGN.eszJ2B0a < 23 || !this.baCZg) {
            return;
        }
        this.fhuc3 = new AAnYcst((caylqlz.Bv3FS) t3jmd7k.MY3jR.ivfTYNl(pIeOLUO0()));
    }

    @Override // caylqlz.VI3TfJlk
    public boolean u4hrVG5i() {
        return this.baCZg && YcaGN.eszJ2B0a < 23;
    }

    public MediaFormat vY04b(LzHtV lzHtV, String str, MY3jR mY3jR, float f10, boolean z10, int i10) {
        Pair pairRJCQt16;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(p497q7.SFMiYa.WIDTH, lzHtV.ytgMq);
        mediaFormat.setInteger("height", lzHtV.lw3QOa);
        t3jmd7k.Jg4Z0Io9.ivfTYNl(mediaFormat, lzHtV.xnFvJEz);
        t3jmd7k.Jg4Z0Io9.eLbhX59K(mediaFormat, "frame-rate", lzHtV.qLTwSRg);
        t3jmd7k.Jg4Z0Io9.zDWsfFRp(mediaFormat, "rotation-degrees", lzHtV.kEFka3);
        t3jmd7k.Jg4Z0Io9.aXYSYCVY(mediaFormat, lzHtV.lxTJQA);
        if ("video/dolby-vision".equals(lzHtV.ca3iT) && (pairRJCQt16 = caylqlz.IMpOqqn.rJCQt16(lzHtV)) != null) {
            t3jmd7k.Jg4Z0Io9.zDWsfFRp(mediaFormat, "profile", ((Integer) pairRJCQt16.first).intValue());
        }
        mediaFormat.setInteger("max-width", mY3jR.eszJ2B0a);
        mediaFormat.setInteger("max-height", mY3jR.aXYSYCVY);
        t3jmd7k.Jg4Z0Io9.zDWsfFRp(mediaFormat, "max-input-size", mY3jR.eLbhX59K);
        if (YcaGN.eszJ2B0a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            ksKCnVS(mediaFormat, i10);
        }
        return mediaFormat;
    }

    public final void vtWRdB6() {
        this.jHUNSAOY = this.nQhc4EwB > 0 ? SystemClock.elapsedRealtime() + this.nQhc4EwB : -9223372036854775807L;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.LV4CzgpJ
    public void wtGiK9b(float f10, float f11) throws IMpOqqn {
        super.wtGiK9b(f10, f11);
        this.dJso1.rjljd6i(f10);
    }

    @Override // caylqlz.VI3TfJlk
    public void xAepMXB(Exception exc) {
        t3jmd7k.O5Z56VT6.zDWsfFRp("MediaCodecVideoRenderer", "Video codec error", exc);
        this.sKXAQ1t.rtsRj(exc);
    }

    public final void xaBTL6e() {
        Surface surface = this.jbJcSKo;
        DummySurface dummySurface = this.mC2esWGU;
        if (surface == dummySurface) {
            this.jbJcSKo = null;
        }
        dummySurface.release();
        this.mC2esWGU = null;
    }

    public void zY0gbzI(long j10) {
        tLvuDX9(j10);
        bbHLTg0();
        this.cb8NZGY.ivfTYNl++;
        pYrsb();
        rxiMtKDl(j10);
    }

    public final void znIff() {
        if (this.s7zrvy2V) {
            this.sKXAQ1t.rJCQt16(this.jbJcSKo);
        }
    }

    public GU39Hcg(Context context, caylqlz.Bv3FS.AAnYcst aAnYcst, caylqlz.NUIvmoc nUIvmoc, long j10, boolean z10, Handler handler, H8UuVVi h8UuVVi, int i10, float f10) {
        super(2, aAnYcst, nUIvmoc, z10, f10);
        this.nQhc4EwB = j10;
        this.gYrer6 = i10;
        Context applicationContext = context.getApplicationContext();
        this.xcLzV = applicationContext;
        this.dJso1 = new VVpVRy(applicationContext);
        this.sKXAQ1t = new H8UuVVi.MY3jR(handler, h8UuVVi);
        this.i1TWm = vBYu1();
        this.jHUNSAOY = -9223372036854775807L;
        this.vjNfR5j = -1;
        this.jpIDt = -1;
        this.qg4zObi = -1.0f;
        this.lCjgB6Qn = 1;
        this.bHQIPFRl = 0;
        iH2Sq1o7();
    }
}
