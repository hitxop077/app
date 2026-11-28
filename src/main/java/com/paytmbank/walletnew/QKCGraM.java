package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QKCGraM {
    public String aXYSYCVY;
    public String eLbhX59K;
    public Dialog eszJ2B0a;
    public View ivfTYNl;
    public final Context zDWsfFRp;
    public boolean osx7Pl0E = false;
    public boolean dUI84 = false;

    public QKCGraM(Context context) {
        this.zDWsfFRp = context;
    }

    public void aXYSYCVY(String str) {
        this.eLbhX59K = str;
    }

    public void eLbhX59K() {
        Dialog dialog = this.eszJ2B0a;
        if (dialog == null || !dialog.isShowing()) {
            Dialog dialog2 = new Dialog(this.zDWsfFRp);
            this.eszJ2B0a = dialog2;
            dialog2.requestWindowFeature(1);
            this.eszJ2B0a.setContentView(UpCEL.uam_add_money_loader_dialog);
            if (!TextUtils.isEmpty(this.aXYSYCVY)) {
                ((TextView) this.eszJ2B0a.findViewById(IN53Wicu.tv_title)).setText(this.aXYSYCVY);
            }
            if (!TextUtils.isEmpty(this.eLbhX59K)) {
                ((TextView) this.eszJ2B0a.findViewById(IN53Wicu.tv_title)).setText(this.aXYSYCVY);
            }
            View viewFindViewById = this.eszJ2B0a.findViewById(IN53Wicu.lyt_wallet_loader);
            this.ivfTYNl = viewFindViewById;
            if (viewFindViewById != null) {
                int i10 = IN53Wicu.wallet_loader;
                if (viewFindViewById.findViewById(i10) != null) {
                    LRxkbC.eszJ2B0a.eszJ2B0a((LottieAnimationView) this.ivfTYNl.findViewById(i10));
                }
            }
            this.eszJ2B0a.setCancelable(this.osx7Pl0E);
            this.eszJ2B0a.setCanceledOnTouchOutside(this.dUI84);
            try {
                if (((Activity) this.zDWsfFRp).isFinishing()) {
                    return;
                }
                this.eszJ2B0a.show();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void eszJ2B0a() {
        Dialog dialog = this.eszJ2B0a;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        View view = this.ivfTYNl;
        if (view != null) {
            int i10 = IN53Wicu.wallet_loader;
            if (view.findViewById(i10) != null) {
                LRxkbC.eszJ2B0a.aXYSYCVY((LottieAnimationView) this.ivfTYNl.findViewById(i10));
            }
        }
        this.eszJ2B0a.dismiss();
    }

    public void zDWsfFRp(String str) {
        this.aXYSYCVY = str;
    }
}
