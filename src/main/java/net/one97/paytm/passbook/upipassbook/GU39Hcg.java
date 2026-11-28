package net.one97.paytm.passbook.upipassbook;

import Mj.UpiBankPspDetail;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GU39Hcg extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR {
    public final MY3jR gmzPK;
    public p324kh.AAnYcst vo5p9AUA;
    public final int zYD7SXW6;
    public static final AAnYcst xINpNt2d = new AAnYcst(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a(LayoutInflater inflator, ViewGroup parent, MY3jR mY3jR) {
            Intrinsics.checkNotNullParameter(inflator, "inflator");
            Intrinsics.checkNotNullParameter(parent, "parent");
            p324kh.AAnYcst aAnYcstELbhX59K = p324kh.AAnYcst.eLbhX59K(inflator, parent, false);
            Intrinsics.checkNotNullExpressionValue(aAnYcstELbhX59K, "inflate(...)");
            return new GU39Hcg(aAnYcstELbhX59K, mY3jR);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR {
        void aXYSYCVY(String str, ArrayList arrayList);

        void dUI84();

        void osx7Pl0E();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GU39Hcg(p324kh.AAnYcst binding, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        FrameLayout frameLayoutAXYSYCVY = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutAXYSYCVY, "getRoot(...)");
        super(frameLayoutAXYSYCVY);
        this.vo5p9AUA = binding;
        this.gmzPK = mY3jR;
        this.zYD7SXW6 = BgOcqi.eszJ2B0a.osx7Pl0E() ? net.one97.paytm.passbook.VVpVRy.dimen_34dp : net.one97.paytm.passbook.VVpVRy.dimen_48dp;
    }

    public static final void eImdmIyv(GU39Hcg gU39Hcg, View view) {
        MY3jR mY3jR = gU39Hcg.gmzPK;
        if (mY3jR != null) {
            mY3jR.dUI84();
        }
        MY3jR mY3jR2 = gU39Hcg.gmzPK;
        if (mY3jR2 != null) {
            mY3jR2.aXYSYCVY("check_dues", null);
        }
    }

    public static final void mK94T(GU39Hcg gU39Hcg, View view) {
        MY3jR mY3jR = gU39Hcg.gmzPK;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E();
        }
        MY3jR mY3jR2 = gU39Hcg.gmzPK;
        if (mY3jR2 != null) {
            mY3jR2.aXYSYCVY("change_upi_pin", null);
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR
    public void bsO5Vo(Mg.JmXmcSi uthItem) {
        GradientDrawable gradientDrawableNyeBEo;
        String totalBalance;
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        p324kh.AAnYcst aAnYcst = this.vo5p9AUA;
        Lg.RFQ3AA8 rfq3aa8 = uthItem instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) uthItem : null;
        if (rfq3aa8 != null) {
            aAnYcst.i2VlO.setText(rfq3aa8.getBank().getBank());
            String strETQUrp = eTQUrp(rfq3aa8.getBank().getDisplayAccountNumber());
            if (strETQUrp != null) {
                AppCompatTextView appCompatTextView = aAnYcst.dNE3s;
                appCompatTextView.setText(appCompatTextView.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_cc_account_desc, strETQUrp));
            } else {
                AppCompatTextView tvCcDesc = aAnYcst.dNE3s;
                Intrinsics.checkNotNullExpressionValue(tvCcDesc, "tvCcDesc");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(tvCcDesc);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRZPJpxWz = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), rfq3aa8.getBank().getLogoUrl(), null, 2, null).zPJpxWz(Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pass_upi_icon));
            int i10 = this.zYD7SXW6;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRZPJpxWz.nZaGFW(i10, i10).q1ORKN(), aAnYcst.vskcqLTQ, null, 2, null);
            Lg.MY3jR checkBalanceStatus = rfq3aa8.getCheckBalanceStatus();
            if (checkBalanceStatus != null) {
                if (checkBalanceStatus.isLoading()) {
                    jdF33N();
                } else {
                    wtGiK9b();
                    String availableBalance = checkBalanceStatus.getAvailableBalance();
                    if (availableBalance != null && availableBalance.length() != 0 && (totalBalance = checkBalanceStatus.getTotalBalance()) != null && totalBalance.length() != 0) {
                        fk0tr(checkBalanceStatus.getAvailableBalance(), checkBalanceStatus.getTotalBalance());
                    }
                }
            }
            AppCompatTextView appCompatTextView2 = aAnYcst.zYD7SXW6;
            Resources resources = this.itemView.getContext().getResources();
            UpiBankPspDetail pspLinkedAccount = rfq3aa8.getBank().getPspLinkedAccount();
            appCompatTextView2.setText(resources.getString((pspLinkedAccount == null || !pspLinkedAccount.isMpinSet()) ? net.one97.paytm.passbook.Gyx10a.passbook_cc_set_pin : net.one97.paytm.passbook.Gyx10a.passbook_cc_check_dues));
            List<ANa7XE> gradientColor = rfq3aa8.getGradientColor();
            if (gradientColor != null && (gradientDrawableNyeBEo = nyeBEo(gradientColor)) != null) {
                aAnYcst.vo5p9AUA.setBackground(gradientDrawableNyeBEo);
            }
        }
        aAnYcst.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.eImdmIyv(this.njNibPNp, view);
            }
        });
        if (!GTMLoader.eszJ2B0a.yxejkub()) {
            AppCompatTextView btChangeUpiPin = aAnYcst.gmzPK;
            Intrinsics.checkNotNullExpressionValue(btChangeUpiPin, "btChangeUpiPin");
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(btChangeUpiPin);
        } else {
            AppCompatTextView btChangeUpiPin2 = aAnYcst.gmzPK;
            Intrinsics.checkNotNullExpressionValue(btChangeUpiPin2, "btChangeUpiPin");
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(btChangeUpiPin2, false, 1, null);
            aAnYcst.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GU39Hcg.mK94T(this.njNibPNp, view);
                }
            });
        }
    }

    public final String eTQUrp(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return StringsKt.removePrefix(str, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
    }

    public final void fk0tr(String str, String str2) {
        p324kh.AAnYcst aAnYcst = this.vo5p9AUA;
        try {
            String strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(Double.parseDouble(str));
            String strOsx7Pl0E2 = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(Double.parseDouble(str2));
            if (strOsx7Pl0E != null && strOsx7Pl0E.length() != 0 && strOsx7Pl0E2 != null && strOsx7Pl0E2.length() != 0) {
                aAnYcst.zigsCJW.setVisibility(8);
                Group group = aAnYcst.fdmP9GD;
                if (group != null) {
                    group.setVisibility(0);
                }
                AppCompatTextView tvOutstandingBalance = this.vo5p9AUA.ca3iT;
                Intrinsics.checkNotNullExpressionValue(tvOutstandingBalance, "tvOutstandingBalance");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = this.vo5p9AUA.ca3iT.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_upi_cc_outstanding);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str3 = String.format(string, Arrays.copyOf(new Object[]{strOsx7Pl0E2}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                int i10 = net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBodyBold;
                net.one97.paytm.passbook.utility.NUIvmoc.aNB31q(tvOutstandingBalance, str3, " ", null, null, Integer.valueOf(i10), null, 44, null);
                AppCompatTextView tvTotalBalance = this.vo5p9AUA.bBHqyf;
                Intrinsics.checkNotNullExpressionValue(tvTotalBalance, "tvTotalBalance");
                String string2 = this.vo5p9AUA.bBHqyf.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_upi_cc_available);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str4 = String.format(string2, Arrays.copyOf(new Object[]{strOsx7Pl0E}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                net.one97.paytm.passbook.utility.NUIvmoc.aNB31q(tvTotalBalance, str4, " ", null, null, Integer.valueOf(i10), null, 44, null);
            }
        } catch (Exception e10) {
            ConstraintLayout constraintLayout = aAnYcst.zigsCJW;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            Group group2 = aAnYcst.fdmP9GD;
            if (group2 != null) {
                group2.setVisibility(8);
            }
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void jdF33N() {
        p324kh.AAnYcst aAnYcst = this.vo5p9AUA;
        LottieAnimationView loaderCheckBalance = aAnYcst.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(loaderCheckBalance, "loaderCheckBalance");
        UvR31Td.eLbhX59K(loaderCheckBalance, true);
        aAnYcst.zYD7SXW6.setVisibility(4);
    }

    public final GradientDrawable nyeBEo(List list) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{IvVqPzQ.qLLw0g(((ANa7XE) list.get(1)).sMxPLer()), IvVqPzQ.qLLw0g(((ANa7XE) list.get(0)).sMxPLer())});
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    public final void wtGiK9b() {
        p324kh.AAnYcst aAnYcst = this.vo5p9AUA;
        LottieAnimationView loaderCheckBalance = aAnYcst.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(loaderCheckBalance, "loaderCheckBalance");
        UvR31Td.eLbhX59K(loaderCheckBalance, false);
        aAnYcst.zYD7SXW6.setVisibility(0);
    }
}
