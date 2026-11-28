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
public class XlD7V {
    public String aXYSYCVY;
    public String eLbhX59K;
    public Dialog eszJ2B0a;
    public View ivfTYNl;
    public final Context zDWsfFRp;
    public boolean osx7Pl0E = false;
    public boolean dUI84 = false;

    public XlD7V(Context context) {
        this.zDWsfFRp = context;
    }

    public void aXYSYCVY(String str) {
        this.aXYSYCVY = str;
    }

    public void eLbhX59K() {
        Dialog dialog = this.eszJ2B0a;
        if (dialog == null || !dialog.isShowing()) {
            Dialog dialog2 = new Dialog(this.zDWsfFRp);
            this.eszJ2B0a = dialog2;
            dialog2.requestWindowFeature(1);
            this.eszJ2B0a.setContentView(UpCEL.wallet_new_loader_dialog);
            if (!TextUtils.isEmpty(this.aXYSYCVY)) {
                ((TextView) this.eszJ2B0a.findViewById(IN53Wicu.tv_title)).setText(this.aXYSYCVY);
            }
            if (this.eLbhX59K != null) {
                ((TextView) this.eszJ2B0a.findViewById(IN53Wicu.tv_subtitle)).setText(this.eLbhX59K);
            }
            View viewFindViewById = this.eszJ2B0a.findViewById(IN53Wicu.lyt_wallet_loader);
            this.ivfTYNl = viewFindViewById;
            if (viewFindViewById != null) {
                int i10 = IN53Wicu.wallet_loader;
                if (viewFindViewById.findViewById(i10) != null) {
                    Wgo6ZTRg.eszJ2B0a.oZ7qYn((LottieAnimationView) this.ivfTYNl.findViewById(i10));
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
                Wgo6ZTRg.eszJ2B0a.zPJpxWz((LottieAnimationView) this.ivfTYNl.findViewById(i10));
            }
        }
        this.eszJ2B0a.dismiss();
    }
}
