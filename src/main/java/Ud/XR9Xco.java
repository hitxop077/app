package Ud;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.impsdatamodel.CJRRefundAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XR9Xco extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;
    public Fragment vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ XR9Xco fdmP9GD;
        public final TextView gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;
        public final RadioButton xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(XR9Xco xR9Xco, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.fdmP9GD = xR9Xco;
            this.njNibPNp = (ImageView) itemView.findViewById(R.id.bank_iv);
            this.vo5p9AUA = (TextView) itemView.findViewById(R.id.bank_name_tv);
            this.gmzPK = (TextView) itemView.findViewById(R.id.bank_acc_no_tv);
            this.zYD7SXW6 = (TextView) itemView.findViewById(R.id.bank_ifsc_tv);
            RadioButton radioButton = (RadioButton) itemView.findViewById(R.id.rb_bank_select);
            this.xINpNt2d = radioButton;
            if (xR9Xco.getItemCount() <= 1 || radioButton == null) {
                return;
            }
            radioButton.setVisibility(0);
        }

        public static final void sMxPLer(MY3jR mY3jR, XR9Xco xR9Xco, int i10, View view) {
            RadioButton radioButton = mY3jR.xINpNt2d;
            if (radioButton == null || radioButton.isChecked()) {
                return;
            }
            Fragment fragmentZPJpxWz = xR9Xco.zPJpxWz();
            Intrinsics.checkNotNull(fragmentZPJpxWz, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundBankListFragment");
            ((net.one97.paytm.impsRefund.view.RFQ3AA8) fragmentZPJpxWz).kizXFy(i10);
        }

        public final void bsO5Vo(CJRRefundAccountDetail cJRRefundAccountDetail, final int i10) {
            String maskedAccountNumber;
            String maskedAccountNumber2;
            String bankName;
            TextView textView = this.vo5p9AUA;
            String str = "";
            if (textView != null) {
                if (cJRRefundAccountDetail == null || (bankName = cJRRefundAccountDetail.getBankName()) == null) {
                    bankName = "";
                }
                textView.setText(bankName);
            }
            TextView textView2 = this.gmzPK;
            if (textView2 != null) {
                Resources resources = this.itemView.getContext().getResources();
                if (cJRRefundAccountDetail == null || (maskedAccountNumber2 = cJRRefundAccountDetail.getMaskedAccountNumber()) == null) {
                    maskedAccountNumber2 = "";
                }
                textView2.setText(resources.getString(R.string.money_transfer_acc_no_with_placeholder_without_bold, maskedAccountNumber2));
            }
            if (TextUtils.isEmpty(cJRRefundAccountDetail != null ? cJRRefundAccountDetail.getAssetId() : null)) {
                RadioButton radioButton = this.xINpNt2d;
                if (radioButton != null) {
                    radioButton.setChecked(false);
                }
            } else {
                RadioButton radioButton2 = this.xINpNt2d;
                if (radioButton2 != null) {
                    radioButton2.setChecked(true);
                }
            }
            try {
                TextView textView3 = this.gmzPK;
                if (textView3 != null) {
                    Resources resources2 = this.itemView.getContext().getResources();
                    XR9Xco xR9Xco = this.fdmP9GD;
                    if (cJRRefundAccountDetail != null && (maskedAccountNumber = cJRRefundAccountDetail.getMaskedAccountNumber()) != null) {
                        str = maskedAccountNumber;
                    }
                    textView3.setText(resources2.getString(R.string.money_transfer_acc_no_with_placeholder_without_bold, xR9Xco.qLLw0g(str)));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            View view = this.itemView;
            final XR9Xco xR9Xco2 = this.fdmP9GD;
            view.setOnClickListener(new View.OnClickListener() { // from class: Ud.Jg4Z0Io9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XR9Xco.MY3jR.sMxPLer(this.njNibPNp, xR9Xco2, i10, view2);
                }
            });
        }
    }

    public XR9Xco(ArrayList arrayList, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.njNibPNp = arrayList;
        this.vo5p9AUA = fragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.njNibPNp;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final void mTWLV(ArrayList bankList) {
        Intrinsics.checkNotNullParameter(bankList, "bankList");
        this.njNibPNp = bankList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList arrayList = this.njNibPNp;
        if (arrayList != null) {
            holder.bsO5Vo((CJRRefundAccountDetail) arrayList.get(i10), i10);
        }
    }

    public final String qLLw0g(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if ((str != null ? str.length() : 0) <= 4) {
            return str;
        }
        int length = str != null ? str.length() : 0;
        StringBuilder sb2 = new StringBuilder();
        int i10 = length - 4;
        int i11 = 1;
        if (1 <= i10) {
            while (true) {
                sb2.append("X");
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        if (str != null) {
            strSubstring = str.substring(str.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.refund_account_list_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final Fragment zPJpxWz() {
        return this.vo5p9AUA;
    }
}
