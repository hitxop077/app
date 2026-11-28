package q57uv07c;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.Xad7syi;
import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import w071tq0.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd implements JmXmcSi {
    public static boolean htsFy = false;
    public ByteBuffer aNB31q;
    public final RFQ3AA8 aXYSYCVY;
    public boolean akPTh9t;
    public q57uv07c.N1vNRFSd bsO5Vo;
    public int bzHsCEa;
    public HicDZW c1pvtY;
    public long ceTXybVl;
    public float d3penA;
    public final q57uv07c.HicDZW[] dUI84;
    public Xad7syi eImdmIyv;
    public final boolean eLbhX59K;
    public int eTQUrp;
    public boolean egsKh;
    public final q57uv07c.GU39Hcg eszJ2B0a;
    public q57uv07c.HicDZW[] f4bPf;
    public byte[] fIz14cTt;
    public int fk0tr;
    public long gA0EO;
    public boolean gOqrBax;
    public boolean hOK23P5;
    public final ECK8f ivfTYNl;
    public JmXmcSi.RFQ3AA8 jAM6dcNA;
    public H8UuVVi jNLC3lHE;
    public long jdF33N;
    public boolean kOOHmYh;
    public int m7KrVcu;
    public ByteBuffer mK94T;
    public final LNd998w mTWLV;
    public ByteBuffer[] myMyVU;
    public AudioTrack n84TFkA9;
    public long nyeBEo;
    public final ConditionVariable oZ7qYn;
    public boolean oqgjooY;
    public final q57uv07c.HicDZW[] osx7Pl0E;
    public XbU7b oyaOvpOs;
    public final int q1ORKN;
    public final boolean qLLw0g;
    public CPitRVD rJCQt16;
    public final XR9Xco rjljd6i;
    public boolean rrOpSI;
    public XbU7b rtsRj;
    public HicDZW sMxPLer;
    public int sVizei;
    public ByteBuffer sgXstV;
    public Bv3FS uTIfLNK0;
    public final JQAVH uYRSwDm;
    public long wZvYQ;
    public long wtGiK9b;
    public int ydGaB1bU;
    public boolean yiLiUsMh;
    public final JQAVH yxejkub;
    public boolean z3luKc;
    public final RkdvoZ zDWsfFRp;
    public final ArrayDeque zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static void eszJ2B0a(AudioTrack audioTrack, CPitRVD cPitRVD) {
            LogSessionId logSessionIdEszJ2B0a = cPitRVD.eszJ2B0a();
            if (logSessionIdEszJ2B0a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdEszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Bv3FS {
        public final AudioTrack$StreamEventCallback aXYSYCVY;
        public final Handler eszJ2B0a = new Handler();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends AudioTrack$StreamEventCallback {
            public final /* synthetic */ ZKBAd eszJ2B0a;

            public MY3jR(ZKBAd zKBAd) {
                this.eszJ2B0a = zKBAd;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                t3jmd7k.MY3jR.osx7Pl0E(audioTrack == ZKBAd.this.n84TFkA9);
                if (ZKBAd.this.jAM6dcNA == null || !ZKBAd.this.yiLiUsMh) {
                    return;
                }
                ZKBAd.this.jAM6dcNA.osx7Pl0E();
            }

            public void onTearDown(AudioTrack audioTrack) {
                t3jmd7k.MY3jR.osx7Pl0E(audioTrack == ZKBAd.this.n84TFkA9);
                if (ZKBAd.this.jAM6dcNA == null || !ZKBAd.this.yiLiUsMh) {
                    return;
                }
                ZKBAd.this.jAM6dcNA.osx7Pl0E();
            }
        }

        public Bv3FS() {
            this.aXYSYCVY = new MY3jR(ZKBAd.this);
        }

        public void aXYSYCVY(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.aXYSYCVY);
            this.eszJ2B0a.removeCallbacksAndMessages(null);
        }

        public void eszJ2B0a(AudioTrack audioTrack) {
            Handler handler = this.eszJ2B0a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new jjxrs.Jg4Z0Io9(handler), this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends RuntimeException {
        public /* synthetic */ GU39Hcg(String str, MY3jR mY3jR) {
            this(str);
        }

        private GU39Hcg(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
        public final boolean aXYSYCVY;
        public final long eLbhX59K;
        public final Xad7syi eszJ2B0a;
        public final long zDWsfFRp;

        public /* synthetic */ HicDZW(Xad7syi xad7syi, boolean z10, long j10, long j11, MY3jR mY3jR) {
            this(xad7syi, z10, j10, j11);
        }

        public HicDZW(Xad7syi xad7syi, boolean z10, long j10, long j11) {
            this.eszJ2B0a = xad7syi;
            this.aXYSYCVY = z10;
            this.eLbhX59K = j10;
            this.zDWsfFRp = j11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH {
        public Exception aXYSYCVY;
        public long eLbhX59K;
        public final long eszJ2B0a;

        public JQAVH(long j10) {
            this.eszJ2B0a = j10;
        }

        public void aXYSYCVY(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = exc;
                this.eLbhX59K = this.eszJ2B0a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.eLbhX59K) {
                Exception exc2 = this.aXYSYCVY;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.aXYSYCVY;
                eszJ2B0a();
                throw exc3;
            }
        }

        public void eszJ2B0a() {
            this.aXYSYCVY = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        public static final LNd998w eszJ2B0a = new UjGBKKw.MY3jR().dUI84();

        int eszJ2B0a(int i10, int i11, int i12, int i13, int i14, double d10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Lx1jI implements XR9Xco.MY3jR {
        public Lx1jI() {
        }

        @Override // q57uv07c.XR9Xco.MY3jR
        public void aXYSYCVY(long j10) {
            if (ZKBAd.this.jAM6dcNA != null) {
                ZKBAd.this.jAM6dcNA.aXYSYCVY(j10);
            }
        }

        @Override // q57uv07c.XR9Xco.MY3jR
        public void eLbhX59K(long j10, long j11, long j12, long j13) {
            long jBzHsCEa = ZKBAd.this.bzHsCEa();
            long jJNLC3lHE = ZKBAd.this.jNLC3lHE();
            StringBuilder sb2 = new StringBuilder(180);
            sb2.append("Spurious audio timestamp (system clock mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            sb2.append(jBzHsCEa);
            sb2.append(", ");
            sb2.append(jJNLC3lHE);
            String string = sb2.toString();
            if (ZKBAd.htsFy) {
                throw new GU39Hcg(string, null);
            }
            t3jmd7k.O5Z56VT6.rjljd6i("DefaultAudioSink", string);
        }

        @Override // q57uv07c.XR9Xco.MY3jR
        public void eszJ2B0a(long j10, long j11, long j12, long j13) {
            long jBzHsCEa = ZKBAd.this.bzHsCEa();
            long jJNLC3lHE = ZKBAd.this.jNLC3lHE();
            StringBuilder sb2 = new StringBuilder(182);
            sb2.append("Spurious audio timestamp (frame position mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            sb2.append(jBzHsCEa);
            sb2.append(", ");
            sb2.append(jJNLC3lHE);
            String string = sb2.toString();
            if (ZKBAd.htsFy) {
                throw new GU39Hcg(string, null);
            }
            t3jmd7k.O5Z56VT6.rjljd6i("DefaultAudioSink", string);
        }

        @Override // q57uv07c.XR9Xco.MY3jR
        public void ivfTYNl(long j10) {
            StringBuilder sb2 = new StringBuilder(61);
            sb2.append("Ignoring impossibly large audio latency: ");
            sb2.append(j10);
            t3jmd7k.O5Z56VT6.rjljd6i("DefaultAudioSink", sb2.toString());
        }

        @Override // q57uv07c.XR9Xco.MY3jR
        public void zDWsfFRp(int i10, long j10) {
            if (ZKBAd.this.jAM6dcNA != null) {
                ZKBAd.this.jAM6dcNA.eLbhX59K(i10, j10, SystemClock.elapsedRealtime() - ZKBAd.this.wZvYQ);
            }
        }

        public /* synthetic */ Lx1jI(ZKBAd zKBAd, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Thread {
        public final /* synthetic */ AudioTrack njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, AudioTrack audioTrack) {
            super(str);
            this.njNibPNp = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.njNibPNp.flush();
                this.njNibPNp.release();
            } finally {
                ZKBAd.this.oZ7qYn.open();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public RFQ3AA8 aXYSYCVY;
        public boolean eLbhX59K;
        public q57uv07c.GU39Hcg eszJ2B0a = q57uv07c.GU39Hcg.eLbhX59K;
        public int ivfTYNl = 0;
        public LNd998w osx7Pl0E = LNd998w.eszJ2B0a;
        public boolean zDWsfFRp;

        public N1vNRFSd dUI84(q57uv07c.GU39Hcg gU39Hcg) {
            t3jmd7k.MY3jR.ivfTYNl(gU39Hcg);
            this.eszJ2B0a = gU39Hcg;
            return this;
        }

        public N1vNRFSd oZ7qYn(boolean z10) {
            this.zDWsfFRp = z10;
            return this;
        }

        public ZKBAd osx7Pl0E() {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new W7Cnq5(new q57uv07c.HicDZW[0]);
            }
            return new ZKBAd(this, null);
        }

        public N1vNRFSd rjljd6i(boolean z10) {
            this.eLbhX59K = z10;
            return this;
        }

        public N1vNRFSd zPJpxWz(int i10) {
            this.ivfTYNl = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        Xad7syi aXYSYCVY(Xad7syi xad7syi);

        long eLbhX59K();

        q57uv07c.HicDZW[] eszJ2B0a();

        boolean ivfTYNl(boolean z10);

        long zDWsfFRp(long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 implements RFQ3AA8 {
        public final BgOcqi aXYSYCVY;
        public final Kuh1mAB7 eLbhX59K;
        public final q57uv07c.HicDZW[] eszJ2B0a;

        public W7Cnq5(q57uv07c.HicDZW... hicDZWArr) {
            this(hicDZWArr, new BgOcqi(), new Kuh1mAB7());
        }

        @Override // q57uv07c.ZKBAd.RFQ3AA8
        public Xad7syi aXYSYCVY(Xad7syi xad7syi) {
            this.eLbhX59K.oZ7qYn(xad7syi.njNibPNp);
            this.eLbhX59K.dUI84(xad7syi.vo5p9AUA);
            return xad7syi;
        }

        @Override // q57uv07c.ZKBAd.RFQ3AA8
        public long eLbhX59K() {
            return this.aXYSYCVY.yxejkub();
        }

        @Override // q57uv07c.ZKBAd.RFQ3AA8
        public q57uv07c.HicDZW[] eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // q57uv07c.ZKBAd.RFQ3AA8
        public boolean ivfTYNl(boolean z10) {
            this.aXYSYCVY.n84TFkA9(z10);
            return z10;
        }

        @Override // q57uv07c.ZKBAd.RFQ3AA8
        public long zDWsfFRp(long j10) {
            return this.eLbhX59K.osx7Pl0E(j10);
        }

        public W7Cnq5(q57uv07c.HicDZW[] hicDZWArr, BgOcqi bgOcqi, Kuh1mAB7 kuh1mAB7) {
            q57uv07c.HicDZW[] hicDZWArr2 = new q57uv07c.HicDZW[hicDZWArr.length + 2];
            this.eszJ2B0a = hicDZWArr2;
            System.arraycopy(hicDZWArr, 0, hicDZWArr2, 0, hicDZWArr.length);
            this.aXYSYCVY = bgOcqi;
            this.eLbhX59K = kuh1mAB7;
            hicDZWArr2[hicDZWArr.length] = bgOcqi;
            hicDZWArr2[hicDZWArr.length + 1] = kuh1mAB7;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public final int aXYSYCVY;
        public final int dUI84;
        public final int eLbhX59K;
        public final LzHtV eszJ2B0a;
        public final int ivfTYNl;
        public final int oZ7qYn;
        public final int osx7Pl0E;
        public final q57uv07c.HicDZW[] rjljd6i;
        public final int zDWsfFRp;

        public XbU7b(LzHtV lzHtV, int i10, int i11, int i12, int i13, int i14, int i15, int i16, q57uv07c.HicDZW[] hicDZWArr) {
            this.eszJ2B0a = lzHtV;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = i13;
            this.osx7Pl0E = i14;
            this.dUI84 = i15;
            this.oZ7qYn = i16;
            this.rjljd6i = hicDZWArr;
        }

        public static AudioAttributes rjljd6i(q57uv07c.N1vNRFSd n1vNRFSd, boolean z10) {
            return z10 ? zPJpxWz() : n1vNRFSd.aXYSYCVY();
        }

        public static AudioAttributes zPJpxWz() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public boolean aXYSYCVY(XbU7b xbU7b) {
            return xbU7b.eLbhX59K == this.eLbhX59K && xbU7b.dUI84 == this.dUI84 && xbU7b.ivfTYNl == this.ivfTYNl && xbU7b.osx7Pl0E == this.osx7Pl0E && xbU7b.zDWsfFRp == this.zDWsfFRp;
        }

        public final AudioTrack dUI84(q57uv07c.N1vNRFSd n1vNRFSd, int i10) {
            int iAkPTh9t = t3jmd7k.YcaGN.akPTh9t(n1vNRFSd.gmzPK);
            return i10 == 0 ? new AudioTrack(iAkPTh9t, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, 1) : new AudioTrack(iAkPTh9t, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, 1, i10);
        }

        public XbU7b eLbhX59K(int i10) {
            return new XbU7b(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, i10, this.rjljd6i);
        }

        public AudioTrack eszJ2B0a(boolean z10, q57uv07c.N1vNRFSd n1vNRFSd, int i10) throws JmXmcSi.AAnYcst {
            try {
                AudioTrack audioTrackZDWsfFRp = zDWsfFRp(z10, n1vNRFSd, i10);
                int state = audioTrackZDWsfFRp.getState();
                if (state == 1) {
                    return audioTrackZDWsfFRp;
                }
                try {
                    audioTrackZDWsfFRp.release();
                } catch (Exception unused) {
                }
                throw new JmXmcSi.AAnYcst(state, this.ivfTYNl, this.osx7Pl0E, this.oZ7qYn, this.eszJ2B0a, q1ORKN(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new JmXmcSi.AAnYcst(0, this.ivfTYNl, this.osx7Pl0E, this.oZ7qYn, this.eszJ2B0a, q1ORKN(), e10);
            }
        }

        public final AudioTrack ivfTYNl(boolean z10, q57uv07c.N1vNRFSd n1vNRFSd, int i10) {
            return new AudioTrack(rjljd6i(n1vNRFSd, z10), ZKBAd.sgXstV(this.ivfTYNl, this.osx7Pl0E, this.dUI84), this.oZ7qYn, 1, i10);
        }

        public long oZ7qYn(long j10) {
            return (j10 * 1000000) / ((long) this.ivfTYNl);
        }

        public final AudioTrack osx7Pl0E(boolean z10, q57uv07c.N1vNRFSd n1vNRFSd, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(rjljd6i(n1vNRFSd, z10)).setAudioFormat(ZKBAd.sgXstV(this.ivfTYNl, this.osx7Pl0E, this.dUI84)).setTransferMode(1).setBufferSizeInBytes(this.oZ7qYn).setSessionId(i10).setOffloadedPlayback(this.eLbhX59K == 1).build();
        }

        public boolean q1ORKN() {
            return this.eLbhX59K == 1;
        }

        public long qLLw0g(long j10) {
            return (j10 * 1000000) / ((long) this.eszJ2B0a.unpHX);
        }

        public final AudioTrack zDWsfFRp(boolean z10, q57uv07c.N1vNRFSd n1vNRFSd, int i10) {
            int i11 = t3jmd7k.YcaGN.eszJ2B0a;
            if (i11 >= 29) {
                return osx7Pl0E(z10, n1vNRFSd, i10);
            }
            return i11 >= 21 ? ivfTYNl(z10, n1vNRFSd, i10) : dUI84(n1vNRFSd, i10);
        }
    }

    public /* synthetic */ ZKBAd(N1vNRFSd n1vNRFSd, MY3jR mY3jR) {
        this(n1vNRFSd);
    }

    public static int aNB31q(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        t3jmd7k.MY3jR.osx7Pl0E(minBufferSize != -2);
        return minBufferSize;
    }

    public static void e13FQ6(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    public static int fIz14cTt(int i10) {
        int i11 = t3jmd7k.YcaGN.eszJ2B0a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(t3jmd7k.YcaGN.aXYSYCVY) && i10 == 1) {
            i10 = 2;
        }
        return t3jmd7k.YcaGN.jdF33N(i10);
    }

    public static boolean htsFy(LzHtV lzHtV, q57uv07c.GU39Hcg gU39Hcg) {
        return sVizei(lzHtV, gU39Hcg) != null;
    }

    public static int m7KrVcu(int i10, ByteBuffer byteBuffer) {
        switch (i10) {
            case 5:
            case 6:
            case 18:
                return q57uv07c.AAnYcst.zDWsfFRp(byteBuffer);
            case 7:
            case 8:
                return QChIE25g.ivfTYNl(byteBuffer);
            case 9:
                int iUTIfLNK0 = QLaNltKD.uTIfLNK0(t3jmd7k.YcaGN.fk0tr(byteBuffer, byteBuffer.position()));
                if (iUTIfLNK0 != -1) {
                    return iUTIfLNK0;
                }
                throw new IllegalArgumentException();
            case 10:
                return RedirectTrail.MAX_SERIALIZED_LEN;
            case 11:
            case 12:
                return EmiUtil.EMI_PLAN_REQUEST_CODE;
            case 13:
            default:
                StringBuilder sb2 = new StringBuilder(38);
                sb2.append("Unexpected audio encoding: ");
                sb2.append(i10);
                throw new IllegalStateException(sb2.toString());
            case 14:
                int iEszJ2B0a = q57uv07c.AAnYcst.eszJ2B0a(byteBuffer);
                if (iEszJ2B0a == -1) {
                    return 0;
                }
                return q57uv07c.AAnYcst.oZ7qYn(byteBuffer, iEszJ2B0a) * 16;
            case 15:
                return ConstantsKt.MINIMUM_BLOCK_SIZE;
            case 16:
                return RedirectTrail.MAX_SERIALIZED_LEN;
            case 17:
                return q57uv07c.RFQ3AA8.eLbhX59K(byteBuffer);
        }
    }

    public static boolean oqgjooY(AudioTrack audioTrack) {
        return t3jmd7k.YcaGN.eszJ2B0a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public static void qCP0O(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    public static int rrOpSI(int i10, int i11) {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i12 = 8; i12 > 0; i12--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(t3jmd7k.YcaGN.jdF33N(i12)).build(), audioAttributesBuild)) {
                return i12;
            }
        }
        return 0;
    }

    public static Pair sVizei(LzHtV lzHtV, q57uv07c.GU39Hcg gU39Hcg) {
        int iZDWsfFRp = t3jmd7k.XR9Xco.zDWsfFRp((String) t3jmd7k.MY3jR.ivfTYNl(lzHtV.ca3iT), lzHtV.dNE3s);
        int iRrOpSI = 6;
        if (iZDWsfFRp != 5 && iZDWsfFRp != 6 && iZDWsfFRp != 18 && iZDWsfFRp != 17 && iZDWsfFRp != 7 && iZDWsfFRp != 8 && iZDWsfFRp != 14) {
            return null;
        }
        if (iZDWsfFRp == 18 && !gU39Hcg.osx7Pl0E(18)) {
            iZDWsfFRp = 6;
        } else if (iZDWsfFRp == 8 && !gU39Hcg.osx7Pl0E(8)) {
            iZDWsfFRp = 7;
        }
        if (!gU39Hcg.osx7Pl0E(iZDWsfFRp)) {
            return null;
        }
        if (iZDWsfFRp != 18) {
            iRrOpSI = lzHtV.c7YX1WU9;
            if (iRrOpSI > gU39Hcg.ivfTYNl()) {
                return null;
            }
        } else if (t3jmd7k.YcaGN.eszJ2B0a >= 29) {
            int i10 = lzHtV.unpHX;
            if (i10 == -1) {
                i10 = 48000;
            }
            iRrOpSI = rrOpSI(18, i10);
            if (iRrOpSI == 0) {
                t3jmd7k.O5Z56VT6.rjljd6i("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                return null;
            }
        }
        int iFIz14cTt = fIz14cTt(iRrOpSI);
        if (iFIz14cTt == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iZDWsfFRp), Integer.valueOf(iFIz14cTt));
    }

    public static AudioFormat sgXstV(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    public static boolean wZvYQ(int i10) {
        return (t3jmd7k.YcaGN.eszJ2B0a >= 24 && i10 == -6) || i10 == -32;
    }

    public static int zgyCN88q(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    @Override // q57uv07c.JmXmcSi
    public boolean aXYSYCVY(LzHtV lzHtV) {
        return jAM6dcNA(lzHtV) != 0;
    }

    public final void ajI4U() {
        q57uv07c.HicDZW[] hicDZWArr = this.oyaOvpOs.rjljd6i;
        ArrayList arrayList = new ArrayList();
        for (q57uv07c.HicDZW hicDZW : hicDZWArr) {
            if (hicDZW.isActive()) {
                arrayList.add(hicDZW);
            } else {
                hicDZW.flush();
            }
        }
        int size = arrayList.size();
        this.f4bPf = (q57uv07c.HicDZW[]) arrayList.toArray(new q57uv07c.HicDZW[size]);
        this.myMyVU = new ByteBuffer[size];
        myMyVU();
    }

    public final boolean akPTh9t() {
        return this.n84TFkA9 != null;
    }

    public final int ax4dV(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (t3jmd7k.YcaGN.eszJ2B0a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.mK94T == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.mK94T = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.mK94T.putInt(1431633921);
        }
        if (this.eTQUrp == 0) {
            this.mK94T.putInt(4, i10);
            this.mK94T.putLong(8, j10 * 1000);
            this.mK94T.position(0);
            this.eTQUrp = i10;
        }
        int iRemaining = this.mK94T.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.mK94T, iRemaining, 1);
            if (iWrite < 0) {
                this.eTQUrp = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iZgyCN88q = zgyCN88q(audioTrack, byteBuffer, i10);
        if (iZgyCN88q < 0) {
            this.eTQUrp = 0;
            return iZgyCN88q;
        }
        this.eTQUrp -= iZgyCN88q;
        return iZgyCN88q;
    }

    public final void baBvqf(long j10) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.f4bPf.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.myMyVU[i10 - 1];
            } else {
                byteBuffer = this.sgXstV;
                if (byteBuffer == null) {
                    byteBuffer = q57uv07c.HicDZW.eszJ2B0a;
                }
            }
            if (i10 == length) {
                pGHyP(byteBuffer, j10);
            } else {
                q57uv07c.HicDZW hicDZW = this.f4bPf[i10];
                if (i10 > this.m7KrVcu) {
                    hicDZW.aXYSYCVY(byteBuffer);
                }
                ByteBuffer byteBufferIvfTYNl = hicDZW.ivfTYNl();
                this.myMyVU[i10] = byteBufferIvfTYNl;
                if (byteBufferIvfTYNl.hasRemaining()) {
                    i10++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i10--;
            }
        }
    }

    @Override // q57uv07c.JmXmcSi
    public void bsO5Vo(LzHtV lzHtV, int i10, int[] iArr) throws JmXmcSi.MY3jR {
        int i11;
        int iIntValue;
        int iIntValue2;
        int i12;
        int i13;
        q57uv07c.HicDZW[] hicDZWArr;
        int i14;
        int iKOOHmYh;
        int i15;
        int[] iArr2;
        if ("audio/raw".equals(lzHtV.ca3iT)) {
            t3jmd7k.MY3jR.eszJ2B0a(t3jmd7k.YcaGN.yRhi0ouT(lzHtV.jac3rpKK));
            int iKOOHmYh2 = t3jmd7k.YcaGN.kOOHmYh(lzHtV.jac3rpKK, lzHtV.c7YX1WU9);
            q57uv07c.HicDZW[] hicDZWArr2 = iQPti(lzHtV.jac3rpKK) ? this.dUI84 : this.osx7Pl0E;
            this.ivfTYNl.uYRSwDm(lzHtV.egwiL, lzHtV.hPPIn);
            if (t3jmd7k.YcaGN.eszJ2B0a < 21 && lzHtV.c7YX1WU9 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i16 = 0; i16 < 6; i16++) {
                    iArr2[i16] = i16;
                }
            } else {
                iArr2 = iArr;
            }
            this.zDWsfFRp.q1ORKN(iArr2);
            q57uv07c.HicDZW.MY3jR mY3jR = new q57uv07c.HicDZW.MY3jR(lzHtV.unpHX, lzHtV.c7YX1WU9, lzHtV.jac3rpKK);
            for (q57uv07c.HicDZW hicDZW : hicDZWArr2) {
                try {
                    q57uv07c.HicDZW.MY3jR mY3jREszJ2B0a = hicDZW.eszJ2B0a(mY3jR);
                    if (hicDZW.isActive()) {
                        mY3jR = mY3jREszJ2B0a;
                    }
                } catch (q57uv07c.HicDZW.AAnYcst e10) {
                    throw new JmXmcSi.MY3jR(e10, lzHtV);
                }
            }
            iIntValue = mY3jR.eLbhX59K;
            i11 = mY3jR.eszJ2B0a;
            iIntValue2 = t3jmd7k.YcaGN.jdF33N(mY3jR.aXYSYCVY);
            q57uv07c.HicDZW[] hicDZWArr3 = hicDZWArr2;
            i14 = iKOOHmYh2;
            hicDZWArr = hicDZWArr3;
            i13 = 0;
            iKOOHmYh = t3jmd7k.YcaGN.kOOHmYh(iIntValue, mY3jR.aXYSYCVY);
        } else {
            q57uv07c.HicDZW[] hicDZWArr4 = new q57uv07c.HicDZW[0];
            i11 = lzHtV.unpHX;
            if (rCZ0V(lzHtV, this.bsO5Vo)) {
                iIntValue = t3jmd7k.XR9Xco.zDWsfFRp((String) t3jmd7k.MY3jR.ivfTYNl(lzHtV.ca3iT), lzHtV.dNE3s);
                iIntValue2 = t3jmd7k.YcaGN.jdF33N(lzHtV.c7YX1WU9);
                i12 = 1;
            } else {
                Pair pairSVizei = sVizei(lzHtV, this.eszJ2B0a);
                if (pairSVizei == null) {
                    String strValueOf = String.valueOf(lzHtV);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                    sb2.append("Unable to configure passthrough for: ");
                    sb2.append(strValueOf);
                    throw new JmXmcSi.MY3jR(sb2.toString(), lzHtV);
                }
                iIntValue = ((Integer) pairSVizei.first).intValue();
                iIntValue2 = ((Integer) pairSVizei.second).intValue();
                i12 = 2;
            }
            i13 = i12;
            hicDZWArr = hicDZWArr4;
            i14 = -1;
            iKOOHmYh = -1;
        }
        int i17 = iIntValue;
        int i18 = i11;
        if (i10 != 0) {
            i15 = i10;
        } else {
            int iEszJ2B0a = this.mTWLV.eszJ2B0a(aNB31q(i18, iIntValue2, i17), i17, i13, iKOOHmYh, i18, this.qLLw0g ? 8.0d : 1.0d);
            i17 = i17;
            i15 = iEszJ2B0a;
        }
        if (i17 == 0) {
            String strValueOf2 = String.valueOf(lzHtV);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 48);
            sb3.append("Invalid output encoding (mode=");
            sb3.append(i13);
            sb3.append(") for: ");
            sb3.append(strValueOf2);
            throw new JmXmcSi.MY3jR(sb3.toString(), lzHtV);
        }
        if (iIntValue2 != 0) {
            this.akPTh9t = false;
            XbU7b xbU7b = new XbU7b(lzHtV, i14, i13, iKOOHmYh, i18, iIntValue2, i17, i15, hicDZWArr);
            if (akPTh9t()) {
                this.rtsRj = xbU7b;
                return;
            } else {
                this.oyaOvpOs = xbU7b;
                return;
            }
        }
        String strValueOf3 = String.valueOf(lzHtV);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 54);
        sb4.append("Invalid output channel config (mode=");
        sb4.append(i13);
        sb4.append(") for: ");
        sb4.append(strValueOf3);
        throw new JmXmcSi.MY3jR(sb4.toString(), lzHtV);
    }

    public final long bzHsCEa() {
        XbU7b xbU7b = this.oyaOvpOs;
        return xbU7b.eLbhX59K == 0 ? this.nyeBEo / ((long) xbU7b.aXYSYCVY) : this.wtGiK9b;
    }

    public final AudioTrack ceTXybVl(XbU7b xbU7b) throws JmXmcSi.AAnYcst {
        try {
            return xbU7b.eszJ2B0a(this.kOOHmYh, this.bsO5Vo, this.bzHsCEa);
        } catch (JmXmcSi.AAnYcst e10) {
            JmXmcSi.RFQ3AA8 rfq3aa8 = this.jAM6dcNA;
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a(e10);
            }
            throw e10;
        }
    }

    public final void cn2fu() {
        if (akPTh9t()) {
            if (t3jmd7k.YcaGN.eszJ2B0a >= 21) {
                qCP0O(this.n84TFkA9, this.d3penA);
            } else {
                e13FQ6(this.n84TFkA9, this.d3penA);
            }
        }
    }

    public final AudioTrack d3penA() throws JmXmcSi.AAnYcst {
        try {
            return ceTXybVl((XbU7b) t3jmd7k.MY3jR.ivfTYNl(this.oyaOvpOs));
        } catch (JmXmcSi.AAnYcst e10) {
            XbU7b xbU7b = this.oyaOvpOs;
            if (xbU7b.oZ7qYn > 1000000) {
                XbU7b xbU7bELbhX59K = xbU7b.eLbhX59K(1000000);
                try {
                    AudioTrack audioTrackCeTXybVl = ceTXybVl(xbU7bELbhX59K);
                    this.oyaOvpOs = xbU7bELbhX59K;
                    return audioTrackCeTXybVl;
                } catch (JmXmcSi.AAnYcst e11) {
                    e10.addSuppressed(e11);
                    dhljW();
                    throw e10;
                }
            }
            dhljW();
            throw e10;
        }
    }

    @Override // q57uv07c.JmXmcSi
    public void dUI84() {
        if (this.kOOHmYh) {
            this.kOOHmYh = false;
            flush();
        }
    }

    public final void dhljW() {
        if (this.oyaOvpOs.q1ORKN()) {
            this.akPTh9t = true;
        }
    }

    @Override // q57uv07c.JmXmcSi
    public boolean eLbhX59K() {
        if (akPTh9t()) {
            return this.rrOpSI && !q1ORKN();
        }
        return true;
    }

    public final long egsKh(long j10) {
        return j10 + this.oyaOvpOs.oZ7qYn(this.aXYSYCVY.eLbhX59K());
    }

    @Override // q57uv07c.JmXmcSi
    public void eszJ2B0a() {
        this.yiLiUsMh = false;
        if (akPTh9t() && this.rjljd6i.rJCQt16()) {
            this.n84TFkA9.pause();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final boolean f4bPf() {
        /*
            r9 = this;
            int r0 = r9.m7KrVcu
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.m7KrVcu = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.m7KrVcu
            q57uv07c.HicDZW[] r5 = r9.f4bPf
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.zDWsfFRp()
        L1f:
            r9.baBvqf(r7)
            boolean r0 = r4.eLbhX59K()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.m7KrVcu
            int r0 = r0 + r1
            r9.m7KrVcu = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.aNB31q
            if (r0 == 0) goto L3b
            r9.pGHyP(r0, r7)
            java.nio.ByteBuffer r0 = r9.aNB31q
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.m7KrVcu = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q57uv07c.ZKBAd.f4bPf():boolean");
    }

    public final void fk0tr(long j10) {
        Xad7syi xad7syiAXYSYCVY = yRhi0ouT() ? this.aXYSYCVY.aXYSYCVY(ydGaB1bU()) : Xad7syi.zYD7SXW6;
        boolean zIvfTYNl = yRhi0ouT() ? this.aXYSYCVY.ivfTYNl(gOqrBax()) : false;
        this.zPJpxWz.add(new HicDZW(xad7syiAXYSYCVY, zIvfTYNl, Math.max(0L, j10), this.oyaOvpOs.oZ7qYn(jNLC3lHE()), null));
        ajI4U();
        JmXmcSi.RFQ3AA8 rfq3aa8 = this.jAM6dcNA;
        if (rfq3aa8 != null) {
            rfq3aa8.onSkipSilenceEnabledChanged(zIvfTYNl);
        }
    }

    @Override // q57uv07c.JmXmcSi
    public void flush() {
        if (akPTh9t()) {
            oFBLnx7();
            if (this.rjljd6i.zPJpxWz()) {
                this.n84TFkA9.pause();
            }
            if (oqgjooY(this.n84TFkA9)) {
                ((Bv3FS) t3jmd7k.MY3jR.ivfTYNl(this.uTIfLNK0)).aXYSYCVY(this.n84TFkA9);
            }
            AudioTrack audioTrack = this.n84TFkA9;
            this.n84TFkA9 = null;
            if (t3jmd7k.YcaGN.eszJ2B0a < 21 && !this.gOqrBax) {
                this.bzHsCEa = 0;
            }
            XbU7b xbU7b = this.rtsRj;
            if (xbU7b != null) {
                this.oyaOvpOs = xbU7b;
                this.rtsRj = null;
            }
            this.rjljd6i.jAM6dcNA();
            this.oZ7qYn.close();
            new MY3jR("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.yxejkub.eszJ2B0a();
        this.uYRSwDm.eszJ2B0a();
    }

    public boolean gOqrBax() {
        return hOK23P5().aXYSYCVY;
    }

    public final void gbFHS2(Xad7syi xad7syi, boolean z10) {
        HicDZW hicDZWHOK23P5 = hOK23P5();
        if (xad7syi.equals(hicDZWHOK23P5.eszJ2B0a) && z10 == hicDZWHOK23P5.aXYSYCVY) {
            return;
        }
        HicDZW hicDZW = new HicDZW(xad7syi, z10, -9223372036854775807L, -9223372036854775807L, null);
        if (akPTh9t()) {
            this.sMxPLer = hicDZW;
        } else {
            this.c1pvtY = hicDZW;
        }
    }

    public final HicDZW hOK23P5() {
        HicDZW hicDZW = this.sMxPLer;
        if (hicDZW != null) {
            return hicDZW;
        }
        return !this.zPJpxWz.isEmpty() ? (HicDZW) this.zPJpxWz.getLast() : this.c1pvtY;
    }

    public final boolean iQPti(int i10) {
        return this.eLbhX59K && t3jmd7k.YcaGN.ajI4U(i10);
    }

    @Override // q57uv07c.JmXmcSi
    public void ivfTYNl(Xad7syi xad7syi) {
        Xad7syi xad7syi2 = new Xad7syi(t3jmd7k.YcaGN.yxejkub(xad7syi.njNibPNp, 0.1f, 8.0f), t3jmd7k.YcaGN.yxejkub(xad7syi.vo5p9AUA, 0.1f, 8.0f));
        if (!this.qLLw0g || t3jmd7k.YcaGN.eszJ2B0a < 23) {
            gbFHS2(xad7syi2, gOqrBax());
        } else {
            supclA(xad7syi2);
        }
    }

    @Override // q57uv07c.JmXmcSi
    public int jAM6dcNA(LzHtV lzHtV) {
        if (!"audio/raw".equals(lzHtV.ca3iT)) {
            return ((this.akPTh9t || !rCZ0V(lzHtV, this.bsO5Vo)) && !htsFy(lzHtV, this.eszJ2B0a)) ? 0 : 2;
        }
        if (t3jmd7k.YcaGN.yRhi0ouT(lzHtV.jac3rpKK)) {
            int i10 = lzHtV.jac3rpKK;
            return (i10 == 2 || (this.eLbhX59K && i10 == 4)) ? 2 : 1;
        }
        int i11 = lzHtV.jac3rpKK;
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Invalid PCM encoding: ");
        sb2.append(i11);
        t3jmd7k.O5Z56VT6.rjljd6i("DefaultAudioSink", sb2.toString());
        return 0;
    }

    public final long jNLC3lHE() {
        XbU7b xbU7b = this.oyaOvpOs;
        return xbU7b.eLbhX59K == 0 ? this.jdF33N / ((long) xbU7b.zDWsfFRp) : this.gA0EO;
    }

    public final void kOOHmYh() throws JmXmcSi.AAnYcst {
        CPitRVD cPitRVD;
        this.oZ7qYn.block();
        AudioTrack audioTrackD3penA = d3penA();
        this.n84TFkA9 = audioTrackD3penA;
        if (oqgjooY(audioTrackD3penA)) {
            zlPyDfl(this.n84TFkA9);
            if (this.q1ORKN != 3) {
                AudioTrack audioTrack = this.n84TFkA9;
                LzHtV lzHtV = this.oyaOvpOs.eszJ2B0a;
                audioTrack.setOffloadDelayPadding(lzHtV.egwiL, lzHtV.hPPIn);
            }
        }
        if (t3jmd7k.YcaGN.eszJ2B0a >= 31 && (cPitRVD = this.rJCQt16) != null) {
            AAnYcst.eszJ2B0a(this.n84TFkA9, cPitRVD);
        }
        this.bzHsCEa = this.n84TFkA9.getAudioSessionId();
        XR9Xco xR9Xco = this.rjljd6i;
        AudioTrack audioTrack2 = this.n84TFkA9;
        XbU7b xbU7b = this.oyaOvpOs;
        xR9Xco.oyaOvpOs(audioTrack2, xbU7b.eLbhX59K == 2, xbU7b.dUI84, xbU7b.zDWsfFRp, xbU7b.oZ7qYn);
        cn2fu();
        int i10 = this.jNLC3lHE.eszJ2B0a;
        if (i10 != 0) {
            this.n84TFkA9.attachAuxEffect(i10);
            this.n84TFkA9.setAuxEffectSendLevel(this.jNLC3lHE.aXYSYCVY);
        }
        this.egsKh = true;
    }

    @Override // q57uv07c.JmXmcSi
    public boolean mTWLV(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.sgXstV;
        t3jmd7k.MY3jR.eszJ2B0a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.rtsRj != null) {
            if (!f4bPf()) {
                return false;
            }
            if (this.rtsRj.aXYSYCVY(this.oyaOvpOs)) {
                this.oyaOvpOs = this.rtsRj;
                this.rtsRj = null;
                if (oqgjooY(this.n84TFkA9) && this.q1ORKN != 3) {
                    this.n84TFkA9.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.n84TFkA9;
                    LzHtV lzHtV = this.oyaOvpOs.eszJ2B0a;
                    audioTrack.setOffloadDelayPadding(lzHtV.egwiL, lzHtV.hPPIn);
                    this.oqgjooY = true;
                }
            } else {
                pXVfQS();
                if (q1ORKN()) {
                    return false;
                }
                flush();
            }
            fk0tr(j10);
        }
        if (!akPTh9t()) {
            try {
                kOOHmYh();
            } catch (JmXmcSi.AAnYcst e10) {
                if (e10.isRecoverable) {
                    throw e10;
                }
                this.uYRSwDm.aXYSYCVY(e10);
                return false;
            }
        }
        this.uYRSwDm.eszJ2B0a();
        if (this.egsKh) {
            this.ceTXybVl = Math.max(0L, j10);
            this.z3luKc = false;
            this.egsKh = false;
            if (this.qLLw0g && t3jmd7k.YcaGN.eszJ2B0a >= 23) {
                supclA(this.eImdmIyv);
            }
            fk0tr(j10);
            if (this.yiLiUsMh) {
                zDWsfFRp();
            }
        }
        if (!this.rjljd6i.q1ORKN(jNLC3lHE())) {
            return false;
        }
        if (this.sgXstV == null) {
            t3jmd7k.MY3jR.eszJ2B0a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            XbU7b xbU7b = this.oyaOvpOs;
            if (xbU7b.eLbhX59K != 0 && this.fk0tr == 0) {
                int iM7KrVcu = m7KrVcu(xbU7b.dUI84, byteBuffer);
                this.fk0tr = iM7KrVcu;
                if (iM7KrVcu == 0) {
                    return true;
                }
            }
            if (this.sMxPLer != null) {
                if (!f4bPf()) {
                    return false;
                }
                fk0tr(j10);
                this.sMxPLer = null;
            }
            long jQLLw0g = this.ceTXybVl + this.oyaOvpOs.qLLw0g(bzHsCEa() - this.ivfTYNl.q1ORKN());
            if (!this.z3luKc && Math.abs(jQLLw0g - j10) > 200000) {
                this.jAM6dcNA.eszJ2B0a(new JmXmcSi.LNd998w(j10, jQLLw0g));
                this.z3luKc = true;
            }
            if (this.z3luKc) {
                if (!f4bPf()) {
                    return false;
                }
                long j11 = j10 - jQLLw0g;
                this.ceTXybVl += j11;
                this.z3luKc = false;
                fk0tr(j10);
                JmXmcSi.RFQ3AA8 rfq3aa8 = this.jAM6dcNA;
                if (rfq3aa8 != null && j11 != 0) {
                    rfq3aa8.ivfTYNl();
                }
            }
            if (this.oyaOvpOs.eLbhX59K == 0) {
                this.nyeBEo += (long) byteBuffer.remaining();
            } else {
                this.wtGiK9b += (long) (this.fk0tr * i10);
            }
            this.sgXstV = byteBuffer;
            this.ydGaB1bU = i10;
        }
        baBvqf(j10);
        if (!this.sgXstV.hasRemaining()) {
            this.sgXstV = null;
            this.ydGaB1bU = 0;
            return true;
        }
        if (!this.rjljd6i.qLLw0g(jNLC3lHE())) {
            return false;
        }
        t3jmd7k.O5Z56VT6.rjljd6i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    public final void myMyVU() {
        int i10 = 0;
        while (true) {
            q57uv07c.HicDZW[] hicDZWArr = this.f4bPf;
            if (i10 >= hicDZWArr.length) {
                return;
            }
            q57uv07c.HicDZW hicDZW = hicDZWArr[i10];
            hicDZW.flush();
            this.myMyVU[i10] = hicDZW.ivfTYNl();
            i10++;
        }
    }

    @Override // q57uv07c.JmXmcSi
    public void n84TFkA9() {
        this.z3luKc = true;
    }

    public final void oFBLnx7() {
        this.nyeBEo = 0L;
        this.wtGiK9b = 0L;
        this.jdF33N = 0L;
        this.gA0EO = 0L;
        this.oqgjooY = false;
        this.fk0tr = 0;
        this.c1pvtY = new HicDZW(ydGaB1bU(), gOqrBax(), 0L, 0L, null);
        this.ceTXybVl = 0L;
        this.sMxPLer = null;
        this.zPJpxWz.clear();
        this.sgXstV = null;
        this.ydGaB1bU = 0;
        this.aNB31q = null;
        this.hOK23P5 = false;
        this.rrOpSI = false;
        this.m7KrVcu = -1;
        this.mK94T = null;
        this.eTQUrp = 0;
        this.ivfTYNl.uTIfLNK0();
        myMyVU();
    }

    @Override // q57uv07c.JmXmcSi
    public void oZ7qYn() {
        if (t3jmd7k.YcaGN.eszJ2B0a < 25) {
            flush();
            return;
        }
        this.yxejkub.eszJ2B0a();
        this.uYRSwDm.eszJ2B0a();
        if (akPTh9t()) {
            oFBLnx7();
            if (this.rjljd6i.zPJpxWz()) {
                this.n84TFkA9.pause();
            }
            this.n84TFkA9.flush();
            this.rjljd6i.jAM6dcNA();
            XR9Xco xR9Xco = this.rjljd6i;
            AudioTrack audioTrack = this.n84TFkA9;
            XbU7b xbU7b = this.oyaOvpOs;
            xR9Xco.oyaOvpOs(audioTrack, xbU7b.eLbhX59K == 2, xbU7b.dUI84, xbU7b.zDWsfFRp, xbU7b.oZ7qYn);
            this.egsKh = true;
        }
    }

    @Override // q57uv07c.JmXmcSi
    public Xad7syi osx7Pl0E() {
        return this.qLLw0g ? this.eImdmIyv : ydGaB1bU();
    }

    @Override // q57uv07c.JmXmcSi
    public long oyaOvpOs(boolean z10) {
        if (!akPTh9t() || this.egsKh) {
            return Long.MIN_VALUE;
        }
        return egsKh(z3luKc(Math.min(this.rjljd6i.zDWsfFRp(z10), this.oyaOvpOs.oZ7qYn(jNLC3lHE()))));
    }

    public final void pGHyP(ByteBuffer byteBuffer, long j10) throws Exception {
        ZKBAd zKBAd;
        ByteBuffer byteBuffer2;
        int iZgyCN88q;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.aNB31q;
            if (byteBuffer3 != null) {
                t3jmd7k.MY3jR.eszJ2B0a(byteBuffer3 == byteBuffer);
            } else {
                this.aNB31q = byteBuffer;
                if (t3jmd7k.YcaGN.eszJ2B0a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.fIz14cTt;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.fIz14cTt = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.fIz14cTt, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.sVizei = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (t3jmd7k.YcaGN.eszJ2B0a < 21) {
                int iELbhX59K = this.rjljd6i.eLbhX59K(this.jdF33N);
                if (iELbhX59K > 0) {
                    iZgyCN88q = this.n84TFkA9.write(this.fIz14cTt, this.sVizei, Math.min(iRemaining2, iELbhX59K));
                    if (iZgyCN88q > 0) {
                        this.sVizei += iZgyCN88q;
                        byteBuffer.position(byteBuffer.position() + iZgyCN88q);
                    }
                } else {
                    iZgyCN88q = 0;
                }
                zKBAd = this;
                byteBuffer2 = byteBuffer;
            } else if (this.kOOHmYh) {
                t3jmd7k.MY3jR.osx7Pl0E(j10 != -9223372036854775807L);
                zKBAd = this;
                byteBuffer2 = byteBuffer;
                iZgyCN88q = zKBAd.ax4dV(this.n84TFkA9, byteBuffer2, iRemaining2, j10);
            } else {
                zKBAd = this;
                byteBuffer2 = byteBuffer;
                iZgyCN88q = zgyCN88q(zKBAd.n84TFkA9, byteBuffer2, iRemaining2);
            }
            zKBAd.wZvYQ = SystemClock.elapsedRealtime();
            if (iZgyCN88q < 0) {
                boolean zWZvYQ = wZvYQ(iZgyCN88q);
                if (zWZvYQ) {
                    dhljW();
                }
                JmXmcSi.N1vNRFSd n1vNRFSd = new JmXmcSi.N1vNRFSd(iZgyCN88q, zKBAd.oyaOvpOs.eszJ2B0a, zWZvYQ);
                JmXmcSi.RFQ3AA8 rfq3aa8 = zKBAd.jAM6dcNA;
                if (rfq3aa8 != null) {
                    rfq3aa8.eszJ2B0a(n1vNRFSd);
                }
                if (n1vNRFSd.isRecoverable) {
                    throw n1vNRFSd;
                }
                zKBAd.yxejkub.aXYSYCVY(n1vNRFSd);
                return;
            }
            zKBAd.yxejkub.eszJ2B0a();
            if (oqgjooY(zKBAd.n84TFkA9)) {
                long j11 = zKBAd.gA0EO;
                if (j11 > 0) {
                    zKBAd.oqgjooY = false;
                }
                if (zKBAd.yiLiUsMh && zKBAd.jAM6dcNA != null && iZgyCN88q < iRemaining2 && !zKBAd.oqgjooY) {
                    zKBAd.jAM6dcNA.zDWsfFRp(zKBAd.rjljd6i.ivfTYNl(j11));
                }
            }
            int i10 = zKBAd.oyaOvpOs.eLbhX59K;
            if (i10 == 0) {
                zKBAd.jdF33N += (long) iZgyCN88q;
            }
            if (iZgyCN88q == iRemaining2) {
                if (i10 != 0) {
                    t3jmd7k.MY3jR.osx7Pl0E(byteBuffer2 == zKBAd.sgXstV);
                    zKBAd.gA0EO += (long) (zKBAd.fk0tr * zKBAd.ydGaB1bU);
                }
                zKBAd.aNB31q = null;
            }
        }
    }

    public final void pXVfQS() {
        if (this.hOK23P5) {
            return;
        }
        this.hOK23P5 = true;
        this.rjljd6i.oZ7qYn(jNLC3lHE());
        this.n84TFkA9.stop();
        this.eTQUrp = 0;
    }

    @Override // q57uv07c.JmXmcSi
    public boolean q1ORKN() {
        return akPTh9t() && this.rjljd6i.rjljd6i(jNLC3lHE());
    }

    @Override // q57uv07c.JmXmcSi
    public void qLLw0g() {
        t3jmd7k.MY3jR.osx7Pl0E(t3jmd7k.YcaGN.eszJ2B0a >= 21);
        t3jmd7k.MY3jR.osx7Pl0E(this.gOqrBax);
        if (this.kOOHmYh) {
            return;
        }
        this.kOOHmYh = true;
        flush();
    }

    public final boolean rCZ0V(LzHtV lzHtV, q57uv07c.N1vNRFSd n1vNRFSd) {
        int iZDWsfFRp;
        int iJdF33N;
        int iYiLiUsMh;
        if (t3jmd7k.YcaGN.eszJ2B0a < 29 || this.q1ORKN == 0 || (iZDWsfFRp = t3jmd7k.XR9Xco.zDWsfFRp((String) t3jmd7k.MY3jR.ivfTYNl(lzHtV.ca3iT), lzHtV.dNE3s)) == 0 || (iJdF33N = t3jmd7k.YcaGN.jdF33N(lzHtV.c7YX1WU9)) == 0 || (iYiLiUsMh = yiLiUsMh(sgXstV(lzHtV.unpHX, iJdF33N, iZDWsfFRp), n1vNRFSd.aXYSYCVY())) == 0) {
            return false;
        }
        if (iYiLiUsMh == 1) {
            return ((lzHtV.egwiL != 0 || lzHtV.hPPIn != 0) && (this.q1ORKN == 1)) ? false : true;
        }
        if (iYiLiUsMh == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // q57uv07c.JmXmcSi
    public void rJCQt16(JmXmcSi.RFQ3AA8 rfq3aa8) {
        this.jAM6dcNA = rfq3aa8;
    }

    @Override // q57uv07c.JmXmcSi
    public void reset() {
        flush();
        for (q57uv07c.HicDZW hicDZW : this.osx7Pl0E) {
            hicDZW.reset();
        }
        for (q57uv07c.HicDZW hicDZW2 : this.dUI84) {
            hicDZW2.reset();
        }
        this.yiLiUsMh = false;
        this.akPTh9t = false;
    }

    @Override // q57uv07c.JmXmcSi
    public void rjljd6i(q57uv07c.N1vNRFSd n1vNRFSd) {
        if (this.bsO5Vo.equals(n1vNRFSd)) {
            return;
        }
        this.bsO5Vo = n1vNRFSd;
        if (this.kOOHmYh) {
            return;
        }
        flush();
    }

    @Override // q57uv07c.JmXmcSi
    public void rtsRj() {
        if (!this.rrOpSI && akPTh9t() && f4bPf()) {
            pXVfQS();
            this.rrOpSI = true;
        }
    }

    @Override // q57uv07c.JmXmcSi
    public void sMxPLer(boolean z10) {
        gbFHS2(ydGaB1bU(), z10);
    }

    public final void supclA(Xad7syi xad7syi) {
        if (akPTh9t()) {
            try {
                this.n84TFkA9.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(xad7syi.njNibPNp).setPitch(xad7syi.vo5p9AUA).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                t3jmd7k.O5Z56VT6.zPJpxWz("DefaultAudioSink", "Failed to set playback params", e10);
            }
            xad7syi = new Xad7syi(this.n84TFkA9.getPlaybackParams().getSpeed(), this.n84TFkA9.getPlaybackParams().getPitch());
            this.rjljd6i.n84TFkA9(xad7syi.njNibPNp);
        }
        this.eImdmIyv = xad7syi;
    }

    @Override // q57uv07c.JmXmcSi
    public void uTIfLNK0(CPitRVD cPitRVD) {
        this.rJCQt16 = cPitRVD;
    }

    @Override // q57uv07c.JmXmcSi
    public void uYRSwDm(int i10) {
        if (this.bzHsCEa != i10) {
            this.bzHsCEa = i10;
            this.gOqrBax = i10 != 0;
            flush();
        }
    }

    public final boolean yRhi0ouT() {
        return (this.kOOHmYh || !"audio/raw".equals(this.oyaOvpOs.eszJ2B0a.ca3iT) || iQPti(this.oyaOvpOs.eszJ2B0a.jac3rpKK)) ? false : true;
    }

    public final Xad7syi ydGaB1bU() {
        return hOK23P5().eszJ2B0a;
    }

    public final int yiLiUsMh(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i10 = t3jmd7k.YcaGN.eszJ2B0a;
        if (i10 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i10 == 30 && t3jmd7k.YcaGN.zDWsfFRp.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    @Override // q57uv07c.JmXmcSi
    public void yxejkub(H8UuVVi h8UuVVi) {
        if (this.jNLC3lHE.equals(h8UuVVi)) {
            return;
        }
        int i10 = h8UuVVi.eszJ2B0a;
        float f10 = h8UuVVi.aXYSYCVY;
        AudioTrack audioTrack = this.n84TFkA9;
        if (audioTrack != null) {
            if (this.jNLC3lHE.eszJ2B0a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.n84TFkA9.setAuxEffectSendLevel(f10);
            }
        }
        this.jNLC3lHE = h8UuVVi;
    }

    public final long z3luKc(long j10) {
        while (!this.zPJpxWz.isEmpty() && j10 >= ((HicDZW) this.zPJpxWz.getFirst()).zDWsfFRp) {
            this.c1pvtY = (HicDZW) this.zPJpxWz.remove();
        }
        HicDZW hicDZW = this.c1pvtY;
        long j11 = j10 - hicDZW.zDWsfFRp;
        if (hicDZW.eszJ2B0a.equals(Xad7syi.zYD7SXW6)) {
            return this.c1pvtY.eLbhX59K + j11;
        }
        if (this.zPJpxWz.isEmpty()) {
            return this.c1pvtY.eLbhX59K + this.aXYSYCVY.zDWsfFRp(j11);
        }
        HicDZW hicDZW2 = (HicDZW) this.zPJpxWz.getFirst();
        return hicDZW2.eLbhX59K - t3jmd7k.YcaGN.yiLiUsMh(hicDZW2.zDWsfFRp - j10, this.c1pvtY.eszJ2B0a.njNibPNp);
    }

    @Override // q57uv07c.JmXmcSi
    public void zDWsfFRp() {
        this.yiLiUsMh = true;
        if (akPTh9t()) {
            this.rjljd6i.bsO5Vo();
            this.n84TFkA9.play();
        }
    }

    @Override // q57uv07c.JmXmcSi
    public void zPJpxWz(float f10) {
        if (this.d3penA != f10) {
            this.d3penA = f10;
            cn2fu();
        }
    }

    public final void zlPyDfl(AudioTrack audioTrack) {
        if (this.uTIfLNK0 == null) {
            this.uTIfLNK0 = new Bv3FS();
        }
        this.uTIfLNK0.eszJ2B0a(audioTrack);
    }

    public ZKBAd(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd.eszJ2B0a;
        RFQ3AA8 rfq3aa8 = n1vNRFSd.aXYSYCVY;
        this.aXYSYCVY = rfq3aa8;
        int i10 = t3jmd7k.YcaGN.eszJ2B0a;
        this.eLbhX59K = i10 >= 21 && n1vNRFSd.eLbhX59K;
        this.qLLw0g = i10 >= 23 && n1vNRFSd.zDWsfFRp;
        this.q1ORKN = i10 >= 29 ? n1vNRFSd.ivfTYNl : 0;
        this.mTWLV = n1vNRFSd.osx7Pl0E;
        this.oZ7qYn = new ConditionVariable(true);
        this.rjljd6i = new XR9Xco(new Lx1jI(this, null));
        RkdvoZ rkdvoZ = new RkdvoZ();
        this.zDWsfFRp = rkdvoZ;
        ECK8f eCK8f = new ECK8f();
        this.ivfTYNl = eCK8f;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new CWlPQz9u(), rkdvoZ, eCK8f);
        Collections.addAll(arrayList, rfq3aa8.eszJ2B0a());
        this.osx7Pl0E = (q57uv07c.HicDZW[]) arrayList.toArray(new q57uv07c.HicDZW[0]);
        this.dUI84 = new q57uv07c.HicDZW[]{new UvR31Td()};
        this.d3penA = 1.0f;
        this.bsO5Vo = q57uv07c.N1vNRFSd.vskcqLTQ;
        this.bzHsCEa = 0;
        this.jNLC3lHE = new H8UuVVi(0, 0.0f);
        Xad7syi xad7syi = Xad7syi.zYD7SXW6;
        this.c1pvtY = new HicDZW(xad7syi, false, 0L, 0L, null);
        this.eImdmIyv = xad7syi;
        this.m7KrVcu = -1;
        this.f4bPf = new q57uv07c.HicDZW[0];
        this.myMyVU = new ByteBuffer[0];
        this.zPJpxWz = new ArrayDeque();
        this.uYRSwDm = new JQAVH(100L);
        this.yxejkub = new JQAVH(100L);
    }
}
