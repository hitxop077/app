package T3;

import android.app.Application;
import android.content.Context;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final SFInterface aXYSYCVY() {
        return SFInterface.INSTANCE;
    }

    public final Context eLbhX59K(Application application, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return communicator.zPJpxWz(applicationContext);
    }

    public final Gson eszJ2B0a() {
        return new Gson();
    }
}
