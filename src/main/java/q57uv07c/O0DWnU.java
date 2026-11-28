package q57uv07c;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.LV4CzgpJ;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.OTtpwH;
import com.google.android.exoplayer2.Xad7syi;
import com.google.common.collect.UhFXwfhx;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class O0DWnU extends caylqlz.VI3TfJlk implements t3jmd7k.JmXmcSi {
    public final AXWzg4r.MY3jR dJso1;
    public boolean gYrer6;
    public LzHtV i1TWm;
    public boolean jbJcSKo;
    public boolean mC2esWGU;
    public int nQhc4EwB;
    public long pShAnnp;
    public boolean pnM8H;
    public boolean rmtav5sj;
    public LV4CzgpJ.MY3jR s7zrvy2V;
    public final JmXmcSi sKXAQ1t;
    public final Context xcLzV;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements JmXmcSi.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void aXYSYCVY(long j10) {
            O0DWnU.this.dJso1.jAM6dcNA(j10);
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void eLbhX59K(int i10, long j10, long j11) {
            O0DWnU.this.dJso1.oyaOvpOs(i10, j10, j11);
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void eszJ2B0a(Exception exc) {
            t3jmd7k.O5Z56VT6.zDWsfFRp("MediaCodecAudioRenderer", "Audio sink error", exc);
            O0DWnU.this.dJso1.q1ORKN(exc);
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void ivfTYNl() {
            O0DWnU.this.q621agW();
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void onSkipSilenceEnabledChanged(boolean z10) {
            O0DWnU.this.dJso1.rtsRj(z10);
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void osx7Pl0E() {
            if (O0DWnU.this.s7zrvy2V != null) {
                O0DWnU.this.s7zrvy2V.eszJ2B0a();
            }
        }

        @Override // q57uv07c.JmXmcSi.RFQ3AA8
        public void zDWsfFRp(long j10) {
            if (O0DWnU.this.s7zrvy2V != null) {
                O0DWnU.this.s7zrvy2V.aXYSYCVY(j10);
            }
        }
    }

    public O0DWnU(Context context, caylqlz.Bv3FS.AAnYcst aAnYcst, caylqlz.NUIvmoc nUIvmoc, boolean z10, Handler handler, AXWzg4r aXWzg4r, JmXmcSi jmXmcSi) {
        super(1, aAnYcst, nUIvmoc, z10, 44100.0f);
        this.xcLzV = context.getApplicationContext();
        this.sKXAQ1t = jmXmcSi;
        this.dJso1 = new AXWzg4r.MY3jR(handler, aXWzg4r);
        jmXmcSi.rJCQt16(new AAnYcst());
    }

    public static boolean iH2Sq1o7() {
        if (t3jmd7k.YcaGN.eszJ2B0a != 23) {
            return false;
        }
        String str = t3jmd7k.YcaGN.zDWsfFRp;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    public static boolean jAMNa31d(String str) {
        if (t3jmd7k.YcaGN.eszJ2B0a >= 24 || !"OMX.SEC.aac.dec".equals(str) || !"samsung".equals(t3jmd7k.YcaGN.eLbhX59K)) {
            return false;
        }
        String str2 = t3jmd7k.YcaGN.aXYSYCVY;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    public static List vBYu1(caylqlz.NUIvmoc nUIvmoc, LzHtV lzHtV, boolean z10, JmXmcSi jmXmcSi) {
        caylqlz.SFMiYa sFMiYaBsO5Vo;
        String str = lzHtV.ca3iT;
        if (str == null) {
            return UhFXwfhx.of();
        }
        if (jmXmcSi.aXYSYCVY(lzHtV) && (sFMiYaBsO5Vo = caylqlz.IMpOqqn.bsO5Vo()) != null) {
            return UhFXwfhx.of(sFMiYaBsO5Vo);
        }
        List listEszJ2B0a = nUIvmoc.eszJ2B0a(str, z10, false);
        String strUTIfLNK0 = caylqlz.IMpOqqn.uTIfLNK0(lzHtV);
        return strUTIfLNK0 == null ? UhFXwfhx.copyOf((Collection) listEszJ2B0a) : UhFXwfhx.builder().q1ORKN(listEszJ2B0a).q1ORKN(nUIvmoc.eszJ2B0a(strUTIfLNK0, z10, false)).ivfTYNl();
    }

    @Override // caylqlz.VI3TfJlk
    public float aB0u11(float f10, LzHtV lzHtV, LzHtV[] lzHtVArr) {
        int iMax = -1;
        for (LzHtV lzHtV2 : lzHtVArr) {
            int i10 = lzHtV2.unpHX;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void aNB31q() {
        this.jbJcSKo = true;
        try {
            this.sKXAQ1t.flush();
            try {
                super.aNB31q();
            } finally {
                this.dJso1.yxejkub(this.cb8NZGY);
            }
        } catch (Throwable th2) {
            try {
                super.aNB31q();
                throw th2;
            } finally {
                this.dJso1.yxejkub(this.cb8NZGY);
            }
        }
    }

    @Override // caylqlz.VI3TfJlk
    public btej7.HicDZW akPTh9t(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV, LzHtV lzHtV2) {
        btej7.HicDZW hicDZWIvfTYNl = sFMiYa.ivfTYNl(lzHtV, lzHtV2);
        int i10 = hicDZWIvfTYNl.ivfTYNl;
        if (hykDcAq(sFMiYa, lzHtV2) > this.nQhc4EwB) {
            i10 |= 64;
        }
        int i11 = i10;
        return new btej7.HicDZW(sFMiYa.eszJ2B0a, lzHtV, lzHtV2, i11 != 0 ? 0 : hicDZWIvfTYNl.zDWsfFRp, i11);
    }

    @Override // caylqlz.VI3TfJlk
    public void bYzRfh() throws com.google.android.exoplayer2.IMpOqqn {
        try {
            this.sKXAQ1t.rtsRj();
        } catch (JmXmcSi.N1vNRFSd e10) {
            throw egsKh(e10, e10.format, e10.isRecoverable, OTtpwH.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.LV4CzgpJ
    public boolean eLbhX59K() {
        return super.eLbhX59K() && this.sKXAQ1t.eLbhX59K();
    }

    @Override // caylqlz.VI3TfJlk
    public void elpzZmY(LzHtV lzHtV, MediaFormat mediaFormat) throws com.google.android.exoplayer2.IMpOqqn {
        int iBzHsCEa;
        int i10;
        LzHtV lzHtV2 = this.i1TWm;
        int[] iArr = null;
        if (lzHtV2 != null) {
            lzHtV = lzHtV2;
        } else if (pIeOLUO0() != null) {
            if ("audio/raw".equals(lzHtV.ca3iT)) {
                iBzHsCEa = lzHtV.jac3rpKK;
            } else if (t3jmd7k.YcaGN.eszJ2B0a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iBzHsCEa = mediaFormat.containsKey("v-bits-per-sample") ? t3jmd7k.YcaGN.bzHsCEa(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iBzHsCEa = mediaFormat.getInteger("pcm-encoding");
            }
            LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().pXVfQS("audio/raw").kOOHmYh(iBzHsCEa).ydGaB1bU(lzHtV.egwiL).aNB31q(lzHtV.hPPIn).egsKh(mediaFormat.getInteger("channel-count")).baBvqf(mediaFormat.getInteger("sample-rate")).gA0EO();
            if (this.gYrer6 && lzHtVGA0EO.c7YX1WU9 == 6 && (i10 = lzHtV.c7YX1WU9) < 6) {
                iArr = new int[i10];
                for (int i11 = 0; i11 < lzHtV.c7YX1WU9; i11++) {
                    iArr[i11] = i11;
                }
            }
            lzHtV = lzHtVGA0EO;
        }
        try {
            this.sKXAQ1t.bsO5Vo(lzHtV, 0, iArr);
        } catch (JmXmcSi.MY3jR e10) {
            throw z3luKc(e10, e10.format, 5001);
        }
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.LV4CzgpJ
    public boolean eszJ2B0a() {
        return this.sKXAQ1t.q1ORKN() || super.eszJ2B0a();
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void fIz14cTt(boolean z10, boolean z11) {
        super.fIz14cTt(z10, z11);
        this.dJso1.mTWLV(this.cb8NZGY);
        if (ceTXybVl().eszJ2B0a) {
            this.sKXAQ1t.qLLw0g();
        } else {
            this.sKXAQ1t.dUI84();
        }
        this.sKXAQ1t.uTIfLNK0(myMyVU());
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ, com.google.android.exoplayer2.GAJbYy
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // caylqlz.VI3TfJlk
    public btej7.HicDZW hFmLjv(ANa7XE aNa7XE) throws com.google.android.exoplayer2.IMpOqqn {
        btej7.HicDZW hicDZWHFmLjv = super.hFmLjv(aNa7XE);
        this.dJso1.rJCQt16(aNa7XE.aXYSYCVY, hicDZWHFmLjv);
        return hicDZWHFmLjv;
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void hOK23P5() {
        wsnPLH();
        this.sKXAQ1t.eszJ2B0a();
        super.hOK23P5();
    }

    public MediaFormat hdY4U1I(LzHtV lzHtV, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", lzHtV.c7YX1WU9);
        mediaFormat.setInteger("sample-rate", lzHtV.unpHX);
        t3jmd7k.Jg4Z0Io9.ivfTYNl(mediaFormat, lzHtV.xnFvJEz);
        t3jmd7k.Jg4Z0Io9.zDWsfFRp(mediaFormat, "max-input-size", i10);
        int i11 = t3jmd7k.YcaGN.eszJ2B0a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f && !iH2Sq1o7()) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (i11 <= 28 && "audio/ac4".equals(lzHtV.ca3iT)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.sKXAQ1t.jAM6dcNA(t3jmd7k.YcaGN.jNLC3lHE(4, lzHtV.c7YX1WU9, lzHtV.unpHX)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    public final int hykDcAq(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(sFMiYa.eszJ2B0a) || (i10 = t3jmd7k.YcaGN.eszJ2B0a) >= 24 || (i10 == 23 && t3jmd7k.YcaGN.pGHyP(this.xcLzV))) {
            return lzHtV.bBHqyf;
        }
        return -1;
    }

    @Override // t3jmd7k.JmXmcSi
    public void ivfTYNl(Xad7syi xad7syi) {
        this.sKXAQ1t.ivfTYNl(xad7syi);
    }

    @Override // caylqlz.VI3TfJlk
    public boolean ixFdeR(long j10, long j11, caylqlz.Bv3FS bv3FS, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, LzHtV lzHtV) throws com.google.android.exoplayer2.IMpOqqn {
        t3jmd7k.MY3jR.ivfTYNl(byteBuffer);
        if (this.i1TWm != null && (i11 & 2) != 0) {
            ((caylqlz.Bv3FS) t3jmd7k.MY3jR.ivfTYNl(bv3FS)).releaseOutputBuffer(i10, false);
            return true;
        }
        if (z10) {
            if (bv3FS != null) {
                bv3FS.releaseOutputBuffer(i10, false);
            }
            this.cb8NZGY.osx7Pl0E += i12;
            this.sKXAQ1t.n84TFkA9();
            return true;
        }
        try {
            if (!this.sKXAQ1t.mTWLV(byteBuffer, j12, i12)) {
                return false;
            }
            if (bv3FS != null) {
                bv3FS.releaseOutputBuffer(i10, false);
            }
            this.cb8NZGY.ivfTYNl += i12;
            return true;
        } catch (JmXmcSi.AAnYcst e10) {
            throw egsKh(e10, e10.format, e10.isRecoverable, 5001);
        } catch (JmXmcSi.N1vNRFSd e11) {
            throw egsKh(e11, lzHtV, e11.isRecoverable, OTtpwH.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // caylqlz.VI3TfJlk
    public void jQ1un5PA() {
        super.jQ1un5PA();
        this.sKXAQ1t.n84TFkA9();
    }

    @Override // caylqlz.VI3TfJlk
    public void k85yoboL(btej7.W7Cnq5 w7Cnq5) {
        if (!this.pnM8H || w7Cnq5.uYRSwDm()) {
            return;
        }
        if (Math.abs(w7Cnq5.xINpNt2d - this.pShAnnp) > 500000) {
            this.pShAnnp = w7Cnq5.xINpNt2d;
        }
        this.pnM8H = false;
    }

    public int ksKCnVS(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV, LzHtV[] lzHtVArr) {
        int iHykDcAq = hykDcAq(sFMiYa, lzHtV);
        if (lzHtVArr.length == 1) {
            return iHykDcAq;
        }
        for (LzHtV lzHtV2 : lzHtVArr) {
            if (sFMiYa.ivfTYNl(lzHtV, lzHtV2).zDWsfFRp != 0) {
                iHykDcAq = Math.max(iHykDcAq, hykDcAq(sFMiYa, lzHtV2));
            }
        }
        return iHykDcAq;
    }

    @Override // caylqlz.VI3TfJlk
    public int leZeY(caylqlz.NUIvmoc nUIvmoc, LzHtV lzHtV) {
        boolean z10;
        if (!t3jmd7k.XR9Xco.q1ORKN(lzHtV.ca3iT)) {
            return GAJbYy.oZ7qYn(0);
        }
        int i10 = t3jmd7k.YcaGN.eszJ2B0a >= 21 ? 32 : 0;
        boolean z11 = true;
        boolean z12 = lzHtV.vzUOf != 0;
        boolean zQTUhfZ = caylqlz.VI3TfJlk.qTUhfZ(lzHtV);
        int i11 = 8;
        if (zQTUhfZ && this.sKXAQ1t.aXYSYCVY(lzHtV) && (!z12 || caylqlz.IMpOqqn.bsO5Vo() != null)) {
            return GAJbYy.mTWLV(4, 8, i10);
        }
        if ("audio/raw".equals(lzHtV.ca3iT) && !this.sKXAQ1t.aXYSYCVY(lzHtV)) {
            return GAJbYy.oZ7qYn(1);
        }
        if (!this.sKXAQ1t.aXYSYCVY(t3jmd7k.YcaGN.jNLC3lHE(2, lzHtV.c7YX1WU9, lzHtV.unpHX))) {
            return GAJbYy.oZ7qYn(1);
        }
        List listVBYu1 = vBYu1(nUIvmoc, lzHtV, false, this.sKXAQ1t);
        if (listVBYu1.isEmpty()) {
            return GAJbYy.oZ7qYn(1);
        }
        if (!zQTUhfZ) {
            return GAJbYy.oZ7qYn(2);
        }
        caylqlz.SFMiYa sFMiYa = (caylqlz.SFMiYa) listVBYu1.get(0);
        boolean zUTIfLNK0 = sFMiYa.uTIfLNK0(lzHtV);
        if (!zUTIfLNK0) {
            int i12 = 1;
            while (true) {
                if (i12 >= listVBYu1.size()) {
                    z10 = true;
                    z11 = zUTIfLNK0;
                    break;
                }
                caylqlz.SFMiYa sFMiYa2 = (caylqlz.SFMiYa) listVBYu1.get(i12);
                if (sFMiYa2.uTIfLNK0(lzHtV)) {
                    z10 = false;
                    sFMiYa = sFMiYa2;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            z11 = zUTIfLNK0;
            break;
        }
        int i13 = z11 ? 4 : 3;
        if (z11 && sFMiYa.mTWLV(lzHtV)) {
            i11 = 16;
        }
        return GAJbYy.c1pvtY(i13, i11, i10, sFMiYa.oZ7qYn ? 64 : 0, z10 ? 128 : 0);
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void m7KrVcu() {
        try {
            super.m7KrVcu();
        } finally {
            if (this.jbJcSKo) {
                this.jbJcSKo = false;
                this.sKXAQ1t.reset();
            }
        }
    }

    @Override // t3jmd7k.JmXmcSi
    public long nyeBEo() {
        if (getState() == 2) {
            wsnPLH();
        }
        return this.pShAnnp;
    }

    @Override // t3jmd7k.JmXmcSi
    public Xad7syi osx7Pl0E() {
        return this.sKXAQ1t.osx7Pl0E();
    }

    @Override // caylqlz.VI3TfJlk
    public List pv6OM(caylqlz.NUIvmoc nUIvmoc, LzHtV lzHtV, boolean z10) {
        return caylqlz.IMpOqqn.n84TFkA9(vBYu1(nUIvmoc, lzHtV, z10, this.sKXAQ1t), lzHtV);
    }

    @Override // com.google.android.exoplayer2.U080F, com.google.android.exoplayer2.ANdw3bYe.AAnYcst
    public void q1ORKN(int i10, Object obj) {
        if (i10 == 2) {
            this.sKXAQ1t.zPJpxWz(((Float) obj).floatValue());
            return;
        }
        if (i10 == 3) {
            this.sKXAQ1t.rjljd6i((N1vNRFSd) obj);
            return;
        }
        if (i10 == 6) {
            this.sKXAQ1t.yxejkub((H8UuVVi) obj);
            return;
        }
        switch (i10) {
            case 9:
                this.sKXAQ1t.sMxPLer(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.sKXAQ1t.uYRSwDm(((Integer) obj).intValue());
                break;
            case 11:
                this.s7zrvy2V = (LV4CzgpJ.MY3jR) obj;
                break;
            default:
                super.q1ORKN(i10, obj);
                break;
        }
    }

    public void q621agW() {
        this.rmtav5sj = true;
    }

    @Override // caylqlz.VI3TfJlk
    public caylqlz.Bv3FS.MY3jR rE2D9ww(caylqlz.SFMiYa sFMiYa, LzHtV lzHtV, MediaCrypto mediaCrypto, float f10) {
        this.nQhc4EwB = ksKCnVS(sFMiYa, lzHtV, sgXstV());
        this.gYrer6 = jAMNa31d(sFMiYa.eszJ2B0a);
        MediaFormat mediaFormatHdY4U1I = hdY4U1I(lzHtV, sFMiYa.eLbhX59K, this.nQhc4EwB, f10);
        this.i1TWm = (!"audio/raw".equals(sFMiYa.aXYSYCVY) || "audio/raw".equals(lzHtV.ca3iT)) ? null : lzHtV;
        return caylqlz.Bv3FS.MY3jR.eszJ2B0a(sFMiYa, mediaFormatHdY4U1I, lzHtV, mediaCrypto);
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void rrOpSI() {
        super.rrOpSI();
        this.sKXAQ1t.zDWsfFRp();
    }

    @Override // caylqlz.VI3TfJlk, com.google.android.exoplayer2.U080F
    public void sVizei(long j10, boolean z10) throws com.google.android.exoplayer2.IMpOqqn {
        super.sVizei(j10, z10);
        if (this.mC2esWGU) {
            this.sKXAQ1t.oZ7qYn();
        } else {
            this.sKXAQ1t.flush();
        }
        this.pShAnnp = j10;
        this.pnM8H = true;
        this.rmtav5sj = true;
    }

    @Override // caylqlz.VI3TfJlk
    public void sxIF4R1(String str) {
        this.dJso1.uYRSwDm(str);
    }

    @Override // caylqlz.VI3TfJlk
    public boolean tF6en9aP(LzHtV lzHtV) {
        return this.sKXAQ1t.aXYSYCVY(lzHtV);
    }

    @Override // caylqlz.VI3TfJlk
    public void tV9jQB5(String str, caylqlz.Bv3FS.MY3jR mY3jR, long j10, long j11) {
        this.dJso1.uTIfLNK0(str, j10, j11);
    }

    public final void wsnPLH() {
        long jOyaOvpOs = this.sKXAQ1t.oyaOvpOs(eLbhX59K());
        if (jOyaOvpOs != Long.MIN_VALUE) {
            if (!this.rmtav5sj) {
                jOyaOvpOs = Math.max(this.pShAnnp, jOyaOvpOs);
            }
            this.pShAnnp = jOyaOvpOs;
            this.rmtav5sj = false;
        }
    }

    @Override // caylqlz.VI3TfJlk
    public void xAepMXB(Exception exc) {
        t3jmd7k.O5Z56VT6.zDWsfFRp("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.dJso1.qLLw0g(exc);
    }

    @Override // com.google.android.exoplayer2.U080F, com.google.android.exoplayer2.LV4CzgpJ
    public t3jmd7k.JmXmcSi oyaOvpOs() {
        return this;
    }
}
