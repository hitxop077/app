package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.recharge.model.utility.CJRRichMessage;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductAttributesAlertV2 extends CJRRechargeProductAttributesErrorV2 {

    @SerializedName("checkBoxText")
    private String checkBoxText;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("richMessage")
    private List<CJRRichMessage> richMessage;

    public String getCheckBoxText() {
        return this.checkBoxText;
    }

    public String getHeading() {
        return this.heading;
    }

    public List<CJRRichMessage> getRichMessage() {
        return this.richMessage;
    }

    public void setCheckBoxText(String str) {
        this.checkBoxText = str;
    }

    public void setHeading(String str) {
        this.heading = str;
    }

    public void setRichMessage(List<CJRRichMessage> list) {
        this.richMessage = list;
    }
}
