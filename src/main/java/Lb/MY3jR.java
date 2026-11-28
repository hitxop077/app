package Lb;

import C6.AAnYcst;
import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.PeriodicSync;
import android.os.Bundle;
import java.util.List;
import net.one97.paytm.account.PaytmAccountService;
import net.one97.paytm.utils.CPitRVD;
import p524r4.SuggestionCacheConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static synchronized void aXYSYCVY(Context context) {
        boolean z10;
        PeriodicSync periodicSync;
        try {
            AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(context.getApplicationContext());
            boolean zQLLw0g = aAnYcstEszJ2B0a.qLLw0g("setup_complete", false, false);
            Account accountEszJ2B0a = PaytmAccountService.eszJ2B0a();
            if (((AccountManager) context.getSystemService("account")).addAccountExplicitly(accountEszJ2B0a, null, null)) {
                ContentResolver.setIsSyncable(accountEszJ2B0a, "com.android.contacts", 1);
                if (!ContentResolver.getSyncAutomatically(accountEszJ2B0a, "com.android.contacts")) {
                    ContentResolver.setSyncAutomatically(accountEszJ2B0a, "com.android.contacts", true);
                }
                ContentResolver.addPeriodicSync(accountEszJ2B0a, "com.android.contacts", new Bundle(), SuggestionCacheConfig.DEFAULT_TTL_SECONDS);
                z10 = true;
            } else {
                z10 = false;
            }
            List<PeriodicSync> periodicSyncs = ContentResolver.getPeriodicSyncs(accountEszJ2B0a, "com.android.contacts");
            if (periodicSyncs != null && periodicSyncs.size() > 0 && (periodicSync = periodicSyncs.get(0)) != null && periodicSync.period == 604800) {
                ContentResolver.addPeriodicSync(accountEszJ2B0a, "com.android.contacts", new Bundle(), SuggestionCacheConfig.DEFAULT_TTL_SECONDS);
            }
            if (z10 || !zQLLw0g) {
                eszJ2B0a();
                aAnYcstEszJ2B0a.eImdmIyv("setup_complete", true, false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void eszJ2B0a() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", true);
        bundle.putBoolean("expedited", true);
        ContentResolver.requestSync(PaytmAccountService.eszJ2B0a(), "com.android.contacts", bundle);
    }
}
