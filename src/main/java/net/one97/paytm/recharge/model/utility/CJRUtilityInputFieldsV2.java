package net.one97.paytm.recharge.model.utility;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityInputFieldsV2 implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private String body;

    @SerializedName("config_key")
    private String configKey;

    @SerializedName(SFMiYa.DATE_FORMAT)
    private String date_format;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("hide")
    private String hideInputField;

    @SerializedName("isAlphanumeric")
    private boolean isAlphanumeric = true;

    @SerializedName("is_shown")
    private boolean isShown = false;

    @SerializedName("keyboard_type")
    private String keyboardType;

    @SerializedName("read_only")
    private int mReadOnly;

    @SerializedName("mandatory")
    private boolean mandatory;

    @SerializedName("match_with")
    private String matchWith;

    @SerializedName("max")
    private String max;

    @SerializedName(SFMiYa.MAX_DATE)
    private String maxDate;

    @SerializedName("message")
    private String message;

    @SerializedName("min")
    private String min;

    @SerializedName(SFMiYa.MIN_DATE)
    private String minDate;

    @SerializedName("optional")
    private boolean optional;

    @SerializedName("regex")
    private String regex;

    @SerializedName("right_button_label")
    private String right_button_label;

    @SerializedName("right_button_url")
    private String right_button_url;

    @SerializedName("sample_bill")
    private String sample_bill_url;

    @SerializedName("show_phonebook")
    private String showPhoneBook;

    @SerializedName("tab_info")
    private String tabInfo;

    @SerializedName("text_space_separation")
    private String textSpaceSeparation;

    @SerializedName("title")
    private String title;

    @SerializedName("type")
    private String type;

    @SerializedName("value")
    private String value;

    public boolean getAlphanumeric() {
        return this.isAlphanumeric;
    }

    public String getBody() {
        return this.body;
    }

    public String getConfigKey() {
        return this.configKey;
    }

    public String getDate_format() {
        return this.date_format;
    }

    public String getHeading() {
        return this.heading;
    }

    public String getKeyboardType() {
        return this.keyboardType;
    }

    public boolean getMandatory() {
        return this.mandatory;
    }

    public String getMatchWithKey() {
        return this.matchWith;
    }

    public String getMax() {
        return this.max;
    }

    public String getMaxDate() {
        return this.maxDate;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMin() {
        return this.min;
    }

    public String getMinDate() {
        return this.minDate;
    }

    public String getRegex() {
        return this.regex;
    }

    public String getRight_button_label() {
        return this.right_button_label;
    }

    public String getRight_button_url() {
        return this.right_button_url;
    }

    public String getSample_bill_url() {
        return this.sample_bill_url;
    }

    public String getShowPhoneBook() {
        return this.showPhoneBook;
    }

    public String getTabInfo() {
        return this.tabInfo;
    }

    public String getTextSpaceSeparation() {
        return this.textSpaceSeparation;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public List<String> getValuesList() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.value)) {
            return arrayList;
        }
        String[] strArrSplit = this.value.split(",");
        return strArrSplit.length > 0 ? Arrays.asList(strArrSplit) : arrayList;
    }

    public boolean isHideInputField() {
        return "TRUE".equalsIgnoreCase(this.hideInputField);
    }

    public boolean isOptional() {
        return this.optional;
    }

    public boolean isShown() {
        return this.isShown;
    }

    public boolean ismReadOnly() {
        return this.mReadOnly == 1;
    }

    public void setAlphanumeric(boolean z10) {
        this.isAlphanumeric = z10;
    }

    public void setBody(String str) {
        this.body = str;
    }

    public void setConfigKey(String str) {
        this.configKey = str;
    }

    public void setDate_format(String str) {
        this.date_format = str;
    }

    public void setHeading(String str) {
        this.heading = str;
    }

    public void setHideInputField(String str) {
        this.hideInputField = str;
    }

    public void setMandatory(boolean z10) {
        this.mandatory = z10;
    }

    public void setMaxDate(String str) {
        this.maxDate = str;
    }

    public void setMinDate(String str) {
        this.minDate = str;
    }

    public void setOptional(boolean z10) {
        this.optional = z10;
    }

    public void setRegex(String str) {
        this.regex = str;
    }

    public void setRight_button_label(String str) {
        this.right_button_label = str;
    }

    public void setRight_button_url(String str) {
        this.right_button_url = str;
    }

    public void setShowPhoneBook(String str) {
        this.showPhoneBook = str;
    }

    public void setShown(boolean z10) {
        this.isShown = z10;
    }

    public void setTabInfo(String str) {
        this.tabInfo = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
