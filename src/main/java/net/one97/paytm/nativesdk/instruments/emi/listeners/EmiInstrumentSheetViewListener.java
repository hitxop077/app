package net.one97.paytm.nativesdk.instruments.emi.listeners;

import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/listeners/EmiInstrumentSheetViewListener;", "Lnet/one97/paytm/nativesdk/common/listeners/BaseViewActions;", "deselectView", "", "getContext", "Landroid/content/Context;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmiInstrumentSheetViewListener extends BaseViewActions {
    void deselectView();

    Context getContext();
}
