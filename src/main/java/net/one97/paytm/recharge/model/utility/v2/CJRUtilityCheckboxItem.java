package net.one97.paytm.recharge.model.utility.v2;

import android.widget.CheckBox;
import android.widget.EditText;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.recharge.CJRDisplayValues;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityCheckboxItem {
    private CheckBox checkBox;
    private List<CJRDisplayValues> displayValues;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f4027id;
    private String inputMode;
    private boolean isChecked;
    private boolean isDisplayValuesExpanded;
    private boolean isPriceEditable;
    private Map<String, String> metaData;
    private String name;
    private String price;
    private EditText priceEditTextView;
    private boolean showDisplayValues;

    public CheckBox getCheckBox() {
        return this.checkBox;
    }

    public List<CJRDisplayValues> getDisplayValues() {
        return this.displayValues;
    }

    public long getId() {
        return this.f4027id;
    }

    public String getInputMode() {
        return this.inputMode;
    }

    public Map<String, String> getMetaData() {
        return this.metaData;
    }

    public String getName() {
        return this.name;
    }

    public String getPrice() {
        return this.price;
    }

    public EditText getPriceEditTextView() {
        return this.priceEditTextView;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public boolean isDisplayValuesExpanded() {
        return this.isDisplayValuesExpanded;
    }

    public boolean isPriceEditable() {
        return this.isPriceEditable;
    }

    public boolean isShowDisplayValues() {
        return this.showDisplayValues;
    }

    public void setCheckBox(CheckBox checkBox) {
        this.checkBox = checkBox;
    }

    public void setChecked(boolean z10) {
        this.isChecked = z10;
    }

    public void setDisplayValues(List<CJRDisplayValues> list) {
        this.displayValues = list;
    }

    public void setDisplayValuesExpanded(boolean z10) {
        this.isDisplayValuesExpanded = z10;
    }

    public void setId(long j10) {
        this.f4027id = j10;
    }

    public void setInputMode(String str) {
        this.inputMode = str;
    }

    public void setMetaData(Map<String, String> map) {
        this.metaData = map;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setPriceEditTextView(EditText editText) {
        this.priceEditTextView = editText;
    }

    public void setPriceEditable(boolean z10) {
        this.isPriceEditable = z10;
    }

    public void setShowDisplayValues(boolean z10) {
        this.showDisplayValues = z10;
    }
}
