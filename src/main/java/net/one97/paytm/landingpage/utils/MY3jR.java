package net.one97.paytm.landingpage.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.utils.H8UuVVi;
import net.one97.paytm.utils.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(String str, IJRDataModel iJRDataModel, String str2, int i10, ArrayList arrayList, boolean z10, String str3, Context context) {
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("nolink")) {
            H8UuVVi.rtsRj(null, context, str, iJRDataModel, str2, i10, arrayList, z10, str3);
        }
    }

    public static void eLbhX59K(CJRHomePageItem cJRHomePageItem, Context context, String str) {
        if (cJRHomePageItem != null) {
            if ("external".equalsIgnoreCase(cJRHomePageItem.getUrlInfo())) {
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cJRHomePageItem.getURL())));
                    return;
                } catch (Exception e10) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e10.getMessage();
                        return;
                    }
                    return;
                }
            }
            try {
                if ("paytmmp://app-invite".equalsIgnoreCase(cJRHomePageItem.getURL())) {
                    eszJ2B0a(context);
                } else {
                    aXYSYCVY(cJRHomePageItem.getURLType(), cJRHomePageItem, "", 0, null, false, str, context);
                }
            } catch (Exception e11) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e11.getMessage();
                }
            }
        }
    }

    public static void eszJ2B0a(Context context) {
        try {
            String str = " " + GTMLoader.pGHyP().mO2eijT(ScanPayGtmKeys.KEY_APP_INVITE_LINK);
            if (TextUtils.isEmpty(str)) {
                str = " " + KPH7ZX6.aXYSYCVY();
            }
            String string = context.getString(R.string.invite_body, str);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", context.getString(R.string.invite_subject));
            intent.putExtra("android.intent.extra.TEXT", string);
            Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.invite_title));
            if (intentCreateChooser.resolveActivity(context.getPackageManager()) == null) {
                Toast.makeText(context, context.getString(R.string.no_app_found), 1).show();
            } else {
                net.one97.paytm.gtm.LNd998w.wsnPLH("/Invite", "profile", context);
                context.startActivity(intentCreateChooser);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }
}
