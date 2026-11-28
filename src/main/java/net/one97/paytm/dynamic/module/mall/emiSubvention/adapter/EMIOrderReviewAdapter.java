package net.one97.paytm.dynamic.module.mall.emiSubvention.adapter;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.imagelib.VVpVRy;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import ku.XbU7b;
import net.one97.paytm.R;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCartProduct;
import net.one97.paytm.nativesdk.emiSubvention.models.Gratifications;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class EMIOrderReviewAdapter extends RecyclerView.GU39Hcg {
    private static final String TAG = "EMIOrderReviewAdapter";
    private ArrayList<CJRCartProduct> dataList;
    private String decimalFormat = "##,##,##0";
    private Context mContext;
    private String planId;

    /* JADX INFO: compiled from: Obfuscated */
    public class EMIOrderReviewHolder extends RecyclerView.GMtmhHQ {
        private TextView cashbackString;
        private TextView effectivePrice;
        private TextView emiType;
        private TextView interesttxtTitle;
        private View llCashBack;
        private View llTotalInterest;
        private ImageView productImage;
        private TextView productPrice;
        private TextView productQuantity;
        private TextView productTitle;
        private TextView totalCashBack;
        private TextView totalInterest;

        public EMIOrderReviewHolder(View view) {
            super(view);
            this.productImage = (ImageView) view.findViewById(R.id.productImage);
            this.productTitle = (TextView) view.findViewById(R.id.productTitle);
            this.productQuantity = (TextView) view.findViewById(R.id.productQuantity);
            this.effectivePrice = (TextView) view.findViewById(R.id.effectivePricetxt);
            this.totalCashBack = (TextView) view.findViewById(R.id.totalCashbackTxt);
            this.productPrice = (TextView) view.findViewById(R.id.productPriceValue);
            this.totalInterest = (TextView) view.findViewById(R.id.totalInterestxt);
            this.llCashBack = view.findViewById(R.id.emi_cashback_root);
            this.llTotalInterest = view.findViewById(R.id.ll_total_interest);
            this.cashbackString = (TextView) view.findViewById(R.id.cashbackString);
            this.emiType = (TextView) view.findViewById(R.id.EMICashbackType);
            this.interesttxtTitle = (TextView) view.findViewById(R.id.interestTitle);
        }

        public void bindView(Context context, CJRCartProduct cJRCartProduct, int i10) {
            if (getAdapterPosition() == 0) {
                this.interesttxtTitle.setVisibility(0);
            } else {
                this.interesttxtTitle.setVisibility(8);
            }
            if (!TextUtils.isEmpty(cJRCartProduct.getImageUrl())) {
                VVpVRy.zPJpxWz(context).pIeOLUO0(cJRCartProduct.getImageUrl()).bJd1xA(CJRCommonNetworkCall.VerticalId.MALL.toString(), EMIOrderReviewAdapter.TAG).oFBLnx7(this.productImage);
            }
            if (!TextUtils.isEmpty(cJRCartProduct.getName())) {
                this.productTitle.setText(cJRCartProduct.getName());
            }
            if (TextUtils.isEmpty(cJRCartProduct.getQuantity())) {
                this.productQuantity.setVisibility(4);
            } else {
                this.productQuantity.setText(Html.fromHtml(" Qty : <b>" + cJRCartProduct.getQuantity() + "</b>"));
            }
            if (TextUtils.isEmpty(cJRCartProduct.getPrice())) {
                this.productPrice.setVisibility(4);
            } else {
                this.productPrice.setText(EMIOrderReviewAdapter.this.getTotalPrice(cJRCartProduct));
            }
            String totalInterest = EMIOrderReviewAdapter.this.getTotalInterest(cJRCartProduct);
            if (TextUtils.isEmpty(totalInterest)) {
                this.llTotalInterest.setVisibility(8);
            } else {
                this.totalInterest.setText(totalInterest);
            }
            String cashbackType = EMIOrderReviewAdapter.this.getCashbackType(cJRCartProduct);
            if (!TextUtils.isEmpty(cashbackType)) {
                this.emiType.setText(cashbackType);
            }
            String totalCashBack = EMIOrderReviewAdapter.this.getTotalCashBack(cJRCartProduct);
            if (TextUtils.isEmpty(totalCashBack)) {
                this.llCashBack.setVisibility(8);
                this.cashbackString.setVisibility(8);
            } else {
                this.totalCashBack.setText(totalCashBack);
            }
            String effectivePrice = EMIOrderReviewAdapter.this.getEffectivePrice(cJRCartProduct);
            if (TextUtils.isEmpty(effectivePrice)) {
                this.effectivePrice.setVisibility(4);
            } else {
                this.effectivePrice.setText(effectivePrice);
            }
        }
    }

    public EMIOrderReviewAdapter(Context context, ArrayList<CJRCartProduct> arrayList, String str) {
        this.mContext = context;
        this.dataList = arrayList;
        this.planId = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCashbackType(CJRCartProduct cJRCartProduct) {
        StringBuilder sb2 = new StringBuilder();
        if (cJRCartProduct != null && cJRCartProduct.getEmiOffers() != null) {
            List<Gratifications> gratifications = (cJRCartProduct.getEmiOffers().get(this.planId) == null || cJRCartProduct.getEmiOffers().get(this.planId) == null) ? null : cJRCartProduct.getEmiOffers().get(this.planId).getGratifications();
            if (gratifications != null && gratifications.size() > 0) {
                for (int i10 = 0; i10 < gratifications.size(); i10++) {
                    if (gratifications.get(i10) != null) {
                        sb2.append(gratifications.get(i10).getLabel());
                    }
                    if (i10 != gratifications.size() - 1 && !TextUtils.isEmpty(sb2)) {
                        sb2.append(XbU7b.ANY_NON_NULL_MARKER);
                    }
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getEffectivePrice(CJRCartProduct cJRCartProduct) {
        return this.mContext.getString(R.string.rupee_symbol) + new DecimalFormat(this.decimalFormat).format(Double.valueOf((cJRCartProduct.getEmiOffers() == null || cJRCartProduct.getEmiOffers().get(this.planId) == null) ? 0.0d : cJRCartProduct.getEmiOffers().get(this.planId).getEffectivePrice().doubleValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTotalCashBack(CJRCartProduct cJRCartProduct) {
        List<Gratifications> gratifications = cJRCartProduct.getEmiOffers() != null ? cJRCartProduct.getEmiOffers().get(this.planId).getGratifications() : null;
        if (gratifications == null || gratifications.size() <= 0) {
            return "";
        }
        int iDoubleValue = 0;
        for (int i10 = 0; i10 < gratifications.size(); i10++) {
            iDoubleValue = (int) (((double) iDoubleValue) + (gratifications.get(i10) != null ? gratifications.get(i10).getValue().doubleValue() : 0.0d));
        }
        return "- " + this.mContext.getString(R.string.rupee_symbol) + new DecimalFormat(this.decimalFormat).format(iDoubleValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTotalInterest(CJRCartProduct cJRCartProduct) {
        return "+ " + this.mContext.getString(R.string.rupee_symbol) + new DecimalFormat(this.decimalFormat).format((cJRCartProduct.getEmiOffers() == null || cJRCartProduct.getEmiOffers().get(this.planId) == null) ? 0 : cJRCartProduct.getEmiOffers().get(this.planId).getInterest().intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTotalPrice(CJRCartProduct cJRCartProduct) {
        if (cJRCartProduct == null || TextUtils.isEmpty(cJRCartProduct.getPrice()) || TextUtils.isEmpty(cJRCartProduct.getQuantity())) {
            return " ";
        }
        return this.mContext.getString(R.string.rupee_symbol) + new DecimalFormat(this.decimalFormat).format(Integer.parseInt(cJRCartProduct.getPrice()) * Integer.parseInt(cJRCartProduct.getQuantity()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList<CJRCartProduct> arrayList = this.dataList;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(EMIOrderReviewHolder eMIOrderReviewHolder, int i10) {
        eMIOrderReviewHolder.bindView(this.mContext, this.dataList.get(i10), i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public EMIOrderReviewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new EMIOrderReviewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.order_detail_row, viewGroup, false));
    }
}
