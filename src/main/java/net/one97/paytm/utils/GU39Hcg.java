package net.one97.paytm.utils;

import Zm.CJRAppShortcut;
import com.paytm.sprint.sdk.SprintConfig;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GU39Hcg {
    public static GU39Hcg eLbhX59K;
    public CJRAppShortcut eszJ2B0a = null;
    public long aXYSYCVY = 0;

    public static synchronized GU39Hcg aXYSYCVY() {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new GU39Hcg();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    public void eLbhX59K(CJRAppShortcut cJRAppShortcut) {
        try {
            this.eszJ2B0a = cJRAppShortcut;
            this.aXYSYCVY = System.currentTimeMillis();
            AppShortcuts.eszJ2B0a(CJRJarvisApplication.getAppContext());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public CJRAppShortcut eszJ2B0a() {
        if (System.currentTimeMillis() - this.aXYSYCVY > SprintConfig.DEFAULT_CACHE_TIMEOUT) {
            this.eszJ2B0a = null;
        }
        return this.eszJ2B0a;
    }
}
