package p233hi;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.caching.db.uthListing.AAnYcst;
import net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS;
import net.one97.paytm.passbook.uthlisting.data.source.LNd998w;
import net.one97.paytm.passbook.uthlisting.data.source.MY3jR;
import net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public final MY3jR aXYSYCVY(AAnYcst rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new net.one97.paytm.passbook.uthlisting.data.source.AAnYcst(rules);
    }

    public final p325ki.AAnYcst eLbhX59K(Bv3FS repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    public final p325ki.MY3jR eszJ2B0a(MY3jR localDataSource, RFQ3AA8 remoteDataSource) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new net.one97.paytm.passbook.uthlisting.data.repo.MY3jR(localDataSource, remoteDataSource);
    }

    public final RFQ3AA8 zDWsfFRp() {
        return new LNd998w();
    }
}
