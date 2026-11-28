package T3;

import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import com.paytm.android.pd.db.DiscoveryDB;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Qq2TyU2J.AAnYcst {
        @Override // androidx.room.Qq2TyU2J.AAnYcst
        public void onOpen(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            try {
                W7Cnq5.eLbhX59K();
                subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + W7Cnq5.eLbhX59K());
            } catch (Exception e10) {
                e10.getMessage();
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public final Q3.MY3jR aXYSYCVY(DiscoveryDB db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        return db2.rJCQt16();
    }

    public final DiscoveryDB eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Qq2TyU2J.MY3jR mY3jREszJ2B0a = H8UuVVi.eszJ2B0a(applicationContext, DiscoveryDB.class, "discoveryDb.db");
        lf2n1xp.AAnYcst[] aAnYcstArrELbhX59K = P3.RFQ3AA8.eszJ2B0a.eLbhX59K();
        return (DiscoveryDB) mY3jREszJ2B0a.aXYSYCVY((lf2n1xp.AAnYcst[]) Arrays.copyOf(aAnYcstArrELbhX59K, aAnYcstArrELbhX59K.length)).ivfTYNl().eszJ2B0a(new MY3jR()).zDWsfFRp();
    }
}
