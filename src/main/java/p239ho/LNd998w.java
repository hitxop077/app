package p239ho;

import Hj.AXWzg4r;
import Zj.Lx1jI;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.UpiPluginSwipeRevealLayout;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.SFMiYa;
import p177fo.RFQ3AA8;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LNd998w extends RecyclerView.GU39Hcg {
    public final Context gmzPK;
    public final Lx1jI njNibPNp;
    public final RFQ3AA8 vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public final UpiPluginSwipeRevealLayout dNE3s;
        public final TextView fdmP9GD;
        public final TextView gmzPK;
        public final RelativeLayout i2VlO;
        public final TextView njNibPNp;
        public final ImageView pz7TsV;
        public final TextView vo5p9AUA;
        public final ImageView vskcqLTQ;
        public final TextView xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements View.OnClickListener {
            public final /* synthetic */ int njNibPNp;

            public AAnYcst(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LNd998w.this.vo5p9AUA.onItemClicked(this.njNibPNp);
            }
        }

        /* JADX INFO: renamed from: ho.LNd998w$MY3jR$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC1401LNd998w implements View.OnClickListener {
            public final /* synthetic */ int njNibPNp;

            public ViewOnClickListenerC1401LNd998w(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LNd998w.this.njNibPNp.ivfTYNl("" + MY3jR.this.getAdapterPosition());
                if (Gyx10a.sVizei(LNd998w.this.gmzPK)) {
                    LNd998w.this.vo5p9AUA.oyaOvpOs(this.njNibPNp);
                } else {
                    IMpOqqn.rjljd6i(LNd998w.this.gmzPK, LNd998w.this.gmzPK.getString(net.one97.paytm.upi.Gyx10a.no_connection), LNd998w.this.gmzPK.getResources().getString(net.one97.paytm.upi.Gyx10a.no_internet));
                }
            }
        }

        /* JADX INFO: renamed from: ho.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC1402MY3jR implements View.OnClickListener {
            public final /* synthetic */ boolean njNibPNp;
            public final /* synthetic */ int vo5p9AUA;

            public ViewOnClickListenerC1402MY3jR(boolean z10, int i10) {
                this.njNibPNp = z10;
                this.vo5p9AUA = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LNd998w.this.gmzPK.getString(net.one97.paytm.upi.Gyx10a.check_balance).equalsIgnoreCase(MY3jR.this.gmzPK.getText().toString()) || LNd998w.this.gmzPK.getString(net.one97.paytm.upi.Gyx10a.upi_set_mpin).equalsIgnoreCase(MY3jR.this.gmzPK.getText().toString())) {
                    if (!Gyx10a.sVizei(LNd998w.this.gmzPK)) {
                        IMpOqqn.rjljd6i(LNd998w.this.gmzPK, LNd998w.this.gmzPK.getResources().getString(net.one97.paytm.upi.Gyx10a.no_connection), LNd998w.this.gmzPK.getResources().getString(net.one97.paytm.upi.Gyx10a.no_internet));
                        return;
                    }
                    if (this.njNibPNp) {
                        LNd998w.this.vo5p9AUA.bsO5Vo(this.vo5p9AUA);
                        Qq2TyU2J.aXYSYCVY(LNd998w.this.gmzPK, "upi_onb_v1", "set_mpin_clicked", MY3jR.this.njNibPNp.getText().toString(), "", "", "/upi_profile", "paytm");
                    } else {
                        Qq2TyU2J.aXYSYCVY(LNd998w.this.gmzPK, "paytm_bhim_upi", Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_CHECK_BALANCE, "", "", "", "/bhim-upi/bank-details", "paytm");
                        Qq2TyU2J.aXYSYCVY(LNd998w.this.gmzPK, "upi_onb_v1", Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_CHECK_BALANCE, MY3jR.this.njNibPNp.getText().toString(), "", "", "/upi_profile", "paytm");
                        LNd998w.this.vo5p9AUA.n84TFkA9(this.vo5p9AUA, MY3jR.this);
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd implements View.OnClickListener {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public N1vNRFSd(String str, String str2) {
                this.njNibPNp = str;
                this.vo5p9AUA = str2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ZTkvew3.eszJ2B0a(this.njNibPNp, this.vo5p9AUA, ((AppCompatActivity) LNd998w.this.gmzPK).getSupportFragmentManager());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements View.OnClickListener {
            public final /* synthetic */ int njNibPNp;

            public RFQ3AA8(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LNd998w.this.njNibPNp.ivfTYNl("" + MY3jR.this.getAdapterPosition());
                LNd998w.this.vo5p9AUA.sMxPLer(this.njNibPNp);
            }
        }

        public MY3jR(View view) {
            super(view);
            this.i2VlO = (RelativeLayout) view.findViewById(Bv3FS.beneficiary_item);
            this.dNE3s = (UpiPluginSwipeRevealLayout) view.findViewById(Bv3FS.swipe_layout_2);
            this.njNibPNp = (TextView) view.findViewById(Bv3FS.bank_name);
            this.vo5p9AUA = (TextView) view.findViewById(Bv3FS.bank_account_no);
            this.gmzPK = (TextView) view.findViewById(Bv3FS.check_balance_tv);
            this.zYD7SXW6 = (TextView) view.findViewById(Bv3FS.default_acc_tv);
            this.xINpNt2d = (TextView) view.findViewById(Bv3FS.make_default_tv);
            this.fdmP9GD = (TextView) view.findViewById(Bv3FS.delete_tv);
            this.vskcqLTQ = (ImageView) view.findViewById(Bv3FS.beneficiary_no_name_icon);
            this.pz7TsV = (ImageView) view.findViewById(Bv3FS.info_icon);
        }

        public void c1pvtY(int i10, boolean z10) {
            if (z10) {
                this.gmzPK.setText(LNd998w.this.gmzPK.getString(net.one97.paytm.upi.Gyx10a.upi_set_mpin));
            } else {
                this.gmzPK.setText(LNd998w.this.gmzPK.getString(net.one97.paytm.upi.Gyx10a.check_balance));
            }
            this.gmzPK.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(LNd998w.this.gmzPK, HicDZW.color_00b9f5));
            this.gmzPK.setOnClickListener(new ViewOnClickListenerC1402MY3jR(z10, i10));
        }

        public void eImdmIyv(int i10) {
            this.fdmP9GD.setOnClickListener(new RFQ3AA8(i10));
        }

        public void eTQUrp(int i10) {
            this.xINpNt2d.setOnClickListener(new ViewOnClickListenerC1401LNd998w(i10));
        }

        public void fk0tr(String str, String str2) {
            this.pz7TsV.setVisibility(0);
            this.gmzPK.setText(LNd998w.this.gmzPK.getString(net.one97.paytm.upi.Gyx10a.upi_new_balance, VVpVRy.ceTXybVl(str2)));
            this.gmzPK.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(LNd998w.this.gmzPK, HicDZW.color_222222));
            this.pz7TsV.setOnClickListener(new N1vNRFSd(str, str2));
        }

        public void jdF33N(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.vskcqLTQ.getContext()).bJd1xA("TPAP_UPI", "/upi_profile").pIeOLUO0(str);
            int i10 = net.one97.paytm.upi.Lx1jI.ic_mt_default_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(this.vskcqLTQ);
        }

        public void mK94T(int i10) {
            this.i2VlO.setOnClickListener(new AAnYcst(i10));
        }

        public void nyeBEo(String str, String str2) {
            AXWzg4r.MY3jR mY3jREszJ2B0a = AXWzg4r.eszJ2B0a(str2);
            if (LNd998w.this.zYD7SXW6 == null || !LNd998w.this.zYD7SXW6.equalsIgnoreCase("UpiLanding")) {
                this.vo5p9AUA.setText(LNd998w.this.gmzPK.getString(mY3jREszJ2B0a.getAccDisplayStringId(), ZTkvew3.kOOHmYh(str)));
            } else {
                this.vo5p9AUA.setText(ZTkvew3.mK94T(LNd998w.this.gmzPK, this.njNibPNp.getText().toString(), str, ZTkvew3.MY3jR.BANK_ACC_NO));
            }
        }

        public void setBankName(String str) {
            this.njNibPNp.setText(str);
        }

        public void wtGiK9b(boolean z10) {
            if (z10) {
                this.zYD7SXW6.setVisibility(0);
                this.xINpNt2d.setVisibility(8);
            } else {
                this.zYD7SXW6.setVisibility(8);
                this.xINpNt2d.setVisibility(0);
            }
        }

        public void z3luKc(boolean z10) {
            if (z10) {
                return;
            }
            this.fdmP9GD.setVisibility(8);
            this.xINpNt2d.setVisibility(8);
        }
    }

    public LNd998w(RFQ3AA8 rfq3aa8, Context context, String str) {
        Lx1jI lx1jI = new Lx1jI();
        this.njNibPNp = lx1jI;
        this.vo5p9AUA = rfq3aa8;
        this.gmzPK = context;
        lx1jI.oZ7qYn(true);
        this.zYD7SXW6 = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.ivfTYNl();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new MY3jR(LayoutInflater.from(this.gmzPK).inflate(SFMiYa.upi_linked_account_list_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR mY3jR, int i10) {
        this.njNibPNp.zDWsfFRp(mY3jR.dNE3s, "" + mY3jR.getAdapterPosition());
        mY3jR.setIsRecyclable(false);
        this.vo5p9AUA.c1pvtY(i10, mY3jR);
    }
}
