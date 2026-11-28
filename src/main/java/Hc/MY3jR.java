package Hc;

import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR {
    public static MY3jR eszJ2B0a;

    public static MY3jR aXYSYCVY() {
        if (eszJ2B0a == null) {
            eszJ2B0a = new MY3jR();
        }
        return eszJ2B0a;
    }

    public final String eLbhX59K(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    public String eszJ2B0a() {
        return eLbhX59K("cstIssueListWebUrlV2", "https://webappsstatic.paytm.com/cst/v2/index.html");
    }

    public Boolean zDWsfFRp() {
        return Boolean.valueOf(GTMLoader.pGHyP().mK94T("isAFDebugLogEnabled", false));
    }
}
