package p752yp;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.cashbackoffers.repo.AAnYcst;
import net.one97.paytm.v2.features.cashbackoffers.repo.LNd998w;
import net.one97.paytm.v2.features.cashbackoffers.repo.Lx1jI;
import net.one97.paytm.v2.features.cashbackoffers.repo.MY3jR;
import net.one97.paytm.v2.repo.RFQ3AA8;
import net.one97.paytm.v2.repo.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public final int eszJ2B0a;

    public XbU7b(int i10) {
        this.eszJ2B0a = i10;
    }

    public final RFQ3AA8 aXYSYCVY(W7Cnq5 remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new RFQ3AA8(remoteDataSource);
    }

    public final net.one97.paytm.v2.features.cashbackoffers.repo.XbU7b eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new net.one97.paytm.v2.features.cashbackoffers.repo.XbU7b(new LNd998w(context));
    }

    public final W7Cnq5 eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = this.eszJ2B0a;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (i10 == mY3jR.osx7Pl0E()) {
            return new MY3jR(context);
        }
        if (i10 == mY3jR.oZ7qYn()) {
            return new net.one97.paytm.v2.features.cashbackoffers.repo.W7Cnq5(context);
        }
        if (i10 == mY3jR.eszJ2B0a()) {
            return new AAnYcst(context);
        }
        if (i10 == mY3jR.zDWsfFRp()) {
            return new net.one97.paytm.v2.features.merchantvoucher.RFQ3AA8(context);
        }
        return i10 == mY3jR.rjljd6i() ? new Lx1jI(context) : new net.one97.paytm.v2.repo.AAnYcst(context);
    }
}
