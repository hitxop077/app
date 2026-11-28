package Bm;

import Ac.HicDZW;
import Sm.W7Cnq5;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.utils.CustomSwipeRelativeLayout;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public final PaySendActivityV2 eszJ2B0a;

    public LNd998w(PaySendActivityV2 activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = activity;
    }

    public static final void zDWsfFRp(LNd998w lNd998w) {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.c1pvtY();
        lNd998w.eszJ2B0a.xnFvJEz().getCloseScannerOnSlideDown().postValue(Boolean.valueOf(lNd998w.eszJ2B0a.xnFvJEz().getShouldExit()));
        p454op.MY3jR.f4bPf(lNd998w.eszJ2B0a.getWindow(), 0);
    }

    public final Fragment aXYSYCVY(boolean z10, boolean z11, boolean z12, boolean z13, String str, Boolean bool, Boolean bool2, Boolean bool3, int i10, String str2) {
        if (Intrinsics.areEqual(bool3, Boolean.TRUE)) {
            return Jm.MY3jR.eszJ2B0a.eszJ2B0a(z10, z11, z12, z13, str, bool, bool2, bool3, i10);
        }
        return W7Cnq5.qLLw0g() ? Qm.MY3jR.eszJ2B0a.eszJ2B0a(z10, z11, z12, z13, str, bool, bool2, bool3, i10, str2) : Jm.MY3jR.eszJ2B0a.eszJ2B0a(z10, z11, z12, z13, str, bool, bool2, bool3, i10);
    }

    public final void dUI84() {
        rjljd6i(this.eszJ2B0a.getResources().getColor(R.color.black));
        View decorView = this.eszJ2B0a.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1);
    }

    public final void eLbhX59K() {
        View viewFindViewById = this.eszJ2B0a.findViewById(R.id.lyt_scan_main);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type net.one97.paytm.common.utils.CustomSwipeRelativeLayout");
        ((CustomSwipeRelativeLayout) viewFindViewById).setOnCloseListener(new CustomSwipeRelativeLayout.MY3jR() { // from class: Bm.RFQ3AA8
            @Override // net.one97.paytm.common.utils.CustomSwipeRelativeLayout.MY3jR
            public final void eszJ2B0a() {
                LNd998w.zDWsfFRp(this.eszJ2B0a);
            }
        });
    }

    public final void ivfTYNl() {
        try {
            ActionBar supportActionBar = this.eszJ2B0a.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.sgXstV();
            }
            PaySendActivityV2 paySendActivityV2 = this.eszJ2B0a;
            paySendActivityV2.setTitle(paySendActivityV2.getString(R.string.request_money));
            this.eszJ2B0a.getSupportFragmentManager().kuaYnerb(null, 1);
            this.eszJ2B0a.getSupportFragmentManager().rtsRj().sMxPLer(0, 0).n84TFkA9(R.id.scan_only_frag_container_ll, Km.RFQ3AA8.mEx3H(), this.eszJ2B0a.getRequestGeneratorTag()).qLLw0g();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final void oZ7qYn(boolean z10, String str, boolean z11) {
        try {
            try {
                this.eszJ2B0a.getSupportFragmentManager().rtsRj().n84TFkA9(R.id.scan_only_frag_container_ll, aXYSYCVY(this.eszJ2B0a.xnFvJEz().getIsScanOnly(), this.eszJ2B0a.xnFvJEz().getDoReadText(), this.eszJ2B0a.xnFvJEz().getIsFromMiddleScan(), this.eszJ2B0a.xnFvJEz().getIsDeviceIdValidateOnly(), str, Boolean.valueOf(z11), Boolean.valueOf(z10), Boolean.valueOf(this.eszJ2B0a.xnFvJEz().getIsFromH5()), this.eszJ2B0a.xnFvJEz().getScannerType(), this.eszJ2B0a.xnFvJEz().getUthMedium()), this.eszJ2B0a.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String()).oZ7qYn(this.eszJ2B0a.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String()).qLLw0g();
                this.eszJ2B0a.xnFvJEz().lfkSI();
            } catch (Exception e10) {
                e = e10;
                HicDZW.zDWsfFRp(e);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void osx7Pl0E(Bundle bundle) {
        rjljd6i(this.eszJ2B0a.getResources().getColor(R.color.black));
        View decorView = this.eszJ2B0a.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1);
        this.eszJ2B0a.findViewById(R.id.scan_only_frag_container_ll).setVisibility(0);
        if (this.eszJ2B0a.xnFvJEz().getIsFromH5() || !W7Cnq5.qLLw0g()) {
            eLbhX59K();
        }
        if (bundle == null) {
            this.eszJ2B0a.unpHX(false, null, false);
        }
        if (this.eszJ2B0a.xnFvJEz().getDoReadText()) {
            this.eszJ2B0a.findViewById(R.id.recentsContainer).setVisibility(8);
        }
        if (Build.VERSION.SDK_INT < 26) {
            this.eszJ2B0a.setRequestedOrientation(1);
        }
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.sMxPLer();
    }

    public final void rjljd6i(int i10) {
        Window window = this.eszJ2B0a.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            window.addFlags(Integer.MIN_VALUE);
            decorView.setSystemUiVisibility(8192);
            window.setStatusBarColor(i10);
        }
    }
}
