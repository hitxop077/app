package w071tq0;

import android.os.Looper;
import android.util.SparseArray;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OTtpwH;
import com.google.android.exoplayer2.Xad7syi;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.JnxaAci;
import com.google.common.collect.QeEV5ji;
import com.google.common.collect.UhFXwfhx;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ROakya implements w071tq0.MY3jR {
    public boolean dNE3s;
    public t3jmd7k.NUIvmoc fdmP9GD;
    public final FgkUs1.LNd998w gmzPK;
    public final t3jmd7k.LNd998w njNibPNp;
    public t3jmd7k.U080F pz7TsV;
    public final FgkUs1.AAnYcst vo5p9AUA;
    public MHwrO vskcqLTQ;
    public final SparseArray xINpNt2d;
    public final MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public UhFXwfhx aXYSYCVY = UhFXwfhx.of();
        public QeEV5ji eLbhX59K = QeEV5ji.of();
        public final FgkUs1.AAnYcst eszJ2B0a;
        public muq3905x.IMpOqqn.AAnYcst ivfTYNl;
        public muq3905x.IMpOqqn.AAnYcst osx7Pl0E;
        public muq3905x.IMpOqqn.AAnYcst zDWsfFRp;

        public MY3jR(FgkUs1.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        public static muq3905x.IMpOqqn.AAnYcst eLbhX59K(MHwrO mHwrO, UhFXwfhx uhFXwfhx, muq3905x.IMpOqqn.AAnYcst aAnYcst, FgkUs1.AAnYcst aAnYcst2) {
            FgkUs1 fgkUs1RrOpSI = mHwrO.rrOpSI();
            int iMK94T = mHwrO.mK94T();
            Object objRJCQt16 = fgkUs1RrOpSI.n84TFkA9() ? null : fgkUs1RrOpSI.rJCQt16(iMK94T);
            int iDUI84 = (mHwrO.qLLw0g() || fgkUs1RrOpSI.n84TFkA9()) ? -1 : fgkUs1RrOpSI.zPJpxWz(iMK94T, aAnYcst2).dUI84(t3jmd7k.YcaGN.asrpyB(mHwrO.ceTXybVl()) - aAnYcst2.rJCQt16());
            for (int i10 = 0; i10 < uhFXwfhx.size(); i10++) {
                muq3905x.IMpOqqn.AAnYcst aAnYcst3 = (muq3905x.IMpOqqn.AAnYcst) uhFXwfhx.get(i10);
                if (rjljd6i(aAnYcst3, objRJCQt16, mHwrO.qLLw0g(), mHwrO.rtsRj(), mHwrO.nyeBEo(), iDUI84)) {
                    return aAnYcst3;
                }
            }
            if (uhFXwfhx.isEmpty() && aAnYcst != null && rjljd6i(aAnYcst, objRJCQt16, mHwrO.qLLw0g(), mHwrO.rtsRj(), mHwrO.nyeBEo(), iDUI84)) {
                return aAnYcst;
            }
            return null;
        }

        public static boolean rjljd6i(muq3905x.IMpOqqn.AAnYcst aAnYcst, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!aAnYcst.eszJ2B0a.equals(obj)) {
                return false;
            }
            if (z10 && aAnYcst.aXYSYCVY == i10 && aAnYcst.eLbhX59K == i11) {
                return true;
            }
            return !z10 && aAnYcst.aXYSYCVY == -1 && aAnYcst.ivfTYNl == i12;
        }

        public final void aXYSYCVY(QeEV5ji.AAnYcst aAnYcst, muq3905x.IMpOqqn.AAnYcst aAnYcst2, FgkUs1 fgkUs1) {
            if (aAnYcst2 == null) {
                return;
            }
            if (fgkUs1.osx7Pl0E(aAnYcst2.eszJ2B0a) != -1) {
                aAnYcst.oZ7qYn(aAnYcst2, fgkUs1);
                return;
            }
            FgkUs1 fgkUs2 = (FgkUs1) this.eLbhX59K.get(aAnYcst2);
            if (fgkUs2 != null) {
                aAnYcst.oZ7qYn(aAnYcst2, fgkUs2);
            }
        }

        public muq3905x.IMpOqqn.AAnYcst dUI84() {
            return this.ivfTYNl;
        }

        public muq3905x.IMpOqqn.AAnYcst ivfTYNl() {
            if (this.aXYSYCVY.isEmpty()) {
                return null;
            }
            return (muq3905x.IMpOqqn.AAnYcst) JnxaAci.dUI84(this.aXYSYCVY);
        }

        public muq3905x.IMpOqqn.AAnYcst oZ7qYn() {
            return this.osx7Pl0E;
        }

        public FgkUs1 osx7Pl0E(muq3905x.IMpOqqn.AAnYcst aAnYcst) {
            return (FgkUs1) this.eLbhX59K.get(aAnYcst);
        }

        public void q1ORKN(MHwrO mHwrO) {
            this.zDWsfFRp = eLbhX59K(mHwrO, this.aXYSYCVY, this.ivfTYNl, this.eszJ2B0a);
            uTIfLNK0(mHwrO.rrOpSI());
        }

        public void qLLw0g(List list, muq3905x.IMpOqqn.AAnYcst aAnYcst, MHwrO mHwrO) {
            this.aXYSYCVY = UhFXwfhx.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.ivfTYNl = (muq3905x.IMpOqqn.AAnYcst) list.get(0);
                this.osx7Pl0E = (muq3905x.IMpOqqn.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(aAnYcst);
            }
            if (this.zDWsfFRp == null) {
                this.zDWsfFRp = eLbhX59K(mHwrO, this.aXYSYCVY, this.ivfTYNl, this.eszJ2B0a);
            }
            uTIfLNK0(mHwrO.rrOpSI());
        }

        public final void uTIfLNK0(FgkUs1 fgkUs1) {
            QeEV5ji.AAnYcst aAnYcstBuilder = QeEV5ji.builder();
            if (this.aXYSYCVY.isEmpty()) {
                aXYSYCVY(aAnYcstBuilder, this.ivfTYNl, fgkUs1);
                if (!com.google.common.base.VVpVRy.eszJ2B0a(this.osx7Pl0E, this.ivfTYNl)) {
                    aXYSYCVY(aAnYcstBuilder, this.osx7Pl0E, fgkUs1);
                }
                if (!com.google.common.base.VVpVRy.eszJ2B0a(this.zDWsfFRp, this.ivfTYNl) && !com.google.common.base.VVpVRy.eszJ2B0a(this.zDWsfFRp, this.osx7Pl0E)) {
                    aXYSYCVY(aAnYcstBuilder, this.zDWsfFRp, fgkUs1);
                }
            } else {
                for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
                    aXYSYCVY(aAnYcstBuilder, (muq3905x.IMpOqqn.AAnYcst) this.aXYSYCVY.get(i10), fgkUs1);
                }
                if (!this.aXYSYCVY.contains(this.zDWsfFRp)) {
                    aXYSYCVY(aAnYcstBuilder, this.zDWsfFRp, fgkUs1);
                }
            }
            this.eLbhX59K = aAnYcstBuilder.zDWsfFRp();
        }

        public muq3905x.IMpOqqn.AAnYcst zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public void zPJpxWz(MHwrO mHwrO) {
            this.zDWsfFRp = eLbhX59K(mHwrO, this.aXYSYCVY, this.ivfTYNl, this.eszJ2B0a);
        }
    }

    public ROakya(t3jmd7k.LNd998w lNd998w) {
        this.njNibPNp = (t3jmd7k.LNd998w) t3jmd7k.MY3jR.ivfTYNl(lNd998w);
        this.fdmP9GD = new t3jmd7k.NUIvmoc(t3jmd7k.YcaGN.f4bPf(), lNd998w, new t3jmd7k.NUIvmoc.AAnYcst() { // from class: w071tq0.AXWzg4r
            @Override // t3jmd7k.NUIvmoc.AAnYcst
            public final void eszJ2B0a(Object obj, t3jmd7k.VVpVRy vVpVRy) {
                ROakya.sVizei((AAnYcst) obj, vVpVRy);
            }
        });
        FgkUs1.AAnYcst aAnYcst = new FgkUs1.AAnYcst();
        this.vo5p9AUA = aAnYcst;
        this.gmzPK = new FgkUs1.LNd998w();
        this.zYD7SXW6 = new MY3jR(aAnYcst);
        this.xINpNt2d = new SparseArray();
    }

    public static /* synthetic */ void aB0u11(AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        aAnYcst.onAudioEnabled(mY3jR, n1vNRFSd);
        aAnYcst.onDecoderEnabled(mY3jR, 1, n1vNRFSd);
    }

    public static /* synthetic */ void bzHsCEa(AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        aAnYcst.onVideoDisabled(mY3jR, n1vNRFSd);
        aAnYcst.onDecoderDisabled(mY3jR, 2, n1vNRFSd);
    }

    public static /* synthetic */ void h50zL1N(AAnYcst.MY3jR mY3jR, String str, long j10, long j11, AAnYcst aAnYcst) {
        aAnYcst.onAudioDecoderInitialized(mY3jR, str, j10);
        aAnYcst.onAudioDecoderInitialized(mY3jR, str, j11, j10);
        aAnYcst.onDecoderInitialized(mY3jR, 1, str, j10);
    }

    public static /* synthetic */ void m7KrVcu(AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        aAnYcst.onVideoEnabled(mY3jR, n1vNRFSd);
        aAnYcst.onDecoderEnabled(mY3jR, 2, n1vNRFSd);
    }

    public static /* synthetic */ void nZaGFW(AAnYcst.MY3jR mY3jR, int i10, MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, AAnYcst aAnYcst) {
        aAnYcst.onPositionDiscontinuity(mY3jR, i10);
        aAnYcst.onPositionDiscontinuity(mY3jR, n1vNRFSd, n1vNRFSd2, i10);
    }

    public static /* synthetic */ void oFBLnx7(AAnYcst.MY3jR mY3jR, int i10, AAnYcst aAnYcst) {
        aAnYcst.onDrmSessionAcquired(mY3jR);
        aAnYcst.onDrmSessionAcquired(mY3jR, i10);
    }

    public static /* synthetic */ void oG3PNj(AAnYcst.MY3jR mY3jR, LzHtV lzHtV, btej7.HicDZW hicDZW, AAnYcst aAnYcst) {
        aAnYcst.onVideoInputFormatChanged(mY3jR, lzHtV);
        aAnYcst.onVideoInputFormatChanged(mY3jR, lzHtV, hicDZW);
        aAnYcst.onDecoderInputFormatChanged(mY3jR, 2, lzHtV);
    }

    public static /* synthetic */ void pGHyP(AAnYcst.MY3jR mY3jR, tbabm.RkdvoZ rkdvoZ, AAnYcst aAnYcst) {
        aAnYcst.onVideoSizeChanged(mY3jR, rkdvoZ);
        aAnYcst.onVideoSizeChanged(mY3jR, rkdvoZ.njNibPNp, rkdvoZ.vo5p9AUA, rkdvoZ.gmzPK, rkdvoZ.zYD7SXW6);
    }

    public static /* synthetic */ void pv6OM(AAnYcst.MY3jR mY3jR, boolean z10, AAnYcst aAnYcst) {
        aAnYcst.onLoadingChanged(mY3jR, z10);
        aAnYcst.onIsLoadingChanged(mY3jR, z10);
    }

    public static /* synthetic */ void rE2D9ww(AAnYcst.MY3jR mY3jR, LzHtV lzHtV, btej7.HicDZW hicDZW, AAnYcst aAnYcst) {
        aAnYcst.onAudioInputFormatChanged(mY3jR, lzHtV);
        aAnYcst.onAudioInputFormatChanged(mY3jR, lzHtV, hicDZW);
        aAnYcst.onDecoderInputFormatChanged(mY3jR, 1, lzHtV);
    }

    public static /* synthetic */ void sgXstV(AAnYcst.MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        aAnYcst.onAudioDisabled(mY3jR, n1vNRFSd);
        aAnYcst.onDecoderDisabled(mY3jR, 1, n1vNRFSd);
    }

    public static /* synthetic */ void xAepMXB(AAnYcst.MY3jR mY3jR, String str, long j10, long j11, AAnYcst aAnYcst) {
        aAnYcst.onVideoDecoderInitialized(mY3jR, str, j10);
        aAnYcst.onVideoDecoderInitialized(mY3jR, str, j11, j10);
        aAnYcst.onDecoderInitialized(mY3jR, 2, str, j10);
    }

    @Override // w071tq0.MY3jR
    public final void aXYSYCVY(final String str) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1019, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.O0DWnU
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onVideoDecoderReleased(mY3jRNCkWf, str);
            }
        });
    }

    public final void bYzRfh(AAnYcst.MY3jR mY3jR, int i10, t3jmd7k.NUIvmoc.MY3jR mY3jR2) {
        this.xINpNt2d.put(i10, mY3jR);
        this.fdmP9GD.qLLw0g(i10, mY3jR2);
    }

    @Override // com.google.android.exoplayer2.drm.N1vNRFSd
    public final void bsO5Vo(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final int i11) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1022, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.B7egvu
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.oFBLnx7(mY3jRIxFdeR, i11, (AAnYcst) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.N1vNRFSd
    public final void c1pvtY(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final Exception exc) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, RedirectTrail.MAX_SERIALIZED_LEN, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.DrXCNOo9
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDrmSessionManagerError(mY3jRIxFdeR, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.N1vNRFSd
    public final void d3penA(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, p497q7.SFMiYa.REQUEST_CODE_CONVERSATION_SETTING, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.TPlO3
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDrmKeysRemoved(mY3jRIxFdeR);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void dUI84(final long j10, final int i10) {
        final AAnYcst.MY3jR mY3jRYeAakhkZ = yeAakhkZ();
        bYzRfh(mY3jRYeAakhkZ, p497q7.SFMiYa.ADD_PEOPLE_REQUEST, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.GMtmhHQ
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onVideoFrameProcessingOffset(mY3jRYeAakhkZ, j10, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.N1vNRFSd
    public final void eImdmIyv(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, CJRConstants.KEY_ENTER_PASSCODE_FOR_SAVING_ACCOUNT, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.D4KLUvX
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDrmKeysRestored(mY3jRIxFdeR);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void eLbhX59K(final String str) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1012, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Jg4Z0Io9
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onAudioDecoderReleased(mY3jRNCkWf, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.N1vNRFSd
    public final void eTQUrp(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1023, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.IJQvNt
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDrmKeysLoaded(mY3jRIxFdeR);
            }
        });
    }

    @Override // muq3905x.EY5bX
    public final void egsKh(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final muq3905x.JmXmcSi jmXmcSi, final muq3905x.H8UuVVi h8UuVVi) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1000, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.QLaNltKD
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onLoadStarted(mY3jRIxFdeR, jmXmcSi, h8UuVVi);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void eszJ2B0a(final Exception exc) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1014, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.ItX6BnZf
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onAudioSinkError(mY3jRNCkWf, exc);
            }
        });
    }

    @Override // muq3905x.EY5bX
    public final void fk0tr(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final muq3905x.JmXmcSi jmXmcSi, final muq3905x.H8UuVVi h8UuVVi) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1002, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.CWlPQz9u
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onLoadCanceled(mY3jRIxFdeR, jmXmcSi, h8UuVVi);
            }
        });
    }

    public final void g6RGH0() {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 1028, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.ZQB7k
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlayerReleased(mY3jRRxiMtKDl);
            }
        });
        this.fdmP9GD.rjljd6i();
    }

    @Override // w071tq0.MY3jR
    public void gA0EO(AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.ivfTYNl(aAnYcst);
        this.fdmP9GD.eLbhX59K(aAnYcst);
    }

    @Override // w071tq0.MY3jR
    public final void ivfTYNl(final int i10, final long j10) {
        final AAnYcst.MY3jR mY3jRYeAakhkZ = yeAakhkZ();
        bYzRfh(mY3jRYeAakhkZ, 1018, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.IMpOqqn
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDroppedVideoFrames(mY3jRYeAakhkZ, i10, j10);
            }
        });
    }

    public final AAnYcst.MY3jR ixFdeR(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ);
        if (aAnYcst != null) {
            return this.zYD7SXW6.osx7Pl0E(aAnYcst) != null ? k85yoboL(aAnYcst) : jQ1un5PA(FgkUs1.njNibPNp, i10, aAnYcst);
        }
        FgkUs1 fgkUs1RrOpSI = this.vskcqLTQ.rrOpSI();
        if (i10 >= fgkUs1RrOpSI.oyaOvpOs()) {
            fgkUs1RrOpSI = FgkUs1.njNibPNp;
        }
        return jQ1un5PA(fgkUs1RrOpSI, i10, null);
    }

    @Override // w071tq0.MY3jR
    public final void jAM6dcNA(final int i10, final long j10, final long j11) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1011, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.FsJiNjAN
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onAudioUnderrun(mY3jRNCkWf, i10, j10, j11);
            }
        });
    }

    public final AAnYcst.MY3jR jQ1un5PA(FgkUs1 fgkUs1, int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        muq3905x.IMpOqqn.AAnYcst aAnYcst2 = fgkUs1.n84TFkA9() ? null : aAnYcst;
        long jEszJ2B0a = this.njNibPNp.eszJ2B0a();
        boolean z10 = fgkUs1.equals(this.vskcqLTQ.rrOpSI()) && i10 == this.vskcqLTQ.baBvqf();
        long jIvfTYNl = 0;
        if (aAnYcst2 == null || !aAnYcst2.aXYSYCVY()) {
            if (z10) {
                jIvfTYNl = this.vskcqLTQ.htsFy();
            } else if (!fgkUs1.n84TFkA9()) {
                jIvfTYNl = fgkUs1.jAM6dcNA(i10, this.gmzPK).ivfTYNl();
            }
        } else if (z10 && this.vskcqLTQ.rtsRj() == aAnYcst2.aXYSYCVY && this.vskcqLTQ.nyeBEo() == aAnYcst2.eLbhX59K) {
            jIvfTYNl = this.vskcqLTQ.ceTXybVl();
        }
        return new AAnYcst.MY3jR(jEszJ2B0a, fgkUs1, i10, aAnYcst2, jIvfTYNl, this.vskcqLTQ.rrOpSI(), this.vskcqLTQ.baBvqf(), this.zYD7SXW6.zDWsfFRp(), this.vskcqLTQ.ceTXybVl(), this.vskcqLTQ.q1ORKN());
    }

    @Override // w071tq0.MY3jR
    public final void jdF33N() {
        if (this.dNE3s) {
            return;
        }
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        this.dNE3s = true;
        bYzRfh(mY3jRRxiMtKDl, -1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.W7Cnq5
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onSeekStarted(mY3jRRxiMtKDl);
            }
        });
    }

    public final AAnYcst.MY3jR k85yoboL(muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ);
        FgkUs1 fgkUs1Osx7Pl0E = aAnYcst == null ? null : this.zYD7SXW6.osx7Pl0E(aAnYcst);
        if (aAnYcst != null && fgkUs1Osx7Pl0E != null) {
            return jQ1un5PA(fgkUs1Osx7Pl0E, fgkUs1Osx7Pl0E.q1ORKN(aAnYcst.eszJ2B0a, this.vo5p9AUA).gmzPK, aAnYcst);
        }
        int iBaBvqf = this.vskcqLTQ.baBvqf();
        FgkUs1 fgkUs1RrOpSI = this.vskcqLTQ.rrOpSI();
        if (iBaBvqf >= fgkUs1RrOpSI.oyaOvpOs()) {
            fgkUs1RrOpSI = FgkUs1.njNibPNp;
        }
        return jQ1un5PA(fgkUs1RrOpSI, iBaBvqf, null);
    }

    @Override // muq3905x.EY5bX
    public final void mK94T(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final muq3905x.JmXmcSi jmXmcSi, final muq3905x.H8UuVVi h8UuVVi, final IOException iOException, final boolean z10) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1003, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.AL02fFI
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onLoadError(mY3jRIxFdeR, jmXmcSi, h8UuVVi, iOException, z10);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void mTWLV(final Object obj, final long j10) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 26, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.BgOcqi
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj2) {
                ((AAnYcst) obj2).onRenderedFirstFrame(mY3jRNCkWf, obj, j10);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public void n84TFkA9(final MHwrO mHwrO, Looper looper) {
        t3jmd7k.MY3jR.osx7Pl0E(this.vskcqLTQ == null || this.zYD7SXW6.aXYSYCVY.isEmpty());
        this.vskcqLTQ = (MHwrO) t3jmd7k.MY3jR.ivfTYNl(mHwrO);
        this.pz7TsV = this.njNibPNp.zDWsfFRp(looper, null);
        this.fdmP9GD = this.fdmP9GD.ivfTYNl(looper, new t3jmd7k.NUIvmoc.AAnYcst() { // from class: w071tq0.GU39Hcg
            @Override // t3jmd7k.NUIvmoc.AAnYcst
            public final void eszJ2B0a(Object obj, t3jmd7k.VVpVRy vVpVRy) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                aAnYcst.onEvents(mHwrO, new AAnYcst.C2306AAnYcst(vVpVRy, this.eszJ2B0a.xINpNt2d));
            }
        });
    }

    public final AAnYcst.MY3jR nCkWf() {
        return k85yoboL(this.zYD7SXW6.oZ7qYn());
    }

    @Override // com.google.android.exoplayer2.drm.N1vNRFSd
    public final void nyeBEo(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1027, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.ZnYtB8l
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDrmSessionReleased(mY3jRIxFdeR);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void oZ7qYn(final btej7.N1vNRFSd n1vNRFSd) {
        final AAnYcst.MY3jR mY3jRYeAakhkZ = yeAakhkZ();
        bYzRfh(mY3jRYeAakhkZ, 1020, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.LksRT6
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.bzHsCEa(mY3jRYeAakhkZ, n1vNRFSd, (AAnYcst) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onAvailableCommandsChanged(final MHwrO.AAnYcst aAnYcst) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 13, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.U080F
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onAvailableCommandsChanged(mY3jRRxiMtKDl, aAnYcst);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onCues(final List list) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 27, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.RkdvoZ
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onCues(mY3jRRxiMtKDl, list);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onDeviceInfoChanged(final com.google.android.exoplayer2.LksRT6 lksRT6) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 29, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.UjGBKKw
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDeviceInfoChanged(mY3jRRxiMtKDl, lksRT6);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onDeviceVolumeChanged(final int i10, final boolean z10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 30, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.QChIE25g
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDeviceVolumeChanged(mY3jRRxiMtKDl, i10, z10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onIsLoadingChanged(final boolean z10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 3, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.RNKsLmd
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.pv6OM(mY3jRRxiMtKDl, z10, (AAnYcst) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onIsPlayingChanged(final boolean z10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 7, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Kuh1mAB7
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onIsPlayingChanged(mY3jRRxiMtKDl, z10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onMediaItemTransition(final HUx1xD hUx1xD, final int i10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.VVpVRy
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onMediaItemTransition(mY3jRRxiMtKDl, hUx1xD, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onMediaMetadataChanged(final FOuNY fOuNY) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 14, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.VaiTyLF
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onMediaMetadataChanged(mY3jRRxiMtKDl, fOuNY);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onMetadata(final Metadata metadata) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 28, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.UvR31Td
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onMetadata(mY3jRRxiMtKDl, metadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 5, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.SFMiYa
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlayWhenReadyChanged(mY3jRRxiMtKDl, z10, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPlaybackParametersChanged(final Xad7syi xad7syi) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 12, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.N1vNRFSd
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlaybackParametersChanged(mY3jRRxiMtKDl, xad7syi);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPlaybackStateChanged(final int i10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 4, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.NUIvmoc
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlaybackStateChanged(mY3jRRxiMtKDl, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPlaybackSuppressionReasonChanged(final int i10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 6, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.AliKj1I
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlaybackSuppressionReasonChanged(mY3jRRxiMtKDl, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPlayerError(final OTtpwH oTtpwH) {
        final AAnYcst.MY3jR mY3jRWzitIAJ8 = wzitIAJ8(oTtpwH);
        bYzRfh(mY3jRWzitIAJ8, 10, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Bv3FS
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlayerError(mY3jRWzitIAJ8, oTtpwH);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onPlayerErrorChanged(final OTtpwH oTtpwH) {
        final AAnYcst.MY3jR mY3jRWzitIAJ8 = wzitIAJ8(oTtpwH);
        bYzRfh(mY3jRWzitIAJ8, 10, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.PGzD6265
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlayerErrorChanged(mY3jRWzitIAJ8, oTtpwH);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, -1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.XbU7b
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onPlayerStateChanged(mY3jRRxiMtKDl, z10, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onRepeatModeChanged(final int i10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 8, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.XR9Xco
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onRepeatModeChanged(mY3jRRxiMtKDl, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onSeekProcessed() {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, -1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.HicDZW
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onSeekProcessed(mY3jRRxiMtKDl);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onShuffleModeEnabledChanged(final boolean z10) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 9, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.FtRxP0tp
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onShuffleModeChanged(mY3jRRxiMtKDl, z10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onSkipSilenceEnabledChanged(final boolean z10) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 23, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.CuakH3s9
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onSkipSilenceEnabledChanged(mY3jRNCkWf, z10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onSurfaceSizeChanged(final int i10, final int i11) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 24, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.JQAVH
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onSurfaceSizeChanged(mY3jRNCkWf, i10, i11);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onTimelineChanged(FgkUs1 fgkUs1, final int i10) {
        this.zYD7SXW6.q1ORKN((MHwrO) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ));
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 0, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.AfGFIA
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onTimelineChanged(mY3jRRxiMtKDl, i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onTrackSelectionParametersChanged(final nr8mxeqi.RkdvoZ rkdvoZ) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 19, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.VX4rr
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onTrackSelectionParametersChanged(mY3jRRxiMtKDl, rkdvoZ);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onTracksChanged(final muq3905x.Db8eU7XV db8eU7XV, final nr8mxeqi.JmXmcSi jmXmcSi) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 2, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.EY5bX
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onTracksChanged(mY3jRRxiMtKDl, db8eU7XV, jmXmcSi);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onTracksInfoChanged(final Kb9URZ kb9URZ) {
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 2, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Lx1jI
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onTracksInfoChanged(mY3jRRxiMtKDl, kb9URZ);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onVideoSizeChanged(final tbabm.RkdvoZ rkdvoZ) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 25, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.YcaGN
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.pGHyP(mY3jRNCkWf, rkdvoZ, (AAnYcst) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onVolumeChanged(final float f10) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 22, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.I1KGSb0S
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onVolumeChanged(mY3jRNCkWf, f10);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void osx7Pl0E(final Exception exc) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1029, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.KpPYc30
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onAudioCodecError(mY3jRNCkWf, exc);
            }
        });
    }

    @Override // muq3905x.EY5bX
    public final void oyaOvpOs(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final muq3905x.H8UuVVi h8UuVVi) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1004, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.ZTkvew3
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onDownstreamFormatChanged(mY3jRIxFdeR, h8UuVVi);
            }
        });
    }

    public final AAnYcst.MY3jR pjLCAo() {
        return k85yoboL(this.zYD7SXW6.ivfTYNl());
    }

    @Override // w071tq0.MY3jR
    public final void q1ORKN(final long j10) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1010, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.H8UuVVi
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onAudioPositionAdvancing(mY3jRNCkWf, j10);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void qLLw0g(final btej7.N1vNRFSd n1vNRFSd) {
        final AAnYcst.MY3jR mY3jRYeAakhkZ = yeAakhkZ();
        bYzRfh(mY3jRYeAakhkZ, 1013, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.JmXmcSi
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.sgXstV(mY3jRYeAakhkZ, n1vNRFSd, (AAnYcst) obj);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void rJCQt16(final btej7.N1vNRFSd n1vNRFSd) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1007, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Qq2TyU2J
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.aB0u11(mY3jRNCkWf, n1vNRFSd, (AAnYcst) obj);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public void release() {
        ((t3jmd7k.U080F) t3jmd7k.MY3jR.oZ7qYn(this.pz7TsV)).oZ7qYn(new Runnable() { // from class: w071tq0.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.g6RGH0();
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void rjljd6i(final String str, final long j10, final long j11) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1016, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.O5Z56VT6
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.xAepMXB(mY3jRNCkWf, str, j11, j10, (AAnYcst) obj);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void rtsRj(final LzHtV lzHtV, final btej7.HicDZW hicDZW) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1017, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.VI3TfJlk
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.oG3PNj(mY3jRNCkWf, lzHtV, hicDZW, (AAnYcst) obj);
            }
        });
    }

    public final AAnYcst.MY3jR rxiMtKDl() {
        return k85yoboL(this.zYD7SXW6.zDWsfFRp());
    }

    @Override // muq3905x.EY5bX
    public final void sMxPLer(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, final muq3905x.JmXmcSi jmXmcSi, final muq3905x.H8UuVVi h8UuVVi) {
        final AAnYcst.MY3jR mY3jRIxFdeR = ixFdeR(i10, aAnYcst);
        bYzRfh(mY3jRIxFdeR, 1001, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.ECK8f
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onLoadCompleted(mY3jRIxFdeR, jmXmcSi, h8UuVVi);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void uTIfLNK0(final Exception exc) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1030, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Q5YIo
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onVideoCodecError(mY3jRNCkWf, exc);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void uYRSwDm(final LzHtV lzHtV, final btej7.HicDZW hicDZW) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1009, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.PNhZ1c
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.rE2D9ww(mY3jRNCkWf, lzHtV, hicDZW, (AAnYcst) obj);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void wtGiK9b(List list, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        this.zYD7SXW6.qLLw0g(list, aAnYcst, (MHwrO) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ));
    }

    public final AAnYcst.MY3jR wzitIAJ8(OTtpwH oTtpwH) {
        muq3905x.RkdvoZ rkdvoZ;
        return (!(oTtpwH instanceof com.google.android.exoplayer2.IMpOqqn) || (rkdvoZ = ((com.google.android.exoplayer2.IMpOqqn) oTtpwH).mediaPeriodId) == null) ? rxiMtKDl() : k85yoboL(new muq3905x.IMpOqqn.AAnYcst(rkdvoZ));
    }

    public final AAnYcst.MY3jR yeAakhkZ() {
        return k85yoboL(this.zYD7SXW6.dUI84());
    }

    @Override // ay2txtgj.N1vNRFSd.MY3jR
    public final void yxejkub(final int i10, final long j10, final long j11) {
        final AAnYcst.MY3jR mY3jRPjLCAo = pjLCAo();
        bYzRfh(mY3jRPjLCAo, 1006, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Db8eU7XV
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((AAnYcst) obj).onBandwidthEstimate(mY3jRPjLCAo, i10, j10, j11);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public void z3luKc(AAnYcst aAnYcst) {
        this.fdmP9GD.zPJpxWz(aAnYcst);
    }

    @Override // w071tq0.MY3jR
    public final void zDWsfFRp(final String str, final long j10, final long j11) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1008, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.RFQ3AA8
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.h50zL1N(mY3jRNCkWf, str, j11, j10, (AAnYcst) obj);
            }
        });
    }

    @Override // w071tq0.MY3jR
    public final void zPJpxWz(final btej7.N1vNRFSd n1vNRFSd) {
        final AAnYcst.MY3jR mY3jRNCkWf = nCkWf();
        bYzRfh(mY3jRNCkWf, 1015, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.Gyx10a
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.m7KrVcu(mY3jRNCkWf, n1vNRFSd, (AAnYcst) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public final void onPositionDiscontinuity(final MHwrO.N1vNRFSd n1vNRFSd, final MHwrO.N1vNRFSd n1vNRFSd2, final int i10) {
        if (i10 == 1) {
            this.dNE3s = false;
        }
        this.zYD7SXW6.zPJpxWz((MHwrO) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ));
        final AAnYcst.MY3jR mY3jRRxiMtKDl = rxiMtKDl();
        bYzRfh(mY3jRRxiMtKDl, 11, new t3jmd7k.NUIvmoc.MY3jR() { // from class: w071tq0.ZKBAd
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ROakya.nZaGFW(mY3jRRxiMtKDl, i10, n1vNRFSd, n1vNRFSd2, (AAnYcst) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onRenderedFirstFrame() {
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onLoadingChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onPositionDiscontinuity(int i10) {
    }

    public static /* synthetic */ void sVizei(AAnYcst aAnYcst, t3jmd7k.VVpVRy vVpVRy) {
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onEvents(MHwrO mHwrO, MHwrO.RFQ3AA8 rfq3aa8) {
    }
}
