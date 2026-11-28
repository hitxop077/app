package net.one97.paytm.passbook.uthdetails;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH implements View.OnClickListener {
    public final Lx1jI gmzPK;
    public final String njNibPNp;
    public final UpiSinglePspBankAccount vo5p9AUA;
    public ConstraintLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8 {
        public final /* synthetic */ View eLbhX59K;
        public boolean eszJ2B0a;

        public MY3jR(View view) {
            TextView textView;
            this.eLbhX59K = view;
            ConstraintLayout constraintLayout = JQAVH.this.zYD7SXW6;
            if (constraintLayout != null) {
                constraintLayout.setTag("FETCHED_BALANCE_VIEW");
            }
            ConstraintLayout constraintLayout2 = JQAVH.this.zYD7SXW6;
            if (constraintLayout2 == null || (textView = (TextView) constraintLayout2.findViewById(net.one97.paytm.passbook.U080F.availBalTv)) == null) {
                return;
            }
            textView.setText(view.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_avail_balance_txt));
        }

        public static final void zDWsfFRp(JQAVH jqavh) {
            net.one97.paytm.passbook.utility.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a;
            ConstraintLayout constraintLayout = jqavh.zYD7SXW6;
            rfq3aa8.eLbhX59K(constraintLayout != null ? (LottieAnimationView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.progress) : null);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void aXYSYCVY(String str, String str2, String accountType, String str3) {
            TextView textView;
            String strIvfTYNl;
            TextView textView2;
            TextView textView3;
            LottieAnimationView lottieAnimationView;
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            String strELbhX59K = null;
            if (str2 != null) {
                JQAVH jqavh = JQAVH.this;
                View view = this.eLbhX59K;
                if (net.one97.paytm.passbook.utility.NUIvmoc.oZ7qYn(str2)) {
                    ConstraintLayout constraintLayout = jqavh.zYD7SXW6;
                    if (constraintLayout != null && (lottieAnimationView = (LottieAnimationView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.progress)) != null) {
                        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(lottieAnimationView);
                    }
                    ConstraintLayout constraintLayout2 = jqavh.zYD7SXW6;
                    if (constraintLayout2 != null && (textView3 = (TextView) constraintLayout2.findViewById(net.one97.paytm.passbook.U080F.amountTv)) != null) {
                        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(textView3, false, 1, null);
                    }
                    ConstraintLayout constraintLayout3 = jqavh.zYD7SXW6;
                    if (constraintLayout3 != null && (textView2 = (TextView) constraintLayout3.findViewById(net.one97.paytm.passbook.U080F.amountTv)) != null) {
                        textView2.setText(view.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_pass_rupee, net.one97.paytm.passbook.utility.NUIvmoc.ivfTYNl(Double.parseDouble(str2))));
                    }
                }
            }
            ConstraintLayout constraintLayout4 = JQAVH.this.zYD7SXW6;
            if (constraintLayout4 != null && (textView = (TextView) constraintLayout4.findViewById(net.one97.paytm.passbook.U080F.amountTv)) != null) {
                if (str2 != null && (strIvfTYNl = net.one97.paytm.passbook.utility.NUIvmoc.ivfTYNl(Double.parseDouble(str2))) != null) {
                    strELbhX59K = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a.eLbhX59K(strIvfTYNl);
                }
                textView.setContentDescription(strELbhX59K);
            }
            JQAVH.this.zDWsfFRp().handleSendCheckBalancePulseEvents(CollectionsKt.arrayListOf("Success"));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void eszJ2B0a(String str, String str2, Integer num) {
            net.one97.paytm.passbook.utility.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a;
            ConstraintLayout constraintLayout = JQAVH.this.zYD7SXW6;
            rfq3aa8.eLbhX59K(constraintLayout != null ? (LottieAnimationView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.progress) : null);
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.eLbhX59K, false, 1, null);
            ConstraintLayout constraintLayout2 = JQAVH.this.zYD7SXW6;
            if (constraintLayout2 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(constraintLayout2);
            }
            JQAVH.this.zDWsfFRp().handleSendCheckBalancePulseEvents(CollectionsKt.arrayListOf("Failure", str2));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestEnd() {
            FragmentActivity fragmentActivityHandleGetContainerActivityForInstrument;
            Lx1jI lx1jIZDWsfFRp;
            FragmentActivity fragmentActivityHandleGetContainerActivityForInstrument2;
            Lx1jI lx1jIZDWsfFRp2 = JQAVH.this.zDWsfFRp();
            if (lx1jIZDWsfFRp2 == null || (fragmentActivityHandleGetContainerActivityForInstrument = lx1jIZDWsfFRp2.handleGetContainerActivityForInstrument()) == null || fragmentActivityHandleGetContainerActivityForInstrument.isFinishing() || (lx1jIZDWsfFRp = JQAVH.this.zDWsfFRp()) == null || (fragmentActivityHandleGetContainerActivityForInstrument2 = lx1jIZDWsfFRp.handleGetContainerActivityForInstrument()) == null) {
                return;
            }
            final JQAVH jqavh = JQAVH.this;
            fragmentActivityHandleGetContainerActivityForInstrument2.runOnUiThread(new Runnable() { // from class: net.one97.paytm.passbook.uthdetails.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    JQAVH.MY3jR.zDWsfFRp(jqavh);
                }
            });
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestStart() {
            LottieAnimationView lottieAnimationView;
            TextView textView;
            if (this.eszJ2B0a) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(this.eLbhX59K);
                ConstraintLayout constraintLayout = JQAVH.this.zYD7SXW6;
                if (constraintLayout != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(constraintLayout, false, 1, null);
                }
                ConstraintLayout constraintLayout2 = JQAVH.this.zYD7SXW6;
                if (constraintLayout2 != null && (textView = (TextView) constraintLayout2.findViewById(net.one97.paytm.passbook.U080F.amountTv)) != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(textView);
                }
                ConstraintLayout constraintLayout3 = JQAVH.this.zYD7SXW6;
                if (constraintLayout3 != null && (lottieAnimationView = (LottieAnimationView) constraintLayout3.findViewById(net.one97.paytm.passbook.U080F.progress)) != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(lottieAnimationView, false, 1, null);
                }
                net.one97.paytm.passbook.utility.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a;
                ConstraintLayout constraintLayout4 = JQAVH.this.zYD7SXW6;
                rfq3aa8.aXYSYCVY(constraintLayout4 != null ? (LottieAnimationView) constraintLayout4.findViewById(net.one97.paytm.passbook.U080F.progress) : null);
            }
            this.eszJ2B0a = true;
        }
    }

    public JQAVH(String deepLink, UpiSinglePspBankAccount upiSinglePspBankAccount, Lx1jI callback) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = deepLink;
        this.vo5p9AUA = upiSinglePspBankAccount;
        this.gmzPK = callback;
    }

    public static final Unit qLLw0g(JQAVH jqavh, View view) {
        jqavh.osx7Pl0E(view);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(JQAVH jqavh) {
        jqavh.dUI84();
        return Unit.INSTANCE;
    }

    public final void dUI84() {
        String derivedAccRefId;
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.vo5p9AUA;
        if (upiSinglePspBankAccount == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null) {
            return;
        }
        net.one97.paytm.passbook.AAnYcst.eLbhX59K().osx7Pl0E(derivedAccRefId, this.gmzPK.handleGetContainerActivityForInstrument(), "/uth_passbook_myaccounts/uth_details");
    }

    public final UpiSinglePspBankAccount ivfTYNl() {
        return this.vo5p9AUA;
    }

    public final void oZ7qYn(ConstraintLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.zYD7SXW6 = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.vo5p9AUA == null || view == null || view.getContext() == null) {
            return;
        }
        UpiBankPspDetail pspLinkedAccount = this.vo5p9AUA.getPspLinkedAccount();
        if (pspLinkedAccount == null || !pspLinkedAccount.isMpinSet()) {
            rjljd6i(view);
        } else {
            osx7Pl0E(view);
        }
        this.gmzPK.handleSendCheckBalancePulseEvents(CollectionsKt.arrayListOf("Started"));
    }

    public final void osx7Pl0E(View view) {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.vo5p9AUA;
        if ((upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getDerivedAccRefId() : null) == null || view == null || view.getContext() == null) {
            return;
        }
        net.one97.paytm.passbook.passbookupiinteractor.MY3jR mY3jRELbhX59K = net.one97.paytm.passbook.AAnYcst.eLbhX59K();
        String derivedAccRefId = this.vo5p9AUA.getDerivedAccRefId();
        if (derivedAccRefId == null) {
            derivedAccRefId = "";
        }
        mY3jRELbhX59K.ivfTYNl(derivedAccRefId, this.gmzPK.handleGetContainerActivityForInstrument(), "/uth_passbook_myaccounts/uth_details", new MY3jR(view));
    }

    public final void rjljd6i(final View view) {
        if (view == null) {
            return;
        }
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.csdTuPIG(this.gmzPK.handleGetContainerActivityForInstrument(), new Function0() { // from class: net.one97.paytm.passbook.uthdetails.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.zPJpxWz(this.njNibPNp);
            }
        }, new Function0() { // from class: net.one97.paytm.passbook.uthdetails.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.qLLw0g(this.njNibPNp, view);
            }
        });
    }

    public final Lx1jI zDWsfFRp() {
        return this.gmzPK;
    }
}
