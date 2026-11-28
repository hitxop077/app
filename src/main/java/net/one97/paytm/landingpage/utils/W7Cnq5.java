package net.one97.paytm.landingpage.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import java.io.File;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class W7Cnq5 {
    public Context aXYSYCVY;
    public String eLbhX59K = fsCaRAQgJwKsm.hIVxV;
    public Activity eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CPitRVD.eszJ2B0a(W7Cnq5.this.aXYSYCVY.getApplicationContext()).wtGiK9b(p497q7.SFMiYa.SESSION_ID, p497q7.LNd998w.dUI84(W7Cnq5.this.aXYSYCVY, String.valueOf((int) System.currentTimeMillis())), false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                File file = new File(W7Cnq5.this.aXYSYCVY.getCacheDir().getAbsolutePath() + "/paytm");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, p497q7.SFMiYa.FILE_CATALOG_SLECTED_STATE);
                if (file2.exists()) {
                    file2.delete();
                }
            } catch (Exception e10) {
                String unused = W7Cnq5.this.eLbhX59K;
                e10.getMessage();
            }
        }
    }

    public final void dUI84() {
        Thread.currentThread().getName();
        zDWsfFRp();
    }

    public void eLbhX59K() {
        try {
            Activity activity = this.eszJ2B0a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(this.eszJ2B0a.getApplicationContext());
            if (aAnYcstEszJ2B0a.qLLw0g(p497q7.SFMiYa.PREF_KEY_USER_SKIPPED_VERIFICATION, false, false)) {
                p227hc.LNd998w.rJCQt16(this.eszJ2B0a, false, null, false);
            }
            aAnYcstEszJ2B0a.oZ7qYn(p497q7.SFMiYa.PREF_KEY_USER_SKIPPED_VERIFICATION, false);
        } catch (NullPointerException e10) {
            e10.getMessage();
        }
    }

    public void ivfTYNl() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new AAnYcst());
    }

    public final void oZ7qYn() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new MY3jR());
    }

    public CJRHomePageItem osx7Pl0E() {
        Intent intent = this.eszJ2B0a.getIntent();
        if (!intent.hasExtra("mobileNumber")) {
            return null;
        }
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setReferralNo(intent.getStringExtra("mobileNumber"));
        if (intent.hasExtra("amount")) {
            cJRHomePageItem.setReferralAmount(intent.getStringExtra("amount"));
        }
        if (intent.hasExtra(p497q7.SFMiYa.EXTRA_INTENT_RECHARGE_TYPE_REF)) {
            cJRHomePageItem.setReferralRechargeType(intent.getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_RECHARGE_TYPE_REF));
        }
        if (intent.hasExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE)) {
            cJRHomePageItem.setmReferralSource(intent.getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE));
        }
        return cJRHomePageItem;
    }

    public final void zDWsfFRp() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(this.aXYSYCVY.getApplicationContext());
        if (aAnYcstEszJ2B0a.qLLw0g(p497q7.SFMiYa.PREF_KEY_CLEAR_CACHE, true, false)) {
            aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.PREF_KEY_CLEAR_CACHE, false, false);
            try {
                oZ7qYn();
                Ac.AAnYcst.aXYSYCVY(this.aXYSYCVY);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public W7Cnq5(Activity activity) {
        this.eszJ2B0a = activity;
        this.aXYSYCVY = activity.getApplicationContext();
        dUI84();
    }
}
