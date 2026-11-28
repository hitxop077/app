package bcbyb2;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.DGVjZrdA;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZDPWXd implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ QFe8e njNibPNp;

    public ZDPWXd(QFe8e qFe8e) {
        this.njNibPNp = qFe8e;
    }

    public static /* synthetic */ void zDWsfFRp(ZDPWXd zDPWXd, boolean z10, Uri uri, String str, String str2) {
        Bundle bundleETQUrp;
        zDPWXd.njNibPNp.q1ORKN();
        try {
            UmEcNy umEcNyOZ7qYn = zDPWXd.njNibPNp.oZ7qYn();
            boolean z11 = DGVjZrdA.eszJ2B0a() && zDPWXd.njNibPNp.eLbhX59K().jAM6dcNA(Qq2TyU2J.hFmLjv);
            if (TextUtils.isEmpty(str2)) {
                bundleETQUrp = null;
            } else if (str2.contains(p497q7.SFMiYa.GCLID) || ((z11 && str2.contains("gbraid")) || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid") || str2.contains("sfmc_id"))) {
                bundleETQUrp = umEcNyOZ7qYn.eTQUrp(Uri.parse("https://google.com/search?" + str2), z11);
                if (bundleETQUrp != null) {
                    bundleETQUrp.putString("_cis", "referrer");
                }
            } else {
                umEcNyOZ7qYn.dUI84().jdF33N().eszJ2B0a("Activity created with data 'referrer' without required params");
                bundleETQUrp = null;
            }
            if (z10) {
                Bundle bundleETQUrp2 = zDPWXd.njNibPNp.oZ7qYn().eTQUrp(uri, DGVjZrdA.eszJ2B0a() && zDPWXd.njNibPNp.eLbhX59K().jAM6dcNA(Qq2TyU2J.hFmLjv));
                if (bundleETQUrp2 != null) {
                    bundleETQUrp2.putString("_cis", SDKConstants.PUSH_FROM_INTENT);
                    if (!bundleETQUrp2.containsKey(p497q7.SFMiYa.GCLID) && bundleETQUrp != null && bundleETQUrp.containsKey(p497q7.SFMiYa.GCLID)) {
                        bundleETQUrp2.putString("_cer", String.format("gclid=%s", bundleETQUrp.getString(p497q7.SFMiYa.GCLID)));
                    }
                    zDPWXd.njNibPNp.ixFdeR(str, "_cmp", bundleETQUrp2);
                    zDPWXd.njNibPNp.rJCQt16.aXYSYCVY(str, bundleETQUrp2);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            zDPWXd.njNibPNp.dUI84().jdF33N().aXYSYCVY("Activity created with referrer", str2);
            if (zDPWXd.njNibPNp.eLbhX59K().jAM6dcNA(Qq2TyU2J.rCZ0V)) {
                if (bundleETQUrp != null) {
                    zDPWXd.njNibPNp.ixFdeR(str, "_cmp", bundleETQUrp);
                    zDPWXd.njNibPNp.rJCQt16.aXYSYCVY(str, bundleETQUrp);
                } else {
                    zDPWXd.njNibPNp.dUI84().jdF33N().aXYSYCVY("Referrer does not contain valid parameters", str2);
                }
                zDPWXd.njNibPNp.supclA("auto", "_ldl", null, true);
                return;
            }
            if (!str2.contains(p497q7.SFMiYa.GCLID) || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                zDPWXd.njNibPNp.dUI84().jdF33N().eszJ2B0a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                zDPWXd.njNibPNp.supclA("auto", "_ldl", str2, true);
            }
        } catch (RuntimeException e10) {
            zDPWXd.njNibPNp.dUI84().gA0EO().aXYSYCVY("Throwable caught in handleReferrerForOnActivityCreated", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        ZDPWXd zDPWXd;
        try {
            try {
                this.njNibPNp.dUI84().ceTXybVl().eszJ2B0a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    this.njNibPNp.rJCQt16().jdF33N(activity, bundle);
                    return;
                }
                Uri data = intent.getData();
                if (data == null || !data.isHierarchical()) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        String string = extras.getString("com.android.vending.referral_url");
                        if (TextUtils.isEmpty(string)) {
                            data = null;
                        } else {
                            data = Uri.parse(string);
                        }
                    } else {
                        data = null;
                    }
                }
                Uri uri = data;
                if (uri == null || !uri.isHierarchical()) {
                    this.njNibPNp.rJCQt16().jdF33N(activity, bundle);
                    return;
                }
                this.njNibPNp.oZ7qYn();
                String str = UmEcNy.dhljW(intent) ? "gs" : "auto";
                String queryParameter = uri.getQueryParameter("referrer");
                zDPWXd = this;
                try {
                    this.njNibPNp.qLLw0g().nyeBEo(new QBYFX(zDPWXd, bundle == null, uri, str, queryParameter));
                    zDPWXd.njNibPNp.rJCQt16().jdF33N(activity, bundle);
                    return;
                } catch (RuntimeException e10) {
                    e = e10;
                }
            } catch (RuntimeException e11) {
                e = e11;
                zDPWXd = this;
            } catch (Throwable th2) {
                th = th2;
                this.njNibPNp.rJCQt16().jdF33N(activity, bundle);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            this.njNibPNp.rJCQt16().jdF33N(activity, bundle);
            throw th;
        }
        zDPWXd.njNibPNp.dUI84().gA0EO().aXYSYCVY("Throwable caught in onActivityCreated", e);
        zDPWXd.njNibPNp.rJCQt16().jdF33N(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.njNibPNp.rJCQt16().wtGiK9b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.njNibPNp.rJCQt16().aNB31q(activity);
        IeaDhWyT ieaDhWyTRtsRj = this.njNibPNp.rtsRj();
        ieaDhWyTRtsRj.qLLw0g().nyeBEo(new N92vio(ieaDhWyTRtsRj, ieaDhWyTRtsRj.zzb().eszJ2B0a()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        IeaDhWyT ieaDhWyTRtsRj = this.njNibPNp.rtsRj();
        ieaDhWyTRtsRj.qLLw0g().nyeBEo(new Si68Zh(ieaDhWyTRtsRj, ieaDhWyTRtsRj.zzb().eszJ2B0a()));
        this.njNibPNp.rJCQt16().sVizei(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.njNibPNp.rJCQt16().fIz14cTt(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
