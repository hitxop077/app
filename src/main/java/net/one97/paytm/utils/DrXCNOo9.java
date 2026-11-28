package net.one97.paytm.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class DrXCNOo9 {
    public static boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ p497q7.JmXmcSi njNibPNp;

        public AAnYcst(p497q7.JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            DrXCNOo9.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ p497q7.JmXmcSi njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        public MY3jR(p497q7.JmXmcSi jmXmcSi, RFQ3AA8 rfq3aa8) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = rfq3aa8;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            DrXCNOo9.eszJ2B0a = false;
            RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            if (rfq3aa8 != null) {
                rfq3aa8.onDialogDismissed();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void onDialogDismissed();
    }

    public static WindowManager.LayoutParams aXYSYCVY(Dialog dialog) {
        WindowManager.LayoutParams layoutParams = null;
        try {
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            try {
                layoutParams2.copyFrom(dialog.getWindow().getAttributes());
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                return layoutParams2;
            } catch (Exception e10) {
                e = e10;
                layoutParams = layoutParams2;
                e.getMessage();
                return layoutParams;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static void eLbhX59K(Context context, String str, String str2, RFQ3AA8 rfq3aa8) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(context);
        if (str != null) {
            jmXmcSi.setTitle(str);
        }
        if (str2 != null) {
            jmXmcSi.zDWsfFRp(str2);
        }
        jmXmcSi.setCancelable(false);
        WindowManager.LayoutParams layoutParamsAXYSYCVY = aXYSYCVY(jmXmcSi);
        jmXmcSi.eLbhX59K(-1, context.getString(R.string.string_report_error), new MY3jR(jmXmcSi, rfq3aa8));
        jmXmcSi.eLbhX59K(-2, context.getString(R.string.cancel), new AAnYcst(jmXmcSi));
        jmXmcSi.show();
        if (layoutParamsAXYSYCVY != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsAXYSYCVY);
        }
        eszJ2B0a = true;
    }
}
