package T9;

import Z9.Ncz6mJ;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public static final RFQ3AA8 eLbhX59K = new RFQ3AA8();
    public static final Regex ivfTYNl = new Regex("classes(\\d*)\\.dex");
    public static volatile GU39Hcg zDWsfFRp;
    public final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new MY3jR(this));
    public final Context eszJ2B0a;

    public GU39Hcg(Context context) {
        this.eszJ2B0a = context;
    }

    public static final String aXYSYCVY(GU39Hcg gU39Hcg) {
        gU39Hcg.getClass();
        try {
            ApplicationInfo applicationInfo = gU39Hcg.eszJ2B0a.getPackageManager().getPackageInfo(gU39Hcg.eszJ2B0a.getPackageName(), 0).applicationInfo;
            Intrinsics.checkNotNull(applicationInfo);
            String str = applicationInfo.sourceDir;
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "MultiDexHasher", e10.toString(), null, 4, null);
            return "";
        }
    }

    public final synchronized String eLbhX59K() {
        String strRrOpSI;
        try {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            strRrOpSI = Ncz6mJ.rrOpSI(RFQ3AA8.ivfTYNl((LinkedHashMap) this.aXYSYCVY.getValue()));
            LogUtil.INSTANCE.getClass();
        } catch (Exception unused) {
            return "";
        }
        return strRrOpSI;
    }

    public final synchronized String eszJ2B0a() {
        String strAXYSYCVY;
        try {
            strAXYSYCVY = RFQ3AA8.aXYSYCVY((LinkedHashMap) this.aXYSYCVY.getValue());
            LogUtil.INSTANCE.getClass();
        } catch (Exception unused) {
            return "";
        }
        return strAXYSYCVY;
    }
}
