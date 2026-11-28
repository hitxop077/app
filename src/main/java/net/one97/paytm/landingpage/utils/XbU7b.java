package net.one97.paytm.landingpage.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.common.entity.shopping.CJRCatalogItem;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b {
    public Context eszJ2B0a;

    public XbU7b(Context context) {
        this.eszJ2B0a = context;
    }

    public static int aXYSYCVY() {
        return 0;
    }

    public void eLbhX59K(Bundle bundle, Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, 233);
    }

    public void eszJ2B0a(Activity activity) {
        Uri data;
        String queryParameter;
        try {
            if (activity.getIntent() == null || (data = activity.getIntent().getData()) == null || (queryParameter = data.getQueryParameter(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)) == null || !queryParameter.equalsIgnoreCase("wallet")) {
                return;
            }
            p395mq.MY3jR.eLbhX59K().zDWsfFRp(activity, new String[0]);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void zDWsfFRp(CJRCatalog cJRCatalog) {
        ArrayList<CJRCatalogItem> allCatalogList = cJRCatalog.getAllCatalogList();
        if (allCatalogList == null || allCatalogList.size() <= 0) {
            return;
        }
        allCatalogList.trimToSize();
        Iterator<CJRCatalogItem> it2 = allCatalogList.iterator();
        while (it2.hasNext()) {
            ArrayList<CJRCatalogItem> subItems = it2.next().getSubItems();
            if (subItems != null && subItems.size() > 0) {
                subItems.trimToSize();
            }
        }
    }
}
