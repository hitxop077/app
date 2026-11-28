package net.one97.paytm.recharge.model.metro;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRMetroQRFrequentOrder extends CJRFrequentOrder {

    @SerializedName("destination")
    private CJRMetroStationModel destination;

    @SerializedName("code")
    private int journeyTypeCode;

    @SerializedName(SFMiYa.KEY_PREPROCESS_PASSENGERS)
    private int passengers;

    @SerializedName("product_label")
    private String productLabel;

    @SerializedName("product_sub_type")
    private String productSubType;

    @SerializedName("product_type")
    private String productType;

    @SerializedName("source")
    private CJRMetroStationModel source;

    public String getCreatedDescription() {
        return this.mCreatedAt;
    }

    public CJRMetroStationModel getDestination() {
        return this.destination;
    }

    public String getJourneyStation() {
        CJRMetroStationModel cJRMetroStationModel;
        CJRMetroStationModel cJRMetroStationModel2 = this.source;
        if (cJRMetroStationModel2 == null || TextUtils.isEmpty(cJRMetroStationModel2.getName()) || (cJRMetroStationModel = this.destination) == null || TextUtils.isEmpty(cJRMetroStationModel.getName())) {
            return null;
        }
        return this.source.getName() + " to " + this.destination.getName();
    }

    public int getJourneyTypeCode() {
        return this.journeyTypeCode;
    }

    public int getPassengers() {
        return this.passengers;
    }

    public String getProductLabel() {
        return this.productLabel;
    }

    public String getProductSubType() {
        return this.productSubType;
    }

    public String getProductType() {
        return this.productType;
    }

    @Override // net.one97.paytm.common.entity.recharge.CJRFrequentOrder
    public String getRechargeNumber() {
        return null;
    }

    public CJRMetroStationModel getSource() {
        return this.source;
    }

    public void setDestination(CJRMetroStationModel cJRMetroStationModel) {
        this.destination = cJRMetroStationModel;
    }

    public void setJourneyTypeCode(int i10) {
        this.journeyTypeCode = i10;
    }

    public void setProductSubType(String str) {
        this.productSubType = str;
    }

    public void setSource(CJRMetroStationModel cJRMetroStationModel) {
        this.source = cJRMetroStationModel;
    }
}
