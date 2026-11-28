package Y7;

import android.content.Context;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class IvVqPzQ {
    public static W7Cnq5 eszJ2B0a() {
        RNKsLmd rNKsLmd;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        Context applicationContext2;
        if (W7Cnq5.aXYSYCVY == null) {
            synchronized (W7Cnq5.class) {
                try {
                    if (W7Cnq5.aXYSYCVY == null && (rNKsLmd = RNKsLmd.aXYSYCVY) != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null && (applicationContext = bankAppManagerDataProvider.getApplicationContext()) != null && (applicationContext2 = applicationContext.getApplicationContext()) != null) {
                        W7Cnq5.aXYSYCVY = new W7Cnq5(BankCacheManagerDatabase.eszJ2B0a.eszJ2B0a(applicationContext2));
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return W7Cnq5.aXYSYCVY;
    }
}
