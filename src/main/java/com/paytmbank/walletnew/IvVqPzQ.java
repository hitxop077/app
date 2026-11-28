package com.paytmbank.walletnew;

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
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class IvVqPzQ extends RecyclerView.GU39Hcg {
    public View gmzPK;
    public final Context njNibPNp;
    public final L3Buo3 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ implements HlbLQNsM {
        public final ImageView gmzPK;
        public final RadioButton njNibPNp;
        public final WalletRoboTextView vo5p9AUA;
        public final TextView xINpNt2d;
        public final LinearLayout zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements View.OnClickListener {
            public final /* synthetic */ IvVqPzQ njNibPNp;

            public AAnYcst(IvVqPzQ ivVqPzQ) {
                this.njNibPNp = ivVqPzQ;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MY3jR mY3jR = MY3jR.this;
                IvVqPzQ.this.vo5p9AUA.a(mY3jR.getAdapterPosition());
            }
        }

        /* JADX INFO: renamed from: com.paytmbank.walletnew.IvVqPzQ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC1283MY3jR implements View.OnClickListener {
            public final /* synthetic */ IvVqPzQ njNibPNp;
            public final /* synthetic */ View vo5p9AUA;

            public ViewOnClickListenerC1283MY3jR(IvVqPzQ ivVqPzQ, View view) {
                this.njNibPNp = ivVqPzQ;
                this.vo5p9AUA = view;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                View view2 = IvVqPzQ.this.gmzPK;
                if (view2 != null) {
                    view2.findViewById(IN53Wicu.ll_proceed_securely).setVisibility(8);
                    IvVqPzQ.this.gmzPK.findViewById(IN53Wicu.checkIcon).setVisibility(8);
                    IvVqPzQ.this.gmzPK.findViewById(IN53Wicu.tv_msg).setVisibility(8);
                    ((WalletRoboTextView) IvVqPzQ.this.gmzPK.findViewById(IN53Wicu.tv_bank_name)).setFontType(2);
                }
                this.vo5p9AUA.findViewById(IN53Wicu.ll_proceed_securely).setVisibility(0);
                this.vo5p9AUA.findViewById(IN53Wicu.checkIcon).setVisibility(0);
                int adapterPosition = MY3jR.this.getAdapterPosition();
                if (!IvVqPzQ.this.vo5p9AUA.uYRSwDm(adapterPosition) || TextUtils.isEmpty(IvVqPzQ.this.vo5p9AUA.dUI84(adapterPosition))) {
                    this.vo5p9AUA.findViewById(IN53Wicu.tv_msg).setVisibility(8);
                } else {
                    View view3 = this.vo5p9AUA;
                    int i10 = IN53Wicu.tv_msg;
                    view3.findViewById(i10).setVisibility(0);
                    ((TextView) this.vo5p9AUA.findViewById(i10)).setText(IvVqPzQ.this.vo5p9AUA.dUI84(adapterPosition));
                }
                ((WalletRoboTextView) this.vo5p9AUA.findViewById(IN53Wicu.tv_bank_name)).setFontType(4);
                IvVqPzQ.this.gmzPK = this.vo5p9AUA;
            }
        }

        public MY3jR(View view) {
            super(view);
            this.njNibPNp = (RadioButton) view.findViewById(IN53Wicu.rb_bank_select);
            this.vo5p9AUA = (WalletRoboTextView) view.findViewById(IN53Wicu.tv_bank_name);
            this.gmzPK = (ImageView) view.findViewById(IN53Wicu.iv_bank_icon);
            this.xINpNt2d = (TextView) view.findViewById(IN53Wicu.tv_msg);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(IN53Wicu.ll_proceed_securely);
            this.zYD7SXW6 = linearLayout;
            view.setOnClickListener(new ViewOnClickListenerC1283MY3jR(IvVqPzQ.this, view));
            linearLayout.setOnClickListener(new AAnYcst(IvVqPzQ.this));
        }

        @Override // com.paytmbank.walletnew.HlbLQNsM
        public void a(String str, String str2) {
            this.vo5p9AUA.setText(str2);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(IvVqPzQ.this.njNibPNp).pIeOLUO0(str);
            int i10 = VxC6IxVA.am_ic_paytm_payments_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(this.gmzPK);
        }
    }

    public IvVqPzQ(Context context, L3Buo3 l3Buo3) {
        this.njNibPNp = context;
        this.vo5p9AUA = l3Buo3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR mY3jR, int i10) {
        this.vo5p9AUA.zDWsfFRp(i10, mY3jR);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new MY3jR(LayoutInflater.from(viewGroup.getContext()).inflate(UpCEL.uam_item_source_nb, viewGroup, false));
    }
}
