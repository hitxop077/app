package com.paytmbank.commontools.bankcachemanager.data.local.db;

import Y7.CPitRVD;
import Y7.CpUzy;
import Y7.RNKsLmd;
import androidx.room.Qq2TyU2J;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytmbank/commontools/bankcachemanager/data/local/db/BankCacheManagerDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "com/paytmbank/commontools/y", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankCacheManagerDatabase extends Qq2TyU2J {
    public static volatile BankCacheManagerDatabase aXYSYCVY;
    public static final CpUzy eszJ2B0a = new CpUzy();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: b8.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(BankCacheManagerDatabase.jAM6dcNA());
        }
    });

    public static final int jAM6dcNA() {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null) {
            return 0;
        }
        return bankAppManagerDataProvider.getRoomDbBusyTimeout();
    }

    public abstract CPitRVD rJCQt16();
}
