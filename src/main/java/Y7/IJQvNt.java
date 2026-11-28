package Y7;

import com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IJQvNt extends androidx.room.Qq2TyU2J.AAnYcst {
    @Override // androidx.room.Qq2TyU2J.AAnYcst
    public final void onOpen(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        try {
            subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + ((Number) BankAppManagerDatabase.eLbhX59K.getValue()).intValue());
        } catch (Exception e10) {
            PBLogs.INSTANCE.e("BankAppMangerRoomDB", "BankAppManagerDatabase :: error = " + e10.getMessage());
        }
    }
}
