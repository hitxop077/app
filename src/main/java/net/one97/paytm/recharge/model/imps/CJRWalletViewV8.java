package net.one97.paytm.recharge.model.imps;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R,\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/recharge/model/imps/CJRWalletViewV8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "destination", "", "getDestination", "()Ljava/lang/String;", "setDestination", "(Ljava/lang/String;)V", "destinationText", "getDestinationText", "setDestinationText", "destinationSubText", "getDestinationSubText", "setDestinationSubText", "amount", "Ljava/util/HashMap;", "getAmount", "()Ljava/util/HashMap;", "maxRefundTime", "getMaxRefundTime", "custom_texts", "getCustom_texts", "setCustom_texts", "(Ljava/util/HashMap;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRWalletViewV8 extends IJRPaytmDataModel {

    @SerializedName("amount")
    private final HashMap<String, String> amount = new HashMap<>();

    @SerializedName("custom_texts")
    private HashMap<String, String> custom_texts;

    @SerializedName("destination")
    private String destination;

    @SerializedName("destinationSubText")
    private String destinationSubText;

    @SerializedName("destinationText")
    private String destinationText;

    @SerializedName("maxRefundTime")
    private final HashMap<String, String> maxRefundTime;

    public final HashMap<String, String> getAmount() {
        return this.amount;
    }

    public final HashMap<String, String> getCustom_texts() {
        return this.custom_texts;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final String getDestinationSubText() {
        return this.destinationSubText;
    }

    public final String getDestinationText() {
        return this.destinationText;
    }

    public final HashMap<String, String> getMaxRefundTime() {
        return this.maxRefundTime;
    }

    public final void setCustom_texts(HashMap<String, String> map) {
        this.custom_texts = map;
    }

    public final void setDestination(String str) {
        this.destination = str;
    }

    public final void setDestinationSubText(String str) {
        this.destinationSubText = str;
    }

    public final void setDestinationText(String str) {
        this.destinationText = str;
    }
}
