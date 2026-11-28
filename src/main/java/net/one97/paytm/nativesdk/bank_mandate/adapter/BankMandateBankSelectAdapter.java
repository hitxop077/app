package net.one97.paytm.nativesdk.bank_mandate.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import java.util.Objects;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.databinding.BankEMandateBankItemBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankMandateBankSelectAdapter extends RecyclerView.GU39Hcg {
    private Context mContext;
    private List<PayChannelOptions> mList;

    /* JADX INFO: compiled from: Obfuscated */
    public class BankSelectViewHolder extends RecyclerView.GMtmhHQ {
        private BankEMandateBankItemBinding bankEMandateBankItemBinding;

        public BankSelectViewHolder(BankEMandateBankItemBinding bankEMandateBankItemBinding) {
            super(bankEMandateBankItemBinding.getRoot());
            this.bankEMandateBankItemBinding = bankEMandateBankItemBinding;
        }
    }

    public BankMandateBankSelectAdapter(Context context, List<PayChannelOptions> list) {
        this.mContext = context;
        this.mList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<PayChannelOptions> list = this.mList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(BankSelectViewHolder bankSelectViewHolder, int i10) {
        PayChannelOptions payChannelOptions = this.mList.get(i10);
        if (payChannelOptions != null) {
            if (Objects.equals(payChannelOptions.getChannelName(), this.mContext.getString(R.string.pg_other_banks))) {
                bankSelectViewHolder.bankEMandateBankItemBinding.tvBankMandateBankItem.setText(payChannelOptions.getChannelName());
                bankSelectViewHolder.bankEMandateBankItemBinding.ivBankMandateBankItem.setImageResource(R.drawable.ic_paytm_payments_bank);
            } else {
                bankSelectViewHolder.bankEMandateBankItemBinding.tvBankMandateBankItem.setText(payChannelOptions.getChannelCode());
                VVpVRy.zPJpxWz(this.mContext).pIeOLUO0(payChannelOptions.getIconUrl()).oFBLnx7(bankSelectViewHolder.bankEMandateBankItemBinding.ivBankMandateBankItem);
            }
            if (DirectPaymentBL.getInstance().getSelectedMandateBank() == null || !DirectPaymentBL.getInstance().getSelectedMandateBank().equals(payChannelOptions.getChannelCode())) {
                bankSelectViewHolder.bankEMandateBankItemBinding.ivBgBankMandateBankItem.getBackground().setLevel(2);
                bankSelectViewHolder.bankEMandateBankItemBinding.ivSelectedBankIcon.setVisibility(8);
            } else {
                bankSelectViewHolder.bankEMandateBankItemBinding.ivBgBankMandateBankItem.getBackground().setLevel(1);
                bankSelectViewHolder.bankEMandateBankItemBinding.ivSelectedBankIcon.setVisibility(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public BankSelectViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new BankSelectViewHolder((BankEMandateBankItemBinding) W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.bank_e_mandate_bank_item, viewGroup, false));
    }
}
