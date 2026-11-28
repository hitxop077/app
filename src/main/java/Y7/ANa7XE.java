package Y7;

import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ANa7XE extends androidx.room.Qq2TyU2J.AAnYcst {
    @Override // androidx.room.Qq2TyU2J.AAnYcst
    public final void onOpen(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        try {
            subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + ((Number) BankCacheManagerDatabase.eLbhX59K.getValue()).intValue());
        } catch (Exception e10) {
            PBLogs.INSTANCE.e("BankAppMangerRoomDB", "BankCacheManagerDatabase :: error = " + e10.getMessage());
        }
    }
}
