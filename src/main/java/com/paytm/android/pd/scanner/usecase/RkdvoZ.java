package com.paytm.android.pd.scanner.usecase;

import com.paytm.android.ebd.viewmodel.EBDAnalyticsViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ implements LksRT6 {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final com.paytm.android.pd.common.manager.utility.MY3jR eLbhX59K;
    public final H3.MY3jR eszJ2B0a;

    public RkdvoZ(H3.MY3jR configStore, O3.RFQ3AA8 communicator, com.paytm.android.pd.common.manager.utility.MY3jR utility) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(utility, "utility");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = utility;
    }

    public static /* synthetic */ EBDAnalyticsViewModel.MY3jR eTQUrp(RkdvoZ rkdvoZ, G3.LNd998w lNd998w, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        if ((i10 & 256) != 0) {
            str8 = "scanning_QR_2";
        }
        return rkdvoZ.mK94T(lNd998w, str, str2, str3, str4, str5, str6, str7, str8);
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void aXYSYCVY(String label, String screenName) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_SEARCH_BAR_CLICKED, label, null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void bsO5Vo(float f10, String str, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (Math.abs(f10 - 1.0f) < 0.01f) {
            return;
        }
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_QR_SCANNED_ZOOM_MODE, W3.O5Z56VT6.eszJ2B0a.eszJ2B0a(f10), str, null, null, null, null, null, screenName, 248, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void c1pvtY(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_ZOOM_CTA_CLICKED, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void dUI84(String str) {
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.PROMO_WIDGET_SHOW, C3.RFQ3AA8.oZ7qYn(str), null, null, null, null, null, null, null, 508, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void eImdmIyv(GU39Hcg.MY3jR frameTimeAnalysisResult, String screenName) {
        Intrinsics.checkNotNullParameter(frameTimeAnalysisResult, "frameTimeAnalysisResult");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(mK94T(G3.LNd998w.SCANNER_FRAME_TIME_ANALYSIS, "QR burst", String.valueOf(frameTimeAnalysisResult.eLbhX59K()), String.valueOf(frameTimeAnalysisResult.zDWsfFRp()), String.valueOf(frameTimeAnalysisResult.aXYSYCVY()), p763z6.AAnYcst.Provider.eszJ2B0a().name(), this.eLbhX59K.zDWsfFRp().name(), String.valueOf(frameTimeAnalysisResult.eszJ2B0a()), screenName));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void eLbhX59K(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_SHOW_QR_CTA_CLICKED, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void eszJ2B0a(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_ZOOM_SLIDER_SCROLLED, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void ivfTYNl(boolean z10, String str, long j10, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        zDWsfFRp(z10, (W3.NUIvmoc.aXYSYCVY(this.aXYSYCVY.k1RnCK1W(), this.eszJ2B0a.oFBLnx7()) && W3.NUIvmoc.eLbhX59K(str, this.eszJ2B0a.wZvYQ())) ? "paytm_new_QR" : "Non_Paytm_QR", str, j10, screenName);
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void jAM6dcNA(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_EXTERNAL_QR_DETECTED, null, null, null, null, null, null, null, screenName, 254, null));
    }

    public final EBDAnalyticsViewModel.MY3jR mK94T(G3.LNd998w lNd998w, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new EBDAnalyticsViewModel.MY3jR(G3.RFQ3AA8.SCANNER_CATEGORY.getValue(), "", str8, lNd998w.getValue(), str, str2, str3, str4, str5, str6, str7);
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void mTWLV(boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, z10 ? G3.LNd998w.SCANNER_FLASH_OFF : G3.LNd998w.SCANNER_FLASH_ON, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void n84TFkA9(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_PINCH_TO_ZOOM, null, null, null, null, null, null, null, screenName, 254, null));
    }

    public final String nyeBEo(String str) {
        return (str == null || str.length() == 0 || !StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) ? "" : StringsKt.substringAfter$default(str, "@", (String) null, 2, (Object) null);
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void oZ7qYn(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_EXTERNAL_URL_DIALOG_SHOWN, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void osx7Pl0E(String ctaClick, String screenName) {
        Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_EXTERNAL_URL_DIALOG_CTA_CLICK, ctaClick, null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void oyaOvpOs(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_SWIPE_DOWN, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void q1ORKN(XbU7b ctaClicked, String screenName) {
        Intrinsics.checkNotNullParameter(ctaClicked, "ctaClicked");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_CAMERA_PERMISSION_CTA_CLICKED, ctaClicked.getValue(), null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void qLLw0g(VI3TfJlk type, Gyx10a qrType, p763z6.MY3jR gpuClass, String cameraVersion, String screenName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(qrType, "qrType");
        Intrinsics.checkNotNullParameter(gpuClass, "gpuClass");
        Intrinsics.checkNotNullParameter(cameraVersion, "cameraVersion");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_QR_ANIMATION_SHOWN, type.getValue(), qrType.getValue(), p763z6.AAnYcst.Provider.eszJ2B0a().name(), gpuClass.name(), cameraVersion, null, null, screenName, 192, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void rJCQt16(boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.BORDER_ANIMATION_SHOWN, z10 ? "animation_shown" : "animation_not_shown", null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void rjljd6i(N1vNRFSd choice, String screenName) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_CONTACT_PERMISSION_DIALOG_CTA_CLICK, choice.getValue(), null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void rtsRj(boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_GALLERY_CLICKED, z10 ? "camera_permission_allowed" : "camera_permission_denied", null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void sMxPLer(boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_SCAN_COMPLETE, z10 ? "gallery_photo" : "camera", null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void uTIfLNK0(boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_CONTACT_PERMISSION_CLICK, z10 ? "allow_deny_and_dont_ask_again" : "allow_deny", null, null, null, null, null, null, screenName, 252, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void uYRSwDm(String segment, String screenName) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_PAGE_SHOWN, segment, p763z6.AAnYcst.Provider.eszJ2B0a().name(), null, null, null, null, null, screenName, 248, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void yxejkub(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.TO_BANK_SETTINGS_CLICKED, null, null, null, null, null, null, null, screenName, 254, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void zDWsfFRp(boolean z10, String qrType, String str, long j10, String screenName) {
        String str2;
        Intrinsics.checkNotNullParameter(qrType, "qrType");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        double dCurrentTimeMillis = (System.currentTimeMillis() - j10) / ((double) 1000);
        if (dCurrentTimeMillis >= 0.0d && dCurrentTimeMillis < 2.0d) {
            str2 = "0-2";
        } else if (dCurrentTimeMillis >= 2.0d && dCurrentTimeMillis < 4.0d) {
            str2 = "2-4";
        } else if (dCurrentTimeMillis >= 4.0d && dCurrentTimeMillis < 6.0d) {
            str2 = "4-6";
        } else if (dCurrentTimeMillis < 6.0d || dCurrentTimeMillis >= 8.0d) {
            str2 = (dCurrentTimeMillis < 8.0d || dCurrentTimeMillis >= 10.0d) ? "10+" : "8-10";
        } else {
            str2 = "6-8";
        }
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_ALL_IN_ONE_QR, z10 ? "gallery_photo" : "camera", qrType, nyeBEo(str), null, null, null, str2, screenName, 112, null));
    }

    @Override // com.paytm.android.pd.scanner.usecase.LksRT6
    public void zPJpxWz(XbU7b ctaShown, String screenName) {
        Intrinsics.checkNotNullParameter(ctaShown, "ctaShown");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.pIeOLUO0(eTQUrp(this, G3.LNd998w.SCANNER_CAMERA_PERMISSION_UI_SHOWN, ctaShown.getValue(), null, null, null, null, null, null, screenName, 252, null));
    }
}
