package net.one97.paytm.referral.utility;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public final Handler aXYSYCVY = new Handler(Looper.getMainLooper());
    public final BottomSheetDialog eszJ2B0a;

    public JQAVH(BottomSheetDialog bottomSheetDialog) {
        this.eszJ2B0a = bottomSheetDialog;
    }

    public static final void aXYSYCVY(JQAVH jqavh) {
        try {
            BottomSheetDialog bottomSheetDialog = jqavh.eszJ2B0a;
            if (bottomSheetDialog != null) {
                if (!bottomSheetDialog.isShowing()) {
                    bottomSheetDialog = null;
                }
                if (bottomSheetDialog != null) {
                    bottomSheetDialog.cancel();
                }
            }
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public final void popupclosed() {
        this.aXYSYCVY.post(new Runnable() { // from class: net.one97.paytm.referral.utility.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.aXYSYCVY(this.njNibPNp);
            }
        });
    }
}
