package net.one97.paytm.app;

import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.internal.GeneratedComponent;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.uthdetails.GAJbYy;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.passbook.uthlisting.ui.view.RkdvoZ;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment;
import net.one97.paytm.passbook.v2.home.ui.KpPYc30;
import net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CJRJarvisApplication_HiltComponents$FragmentC implements FragmentComponent, DefaultViewModelFactories.FragmentEntryPoint, ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint, GeneratedComponent, net.one97.paytm.passbook.tags.v3.Lx1jI, GAJbYy, RkdvoZ, KpPYc30 {

    /* JADX INFO: compiled from: Obfuscated */
    public interface Builder extends FragmentComponentBuilder {
    }

    @Override // net.one97.paytm.passbook.v2.home.ui.KpPYc30
    public abstract /* synthetic */ void injectPassbookHomeFragmentV2(PassbookHomeFragmentV2 passbookHomeFragmentV2);

    @Override // net.one97.paytm.passbook.uthdetails.GAJbYy
    public abstract /* synthetic */ void injectTransactionDetailsV2Fragment(TransactionDetailsV2Fragment transactionDetailsV2Fragment);

    @Override // net.one97.paytm.passbook.tags.v3.Lx1jI
    public abstract /* synthetic */ void injectTxnTagBottomSheetV3(TxnTagBottomSheetV3 txnTagBottomSheetV3);

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.RkdvoZ
    public abstract /* synthetic */ void injectUTHBaseFragment(UTHBaseFragment uTHBaseFragment);
}
