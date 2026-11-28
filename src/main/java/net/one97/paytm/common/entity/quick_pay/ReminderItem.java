package net.one97.paytm.common.entity.quick_pay;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ReminderItem implements IJRDataModel {

    @SerializedName("display")
    public String display;

    @SerializedName("isSelected")
    public boolean isSelected;

    @SerializedName(TooltipItemAddressModel.TYPE_ITEM)
    public String item;

    public ReminderItem(String str, boolean z10) {
        this.item = str;
        this.display = str;
        this.isSelected = z10;
    }

    public String getDisplay() {
        return this.display;
    }

    public String getItem() {
        return this.item;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setDisplay(String str) {
        this.display = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public ReminderItem(String str, String str2, boolean z10) {
        this.item = str;
        this.display = str2;
        this.isSelected = z10;
    }
}
