package net.one97.paytm.landingpage.activity;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.packageScanner.PackageScanManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class TPlO3 implements androidx.lifecycle.LksRT6 {
    public PackageScanManager fdmP9GD;
    public boolean gmzPK;
    public final Context njNibPNp;
    public final Lazy pz7TsV;
    public p383me.MY3jR vo5p9AUA;
    public final String vskcqLTQ;
    public com.google.android.gms.common.api.N1vNRFSd xINpNt2d;
    public AAnYcst zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends BroadcastReceiver {
        public AAnYcst() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (!Intrinsics.areEqual(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") || (extras = intent.getExtras()) == null) {
                return;
            }
            TPlO3 tPlO3 = TPlO3.this;
            extras.setClassLoader(TPlO3.class.getClassLoader());
            if (extras.getBoolean("noConnectivity", false)) {
                return;
            }
            if (tPlO3.gmzPK) {
                tPlO3.gmzPK = false;
            } else if (tPlO3.njNibPNp instanceof MY3jR) {
                ((MY3jR) tPlO3.njNibPNp).tLvuDX9();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void tLvuDX9();
    }

    public TPlO3(Context homeContext) {
        Intrinsics.checkNotNullParameter(homeContext, "homeContext");
        this.njNibPNp = homeContext;
        this.vskcqLTQ = "HomeLifecycleObserver";
        this.pz7TsV = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.landingpage.activity.B7egvu
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.rjljd6i(this.njNibPNp);
            }
        });
    }

    public static final g2e9ul.N1vNRFSd rjljd6i(final TPlO3 tPlO3) {
        return new g2e9ul.N1vNRFSd() { // from class: net.one97.paytm.landingpage.activity.Db8eU7XV
            @Override // g2e9ul.N1vNRFSd
            public final void onLocationChanged(Location location) {
                TPlO3.zPJpxWz(this.njNibPNp, location);
            }
        };
    }

    public static final void zPJpxWz(TPlO3 tPlO3, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) {
            return;
        }
        p497q7.Lx1jI.tsmgBj0M(tPlO3.njNibPNp.getApplicationContext(), location);
        location.getLatitude();
        location.getLongitude();
        p383me.MY3jR mY3jR = tPlO3.vo5p9AUA;
        if (mY3jR != null) {
            mY3jR.zPJpxWz();
        }
        p383me.MY3jR mY3jR2 = tPlO3.vo5p9AUA;
        if (mY3jR2 != null) {
            mY3jR2.qLLw0g();
        }
    }

    public final g2e9ul.N1vNRFSd dUI84() {
        return (g2e9ul.N1vNRFSd) this.pz7TsV.getValue();
    }

    public final void mTWLV() {
        PackageScanManager packageScanManager = this.fdmP9GD;
        if (packageScanManager != null) {
            PackageScanManager packageScanManager2 = null;
            if (packageScanManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("packageScanner");
                packageScanManager = null;
            }
            packageScanManager.eszJ2B0a();
            PackageScanManager packageScanManager3 = this.fdmP9GD;
            if (packageScanManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("packageScanner");
            } else {
                packageScanManager2 = packageScanManager3;
            }
            packageScanManager2.zDWsfFRp();
        }
    }

    public final void oZ7qYn() {
        try {
            com.google.android.gms.common.api.N1vNRFSd n1vNRFSdZDWsfFRp = new com.google.android.gms.common.api.N1vNRFSd.MY3jR(this.njNibPNp).eszJ2B0a(qvjzk.MY3jR.eszJ2B0a).zDWsfFRp();
            this.xINpNt2d = n1vNRFSdZDWsfFRp;
            if (n1vNRFSdZDWsfFRp != null) {
                n1vNRFSdZDWsfFRp.zDWsfFRp();
            }
            Ac.N1vNRFSd n1vNRFSd = Ac.N1vNRFSd.eszJ2B0a;
            Context context = this.njNibPNp;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            n1vNRFSd.aXYSYCVY((Activity) context);
        } catch (Exception e10) {
            e10.getMessage();
        } catch (OutOfMemoryError unused) {
        }
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        mTWLV();
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE)
    public final void onPause() {
        AAnYcst aAnYcst = this.zYD7SXW6;
        if (aAnYcst != null) {
            this.njNibPNp.unregisterReceiver(aAnYcst);
            this.zYD7SXW6 = null;
        }
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME)
    public final void onResume() {
        if (this.gmzPK) {
            return;
        }
        this.gmzPK = true;
        uTIfLNK0();
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_START)
    public final void onStart() {
        p383me.MY3jR mY3jRZDWsfFRp = p383me.MY3jR.zDWsfFRp();
        this.vo5p9AUA = mY3jRZDWsfFRp;
        if (mY3jRZDWsfFRp != null) {
            mY3jRZDWsfFRp.ivfTYNl();
        }
        p383me.MY3jR mY3jR = this.vo5p9AUA;
        if (mY3jR != null) {
            mY3jR.oZ7qYn(dUI84());
        }
        if (!p497q7.Lx1jI.uGNMI("com.paytm.pos", this.njNibPNp)) {
            oZ7qYn();
        }
        if (net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.ceTXybVl()) {
            return;
        }
        uYRSwDm();
    }

    public final void q1ORKN() {
        qLLw0g(this.njNibPNp);
    }

    public final void qLLw0g(Context context) {
        boolean zMTWLV = net.one97.paytm.utils.PGzD6265.mTWLV(context);
        if (!GTMLoader.pGHyP().mK94T("should_scan_for_fraud_apps", false) || zMTWLV) {
            return;
        }
        PackageScanManager packageScanManager = new PackageScanManager(context);
        this.fdmP9GD = packageScanManager;
        packageScanManager.eLbhX59K();
    }

    public final void uTIfLNK0() {
        this.zYD7SXW6 = new AAnYcst();
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 26) {
            this.njNibPNp.registerReceiver(this.zYD7SXW6, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
        } else {
            this.njNibPNp.registerReceiver(this.zYD7SXW6, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
        }
    }

    public final void uYRSwDm() {
        yxejkub(this.njNibPNp);
    }

    public final void yxejkub(Context context) {
        boolean zMTWLV = net.one97.paytm.utils.PGzD6265.mTWLV(context);
        if (!GTMLoader.pGHyP().mK94T("should_scan_for_fraud_apps", false) || zMTWLV) {
            return;
        }
        if (GTMLoader.pGHyP().mK94T("should_scan_for_fraud_apps", false)) {
            PackageScanManager packageScanManager = new PackageScanManager(context);
            this.fdmP9GD = packageScanManager;
            packageScanManager.eLbhX59K();
        }
        PackageScanManager packageScanManager2 = this.fdmP9GD;
        if (packageScanManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("packageScanner");
            packageScanManager2 = null;
        }
        packageScanManager2.aXYSYCVY(context, true);
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP)
    public final void onStop() {
    }
}
