package Vh;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final Wh.AAnYcst aXYSYCVY(Th.RFQ3AA8 transactionsRemoteDataSource) {
        Intrinsics.checkNotNullParameter(transactionsRemoteDataSource, "transactionsRemoteDataSource");
        return new net.one97.paytm.passbook.tagsummary.data.repository.AAnYcst(transactionsRemoteDataSource);
    }

    public final Th.RFQ3AA8 eLbhX59K(Context appContext, p140eh.MY3jR urlProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(urlProvider, "urlProvider");
        return new Th.LNd998w(appContext, urlProvider);
    }

    public final Th.MY3jR eszJ2B0a(Context appContext, p140eh.MY3jR urlProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(urlProvider, "urlProvider");
        return new Th.AAnYcst(appContext, urlProvider);
    }

    public final Wh.MY3jR zDWsfFRp(Th.MY3jR tagSummaryRemoteDataSource) {
        Intrinsics.checkNotNullParameter(tagSummaryRemoteDataSource, "tagSummaryRemoteDataSource");
        return new net.one97.paytm.passbook.tagsummary.data.repository.MY3jR(tagSummaryRemoteDataSource);
    }
}
