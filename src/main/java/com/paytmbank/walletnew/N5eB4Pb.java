package com.paytmbank.walletnew;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyCardView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.common.view.AddMoneySourceFragment;
import com.paytmbank.walletnew.walletaddmoney.addmoneysource.wallet.view.SourceWalletFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N5eB4Pb extends RecyclerView.GU39Hcg {
    public final VvllXs gmzPK;
    public final Context njNibPNp;
    public final Fragment vo5p9AUA;
    public final boolean xINpNt2d;
    public final int zYD7SXW6;

    public N5eB4Pb(Fragment fragment, VvllXs vvllXs, int i10, boolean z10) {
        this.njNibPNp = fragment.getActivity();
        this.vo5p9AUA = fragment;
        this.gmzPK = vvllXs;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.eLbhX59K();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new MY3jR(((LayoutInflater) this.njNibPNp.getSystemService("layout_inflater")).inflate(UpCEL.uam_source_card_item, (ViewGroup) null));
    }

    public final void q1ORKN(int i10) {
        Fragment fragment = this.vo5p9AUA;
        if (fragment == null || !fragment.isAdded()) {
            return;
        }
        Fragment fragment2 = this.vo5p9AUA;
        if (fragment2 instanceof AddMoneySourceFragment) {
            ((AddMoneySourceFragment) fragment2).sendPaymentOptionGaEvent(i10);
        }
    }

    public final String qLLw0g() {
        Fragment fragment = this.vo5p9AUA;
        if (fragment == null || !fragment.isAdded()) {
            return "";
        }
        Fragment fragment2 = this.vo5p9AUA;
        return fragment2 instanceof AddMoneySourceFragment ? ((AddMoneySourceFragment) fragment2).getMerchantId() : "";
    }

    public final double rjljd6i() {
        try {
            Fragment fragment = this.vo5p9AUA;
            if (fragment == null || !fragment.isAdded()) {
                return 0.0d;
            }
            Fragment fragment2 = this.vo5p9AUA;
            if (fragment2 instanceof AddMoneySourceFragment) {
                return ((AddMoneySourceFragment) fragment2).getAmountInDouble();
            }
            return 0.0d;
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR mY3jR, int i10) {
        this.gmzPK.oqgjooY(i10, mY3jR);
    }

    public final void zPJpxWz(int i10) {
        Intent intent = new Intent(AddMoneyConstants.ACTION_PAYMENT_ITEM_SELECTED);
        intent.putExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, i10);
        aedbszp.MY3jR.aXYSYCVY(this.njNibPNp).zDWsfFRp(intent);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ implements D04vrp {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements View.OnClickListener {

            /* JADX INFO: renamed from: com.paytmbank.walletnew.N5eB4Pb$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class ViewOnClickListenerC1285MY3jR implements View.OnClickListener {
                public final /* synthetic */ AlertDialog njNibPNp;

                public ViewOnClickListenerC1285MY3jR(AlertDialog alertDialog) {
                    this.njNibPNp = alertDialog;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.njNibPNp.dismiss();
                }
            }

            public AAnYcst() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Double.compare(N5eB4Pb.this.gmzPK.a(), 0.0d) >= 0) {
                    View viewInflate = LayoutInflater.from(N5eB4Pb.this.njNibPNp).inflate(UpCEL.uam_dialog_p2b_transaction_fee, (ViewGroup) null);
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(N5eB4Pb.this.njNibPNp).create();
                    alertDialogCreate.setView(viewInflate);
                    viewInflate.findViewById(IN53Wicu.iv_close).setOnClickListener(new ViewOnClickListenerC1285MY3jR(alertDialogCreate));
                    ((TextView) viewInflate.findViewById(IN53Wicu.tv_fee_desc)).setText(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_dialog_fee_desc));
                    if (Double.compare(N5eB4Pb.this.gmzPK.u(), 0.0d) > 0) {
                        viewInflate.findViewById(IN53Wicu.ll_amount).setVisibility(0);
                        TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.tv_paytm_balance);
                        Context context = N5eB4Pb.this.njNibPNp;
                        int i10 = KOcix7AQ.uam_rs_amount;
                        textView.setText(String.format(context.getString(i10), N5eB4Pb.this.gmzPK.a() + ""));
                        ((TextView) viewInflate.findViewById(IN53Wicu.tv_transaction_fee)).setText(String.format(N5eB4Pb.this.njNibPNp.getString(i10), N5eB4Pb.this.gmzPK.q() + ""));
                        ((TextView) viewInflate.findViewById(IN53Wicu.tv_available_for_transfer)).setText(String.format(N5eB4Pb.this.njNibPNp.getString(i10), N5eB4Pb.this.gmzPK.f4bPf() + ""));
                    } else {
                        viewInflate.findViewById(IN53Wicu.ll_amount).setVisibility(8);
                    }
                    alertDialogCreate.show();
                }
            }
        }

        /* JADX INFO: renamed from: com.paytmbank.walletnew.N5eB4Pb$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC1286MY3jR implements View.OnClickListener {
            public ViewOnClickListenerC1286MY3jR() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (N5eB4Pb.this.gmzPK.validateOnProceed()) {
                        N5eB4Pb.this.gmzPK.m().handleFDClickedDeeplink(lOwuPvixBgDWa.HLJJRXdA + N5eB4Pb.this.gmzPK.m().getAmountInDouble());
                    }
                } catch (Exception unused) {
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
                int iIntValue = ((Integer) view.getTag()).intValue();
                N5eB4Pb.this.zPJpxWz(this.njNibPNp);
                N5eB4Pb.this.gmzPK.yxejkub(iIntValue);
                N5eB4Pb.this.q1ORKN(this.njNibPNp);
            }
        }

        public MY3jR(View view) {
            super(view);
        }

        @Override // com.paytmbank.walletnew.D04vrp
        public void a(int i10) {
            this.itemView.setTag(Integer.valueOf(i10));
            this.itemView.setOnClickListener(new RFQ3AA8(i10));
        }

        public final /* synthetic */ void bsO5Vo(View view, JL24N4 jl24n4) {
            if (view == null || view.findViewById(n84TFkA9(jl24n4.eLbhX59K())) == null || !view.isAttachedToWindow()) {
                return;
            }
            jdF33N(jl24n4.eLbhX59K());
        }

        public final void eImdmIyv(boolean z10, String str, int i10, int i11) {
            U2 u10 = new U2();
            Bundle bundle = new Bundle();
            bundle.putBoolean("destroy_self", N5eB4Pb.this.xINpNt2d);
            bundle.putDouble("amount", N5eB4Pb.this.rjljd6i());
            bundle.putInt("destinationAddMoney", N5eB4Pb.this.zYD7SXW6);
            bundle.putString("paymentMode", z10 ? "DEBIT_CARD" : "CREDIT_CARD");
            bundle.putString("mid", N5eB4Pb.this.qLLw0g());
            bundle.putInt("item_type", i11);
            u10.setArguments(bundle);
            u10.mEx3H((XVd5q) N5eB4Pb.this.vo5p9AUA);
            Fragment fragment = N5eB4Pb.this.vo5p9AUA;
            if (fragment == null || fragment.getActivity() == null || !N5eB4Pb.this.vo5p9AUA.isAdded()) {
                return;
            }
            N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().rtsRj().n84TFkA9(i10, u10, str).qLLw0g();
        }

        public final String eTQUrp(Ojk7cd ojk7cd) {
            if (ojk7cd == Ojk7cd.DEBIT_CARD) {
                return U2.class.getSimpleName() + ojk7cd.b();
            }
            if (ojk7cd == Ojk7cd.CREDIT_CARD) {
                return U2.class.getSimpleName() + ojk7cd.b();
            }
            if (ojk7cd == Ojk7cd.WALLET) {
                return SourceWalletFragment.class.getSimpleName();
            }
            if (ojk7cd == Ojk7cd.OTHER_BANKS) {
                return EAJDrZif.class.getSimpleName();
            }
            if (ojk7cd == Ojk7cd.NET_BANKING) {
                return AfGFIA.class.getSimpleName();
            }
            if (ojk7cd == Ojk7cd.PPB) {
                return Vaeqw.class.getSimpleName();
            }
            if (ojk7cd == Ojk7cd.PAYMENT_ITEM_TYPE_DC) {
                return U2.class.getSimpleName() + ojk7cd.b();
            }
            if (ojk7cd != Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                return null;
            }
            return U2.class.getSimpleName() + ojk7cd.b();
        }

        @Override // com.paytmbank.walletnew.D04vrp
        public void eszJ2B0a(double d10) {
            ((AddMoneyCardView) this.itemView.findViewById(IN53Wicu.source_card)).setTransactionFee(d10);
        }

        public final void fk0tr(String str, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("destroy_self", N5eB4Pb.this.xINpNt2d);
            bundle.putInt("destinationAddMoney", N5eB4Pb.this.zYD7SXW6);
            bundle.putDouble("amount", N5eB4Pb.this.rjljd6i());
            bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_BALANCE, N5eB4Pb.this.gmzPK.d());
            Vaeqw vaeqw = new Vaeqw();
            vaeqw.setArguments(bundle);
            vaeqw.ekiPo((XVd5q) N5eB4Pb.this.vo5p9AUA);
            Fragment fragment = N5eB4Pb.this.vo5p9AUA;
            if (fragment == null || fragment.getActivity() == null || !N5eB4Pb.this.vo5p9AUA.isAdded()) {
                return;
            }
            N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().rtsRj().n84TFkA9(i10, vaeqw, str).qLLw0g();
        }

        public final void jdF33N(Ojk7cd ojk7cd) {
            String strETQUrp = eTQUrp(ojk7cd);
            int iN84TFkA9 = n84TFkA9(ojk7cd);
            if (ojk7cd == Ojk7cd.BHIM_UPI) {
                if (N5eB4Pb.this.zYD7SXW6 != UEMbFFg.TO_PAYTM_BANK.b()) {
                    if (N5eB4Pb.this.zYD7SXW6 == UEMbFFg.TO_WALLET.b()) {
                        c1pvtY("", "", "", strETQUrp, iN84TFkA9, ojk7cd.b());
                        return;
                    }
                    return;
                }
                String strT = N5eB4Pb.this.gmzPK.t();
                KUMoJVd kUMoJVdAkPTh9t = N5eB4Pb.this.gmzPK.akPTh9t();
                if (TextUtils.isEmpty(strT) || kUMoJVdAkPTh9t == null) {
                    N5eB4Pb.this.gmzPK.b();
                    return;
                } else {
                    c1pvtY(kUMoJVdAkPTh9t.a(), strT, kUMoJVdAkPTh9t.b(), strETQUrp, iN84TFkA9, ojk7cd.b());
                    return;
                }
            }
            if (ojk7cd == Ojk7cd.DEBIT_CARD) {
                eImdmIyv(true, strETQUrp, iN84TFkA9, ojk7cd.b());
                return;
            }
            if (ojk7cd == Ojk7cd.CREDIT_CARD) {
                eImdmIyv(false, strETQUrp, iN84TFkA9, ojk7cd.b());
                return;
            }
            if (ojk7cd == Ojk7cd.WALLET) {
                String strT2 = N5eB4Pb.this.gmzPK.t();
                KUMoJVd kUMoJVdAkPTh9t2 = N5eB4Pb.this.gmzPK.akPTh9t();
                if (TextUtils.isEmpty(strT2) || kUMoJVdAkPTh9t2 == null) {
                    N5eB4Pb.this.gmzPK.b();
                    return;
                } else {
                    wtGiK9b(kUMoJVdAkPTh9t2.a(), strT2, kUMoJVdAkPTh9t2.b(), strETQUrp, iN84TFkA9, ojk7cd.b());
                    return;
                }
            }
            if (ojk7cd == Ojk7cd.OTHER_BANKS) {
                nyeBEo(strETQUrp, iN84TFkA9, ojk7cd.b());
                return;
            }
            if (ojk7cd == Ojk7cd.NET_BANKING) {
                sMxPLer(strETQUrp, iN84TFkA9, ojk7cd.b());
                return;
            }
            if (ojk7cd == Ojk7cd.PPB) {
                fk0tr(strETQUrp, iN84TFkA9, ojk7cd.b());
                return;
            }
            if (ojk7cd != Ojk7cd.PAYMENT_ITEM_TYPE_UPI) {
                if (ojk7cd == Ojk7cd.PAYMENT_ITEM_TYPE_DC) {
                    eImdmIyv(true, strETQUrp, iN84TFkA9, ojk7cd.b());
                    return;
                } else {
                    if (ojk7cd == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                        eImdmIyv(false, strETQUrp, iN84TFkA9, ojk7cd.b());
                        return;
                    }
                    return;
                }
            }
            if (N5eB4Pb.this.zYD7SXW6 != UEMbFFg.TO_PAYTM_BANK.b()) {
                if (N5eB4Pb.this.zYD7SXW6 == UEMbFFg.TO_WALLET.b()) {
                    c1pvtY("", "", "", strETQUrp, iN84TFkA9, ojk7cd.b());
                    return;
                }
                return;
            }
            String strT3 = N5eB4Pb.this.gmzPK.t();
            KUMoJVd kUMoJVdAkPTh9t3 = N5eB4Pb.this.gmzPK.akPTh9t();
            if (TextUtils.isEmpty(strT3) || kUMoJVdAkPTh9t3 == null) {
                N5eB4Pb.this.gmzPK.b();
            } else {
                c1pvtY(kUMoJVdAkPTh9t3.a(), strT3, kUMoJVdAkPTh9t3.b(), strETQUrp, iN84TFkA9, ojk7cd.b());
            }
        }

        public final String mK94T(double d10) {
            String strIvfTYNl = c.eszJ2B0a.ivfTYNl(d10 + "");
            if (strIvfTYNl == null || strIvfTYNl.isEmpty() || strIvfTYNl.charAt(0) != '.') {
                return strIvfTYNl;
            }
            return "0" + strIvfTYNl;
        }

        public final int n84TFkA9(Ojk7cd ojk7cd) {
            if (ojk7cd == Ojk7cd.BHIM_UPI) {
                return IN53Wicu.bhim_upi;
            }
            if (ojk7cd == Ojk7cd.DEBIT_CARD) {
                return IN53Wicu.debit_card;
            }
            if (ojk7cd == Ojk7cd.CREDIT_CARD) {
                return IN53Wicu.credit_card;
            }
            if (ojk7cd == Ojk7cd.WALLET) {
                return IN53Wicu.wallet;
            }
            if (ojk7cd == Ojk7cd.OTHER_BANKS) {
                return IN53Wicu.other_banks;
            }
            if (ojk7cd == Ojk7cd.NET_BANKING) {
                return IN53Wicu.net_banking;
            }
            if (ojk7cd == Ojk7cd.PPB) {
                return IN53Wicu.ppb;
            }
            if (ojk7cd == Ojk7cd.PAYMENT_ITEM_TYPE_UPI) {
                return IN53Wicu.payment_item_type_upi;
            }
            if (ojk7cd == Ojk7cd.PAYMENT_ITEM_TYPE_DC) {
                return IN53Wicu.payment_item_type_dc;
            }
            return ojk7cd == Ojk7cd.PAYMENT_ITEM_TYPE_CC ? IN53Wicu.payment_item_type_cc : IN53Wicu.no_card;
        }

        public final void nyeBEo(String str, int i10, int i11) {
            KUMoJVd kUMoJVdQ1ORKN;
            KUMoJVd kUMoJVdQ1ORKN2;
            EAJDrZif eAJDrZif = new EAJDrZif();
            Bundle bundle = new Bundle();
            bundle.putBoolean("destroy_self", N5eB4Pb.this.xINpNt2d);
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER, (mY3jR.eszJ2B0a() == null || (kUMoJVdQ1ORKN2 = mY3jR.eszJ2B0a().q1ORKN()) == null) ? "" : kUMoJVdQ1ORKN2.a());
            bundle.putInt("destinationAddMoney", N5eB4Pb.this.zYD7SXW6);
            if (mY3jR.eszJ2B0a() != null && (kUMoJVdQ1ORKN = mY3jR.eszJ2B0a().q1ORKN()) != null) {
                bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC, kUMoJVdQ1ORKN.b());
            }
            eAJDrZif.setArguments(bundle);
            eAJDrZif.catQJwg((XVd5q) N5eB4Pb.this.vo5p9AUA);
            Fragment fragment = N5eB4Pb.this.vo5p9AUA;
            if (fragment == null || fragment.getActivity() == null || !N5eB4Pb.this.vo5p9AUA.isAdded()) {
                return;
            }
            N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().rtsRj().n84TFkA9(i10, eAJDrZif, str).uTIfLNK0();
        }

        @Override // com.paytmbank.walletnew.D04vrp
        public void rJCQt16(final JL24N4 jl24n4, boolean z10, final View view) {
            try {
                Fragment fragmentIQPti = N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().iQPti(eTQUrp(jl24n4.eLbhX59K()));
                if (!z10) {
                    if (fragmentIQPti != null) {
                        N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().rtsRj().rtsRj(fragmentIQPti).qLLw0g();
                    }
                } else {
                    if (fragmentIQPti != null || view == null) {
                        return;
                    }
                    view.post(new Runnable() { // from class: com.paytmbank.walletnew.OQ2mkx
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.bsO5Vo(view, jl24n4);
                        }
                    });
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // com.paytmbank.walletnew.D04vrp
        public AddMoneyCardView rtsRj(JL24N4 jl24n4) {
            Ojk7cd ojk7cdELbhX59K = jl24n4.eLbhX59K();
            AddMoneyCardView addMoneyCardView = (AddMoneyCardView) this.itemView.findViewById(IN53Wicu.source_card);
            addMoneyCardView.setContentVisibility(0);
            addMoneyCardView.setId(n84TFkA9(jl24n4.eLbhX59K()));
            addMoneyCardView.setRadioButtonCheck(jl24n4.zDWsfFRp());
            addMoneyCardView.eLbhX59K(false);
            if (ojk7cdELbhX59K == Ojk7cd.BHIM_UPI) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_bhim_upi_source_card_title));
                addMoneyCardView.setIcon(VxC6IxVA.uam_upi_source_list_icon_addmoney);
                addMoneyCardView.setSubTitle(null);
                addMoneyCardView.zDWsfFRp(false);
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.DEBIT_CARD) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_debit_card_source_card_title));
                addMoneyCardView.setIcon(VxC6IxVA.uam_dc_source_list_icon);
                addMoneyCardView.setSubTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.txt_wallet_amount_limit));
                addMoneyCardView.zDWsfFRp(true);
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.CREDIT_CARD) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_credit_card_source_card_title));
                addMoneyCardView.setIcon(VxC6IxVA.uam_dc_source_list_icon);
                addMoneyCardView.setSubTitle(null);
                addMoneyCardView.zDWsfFRp(false);
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.FD) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.add_money_break_your_fixed_deposit));
                addMoneyCardView.setIcon(VxC6IxVA.uam_upi_source_list_icon_addmoney);
                if (jl24n4.eszJ2B0a() instanceof OQe6H) {
                    double mSlfdBalance = ((OQe6H) jl24n4.eszJ2B0a()).getMSlfdBalance();
                    if (mSlfdBalance != Double.MIN_NORMAL) {
                        addMoneyCardView.setSubTitle(String.format(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_available_paytm_balance), mSlfdBalance == Double.MIN_VALUE ? "0" : mK94T(mSlfdBalance)));
                    }
                } else {
                    addMoneyCardView.setSubTitle(null);
                    addMoneyCardView.zDWsfFRp(false);
                }
                addMoneyCardView.eLbhX59K(jl24n4.zDWsfFRp());
                addMoneyCardView.setOnClickListenerForProceedFD(new ViewOnClickListenerC1286MY3jR());
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.NET_BANKING) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_source_netbanking));
                addMoneyCardView.setIcon(VxC6IxVA.uam_nb_soure_list_icon);
                addMoneyCardView.setSubTitle(null);
                addMoneyCardView.zDWsfFRp(false);
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.WALLET) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_wallet_source_card_title_new));
                addMoneyCardView.setIcon(VxC6IxVA.uam_wallet_source_list_icon);
                double dF4bPf = N5eB4Pb.this.gmzPK.f4bPf();
                if (Double.compare(dF4bPf, 0.0d) < 0) {
                    addMoneyCardView.setSubTitle(String.format(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_available_paytm_balance), "--"));
                } else {
                    addMoneyCardView.setSubTitle(String.format(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_available_paytm_balance), dF4bPf + ""));
                }
                addMoneyCardView.setInfoIconVisibility(8);
                addMoneyCardView.setInfoViewClickListener(new AAnYcst());
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.GOLD) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_gold_source_card_title));
                addMoneyCardView.setIcon(VxC6IxVA.bhim_upi_addmoney);
                addMoneyCardView.setSubTitle(null);
                addMoneyCardView.zDWsfFRp(false);
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K == Ojk7cd.OTHER_BANKS) {
                addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_ppb_src_another_bank));
                addMoneyCardView.setIcon(VxC6IxVA.uam_ob_source_list_icon);
                addMoneyCardView.setSubTitle(null);
                addMoneyCardView.zDWsfFRp(false);
                return addMoneyCardView;
            }
            if (ojk7cdELbhX59K != Ojk7cd.PPB) {
                if (ojk7cdELbhX59K != Ojk7cd.PAYMENT_ITEM_TYPE_UPI && ojk7cdELbhX59K != Ojk7cd.PAYMENT_ITEM_TYPE_DC && ojk7cdELbhX59K != Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                    return addMoneyCardView;
                }
                addMoneyCardView.setContentVisibility(8);
                return addMoneyCardView;
            }
            addMoneyCardView.setTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.uam_source_ppb));
            addMoneyCardView.setIcon(VxC6IxVA.uam_ppb_header_icon);
            String strC = N5eB4Pb.this.gmzPK.c();
            if (TextUtils.isEmpty(strC)) {
                addMoneyCardView.setSubTitle(null);
            } else {
                addMoneyCardView.setSubTitle(N5eB4Pb.this.njNibPNp.getString(KOcix7AQ.upi_ppb_account_number, strC));
            }
            addMoneyCardView.eszJ2B0a(8);
            return addMoneyCardView;
        }

        public final void sMxPLer(String str, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("destroy_self", N5eB4Pb.this.xINpNt2d);
            bundle.putInt("destinationAddMoney", N5eB4Pb.this.zYD7SXW6);
            bundle.putDouble("amount", N5eB4Pb.this.rjljd6i());
            bundle.putString("mid", N5eB4Pb.this.qLLw0g());
            AfGFIA afGFIA = new AfGFIA();
            afGFIA.setArguments(bundle);
            afGFIA.ekiPo((XVd5q) N5eB4Pb.this.vo5p9AUA);
            Fragment fragment = N5eB4Pb.this.vo5p9AUA;
            if (fragment == null || fragment.getActivity() == null || !N5eB4Pb.this.vo5p9AUA.isAdded()) {
                return;
            }
            N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().rtsRj().n84TFkA9(i10, afGFIA, str).qLLw0g();
        }

        public void wtGiK9b(String str, String str2, String str3, String str4, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("destroy_self", N5eB4Pb.this.xINpNt2d);
            bundle.putInt("destinationAddMoney", N5eB4Pb.this.zYD7SXW6);
            bundle.putDouble("amount", N5eB4Pb.this.rjljd6i());
            bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER, str);
            bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NAME, str2);
            bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC, str3);
            bundle.putDouble("wallet_balance", N5eB4Pb.this.gmzPK.a());
            bundle.putBoolean(AddMoneyConstants.EXTRA_OPEN_CONFIRMATION, true);
            SourceWalletFragment sourceWalletFragment = new SourceWalletFragment();
            sourceWalletFragment.setArguments(bundle);
            sourceWalletFragment.dxmdhl6((XVd5q) N5eB4Pb.this.vo5p9AUA);
            Fragment fragment = N5eB4Pb.this.vo5p9AUA;
            if (fragment == null || fragment.getActivity() == null || !N5eB4Pb.this.vo5p9AUA.isAdded()) {
                return;
            }
            N5eB4Pb.this.vo5p9AUA.getChildFragmentManager().rtsRj().n84TFkA9(i10, sourceWalletFragment, str4).uTIfLNK0();
        }

        public void c1pvtY(String str, String str2, String str3, String str4, int i10, int i11) {
        }
    }
}
