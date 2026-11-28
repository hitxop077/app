package net.one97.paytm.recharge.model.utility;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityProductV2 implements IJRDataModel {

    @SerializedName("attributes")
    private CJRUtilityAttributesV2 attributes;

    @SerializedName("conv_fee")
    private boolean convenienceFee;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName(SFMiYa.META_DATA_FEE_TYPE_KEY)
    private String feeTypeKey;

    @SerializedName("filter_name")
    private String filterName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private long f4025id;

    @SerializedName(SFMiYa.UTILITY_KEY_INPUT_FIELDS)
    private List<CJRUtilityInputFieldsV2> inputFields = new ArrayList();

    @SerializedName("pay_type_supported")
    private HashMap<String, Integer> payTypeSupported;

    public CJRUtilityAttributesV2 getAttributes() {
        return this.attributes;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getFeeTypeKey() {
        return this.feeTypeKey;
    }

    public String getFilterName() {
        return this.filterName;
    }

    public long getId() {
        return this.f4025id;
    }

    public List<CJRUtilityInputFieldsV2> getInputFields() {
        return this.inputFields;
    }

    public HashMap<String, Integer> getPayTypeSupported() {
        return this.payTypeSupported;
    }

    public boolean isConvenienceFee() {
        return this.convenienceFee;
    }

    public void setAttributes(CJRUtilityAttributesV2 cJRUtilityAttributesV2) {
        this.attributes = cJRUtilityAttributesV2;
    }

    public void setConvenienceFee(boolean z10) {
        this.convenienceFee = z10;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setFeeTypeKey(String str) {
        this.feeTypeKey = str;
    }

    public void setFilterName(String str) {
        this.filterName = str;
    }

    public void setId(long j10) {
        this.f4025id = j10;
    }

    public void setInputFields(List<CJRUtilityInputFieldsV2> list) {
        this.inputFields = list;
    }

    public void setPayTypeSupported(HashMap<String, Integer> map) {
        this.payTypeSupported = map;
    }
}
