package net.one97.paytm.utils;

import Zm.CJRAppShortcut;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AppShortcuts {
    public static final List eszJ2B0a = vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{"scan_pay", "send_money", "customer_support", "cash_wallet"});

    public static Bitmap aXYSYCVY(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static void dUI84(String str) {
        String string;
        if (p497q7.LNd998w.iQPti(CJRJarvisApplication.getAppContext())) {
            string = CJRJarvisApplication.getAppContext().getString(R.string.login);
            if (string != null) {
                string = string.toLowerCase();
            }
        } else {
            string = CJRJarvisApplication.getAppContext().getString(R.string.logout_button);
            if (string != null) {
                string = string.toLowerCase();
            }
        }
        net.one97.paytm.gtm.LNd998w.tV9jQB5(CJRJarvisApplication.getAppContext(), "App_shortcuts", str, string, "", "longpress", "home_appshortcut");
    }

    public static ArrayList eLbhX59K() {
        try {
            ArrayList arrayList = (ArrayList) new Gson().fromJson(GTMLoader.pGHyP().i8UtiT(), new TypeToken<List<CJRAppShortcut>>() { // from class: net.one97.paytm.utils.AppShortcuts.1
            }.getType());
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = (ArrayList) new Gson().fromJson("[{\"activityKey\":\"scan_pay\",\"title\":\"Scan & Pay\",\"imageName\":\"ScanAndPay3D\",\"deeplinkUrl\":\"paytmmp://pay-scanqr?utm_source=scan_and_pay&utm_medium=long_press_app_shortcut\"},{\"activityKey\":\"send_money\",\"title\":\"Send Money\",\"imageName\":\"SendMoney3d\",\"deeplinkUrl\":\"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=appshortcuts&login_required=true\",\"subtitle\":\"Current Balance is Rs. %f\"},{\"activityKey\":\"customer_support\",\"title\":\"Talk To Customer Care\",\"imageName\":\"CustomerSupport3d\",\"deeplinkUrl\":\"paytmmp://contactus?source=appshortcut\"},{\"activityKey\":\"cash_wallet\",\"title\":\"Balance & History\",\"imageName\":\"Balance&History3d\",\"deeplinkUrl\":\"paytmmp://cash_wallet?featuretype=cash_ledger\",\"subtitle\":\"Current Balance is Rs. %f\"}]", new TypeToken<List<CJRAppShortcut>>() { // from class: net.one97.paytm.utils.AppShortcuts.2
                }.getType());
            }
            CJRAppShortcut cJRAppShortcutEszJ2B0a = GU39Hcg.aXYSYCVY().eszJ2B0a();
            if (cJRAppShortcutEszJ2B0a != null) {
                cJRAppShortcutEszJ2B0a.getTitle();
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    CJRAppShortcut cJRAppShortcut = (CJRAppShortcut) arrayList.get(i10);
                    if (cJRAppShortcut != null && cJRAppShortcut.getActivityKey() != null && cJRAppShortcut.getActivityKey().equals(cJRAppShortcutEszJ2B0a.getActivityKey())) {
                        arrayList.remove(i10);
                        arrayList.add(i10, cJRAppShortcutEszJ2B0a);
                        break;
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((CJRAppShortcut) it2.next()).getTitle();
            }
            return arrayList;
        } catch (Exception e10) {
            e10.getMessage();
            return (ArrayList) new Gson().fromJson("[{\"activityKey\":\"scan_pay\",\"title\":\"Scan & Pay\",\"imageName\":\"ScanAndPay3D\",\"deeplinkUrl\":\"paytmmp://pay-scanqr?utm_source=scan_and_pay&utm_medium=long_press_app_shortcut\"},{\"activityKey\":\"send_money\",\"title\":\"Send Money\",\"imageName\":\"SendMoney3d\",\"deeplinkUrl\":\"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=appshortcuts&login_required=true\",\"subtitle\":\"Current Balance is Rs. %f\"},{\"activityKey\":\"customer_support\",\"title\":\"Talk To Customer Care\",\"imageName\":\"CustomerSupport3d\",\"deeplinkUrl\":\"paytmmp://contactus?source=appshortcut\"},{\"activityKey\":\"cash_wallet\",\"title\":\"Balance & History\",\"imageName\":\"Balance&History3d\",\"deeplinkUrl\":\"paytmmp://cash_wallet?featuretype=cash_ledger\",\"subtitle\":\"Current Balance is Rs. %f\"}]", new TypeToken<List<CJRAppShortcut>>() { // from class: net.one97.paytm.utils.AppShortcuts.3
            }.getType());
        }
    }

    public static void eszJ2B0a(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 25) {
            try {
                jjawpar2.O5Z56VT6.eszJ2B0a(context.getSystemService(jjawpar2.NUIvmoc.eszJ2B0a())).setDynamicShortcuts(osx7Pl0E(context));
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static Icon ivfTYNl(Context context, CJRAppShortcut cJRAppShortcut) {
        Drawable drawableOsx7Pl0E;
        if (cJRAppShortcut != null && cJRAppShortcut.getImageName() != null) {
            String imageName = cJRAppShortcut.getImageName();
            imageName.getClass();
            switch (imageName) {
                case "Recharge&PayBill3d":
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_recharges_shortcut);
                    break;
                case "CustomerSupport3d":
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.pd_ic_customer_support);
                    break;
                case "SendMoney3d":
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_send_money_shortcut);
                    break;
                case "GoldCoin3d":
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.pd_ic_gold_coin);
                    break;
                case "Balance&History3d":
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_passbook_shortcut);
                    break;
                case "ScanAndPay3D":
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_scan_and_pay_shortcut_payments_4xn);
                    break;
                default:
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_customer_support_shortcut);
                    break;
            }
        } else {
            drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_customer_support_shortcut);
        }
        LayerDrawable layerDrawable = (LayerDrawable) fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_home_scan_and_pay_with_bg);
        Objects.requireNonNull(layerDrawable);
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.bg_shortcut);
        drawableFindDrawableByLayerId.setTint(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.white));
        layerDrawable.setDrawableByLayerId(R.id.bg_shortcut, drawableFindDrawableByLayerId);
        if (!cJRAppShortcut.getImageName().equals("GoldCoin3d")) {
            Objects.requireNonNull(drawableOsx7Pl0E);
            drawableOsx7Pl0E.setTint(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.black));
        }
        layerDrawable.setDrawableByLayerId(R.id.icon, drawableOsx7Pl0E);
        return Icon.createWithBitmap(aXYSYCVY(layerDrawable));
    }

    public static ArrayList osx7Pl0E(Context context) {
        ArrayList arrayList = new ArrayList();
        ArrayList<CJRAppShortcut> arrayListELbhX59K = eLbhX59K();
        if (Build.VERSION.SDK_INT >= 25 && arrayListELbhX59K != null) {
            for (CJRAppShortcut cJRAppShortcut : arrayListELbhX59K) {
                jjawpar2.GU39Hcg.eszJ2B0a();
                ShortcutInfo.Builder intent = jjawpar2.AAnYcst.eszJ2B0a(context, cJRAppShortcut.getActivityKey()).setIcon(ivfTYNl(context, cJRAppShortcut)).setIntent(zDWsfFRp(context, cJRAppShortcut));
                if (!TextUtils.isEmpty(cJRAppShortcut.getTitle())) {
                    intent.setShortLabel(cJRAppShortcut.getTitle());
                }
                arrayList.add(intent.build());
            }
        }
        return arrayList;
    }

    public static Intent zDWsfFRp(Context context, CJRAppShortcut cJRAppShortcut) {
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.setAction("android.intent.action.MAIN");
        intentELbhX59K.setData(Uri.EMPTY);
        intentELbhX59K.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        intentELbhX59K.putExtra("urlToCheck", cJRAppShortcut.getDeeplinkUrl());
        intentELbhX59K.putExtra("app_shortcut_title", cJRAppShortcut.getTitle());
        return intentELbhX59K;
    }
}
