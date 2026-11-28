package caylqlz;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.OTtpwH;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import t3jmd7k.UjGBKKw;
import t3jmd7k.UvR31Td;
import t3jmd7k.YcaGN;
import w071tq0.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VI3TfJlk extends com.google.android.exoplayer2.U080F {
    public static final byte[] v8p4FNN = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final ArrayList aunfN;
    public long b1ifR025;
    public final long[] c7YX1WU9;
    public final NUIvmoc cOkM2;
    public boolean cVvgdo;
    public HicDZW cYUiV;
    public btej7.N1vNRFSd cb8NZGY;
    public com.google.android.exoplayer2.IMpOqqn d2pAT;
    public AAnYcst dUMDR3;
    public boolean e6J7pX;
    public LzHtV egwiL;
    public boolean fUgw8K;
    public boolean fhDfH;
    public boolean fuOP47Cb;
    public ByteBuffer gCEutX;
    public long gWHlGdCk;
    public final UjGBKKw gzG2nSGx;
    public LzHtV hPPIn;
    public float iAc5tE;
    public float iKLSkMU1;
    public int iSYsk6K;
    public boolean j22Ow9vN;
    public boolean jG3Kcwxd;
    public boolean jLPNJQ;
    public long jMJwZ;
    public final long[] jac3rpKK;
    public Bv3FS jjhZYMmG;
    public final btej7.W7Cnq5 kEFka3;
    public MediaFormat kTQyJgB;
    public long kZTVc;
    public boolean lMYBjm1Z;
    public final btej7.W7Cnq5 lw3QOa;
    public final MediaCodec.BufferInfo lxTJQA;
    public boolean mMP995;
    public float mmRtg;
    public boolean n9X1Hwmn;
    public final GU39Hcg nhkrxQ;
    public int p6iT88D;
    public int pJRO5;
    public boolean pLwVUFgf;
    public ArrayDeque pl7gz;
    public int qIFPdAS;
    public final btej7.W7Cnq5 qLTwSRg;
    public long qOG2riO;
    public boolean qfNLGfG;
    public boolean rIHX3;
    public boolean rNBr2J6;
    public boolean rVVCuD;
    public boolean rpQQ1bZ;
    public final boolean sRtu3PUY;
    public int t6vEnjR;
    public com.google.android.exoplayer2.drm.LNd998w tEbMphw;
    public MediaCrypto tsE7SX;
    public final long[] unpHX;
    public SFMiYa utI2b6;
    public int uvpAZ;
    public boolean v5dmPkk;
    public long v89owQ;
    public boolean vdTItb1;
    public int vuQglJb;
    public com.google.android.exoplayer2.drm.LNd998w vzUOf;
    public boolean w8CBmK;
    public boolean wF4dOnYr;
    public boolean x1WJE9FH;
    public boolean x7Pg0Y;
    public LzHtV xDFeab8G;
    public boolean xKNXp;
    public final Bv3FS.AAnYcst xnFvJEz;
    public boolean yTL1Gt;
    public final float ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void eszJ2B0a(Bv3FS.MY3jR mY3jR, CPitRVD cPitRVD) {
            LogSessionId logSessionIdEszJ2B0a = cPitRVD.eszJ2B0a();
            if (logSessionIdEszJ2B0a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mY3jR.aXYSYCVY.setString("log-session-id", logSessionIdEszJ2B0a.getStringId());
        }
    }

    public VI3TfJlk(int i10, Bv3FS.AAnYcst aAnYcst, NUIvmoc nUIvmoc, boolean z10, float f10) {
        super(i10);
        this.xnFvJEz = aAnYcst;
        this.cOkM2 = (NUIvmoc) t3jmd7k.MY3jR.ivfTYNl(nUIvmoc);
        this.sRtu3PUY = z10;
        this.ytgMq = f10;
        this.lw3QOa = btej7.W7Cnq5.c1pvtY();
        this.qLTwSRg = new btej7.W7Cnq5(0);
        this.kEFka3 = new btej7.W7Cnq5(2);
        GU39Hcg gU39Hcg = new GU39Hcg();
        this.nhkrxQ = gU39Hcg;
        this.gzG2nSGx = new UjGBKKw();
        this.aunfN = new ArrayList();
        this.lxTJQA = new MediaCodec.BufferInfo();
        this.mmRtg = 1.0f;
        this.iAc5tE = 1.0f;
        this.gWHlGdCk = -9223372036854775807L;
        this.c7YX1WU9 = new long[10];
        this.unpHX = new long[10];
        this.jac3rpKK = new long[10];
        this.kZTVc = -9223372036854775807L;
        this.jMJwZ = -9223372036854775807L;
        gU39Hcg.oyaOvpOs(0);
        gU39Hcg.gmzPK.order(ByteOrder.nativeOrder());
        this.iKLSkMU1 = -1.0f;
        this.qIFPdAS = 0;
        this.vuQglJb = 0;
        this.pJRO5 = -1;
        this.t6vEnjR = -1;
        this.v89owQ = -9223372036854775807L;
        this.qOG2riO = -9223372036854775807L;
        this.b1ifR025 = -9223372036854775807L;
        this.iSYsk6K = 0;
        this.p6iT88D = 0;
    }

    public static boolean bJd1xA(IllegalStateException illegalStateException) {
        if (YcaGN.eszJ2B0a >= 21 && oZuW0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    public static boolean baBvqf(String str) {
        return YcaGN.eszJ2B0a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    public static boolean dhljW(String str) {
        if (YcaGN.eszJ2B0a >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(YcaGN.eLbhX59K)) {
            return false;
        }
        String str2 = YcaGN.aXYSYCVY;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    public static boolean gbFHS2(String str, LzHtV lzHtV) {
        return YcaGN.eszJ2B0a <= 18 && lzHtV.c7YX1WU9 == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    public static boolean htsFy(String str, LzHtV lzHtV) {
        return YcaGN.eszJ2B0a < 21 && lzHtV.xnFvJEz.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    public static boolean oFBLnx7(String str) {
        int i10 = YcaGN.eszJ2B0a;
        if (i10 < 18) {
            return true;
        }
        if (i10 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) {
            return true;
        }
        if (i10 == 19 && YcaGN.zDWsfFRp.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    public static boolean oZuW0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    public static boolean pXVfQS(String str) {
        int i10 = YcaGN.eszJ2B0a;
        if (i10 <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i10 > 19) {
            return false;
        }
        String str2 = YcaGN.aXYSYCVY;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    public static boolean qTUhfZ(LzHtV lzHtV) {
        int i10 = lzHtV.vzUOf;
        return i10 == 0 || i10 == 2;
    }

    public static boolean rD35B(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    public static boolean supclA(String str) {
        return YcaGN.eszJ2B0a == 29 && "c2.android.aac.decoder".equals(str);
    }

    public static boolean zlPyDfl(SFMiYa sFMiYa) {
        String str = sFMiYa.eszJ2B0a;
        int i10 = YcaGN.eszJ2B0a;
        if (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i10 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) {
            return true;
        }
        if (i10 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) {
            return "Amazon".equals(YcaGN.eLbhX59K) && "AFTS".equals(YcaGN.zDWsfFRp) && sFMiYa.dUI84;
        }
        return true;
    }

    public abstract float aB0u11(float f10, LzHtV lzHtV, LzHtV[] lzHtVArr);

    @Override // com.google.android.exoplayer2.U080F
    public void aNB31q() {
        this.egwiL = null;
        this.kZTVc = -9223372036854775807L;
        this.jMJwZ = -9223372036854775807L;
        this.uvpAZ = 0;
        asrpyB();
    }

    @Override // com.google.android.exoplayer2.GAJbYy
    public final int aXYSYCVY(LzHtV lzHtV) throws com.google.android.exoplayer2.IMpOqqn {
        try {
            return leZeY(this.cOkM2, lzHtV);
        } catch (IMpOqqn.RFQ3AA8 e10) {
            throw z3luKc(e10, lzHtV, OTtpwH.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    public final void ajI4U() throws com.google.android.exoplayer2.IMpOqqn {
        if (!this.wF4dOnYr) {
            wzitIAJ8();
        } else {
            this.iSYsk6K = 1;
            this.p6iT88D = 3;
        }
    }

    public abstract btej7.HicDZW akPTh9t(SFMiYa sFMiYa, LzHtV lzHtV, LzHtV lzHtV2);

    public boolean asrpyB() {
        if (this.jjhZYMmG == null) {
            return false;
        }
        if (this.p6iT88D == 3 || this.rVVCuD || ((this.jG3Kcwxd && !this.v5dmPkk) || (this.pLwVUFgf && this.mMP995))) {
            g6RGH0();
            return true;
        }
        zgyCN88q();
        return false;
    }

    public final boolean ax4dV() throws com.google.android.exoplayer2.IMpOqqn {
        boolean zAsrpyB = asrpyB();
        if (zAsrpyB) {
            pwNLHN6();
        }
        return zAsrpyB;
    }

    public final SFMiYa cNOKsX() {
        return this.utI2b6;
    }

    public final boolean cSo0B(long j10) {
        int size = this.aunfN.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Long) this.aunfN.get(i10)).longValue() == j10) {
                this.aunfN.remove(i10);
                return true;
            }
        }
        return false;
    }

    public VVpVRy cn2fu(Throwable th2, SFMiYa sFMiYa) {
        return new VVpVRy(th2, sFMiYa);
    }

    public void e0iijGfH() {
        fDw2PHn();
        this.d2pAT = null;
        this.cYUiV = null;
        this.pl7gz = null;
        this.utI2b6 = null;
        this.xDFeab8G = null;
        this.kTQyJgB = null;
        this.qfNLGfG = false;
        this.v5dmPkk = false;
        this.iKLSkMU1 = -1.0f;
        this.qIFPdAS = 0;
        this.rIHX3 = false;
        this.rVVCuD = false;
        this.jG3Kcwxd = false;
        this.pLwVUFgf = false;
        this.x7Pg0Y = false;
        this.lMYBjm1Z = false;
        this.fhDfH = false;
        this.yTL1Gt = false;
        this.fUgw8K = false;
        this.vuQglJb = 0;
        this.rNBr2J6 = false;
    }

    public final boolean e13FQ6() {
        if (this.wF4dOnYr) {
            this.iSYsk6K = 1;
            if (this.rVVCuD || this.pLwVUFgf) {
                this.p6iT88D = 3;
                return false;
            }
            this.p6iT88D = 1;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eLbhX59K() {
        return this.x1WJE9FH;
    }

    public final boolean eS7gMnr(LzHtV lzHtV) throws com.google.android.exoplayer2.IMpOqqn {
        if (YcaGN.eszJ2B0a >= 23 && this.jjhZYMmG != null && this.p6iT88D != 3 && getState() != 0) {
            float fAB0u11 = aB0u11(this.iAc5tE, lzHtV, sgXstV());
            float f10 = this.iKLSkMU1;
            if (f10 == fAB0u11) {
                return true;
            }
            if (fAB0u11 == -1.0f) {
                ajI4U();
                return false;
            }
            if (f10 == -1.0f && fAB0u11 <= this.ytgMq) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fAB0u11);
            this.jjhZYMmG.setParameters(bundle);
            this.iKLSkMU1 = fAB0u11;
        }
        return true;
    }

    public abstract void elpzZmY(LzHtV lzHtV, MediaFormat mediaFormat);

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eszJ2B0a() {
        if (this.egwiL == null) {
            return false;
        }
        if (ydGaB1bU() || r5PETn()) {
            return true;
        }
        return this.v89owQ != -9223372036854775807L && SystemClock.elapsedRealtime() < this.v89owQ;
    }

    public void fDw2PHn() {
        fJF5ikJ();
        xtDvlagA();
        this.v89owQ = -9223372036854775807L;
        this.mMP995 = false;
        this.wF4dOnYr = false;
        this.xKNXp = false;
        this.w8CBmK = false;
        this.fuOP47Cb = false;
        this.rpQQ1bZ = false;
        this.aunfN.clear();
        this.qOG2riO = -9223372036854775807L;
        this.b1ifR025 = -9223372036854775807L;
        HicDZW hicDZW = this.cYUiV;
        if (hicDZW != null) {
            hicDZW.eLbhX59K();
        }
        this.iSYsk6K = 0;
        this.p6iT88D = 0;
        this.vuQglJb = this.fUgw8K ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.U080F
    public void fIz14cTt(boolean z10, boolean z11) {
        this.cb8NZGY = new btej7.N1vNRFSd();
    }

    public final void fJF5ikJ() {
        this.pJRO5 = -1;
        this.qLTwSRg.gmzPK = null;
    }

    public void g6RGH0() {
        try {
            Bv3FS bv3FS = this.jjhZYMmG;
            if (bv3FS != null) {
                bv3FS.release();
                this.cb8NZGY.aXYSYCVY++;
                sxIF4R1(this.utI2b6.eszJ2B0a);
            }
            this.jjhZYMmG = null;
            try {
                MediaCrypto mediaCrypto = this.tsE7SX;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.tsE7SX = null;
                kuaYnerb(null);
                e0iijGfH();
            }
        } catch (Throwable th2) {
            this.jjhZYMmG = null;
            try {
                MediaCrypto mediaCrypto2 = this.tsE7SX;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.tsE7SX = null;
                kuaYnerb(null);
                e0iijGfH();
            }
        }
    }

    public float gGesuy64() {
        return this.mmRtg;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x004a A[SYNTHETIC] */
    public final void h50zL1N(MediaCrypto mediaCrypto, boolean z10) throws AAnYcst {
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        if (this.pl7gz == null) {
            try {
                List listK1RnCK1W = k1RnCK1W(z10);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.pl7gz = arrayDeque;
                if (this.sRtu3PUY) {
                    arrayDeque.addAll(listK1RnCK1W);
                } else if (!listK1RnCK1W.isEmpty()) {
                    this.pl7gz.add((SFMiYa) listK1RnCK1W.get(0));
                }
                this.dUMDR3 = null;
            } catch (IMpOqqn.RFQ3AA8 e10) {
                throw new AAnYcst(this.egwiL, e10, z10, -49998);
            }
        }
        if (this.pl7gz.isEmpty()) {
            throw new AAnYcst(this.egwiL, (Throwable) null, z10, -49999);
        }
        SFMiYa sFMiYa = (SFMiYa) this.pl7gz.peekFirst();
        while (this.jjhZYMmG == null) {
            SFMiYa sFMiYa2 = (SFMiYa) this.pl7gz.peekFirst();
            if (!iqeJCB(sFMiYa2)) {
                return;
            }
            try {
                o2Yc6s8(sFMiYa2, mediaCrypto);
            } catch (Exception e11) {
                if (sFMiYa2 != sFMiYa) {
                    throw e11;
                }
                try {
                    t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    o2Yc6s8(sFMiYa2, mediaCrypto);
                } catch (Exception e12) {
                    String strValueOf = String.valueOf(sFMiYa2);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                    sb2.append("Failed to initialize decoder: ");
                    sb2.append(strValueOf);
                    t3jmd7k.O5Z56VT6.zPJpxWz("MediaCodecRenderer", sb2.toString(), e12);
                    this.pl7gz.removeFirst();
                    aAnYcst = new AAnYcst(this.egwiL, e12, z10, sFMiYa2);
                    xAepMXB(aAnYcst);
                    aAnYcst2 = this.dUMDR3;
                    if (aAnYcst2 == null) {
                        this.dUMDR3 = aAnYcst;
                    } else {
                        this.dUMDR3 = aAnYcst2.copyWithFallbackException(aAnYcst);
                    }
                    if (!this.pl7gz.isEmpty()) {
                        throw this.dUMDR3;
                    }
                }
                String strValueOf2 = String.valueOf(sFMiYa2);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 30);
                sb3.append("Failed to initialize decoder: ");
                sb3.append(strValueOf2);
                t3jmd7k.O5Z56VT6.zPJpxWz("MediaCodecRenderer", sb3.toString(), e12);
                this.pl7gz.removeFirst();
                aAnYcst = new AAnYcst(this.egwiL, e12, z10, sFMiYa2);
                xAepMXB(aAnYcst);
                aAnYcst2 = this.dUMDR3;
                if (aAnYcst2 == null) {
                    this.dUMDR3 = aAnYcst;
                } else {
                    this.dUMDR3 = aAnYcst2.copyWithFallbackException(aAnYcst);
                }
                if (!this.pl7gz.isEmpty()) {
                    throw this.dUMDR3;
                }
            }
        }
        this.pl7gz = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    public btej7.HicDZW hFmLjv(ANa7XE aNa7XE) throws com.google.android.exoplayer2.IMpOqqn {
        int i10;
        boolean z10 = true;
        this.vdTItb1 = true;
        LzHtV lzHtV = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(aNa7XE.aXYSYCVY);
        if (lzHtV.ca3iT == null) {
            throw z3luKc(new IllegalArgumentException(), lzHtV, OTtpwH.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        iQJlO(aNa7XE.eszJ2B0a);
        this.egwiL = lzHtV;
        if (this.j22Ow9vN) {
            this.n9X1Hwmn = true;
            return null;
        }
        Bv3FS bv3FS = this.jjhZYMmG;
        if (bv3FS == null) {
            this.pl7gz = null;
            pwNLHN6();
            return null;
        }
        SFMiYa sFMiYa = this.utI2b6;
        LzHtV lzHtV2 = this.xDFeab8G;
        if (rCZ0V(sFMiYa, lzHtV, this.tEbMphw, this.vzUOf)) {
            ajI4U();
            return new btej7.HicDZW(sFMiYa.eszJ2B0a, lzHtV2, lzHtV, 0, 128);
        }
        boolean z11 = this.vzUOf != this.tEbMphw;
        t3jmd7k.MY3jR.osx7Pl0E(!z11 || YcaGN.eszJ2B0a >= 23);
        btej7.HicDZW hicDZWAkPTh9t = akPTh9t(sFMiYa, lzHtV2, lzHtV);
        int i11 = hicDZWAkPTh9t.zDWsfFRp;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (eS7gMnr(lzHtV)) {
                        this.xDFeab8G = lzHtV;
                        if (z11 && !yRhi0ouT()) {
                            i10 = 2;
                        }
                    } else {
                        i10 = 16;
                    }
                } else if (eS7gMnr(lzHtV)) {
                    this.fUgw8K = true;
                    this.vuQglJb = 1;
                    int i12 = this.qIFPdAS;
                    if (i12 != 2 && (i12 != 1 || lzHtV.ytgMq != lzHtV2.ytgMq || lzHtV.lw3QOa != lzHtV2.lw3QOa)) {
                        z10 = false;
                    }
                    this.xKNXp = z10;
                    this.xDFeab8G = lzHtV;
                    if (z11 && !yRhi0ouT()) {
                        i10 = 2;
                    }
                } else {
                    i10 = 16;
                }
            } else if (eS7gMnr(lzHtV)) {
                this.xDFeab8G = lzHtV;
                if (!z11 ? !e13FQ6() : !yRhi0ouT()) {
                    i10 = 2;
                }
            } else {
                i10 = 16;
            }
            return (hicDZWAkPTh9t.zDWsfFRp != 0 || (this.jjhZYMmG == bv3FS && this.p6iT88D != 3)) ? hicDZWAkPTh9t : new btej7.HicDZW(sFMiYa.eszJ2B0a, lzHtV2, lzHtV, 0, i10);
        }
        ajI4U();
        i10 = 0;
        if (hicDZWAkPTh9t.zDWsfFRp != 0) {
        }
    }

    public final void iQJlO(com.google.android.exoplayer2.drm.LNd998w lNd998w) {
        com.google.android.exoplayer2.drm.LNd998w.ivfTYNl(this.vzUOf, lNd998w);
        this.vzUOf = lNd998w;
    }

    public final boolean iQPti(long j10, long j11) throws com.google.android.exoplayer2.IMpOqqn {
        boolean z10;
        boolean zIxFdeR;
        int iZDWsfFRp;
        if (!r5PETn()) {
            if (this.x7Pg0Y && this.mMP995) {
                try {
                    iZDWsfFRp = this.jjhZYMmG.zDWsfFRp(this.lxTJQA);
                } catch (IllegalStateException unused) {
                    pjLCAo();
                    if (this.x1WJE9FH) {
                        g6RGH0();
                    }
                    return false;
                }
            } else {
                iZDWsfFRp = this.jjhZYMmG.zDWsfFRp(this.lxTJQA);
            }
            if (iZDWsfFRp < 0) {
                if (iZDWsfFRp == -2) {
                    yeAakhkZ();
                    return true;
                }
                if (this.yTL1Gt && (this.jLPNJQ || this.iSYsk6K == 2)) {
                    pjLCAo();
                }
                return false;
            }
            if (this.w8CBmK) {
                this.w8CBmK = false;
                this.jjhZYMmG.releaseOutputBuffer(iZDWsfFRp, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.lxTJQA;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                pjLCAo();
                return false;
            }
            this.t6vEnjR = iZDWsfFRp;
            ByteBuffer outputBuffer = this.jjhZYMmG.getOutputBuffer(iZDWsfFRp);
            this.gCEutX = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.lxTJQA.offset);
                ByteBuffer byteBuffer = this.gCEutX;
                MediaCodec.BufferInfo bufferInfo2 = this.lxTJQA;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.lMYBjm1Z) {
                MediaCodec.BufferInfo bufferInfo3 = this.lxTJQA;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j12 = this.qOG2riO;
                    if (j12 != -9223372036854775807L) {
                        bufferInfo3.presentationTimeUs = j12;
                    }
                }
            }
            this.fuOP47Cb = cSo0B(this.lxTJQA.presentationTimeUs);
            long j13 = this.b1ifR025;
            long j14 = this.lxTJQA.presentationTimeUs;
            this.rpQQ1bZ = j13 == j14;
            tLvuDX9(j14);
        }
        if (this.x7Pg0Y && this.mMP995) {
            try {
                Bv3FS bv3FS = this.jjhZYMmG;
                ByteBuffer byteBuffer2 = this.gCEutX;
                int i10 = this.t6vEnjR;
                MediaCodec.BufferInfo bufferInfo4 = this.lxTJQA;
                z10 = false;
                try {
                    zIxFdeR = ixFdeR(j10, j11, bv3FS, byteBuffer2, i10, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.fuOP47Cb, this.rpQQ1bZ, this.hPPIn);
                } catch (IllegalStateException unused2) {
                    pjLCAo();
                    if (this.x1WJE9FH) {
                        g6RGH0();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            Bv3FS bv3FS2 = this.jjhZYMmG;
            ByteBuffer byteBuffer3 = this.gCEutX;
            int i11 = this.t6vEnjR;
            MediaCodec.BufferInfo bufferInfo5 = this.lxTJQA;
            zIxFdeR = ixFdeR(j10, j11, bv3FS2, byteBuffer3, i11, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.fuOP47Cb, this.rpQQ1bZ, this.hPPIn);
        }
        if (zIxFdeR) {
            rxiMtKDl(this.lxTJQA.presentationTimeUs);
            boolean z11 = (this.lxTJQA.flags & 4) != 0 ? true : z10;
            xtDvlagA();
            if (!z11) {
                return true;
            }
            pjLCAo();
        }
        return z10;
    }

    public boolean iqeJCB(SFMiYa sFMiYa) {
        return true;
    }

    public abstract boolean ixFdeR(long j10, long j11, Bv3FS bv3FS, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, LzHtV lzHtV);

    @Override // com.google.android.exoplayer2.U080F, com.google.android.exoplayer2.GAJbYy
    public final int jdF33N() {
        return 8;
    }

    public final List k1RnCK1W(boolean z10) {
        List listPv6OM = pv6OM(this.cOkM2, this.egwiL, z10);
        if (!listPv6OM.isEmpty() || !z10) {
            return listPv6OM;
        }
        List listPv6OM2 = pv6OM(this.cOkM2, this.egwiL, false);
        if (!listPv6OM2.isEmpty()) {
            String str = this.egwiL.ca3iT;
            String strValueOf = String.valueOf(listPv6OM2);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 99 + strValueOf.length());
            sb2.append("Drm session requires secure decoder for ");
            sb2.append(str);
            sb2.append(", but no secure decoder available. Trying to proceed with ");
            sb2.append(strValueOf);
            sb2.append(".");
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecRenderer", sb2.toString());
        }
        return listPv6OM2;
    }

    public final void k3b39g5() {
        this.cVvgdo = true;
    }

    public abstract void k85yoboL(btej7.W7Cnq5 w7Cnq5);

    public final void kOOHmYh() throws com.google.android.exoplayer2.IMpOqqn {
        t3jmd7k.MY3jR.osx7Pl0E(!this.jLPNJQ);
        ANa7XE aNa7XED3penA = d3penA();
        this.kEFka3.zPJpxWz();
        do {
            this.kEFka3.zPJpxWz();
            int iGOqrBax = gOqrBax(aNa7XED3penA, this.kEFka3, 0);
            if (iGOqrBax == -5) {
                hFmLjv(aNa7XED3penA);
                return;
            }
            if (iGOqrBax != -4) {
                if (iGOqrBax != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.kEFka3.yxejkub()) {
                    this.jLPNJQ = true;
                    return;
                }
                if (this.vdTItb1) {
                    LzHtV lzHtV = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(this.egwiL);
                    this.hPPIn = lzHtV;
                    elpzZmY(lzHtV, null);
                    this.vdTItb1 = false;
                }
                this.kEFka3.n84TFkA9();
            }
        } while (this.nhkrxQ.mK94T(this.kEFka3));
        this.e6J7pX = true;
    }

    public final void kuaYnerb(com.google.android.exoplayer2.drm.LNd998w lNd998w) {
        com.google.android.exoplayer2.drm.LNd998w.ivfTYNl(this.tEbMphw, lNd998w);
        this.tEbMphw = lNd998w;
    }

    public abstract int leZeY(NUIvmoc nUIvmoc, LzHtV lzHtV);

    @Override // com.google.android.exoplayer2.U080F
    public void m7KrVcu() {
        try {
            qCP0O();
            g6RGH0();
        } finally {
            iQJlO(null);
        }
    }

    public final boolean nCkWf(int i10) throws com.google.android.exoplayer2.IMpOqqn {
        ANa7XE aNa7XED3penA = d3penA();
        this.lw3QOa.zPJpxWz();
        int iGOqrBax = gOqrBax(aNa7XED3penA, this.lw3QOa, i10 | 4);
        if (iGOqrBax == -5) {
            hFmLjv(aNa7XED3penA);
            return true;
        }
        if (iGOqrBax != -4 || !this.lw3QOa.yxejkub()) {
            return false;
        }
        this.jLPNJQ = true;
        pjLCAo();
        return false;
    }

    public final zy642j.NUIvmoc nZaGFW(com.google.android.exoplayer2.drm.LNd998w lNd998w) throws com.google.android.exoplayer2.IMpOqqn {
        btej7.AAnYcst aAnYcstZDWsfFRp = lNd998w.zDWsfFRp();
        if (aAnYcstZDWsfFRp == null || (aAnYcstZDWsfFRp instanceof zy642j.NUIvmoc)) {
            return (zy642j.NUIvmoc) aAnYcstZDWsfFRp;
        }
        String strValueOf = String.valueOf(aAnYcstZDWsfFRp);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 43);
        sb2.append("Expecting FrameworkCryptoConfig but found: ");
        sb2.append(strValueOf);
        throw z3luKc(new IllegalArgumentException(sb2.toString()), this.egwiL, OTtpwH.ERROR_CODE_DRM_SCHEME_UNSUPPORTED);
    }

    public final void o2Yc6s8(SFMiYa sFMiYa, MediaCrypto mediaCrypto) {
        String str = sFMiYa.eszJ2B0a;
        int i10 = YcaGN.eszJ2B0a;
        float fAB0u11 = i10 < 23 ? -1.0f : aB0u11(this.iAc5tE, this.egwiL, sgXstV());
        float f10 = fAB0u11 > this.ytgMq ? fAB0u11 : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Bv3FS.MY3jR mY3jRRE2D9ww = rE2D9ww(sFMiYa, this.egwiL, mediaCrypto, f10);
        if (i10 >= 31) {
            MY3jR.eszJ2B0a(mY3jRRE2D9ww, myMyVU());
        }
        try {
            String strValueOf = String.valueOf(str);
            UvR31Td.eszJ2B0a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            this.jjhZYMmG = this.xnFvJEz.eszJ2B0a(mY3jRRE2D9ww);
            UvR31Td.eLbhX59K();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.utI2b6 = sFMiYa;
            this.iKLSkMU1 = f10;
            this.xDFeab8G = this.egwiL;
            this.qIFPdAS = oqgjooY(str);
            this.rIHX3 = htsFy(str, this.xDFeab8G);
            this.rVVCuD = oFBLnx7(str);
            this.jG3Kcwxd = supclA(str);
            this.pLwVUFgf = pXVfQS(str);
            this.x7Pg0Y = baBvqf(str);
            this.lMYBjm1Z = dhljW(str);
            this.fhDfH = gbFHS2(str, this.xDFeab8G);
            this.yTL1Gt = zlPyDfl(sFMiYa) || u4hrVG5i();
            if (this.jjhZYMmG.aXYSYCVY()) {
                this.fUgw8K = true;
                this.vuQglJb = 1;
                this.xKNXp = this.qIFPdAS != 0;
            }
            if ("c2.android.mp3.decoder".equals(sFMiYa.eszJ2B0a)) {
                this.cYUiV = new HicDZW();
            }
            if (getState() == 2) {
                this.v89owQ = SystemClock.elapsedRealtime() + 1000;
            }
            this.cb8NZGY.eszJ2B0a++;
            tV9jQB5(str, mY3jRRE2D9ww, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th2) {
            UvR31Td.eLbhX59K();
            throw th2;
        }
    }

    public final long oG3PNj() {
        return this.jMJwZ;
    }

    public final int oqgjooY(String str) {
        int i10 = YcaGN.eszJ2B0a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = YcaGN.zDWsfFRp;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i10 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = YcaGN.aXYSYCVY;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    public final void pCNha() throws com.google.android.exoplayer2.IMpOqqn {
        try {
            this.tsE7SX.setMediaDrmSession(nZaGFW(this.vzUOf).aXYSYCVY);
            kuaYnerb(this.vzUOf);
            this.iSYsk6K = 0;
            this.p6iT88D = 0;
        } catch (MediaCryptoException e10) {
            throw z3luKc(e10, this.egwiL, OTtpwH.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    public final boolean pGHyP() throws com.google.android.exoplayer2.IMpOqqn {
        int i10;
        if (this.jjhZYMmG == null || (i10 = this.iSYsk6K) == 2 || this.jLPNJQ) {
            return false;
        }
        if (i10 == 0 && yRR2N()) {
            ajI4U();
        }
        if (this.pJRO5 < 0) {
            int iOZ7qYn = this.jjhZYMmG.oZ7qYn();
            this.pJRO5 = iOZ7qYn;
            if (iOZ7qYn < 0) {
                return false;
            }
            this.qLTwSRg.gmzPK = this.jjhZYMmG.getInputBuffer(iOZ7qYn);
            this.qLTwSRg.zPJpxWz();
        }
        if (this.iSYsk6K == 1) {
            if (!this.yTL1Gt) {
                this.mMP995 = true;
                this.jjhZYMmG.queueInputBuffer(this.pJRO5, 0, 0, 0L, 4);
                fJF5ikJ();
            }
            this.iSYsk6K = 2;
            return false;
        }
        if (this.xKNXp) {
            this.xKNXp = false;
            ByteBuffer byteBuffer = this.qLTwSRg.gmzPK;
            byte[] bArr = v8p4FNN;
            byteBuffer.put(bArr);
            this.jjhZYMmG.queueInputBuffer(this.pJRO5, 0, bArr.length, 0L, 0);
            fJF5ikJ();
            this.wF4dOnYr = true;
            return true;
        }
        if (this.vuQglJb == 1) {
            for (int i11 = 0; i11 < this.xDFeab8G.xnFvJEz.size(); i11++) {
                this.qLTwSRg.gmzPK.put((byte[]) this.xDFeab8G.xnFvJEz.get(i11));
            }
            this.vuQglJb = 2;
        }
        int iPosition = this.qLTwSRg.gmzPK.position();
        ANa7XE aNa7XED3penA = d3penA();
        try {
            int iGOqrBax = gOqrBax(aNa7XED3penA, this.qLTwSRg, 0);
            if (zPJpxWz()) {
                this.b1ifR025 = this.qOG2riO;
            }
            if (iGOqrBax == -3) {
                return false;
            }
            if (iGOqrBax == -5) {
                if (this.vuQglJb == 2) {
                    this.qLTwSRg.zPJpxWz();
                    this.vuQglJb = 1;
                }
                hFmLjv(aNa7XED3penA);
                return true;
            }
            if (this.qLTwSRg.yxejkub()) {
                if (this.vuQglJb == 2) {
                    this.qLTwSRg.zPJpxWz();
                    this.vuQglJb = 1;
                }
                this.jLPNJQ = true;
                if (!this.wF4dOnYr) {
                    pjLCAo();
                    return false;
                }
                try {
                    if (!this.yTL1Gt) {
                        this.mMP995 = true;
                        this.jjhZYMmG.queueInputBuffer(this.pJRO5, 0, 0, 0L, 4);
                        fJF5ikJ();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw z3luKc(e10, this.egwiL, YcaGN.fIz14cTt(e10.getErrorCode()));
                }
            }
            if (!this.wF4dOnYr && !this.qLTwSRg.rJCQt16()) {
                this.qLTwSRg.zPJpxWz();
                if (this.vuQglJb == 2) {
                    this.vuQglJb = 1;
                }
                return true;
            }
            boolean zBsO5Vo = this.qLTwSRg.bsO5Vo();
            if (zBsO5Vo) {
                this.qLTwSRg.vo5p9AUA.aXYSYCVY(iPosition);
            }
            if (this.rIHX3 && !zBsO5Vo) {
                t3jmd7k.H8UuVVi.aXYSYCVY(this.qLTwSRg.gmzPK);
                if (this.qLTwSRg.gmzPK.position() == 0) {
                    return true;
                }
                this.rIHX3 = false;
            }
            btej7.W7Cnq5 w7Cnq5 = this.qLTwSRg;
            long jZDWsfFRp = w7Cnq5.xINpNt2d;
            HicDZW hicDZW = this.cYUiV;
            if (hicDZW != null) {
                jZDWsfFRp = hicDZW.zDWsfFRp(this.egwiL, w7Cnq5);
                this.qOG2riO = Math.max(this.qOG2riO, this.cYUiV.aXYSYCVY(this.egwiL));
            }
            long j10 = jZDWsfFRp;
            if (this.qLTwSRg.uYRSwDm()) {
                this.aunfN.add(Long.valueOf(j10));
            }
            if (this.vdTItb1) {
                this.gzG2nSGx.eszJ2B0a(j10, this.egwiL);
                this.vdTItb1 = false;
            }
            this.qOG2riO = Math.max(this.qOG2riO, j10);
            this.qLTwSRg.n84TFkA9();
            if (this.qLTwSRg.uTIfLNK0()) {
                jwHWK(this.qLTwSRg);
            }
            k85yoboL(this.qLTwSRg);
            try {
                if (zBsO5Vo) {
                    this.jjhZYMmG.osx7Pl0E(this.pJRO5, 0, this.qLTwSRg.vo5p9AUA, j10, 0);
                } else {
                    this.jjhZYMmG.queueInputBuffer(this.pJRO5, 0, this.qLTwSRg.gmzPK.limit(), j10, 0);
                }
                fJF5ikJ();
                this.wF4dOnYr = true;
                this.vuQglJb = 0;
                this.cb8NZGY.eLbhX59K++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw z3luKc(e11, this.egwiL, YcaGN.fIz14cTt(e11.getErrorCode()));
            }
        } catch (btej7.W7Cnq5.MY3jR e12) {
            xAepMXB(e12);
            nCkWf(0);
            zgyCN88q();
            return true;
        }
    }

    public final Bv3FS pIeOLUO0() {
        return this.jjhZYMmG;
    }

    public final boolean pe41HzYS(long j10) {
        return this.gWHlGdCk == -9223372036854775807L || SystemClock.elapsedRealtime() - j10 < this.gWHlGdCk;
    }

    public final void pfHToxF(LzHtV lzHtV) {
        qCP0O();
        String str = lzHtV.ca3iT;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.nhkrxQ.fk0tr(32);
        } else {
            this.nhkrxQ.fk0tr(1);
        }
        this.j22Ow9vN = true;
    }

    public final void pjLCAo() throws com.google.android.exoplayer2.IMpOqqn {
        int i10 = this.p6iT88D;
        if (i10 == 1) {
            zgyCN88q();
            return;
        }
        if (i10 == 2) {
            zgyCN88q();
            pCNha();
        } else if (i10 == 3) {
            wzitIAJ8();
        } else {
            this.x1WJE9FH = true;
            bYzRfh();
        }
    }

    public abstract List pv6OM(NUIvmoc nUIvmoc, LzHtV lzHtV, boolean z10);

    public final void pwNLHN6() throws com.google.android.exoplayer2.IMpOqqn {
        LzHtV lzHtV;
        if (this.jjhZYMmG != null || this.j22Ow9vN || (lzHtV = this.egwiL) == null) {
            return;
        }
        if (this.vzUOf == null && tF6en9aP(lzHtV)) {
            pfHToxF(this.egwiL);
            return;
        }
        kuaYnerb(this.vzUOf);
        String str = this.egwiL.ca3iT;
        com.google.android.exoplayer2.drm.LNd998w lNd998w = this.tEbMphw;
        if (lNd998w != null) {
            if (this.tsE7SX == null) {
                zy642j.NUIvmoc nUIvmocNZaGFW = nZaGFW(lNd998w);
                if (nUIvmocNZaGFW != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(nUIvmocNZaGFW.eszJ2B0a, nUIvmocNZaGFW.aXYSYCVY);
                        this.tsE7SX = mediaCrypto;
                        this.rNBr2J6 = !nUIvmocNZaGFW.eLbhX59K && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e10) {
                        throw z3luKc(e10, this.egwiL, OTtpwH.ERROR_CODE_DRM_SYSTEM_ERROR);
                    }
                } else if (this.tEbMphw.aXYSYCVY() == null) {
                    return;
                }
            }
            if (zy642j.NUIvmoc.zDWsfFRp) {
                int state = this.tEbMphw.getState();
                if (state == 1) {
                    com.google.android.exoplayer2.drm.LNd998w.MY3jR mY3jR = (com.google.android.exoplayer2.drm.LNd998w.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.tEbMphw.aXYSYCVY());
                    throw z3luKc(mY3jR, this.egwiL, mY3jR.errorCode);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            h50zL1N(this.tsE7SX, this.rNBr2J6);
        } catch (AAnYcst e11) {
            throw z3luKc(e11, this.egwiL, OTtpwH.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    public final void qCP0O() {
        this.n9X1Hwmn = false;
        this.nhkrxQ.zPJpxWz();
        this.kEFka3.zPJpxWz();
        this.e6J7pX = false;
        this.j22Ow9vN = false;
    }

    public final void r1Qlf(com.google.android.exoplayer2.IMpOqqn iMpOqqn) {
        this.d2pAT = iMpOqqn;
    }

    public final boolean r5PETn() {
        return this.t6vEnjR >= 0;
    }

    public final boolean rCZ0V(SFMiYa sFMiYa, LzHtV lzHtV, com.google.android.exoplayer2.drm.LNd998w lNd998w, com.google.android.exoplayer2.drm.LNd998w lNd998w2) {
        zy642j.NUIvmoc nUIvmocNZaGFW;
        if (lNd998w == lNd998w2) {
            return false;
        }
        if (lNd998w2 == null || lNd998w == null || YcaGN.eszJ2B0a < 23) {
            return true;
        }
        UUID uuid = com.google.android.exoplayer2.O5Z56VT6.ivfTYNl;
        if (uuid.equals(lNd998w.oZ7qYn()) || uuid.equals(lNd998w2.oZ7qYn()) || (nUIvmocNZaGFW = nZaGFW(lNd998w2)) == null) {
            return true;
        }
        return !sFMiYa.dUI84 && (nUIvmocNZaGFW.eLbhX59K ? false : lNd998w2.rjljd6i(lzHtV.ca3iT));
    }

    public abstract Bv3FS.MY3jR rE2D9ww(SFMiYa sFMiYa, LzHtV lzHtV, MediaCrypto mediaCrypto, float f10);

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public void rJCQt16(long j10, long j11) throws com.google.android.exoplayer2.IMpOqqn {
        boolean z10 = false;
        if (this.cVvgdo) {
            this.cVvgdo = false;
            pjLCAo();
        }
        com.google.android.exoplayer2.IMpOqqn iMpOqqn = this.d2pAT;
        if (iMpOqqn != null) {
            this.d2pAT = null;
            throw iMpOqqn;
        }
        try {
            if (this.x1WJE9FH) {
                bYzRfh();
                return;
            }
            if (this.egwiL != null || nCkWf(2)) {
                pwNLHN6();
                if (this.j22Ow9vN) {
                    UvR31Td.eszJ2B0a("bypassRender");
                    while (wZvYQ(j10, j11)) {
                    }
                    UvR31Td.eLbhX59K();
                } else if (this.jjhZYMmG != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    UvR31Td.eszJ2B0a("drainAndFeed");
                    while (iQPti(j10, j11) && pe41HzYS(jElapsedRealtime)) {
                    }
                    while (pGHyP() && pe41HzYS(jElapsedRealtime)) {
                    }
                    UvR31Td.eLbhX59K();
                } else {
                    this.cb8NZGY.zDWsfFRp += jNLC3lHE(j10);
                    nCkWf(1);
                }
                this.cb8NZGY.eLbhX59K();
            }
        } catch (IllegalStateException e10) {
            if (!bJd1xA(e10)) {
                throw e10;
            }
            xAepMXB(e10);
            if (YcaGN.eszJ2B0a >= 21 && rD35B(e10)) {
                z10 = true;
            }
            if (z10) {
                g6RGH0();
            }
            throw egsKh(cn2fu(e10, cNOKsX()), this.egwiL, z10, OTtpwH.ERROR_CODE_DECODING_FAILED);
        }
    }

    public void rxiMtKDl(long j10) {
        while (true) {
            int i10 = this.uvpAZ;
            if (i10 == 0 || j10 < this.jac3rpKK[0]) {
                return;
            }
            long[] jArr = this.c7YX1WU9;
            this.kZTVc = jArr[0];
            this.jMJwZ = this.unpHX[0];
            int i11 = i10 - 1;
            this.uvpAZ = i11;
            System.arraycopy(jArr, 1, jArr, 0, i11);
            long[] jArr2 = this.unpHX;
            System.arraycopy(jArr2, 1, jArr2, 0, this.uvpAZ);
            long[] jArr3 = this.jac3rpKK;
            System.arraycopy(jArr3, 1, jArr3, 0, this.uvpAZ);
            jQ1un5PA();
        }
    }

    @Override // com.google.android.exoplayer2.U080F
    public void sVizei(long j10, boolean z10) throws com.google.android.exoplayer2.IMpOqqn {
        this.jLPNJQ = false;
        this.x1WJE9FH = false;
        this.cVvgdo = false;
        if (this.j22Ow9vN) {
            this.nhkrxQ.zPJpxWz();
            this.kEFka3.zPJpxWz();
            this.e6J7pX = false;
        } else {
            ax4dV();
        }
        if (this.gzG2nSGx.q1ORKN() > 0) {
            this.vdTItb1 = true;
        }
        this.gzG2nSGx.eLbhX59K();
        int i10 = this.uvpAZ;
        if (i10 != 0) {
            this.jMJwZ = this.unpHX[i10 - 1];
            this.kZTVc = this.c7YX1WU9[i10 - 1];
            this.uvpAZ = 0;
        }
    }

    public final MediaFormat sgCXktTD() {
        return this.kTQyJgB;
    }

    public abstract void sxIF4R1(String str);

    public boolean tF6en9aP(LzHtV lzHtV) {
        return false;
    }

    public final void tLvuDX9(long j10) {
        LzHtV lzHtV = (LzHtV) this.gzG2nSGx.zPJpxWz(j10);
        if (lzHtV == null && this.qfNLGfG) {
            lzHtV = (LzHtV) this.gzG2nSGx.rjljd6i();
        }
        if (lzHtV != null) {
            this.hPPIn = lzHtV;
        } else if (!this.qfNLGfG || this.hPPIn == null) {
            return;
        }
        elpzZmY(this.hPPIn, this.kTQyJgB);
        this.qfNLGfG = false;
    }

    public abstract void tV9jQB5(String str, Bv3FS.MY3jR mY3jR, long j10, long j11);

    public boolean u4hrVG5i() {
        return false;
    }

    public final boolean wZvYQ(long j10, long j11) throws com.google.android.exoplayer2.IMpOqqn {
        boolean z10;
        t3jmd7k.MY3jR.osx7Pl0E(!this.x1WJE9FH);
        if (this.nhkrxQ.gA0EO()) {
            GU39Hcg gU39Hcg = this.nhkrxQ;
            z10 = false;
            if (!ixFdeR(j10, j11, null, gU39Hcg.gmzPK, this.t6vEnjR, 0, gU39Hcg.jdF33N(), this.nhkrxQ.nyeBEo(), this.nhkrxQ.uYRSwDm(), this.nhkrxQ.yxejkub(), this.hPPIn)) {
                return false;
            }
            rxiMtKDl(this.nhkrxQ.wtGiK9b());
            this.nhkrxQ.zPJpxWz();
        } else {
            z10 = false;
        }
        if (this.jLPNJQ) {
            this.x1WJE9FH = true;
            return z10;
        }
        if (this.e6J7pX) {
            t3jmd7k.MY3jR.osx7Pl0E(this.nhkrxQ.mK94T(this.kEFka3));
            this.e6J7pX = z10;
        }
        if (this.n9X1Hwmn) {
            if (this.nhkrxQ.gA0EO()) {
                return true;
            }
            qCP0O();
            this.n9X1Hwmn = z10;
            pwNLHN6();
            if (!this.j22Ow9vN) {
                return z10;
            }
        }
        kOOHmYh();
        if (this.nhkrxQ.gA0EO()) {
            this.nhkrxQ.n84TFkA9();
        }
        if (this.nhkrxQ.gA0EO() || this.jLPNJQ || this.n9X1Hwmn) {
            return true;
        }
        return z10;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public void wtGiK9b(float f10, float f11) throws com.google.android.exoplayer2.IMpOqqn {
        this.mmRtg = f10;
        this.iAc5tE = f11;
        eS7gMnr(this.xDFeab8G);
    }

    public final void wzitIAJ8() throws com.google.android.exoplayer2.IMpOqqn {
        g6RGH0();
        pwNLHN6();
    }

    public abstract void xAepMXB(Exception exc);

    public final void xtDvlagA() {
        this.t6vEnjR = -1;
        this.gCEutX = null;
    }

    public boolean yRR2N() {
        return false;
    }

    public final boolean yRhi0ouT() throws com.google.android.exoplayer2.IMpOqqn {
        if (this.wF4dOnYr) {
            this.iSYsk6K = 1;
            if (this.rVVCuD || this.pLwVUFgf) {
                this.p6iT88D = 3;
                return false;
            }
            this.p6iT88D = 2;
        } else {
            pCNha();
        }
        return true;
    }

    public final void yeAakhkZ() {
        this.v5dmPkk = true;
        MediaFormat outputFormat = this.jjhZYMmG.getOutputFormat();
        if (this.qIFPdAS != 0 && outputFormat.getInteger(p497q7.SFMiYa.WIDTH) == 32 && outputFormat.getInteger("height") == 32) {
            this.w8CBmK = true;
            return;
        }
        if (this.fhDfH) {
            outputFormat.setInteger("channel-count", 1);
        }
        this.kTQyJgB = outputFormat;
        this.qfNLGfG = true;
    }

    @Override // com.google.android.exoplayer2.U080F
    public void yiLiUsMh(LzHtV[] lzHtVArr, long j10, long j11) {
        if (this.jMJwZ == -9223372036854775807L) {
            t3jmd7k.MY3jR.osx7Pl0E(this.kZTVc == -9223372036854775807L);
            this.kZTVc = j10;
            this.jMJwZ = j11;
            return;
        }
        int i10 = this.uvpAZ;
        long[] jArr = this.unpHX;
        if (i10 == jArr.length) {
            long j12 = jArr[i10 - 1];
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Too many stream changes, so dropping offset: ");
            sb2.append(j12);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecRenderer", sb2.toString());
        } else {
            this.uvpAZ = i10 + 1;
        }
        long[] jArr2 = this.c7YX1WU9;
        int i11 = this.uvpAZ;
        jArr2[i11 - 1] = j10;
        this.unpHX[i11 - 1] = j11;
        this.jac3rpKK[i11 - 1] = this.qOG2riO;
    }

    public final void zgyCN88q() {
        try {
            this.jjhZYMmG.flush();
        } finally {
            fDw2PHn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends Exception {
        private static final int CUSTOM_ERROR_CODE_BASE = -50000;
        private static final int DECODER_QUERY_ERROR = -49998;
        private static final int NO_SUITABLE_DECODER_ERROR = -49999;
        public final SFMiYa codecInfo;
        public final String diagnosticInfo;
        public final AAnYcst fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public AAnYcst(LzHtV lzHtV, Throwable th2, boolean z10, int i10) {
            String strValueOf = String.valueOf(lzHtV);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
            sb2.append("Decoder init failed: [");
            sb2.append(i10);
            sb2.append("], ");
            sb2.append(strValueOf);
            this(sb2.toString(), th2, lzHtV.ca3iT, z10, null, buildCustomDiagnosticInfo(i10), null);
        }

        private static String buildCustomDiagnosticInfo(int i10) {
            String str = i10 < 0 ? "neg_" : "";
            int iAbs = Math.abs(i10);
            StringBuilder sb2 = new StringBuilder(str.length() + 71);
            sb2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb2.append(str);
            sb2.append(iAbs);
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public AAnYcst copyWithFallbackException(AAnYcst aAnYcst) {
            return new AAnYcst(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, aAnYcst);
        }

        private static String getDiagnosticInfoV21(Throwable th2) {
            if (th2 instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th2).getDiagnosticInfo();
            }
            return null;
        }

        public AAnYcst(LzHtV lzHtV, Throwable th2, boolean z10, SFMiYa sFMiYa) {
            String str = sFMiYa.eszJ2B0a;
            String strValueOf = String.valueOf(lzHtV);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + strValueOf.length());
            sb2.append("Decoder init failed: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(strValueOf);
            this(sb2.toString(), th2, lzHtV.ca3iT, z10, sFMiYa, YcaGN.eszJ2B0a >= 21 ? getDiagnosticInfoV21(th2) : null, null);
        }

        private AAnYcst(String str, Throwable th2, String str2, boolean z10, SFMiYa sFMiYa, String str3, AAnYcst aAnYcst) {
            super(str, th2);
            this.mimeType = str2;
            this.secureDecoderRequired = z10;
            this.codecInfo = sFMiYa;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = aAnYcst;
        }
    }

    public void bYzRfh() {
    }

    @Override // com.google.android.exoplayer2.U080F
    public void hOK23P5() {
    }

    public void jQ1un5PA() {
    }

    @Override // com.google.android.exoplayer2.U080F
    public void rrOpSI() {
    }

    public void jwHWK(btej7.W7Cnq5 w7Cnq5) {
    }
}
