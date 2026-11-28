package net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import p539rk.W7Cnq5;
import p776zk.AccountProviderDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u001d\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginNoBankAccountViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lrk/W7Cnq5$XbU7b;", "LAk/MY3jR;", "upiPluginSelectBankRepository", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "upiPluginCommonRepository", "Landroid/app/Application;", "context", "<init>", "(LAk/MY3jR;Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;Landroid/app/Application;)V", "", "q621agW", "()V", "Landroidx/lifecycle/ZKBAd;", "", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "wsnPLH", "()Landroidx/lifecycle/ZKBAd;", "onServiceDisconnected", "onServiceConnected", "providers", "mdZSo", "(Ljava/util/List;)V", "njNibPNp", "LAk/MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "gmzPK", "Landroid/app/Application;", "Landroidx/lifecycle/AfGFIA;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "favoriteBanksState", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginNoBankAccountViewModel extends Q5YIo implements W7Cnq5.XbU7b {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Application context;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Ak.MY3jR upiPluginSelectBankRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final N1vNRFSd upiPluginCommonRepository;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA favoriteBanksState;

    public UpiPluginNoBankAccountViewModel(Ak.MY3jR upiPluginSelectBankRepository, N1vNRFSd upiPluginCommonRepository, Application context) {
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.upiPluginSelectBankRepository = upiPluginSelectBankRepository;
        this.upiPluginCommonRepository = upiPluginCommonRepository;
        this.context = context;
        this.favoriteBanksState = new AfGFIA();
    }

    public final void mdZSo(List providers) {
        this.favoriteBanksState.setValue(providers);
    }

    public final void q621agW() {
        this.upiPluginSelectBankRepository.eLbhX59K(new MY3jR(), "", "");
    }

    public final ZKBAd wsnPLH() {
        return this.favoriteBanksState;
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceConnected() {
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceDisconnected() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.AAnYcst respDetails;
            List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list;
            if (!(sFMiYa instanceof AccountProviderDto) || (respDetails = ((AccountProviderDto) sFMiYa).getRespDetails()) == null || (list = respDetails.topProviders) == null) {
                return;
            }
            UpiPluginNoBankAccountViewModel upiPluginNoBankAccountViewModel = UpiPluginNoBankAccountViewModel.this;
            if (list.isEmpty()) {
                return;
            }
            upiPluginNoBankAccountViewModel.mdZSo(list);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }
}
