package p773zh;

import android.content.Context;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS;
import net.one97.paytm.passbook.uthlisting.data.repo.HicDZW;
import net.one97.paytm.passbook.uthlisting.data.source.AAnYcst;
import net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;
import net.one97.paytm.passbook.uthlisting.domain.usercase.N1vNRFSd;
import net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel;
import p325ki.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w implements KpPYc30.RFQ3AA8 {
    public final Context aXYSYCVY;

    public LNd998w(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = context;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return new net.one97.paytm.passbook.uthlisting.data.source.LNd998w();
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(TransactionHistoryViewModel.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        MY3jR mY3jRELbhX59K = eLbhX59K(aXYSYCVY(), eszJ2B0a(this.aXYSYCVY));
        TransactionHistoryViewModel transactionHistoryViewModel = mY3jRELbhX59K != null ? new TransactionHistoryViewModel(mY3jRELbhX59K, new JQAVH(new Bv3FS()), mY3jRELbhX59K != null ? new N1vNRFSd(new HicDZW()) : null, kotlinx.coroutines.Q5YIo.eszJ2B0a(), this.aXYSYCVY) : null;
        Intrinsics.checkNotNull(transactionHistoryViewModel, "null cannot be cast to non-null type T of net.one97.paytm.passbook.receivemoney.utils.TransactionHistoryViewModelFactory.create");
        return transactionHistoryViewModel;
    }

    public final MY3jR eLbhX59K(RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        if (aAnYcst != null) {
            return new net.one97.paytm.passbook.uthlisting.data.repo.MY3jR(aAnYcst, rfq3aa8);
        }
        return null;
    }

    public final AAnYcst eszJ2B0a(Context context) {
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY;
        PassbookCacheDB.Companion companion = PassbookCacheDB.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(companion.eLbhX59K(applicationContext));
        if (aAnYcstEszJ2B0a != null) {
            return new AAnYcst(aAnYcstEszJ2B0a);
        }
        return null;
    }
}
