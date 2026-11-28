package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashbackVoucherResponse {

    @SerializedName("isNext")
    private String isNext;

    @SerializedName("voucherList")
    private ArrayList<CashbackVoucher> voucherList;

    public String getIsNext() {
        return this.isNext;
    }

    public ArrayList<CashbackVoucher> getVoucherList() {
        return this.voucherList;
    }

    public void setIsNext(String str) {
        this.isNext = str;
    }

    public void setVoucherList(ArrayList<CashbackVoucher> arrayList) {
        this.voucherList = arrayList;
    }
}
