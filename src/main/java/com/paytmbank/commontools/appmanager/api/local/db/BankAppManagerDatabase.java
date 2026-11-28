package com.paytmbank.commontools.appmanager.api.local.db;

import Y7.D4KLUvX;
import Y7.RNKsLmd;
import Y7.ZnYtB8l;
import androidx.room.Qq2TyU2J;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytmbank/commontools/appmanager/api/local/db/BankAppManagerDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "com/paytmbank/commontools/n", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankAppManagerDatabase extends Qq2TyU2J {
    public static volatile BankAppManagerDatabase aXYSYCVY;
    public static final D4KLUvX eszJ2B0a = new D4KLUvX();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: a8.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(BankAppManagerDatabase.rJCQt16());
        }
    });

    public static final int rJCQt16() {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null) {
            return 0;
        }
        return bankAppManagerDataProvider.getRoomDbBusyTimeout();
    }

    public abstract ZnYtB8l jAM6dcNA();
}
