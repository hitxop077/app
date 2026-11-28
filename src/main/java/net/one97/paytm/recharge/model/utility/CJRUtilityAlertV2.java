package net.one97.paytm.recharge.model.utility;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityAlertV2 implements IJRDataModel {

    @SerializedName("checkbox_text")
    private String check_box_text;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("message")
    private String message;

    @SerializedName("cancelButton")
    private String negative_btn_txt;

    @SerializedName("okbutton")
    private String positive_btn_txt;

    @SerializedName("rich_message")
    private List<CJRRichMessage> rich_message;

    @SerializedName("title")
    private String title;

    public CJRUtilityAlertV2() {
    }

    public String getCheck_box_text() {
        return this.check_box_text;
    }

    public String getHeading() {
        return this.heading;
    }

    public String getMessage() {
        return this.message;
    }

    public String getNegative_btn_txt() {
        return this.negative_btn_txt;
    }

    public String getPositive_btn_txt() {
        return this.positive_btn_txt;
    }

    public List<CJRRichMessage> getRich_message() {
        return this.rich_message;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCheck_box_text(String str) {
        this.check_box_text = str;
    }

    public void setHeading(String str) {
        this.heading = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setNegative_btn_txt(String str) {
        this.negative_btn_txt = str;
    }

    public void setPositive_btn_txt(String str) {
        this.positive_btn_txt = str;
    }

    public CJRUtilityAlertV2(String str, String str2, String str3, String str4, String str5, String str6, List<CJRRichMessage> list) {
        this.title = str;
        this.heading = str2;
        this.message = str3;
        this.positive_btn_txt = str4;
        this.negative_btn_txt = str5;
        this.check_box_text = str6;
        this.rich_message = list;
    }
}
