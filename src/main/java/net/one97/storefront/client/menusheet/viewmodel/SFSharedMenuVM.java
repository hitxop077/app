package net.one97.storefront.client.menusheet.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/storefront/client/menusheet/viewmodel/SFSharedMenuVM;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "actionLiveData", "Landroidx/lifecycle/AfGFIA;", "getActionLiveData$storefront_release", "()Landroidx/lifecycle/AfGFIA;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSharedMenuVM extends Q5YIo {
    public static final int $stable = 8;
    private final AfGFIA actionLiveData = new SingleEventLiveData();

    /* JADX INFO: renamed from: getActionLiveData$storefront_release, reason: from getter */
    public final AfGFIA getActionLiveData() {
        return this.actionLiveData;
    }
}
