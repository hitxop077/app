package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.common.view.ChargesInfoDetailBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFlightFairDetail implements IJRDataModel {

    @SerializedName(ChargesInfoDetailBottomSheet.CONVENIENCE_FEE)
    private double mConvenience;

    @SerializedName("tax")
    private double mTax;

    @SerializedName("price")
    private double mTotalPrice;

    @SerializedName("tax_break_up")
    private CJRFlightTaxBreakupDetail texBreakup;

    public CJRFlightTaxBreakupDetail getTexBreakup() {
        return this.texBreakup;
    }

    public double getmConvenience() {
        return this.mConvenience;
    }

    public double getmTax() {
        return this.mTax;
    }

    public double getmTotalPrice() {
        return this.mTotalPrice;
    }

    public void setTexBreakup(CJRFlightTaxBreakupDetail cJRFlightTaxBreakupDetail) {
        this.texBreakup = cJRFlightTaxBreakupDetail;
    }

    public void setmConvenience(int i10) {
        this.mConvenience = i10;
    }

    public void setmTax(int i10) {
        this.mTax = i10;
    }

    public void setmTotalPrice(int i10) {
        this.mTotalPrice = i10;
    }
}
