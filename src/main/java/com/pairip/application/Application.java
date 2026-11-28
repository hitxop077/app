package com.pairip.application;

import android.content.Context;
import com.pairip.SignatureCheck;
import com.pairip.VMRunner;
import com.pairip.licensecheck.LicenseClient;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: loaded from: classes2.dex */
public class Application extends CJRJarvisApplication {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.one97.paytm.app.CJRJarvisApplication, androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        VMRunner.setContext(context);
        SignatureCheck.verifyIntegrity(context);
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}
