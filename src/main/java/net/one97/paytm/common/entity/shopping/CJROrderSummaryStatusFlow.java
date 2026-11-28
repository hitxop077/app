package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryStatusFlow implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("color")
    private String mColor;

    @SerializedName("disabled")
    private Boolean mDisabled;

    @SerializedName(SFMiYa.CASHBACK_SCREEN_HISTORY)
    private ArrayList<CJROrderSummaryStatusFlowHistory> mHistory;

    @SerializedName("id")
    private String mId;

    @SerializedName("label")
    private String mLabel;

    @SerializedName("strikeOut")
    private Boolean mStrikeOut;

    @SerializedName("date")
    private String mdate;

    public String getColor() {
        return this.mColor;
    }

    public Boolean getDisabled() {
        return this.mDisabled;
    }

    public ArrayList<CJROrderSummaryStatusFlowHistory> getHistory() {
        return this.mHistory;
    }

    public String getId() {
        return this.mId;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public Boolean getStrikeOut() {
        return this.mStrikeOut;
    }

    public String getdate() {
        return this.mdate;
    }
}
