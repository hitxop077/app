package p454op;

import Ec.MY3jR;
import Lc.RFQ3AA8;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import net.one97.paytm.scanner.activity.PaySendInfoActivity;
import net.one97.paytm.scanner.utils.AXWzg4r;
import net.one97.paytm.scannpay.R;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GU39Hcg {
    public static void aXYSYCVY(Context context, String str) {
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Copied Text", str));
        } catch (Exception e10) {
            e10.toString();
        }
    }

    public static Dialog dUI84(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.lyt_progress_bar);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            return dialog;
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.toString();
            return null;
        }
    }

    public static int eLbhX59K(float f10, Context context) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, Activity activity, View view) {
        rfq3aa8.dismiss();
        if (MY3jR.eszJ2B0a().isFromAppEvoke(activity)) {
            activity.finish();
        }
    }

    public static Bundle ivfTYNl(Intent intent) {
        Bundle bundle = new Bundle();
        if (intent.hasExtra("PHONE_NUMBER")) {
            bundle.putString("PHONE_NUMBER", intent.getStringExtra("PHONE_NUMBER"));
        }
        if (intent.hasExtra("NAME")) {
            bundle.putString("NAME", intent.getStringExtra("NAME"));
        }
        if (intent.hasExtra("UPI_ADDRESS")) {
            bundle.putString("UPI_ADDRESS", intent.getStringExtra("UPI_ADDRESS"));
        }
        if (intent.hasExtra("MODE")) {
            bundle.putString("MODE", intent.getStringExtra("MODE"));
        }
        if (intent.hasExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT)) {
            bundle.putString(Ac.RFQ3AA8.GTM_KEY_AMOUNT, intent.getStringExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT));
        }
        if (intent.hasExtra("BASE_UPI_RESPONSE")) {
            bundle.putSerializable("BASE_UPI_RESPONSE", intent.getSerializableExtra("BASE_UPI_RESPONSE"));
        }
        if (intent.hasExtra("SOURCE")) {
            bundle.putSerializable("SOURCE", intent.getStringExtra("SOURCE"));
        }
        if (intent.hasExtra("PAYER_ID")) {
            bundle.putSerializable("PAYER_ID", intent.getStringExtra("PAYER_ID"));
        }
        if (intent.hasExtra("PAYEE_ID")) {
            bundle.putSerializable("PAYEE_ID", intent.getStringExtra("PAYEE_ID"));
        }
        return bundle;
    }

    public static boolean oZ7qYn(Context context) {
        if (Build.VERSION.SDK_INT < 28) {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 0) != 0;
        }
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        return locationManager != null && locationManager.isLocationEnabled();
    }

    public static boolean osx7Pl0E(Context context) {
        if (context != null) {
            return AXWzg4r.aXYSYCVY(context.getApplicationContext()).qLLw0g("add_money_refund_setting", false, true);
        }
        return false;
    }

    public static void q1ORKN(Window window, int i10) {
        if (window != null) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i10);
        }
    }

    public static void qLLw0g(Context context, boolean z10) {
        if (context != null) {
            AXWzg4r.aXYSYCVY(context.getApplicationContext()).eImdmIyv("add_money_refund_setting", z10, true);
        }
    }

    public static void rjljd6i(String str, Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Intent intentAXYSYCVY = RFQ3AA8.aXYSYCVY(str);
        if (intentAXYSYCVY.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intentAXYSYCVY);
        }
    }

    public static void uTIfLNK0(final Activity activity, String str, String str2) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                final RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                rfq3aa8.kizXFy(str);
                rfq3aa8.oBgel(str2);
                rfq3aa8.ncaY0ovd(activity.getResources().getString(R.string.wallet_ok), new View.OnClickListener() { // from class: op.W7Cnq5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GU39Hcg.eszJ2B0a(rfq3aa8, activity, view);
                    }
                });
                rfq3aa8.setCancelable(true);
                if (activity.isFinishing() || !(activity instanceof FragmentActivity)) {
                    return;
                }
                rfq3aa8.show(((FragmentActivity) activity).getSupportFragmentManager(), "PaytmAlertDialog");
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            }
        }
    }

    public static void uYRSwDm(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        uTIfLNK0(activity, activity.getResources().getString(R.string.no_connection), activity.getResources().getString(R.string.no_internet));
    }

    public static Dialog zDWsfFRp(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.ajr_progress_bar);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            return dialog;
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.toString();
            return null;
        }
    }

    public static void zPJpxWz(Intent intent, Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (Lx1jI.ywA25jds(activity)) {
            MY3jR.eszJ2B0a().handleDeepLink(activity, MY3jR.eszJ2B0a().getPayDeeplink(intent.hasExtra("PHONE_NUMBER") ? intent.getStringExtra("PHONE_NUMBER") : "", "", SFMiYa.ORDER_SUMMARY_STATUS_NULL, "", intent.hasExtra("NAME") ? intent.getStringExtra("NAME") : "", intent.hasExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT) ? intent.getStringExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT) : "", "", true, true, null, intent.hasExtra("SOURCE") ? intent.getStringExtra("SOURCE") : "", false), ivfTYNl(intent));
            return;
        }
        Intent intent2 = new Intent(activity, (Class<?>) PaySendInfoActivity.class);
        intent2.putExtra("dest", SFMiYa.P2P_SCREEN);
        intent2.putExtra("UNI_P2P_BUNDLE", ivfTYNl(intent));
        activity.startActivity(intent2);
        activity.finish();
    }
}
