package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VX4rr;
import androidx.lifecycle.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CWlPQz9u implements androidx.lifecycle.SFMiYa, sw8h7mi.JQAVH, VaiTyLF {
    public final Runnable gmzPK;
    public final Fragment njNibPNp;
    public final PNhZ1c vo5p9AUA;
    public KpPYc30.RFQ3AA8 zYD7SXW6;
    public androidx.lifecycle.PGzD6265 xINpNt2d = null;
    public sw8h7mi.HicDZW fdmP9GD = null;

    public CWlPQz9u(Fragment fragment, PNhZ1c pNhZ1c, Runnable runnable) {
        this.njNibPNp = fragment;
        this.vo5p9AUA = pNhZ1c;
        this.gmzPK = runnable;
    }

    public void aXYSYCVY() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new androidx.lifecycle.PGzD6265(this);
            sw8h7mi.HicDZW hicDZWEszJ2B0a = sw8h7mi.HicDZW.eszJ2B0a(this);
            this.fdmP9GD = hicDZWEszJ2B0a;
            hicDZWEszJ2B0a.eLbhX59K();
            this.gmzPK.run();
        }
    }

    public boolean eLbhX59K() {
        return this.xINpNt2d != null;
    }

    public void eszJ2B0a(androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        this.xINpNt2d.rjljd6i(mY3jR);
    }

    @Override // androidx.lifecycle.SFMiYa
    public giothpj5.MY3jR getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.njNibPNp.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        giothpj5.LNd998w lNd998w = new giothpj5.LNd998w();
        if (application != null) {
            lNd998w.eLbhX59K(KpPYc30.MY3jR.APPLICATION_KEY, application);
        }
        lNd998w.eLbhX59K(androidx.lifecycle.ZTkvew3.eszJ2B0a, this.njNibPNp);
        lNd998w.eLbhX59K(androidx.lifecycle.ZTkvew3.aXYSYCVY, this);
        if (this.njNibPNp.getArguments() != null) {
            lNd998w.eLbhX59K(androidx.lifecycle.ZTkvew3.eLbhX59K, this.njNibPNp.getArguments());
        }
        return lNd998w;
    }

    @Override // androidx.lifecycle.SFMiYa
    public KpPYc30.RFQ3AA8 getDefaultViewModelProviderFactory() {
        Application application;
        KpPYc30.RFQ3AA8 defaultViewModelProviderFactory = this.njNibPNp.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.njNibPNp.mDefaultFactory)) {
            this.zYD7SXW6 = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.zYD7SXW6 == null) {
            Context applicationContext = this.njNibPNp.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.njNibPNp;
            this.zYD7SXW6 = new VX4rr(application, fragment, fragment.getArguments());
        }
        return this.zYD7SXW6;
    }

    @Override // androidx.lifecycle.RkdvoZ
    public androidx.lifecycle.VI3TfJlk getLifecycle() {
        aXYSYCVY();
        return this.xINpNt2d;
    }

    @Override // sw8h7mi.JQAVH
    public sw8h7mi.W7Cnq5 getSavedStateRegistry() {
        aXYSYCVY();
        return this.fdmP9GD.aXYSYCVY();
    }

    @Override // androidx.lifecycle.VaiTyLF
    public PNhZ1c getViewModelStore() {
        aXYSYCVY();
        return this.vo5p9AUA;
    }

    public void ivfTYNl(Bundle bundle) {
        this.fdmP9GD.ivfTYNl(bundle);
    }

    public void osx7Pl0E(androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        this.xINpNt2d.uYRSwDm(aAnYcst);
    }

    public void zDWsfFRp(Bundle bundle) {
        this.fdmP9GD.zDWsfFRp(bundle);
    }
}
