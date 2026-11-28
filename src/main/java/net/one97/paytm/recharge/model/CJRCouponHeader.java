package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRCouponHeader extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("items")
    private ArrayList<CJRCouponHeaderItem> mCouponHeaderItemList = new ArrayList<>();

    public ArrayList<CJRCouponHeaderItem> getCouponHeaderItemList() {
        return this.mCouponHeaderItemList;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }
}
