package net.one97.paytm.common.entity.wallet.postcard.data;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ThemesMetaDataModelPassbook implements IJRDataModel {

    @SerializedName("additionalCharges")
    private String additionalCharges;

    @SerializedName("amount")
    private String amount;

    @SerializedName("category")
    private String category;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("hasMoreThemes")
    private String hasMoreThemes;

    @SerializedName(CJRConstants.TAB_PAID)
    private String paid;

    @SerializedName("subCategory")
    private String subCategory;

    @SerializedName("themeName")
    private String themeName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3929id = "";

    @SerializedName("metadata")
    private ThemesIconsDataModel metadata = new ThemesIconsDataModel();

    @SerializedName("isSelected")
    private boolean isSelected = false;

    public String getAdditionalCharges() {
        return this.additionalCharges;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDescription() {
        return this.description;
    }

    public String getHasMoreThemes() {
        return this.hasMoreThemes;
    }

    public String getId() {
        return this.f3929id;
    }

    public String getPaid() {
        return this.paid;
    }

    public String getSubCategory() {
        return this.subCategory;
    }

    public String getThemeName() {
        return this.themeName;
    }

    public ThemesIconsDataModel getThemes() {
        return this.metadata;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setAdditionalCharges(String str) {
        this.additionalCharges = str;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setHasMoreThemes(String str) {
        this.hasMoreThemes = str;
    }

    public void setId(String str) {
        this.f3929id = str;
    }

    public void setPaid(String str) {
        this.paid = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setSubCategory(String str) {
        this.subCategory = str;
    }

    public void setThemeName(String str) {
        this.themeName = str;
    }

    public void setThemes(ThemesIconsDataModel themesIconsDataModel) {
        this.metadata = themesIconsDataModel;
    }
}
