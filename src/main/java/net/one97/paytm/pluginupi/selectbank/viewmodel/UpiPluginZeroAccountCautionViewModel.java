package net.one97.paytm.pluginupi.selectbank.viewmodel;

import androidx.lifecycle.Q5YIo;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginZeroAccountCautionViewModel;", "Landroidx/lifecycle/Q5YIo;", "LAk/MY3jR;", "upiPluginSelectBankRepository", "<init>", "(LAk/MY3jR;)V", "", "hdY4U1I", "()V", "njNibPNp", "LAk/MY3jR;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginZeroAccountCautionViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Ak.MY3jR upiPluginSelectBankRepository;

    public UpiPluginZeroAccountCautionViewModel(Ak.MY3jR upiPluginSelectBankRepository) {
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        this.upiPluginSelectBankRepository = upiPluginSelectBankRepository;
        hdY4U1I();
    }

    public final void hdY4U1I() {
        int iOsx7Pl0E = this.upiPluginSelectBankRepository.osx7Pl0E();
        this.upiPluginSelectBankRepository.oZ7qYn(iOsx7Pl0E + 1, TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
    }
}
