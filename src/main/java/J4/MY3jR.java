package J4;

import android.content.Context;
import com.paytm.baazoculus.camera.core.internal.LNd998w;
import fc6oya3h.RFQ3AA8;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final com.paytm.baazoculus.camera.useCase.captus.MY3jR eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context appContext = context.getApplicationContext();
        Executor executorRjljd6i = RFQ3AA8.rjljd6i(appContext);
        Intrinsics.checkNotNullExpressionValue(executorRjljd6i, "getMainExecutor(appContext)");
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        return new com.paytm.baazoculus.camera.useCase.captus.MY3jR(executorRjljd6i, new com.paytm.baazoculus.camera.core.internal.MY3jR(LNd998w.eszJ2B0a(appContext)));
    }
}
