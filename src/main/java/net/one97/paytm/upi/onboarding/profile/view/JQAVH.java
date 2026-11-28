package net.one97.paytm.upi.onboarding.profile.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class JQAVH extends RecyclerView.GU39Hcg {
    public final Context njNibPNp;
    public final Zn.Lx1jI vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public final ConstraintLayout fdmP9GD;
        public final TextView gmzPK;
        public final RadioButton njNibPNp;
        public final TextView vo5p9AUA;
        public final ImageView xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements View.OnClickListener {
            public final /* synthetic */ int njNibPNp;

            public AAnYcst(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Gyx10a.sVizei(JQAVH.this.njNibPNp)) {
                    JQAVH.this.vo5p9AUA.ceTXybVl(this.njNibPNp, true);
                    JQAVH.this.vo5p9AUA.ceTXybVl(this.njNibPNp, false);
                } else {
                    MY3jR.this.njNibPNp.setChecked(false);
                    Toast.makeText(JQAVH.this.njNibPNp, JQAVH.this.njNibPNp.getResources().getString(net.one97.paytm.upi.Gyx10a.no_internet), 0).show();
                }
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.view.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC2057MY3jR implements View.OnClickListener {
            public final /* synthetic */ int njNibPNp;

            public ViewOnClickListenerC2057MY3jR(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Gyx10a.sVizei(JQAVH.this.njNibPNp)) {
                    JQAVH.this.vo5p9AUA.ceTXybVl(this.njNibPNp, true);
                    JQAVH.this.vo5p9AUA.ceTXybVl(this.njNibPNp, false);
                } else {
                    MY3jR.this.njNibPNp.setChecked(false);
                    Toast.makeText(JQAVH.this.njNibPNp, JQAVH.this.njNibPNp.getResources().getString(net.one97.paytm.upi.Gyx10a.no_internet), 0).show();
                }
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
                JQAVH.this.vo5p9AUA.nyeBEo(this.njNibPNp);
            }
        }

        public MY3jR(View view) {
            super(view);
            this.njNibPNp = (RadioButton) view.findViewById(net.one97.paytm.upi.Bv3FS.rb_bank);
            this.vo5p9AUA = (TextView) view.findViewById(net.one97.paytm.upi.Bv3FS.tv_bank_name);
            this.gmzPK = (TextView) view.findViewById(net.one97.paytm.upi.Bv3FS.tv_account_number);
            this.zYD7SXW6 = (TextView) view.findViewById(net.one97.paytm.upi.Bv3FS.tv_primary_account);
            this.xINpNt2d = (ImageView) view.findViewById(net.one97.paytm.upi.Bv3FS.iv_info);
            this.fdmP9GD = (ConstraintLayout) view.findViewById(net.one97.paytm.upi.Bv3FS.root_layout);
        }

        public void bsO5Vo(boolean z10, String str, String str2, int i10) {
            if (z10) {
                this.vo5p9AUA.setTypeface(Typeface.create("sans-serif-medium", 0));
                this.zYD7SXW6.setVisibility(0);
                this.njNibPNp.setChecked(true);
            } else {
                this.vo5p9AUA.setTypeface(Typeface.create("sans-serif", 0));
                this.zYD7SXW6.setVisibility(8);
                this.njNibPNp.setChecked(false);
            }
            this.vo5p9AUA.setText(str);
            this.gmzPK.setText(JQAVH.this.njNibPNp.getString(net.one97.paytm.upi.Gyx10a.upi_account_number, ZTkvew3.wZvYQ(str2)));
            this.njNibPNp.setOnClickListener(new ViewOnClickListenerC2057MY3jR(i10));
            this.fdmP9GD.setOnClickListener(new AAnYcst(i10));
            this.xINpNt2d.setOnClickListener(new RFQ3AA8(i10));
        }
    }

    public JQAVH(Context context, Zn.Lx1jI lx1jI) {
        this.njNibPNp = context;
        this.vo5p9AUA = lx1jI;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.ivfTYNl();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new MY3jR(LayoutInflater.from(viewGroup.getContext()).inflate(SFMiYa.layout_item_linked_account, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR mY3jR, int i10) {
        this.vo5p9AUA.fIz14cTt(i10, mY3jR);
    }
}
