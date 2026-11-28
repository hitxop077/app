package p647v6;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.paymentsettings.common.widget.CircularImageView;
import com.paytm.utility.RoboTextView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p526r6.LNd998w;
import p526r6.N1vNRFSd;
import p526r6.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AAnYcst extends RecyclerView.GU39Hcg {
    public List njNibPNp;
    public Context vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public RoboTextView gmzPK;
        public RoboTextView njNibPNp;
        public RoboTextView vo5p9AUA;
        public CircularImageView zYD7SXW6;

        public MY3jR(View view) {
            super(view);
            this.njNibPNp = (RoboTextView) view.findViewById(RFQ3AA8.tv_merchant_title);
            this.vo5p9AUA = (RoboTextView) view.findViewById(RFQ3AA8.tv_merchant_subscription_id);
            this.gmzPK = (RoboTextView) view.findViewById(RFQ3AA8.tv_merchant_payment_status);
            this.zYD7SXW6 = (CircularImageView) view.findViewById(RFQ3AA8.iv_merchant_logo_dummy);
        }
    }

    public AAnYcst(List list, Context context) {
        this.njNibPNp = list;
        this.vo5p9AUA = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR mY3jR, int i10) {
        mY3jR.njNibPNp.setText(((p617u6.MY3jR) this.njNibPNp.get(i10)).getMerchantName());
        p617u6.MY3jR mY3jR2 = (p617u6.MY3jR) this.njNibPNp.get(i10);
        mY3jR.vo5p9AUA.setText(this.vo5p9AUA.getResources().getString(N1vNRFSd.f4158id, ((p617u6.MY3jR) this.njNibPNp.get(i10)).getSubscriptionId()));
        if (mY3jR2 != null) {
            String strRJf1uA1G = Lx1jI.rJf1uA1G(((p617u6.MY3jR) this.njNibPNp.get(i10)).getSubscriptionAmount());
            String nextRenewalDate = ((p617u6.MY3jR) this.njNibPNp.get(i10)).getNextRenewalDate();
            if (TextUtils.isEmpty(nextRenewalDate)) {
                mY3jR.gmzPK.setText(this.vo5p9AUA.getResources().getString(N1vNRFSd.subscription_payment) + " " + this.vo5p9AUA.getResources().getString(N1vNRFSd.rupees) + Lx1jI.rJf1uA1G(((p617u6.MY3jR) this.njNibPNp.get(i10)).getSubscriptionAmount()));
            } else {
                Context context = this.vo5p9AUA;
                String strNyeBEo = Lx1jI.nyeBEo(context, nextRenewalDate, context.getString(N1vNRFSd.date_output_format_details), this.vo5p9AUA.getString(N1vNRFSd.date_output_format));
                mY3jR.gmzPK.setText(mY3jR2.getSubscriptionAmountType().equals(SDKConstants.PG_SUBS_TYPE_VARIABLE) ? this.vo5p9AUA.getResources().getString(N1vNRFSd.subscription_payment_date_upto, strRJf1uA1G, strNyeBEo) : this.vo5p9AUA.getResources().getString(N1vNRFSd.subscription_payment_date, strRJf1uA1G, strNyeBEo));
            }
            if (!URLUtil.isValidUrl(((p617u6.MY3jR) this.njNibPNp.get(i10)).getMerchantLogo()) || ((p617u6.MY3jR) this.njNibPNp.get(i10)).getMerchantLogo() == null) {
                return;
            }
            mY3jR.zYD7SXW6.setVisibility(0);
            VVpVRy.zPJpxWz(this.vo5p9AUA).pIeOLUO0(((p617u6.MY3jR) this.njNibPNp.get(i10)).getMerchantLogo()).bJd1xA("Payment Gateway", AAnYcst.class.getSimpleName()).aB0u11(this.vo5p9AUA.getResources().getDrawable(p526r6.AAnYcst.profile_logout)).oFBLnx7(mY3jR.zYD7SXW6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new MY3jR(LayoutInflater.from(viewGroup.getContext()).inflate(LNd998w.layout_active_subscription_item, viewGroup, false));
    }
}
