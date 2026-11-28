package net.one97.paytm.recharge.model.metro;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRMetroRefundDescriptionModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("actions")
    private List<CJROrderSummaryAction> actions;

    @SerializedName("post_actions")
    private List<Map<String, Double>> amounts;

    @SerializedName("descriptions")
    private List<CJRAmountDescription> descriptions;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRAmountDescription implements IJRDataModel, Comparable<CJRAmountDescription> {

        @SerializedName("amount")
        private Double amount;

        @SerializedName("label")
        private String label;

        public CJRAmountDescription(String str, Double d10) {
            this.label = str;
            this.amount = d10;
        }

        public Double getAmount() {
            return this.amount;
        }

        public String getLabel() {
            return this.label;
        }

        public String toString() {
            return this.label + " : " + this.amount;
        }

        @Override // java.lang.Comparable
        public int compareTo(CJRAmountDescription cJRAmountDescription) {
            return this.amount.compareTo(cJRAmountDescription.amount);
        }
    }

    public List<CJROrderSummaryAction> getActions() {
        return this.actions;
    }

    public List<CJRAmountDescription> getAmountDestribution() {
        List<Map<String, Double>> list = this.amounts;
        if (list == null || list.size() == 0) {
            this.descriptions = new ArrayList(0);
        }
        if (this.descriptions == null) {
            this.descriptions = new ArrayList(this.amounts.get(0).size());
            List<Map<String, Double>> list2 = this.amounts;
            if (list2 != null) {
                for (Map.Entry<String, Double> entry : list2.get(0).entrySet()) {
                    this.descriptions.add(new CJRAmountDescription(entry.getKey(), entry.getValue()));
                }
            }
        }
        return this.descriptions;
    }
}
