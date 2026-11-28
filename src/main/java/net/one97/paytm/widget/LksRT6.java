package net.one97.paytm.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import java.util.Date;
import net.one97.paytm.R;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LksRT6 {
    public static AlertDialog zDWsfFRp;
    public static Date eszJ2B0a = new Date();
    public static int aXYSYCVY = 0;
    public static boolean eLbhX59K = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context njNibPNp;

        public AAnYcst(Context context) {
            this.njNibPNp = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            LksRT6.eLbhX59K(this.njNibPNp);
            LksRT6.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            String packageName = this.njNibPNp.getPackageName();
            LksRT6.oZ7qYn(this.njNibPNp, true);
            this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
            LksRT6.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnCancelListener {
        public final /* synthetic */ Context njNibPNp;

        public RFQ3AA8(Context context) {
            this.njNibPNp = context;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            LksRT6.eLbhX59K(this.njNibPNp);
            LksRT6.zDWsfFRp();
        }
    }

    public static void dUI84(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context);
        ivfTYNl("*** RateThisApp Status ***");
        ivfTYNl("Install Date: " + new Date(aAnYcstAXYSYCVY.rtsRj("rta_install_date", 0L, true)));
        ivfTYNl("Launch Times: " + aAnYcstAXYSYCVY.rJCQt16("rta_launch_times", 0, true));
        ivfTYNl("Opt out: " + aAnYcstAXYSYCVY.qLLw0g("rta_opt_out", false, true));
    }

    public static void eLbhX59K(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context);
        aAnYcstAXYSYCVY.oZ7qYn("rta_install_date", true);
        aAnYcstAXYSYCVY.oZ7qYn("rta_launch_times", true);
    }

    public static void oZ7qYn(Context context, boolean z10) {
        CPitRVD.aXYSYCVY(context).eImdmIyv("rta_opt_out", z10, true);
    }

    public static void osx7Pl0E(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context);
        if (aAnYcstAXYSYCVY.rtsRj("rta_install_date", 0L, true) == 0) {
            Date date = new Date();
            aAnYcstAXYSYCVY.nyeBEo("rta_install_date", date.getTime(), true);
            ivfTYNl("First install: " + date.toString());
        }
        int iRJCQt16 = aAnYcstAXYSYCVY.rJCQt16("rta_launch_times", 0, true) + 1;
        aAnYcstAXYSYCVY.eTQUrp("rta_launch_times", iRJCQt16, true);
        ivfTYNl("Launch times; " + iRJCQt16);
        eszJ2B0a = new Date(aAnYcstAXYSYCVY.rtsRj("rta_install_date", 0L, true));
        aXYSYCVY = aAnYcstAXYSYCVY.rJCQt16("rta_launch_times", 0, true);
        eLbhX59K = aAnYcstAXYSYCVY.qLLw0g("rta_opt_out", false, true);
        dUI84(context);
    }

    public static void qLLw0g(Context context) {
        if (rjljd6i()) {
            zPJpxWz(context);
        }
    }

    public static boolean rjljd6i() {
        return !eLbhX59K;
    }

    public static void zDWsfFRp() {
        AlertDialog alertDialog = zDWsfFRp;
        if (alertDialog != null) {
            alertDialog.cancel();
            zDWsfFRp.dismiss();
            zDWsfFRp = null;
        }
    }

    public static void zPJpxWz(Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.rta_dialog_title);
        builder.setMessage(R.string.rta_dialog_message);
        builder.setPositiveButton(R.string.rta_dialog_ok, new MY3jR(context));
        builder.setNegativeButton(R.string.rta_dialog_cancel, new AAnYcst(context));
        builder.setOnCancelListener(new RFQ3AA8(context));
        AlertDialog alertDialogCreate = builder.create();
        zDWsfFRp = alertDialogCreate;
        alertDialogCreate.show();
    }

    public static void ivfTYNl(String str) {
    }
}
