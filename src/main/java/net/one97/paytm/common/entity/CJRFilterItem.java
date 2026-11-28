package net.one97.paytm.common.entity;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFilterItem extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("isFilterChart")
    private boolean isFilterChart;

    @SerializedName("isToggleChecked")
    private boolean isToggleChecked;

    @SerializedName("display_value")
    private String mDisplayValue;

    @SerializedName("mFilterChartlabel")
    private String mFilterChartlabel;

    @SerializedName("filter_param")
    private String mFilterParam;

    @SerializedName("mFilterUrl")
    private String mFilterUrl;

    @SerializedName(SDKConstants.SELECTED)
    private String mSelected;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("type")
    private String mType;

    @SerializedName("mSelectedValues")
    private ArrayList<String> mSelectedValues = new ArrayList<>();

    @SerializedName("mSelectedCounts")
    private ArrayList<String> mSelectedCounts = new ArrayList<>();

    @SerializedName("values")
    private ArrayList<CJRFilterValue> mFilterValues = new ArrayList<>();

    @SerializedName(RFQ3AA8.GTM_KEY_PDP_OFFER_APPLIED)
    private ArrayList<CJRFilterValue> mFilterApplied = new ArrayList<>();

    @SerializedName("applied_range")
    private CJRFilterValue mFilterAppliedRange = new CJRFilterValue();

    @SerializedName("mValuesMap")
    private HashMap<CJRFilterValue, Boolean> mValuesMap = new HashMap<>();

    public void createValueMap() {
        ArrayList<CJRFilterValue> arrayList = this.mFilterValues;
        if (arrayList != null) {
            Iterator<CJRFilterValue> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.mValuesMap.put(it2.next(), Boolean.FALSE);
            }
        }
    }

    public boolean equals(Object obj) {
        try {
            return this.mTitle.equalsIgnoreCase(((CJRFilterItem) obj).mTitle) && this.mType.equalsIgnoreCase(((CJRFilterItem) obj).mType);
        } catch (Exception unused) {
        }
    }

    public String getDisplayValue() {
        String str = this.mDisplayValue;
        return str == null ? "" : str;
    }

    public ArrayList<CJRFilterValue> getFilterApplied() {
        return this.mFilterApplied;
    }

    public CJRFilterValue getFilterAppliedRange() {
        return this.mFilterAppliedRange;
    }

    public String getFilterParam() {
        return this.mFilterParam;
    }

    public String getFilterUrl() {
        return this.mFilterUrl;
    }

    public CJRFilterValue getFilterValueForID(int i10) {
        ArrayList<CJRFilterValue> arrayList = this.mFilterValues;
        if (arrayList != null) {
            return arrayList.get(i10);
        }
        return null;
    }

    public CJRFilterValue getFilterValueForName(String str) {
        ArrayList<CJRFilterValue> arrayList = this.mFilterValues;
        if (arrayList == null) {
            return null;
        }
        for (CJRFilterValue cJRFilterValue : arrayList) {
            if (cJRFilterValue.getName() != null && cJRFilterValue.getName().equals(str)) {
                return cJRFilterValue;
            }
        }
        return null;
    }

    public ArrayList<CJRFilterValue> getFilterValues() {
        return this.mFilterValues;
    }

    public ArrayList<String> getKeyForCount(boolean z10) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (CJRFilterValue cJRFilterValue : this.mValuesMap.keySet()) {
            if (this.mValuesMap.get(cJRFilterValue).booleanValue()) {
                arrayList.add(cJRFilterValue.getCount());
            }
        }
        return arrayList;
    }

    public ArrayList<String> getKeyForValue(boolean z10) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (CJRFilterValue cJRFilterValue : this.mValuesMap.keySet()) {
            if (this.mValuesMap.get(cJRFilterValue).booleanValue()) {
                arrayList.add(cJRFilterValue.getName());
            }
        }
        return arrayList;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getSelected() {
        return this.mSelected;
    }

    public ArrayList<String> getSelectedCounts() {
        return this.mSelectedCounts;
    }

    public ArrayList<String> getSelectedValues() {
        return this.mSelectedValues;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getType() {
        return this.mType;
    }

    public HashMap<CJRFilterValue, Boolean> getValuesMap() {
        return this.mValuesMap;
    }

    public String getmFilterChartlabel() {
        return this.mFilterChartlabel;
    }

    public boolean isFilterChart() {
        return this.isFilterChart;
    }

    public boolean isToggleChecked() {
        return this.isToggleChecked;
    }

    public void setCounts(ArrayList<String> arrayList) {
        this.mSelectedCounts = arrayList;
    }

    public void setDisplayValue(String str) {
        this.mDisplayValue = str;
    }

    public void setFilterApplied(ArrayList<CJRFilterValue> arrayList) {
        this.mFilterApplied = arrayList;
    }

    public void setFilterAppliedRange(CJRFilterValue cJRFilterValue) {
        this.mFilterAppliedRange = cJRFilterValue;
    }

    public void setFilterChart(boolean z10) {
        this.isFilterChart = z10;
    }

    public void setFilterParam(String str) {
        this.mFilterParam = str;
    }

    public void setFilterValues(ArrayList<CJRFilterValue> arrayList) {
        this.mFilterValues = arrayList;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setToggleChecked(boolean z10) {
        this.isToggleChecked = z10;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setValues(ArrayList<String> arrayList) {
        this.mSelectedValues = arrayList;
    }

    public void setValuesMap(HashMap<CJRFilterValue, Boolean> map) {
        this.mValuesMap = map;
    }

    public void setmFilterChartlabel(String str) {
        this.mFilterChartlabel = str;
    }

    public void setmFilterUrl(String str) {
        this.mFilterUrl = str;
    }

    public void updateValuesMap(CJRFilterValue cJRFilterValue, boolean z10) {
        this.mValuesMap.put(cJRFilterValue, Boolean.valueOf(z10));
    }
}
