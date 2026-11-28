package p201gh;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.consolidatedtags.data.datasource.local.AAnYcst;
import net.one97.paytm.passbook.metadata.RFQ3AA8;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public final net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR aXYSYCVY(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new AAnYcst(appContext);
    }

    public final p110dh.MY3jR eLbhX59K(Context appContext, p140eh.MY3jR urlProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(urlProvider, "urlProvider");
        return new p110dh.AAnYcst(appContext, urlProvider);
    }

    public final p140eh.MY3jR eszJ2B0a(GTMLoader gtm, RFQ3AA8 metadata) {
        Intrinsics.checkNotNullParameter(gtm, "gtm");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new p140eh.MY3jR(gtm, metadata);
    }

    public final p232hh.MY3jR zDWsfFRp(p110dh.MY3jR remoteDataSource, net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR localDataSource, GTMLoader gtm) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(gtm, "gtm");
        return new net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR(remoteDataSource, localDataSource, gtm);
    }
}
