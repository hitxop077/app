package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.movies.booking.CJRTaxInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventsGrandConvenienceFeeModel implements IJRDataModel {

    @SerializedName("conFeeBreakUp")
    private ArrayList<CJRTaxInfo> conFeeBreakUp;

    @SerializedName("convFee")
    private CJRTaxInfo convFee;

    public CJRTaxInfo getConvFee() {
        return this.convFee;
    }

    public ArrayList<CJRTaxInfo> getConvFeeBreakUp() {
        return this.conFeeBreakUp;
    }
}
