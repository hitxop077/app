package p599tj;

import Hj.NUIvmoc;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import p363lp.GU39Hcg;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final List gmzPK;
    public final Context njNibPNp;
    public final InterfaceC2265MY3jR vo5p9AUA;
    public final ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR fdmP9GD;
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final RelativeLayout xINpNt2d;
        public final CheckBox zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(MY3jR mY3jR, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.fdmP9GD = mY3jR;
            this.zYD7SXW6 = (CheckBox) itemView.findViewById(N1vNRFSd.ckb_bank_select);
            this.njNibPNp = (TextView) itemView.findViewById(N1vNRFSd.tv_acc_no);
            this.gmzPK = (TextView) itemView.findViewById(N1vNRFSd.tv_account_type);
            this.vo5p9AUA = (TextView) itemView.findViewById(N1vNRFSd.tv_branch_address);
            this.xINpNt2d = (RelativeLayout) itemView.findViewById(N1vNRFSd.rl_parent_container);
        }

        public static final void c1pvtY(MY3jR mY3jR, UpiSinglePspBankAccount upiSinglePspBankAccount, CompoundButton compoundButton, boolean z10) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            if (z10) {
                ArrayList arrayList = mY3jR.zYD7SXW6;
                String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
                arrayList.add(derivedAccRefId != null ? derivedAccRefId : "");
                mY3jR.vo5p9AUA.dJso1(mY3jR.zYD7SXW6);
                return;
            }
            ArrayList arrayList2 = mY3jR.zYD7SXW6;
            String derivedAccRefId2 = upiSinglePspBankAccount.getDerivedAccRefId();
            arrayList2.remove(derivedAccRefId2 != null ? derivedAccRefId2 : "");
            mY3jR.vo5p9AUA.dJso1(mY3jR.zYD7SXW6);
        }

        public static final void eImdmIyv(AAnYcst aAnYcst, View view) {
            CheckBox checkBox = aAnYcst.zYD7SXW6;
            checkBox.setChecked(!checkBox.isChecked());
        }

        public final void sMxPLer(final UpiSinglePspBankAccount upiPluginBankAccount) {
            Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
            this.zYD7SXW6.setChecked(true);
            ArrayList arrayList = this.fdmP9GD.zYD7SXW6;
            String derivedAccRefId = upiPluginBankAccount.getDerivedAccRefId();
            if (derivedAccRefId == null) {
                derivedAccRefId = "";
            }
            arrayList.add(derivedAccRefId);
            this.fdmP9GD.vo5p9AUA.dJso1(this.fdmP9GD.zYD7SXW6);
            TextView textView = this.njNibPNp;
            String string = this.fdmP9GD.njNibPNp.getString(GU39Hcg.upi_acc_no_prefix);
            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
            String maskedAccountNumber = upiPluginBankAccount.getMaskedAccountNumber();
            if (maskedAccountNumber == null) {
                maskedAccountNumber = "";
            }
            textView.setText(string + gyx10a.rrOpSI(maskedAccountNumber));
            this.vo5p9AUA.setText(upiPluginBankAccount.getBranchAddress());
            NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
            String accountType = upiPluginBankAccount.getAccountType();
            this.gmzPK.setText(nUIvmoc.yxejkub(accountType != null ? accountType : "").getNameDisplayStringId());
            CheckBox checkBox = this.zYD7SXW6;
            final MY3jR mY3jR = this.fdmP9GD;
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: tj.AAnYcst
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    MY3jR.AAnYcst.c1pvtY(mY3jR, upiPluginBankAccount, compoundButton, z10);
                }
            });
            this.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: tj.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.AAnYcst.eImdmIyv(this.njNibPNp, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: tj.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2265MY3jR {
        void dJso1(ArrayList arrayList);
    }

    public MY3jR(Context mContext, InterfaceC2265MY3jR listener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = mContext;
        this.vo5p9AUA = listener;
        this.gmzPK = new ArrayList();
        this.zYD7SXW6 = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.sMxPLer((UpiSinglePspBankAccount) this.gmzPK.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(XbU7b.item_upi_plugin_choose_bank_account, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AAnYcst(this, viewInflate);
    }
}
