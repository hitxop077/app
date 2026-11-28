package com.paytmbank.walletnew.utilitycommon;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final String aXYSYCVY(String str) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().p4BApp()) {
            String clientForForP4bApp = companion.getAddMoneyListener().getClientForForP4bApp();
            if ((!TextUtils.isEmpty(clientForForP4bApp)) & (!TextUtils.isEmpty(str))) {
                if (str == null) {
                    return null;
                }
                return StringsKt.replace$default(str, "client=androidapp", "client=" + clientForForP4bApp, false, 4, (Object) null);
            }
        }
        return str;
    }

    public final String eszJ2B0a(String str) {
        String strReplace;
        try {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            if (!companion.getAddMoneyListener().p4BApp()) {
                return str;
            }
            String siteId = companion.getAddMoneyListener().getSiteId();
            String childSiteId = companion.getAddMoneyListener().getChildSiteId();
            Regex regex = new Regex("&site_id=.");
            Regex regex2 = new Regex("&child_site_id=.");
            if (TextUtils.isEmpty(siteId)) {
                strReplace = str;
            } else if (!regex.findAll(String.valueOf(str), 0).iterator().hasNext()) {
                strReplace = Uri.parse(str).buildUpon().appendQueryParameter("site_id", siteId).build().toString();
            } else if (str != null) {
                strReplace = regex.replace(str, "&site_id=" + siteId);
            } else {
                strReplace = null;
            }
            if (TextUtils.isEmpty(childSiteId)) {
                return strReplace;
            }
            if (!regex2.findAll(String.valueOf(str), 0).iterator().hasNext()) {
                return Uri.parse(strReplace).buildUpon().appendQueryParameter("child_site_id", childSiteId).build().toString();
            }
            if (strReplace == null) {
                return null;
            }
            return regex2.replace(strReplace, "&child_site_id=" + childSiteId);
        } catch (Exception e10) {
            e10.printStackTrace();
            return str;
        }
    }
}
