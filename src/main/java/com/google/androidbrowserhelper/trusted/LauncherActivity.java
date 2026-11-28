package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.core.view.ZIAa4n;
import com.google.androidbrowserhelper.trusted.LauncherActivity;
import cyb88c.LNd998w;
import fc6oya3h.RFQ3AA8;
import hirp4pk.NUIvmoc;
import hirp4pk.PGzD6265;
import hirp4pk.VI3TfJlk;
import hirp4pk.XbU7b;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import y2bg43qq.Gyx10a;
import y2bg43qq.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LauncherActivity extends Activity {
    public static boolean fdmP9GD;
    public static int vskcqLTQ;
    public LNd998w gmzPK;
    public XbU7b njNibPNp;
    public boolean vo5p9AUA;
    public long xINpNt2d;
    public MY3jR zYD7SXW6;

    public static /* synthetic */ void eszJ2B0a(LauncherActivity launcherActivity) {
        launcherActivity.vo5p9AUA = true;
        launcherActivity.finish();
    }

    public final void aXYSYCVY(Gyx10a gyx10a) {
        List<Uri> listSingletonList;
        if (getIntent().hasExtra("androidx.browser.trusted.extra.FILE_HANDLING_DATA")) {
            Bundle bundleExtra = getIntent().getBundleExtra("androidx.browser.trusted.extra.FILE_HANDLING_DATA");
            if (bundleExtra == null) {
                return;
            } else {
                listSingletonList = y2bg43qq.MY3jR.eszJ2B0a(bundleExtra).eszJ2B0a;
            }
        } else {
            listSingletonList = Collections.singletonList(getIntent().getData());
        }
        for (Uri uri : listSingletonList) {
            if (uri == null || !"content".equals(uri.getScheme())) {
                return;
            }
            if (checkCallingOrSelfUriPermission(uri, 3) != 0) {
                uri.toString();
                return;
            }
        }
        gyx10a.zPJpxWz(new y2bg43qq.MY3jR(listSingletonList));
    }

    public U080F dUI84() {
        return this.njNibPNp.uYRSwDm;
    }

    public final void eLbhX59K(Gyx10a gyx10a) {
        String str;
        rc50y.MY3jR mY3jRIvfTYNl = NUIvmoc.ivfTYNl(getIntent());
        if (mY3jRIvfTYNl == null || (str = this.njNibPNp.rJCQt16) == null) {
            return;
        }
        try {
            gyx10a.uYRSwDm(NUIvmoc.zDWsfFRp(str), mY3jRIvfTYNl);
        } catch (JSONException e10) {
            e10.toString();
        }
    }

    public final int ivfTYNl(int i10) {
        return RFQ3AA8.eLbhX59K(this, i10);
    }

    public boolean mTWLV() {
        return true;
    }

    public MY3jR.AAnYcst oZ7qYn() {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b.n84TFkA9 != null) {
            return MY3jR.mTWLV(xbU7b.bsO5Vo);
        }
        return "webview".equalsIgnoreCase(xbU7b.uTIfLNK0) ? MY3jR.q1ORKN : MY3jR.qLLw0g;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ZIAa4n.eszJ2B0a(getWindow());
        getWindow().addFlags(Integer.MIN_VALUE);
        this.xINpNt2d = SystemClock.uptimeMillis();
        int i10 = vskcqLTQ + 1;
        vskcqLTQ = i10;
        boolean z10 = i10 > 1;
        boolean z11 = getIntent().getData() != null;
        boolean zEszJ2B0a = NUIvmoc.eszJ2B0a(getIntent());
        if (z10 && !z11 && !zEszJ2B0a) {
            finish();
            return;
        }
        if (yxejkub()) {
            finish();
            return;
        }
        if (bundle != null && bundle.getBoolean("android.support.customtabs.trusted.BROWSER_WAS_LAUNCHED_KEY")) {
            finish();
            return;
        }
        this.njNibPNp = XbU7b.ivfTYNl(this);
        if (rJCQt16()) {
            XbU7b xbU7b = this.njNibPNp;
            int i11 = xbU7b.oZ7qYn;
            int iIvfTYNl = ivfTYNl(xbU7b.rjljd6i);
            ImageView.ScaleType scaleTypeQLLw0g = qLLw0g();
            Matrix matrixQ1ORKN = q1ORKN();
            XbU7b xbU7b2 = this.njNibPNp;
            this.gmzPK = new LNd998w(this, i11, iIvfTYNl, scaleTypeQLLw0g, matrixQ1ORKN, xbU7b2.qLLw0g, xbU7b2.zPJpxWz, xbU7b2.oyaOvpOs);
        }
        if (mTWLV()) {
            uYRSwDm();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        vskcqLTQ--;
        MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            mY3jR.yxejkub();
        }
        LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E();
        }
    }

    @Override // android.app.Activity
    public void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            lNd998w.oZ7qYn();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (this.vo5p9AUA) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("android.support.customtabs.trusted.BROWSER_WAS_LAUNCHED_KEY", this.vo5p9AUA);
    }

    public vtiwnr1.RFQ3AA8 osx7Pl0E() {
        return new hirp4pk.U080F();
    }

    public Matrix q1ORKN() {
        return null;
    }

    public ImageView.ScaleType qLLw0g() {
        return ImageView.ScaleType.CENTER;
    }

    public final boolean rJCQt16() {
        if (this.njNibPNp.oZ7qYn == 0) {
            return false;
        }
        return isTaskRoot();
    }

    public Uri rjljd6i() {
        Uri uri = Uri.parse(this.njNibPNp.eszJ2B0a);
        Uri uriUTIfLNK0 = uTIfLNK0(getIntent());
        if (uriUTIfLNK0 != null) {
            Map mapZPJpxWz = zPJpxWz();
            String scheme = uriUTIfLNK0.getScheme();
            if ("https".equals(scheme)) {
                uriUTIfLNK0.toString();
                return uriUTIfLNK0;
            }
            if ("content".equals(scheme)) {
                String str = this.njNibPNp.jAM6dcNA;
                return str == null ? uri : Uri.parse(str);
            }
            Uri uri2 = (Uri) mapZPJpxWz.get(scheme);
            if (uri2 != null) {
                Uri uri3 = Uri.parse(String.format(uri2.toString(), Uri.encode(uriUTIfLNK0.toString())));
                Objects.toString(uri3);
                return uri3;
            }
        }
        Objects.toString(uri);
        return uri;
    }

    public Uri uTIfLNK0(Intent intent) {
        return intent.getData();
    }

    public void uYRSwDm() {
        if (isFinishing()) {
            return;
        }
        vtiwnr1.AAnYcst aAnYcstEszJ2B0a = new vtiwnr1.AAnYcst.MY3jR().aXYSYCVY(ivfTYNl(this.njNibPNp.zDWsfFRp)).eLbhX59K(ivfTYNl(this.njNibPNp.osx7Pl0E)).zDWsfFRp(ivfTYNl(this.njNibPNp.aXYSYCVY)).eszJ2B0a();
        vtiwnr1.AAnYcst aAnYcstEszJ2B0a2 = new vtiwnr1.AAnYcst.MY3jR().zDWsfFRp(ivfTYNl(this.njNibPNp.eLbhX59K)).aXYSYCVY(ivfTYNl(this.njNibPNp.ivfTYNl)).eLbhX59K(ivfTYNl(this.njNibPNp.dUI84)).eszJ2B0a();
        Uri uriRjljd6i = rjljd6i();
        Gyx10a gyx10aQLLw0g = new Gyx10a(uriRjljd6i).dUI84(aAnYcstEszJ2B0a).ivfTYNl(0).osx7Pl0E(2, aAnYcstEszJ2B0a2).oZ7qYn(dUI84()).rjljd6i(this.njNibPNp.yxejkub).uTIfLNK0(this.njNibPNp.mTWLV).qLLw0g(this.njNibPNp.rtsRj);
        Uri uriUTIfLNK0 = uTIfLNK0(getIntent());
        if (!uriRjljd6i.equals(uriUTIfLNK0) && uriUTIfLNK0 != null) {
            gyx10aQLLw0g.q1ORKN(uriUTIfLNK0);
        }
        List list = this.njNibPNp.q1ORKN;
        if (list != null) {
            gyx10aQLLw0g.zDWsfFRp(list);
        }
        eLbhX59K(gyx10aQLLw0g);
        aXYSYCVY(gyx10aQLLw0g);
        MY3jR mY3jRZDWsfFRp = zDWsfFRp();
        this.zYD7SXW6 = mY3jRZDWsfFRp;
        mY3jRZDWsfFRp.bsO5Vo(this.xINpNt2d);
        this.zYD7SXW6.jAM6dcNA(gyx10aQLLw0g, osx7Pl0E(), this.gmzPK, new Runnable() { // from class: hirp4pk.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                LauncherActivity.eszJ2B0a(this.njNibPNp);
            }
        }, oZ7qYn());
        if (!fdmP9GD) {
            hirp4pk.RFQ3AA8.aXYSYCVY(this, this.zYD7SXW6.rJCQt16());
            fdmP9GD = true;
        }
        if (hirp4pk.AAnYcst.eszJ2B0a(getApplicationContext().getPackageManager())) {
            new PGzD6265(this).aXYSYCVY("org.chromium.arc.payment_app");
        } else {
            new PGzD6265(this).aXYSYCVY(this.zYD7SXW6.rJCQt16());
        }
        ManageDataLauncherActivity.aXYSYCVY(this, this.zYD7SXW6.rJCQt16());
    }

    public final boolean yxejkub() {
        boolean z10 = (getIntent().getFlags() & 268435456) != 0;
        boolean z11 = (getIntent().getFlags() & 524288) != 0;
        if (z10 && !z11) {
            return false;
        }
        Intent intent = new Intent(getIntent());
        intent.setFlags((268435456 | getIntent().getFlags()) & (-524289));
        startActivity(intent);
        return true;
    }

    public MY3jR zDWsfFRp() {
        return new MY3jR(this, this.njNibPNp.n84TFkA9, VI3TfJlk.eszJ2B0a(Integer.valueOf(getTaskId())), new hirp4pk.Gyx10a(this));
    }

    public Map zPJpxWz() {
        return Collections.EMPTY_MAP;
    }
}
