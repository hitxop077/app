package net.one97.paytm.nativesdk.bank_mandate.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateAuthListener;
import net.one97.paytm.nativesdk.databinding.BankEMandateAuthItemBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankMandateAuthenticateAdapter extends RecyclerView.GU39Hcg {
    private Context mContext;
    private List<String> mList;
    private BankMandateAuthListener mListener;
    private int selectedPosition = -1;
    private boolean isDefaultSet = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AuthenticateViewHolder extends RecyclerView.GMtmhHQ {
        private BankEMandateAuthItemBinding bankEMandateAuthItemBinding;

        public AuthenticateViewHolder(BankEMandateAuthItemBinding bankEMandateAuthItemBinding) {
            super(bankEMandateAuthItemBinding.getRoot());
            this.bankEMandateAuthItemBinding = bankEMandateAuthItemBinding;
        }
    }

    public BankMandateAuthenticateAdapter(Context context, List<String> list, BankMandateAuthListener bankMandateAuthListener) {
        this.mContext = context;
        this.mList = list;
        this.mListener = bankMandateAuthListener;
    }

    private String getMappedAuthMode(String str) {
        str.getClass();
        switch (str) {
            case "PAN":
                return this.mContext.getString(R.string.pg_authmode_mandate_pan_or_customer_id);
            case "DEBIT_CARD":
                return this.mContext.getString(R.string.pg_authmode_mandate_debitcard);
            case "AADHAR":
                return this.mContext.getString(R.string.pg_authmode_mandate_aadhar);
            case "NET_BANKING":
                return this.mContext.getString(R.string.pg_authmode_mandate_netbanking);
            default:
                return "";
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<String> list = this.mList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(final AuthenticateViewHolder authenticateViewHolder, final int i10) {
        String str = this.mList.get(i10);
        authenticateViewHolder.bankEMandateAuthItemBinding.rbAuthUsing.setText(getMappedAuthMode(str));
        authenticateViewHolder.bankEMandateAuthItemBinding.rbAuthUsing.setContentDescription(getMappedAuthMode(str));
        if (this.selectedPosition == i10) {
            authenticateViewHolder.bankEMandateAuthItemBinding.rbAuthUsing.setChecked(true);
        } else {
            authenticateViewHolder.bankEMandateAuthItemBinding.rbAuthUsing.setChecked(false);
        }
        authenticateViewHolder.bankEMandateAuthItemBinding.rbAuthUsing.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.adapter.BankMandateAuthenticateAdapter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                if (z10) {
                    BankMandateAuthenticateAdapter.this.mListener.onAuthTypeSelected((String) BankMandateAuthenticateAdapter.this.mList.get(i10));
                    BankMandateAuthenticateAdapter.this.selectedPosition = authenticateViewHolder.getAdapterPosition();
                    if (BankMandateAuthenticateAdapter.this.isDefaultSet) {
                        BankMandateAuthenticateAdapter.this.isDefaultSet = false;
                    } else {
                        BankMandateAuthenticateAdapter.this.notifyDataSetChanged();
                    }
                }
            }
        });
        if (this.selectedPosition == -1) {
            authenticateViewHolder.bankEMandateAuthItemBinding.rbAuthUsing.setChecked(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public AuthenticateViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new AuthenticateViewHolder((BankEMandateAuthItemBinding) W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.bank_e_mandate_auth_item, viewGroup, false));
    }
}
