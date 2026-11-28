package Y7;

import android.content.Context;
import com.google.gson.Gson;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.appmanager.model.KeyValueModel;
import com.paytmbank.commontools.appmanager.model.RawKeyManagerModel;
import com.paytmbank.commontools.utils.PBLogs;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZTkvew3 {
    public final Qq2TyU2J eszJ2B0a;

    public ZTkvew3(Qq2TyU2J localDataSource, UjGBKKw remoteDataSource) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.eszJ2B0a = localDataSource;
    }

    public static List aXYSYCVY(String str) {
        PBLogs.INSTANCE.d("AppManagerRepository", "convertRawToModel");
        try {
            return ((RawKeyManagerModel) new Gson().fromJson(str, RawKeyManagerModel.class)).getResponse().getList();
        } catch (Exception e10) {
            PBLogs.INSTANCE.d("AppManagerRepository", "convertRawToModel Exception: " + e10.getMessage());
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            QChIE25g.eszJ2B0a("Loading from local JSON failed", null, message, null, null, 58);
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040 A[Catch: Exception -> 0x0045, TRY_LEAVE, TryCatch #0 {Exception -> 0x0045, blocks: (B:12:0x0024, B:14:0x0028, B:16:0x002c, B:18:0x0032, B:21:0x003a, B:23:0x0040), top: B:30:0x0024 }] */
    public static List eszJ2B0a() {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        Context applicationContext2;
        List listEmptyList;
        BankAppManagerDataProvider bankAppManagerDataProvider2;
        Context applicationContext3;
        PBLogs.INSTANCE.d("AppManagerRepository", "loadFromLocalJson");
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null && (applicationContext = bankAppManagerDataProvider.getApplicationContext()) != null && (applicationContext2 = applicationContext.getApplicationContext()) != null && applicationContext2.getAssets() != null) {
            try {
                RNKsLmd rNKsLmd2 = RNKsLmd.aXYSYCVY;
                if (rNKsLmd2 == null || (bankAppManagerDataProvider2 = rNKsLmd2.eszJ2B0a) == null || (applicationContext3 = bankAppManagerDataProvider2.getApplicationContext()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    String strEszJ2B0a = AL02fFI.eszJ2B0a(applicationContext3);
                    if (strEszJ2B0a == null) {
                        strEszJ2B0a = "";
                    }
                    listEmptyList = aXYSYCVY(strEszJ2B0a);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
            } catch (Exception e10) {
                QChIE25g.eszJ2B0a("Exception found while loading from local json", null, "[error = " + e10.getMessage() + "]", null, null, 58);
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList != null) {
                return listEmptyList;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final String eLbhX59K(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Qq2TyU2J qq2TyU2J = this.eszJ2B0a;
        Intrinsics.checkNotNullParameter(key, "key");
        KeyValueModel keyValueModelEszJ2B0a = ((CuakH3s9) qq2TyU2J.eszJ2B0a.jAM6dcNA()).eszJ2B0a(key);
        String value = keyValueModelEszJ2B0a != null ? keyValueModelEszJ2B0a.getValue() : null;
        PBLogs.INSTANCE.d("AppManagerRepository", "findValueByKey key = " + key + "; value: " + value);
        return value;
    }
}
