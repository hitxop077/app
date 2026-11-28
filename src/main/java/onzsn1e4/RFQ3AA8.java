package onzsn1e4;

import android.content.Context;
import androidx.window.layout.JQAVH;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements j55dy3h5.MY3jR {
    public static final void zDWsfFRp(wodoxfe.MY3jR mY3jR) {
        mY3jR.accept(new JQAVH(CollectionsKt.emptyList()));
    }

    @Override // j55dy3h5.MY3jR
    public void aXYSYCVY(wodoxfe.MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // j55dy3h5.MY3jR
    public void eszJ2B0a(Context context, Executor executor, final wodoxfe.MY3jR callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        executor.execute(new Runnable() { // from class: onzsn1e4.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.zDWsfFRp(callback);
            }
        });
    }
}
