package net.one97.paytm.quickpay.activity;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QuickPaymentActivity extends PaytmActivity {
    public ProgressDialog njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ Dialog njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        public AAnYcst(Dialog dialog, W7Cnq5 w7Cnq5) {
            this.njNibPNp = dialog;
            this.vo5p9AUA = w7Cnq5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.dismiss();
            this.vo5p9AUA.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public final /* synthetic */ Dialog njNibPNp;
        public final /* synthetic */ Activity vo5p9AUA;

        public LNd998w(Dialog dialog, Activity activity) {
            this.njNibPNp = dialog;
            this.vo5p9AUA = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.dismiss();
            this.vo5p9AUA.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Dialog njNibPNp;
        public final /* synthetic */ Activity vo5p9AUA;

        public MY3jR(Dialog dialog, Activity activity) {
            this.njNibPNp = dialog;
            this.vo5p9AUA = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.dismiss();
            this.vo5p9AUA.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public N1vNRFSd(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ Dialog njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        public RFQ3AA8(Dialog dialog, W7Cnq5 w7Cnq5) {
            this.njNibPNp = dialog;
            this.vo5p9AUA = w7Cnq5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.dismiss();
            this.vo5p9AUA.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public XbU7b(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(p563se.W7Cnq5.osx7Pl0E(context));
    }

    public void gmzPK(String str, String str2) {
        JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(str);
        jmXmcSi.zDWsfFRp(str2);
        jmXmcSi.setCanceledOnTouchOutside(false);
        jmXmcSi.eLbhX59K(-3, getResources().getString(R.string.p2p_ok), new XbU7b(jmXmcSi));
        if (isFinishing()) {
            return;
        }
        jmXmcSi.show();
    }

    public void kbvYIwF(Activity activity, String str) {
        Dialog dialog = new Dialog(activity);
        dialog.setContentView(R.layout.reminder_edit_success_screen);
        dialog.setCanceledOnTouchOutside(false);
        ((TextView) dialog.findViewById(R.id.qp_dialog_message_tv)).setText(str);
        if (activity.isFinishing()) {
            return;
        }
        dialog.getWindow();
        dialog.show();
        new Handler().postDelayed(new LNd998w(dialog, activity), 2000L);
    }

    public void ldrPnFf5(Activity activity, String str) {
        Dialog dialog = new Dialog(activity);
        dialog.setContentView(R.layout.reminder_success_creation_lyt);
        dialog.setCanceledOnTouchOutside(false);
        ((TextView) dialog.findViewById(R.id.qp_dialog_message_tv)).setText(str);
        if (activity.isFinishing()) {
            return;
        }
        dialog.getWindow().setLayout(-1, -2);
        dialog.show();
        new Handler().postDelayed(new MY3jR(dialog, activity), 2000L);
    }

    public void nimiGA(Activity activity, String str, W7Cnq5 w7Cnq5) {
        Dialog dialog = new Dialog(activity);
        dialog.setContentView(R.layout.payment_reminder_creation_lyt);
        dialog.setCanceledOnTouchOutside(false);
        ((TextView) dialog.findViewById(R.id.qp_message_tv)).setText(str);
        if (activity.isFinishing()) {
            return;
        }
        dialog.getWindow();
        dialog.show();
        new Handler().postDelayed(new RFQ3AA8(dialog, w7Cnq5), 2000L);
    }

    public void njNibPNp(Activity activity, String str, W7Cnq5 w7Cnq5) {
        Dialog dialog = new Dialog(activity);
        dialog.setContentView(R.layout.reminder_success_creation_lyt);
        dialog.setCanceledOnTouchOutside(false);
        ((TextView) dialog.findViewById(R.id.qp_message_tv)).setText(str);
        if (activity.isFinishing()) {
            return;
        }
        dialog.getWindow().setLayout(-1, -2);
        dialog.show();
        new Handler().postDelayed(new AAnYcst(dialog, w7Cnq5), 2000L);
    }

    public void removeProgressDialog() {
        ProgressDialog progressDialog = this.njNibPNp;
        if (progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
            return;
        }
        this.njNibPNp.dismiss();
        this.njNibPNp = null;
    }

    public void setStatusBarColor(int i10) {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            window.addFlags(Integer.MIN_VALUE);
            if (decorView != null) {
                decorView.setSystemUiVisibility(8192);
            }
            window.setStatusBarColor(i10);
        }
    }

    public void showProgressDialog(Context context, String str) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.njNibPNp;
            if (progressDialog == null || !progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = new ProgressDialog(context);
                this.njNibPNp = progressDialog2;
                try {
                    progressDialog2.setProgressStyle(0);
                    this.njNibPNp.setMessage(str);
                    this.njNibPNp.setCancelable(false);
                    this.njNibPNp.setCanceledOnTouchOutside(false);
                    this.njNibPNp.show();
                } catch (Exception unused) {
                }
            }
        }
    }

    public void vo5p9AUA(ImageView imageView, String str) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.ic_default_bank);
        if (!TextUtils.isEmpty(str)) {
            if (str.toUpperCase().startsWith("ICIC")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131233694);
            } else if (str.toUpperCase().startsWith("KOT")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131233749);
            } else if (str.toUpperCase().startsWith("UTI")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131231328);
            } else if (str.toUpperCase().startsWith("HDF")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131232541);
            } else if (str.toUpperCase().startsWith("SBI")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131234924);
            } else if (str.toUpperCase().startsWith("PNB")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131234578);
            } else if (str.toUpperCase().startsWith("UPI")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, 2131232698);
            } else if (str.toUpperCase().startsWith("PYT")) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.ic_paytm);
            }
        }
        imageView.setImageDrawable(drawableOsx7Pl0E);
    }

    public void xINpNt2d() {
        JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(getResources().getString(R.string.no_connection));
        jmXmcSi.zDWsfFRp(getResources().getString(R.string.no_internet));
        jmXmcSi.setCanceledOnTouchOutside(false);
        jmXmcSi.eLbhX59K(-3, getResources().getString(R.string.p2p_ok), new N1vNRFSd(jmXmcSi));
        jmXmcSi.show();
    }

    public String z4RQA(boolean z10, String str, String str2, String str3, String str4, String str5) {
        if (!z10) {
            String str6 = "paytmmp://cash_wallet?featuretype=money_transfer&pa=" + str + "&pn=" + str2;
            if (TextUtils.isEmpty(str5)) {
                return str6;
            }
            return str6 + "&am=" + str5;
        }
        String str7 = "paytmmp://cash_wallet?featuretype=money_transfer&account=" + str + "&pn=" + str2 + "&ifsc=" + str3;
        if (!TextUtils.isEmpty(str4)) {
            str7 = str7 + "&bank_name=" + str4;
        }
        if (TextUtils.isEmpty(str5)) {
            return str7;
        }
        return str7 + "&am=" + str5;
    }
}
