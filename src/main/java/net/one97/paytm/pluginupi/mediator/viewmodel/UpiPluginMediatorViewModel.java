package net.one97.paytm.pluginupi.mediator.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/pluginupi/mediator/viewmodel/UpiPluginMediatorViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "upiPluginRepository", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/HicDZW;Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "Landroidx/lifecycle/AfGFIA;", "", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "_state", "Landroidx/lifecycle/ZKBAd;", "zYD7SXW6", "Landroidx/lifecycle/ZKBAd;", "getState", "()Landroidx/lifecycle/ZKBAd;", "state", "", "xINpNt2d", "Ljava/lang/String;", RkpDetection.RKP_TAG, "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginMediatorViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA _state;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final N1vNRFSd upiPluginRepository;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ZKBAd state;

    public UpiPluginMediatorViewModel(HicDZW upiProfileRepository, N1vNRFSd upiPluginRepository) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(upiPluginRepository, "upiPluginRepository");
        this.upiProfileRepository = upiProfileRepository;
        this.upiPluginRepository = upiPluginRepository;
        AfGFIA afGFIA = new AfGFIA();
        this._state = afGFIA;
        this.state = afGFIA;
        this.TAG = "UpiPluginTAG";
    }
}
