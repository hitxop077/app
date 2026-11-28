package net.one97.paytm;

import android.content.Context;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.SellerRating.CJROrderSummarySellarRating;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DrXCNOo9 {
    public CJROrderSummarySellarRating aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void pCNha(CJROrderSummarySellarRating cJROrderSummarySellarRating);
    }

    public DrXCNOo9(Context context) {
        this.eszJ2B0a = context;
    }

    public void aXYSYCVY(String str) {
        if (Ac.AAnYcst.ivfTYNl(this.eszJ2B0a, "seller_rating_list_" + str)) {
            Ac.AAnYcst.eLbhX59K(this.eszJ2B0a, "seller_rating_list_" + str);
        }
    }

    public void eLbhX59K(String str) {
        if (Ac.AAnYcst.ivfTYNl(this.eszJ2B0a, "seller_rating_list_" + str)) {
            new net.one97.paytm.utils.GMtmhHQ(this.eszJ2B0a, new AAnYcst(), 111, null, "seller_rating_list_" + str).execute(new Void[0]);
        }
    }

    public void ivfTYNl(RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = rfq3aa8;
    }

    public void zDWsfFRp(String str, CJROrderSummarySellarRating cJROrderSummarySellarRating) {
        this.aXYSYCVY = cJROrderSummarySellarRating;
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.pCNha(cJROrderSummarySellarRating);
        }
        if (this.aXYSYCVY != null) {
            p497q7.LNd998w.rCZ0V("PVN", "save favorite list  " + this.aXYSYCVY);
            new net.one97.paytm.utils.GMtmhHQ(this.eszJ2B0a, new MY3jR(), 112, cJROrderSummarySellarRating, "seller_rating_list_" + str).execute(new Void[0]);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements LV4CzgpJ {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.LV4CzgpJ
        public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
            if (iJRPaytmDataModel != null) {
                DrXCNOo9 drXCNOo9 = DrXCNOo9.this;
                drXCNOo9.aXYSYCVY = (CJROrderSummarySellarRating) iJRPaytmDataModel;
                if (drXCNOo9.eLbhX59K != null) {
                    DrXCNOo9.this.eLbhX59K.pCNha(DrXCNOo9.this.aXYSYCVY);
                }
                p497q7.LNd998w.rCZ0V("PVN", "read sellar rating list  " + DrXCNOo9.this.aXYSYCVY);
            }
        }

        @Override // net.one97.paytm.LV4CzgpJ
        public void cC1u7(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LV4CzgpJ {
        public MY3jR() {
        }

        @Override // net.one97.paytm.LV4CzgpJ
        public void cC1u7(String str) {
        }

        @Override // net.one97.paytm.LV4CzgpJ
        public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
        }
    }
}
