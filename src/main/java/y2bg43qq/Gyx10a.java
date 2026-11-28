package y2bg43qq;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Gyx10a {
    public MY3jR dUI84;
    public List eLbhX59K;
    public final Uri eszJ2B0a;
    public rc50y.MY3jR ivfTYNl;
    public Uri oZ7qYn;
    public rc50y.AAnYcst osx7Pl0E;
    public List qLLw0g;
    public Bundle zDWsfFRp;
    public final vtiwnr1.N1vNRFSd.C2304N1vNRFSd aXYSYCVY = new vtiwnr1.N1vNRFSd.C2304N1vNRFSd();
    public int rjljd6i = 0;
    public U080F zPJpxWz = new U080F.AAnYcst();
    public int q1ORKN = 0;

    public Gyx10a(Uri uri) {
        this.eszJ2B0a = uri;
    }

    public vtiwnr1.N1vNRFSd aXYSYCVY() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public Gyx10a dUI84(vtiwnr1.AAnYcst aAnYcst) {
        this.aXYSYCVY.osx7Pl0E(aAnYcst);
        return this;
    }

    public Uri eLbhX59K() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    public VI3TfJlk eszJ2B0a(vtiwnr1.Lx1jI lx1jI) {
        List list;
        if (lx1jI == null) {
            throw new NullPointerException("CustomTabsSession is required for launching a TWA");
        }
        this.aXYSYCVY.rjljd6i(lx1jI);
        Intent intent = this.aXYSYCVY.eszJ2B0a().eszJ2B0a;
        intent.setData(this.eszJ2B0a);
        intent.putExtra("android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY", true);
        if (this.eLbhX59K != null) {
            intent.putExtra("android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS", new ArrayList(this.eLbhX59K));
        }
        Bundle bundle = this.zDWsfFRp;
        if (bundle != null) {
            intent.putExtra("androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS", bundle);
        }
        List list2 = Collections.EMPTY_LIST;
        rc50y.AAnYcst aAnYcst = this.osx7Pl0E;
        if (aAnYcst == null || this.ivfTYNl == null) {
            list = list2;
        } else {
            intent.putExtra("androidx.browser.trusted.extra.SHARE_TARGET", aAnYcst.eszJ2B0a());
            intent.putExtra("androidx.browser.trusted.extra.SHARE_DATA", this.ivfTYNl.eszJ2B0a());
            list = this.ivfTYNl.eLbhX59K;
            if (list == null) {
                list = list2;
            }
        }
        MY3jR mY3jR = this.dUI84;
        if (mY3jR != null) {
            intent.putExtra("androidx.browser.trusted.extra.FILE_HANDLING_DATA", mY3jR.aXYSYCVY());
            List list3 = this.dUI84.eszJ2B0a;
            if (list3 != null) {
                list2 = list3;
            }
        }
        intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", this.zPJpxWz.toBundle());
        if (this.qLLw0g != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.qLLw0g.iterator();
            while (it2.hasNext()) {
                arrayList.add(((U080F) it2.next()).toBundle());
            }
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_OVERRIDE", arrayList);
        }
        intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", this.q1ORKN);
        Uri uri = this.oZ7qYn;
        if (uri != null) {
            intent.putExtra("androidx.browser.trusted.extra.ORIGINAL_LAUNCH_URL", uri);
        }
        intent.putExtra("androidx.browser.trusted.extra.LAUNCH_HANDLER_CLIENT_MODE", this.rjljd6i);
        return new VI3TfJlk(intent, list, list2);
    }

    public Gyx10a ivfTYNl(int i10) {
        this.aXYSYCVY.eLbhX59K(i10);
        return this;
    }

    public Gyx10a oZ7qYn(U080F u080f) {
        this.zPJpxWz = u080f;
        return this;
    }

    public Gyx10a osx7Pl0E(int i10, vtiwnr1.AAnYcst aAnYcst) {
        this.aXYSYCVY.zDWsfFRp(i10, aAnYcst);
        return this;
    }

    public Gyx10a q1ORKN(Uri uri) {
        this.oZ7qYn = uri;
        return this;
    }

    public Gyx10a qLLw0g(int i10) {
        this.rjljd6i = i10;
        return this;
    }

    public Gyx10a rjljd6i(List list) {
        if (list == null) {
            this.qLLw0g = new ArrayList();
            return this;
        }
        this.qLLw0g = list;
        return this;
    }

    public Gyx10a uTIfLNK0(int i10) {
        this.q1ORKN = i10;
        return this;
    }

    public Gyx10a uYRSwDm(rc50y.AAnYcst aAnYcst, rc50y.MY3jR mY3jR) {
        this.osx7Pl0E = aAnYcst;
        this.ivfTYNl = mY3jR;
        return this;
    }

    public Gyx10a yxejkub(Bundle bundle) {
        this.zDWsfFRp = bundle;
        return this;
    }

    public Gyx10a zDWsfFRp(List list) {
        this.eLbhX59K = list;
        return this;
    }

    public Gyx10a zPJpxWz(MY3jR mY3jR) {
        this.dUI84 = mY3jR;
        return this;
    }
}
