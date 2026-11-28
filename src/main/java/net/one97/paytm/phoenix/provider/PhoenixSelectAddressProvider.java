package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0010JG\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider;", "", "Landroid/app/Activity;", "activity", "", "requestType", "Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;", "response", "requestBody", "LOi/AAnYcst;", "phoenixObservableHandler", "LNi/MY3jR;", "activityRequestResult", "", "getAddress", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;Ljava/lang/String;LOi/AAnYcst;LNi/MY3jR;)V", "PhoenixSelectAddressResponseListener", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixSelectAddressProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;", "", "onResponse", "", "data", "", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PhoenixSelectAddressResponseListener {
        void onError(String error);

        void onResponse(String data);
    }

    void getAddress(Activity activity, String requestType, PhoenixSelectAddressResponseListener response, String requestBody, Oi.AAnYcst phoenixObservableHandler, Ni.MY3jR activityRequestResult);
}
