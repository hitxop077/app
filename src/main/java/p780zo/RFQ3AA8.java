package p780zo;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmmoney.lite.mod.util.PMConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class RFQ3AA8 extends SFMiYa {

    @SerializedName(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE)
    private LNd998w filter;

    @SerializedName(CJRConstants.PAGE_NO)
    private int pageNo;

    @SerializedName(CJRConstants.PAGE_SIZE)
    private int pageSize;

    @SerializedName(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_SORT_VALUE)
    private N1vNRFSd sort;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends SFMiYa {

        @SerializedName("gte")
        private long gte;

        @SerializedName("lte")
        private long lte;

        public void setGte(long j10) {
            this.gte = j10;
        }

        public void setLte(long j10) {
            this.lte = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends SFMiYa {

        @SerializedName("amount")
        private MY3jR amount;

        @SerializedName("date")
        private AAnYcst date;

        @SerializedName("entityInvolved")
        private C2405RFQ3AA8 entityInvolved;

        @SerializedName("status")
        private String status;

        @SerializedName("transactionCategory")
        private String transactionCategory;

        @SerializedName("transactionId")
        private String transactionId;

        @SerializedName(TxnTagBottomSheetV3.TRANSACTION_TYPE)
        private String transactionType;

        public void setAmount(MY3jR mY3jR) {
            this.amount = mY3jR;
        }

        public void setDate(AAnYcst aAnYcst) {
            this.date = aAnYcst;
        }

        public void setEntityInvolved(C2405RFQ3AA8 c2405rfq3aa8) {
            this.entityInvolved = c2405rfq3aa8;
        }

        public void setStatus(String str) {
            this.status = str;
        }

        public void setTransactionCategory(String str) {
            this.transactionCategory = str;
        }

        public void setTransactionId(String str) {
            this.transactionId = str;
        }

        public void setTransactionType(String str) {
            this.transactionType = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends SFMiYa {

        @SerializedName("gte")
        private long gte;

        @SerializedName("lte")
        private long lte;

        public void setGte(long j10) {
            this.gte = j10;
        }

        public void setLte(long j10) {
            this.lte = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends SFMiYa {

        @SerializedName("order")
        private String order;

        @SerializedName(PMConstants.PARAM)
        private String param;

        public void setOrder(String str) {
            this.order = str;
        }

        public void setParam(String str) {
            this.param = str;
        }
    }

    /* JADX INFO: renamed from: zo.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2405RFQ3AA8 extends SFMiYa {

        @SerializedName("field")
        private String field;

        @SerializedName("value")
        private String value;

        public void setField(String str) {
            this.field = str;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    public void setFilter(LNd998w lNd998w) {
        this.filter = lNd998w;
    }

    public void setPageNo(int i10) {
        this.pageNo = i10;
    }

    public void setPageSize(int i10) {
        this.pageSize = i10;
    }

    public void setSort(N1vNRFSd n1vNRFSd) {
        this.sort = n1vNRFSd;
    }
}
