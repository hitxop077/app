package p635up;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.VaiTyLF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR;
import net.one97.paytm.v2.features.cashbacklanding.ui.VI3TfJlk;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.TopOfferViewModel;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.v2.repo.LNd998w;
import net.one97.paytm.v2.repo.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public static final Unit eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Unit.INSTANCE;
    }

    public final VI3TfJlk aXYSYCVY() {
        return new VI3TfJlk(new MY3jR(new Function1() { // from class: up.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.eLbhX59K((View) obj);
            }
        }));
    }

    public final ScratchCardViewModel dUI84(VaiTyLF activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (ScratchCardViewModel) new KpPYc30(activity).eszJ2B0a(ScratchCardViewModel.class);
    }

    public final N1vNRFSd ivfTYNl(LNd998w remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new net.one97.paytm.v2.repo.XbU7b(remoteDataSource);
    }

    public final TopOfferViewModel oZ7qYn(VaiTyLF activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (TopOfferViewModel) new KpPYc30(activity).eszJ2B0a(TopOfferViewModel.class);
    }

    public final DealOfferViewModel osx7Pl0E(VaiTyLF activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (DealOfferViewModel) new KpPYc30(activity).eszJ2B0a(DealOfferViewModel.class);
    }

    public final CashbackOfferViewModel rjljd6i(VaiTyLF activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (CashbackOfferViewModel) new KpPYc30(activity).eszJ2B0a(CashbackOfferViewModel.class);
    }

    public final LNd998w zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LNd998w(context);
    }
}
