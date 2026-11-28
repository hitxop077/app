package p752yp;

import Zp.RFQ3AA8;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.FtRxP0tp;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CategoryOfferListViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.VoucherViewModel;
import net.one97.paytm.v2.features.cashbackoffers.viewModel.OffersViewModel;
import p781zp.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RkdvoZ {
    public final int eszJ2B0a;

    public RkdvoZ(int i10) {
        this.eszJ2B0a = i10;
    }

    public final MY3jR eszJ2B0a(Fragment activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i10 = this.eszJ2B0a;
        RFQ3AA8.AAnYcst.MY3jR mY3jR = RFQ3AA8.AAnYcst.eszJ2B0a;
        if (i10 == mY3jR.osx7Pl0E() || i10 == mY3jR.oZ7qYn() || i10 == mY3jR.eszJ2B0a()) {
            return (MY3jR) FtRxP0tp.eszJ2B0a(activity).eszJ2B0a(DealOfferViewModel.class);
        }
        if (i10 == mY3jR.dUI84()) {
            return (MY3jR) FtRxP0tp.eszJ2B0a(activity).eszJ2B0a(CashbackOfferViewModel.class);
        }
        if (i10 == mY3jR.aXYSYCVY()) {
            return (MY3jR) FtRxP0tp.eszJ2B0a(activity).eszJ2B0a(CategoryOfferListViewModel.class);
        }
        if (i10 == mY3jR.eLbhX59K() || i10 == mY3jR.zDWsfFRp()) {
            return (MY3jR) FtRxP0tp.eszJ2B0a(activity).eszJ2B0a(VoucherViewModel.class);
        }
        return i10 == mY3jR.ivfTYNl() ? (MY3jR) FtRxP0tp.eszJ2B0a(activity).eszJ2B0a(OffersViewModel.class) : (MY3jR) FtRxP0tp.eszJ2B0a(activity).eszJ2B0a(DealOfferViewModel.class);
    }
}
