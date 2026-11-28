package net.one97.paytm.dynamic.module.h5sdk;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PaytmH5GtmDataLoader {
    private static PaytmH5GtmDataLoader instance = new PaytmH5GtmDataLoader();

    private PaytmH5GtmDataLoader() {
    }

    public static PaytmH5GtmDataLoader getInstance() {
        return instance;
    }

    public List<String> getAppManagerData(String str) {
        return GTMLoader.pGHyP().rjljd6i(str);
    }

    public Map<String, String> getAppsData() {
        Map<String, String> mapCn2fu = GTMLoader.pGHyP().cn2fu();
        if (mapCn2fu == null) {
            mapCn2fu = new HashMap<>();
        }
        Map mapQCP0O = GTMLoader.pGHyP().qCP0O();
        if (mapQCP0O != null) {
            mapCn2fu.putAll(mapQCP0O);
        }
        return mapCn2fu;
    }

    public List<String> getBlackListExtension(String str) {
        return GTMLoader.pGHyP().c1pvtY(str);
    }

    public List<String> getBlackListMimeTypes(String str) {
        return GTMLoader.pGHyP().eImdmIyv(str);
    }

    public String getCustomSchemeMappingData(String str) {
        return GTMLoader.pGHyP().mO2eijT(str);
    }

    public String getMaxContactBatchSize(String str) {
        return GTMLoader.pGHyP().mO2eijT(str);
    }

    public List<String> getWhiteListExtension(String str) {
        return GTMLoader.pGHyP().jcL6PiUV(str);
    }

    public List<String> getWhiteListRequestHeader(String str) {
        return GTMLoader.pGHyP().ahxwvx7(str);
    }

    public List<String> getWhitelistAid(String str) {
        return GTMLoader.pGHyP().mbqfW(str);
    }

    public List<String> getWhitelistedRedirectedUrl(String str) {
        return GTMLoader.pGHyP().mbqfW(str);
    }

    public boolean isDomainWhitelisted(String str) {
        if (!TextUtils.isEmpty(str)) {
            String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
            List listUTIfLNK0 = PhoenixDomainControlHelper.eszJ2B0a.uTIfLNK0();
            if (listUTIfLNK0 != null) {
                for (int i10 = 0; i10 < listUTIfLNK0.size(); i10++) {
                    if (!TextUtils.isEmpty((CharSequence) listUTIfLNK0.get(i10)) && string.contains((CharSequence) listUTIfLNK0.get(i10))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
