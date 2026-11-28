package net.one97.paytm.nativesdk.emiSubvention.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.util.List;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiPlan;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiOrderDetailsView;
import net.one97.paytm.nativesdk.emiSubvention.views.ITenureClickHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EMISubventionPlanAdapter extends RecyclerView.GU39Hcg {
    private EmiPlan emiPlanList;
    private ITenureClickHandler iBankDataProvider;
    private final double instantDiscount;
    private int selectedItem = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public class FetchEmiPlanViewHolder extends RecyclerView.GMtmhHQ {
        private EmiOrderDetailsView emiOrderDetailsView;
        private RadioButton emiplanRadio;
        private LinearLayout gratificationLL;
        private ImageView ivCashbackArrow;
        private TextView txtEmiInterval;
        private TextView txvEmiPerMonth;
        private TextView txvEmiTotalCost;
        private TextView txvPercentage;
        private TextView txvTotalCashback;

        public FetchEmiPlanViewHolder(View view, final ITenureClickHandler iTenureClickHandler) {
            super(view);
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.toplayout);
            this.emiplanRadio = (RadioButton) view.findViewById(R.id.rb_emi);
            this.gratificationLL = (LinearLayout) view.findViewById(R.id.openOrderDetail);
            this.txtEmiInterval = (TextView) view.findViewById(R.id.txt_months);
            this.txvEmiPerMonth = (TextView) view.findViewById(R.id.txt_emi);
            this.txvEmiTotalCost = (TextView) view.findViewById(R.id.txt_total);
            this.txvTotalCashback = (TextView) view.findViewById(R.id.totalCashback);
            this.txvPercentage = (TextView) view.findViewById(R.id.txt_percentage);
            this.emiOrderDetailsView = (EmiOrderDetailsView) view.findViewById(R.id.emiOrderDetailView);
            this.ivCashbackArrow = (ImageView) view.findViewById(R.id.ivCashbackArrow);
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emiSubvention.adapters.EMISubventionPlanAdapter.FetchEmiPlanViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int adapterPosition = FetchEmiPlanViewHolder.this.getAdapterPosition();
                    EMISubventionPlanAdapter.this.notifyDataSetChanged();
                    iTenureClickHandler.setSelectedPlan(adapterPosition);
                }
            });
            this.emiplanRadio.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emiSubvention.adapters.EMISubventionPlanAdapter.FetchEmiPlanViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int adapterPosition = FetchEmiPlanViewHolder.this.getAdapterPosition();
                    EMISubventionPlanAdapter.this.notifyDataSetChanged();
                    iTenureClickHandler.setSelectedPlan(adapterPosition);
                }
            });
            this.gratificationLL.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emiSubvention.adapters.EMISubventionPlanAdapter.FetchEmiPlanViewHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (EMISubventionPlanAdapter.this.emiPlanList == null || EMISubventionPlanAdapter.this.emiPlanList.getDetails() == null) {
                        return;
                    }
                    EMISubventionPlanAdapter.this.emiPlanList.getDetails().get(FetchEmiPlanViewHolder.this.getAdapterPosition()).setDetailsExpanded(!EMISubventionPlanAdapter.this.emiPlanList.getDetails().get(FetchEmiPlanViewHolder.this.getAdapterPosition()).isDetailsExpanded());
                    FetchEmiPlanViewHolder fetchEmiPlanViewHolder = FetchEmiPlanViewHolder.this;
                    EMISubventionPlanAdapter.this.notifyItemChanged(fetchEmiPlanViewHolder.getAdapterPosition());
                }
            });
        }

        private String getEmiValue(Context context, Double d10) {
            if (d10 != null) {
                return context.getString(R.string.pg_native_emi_per_month, AmountFormatUtils.priceWithDecimal(d10.doubleValue()));
            }
            return null;
        }

        private void hideGratificationLayout() {
            this.txvTotalCashback.setVisibility(8);
            this.gratificationLL.setVisibility(8);
        }

        private void setGratification(String str) {
            if (TextUtils.isEmpty(str)) {
                hideGratificationLayout();
                return;
            }
            this.txvTotalCashback.setText(str);
            this.txvTotalCashback.setVisibility(0);
            this.gratificationLL.setVisibility(0);
        }

        private String setTotalcost(Context context, Double d10) {
            return context.getString(R.string.pg_rupee_symbol) + " " + AmountFormatUtils.priceWithDecimal(d10.doubleValue());
        }

        public void bindView(Context context, EmiPlan emiPlan, int i10) {
            Double rate;
            String emiValue;
            Double effectivePrice;
            Double interval;
            List<PlanDetail> details = emiPlan != null ? emiPlan.getDetails() : null;
            PlanDetail planDetail = details != null ? details.get(i10) : null;
            if (planDetail != null) {
                rate = planDetail.getRate();
                emiValue = getEmiValue(context, Double.valueOf(planDetail.getEmi()));
                effectivePrice = planDetail.getEffectivePrice();
                interval = planDetail.getInterval();
                setGratification(planDetail.getGratificationCashBack());
                if (planDetail.isDetailsExpanded()) {
                    String amount = MerchantBL.getMerchantInstance().getAmount();
                    if (EMISubventionPlanAdapter.this.instantDiscount != 0.0d) {
                        amount = String.valueOf(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) - EMISubventionPlanAdapter.this.instantDiscount);
                    }
                    this.emiOrderDetailsView.bindView(planDetail, amount);
                    this.emiOrderDetailsView.setVisibility(0);
                    this.ivCashbackArrow.setRotation(180.0f);
                } else {
                    this.emiOrderDetailsView.setVisibility(8);
                    this.ivCashbackArrow.setRotation(0.0f);
                }
            } else {
                rate = null;
                emiValue = null;
                effectivePrice = null;
                interval = null;
            }
            if (!TextUtils.isEmpty(String.valueOf(interval))) {
                this.txtEmiInterval.setText(new DecimalFormat("##,##,##0").format(interval) + " Months");
            }
            if (!TextUtils.isEmpty(emiValue)) {
                this.txvEmiPerMonth.setText(emiValue);
            }
            if (!TextUtils.isEmpty(String.valueOf(rate))) {
                this.txvPercentage.setText(context.getResources().getString(R.string.pg_native_interest_rate, String.valueOf(rate)));
            }
            if (!TextUtils.isEmpty(String.valueOf(effectivePrice))) {
                if (planDetail == null || planDetail.getGratifications() == null || planDetail.getGratifications().size() <= 0 || planDetail.getGratifications().get(0).getType() == null || !planDetail.getGratifications().get(0).getType().toLowerCase().equals("cashback")) {
                    this.txvEmiTotalCost.setText(setTotalcost(context, effectivePrice));
                } else {
                    this.txvEmiTotalCost.setText(setTotalcost(context, Double.valueOf(effectivePrice.doubleValue() + CardEmiUtils.getEMICashbackValue(planDetail.getGratifications()))));
                }
            }
            if (EMISubventionPlanAdapter.this.selectedItem == i10) {
                this.txtEmiInterval.setTypeface(null, 1);
                this.txvEmiPerMonth.setTypeface(null, 1);
                this.txvPercentage.setTypeface(null, 1);
                this.txvEmiTotalCost.setTypeface(null, 1);
                this.emiplanRadio.setChecked(true);
                return;
            }
            this.emiplanRadio.setChecked(false);
            this.txtEmiInterval.setTypeface(null, 0);
            this.txvEmiPerMonth.setTypeface(null, 0);
            this.txvPercentage.setTypeface(null, 0);
            this.txvEmiTotalCost.setTypeface(null, 0);
        }
    }

    public EMISubventionPlanAdapter(ITenureClickHandler iTenureClickHandler, EmiPlan emiPlan, double d10) {
        this.emiPlanList = emiPlan;
        this.iBankDataProvider = iTenureClickHandler;
        this.instantDiscount = d10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        EmiPlan emiPlan = this.emiPlanList;
        if (emiPlan != null) {
            return emiPlan.getDetails().size();
        }
        return 0;
    }

    public void setSelectedItem(int i10) {
        if (i10 >= 0) {
            this.selectedItem = i10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(FetchEmiPlanViewHolder fetchEmiPlanViewHolder, int i10) {
        fetchEmiPlanViewHolder.bindView(this.iBankDataProvider.getContext(), this.emiPlanList, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public FetchEmiPlanViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new FetchEmiPlanViewHolder(LayoutInflater.from(this.iBankDataProvider.getContext()).inflate(R.layout.single_emi_details, viewGroup, false), this.iBankDataProvider);
    }
}
