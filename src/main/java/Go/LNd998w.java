package Go;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w implements Serializable {
    private Bo.AAnYcst data;
    private String payButtonText;
    private String tvHeader;
    private String tvViewMoreDetail;

    public LNd998w(String tvHeader, String tvViewMoreDetail, String payButtonText, Bo.AAnYcst data) {
        Intrinsics.checkNotNullParameter(tvHeader, "tvHeader");
        Intrinsics.checkNotNullParameter(tvViewMoreDetail, "tvViewMoreDetail");
        Intrinsics.checkNotNullParameter(payButtonText, "payButtonText");
        Intrinsics.checkNotNullParameter(data, "data");
        this.tvHeader = tvHeader;
        this.tvViewMoreDetail = tvViewMoreDetail;
        this.payButtonText = payButtonText;
        this.data = data;
    }

    public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, String str, String str2, String str3, Bo.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.tvHeader;
        }
        if ((i10 & 2) != 0) {
            str2 = lNd998w.tvViewMoreDetail;
        }
        if ((i10 & 4) != 0) {
            str3 = lNd998w.payButtonText;
        }
        if ((i10 & 8) != 0) {
            aAnYcst = lNd998w.data;
        }
        return lNd998w.copy(str, str2, str3, aAnYcst);
    }

    public final String component1() {
        return this.tvHeader;
    }

    public final String component2() {
        return this.tvViewMoreDetail;
    }

    public final String component3() {
        return this.payButtonText;
    }

    public final Bo.AAnYcst component4() {
        return this.data;
    }

    public final LNd998w copy(String tvHeader, String tvViewMoreDetail, String payButtonText, Bo.AAnYcst data) {
        Intrinsics.checkNotNullParameter(tvHeader, "tvHeader");
        Intrinsics.checkNotNullParameter(tvViewMoreDetail, "tvViewMoreDetail");
        Intrinsics.checkNotNullParameter(payButtonText, "payButtonText");
        Intrinsics.checkNotNullParameter(data, "data");
        return new LNd998w(tvHeader, tvViewMoreDetail, payButtonText, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.tvHeader, lNd998w.tvHeader) && Intrinsics.areEqual(this.tvViewMoreDetail, lNd998w.tvViewMoreDetail) && Intrinsics.areEqual(this.payButtonText, lNd998w.payButtonText) && Intrinsics.areEqual(this.data, lNd998w.data);
    }

    public final Bo.AAnYcst getData() {
        return this.data;
    }

    public final String getPayButtonText() {
        return this.payButtonText;
    }

    public final String getTvHeader() {
        return this.tvHeader;
    }

    public final String getTvViewMoreDetail() {
        return this.tvViewMoreDetail;
    }

    public int hashCode() {
        return (((((this.tvHeader.hashCode() * 31) + this.tvViewMoreDetail.hashCode()) * 31) + this.payButtonText.hashCode()) * 31) + this.data.hashCode();
    }

    public final void setData(Bo.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.data = aAnYcst;
    }

    public final void setPayButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payButtonText = str;
    }

    public final void setTvHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tvHeader = str;
    }

    public final void setTvViewMoreDetail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tvViewMoreDetail = str;
    }

    public String toString() {
        return "ConfirmationViewUIModel(tvHeader=" + this.tvHeader + ", tvViewMoreDetail=" + this.tvViewMoreDetail + ", payButtonText=" + this.payButtonText + ", data=" + this.data + ")";
    }
}
