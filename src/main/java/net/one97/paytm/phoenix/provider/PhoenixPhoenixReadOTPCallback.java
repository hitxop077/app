package net.one97.paytm.phoenix.provider;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixPhoenixReadOTPCallback;", "", "LFi/AAnYcst;", AddMoneyConstants.THIRD_PARTY_ERROR, "", "customMessage", "Lorg/json/JSONObject;", "jsonObject", "", "doUnsubscribeBridge", "", "unRegisterBridge", "(LFi/AAnYcst;Ljava/lang/String;Lorg/json/JSONObject;Z)V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixPhoenixReadOTPCallback {
    void unRegisterBridge(Fi.AAnYcst error, String customMessage, JSONObject jsonObject, boolean doUnsubscribeBridge);
}
