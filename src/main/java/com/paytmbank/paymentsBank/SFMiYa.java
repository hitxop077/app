package com.paytmbank.paymentsBank;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final HashMap aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onResult(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(String str, AAnYcst aAnYcst);
    }

    public final void aXYSYCVY(String verticalName, MY3jR verticalDataProvider) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalDataProvider, "verticalDataProvider");
        aXYSYCVY.put(verticalName, verticalDataProvider);
    }

    public final Object eszJ2B0a(String verticalName, String key, AAnYcst callback) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MY3jR mY3jR = (MY3jR) aXYSYCVY.get(verticalName);
        if (mY3jR == null) {
            return null;
        }
        mY3jR.eszJ2B0a(key, callback);
        return Unit.INSTANCE;
    }
}
