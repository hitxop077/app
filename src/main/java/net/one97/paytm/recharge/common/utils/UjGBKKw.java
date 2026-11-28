package net.one97.paytm.recharge.common.utils;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UjGBKKw {
    public CJROrderSummaryAction eszJ2B0a;
    public String aXYSYCVY = null;
    public String eLbhX59K = null;
    public String zDWsfFRp = "";
    public String ivfTYNl = "";

    public UjGBKKw(CJROrderSummaryAction cJROrderSummaryAction) {
        this.eszJ2B0a = cJROrderSummaryAction;
    }

    public static boolean eLbhX59K(Object obj) {
        if (obj != null) {
            return (obj instanceof String) && ((String) obj).trim().length() == 0;
        }
        return true;
    }

    public static Dialog eszJ2B0a(Context context, String str, String str2, String str3, String str4, View.OnClickListener onClickListener) {
        Dialog dialog = new Dialog(context, R.style.Theme.DeviceDefault.Light.Dialog);
        dialog.setCancelable(false);
        dialog.setContentView(net.one97.paytm.recharge.SFMiYa.dialog_insurance_cancel);
        dialog.setTitle(str);
        TextView textView = (TextView) dialog.findViewById(net.one97.paytm.recharge.VVpVRy.dialog_ic_message);
        if (!eLbhX59K(str2)) {
            textView.setText(str2);
        }
        if (!eLbhX59K(str3)) {
            TextView textView2 = (TextView) dialog.findViewById(net.one97.paytm.recharge.VVpVRy.dialog_ic_ok);
            textView2.setVisibility(0);
            textView2.setText(str3);
            textView2.setOnClickListener(onClickListener);
        }
        if (!eLbhX59K(str4)) {
            TextView textView3 = (TextView) dialog.findViewById(net.one97.paytm.recharge.VVpVRy.dialog_ic_cancel);
            textView3.setVisibility(0);
            textView3.setText(str4);
            textView3.setOnClickListener(onClickListener);
        }
        return dialog;
    }

    public UjGBKKw aXYSYCVY(Boolean bool) {
        UjGBKKw ujGBKKw = new UjGBKKw();
        if (!bool.booleanValue()) {
            ujGBKKw.eLbhX59K = this.eszJ2B0a.getConfirmation();
            return ujGBKKw;
        }
        ujGBKKw.aXYSYCVY = this.eszJ2B0a.getAlert().getHeading();
        ujGBKKw.eLbhX59K = this.eszJ2B0a.getAlert().getMessage();
        ujGBKKw.zDWsfFRp = this.eszJ2B0a.getAlert().getOkbutton();
        ujGBKKw.ivfTYNl = this.eszJ2B0a.getAlert().getCancelButton();
        return ujGBKKw;
    }

    public UjGBKKw() {
    }
}
