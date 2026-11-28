package com.google.androidbrowserhelper.trusted;

import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.browser.trusted.TrustedWebActivityService;
import hirp4pk.Gyx10a;
import hirp4pk.JQAVH;
import hirp4pk.LNd998w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y2bg43qq.SFMiYa;
import y2bg43qq.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DelegationService extends TrustedWebActivityService {
    public Gyx10a xINpNt2d;
    public final List zYD7SXW6 = new ArrayList();

    public DelegationService() {
        qLLw0g(new JQAVH());
    }

    @Override // androidx.browser.trusted.TrustedWebActivityService
    public VVpVRy eLbhX59K() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new Gyx10a(this);
            PackageManager packageManager = getPackageManager();
            if (hirp4pk.AAnYcst.eszJ2B0a(packageManager)) {
                this.xINpNt2d.aXYSYCVY(y2bg43qq.JQAVH.eszJ2B0a("org.chromium.arc.payment_app", packageManager));
            }
        }
        return this.xINpNt2d;
    }

    @Override // androidx.browser.trusted.TrustedWebActivityService
    public Bundle osx7Pl0E(String str, Bundle bundle, SFMiYa sFMiYa) {
        Iterator it2 = this.zYD7SXW6.iterator();
        while (it2.hasNext()) {
            Bundle bundleEszJ2B0a = ((LNd998w) it2.next()).eszJ2B0a(this, str, bundle, sFMiYa);
            if (bundleEszJ2B0a.getBoolean("success")) {
                return bundleEszJ2B0a;
            }
        }
        return Bundle.EMPTY;
    }

    public void qLLw0g(LNd998w lNd998w) {
        this.zYD7SXW6.add(lNd998w);
    }
}
