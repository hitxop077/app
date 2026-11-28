package Dm;

import android.net.Uri;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.CoroutineRunnable;
import net.one97.paytm.scanner.utils.H8UuVVi;
import net.one97.paytm.scanner.utils.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class GU39Hcg {
    public final JQAVH aXYSYCVY;
    public final HicDZW eszJ2B0a;

    public GU39Hcg(HicDZW hicDZW, JQAVH jqavh) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = jqavh;
    }

    public static /* synthetic */ Object eLbhX59K(QrData qrData, QrData qrData2) {
        qrData.setAttachChildViewTime(qrData2.getAttachChildViewTime());
        qrData.setBorderAnimationTime(qrData2.getBorderAnimationTime());
        qrData.setQrBurstAnimationTime(qrData2.getQrBurstAnimationTime());
        qrData.setModuleInitTime(qrData2.getModuleInitTime());
        qrData.setScannerUiBindingCreationTime(qrData2.getScannerUiBindingCreationTime());
        qrData.setScannerUiContainerCreationTime(qrData2.getScannerUiContainerCreationTime());
        qrData.setRecentsContainerRenderingTimeRenderingTime(qrData2.getRecentsContainerRenderingTime());
        qrData.setRecentsDataLoadTime(qrData2.getRecentsDataLoadTime());
        return null;
    }

    public static /* synthetic */ void eszJ2B0a(QrData qrData) {
        if (H8UuVVi.aXYSYCVY()) {
            return;
        }
        qrData.setTbackend(Long.valueOf(ScanConfigStore.INSTANCE.getScanosaurConfig().getScannerPref()));
    }

    public static /* synthetic */ void osx7Pl0E(String str, QrData qrData) {
        String queryParameter = Uri.parse(str).getQueryParameter("pa");
        if (queryParameter != null) {
            qrData.setUpiHandle(queryParameter.substring(queryParameter.lastIndexOf("@")));
        }
    }

    public static /* synthetic */ Object zDWsfFRp() {
        return null;
    }

    public void bsO5Vo() {
        sMxPLer();
    }

    public void c1pvtY(String str, int i10, Long l10, String str2, String str3) {
        String str4 = i10 == 0 ? "Zxing" : "Firebase";
        try {
            QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.yxejkub(str4, str, qLLw0g(), str2, l10.longValue(), qrDataZDWsfFRp.getScanClick_firstFrame().longValue() + qrDataZDWsfFRp.getFirstFrame_QrFound().longValue() + l10.longValue(), str3, HicDZW.oZ7qYn());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public void eImdmIyv(final String str, int i10, Long l10, String str2, boolean z10, J6.AAnYcst.MY3jR mY3jR, AtomicReference atomicReference) {
        try {
            final QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            final QrData qrData = new QrData();
            qrData.setAcceleration(p769zc.MY3jR.aXYSYCVY());
            qrData.setAction("scanClick_qrResolve");
            qrData.setEventName("scanClick_qrResolve");
            qrData.setViewVersion(HicDZW.dUI84());
            qrData.setLaunchSource(HicDZW.eLbhX59K());
            if (H8UuVVi.aXYSYCVY()) {
                eTQUrp(qrData, mY3jREszJ2B0a);
            } else {
                nyeBEo(qrData, mY3jREszJ2B0a);
            }
            if (mY3jREszJ2B0a != null) {
                J6.AAnYcst.RFQ3AA8 rfq3aa8DUI84 = mY3jREszJ2B0a.dUI84();
                if (rfq3aa8DUI84 != null) {
                    qrData.setCameraPictureHeight(rfq3aa8DUI84.eszJ2B0a());
                    qrData.setCameraPictureWidth(rfq3aa8DUI84.aXYSYCVY());
                }
                Q6.N1vNRFSd n1vNRFSdOsx7Pl0E = mY3jREszJ2B0a.osx7Pl0E();
                if (n1vNRFSdOsx7Pl0E != null) {
                    try {
                        float fEszJ2B0a = n1vNRFSdOsx7Pl0E.eszJ2B0a();
                        float fEszJ2B0a2 = n1vNRFSdOsx7Pl0E.eszJ2B0a() + n1vNRFSdOsx7Pl0E.aXYSYCVY();
                        float f10 = 0.0f;
                        if (fEszJ2B0a2 != 0.0f) {
                            float f11 = fEszJ2B0a / fEszJ2B0a2;
                            Float fValueOf = Float.valueOf(f11);
                            if (!fValueOf.isInfinite() && !fValueOf.isNaN()) {
                                f10 = f11;
                            }
                            qrData.setDarkPercent(f10);
                        } else {
                            qrData.setDarkPercent(0.0f);
                        }
                    } catch (Throwable th2) {
                        Ac.HicDZW.zDWsfFRp(th2);
                    }
                }
            }
            mK94T(qrData);
            if (mY3jR != null && mY3jR.oZ7qYn() != null) {
                qrData.setCameraResolutionHeight(mY3jR.oZ7qYn().eszJ2B0a());
                qrData.setCameraResolutionWidth(mY3jR.oZ7qYn().aXYSYCVY());
            }
            qrData.setCameraZoomvalue(oZ7qYn());
            if (mY3jR != null) {
                qrData.setFirebase_failed_attempts(mY3jR.zDWsfFRp());
                qrData.setNullDataFrameCount(mY3jR.ivfTYNl());
            }
            if (mY3jREszJ2B0a != null) {
                qrData.setFirebaseReceivedFrameCount(mY3jREszJ2B0a.rjljd6i());
            }
            qrData.setTscan(Long.valueOf(this.aXYSYCVY.eszJ2B0a()));
            qrData.setScannedCount(String.valueOf(((Set) atomicReference.get()).size()));
            qrData.setMulti_qr(atomicReference.toString());
            if (mY3jR != null) {
                qrData.setTprocess(Long.valueOf(mY3jR.zPJpxWz()));
                qrData.setFailReason(mY3jR.eLbhX59K());
            }
            qrData.setIsMultiQREnabled(String.valueOf(true));
            qrData.setQrPayload(str);
            qrData.setStatus(qLLw0g());
            qrData.setScanClick_qrFound(Long.valueOf(qrDataZDWsfFRp.getScanClick_firstFrame().longValue() + qrDataZDWsfFRp.getFirstFrame_QrFound().longValue()));
            qrData.setTimeTaken(Long.valueOf(qrDataZDWsfFRp.getScanClick_firstFrame().longValue() + qrDataZDWsfFRp.getFirstFrame_QrFound().longValue() + l10.longValue()));
            qrData.setScanSessionId(str2);
            qrData.setScanClick_firstFrame(qrDataZDWsfFRp.getScanClick_firstFrame());
            qrData.setFirstFrame_QrFound(qrDataZDWsfFRp.getFirstFrame_QrFound());
            qrData.setFirstFrame_qrFoundNew(qrDataZDWsfFRp.getFirstFrame_qrFoundNew());
            qrData.setQrFound_qrResolutionNew(String.valueOf(l10));
            qrData.setFlow(String.valueOf(z10));
            Sm.W7Cnq5.oyaOvpOs(new Function0() { // from class: Dm.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GU39Hcg.zDWsfFRp();
                }
            }, new Function0() { // from class: Dm.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GU39Hcg.eLbhX59K(qrData, qrDataZDWsfFRp);
                }
            });
            n84TFkA9(new Runnable() { // from class: Dm.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.osx7Pl0E(str, qrData);
                }
            });
            qrData.setTrigger_point(qrDataZDWsfFRp.getTrigger_point());
            qrData.setScanTriggerPoint(qrDataZDWsfFRp.getScanTriggerPoint());
            qrData.setBarcodeSuccessDecodeTime(Long.valueOf(qrDataZDWsfFRp.getBarcodeSuccessDecodeTime()));
            qrData.setScanClick_UIVisible(qrDataZDWsfFRp.getScanClick_UIVisible());
            qrData.setUIVisible_firstFrame(qrDataZDWsfFRp.getUIVisible_firstFrame());
            qrData.setScanClick_firstFrame_timeTaken(qrDataZDWsfFRp.getScanClick_firstFrame_timeTaken());
            Long firstFrame_qrFoundNew = qrDataZDWsfFRp.getFirstFrame_qrFoundNew();
            qrData.setScanClick_qrResolve_timeTaken(Long.valueOf((qrDataZDWsfFRp.getScanClick_firstFrame_timeTaken() != null ? qrDataZDWsfFRp.getScanClick_firstFrame_timeTaken().longValue() : 0L) + (firstFrame_qrFoundNew != null ? firstFrame_qrFoundNew.longValue() : 0L) + l10.longValue()));
            n84TFkA9(new Runnable() { // from class: Dm.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.eszJ2B0a(qrData);
                }
            });
            Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrData);
            qrData.getScanClick_firstFrame_timeTaken();
            qrData.getScanClick_qrResolve_timeTaken();
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void eTQUrp(QrData qrData, J6.AAnYcst.MY3jR mY3jR) {
        if (mY3jR != null) {
            qrData.setFirebaseReceivedFrameCount(mY3jR.rjljd6i());
        }
        qrData.setWinnerLibName("Firebase");
    }

    public void jAM6dcNA() {
        try {
            this.eszJ2B0a.uTIfLNK0(false);
            String strZPJpxWz = zPJpxWz();
            String strQLLw0g = qLLw0g();
            QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            if (qrDataZDWsfFRp == null || qrDataZDWsfFRp.getScanClick_firstFrame() == null) {
                return;
            }
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.sMxPLer(qrDataZDWsfFRp.getScanClick_firstFrame().longValue(), strZPJpxWz, rjljd6i(), oZ7qYn(), strQLLw0g, qrDataZDWsfFRp.getTrigger_point());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void mK94T(final QrData qrData) {
        n84TFkA9(new Runnable() { // from class: Dm.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.uYRSwDm(qrData);
            }
        });
    }

    public void mTWLV(final String str, final String str2, final String str3) {
        final long jIvfTYNl = this.aXYSYCVY.ivfTYNl().ivfTYNl();
        if (jIvfTYNl == -1) {
            return;
        }
        VI3TfJlk.zPJpxWz().oZ7qYn(new CoroutineRunnable() { // from class: Dm.AAnYcst
            @Override // net.one97.paytm.scanner.utils.CoroutineRunnable
            public final Object run(VI3TfJlk vI3TfJlk) {
                return this.eszJ2B0a.uTIfLNK0(str, jIvfTYNl, str2, str3, vI3TfJlk);
            }
        });
    }

    public final void n84TFkA9(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th2) {
            th2.getMessage();
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    public final void nyeBEo(QrData qrData, J6.AAnYcst.MY3jR mY3jR) {
        I1KGSb0S i1KGSb0SIvfTYNl = this.eszJ2B0a.ivfTYNl();
        String str = (i1KGSb0SIvfTYNl == null || i1KGSb0SIvfTYNl.dUI84() != 0) ? "Firebase" : "Zxing";
        if (mY3jR != null) {
            qrData.setFirebaseReceivedFrameCount(mY3jR.rjljd6i());
        }
        qrData.setWinnerLibName(str);
    }

    public float oZ7qYn() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public void oyaOvpOs(String str) {
        QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (qrDataZDWsfFRp.getTrigger_point() == null) {
            return;
        }
        this.eszJ2B0a.jAM6dcNA(false);
        J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            qrDataZDWsfFRp.setFirebase_failed_attempts(mY3jREszJ2B0a.zDWsfFRp());
        }
        qrDataZDWsfFRp.setAction(str);
        qrDataZDWsfFRp.setViewVersion(HicDZW.dUI84());
        if (qrDataZDWsfFRp.getFirstFrame_QrFound() == null && this.aXYSYCVY.eLbhX59K() != null) {
            this.aXYSYCVY.uYRSwDm(-1L);
        } else if (qrDataZDWsfFRp.getQrResolution_enterAmount() == null && this.aXYSYCVY.zDWsfFRp() != null) {
            this.aXYSYCVY.oZ7qYn();
        }
        Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrDataZDWsfFRp);
    }

    public final /* synthetic */ Boolean q1ORKN(String str, long j10, String str2, String str3, VI3TfJlk vI3TfJlk) {
        try {
            QrData qrData = new QrData();
            qrData.setViewVersion(HicDZW.dUI84());
            qrData.setAction(str);
            qrData.setEventName("eas_opened");
            qrData.setLaunchSource(this.eszJ2B0a.osx7Pl0E());
            qrData.setQr2eas(j10);
            qrData.setFlow(str2);
            qrData.setScreenName(str3);
            try {
                qrData.setTimeTaken(Long.valueOf(j10));
                qrData.setScanSessionId(UUID.randomUUID().toString());
            } catch (Throwable th2) {
                Ac.HicDZW.zDWsfFRp(th2);
            }
            qrData.toString();
            Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrData);
        } catch (Throwable th3) {
            Ac.HicDZW.zDWsfFRp(th3);
        }
        return Boolean.TRUE;
    }

    public String qLLw0g() {
        try {
            J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            return mY3jREszJ2B0a != null ? String.valueOf(mY3jREszJ2B0a.qLLw0g()) : SDKConstants.FALSE;
        } catch (Throwable unused) {
            return SDKConstants.FALSE;
        }
    }

    public void rJCQt16(I1KGSb0S i1KGSb0S) {
        try {
            String str = "None";
            if (i1KGSb0S.dUI84() == 0) {
                str = "Zxing";
            } else if (i1KGSb0S.dUI84() == 1) {
                str = "Firebase";
            }
            String str2 = str;
            String strZPJpxWz = zPJpxWz();
            String strQLLw0g = qLLw0g();
            QrData qrDataZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            if (qrDataZDWsfFRp == null || qrDataZDWsfFRp.getFirstFrame_QrFound() == null) {
                return;
            }
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.eImdmIyv(qrDataZDWsfFRp.getFirstFrame_QrFound().longValue(), str2, i1KGSb0S.ivfTYNl(), strZPJpxWz, rjljd6i(), oZ7qYn(), strQLLw0g);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public Pair rjljd6i() {
        J6.AAnYcst.RFQ3AA8 rfq3aa8DUI84;
        Pair pair = new Pair(0, 0);
        try {
            J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            if (mY3jREszJ2B0a != null && (rfq3aa8DUI84 = mY3jREszJ2B0a.dUI84()) != null) {
                return new Pair(Integer.valueOf(rfq3aa8DUI84.aXYSYCVY()), Integer.valueOf(rfq3aa8DUI84.eszJ2B0a()));
            }
        } catch (Throwable unused) {
        }
        return pair;
    }

    public void rtsRj(String str) {
        oyaOvpOs(str);
    }

    public void sMxPLer() {
        try {
            QrData qrData = new QrData();
            qrData.setAction(QrScanSessionLogger.ACTION_QRERROR);
            qrData.setViewVersion(HicDZW.dUI84());
            qrData.setEventName("Align Qr Error");
            J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            if (mY3jREszJ2B0a != null) {
                qrData.setNullDataFrameCount(mY3jREszJ2B0a.ivfTYNl());
                qrData.setFirebaseReceivedFrameCount(mY3jREszJ2B0a.rjljd6i());
                qrData.setFirebase_failed_attempts(mY3jREszJ2B0a.zDWsfFRp());
            }
            Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrData);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final /* synthetic */ Boolean uTIfLNK0(String str, long j10, String str2, String str3, VI3TfJlk vI3TfJlk) {
        try {
            QrData qrData = new QrData();
            qrData.setViewVersion(HicDZW.dUI84());
            qrData.setAction(str);
            qrData.setEventName("qrResolve_easOpened");
            qrData.setQr2eas(j10);
            qrData.setFlow(str2);
            qrData.setLaunchSource(this.eszJ2B0a.osx7Pl0E());
            qrData.setScreenName(str3);
            try {
                qrData.setTimeTaken(Long.valueOf(j10));
                qrData.setScanSessionId(UUID.randomUUID().toString());
            } catch (Throwable th2) {
                Ac.HicDZW.zDWsfFRp(th2);
            }
            qrData.toString();
            Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrData);
        } catch (Throwable th3) {
            Ac.HicDZW.zDWsfFRp(th3);
        }
        return Boolean.TRUE;
    }

    public final /* synthetic */ void uYRSwDm(QrData qrData) {
        J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        qrData.setByAutoZoom(!(mY3jREszJ2B0a == null || mY3jREszJ2B0a.aXYSYCVY() == null) || this.eszJ2B0a.rjljd6i());
        qrData.setCameraZoomvalue(oZ7qYn());
        oZ7qYn();
    }

    public void yxejkub(final String str, final String str2, final String str3) {
        final long jIvfTYNl = this.aXYSYCVY.aXYSYCVY().ivfTYNl();
        if (jIvfTYNl == -1) {
            return;
        }
        VI3TfJlk.zPJpxWz().oZ7qYn(new CoroutineRunnable() { // from class: Dm.MY3jR
            @Override // net.one97.paytm.scanner.utils.CoroutineRunnable
            public final Object run(VI3TfJlk vI3TfJlk) {
                return this.eszJ2B0a.q1ORKN(str, jIvfTYNl, str2, str3, vI3TfJlk);
            }
        });
    }

    public String zPJpxWz() {
        try {
            J6.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            if (mY3jREszJ2B0a == null || mY3jREszJ2B0a.oZ7qYn() == null) {
                return "";
            }
            return mY3jREszJ2B0a.oZ7qYn().aXYSYCVY() + ku.XbU7b.ANY_MARKER + mY3jREszJ2B0a.oZ7qYn().eszJ2B0a();
        } catch (Throwable unused) {
            return "";
        }
    }
}
