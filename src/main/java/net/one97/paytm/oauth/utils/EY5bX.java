package net.one97.paytm.oauth.utils;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EY5bX {
    public static final EY5bX eszJ2B0a = new EY5bX();
    public static String aXYSYCVY = "";
    public static int eLbhX59K = Math.abs(UjGBKKw.ivfTYNl(null, 1, null).hashCode() % 100);
    public static final int zDWsfFRp = 8;

    public static final ArrayList eszJ2B0a(ArrayList labels) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(labels, "labels");
        if (!p261ig.LNd998w.bsO5Vo().ixFdeR() && !p261ig.LNd998w.bsO5Vo().jQ1un5PA() && p261ig.LNd998w.bsO5Vo().e0iijGfH() && p261ig.LNd998w.bsO5Vo().iQJlO() && OAuthUtils.gA0EO().booleanValue()) {
            return labels;
        }
        if (labels.size() > 4) {
            if (labels.size() > 5) {
                Object obj = labels.get(4);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (((CharSequence) obj).length() == 0) {
                    labels.set(4, labels.get(5));
                }
            }
            aXYSYCVY = (String) labels.get(4);
        } else {
            while (labels.size() < 5) {
                labels.add("");
            }
            aXYSYCVY = "";
        }
        if (p261ig.LNd998w.bsO5Vo().ixFdeR()) {
            if (aXYSYCVY.length() == 0) {
                str5 = "hide_skip_button";
            } else {
                str5 = aXYSYCVY + "/hide_skip_button";
            }
            aXYSYCVY = str5;
        }
        if (p261ig.LNd998w.bsO5Vo().jQ1un5PA()) {
            if (aXYSYCVY.length() == 0) {
                str4 = "change_permission_order";
            } else {
                str4 = aXYSYCVY + "/change_permission_order";
            }
            aXYSYCVY = str4;
        }
        if (!p261ig.LNd998w.bsO5Vo().e0iijGfH()) {
            if (aXYSYCVY.length() == 0) {
                str3 = "disable_manual_entry_otp";
            } else {
                str3 = aXYSYCVY + "/disable_manual_entry_otp";
            }
            aXYSYCVY = str3;
        }
        if (!p261ig.LNd998w.bsO5Vo().iQJlO()) {
            if (aXYSYCVY.length() == 0) {
                str2 = "disable_mobile_autofill_prompt";
            } else {
                str2 = aXYSYCVY + "/disable_mobile_autofill_prompt";
            }
            aXYSYCVY = str2;
        }
        if (!OAuthUtils.gA0EO().booleanValue()) {
            if (aXYSYCVY.length() == 0) {
                str = "phone_number_hint_api_enabled";
            } else {
                str = aXYSYCVY + "/phone_number_hint_api_enabled";
            }
            aXYSYCVY = str;
        }
        labels.set(4, aXYSYCVY);
        return labels;
    }
}
