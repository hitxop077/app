package net.one97.paytm.scanner.helper;

import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/scanner/helper/ScanRecentCallbacks;", "", "onClick", "", "model", "Lnet/one97/paytm/common/entity/IJRDataModel;", "position", "", "openToMobileSlider", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScanRecentCallbacks {
    void onClick(IJRDataModel model, int position);

    void openToMobileSlider();
}
