package Ui;

import com.aa.PerfiosSDKCallback;
import com.aa.perfiossdk.PerfiosSDK;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.deeplink.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements PerfiosSDKCallback, Serializable {
    public static final int $stable = 8;
    private final Lazy eventNameMap$delegate = LazyKt.lazy(new Function0() { // from class: Ui.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.eventNameMap_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap eventNameMap_delegate$lambda$0() {
        MapsKt.hashMapOf(TuplesKt.to("FLOW_COMPLETED", "AA_Journey_completed"));
        MapsKt.hashMapOf(TuplesKt.to("FLOW_CANCELLED", "AA_Journey_Cancelled"));
        MapsKt.hashMapOf(TuplesKt.to("__on_authentication", "AA_Journey_OTP_Authenticated"));
        MapsKt.hashMapOf(TuplesKt.to("__on_discovery", "AA_Journey_bank_discovery"));
        MapsKt.hashMapOf(TuplesKt.to("__on_consent", "AA_Journey_Consent_Action"));
        MapsKt.hashMapOf(TuplesKt.to("__on_linking", "AA_Joureny_Account_Linked"));
        return MapsKt.hashMapOf(TuplesKt.to("__on_complete", "AA_Journey_Data_Fetched"));
    }

    private final HashMap<String, String> getEventNameMap() {
        return (HashMap) this.eventNameMap$delegate.getValue();
    }

    @Override // com.aa.PerfiosSDKCallback
    public void onError(String str, String str2, String str3) {
        VaiTyLF.eszJ2B0a.rjljd6i(str, str2, str3);
    }

    @Override // com.aa.PerfiosSDKCallback
    public void onEvent(String str, PerfiosSDK.RequestType requestType, String str2) {
        Objects.toString(requestType);
        try {
            EventResData eventResData = (EventResData) new Gson().fromJson(str2, EventResData.class);
            VaiTyLF.eszJ2B0a.dUI84(str, getEventNameMap().get(eventResData.getType()), eventResData.getType(), eventResData.getCode(), eventResData.getTimestamp());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.aa.PerfiosSDKCallback
    public void onResponse(String str, PerfiosSDK.RequestType requestType, String str2) {
        Objects.toString(requestType);
        VaiTyLF.eszJ2B0a.zPJpxWz(str, requestType, str2);
    }
}
