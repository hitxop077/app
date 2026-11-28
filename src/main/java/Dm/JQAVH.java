package Dm;

import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.models.UltraScannerMetrics;
import net.one97.paytm.scanner.utils.IMpOqqn;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class JQAVH {
    public Long dUI84;
    public final HicDZW eszJ2B0a;
    public Long ivfTYNl;
    public Long oZ7qYn;
    public Long osx7Pl0E;
    public Long q1ORKN;
    public Long qLLw0g;
    public Long rjljd6i;
    public Long uTIfLNK0;
    public Long zDWsfFRp;
    public Long zPJpxWz;
    public final IMpOqqn aXYSYCVY = new IMpOqqn("qr2eas");
    public final IMpOqqn eLbhX59K = new IMpOqqn(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS);
    public long uYRSwDm = 0;

    public JQAVH(HicDZW hicDZW) {
        this.eszJ2B0a = hicDZW;
    }

    public IMpOqqn aXYSYCVY() {
        return this.eLbhX59K;
    }

    public void bsO5Vo() {
        UltraScannerMetrics ultraScannerMetrics = UltraScannerMetrics.INSTANCE;
        ultraScannerMetrics.resetCameraFirstFrameToQrResolve();
        ultraScannerMetrics.resetSwipeToCameraFirstFrame();
    }

    public void c1pvtY() {
        if (this.zPJpxWz != null) {
            this.eszJ2B0a.zDWsfFRp().setTcache(Long.valueOf(System.currentTimeMillis() - this.zPJpxWz.longValue()));
        }
    }

    public void ceTXybVl(String str) {
        UltraScannerMetrics ultraScannerMetrics = UltraScannerMetrics.INSTANCE;
        ultraScannerMetrics.resetSwipeToCameraFirstFrame();
        ultraScannerMetrics.resetCameraFirstFrameToQrResolve();
        ultraScannerMetrics.startSwipeToCameraFirstFrame();
        this.eszJ2B0a.zDWsfFRp().setTrigger_point(str);
        this.eszJ2B0a.zDWsfFRp().setScanTriggerPoint(str);
    }

    public void d3penA() {
        this.aXYSYCVY.eLbhX59K();
    }

    public void dUI84() {
        if (this.qLLw0g != null) {
            this.eszJ2B0a.zDWsfFRp().setCameraOpenTime(Long.valueOf(System.currentTimeMillis() - this.qLLw0g.longValue()));
        }
    }

    public void eImdmIyv(String str) {
        this.eszJ2B0a.jAM6dcNA(true);
        this.ivfTYNl = Long.valueOf(System.currentTimeMillis());
        this.eszJ2B0a.zDWsfFRp().setScanTriggerPoint(str);
    }

    public Long eLbhX59K() {
        return this.osx7Pl0E;
    }

    public void eTQUrp() {
        this.zPJpxWz = Long.valueOf(System.currentTimeMillis());
    }

    public void egsKh(String str) {
        UltraScannerMetrics.INSTANCE.startSwipeToCameraFirstFrame();
        this.eszJ2B0a.zDWsfFRp().setTrigger_point(str);
    }

    public long eszJ2B0a() {
        return this.uYRSwDm;
    }

    public void f4bPf() {
        this.q1ORKN = Long.valueOf(System.currentTimeMillis());
    }

    public void fk0tr() {
        this.eLbhX59K.eLbhX59K();
    }

    public void gA0EO() {
        this.uTIfLNK0 = Long.valueOf(System.currentTimeMillis());
    }

    public IMpOqqn ivfTYNl() {
        return this.aXYSYCVY;
    }

    public void jAM6dcNA(I1KGSb0S i1KGSb0S, int i10, String str) {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getTrigger_point() == null || qrDataZDWsfFRp.getQrFound_qrResolution() != null || this.oZ7qYn == null) {
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.rjljd6i = lValueOf;
        qrDataZDWsfFRp.setQrFound_qrResolution(Long.valueOf(lValueOf.longValue() - this.oZ7qYn.longValue()));
        qrDataZDWsfFRp.setQrPayload(i1KGSb0S.ivfTYNl());
        qrDataZDWsfFRp.setScannedCount(String.valueOf(i10));
        qrDataZDWsfFRp.setScanSessionId(str);
    }

    public void jdF33N() {
        this.qLLw0g = Long.valueOf(System.currentTimeMillis());
    }

    public void mK94T() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getScanClick_UIVisible() != null || this.ivfTYNl == null) {
            return;
        }
        qrDataZDWsfFRp.setScanClick_UIVisible(Long.valueOf(System.currentTimeMillis() - this.ivfTYNl.longValue()));
    }

    public final void mTWLV() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        UltraScannerMetrics ultraScannerMetrics = UltraScannerMetrics.INSTANCE;
        ultraScannerMetrics.stopCameraFirstFrameToQrResolve();
        try {
            Long totalTimeFromCameraFirstFrameToQrResolve = ultraScannerMetrics.getTotalTimeFromCameraFirstFrameToQrResolve();
            if (totalTimeFromCameraFirstFrameToQrResolve != null) {
                qrDataZDWsfFRp.setFirstFrame_QrFound(totalTimeFromCameraFirstFrameToQrResolve);
            }
            Long totalTimeFromFragmentInitToQrResolve = ultraScannerMetrics.getTotalTimeFromFragmentInitToQrResolve();
            if (totalTimeFromFragmentInitToQrResolve != null) {
                qrDataZDWsfFRp.setFirstFrame_qrFoundNew(totalTimeFromFragmentInitToQrResolve);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public void n84TFkA9() {
        UltraScannerMetrics.INSTANCE.resetAll();
    }

    public void nyeBEo(String str) {
        this.eszJ2B0a.jAM6dcNA(true);
        this.zDWsfFRp = Long.valueOf(System.currentTimeMillis());
        this.eszJ2B0a.zDWsfFRp().setTrigger_point(str);
    }

    public void oZ7qYn() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        try {
            if (qrDataZDWsfFRp.getTrigger_point() == null || qrDataZDWsfFRp.getQrResolution_enterAmount() != null || this.rjljd6i == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            qrDataZDWsfFRp.setQrResolution_enterAmount(Long.valueOf(jCurrentTimeMillis - this.rjljd6i.longValue()));
            qrDataZDWsfFRp.setScanClick_enterAmount(Long.valueOf((jCurrentTimeMillis - this.zDWsfFRp.longValue()) - qrDataZDWsfFRp.getFirstFrame_QrFound().longValue()));
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public void osx7Pl0E() {
        this.uYRSwDm++;
    }

    public void oyaOvpOs() {
        if (this.q1ORKN != null) {
            this.eszJ2B0a.zDWsfFRp().setSurfaceCreatedTime(Long.valueOf(System.currentTimeMillis() - this.q1ORKN.longValue()));
        }
    }

    public void q1ORKN() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        try {
            if (qrDataZDWsfFRp.getScanTriggerPoint() == null) {
                return;
            }
            if (qrDataZDWsfFRp.getUIVisible_firstFrame() == null && this.zDWsfFRp != null) {
                qrDataZDWsfFRp.setUIVisible_firstFrame(Long.valueOf(this.osx7Pl0E.longValue() - this.zDWsfFRp.longValue()));
            }
            if (!QrScanSessionLogger.ACTION_BACKGROUND.equalsIgnoreCase(qrDataZDWsfFRp.getScanTriggerPoint()) || this.ivfTYNl == null) {
                if (qrDataZDWsfFRp.getScanClick_firstFrame_timeTaken() != null || qrDataZDWsfFRp.getScanClick_UIVisible() == null || qrDataZDWsfFRp.getUIVisible_firstFrame() == null) {
                    return;
                }
                qrDataZDWsfFRp.setScanClick_firstFrame_timeTaken(Long.valueOf(qrDataZDWsfFRp.getScanClick_UIVisible().longValue() + qrDataZDWsfFRp.getUIVisible_firstFrame().longValue()));
                return;
            }
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            this.dUI84 = lValueOf;
            long jLongValue = lValueOf.longValue() - this.ivfTYNl.longValue();
            qrDataZDWsfFRp.setUIVisible_firstFrame(Long.valueOf(jLongValue));
            qrDataZDWsfFRp.setScanClick_firstFrame_timeTaken(Long.valueOf(jLongValue));
        } catch (Throwable th2) {
            th2.getMessage();
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    public final void qLLw0g() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        UltraScannerMetrics ultraScannerMetrics = UltraScannerMetrics.INSTANCE;
        ultraScannerMetrics.startCameraFirstFrameToQrResolve();
        long jStopSwipeToCameraFirstFrame = ultraScannerMetrics.stopSwipeToCameraFirstFrame();
        if (jStopSwipeToCameraFirstFrame == -1) {
            return;
        }
        qrDataZDWsfFRp.setUIVisible_firstFrame(0L);
        qrDataZDWsfFRp.setScanClick_firstFrame_timeTaken(Long.valueOf(jStopSwipeToCameraFirstFrame));
        qrDataZDWsfFRp.setScanClick_firstFrame(Long.valueOf(jStopSwipeToCameraFirstFrame));
        qrDataZDWsfFRp.setCameraPreviewTime(Long.valueOf(jStopSwipeToCameraFirstFrame));
    }

    public void rJCQt16(String str, int i10, String str2) {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getTrigger_point() == null || qrDataZDWsfFRp.getQrFound_qrResolution() != null || this.oZ7qYn == null) {
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.rjljd6i = lValueOf;
        qrDataZDWsfFRp.setQrFound_qrResolution(Long.valueOf(lValueOf.longValue() - this.oZ7qYn.longValue()));
        qrDataZDWsfFRp.setQrPayload(str);
        qrDataZDWsfFRp.setScannedCount(String.valueOf(i10));
        qrDataZDWsfFRp.setScanSessionId(str2);
    }

    public void rjljd6i() {
        if (HicDZW.dUI84() == QrData.UiMode.ULTRA) {
            qLLw0g();
        } else {
            zPJpxWz();
        }
    }

    public void rtsRj() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getScanClick_scanScreenReady() != null || this.zDWsfFRp == null) {
            return;
        }
        qrDataZDWsfFRp.setScanClick_scanScreenReady(Long.valueOf(System.currentTimeMillis() - this.zDWsfFRp.longValue()));
    }

    public void sMxPLer() {
        if (this.zPJpxWz != null) {
            this.eszJ2B0a.zDWsfFRp().setTbackend(Long.valueOf(System.currentTimeMillis() - this.zPJpxWz.longValue()));
        }
    }

    public final void uTIfLNK0() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getTrigger_point() == null || qrDataZDWsfFRp.getFirstFrame_QrFound() != null || this.osx7Pl0E == null) {
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.oZ7qYn = lValueOf;
        qrDataZDWsfFRp.setFirstFrame_QrFound(Long.valueOf(lValueOf.longValue() - this.osx7Pl0E.longValue()));
    }

    public void uYRSwDm(long j10) {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (j10 != -1) {
            qrDataZDWsfFRp.setBarcodeSuccessDecodeTime(Long.valueOf(j10));
        }
        if (HicDZW.dUI84() == QrData.UiMode.ULTRA) {
            mTWLV();
        } else {
            uTIfLNK0();
            yxejkub();
        }
    }

    public void wtGiK9b(long j10) {
        this.eszJ2B0a.zDWsfFRp().setScanClick_UIVisible(Long.valueOf(j10));
        this.eszJ2B0a.zDWsfFRp().setScanClick_scanScreenReady(Long.valueOf(j10));
    }

    public final void yxejkub() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getScanTriggerPoint() == null) {
            return;
        }
        if (QrScanSessionLogger.ACTION_BACKGROUND.equalsIgnoreCase(qrDataZDWsfFRp.getScanTriggerPoint()) && this.dUI84 != null) {
            qrDataZDWsfFRp.setFirstFrame_qrFoundNew(Long.valueOf(System.currentTimeMillis() - this.dUI84.longValue()));
        } else {
            if (qrDataZDWsfFRp.getFirstFrame_qrFoundNew() != null || this.osx7Pl0E == null) {
                return;
            }
            qrDataZDWsfFRp.setFirstFrame_qrFoundNew(Long.valueOf(System.currentTimeMillis() - this.osx7Pl0E.longValue()));
        }
    }

    public void z3luKc(String str) {
        UltraScannerMetrics.INSTANCE.startFragmentInitToUiResume();
        this.eszJ2B0a.zDWsfFRp().setTrigger_point(str);
        this.eszJ2B0a.zDWsfFRp().setScanTriggerPoint(str);
    }

    public Long zDWsfFRp() {
        return this.rjljd6i;
    }

    public final void zPJpxWz() {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getTrigger_point() == null) {
            return;
        }
        if (qrDataZDWsfFRp.getScanClick_firstFrame() == null && this.zDWsfFRp != null) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            this.osx7Pl0E = lValueOf;
            qrDataZDWsfFRp.setScanClick_firstFrame(Long.valueOf(lValueOf.longValue() - this.zDWsfFRp.longValue()));
            if (this.uTIfLNK0 != null) {
                qrDataZDWsfFRp.setCameraPreviewTime(Long.valueOf(this.osx7Pl0E.longValue() - this.uTIfLNK0.longValue()));
            }
            qrDataZDWsfFRp.setLaunchSource(HicDZW.eLbhX59K());
        }
        q1ORKN();
    }
}
