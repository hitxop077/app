package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SelectedInstrument extends BaseDataModel {

    @SerializedName("baseViewModel")
    private BaseViewModel baseViewModel;

    @SerializedName("primaryName")
    private String primaryName;

    @SerializedName("secondaryName")
    private String secondaryName;

    public SelectedInstrument() {
    }

    public BaseViewModel getBaseViewModel() {
        return this.baseViewModel;
    }

    public String getPrimaryName() {
        return this.primaryName;
    }

    public String getSecondaryName() {
        return this.secondaryName;
    }

    public void setBaseViewModel(BaseViewModel baseViewModel) {
        this.baseViewModel = baseViewModel;
    }

    public void setPrimaryName(String str) {
        this.primaryName = str;
    }

    public void setSecondaryName(String str) {
        this.secondaryName = str;
    }

    public SelectedInstrument(String str, String str2, BaseViewModel baseViewModel) {
        this.primaryName = str;
        this.secondaryName = str2;
        this.baseViewModel = baseViewModel;
    }
}
