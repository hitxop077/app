package p504qf;

import Fe.AAnYcst;
import com.google.gson.Gson;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.model.EasSurfaceErrors;
import net.one97.paytm.moneytransfer.eas.model.ErrorOnEasGTM;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final boolean aXYSYCVY(ZTkvew3.AAnYcst flow, String errorCode, String errorOnEASConfig) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorOnEASConfig, "errorOnEASConfig");
        return flow == ZTkvew3.AAnYcst.ERROR_ON_EAS && eszJ2B0a(errorOnEASConfig, errorCode);
    }

    public final boolean eszJ2B0a(String str, String str2) {
        List<EasSurfaceErrors> easSurfaceErrors;
        if (str != null && str2 != null) {
            try {
                ErrorOnEasGTM errorOnEasGTM = (ErrorOnEasGTM) new Gson().fromJson(str, ErrorOnEasGTM.class);
                if (errorOnEasGTM != null && (easSurfaceErrors = errorOnEasGTM.getEasSurfaceErrors()) != null) {
                    List<EasSurfaceErrors> list = easSurfaceErrors;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((EasSurfaceErrors) it2.next()).getErrorCode(), str2)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (Exception e10) {
                AAnYcst.eszJ2B0a.eLbhX59K("ErrorOnEAS", "ErrorOnEAS JSON parse failed", e10, TuplesKt.to("flow", "error_on_eas"), TuplesKt.to("errorCode", str2), TuplesKt.to("configLength", Integer.valueOf(str.length())));
            }
        }
        return false;
    }
}
