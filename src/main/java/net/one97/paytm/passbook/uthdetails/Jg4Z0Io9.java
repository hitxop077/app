package net.one97.paytm.passbook.uthdetails;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Jg4Z0Io9 implements View.OnClickListener {
    public final String njNibPNp;
    public final XR9Xco vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8 {
        public final View aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final ViewGroup eszJ2B0a;

        public MY3jR(View view) {
            this.eLbhX59K = view;
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            this.eszJ2B0a = viewGroup;
            View viewETQUrp = net.one97.paytm.passbook.utility.NUIvmoc.eTQUrp(viewGroup, net.one97.paytm.passbook.VI3TfJlk.pb_fetch_avl_balance, false, 2, null);
            this.aXYSYCVY = viewETQUrp;
            viewETQUrp.setTag("FETCHED_BALANCE_VIEW");
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void aXYSYCVY(String str, String str2, String accountType, String str3) {
            String strIvfTYNl;
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            String strELbhX59K = null;
            if (str2 != null) {
                View view = this.eLbhX59K;
                if (net.one97.paytm.passbook.utility.NUIvmoc.oZ7qYn(str2)) {
                    View viewFindViewById = this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.balGroup);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(viewFindViewById, false, 1, null);
                    ((TextView) this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.amountTv)).setText(view.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_pass_rupee, net.one97.paytm.passbook.utility.NUIvmoc.ivfTYNl(Double.parseDouble(str2))));
                }
            }
            TextView textView = (TextView) this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.amountTv);
            if (str2 != null && (strIvfTYNl = net.one97.paytm.passbook.utility.NUIvmoc.ivfTYNl(Double.parseDouble(str2))) != null) {
                strELbhX59K = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a.eLbhX59K(strIvfTYNl);
            }
            textView.setContentDescription(strELbhX59K);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void eszJ2B0a(String str, String str2, Integer num) {
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.eLbhX59K((LottieAnimationView) this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.progress));
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.eLbhX59K, false, 1, null);
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(this.aXYSYCVY);
            this.eszJ2B0a.removeView(this.aXYSYCVY);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestEnd() {
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.eLbhX59K((LottieAnimationView) this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.progress));
            View viewFindViewById = this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.progressGroup);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(viewFindViewById);
            View viewFindViewById2 = this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.balGroup);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(viewFindViewById2);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestStart() {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(this.eLbhX59K);
            this.aXYSYCVY.setLayoutParams(this.eLbhX59K.getLayoutParams());
            if (this.eszJ2B0a.indexOfChild(this.aXYSYCVY) == -1) {
                this.eszJ2B0a.addView(this.aXYSYCVY);
            }
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.aXYSYCVY, false, 1, null);
            View viewFindViewById = this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.progressGroup);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(viewFindViewById, false, 1, null);
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.aXYSYCVY((LottieAnimationView) this.aXYSYCVY.findViewById(net.one97.paytm.passbook.U080F.progress));
        }
    }

    public Jg4Z0Io9(String str, XR9Xco callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = str;
        this.vo5p9AUA = callback;
    }

    public static final Unit dUI84(Jg4Z0Io9 jg4Z0Io9, View view) {
        jg4Z0Io9.oZ7qYn(view);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(Jg4Z0Io9 jg4Z0Io9) {
        jg4Z0Io9.zDWsfFRp();
        return Unit.INSTANCE;
    }

    public final void eLbhX59K() {
        zDWsfFRp();
    }

    public final void ivfTYNl(final View view) {
        if (view == null) {
            return;
        }
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.csdTuPIG(this.vo5p9AUA.fetchGetContainerActivity(), new Function0() { // from class: net.one97.paytm.passbook.uthdetails.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.osx7Pl0E(this.njNibPNp);
            }
        }, new Function0() { // from class: net.one97.paytm.passbook.uthdetails.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.dUI84(this.njNibPNp, view);
            }
        });
    }

    public final void oZ7qYn(View view) {
        UpiSinglePspBankAccount upiSinglePspBankAccountFetchGetSelectedVpaSource = this.vo5p9AUA.fetchGetSelectedVpaSource();
        if ((upiSinglePspBankAccountFetchGetSelectedVpaSource != null ? upiSinglePspBankAccountFetchGetSelectedVpaSource.getDerivedAccRefId() : null) == null || view == null || view.getContext() == null) {
            return;
        }
        net.one97.paytm.passbook.passbookupiinteractor.MY3jR mY3jRELbhX59K = net.one97.paytm.passbook.AAnYcst.eLbhX59K();
        String derivedAccRefId = upiSinglePspBankAccountFetchGetSelectedVpaSource.getDerivedAccRefId();
        if (derivedAccRefId == null) {
            derivedAccRefId = "";
        }
        mY3jRELbhX59K.ivfTYNl(derivedAccRefId, this.vo5p9AUA.fetchGetContainerActivity(), "/uth_passbook_myaccounts/uth_details", new MY3jR(view));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        UpiSinglePspBankAccount upiSinglePspBankAccountFetchGetSelectedVpaSource;
        if (view == null || (str = this.njNibPNp) == null) {
            return;
        }
        if (net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.c1pvtY(str)) {
            this.vo5p9AUA.handleDeeplinkClicked(str);
        }
        switch (str.hashCode()) {
            case -2067429403:
                if (str.equals(BankPPSCTAAction.SET_MPIN_CTA_ACTION)) {
                    zDWsfFRp();
                    break;
                }
                break;
            case -1169283483:
                if (str.equals("CHECK_BALANCE") && (upiSinglePspBankAccountFetchGetSelectedVpaSource = this.vo5p9AUA.fetchGetSelectedVpaSource()) != null && view.getContext() != null) {
                    UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccountFetchGetSelectedVpaSource.getPspLinkedAccount();
                    if (pspLinkedAccount != null && pspLinkedAccount.isMpinSet()) {
                        oZ7qYn(view);
                    } else {
                        ivfTYNl(view);
                    }
                }
                break;
            case -1161973992:
                if (str.equals(BankPPSCTAAction.RESET_MPIN_CTA_ACTION)) {
                    eLbhX59K();
                    break;
                }
                break;
            case 1628748610:
                if (str.equals(BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION)) {
                    this.vo5p9AUA.handleRepeatPayment();
                    break;
                }
                break;
        }
    }

    public final void zDWsfFRp() {
        String derivedAccRefId;
        UpiSinglePspBankAccount upiSinglePspBankAccountFetchGetSelectedVpaSource = this.vo5p9AUA.fetchGetSelectedVpaSource();
        if (upiSinglePspBankAccountFetchGetSelectedVpaSource == null || (derivedAccRefId = upiSinglePspBankAccountFetchGetSelectedVpaSource.getDerivedAccRefId()) == null) {
            return;
        }
        net.one97.paytm.passbook.AAnYcst.eLbhX59K().osx7Pl0E(derivedAccRefId, this.vo5p9AUA.fetchGetContainerActivity(), "/uth_passbook_myaccounts/uth_details");
    }
}
