package net.one97.paytm.pluginupi.common.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AliKj1I {
    public String aXYSYCVY;
    public String eLbhX59K;
    public Dialog eszJ2B0a;
    public View ivfTYNl;
    public final Context zDWsfFRp;
    public boolean osx7Pl0E = false;
    public boolean dUI84 = false;

    public AliKj1I(Context context) {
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
            this.eszJ2B0a.setContentView(p363lp.XbU7b.new_upi_paytm_loader_dialog);
            if (!TextUtils.isEmpty(this.aXYSYCVY)) {
                ((TextView) this.eszJ2B0a.findViewById(p363lp.N1vNRFSd.tv_title)).setText(this.aXYSYCVY);
            }
            if (this.eLbhX59K != null) {
                ((TextView) this.eszJ2B0a.findViewById(p363lp.N1vNRFSd.tv_subtitle)).setText(this.eLbhX59K);
            }
            View viewFindViewById = this.eszJ2B0a.findViewById(p363lp.N1vNRFSd.lyt_upi_paytm_loader);
            this.ivfTYNl = viewFindViewById;
            if (viewFindViewById != null) {
                int i10 = p363lp.N1vNRFSd.upi_paytm_loader;
                if (viewFindViewById.findViewById(i10) != null) {
                    SFMiYa.aXYSYCVY((LottieAnimationView) this.ivfTYNl.findViewById(i10));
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
                ZKBAd.zDWsfFRp(e10);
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
            int i10 = p363lp.N1vNRFSd.upi_paytm_loader;
            if (view.findViewById(i10) != null) {
                SFMiYa.eLbhX59K((LottieAnimationView) this.ivfTYNl.findViewById(i10));
            }
        }
        this.eszJ2B0a.dismiss();
    }
}
