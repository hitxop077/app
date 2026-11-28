package net.one97.paytm.nativesdk.instruments.debitCreditcard.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.SetOnEmiClickListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiChannelInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetailAdapter extends RecyclerView.GU39Hcg {
    private List<EmiChannelInfo> emiChannelInfosList;
    private String instantDiscount;
    private boolean isSubventionFlow;
    private SetOnEmiClickListener listener;
    private Context mContext;
    private DecimalFormat df2 = new DecimalFormat(".##", new DecimalFormatSymbols(Locale.US));
    private int selectedPosition = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public class ViewHolder extends RecyclerView.GMtmhHQ {
        private RadioButton rbEmi;
        private TextView txtEmi;
        private TextView txtMonths;
        private TextView txtPercentage;
        private TextView txtTotal;
        private View view;

        public ViewHolder(View view) {
            super(view);
            this.view = view;
            this.txtMonths = (TextView) view.findViewById(R.id.txt_months);
            this.txtPercentage = (TextView) this.view.findViewById(R.id.txt_percentage);
            this.txtEmi = (TextView) this.view.findViewById(R.id.txt_emi);
            this.rbEmi = (RadioButton) this.view.findViewById(R.id.rb_emi);
            this.txtTotal = (TextView) this.view.findViewById(R.id.txt_total);
        }
    }

    public EmiDetailAdapter(Context context, List<EmiChannelInfo> list, SetOnEmiClickListener setOnEmiClickListener, boolean z10) {
        this.mContext = context;
        this.emiChannelInfosList = list;
        this.listener = setOnEmiClickListener;
        this.isSubventionFlow = z10;
    }

    private double getEmiPerMonth(String str, String str2) {
        double effectAfterOfferAmount = PaymentCalcUtils.getEffectAfterOfferAmount(this.instantDiscount);
        return (effectAfterOfferAmount + (((((((double) Float.valueOf(str).floatValue()) * effectAfterOfferAmount) * ((double) (Float.valueOf(str2).floatValue() / 12.0f))) / 100.0d) / 12.0d) * ((double) Float.valueOf(str2).floatValue()))) / ((double) Float.valueOf(str2).floatValue());
    }

    private double getTotalValue(EmiChannelInfo emiChannelInfo) {
        try {
            return emiChannelInfo.getDoubleEmiPerMonth() * Double.valueOf(emiChannelInfo.getOfMonths()).doubleValue();
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private void onEmiDeselected(ViewHolder viewHolder) {
        Typeface typeface = viewHolder.txtMonths.getTypeface();
        viewHolder.txtMonths.setTypeface(typeface, 0);
        viewHolder.txtPercentage.setTypeface(typeface, 0);
        viewHolder.txtEmi.setTypeface(typeface, 0);
        viewHolder.txtTotal.setTypeface(typeface, 0);
    }

    private void onEmiSelected(ViewHolder viewHolder) {
        Typeface typeface = viewHolder.txtMonths.getTypeface();
        viewHolder.txtMonths.setTypeface(typeface, 1);
        viewHolder.txtPercentage.setTypeface(typeface, 1);
        viewHolder.txtEmi.setTypeface(typeface, 1);
        viewHolder.txtTotal.setTypeface(typeface, 1);
    }

    public String getInstantDiscount() {
        return this.instantDiscount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.emiChannelInfosList.size();
    }

    public void setInstantDiscount(String str) {
        this.instantDiscount = str;
    }

    public void setSelectedPosition(int i10) {
        this.selectedPosition = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(ViewHolder viewHolder, int i10) {
        EmiChannelInfo emiChannelInfo = this.emiChannelInfosList.get(i10);
        viewHolder.txtMonths.setText(this.mContext.getResources().getString(R.string.pg_native_duration, emiChannelInfo.getOfMonths()));
        viewHolder.txtPercentage.setText(this.mContext.getResources().getString(R.string.pg_native_interest_rate, MerchantBL.getMerchantInstance().getWithoutDoubleAmount(Double.valueOf(emiChannelInfo.getInterestRate()).doubleValue())));
        TextView textView = viewHolder.txtEmi;
        Resources resources = this.mContext.getResources();
        int i11 = R.string.pg_native_emi_per_month;
        textView.setText(resources.getString(i11, emiChannelInfo.getEmiPerMonth()));
        viewHolder.txtTotal.setText(this.mContext.getResources().getString(i11, this.df2.format(getTotalValue(emiChannelInfo))));
        if (this.selectedPosition == i10) {
            viewHolder.rbEmi.setChecked(true);
            onEmiSelected(viewHolder);
        } else {
            viewHolder.rbEmi.setChecked(false);
            onEmiDeselected(viewHolder);
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.adapter.EmiDetailAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.single_emi_details, viewGroup, false));
    }
}
