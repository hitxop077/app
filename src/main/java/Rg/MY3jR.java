package Rg;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Og.MY3jR aXYSYCVY(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new Og.AAnYcst(appContext);
    }

    public final Ug.MY3jR eLbhX59K(Og.MY3jR remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new net.one97.paytm.passbook.budget.data.repository.MY3jR(remoteDataSource);
    }

    public final net.one97.paytm.passbook.budget.domain.usecase.MY3jR eszJ2B0a() {
        return new net.one97.paytm.passbook.budget.domain.usecase.MY3jR();
    }

    public final net.one97.paytm.passbook.budget.domain.usecase.AAnYcst zDWsfFRp(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new net.one97.paytm.passbook.budget.domain.usecase.AAnYcst(appContext);
    }
}
