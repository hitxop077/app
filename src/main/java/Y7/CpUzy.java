package Y7;

import android.content.Context;
import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CpUzy {
    public final BankCacheManagerDatabase eszJ2B0a(Context context) {
        BankCacheManagerDatabase bankCacheManagerDatabase;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this) {
            bankCacheManagerDatabase = BankCacheManagerDatabase.aXYSYCVY;
            if (bankCacheManagerDatabase == null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                bankCacheManagerDatabase = (BankCacheManagerDatabase) androidx.room.H8UuVVi.eszJ2B0a(applicationContext, BankCacheManagerDatabase.class, "bank_cache_manager_database").eLbhX59K().eszJ2B0a(new ANa7XE()).zDWsfFRp();
                CpUzy cpUzy = BankCacheManagerDatabase.eszJ2B0a;
                BankCacheManagerDatabase.aXYSYCVY = bankCacheManagerDatabase;
            }
        }
        return bankCacheManagerDatabase;
    }
}
