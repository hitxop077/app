package net.one97.paytm.nativesdk.instruments;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManager;", "", "resetInstruments", "", "instruments", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "Lkotlin/collections/ArrayList;", "registerCallback", "callback", "Lnet/one97/paytm/nativesdk/instruments/InstrumentCallback;", "getTotalInstrumentsSelected", "", "onCreate", "onStart", "onResume", "onPause", "onStop", "onDestroy", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InstrumentsSelectionManager {
    int getTotalInstrumentsSelected();

    void onCreate();

    void onDestroy();

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void registerCallback(InstrumentCallback callback);

    void resetInstruments(ArrayList<PaytmBaseView> instruments);
}
