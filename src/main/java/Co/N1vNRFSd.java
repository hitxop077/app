package Co;

import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class N1vNRFSd extends RecyclerView.GU39Hcg {
    public String fdmP9GD;
    public final String njNibPNp;
    public List vo5p9AUA;
    public String vskcqLTQ;
    public MY3jR xINpNt2d;
    public int gmzPK = -1;
    public boolean zYD7SXW6 = true;
    public boolean pz7TsV = false;
    public boolean dNE3s = false;
    public double i2VlO = 0.0d;
    public boolean zigsCJW = true;
    public boolean ca3iT = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ implements View.OnClickListener {
        public final RadioButton fdmP9GD;
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final ImageView vskcqLTQ;
        public final View xINpNt2d;
        public final View zYD7SXW6;

        public AAnYcst(View view) {
            super(view);
            this.fdmP9GD = (RadioButton) view.findViewById(Bv3FS.radio_button);
            this.zYD7SXW6 = view.findViewById(Bv3FS.item_rl_root);
            this.njNibPNp = (TextView) view.findViewById(Bv3FS.source_name);
            this.vo5p9AUA = (TextView) view.findViewById(Bv3FS.check_balance_tv);
            this.xINpNt2d = view.findViewById(Bv3FS.upi_paytm_loader);
            this.vskcqLTQ = (ImageView) view.findViewById(Bv3FS.bankImage);
            this.gmzPK = (TextView) view.findViewById(Bv3FS.erro_limit_mssg);
            wtGiK9b();
        }

        public final /* synthetic */ void fk0tr(CompoundButton compoundButton, boolean z10) {
            if (this.fdmP9GD.isPressed() && z10) {
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                n1vNRFSd.vskcqLTQ = ((UpiSinglePspBankAccount) n1vNRFSd.vo5p9AUA.get(getAdapterPosition())).getDerivedAccRefId();
                N1vNRFSd.this.xINpNt2d.t6vEnjR((UpiSinglePspBankAccount) N1vNRFSd.this.vo5p9AUA.get(getAdapterPosition()));
                N1vNRFSd.this.notifyDataSetChanged();
            }
        }

        public final /* synthetic */ void jdF33N(View view) {
            this.fdmP9GD.setChecked(true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            Context context = view.getContext();
            if (N1vNRFSd.this.xINpNt2d == null || adapterPosition == -1 || view.getId() != Bv3FS.check_balance_tv) {
                return;
            }
            if (!p497q7.LNd998w.dhljW(context)) {
                Toast.makeText(context, context.getResources().getString(Gyx10a.no_internet), 0).show();
                return;
            }
            if (N1vNRFSd.this.vo5p9AUA == null || N1vNRFSd.this.xINpNt2d == null) {
                return;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) N1vNRFSd.this.vo5p9AUA.get(adapterPosition);
            if (this.vo5p9AUA.getText().toString().equalsIgnoreCase(context.getString(Gyx10a.check_balance))) {
                N1vNRFSd.this.gmzPK = adapterPosition;
                N1vNRFSd.this.xINpNt2d.lRish(upiSinglePspBankAccount, adapterPosition);
            } else if (this.vo5p9AUA.getText().toString().equalsIgnoreCase(context.getString(Gyx10a.set_upi_pin))) {
                N1vNRFSd.this.xINpNt2d.jbJcSKo(upiSinglePspBankAccount);
            }
        }

        public void wtGiK9b() {
            this.vo5p9AUA.setOnClickListener(this);
            this.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: Co.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.jdF33N(view);
                }
            });
            this.fdmP9GD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Co.W7Cnq5
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    this.njNibPNp.fk0tr(compoundButton, z10);
                }
            });
        }

        public final void z3luKc(Boolean bool) {
            if (bool.booleanValue()) {
                this.zYD7SXW6.setEnabled(true);
                this.zYD7SXW6.setAlpha(1.0f);
                this.fdmP9GD.setEnabled(true);
                this.vo5p9AUA.setVisibility(0);
                this.gmzPK.setVisibility(8);
                wtGiK9b();
                return;
            }
            this.zYD7SXW6.setEnabled(false);
            this.zYD7SXW6.setAlpha(0.5f);
            this.fdmP9GD.setChecked(false);
            this.fdmP9GD.setEnabled(false);
            if (N1vNRFSd.this.rJCQt16()) {
                TextView textView = this.gmzPK;
                textView.setText(textView.getContext().getString(Gyx10a.ipo_max_default_value_error));
                this.gmzPK.setVisibility(0);
            } else {
                this.gmzPK.setVisibility(8);
            }
            this.njNibPNp.setTypeface(Typeface.create("sans-serif", 0));
            this.vo5p9AUA.setVisibility(8);
            this.fdmP9GD.setOnClickListener(null);
            this.fdmP9GD.setOnCheckedChangeListener(null);
            this.vo5p9AUA.setOnClickListener(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void jbJcSKo(UpiSinglePspBankAccount upiSinglePspBankAccount);

        void lRish(UpiSinglePspBankAccount upiSinglePspBankAccount, int i10);

        void t6vEnjR(UpiSinglePspBankAccount upiSinglePspBankAccount);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final ImageView vo5p9AUA;

        public RFQ3AA8(View view) {
            super(view);
            this.vo5p9AUA = (ImageView) view.findViewById(Bv3FS.bankImage);
            this.njNibPNp = (TextView) view.findViewById(Bv3FS.source_name);
            this.gmzPK = (TextView) view.findViewById(Bv3FS.errorMessage);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bsO5Vo(UpiSinglePspBankAccount upiSinglePspBankAccount) {
            if (N1vNRFSd.this.njNibPNp.equalsIgnoreCase("ASBA")) {
                this.gmzPK.setText(Gyx10a.not_supported_for_ipo_payments);
            } else {
                this.gmzPK.setText(Gyx10a.not_supported_for_scheduled_payments);
            }
            Context context = this.itemView.getContext();
            ZTkvew3.pXVfQS(this.vo5p9AUA, upiSinglePspBankAccount, context, "TPAP_UPI", "/Automatic_Payment_create_bottomsheet");
            String strUTIfLNK0 = ZTkvew3.uTIfLNK0(upiSinglePspBankAccount.getBank(), "");
            TextView textView = this.njNibPNp;
            if (strUTIfLNK0.length() == 0) {
                strUTIfLNK0 = context.getString(Gyx10a.money_tranfer_balance_paytm_bank_string);
            }
            textView.setText(strUTIfLNK0);
            if (N1vNRFSd.this.pz7TsV) {
                if (N1vNRFSd.this.rtsRj()) {
                    this.gmzPK.setVisibility(0);
                } else {
                    this.gmzPK.setVisibility(8);
                }
            }
        }
    }

    public N1vNRFSd(String str) {
        this.njNibPNp = str;
    }

    public void bsO5Vo(String str) {
        int i10 = this.gmzPK;
        if (i10 != -1) {
            this.fdmP9GD = str;
            notifyItemChanged(i10);
        }
    }

    public void c1pvtY(boolean z10) {
        this.zigsCJW = z10;
    }

    public void eImdmIyv(boolean z10) {
        this.pz7TsV = z10;
    }

    public void eTQUrp(MY3jR mY3jR) {
        this.xINpNt2d = mY3jR;
    }

    public void fk0tr(List list) {
        this.vo5p9AUA = list;
        notifyDataSetChanged();
    }

    public void gA0EO(UpiSinglePspBankAccount upiSinglePspBankAccount, AAnYcst aAnYcst) {
        Context context = aAnYcst.vo5p9AUA.getContext();
        aAnYcst.vo5p9AUA.setText(context.getString(Gyx10a.check_balance));
        aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_00b9f5));
        aAnYcst.vo5p9AUA.setVisibility(0);
        if (upiSinglePspBankAccount != null && upiSinglePspBankAccount.getDerivedAccRefId() != null && upiSinglePspBankAccount.getPspLinkedAccount() != null) {
            if (!upiSinglePspBankAccount.getPspLinkedAccount().isMpinSet()) {
                SFMiYa.eLbhX59K((LottieAnimationView) aAnYcst.xINpNt2d);
                aAnYcst.vo5p9AUA.setText(context.getString(Gyx10a.set_upi_pin));
            }
            String strUTIfLNK0 = ZTkvew3.uTIfLNK0(upiSinglePspBankAccount.getBank(), "");
            TextView textView = aAnYcst.njNibPNp;
            if (strUTIfLNK0.length() == 0) {
                strUTIfLNK0 = context.getString(Gyx10a.money_tranfer_balance_paytm_bank_string);
            }
            textView.setText(strUTIfLNK0);
        }
        sMxPLer(aAnYcst.vskcqLTQ, upiSinglePspBankAccount);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.vo5p9AUA;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        ArrayList<String> bankAccountFeatureList = ((UpiSinglePspBankAccount) this.vo5p9AUA.get(i10)).getPspLinkedAccount().getBankAccountFeatureList();
        if (this.njNibPNp.equalsIgnoreCase("ASBA") && ((UpiSinglePspBankAccount) this.vo5p9AUA.get(i10)).getPspLinkedAccount().isAsbaEnabled().booleanValue()) {
            return 1;
        }
        return (bankAccountFeatureList == null || !bankAccountFeatureList.contains(this.njNibPNp)) ? 0 : 1;
    }

    public void jAM6dcNA() {
        this.zYD7SXW6 = false;
        notifyItemChanged(this.gmzPK);
    }

    public void jdF33N(AAnYcst aAnYcst, boolean z10) {
        if (z10) {
            if (aAnYcst == null || aAnYcst.xINpNt2d == null) {
                return;
            }
            aAnYcst.vo5p9AUA.setVisibility(8);
            SFMiYa.aXYSYCVY((LottieAnimationView) aAnYcst.xINpNt2d);
            return;
        }
        if (aAnYcst == null || aAnYcst.xINpNt2d == null) {
            return;
        }
        aAnYcst.vo5p9AUA.setVisibility(0);
        SFMiYa.eLbhX59K((LottieAnimationView) aAnYcst.xINpNt2d);
    }

    public void mK94T(boolean z10) {
        this.dNE3s = z10;
    }

    public void n84TFkA9(double d10) {
        this.i2VlO = d10;
    }

    public void nyeBEo(boolean z10) {
        this.ca3iT = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        if (!(gMtmhHQ instanceof AAnYcst)) {
            if (gMtmhHQ instanceof RFQ3AA8) {
                ((RFQ3AA8) gMtmhHQ).bsO5Vo((UpiSinglePspBankAccount) this.vo5p9AUA.get(i10));
                return;
            }
            return;
        }
        AAnYcst aAnYcst = (AAnYcst) gMtmhHQ;
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) this.vo5p9AUA.get(i10);
        if (upiSinglePspBankAccount != null) {
            gA0EO(upiSinglePspBankAccount, aAnYcst);
        }
        Context context = aAnYcst.njNibPNp.getContext();
        if (upiSinglePspBankAccount == null || !Objects.equals(upiSinglePspBankAccount.getDerivedAccRefId(), this.vskcqLTQ)) {
            aAnYcst.fdmP9GD.setChecked(false);
            if (aAnYcst.vo5p9AUA.getText().toString().equalsIgnoreCase(context.getString(Gyx10a.check_balance)) || aAnYcst.vo5p9AUA.getText().toString().equalsIgnoreCase(context.getString(Gyx10a.set_upi_pin))) {
                aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_00b9f5));
            } else {
                aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_666666));
            }
            aAnYcst.njNibPNp.setTypeface(Typeface.create("sans-serif", 0));
        } else {
            aAnYcst.fdmP9GD.setChecked(true);
            if (aAnYcst.vo5p9AUA.getText().toString().equalsIgnoreCase(context.getString(Gyx10a.check_balance)) || aAnYcst.vo5p9AUA.getText().toString().equalsIgnoreCase(context.getString(Gyx10a.set_upi_pin))) {
                aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_00b9f5));
            } else {
                aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_222222));
            }
            aAnYcst.njNibPNp.setTypeface(Typeface.create("sans-serif", 1));
        }
        if (i10 == this.gmzPK) {
            if (this.zYD7SXW6) {
                jdF33N(aAnYcst, true);
            } else {
                jdF33N(aAnYcst, false);
                if (TextUtils.isEmpty(this.fdmP9GD)) {
                    aAnYcst.vo5p9AUA.setText(context.getString(Gyx10a.check_balance));
                    aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_00b9f5));
                } else {
                    aAnYcst.vo5p9AUA.setText(this.fdmP9GD);
                    aAnYcst.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, HicDZW.color_666666));
                    this.fdmP9GD = "";
                }
            }
        }
        aAnYcst.z3luKc(Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        return i10 == 1 ? new AAnYcst(layoutInflaterFrom.inflate(net.one97.paytm.upi.SFMiYa.mandate_account_bottom_sheet_item_view, viewGroup, false)) : new RFQ3AA8(layoutInflaterFrom.inflate(net.one97.paytm.upi.SFMiYa.mandate_unsupported_type_item_view, viewGroup, false));
    }

    public void oyaOvpOs(String str) {
        this.vskcqLTQ = str;
    }

    public boolean rJCQt16() {
        return this.ca3iT;
    }

    public boolean rtsRj() {
        return this.zigsCJW;
    }

    public final void sMxPLer(ImageView imageView, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        ZTkvew3.pXVfQS(imageView, upiSinglePspBankAccount, imageView.getContext(), "TPAP_UPI", "/Automatic_Payment_create_bottomsheet");
    }

    public void wtGiK9b() {
        this.zYD7SXW6 = true;
        notifyItemChanged(this.gmzPK);
    }
}
