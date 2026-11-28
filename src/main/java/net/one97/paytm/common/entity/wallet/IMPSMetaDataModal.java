package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class IMPSMetaDataModal extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("fee_configuration")
    private List<FeeConfiguration> feeConfiguration = null;

    @SerializedName("imps_max_limit")
    private Double impsMaxLimit;

    @SerializedName("max_amount")
    private Double maxAmount;

    @SerializedName(SFMiYa.MIN_AMOUNT)
    private Double minAmount;

    /* JADX INFO: compiled from: Obfuscated */
    public class FeeConfiguration extends IJRPaytmDataModel implements IJRDataModel {

        @SerializedName("lower_limit")
        private Double lowerLimit;

        @SerializedName("type")
        private String type;

        @SerializedName("upper_limit")
        private Double upperLimit;

        @SerializedName("value")
        private Double value;

        public FeeConfiguration() {
        }

        public Double getLowerLimit() {
            return this.lowerLimit;
        }

        public String getType() {
            return this.type;
        }

        public Double getUpperLimit() {
            return this.upperLimit;
        }

        public Double getValue() {
            return this.value;
        }

        public void setLowerLimit(Double d10) {
            this.lowerLimit = d10;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setUpperLimit(Double d10) {
            this.upperLimit = d10;
        }

        public void setValue(Double d10) {
            this.value = d10;
        }
    }

    public List<FeeConfiguration> getFeeConfiguration() {
        return this.feeConfiguration;
    }

    public Double getImpsMaxLimit() {
        return this.impsMaxLimit;
    }

    public Double getMaxAmount() {
        return this.maxAmount;
    }

    public Double getMinAmount() {
        return this.minAmount;
    }

    public void setFeeConfiguration(List<FeeConfiguration> list) {
        this.feeConfiguration = list;
    }

    public void setImpsMaxLimit(Double d10) {
        this.impsMaxLimit = d10;
    }

    public void setMaxAmount(Double d10) {
        this.maxAmount = d10;
    }

    public void setMinAmount(Double d10) {
        this.minAmount = d10;
    }
}
