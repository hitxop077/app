package Y7;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.appmanager.model.AppManagerHawkEyeModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    public static void aXYSYCVY(HicDZW hicDZW, String errorMsg, int i10) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        String customMessage = (i10 & 1) != 0 ? "" : "DB_ERROR";
        hicDZW.getClass();
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter("", "customMessage1");
        Intrinsics.checkNotNullParameter("", "uri");
        Intrinsics.checkNotNullParameter("BANK_H5_CACHE_MANAGER", "flowName");
        Intrinsics.checkNotNullParameter("BANK_H5_CACHE_MANAGER", "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter("", "customMessage1");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter("", "uri");
        AppManagerHawkEyeModel appManagerHawkEyeModel = new AppManagerHawkEyeModel("BANK_H5_CACHE_MANAGER", "BANK_H5_CACHE_MANAGER", customMessage, "", errorMsg, "", null, 64, null);
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null) {
            return;
        }
        bankAppManagerDataProvider.logHawkEyeEvent(appManagerHawkEyeModel);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public final long eszJ2B0a(Context context) {
        String absolutePath;
        String strReplace$default;
        if (context != null) {
            try {
                File filesDir = context.getFilesDir();
                if (filesDir == null || (absolutePath = filesDir.getAbsolutePath()) == null) {
                    strReplace$default = null;
                } else {
                    strReplace$default = StringsKt.replace$default(absolutePath, "files", "databases", false, 4, (Object) null);
                }
            } catch (Exception unused) {
                aXYSYCVY(this, "Exception: DB size calculation", 8);
                return 0L;
            }
        } else {
            strReplace$default = null;
        }
        File file = new File(strReplace$default + "/bank_cache_manager_database");
        if (!file.exists()) {
            aXYSYCVY(this, "Error: DB file doesn't exist", 8);
            return 0L;
        }
        long length = file.length();
        long j10 = RedirectTrail.MAX_SERIALIZED_LEN;
        return (length / j10) / j10;
    }
}
