package net.one97.storefront.view.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/view/viewmodel/SFSliderBaseViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/modal/sfcommon/View;", "headerLiveData", "Landroidx/lifecycle/AfGFIA;", "getHeaderLiveData", "()Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "", "crossButtonLiveData", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "getCrossButtonLiveData", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSliderBaseViewModel extends Q5YIo {
    public static final int $stable = 8;
    private final AfGFIA headerLiveData = new AfGFIA();
    private final SingleEventLiveData<Boolean> crossButtonLiveData = new SingleEventLiveData<>();

    public final SingleEventLiveData<Boolean> getCrossButtonLiveData() {
        return this.crossButtonLiveData;
    }

    public final AfGFIA getHeaderLiveData() {
        return this.headerLiveData;
    }
}
