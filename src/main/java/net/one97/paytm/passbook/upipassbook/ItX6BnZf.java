package net.one97.paytm.passbook.upipassbook;

import Lg.UpiBannerItem;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR {
    public static final MY3jR c7YX1WU9 = new MY3jR(null);
    public static final int unpHX = 8;
    public final int aunfN;
    public final Group bBHqyf;
    public final TextView cOkM2;
    public final View ca3iT;
    public final ImageView dNE3s;
    public final ConstraintLayout fdmP9GD;
    public final CardView gmzPK;
    public final LinearLayout gzG2nSGx;
    public final TextView i2VlO;
    public final LinearLayout kEFka3;
    public final TextView lw3QOa;
    public boolean lxTJQA;
    public final LinearLayout nhkrxQ;
    public final TextView pz7TsV;
    public final LottieAnimationView qLTwSRg;
    public final ShimmerFrameLayout sRtu3PUY;
    public final AAnYcst vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final ConstraintLayout xnFvJEz;
    public final LinearLayout ytgMq;
    public final TextView zYD7SXW6;
    public final TextView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR {
        void aXYSYCVY(String str, ArrayList arrayList);

        void eLbhX59K();

        void eszJ2B0a(String str);

        void oZ7qYn();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItX6BnZf eszJ2B0a(LayoutInflater inflator, ViewGroup parent, AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(inflator, "inflator");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = inflator.inflate(net.one97.paytm.passbook.VI3TfJlk.item_upi, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ItX6BnZf(viewInflate, aAnYcst);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(View itemView, AAnYcst aAnYcst) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.vo5p9AUA = aAnYcst;
        View viewFindViewById = itemView.findViewById(net.one97.paytm.passbook.U080F.cardView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.gmzPK = (CardView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(net.one97.paytm.passbook.U080F.cardview_accountno);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.zYD7SXW6 = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(net.one97.paytm.passbook.U080F.bank_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.xINpNt2d = (ImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(net.one97.paytm.passbook.U080F.relativelayout_defaultbank);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById4;
        this.fdmP9GD = constraintLayout;
        View viewFindViewById5 = itemView.findViewById(net.one97.paytm.passbook.U080F.success_tick);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.vskcqLTQ = (ImageView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(net.one97.paytm.passbook.U080F.tv_default_bank);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.pz7TsV = (TextView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(net.one97.paytm.passbook.U080F.arrow_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.dNE3s = (ImageView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(net.one97.paytm.passbook.U080F.tvViewAmountWords);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.i2VlO = (TextView) viewFindViewById8;
        int i10 = net.one97.paytm.passbook.U080F.tvCheckBalance;
        View viewFindViewById9 = itemView.findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.zigsCJW = (TextView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(net.one97.paytm.passbook.U080F.bgColoredView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ca3iT = viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(net.one97.paytm.passbook.U080F.grp_default_ui);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.bBHqyf = (Group) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(net.one97.paytm.passbook.U080F.tvCheckBalanceLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.xnFvJEz = (ConstraintLayout) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(net.one97.paytm.passbook.U080F.cardview_bankname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.cOkM2 = (TextView) viewFindViewById13;
        View viewFindViewById14 = itemView.findViewById(net.one97.paytm.passbook.U080F.upi_banner_shimmer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.sRtu3PUY = (ShimmerFrameLayout) viewFindViewById14;
        View viewFindViewById15 = itemView.findViewById(net.one97.paytm.passbook.U080F.upi_banner_item_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.ytgMq = (LinearLayout) viewFindViewById15;
        View viewFindViewById16 = itemView.findViewById(net.one97.paytm.passbook.U080F.tvViewAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.lw3QOa = (TextView) viewFindViewById16;
        View viewFindViewById17 = itemView.findViewById(net.one97.paytm.passbook.U080F.loaderCheckBalance);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.qLTwSRg = (LottieAnimationView) viewFindViewById17;
        View viewFindViewById18 = itemView.findViewById(net.one97.paytm.passbook.U080F.upi_cta_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.kEFka3 = (LinearLayout) viewFindViewById18;
        View viewFindViewById19 = itemView.findViewById(net.one97.paytm.passbook.U080F.upi_banner_item_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.nhkrxQ = (LinearLayout) viewFindViewById19;
        View viewFindViewById20 = itemView.findViewById(net.one97.paytm.passbook.U080F.upi_banner_item_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.gzG2nSGx = (LinearLayout) viewFindViewById20;
        this.aunfN = BgOcqi.eszJ2B0a.osx7Pl0E() ? net.one97.paytm.passbook.VVpVRy.dimen_34dp : net.one97.paytm.passbook.VVpVRy.dimen_48dp;
        TextView textView = (TextView) itemView.findViewById(i10);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.LksRT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.nyeBEo(this.njNibPNp, view);
                }
            });
        }
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.RkdvoZ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.wtGiK9b(this.njNibPNp, view);
                }
            });
        }
    }

    private final void ceTXybVl() {
        BgOcqi.eszJ2B0a.eLbhX59K(this.qLTwSRg, false);
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.zigsCJW, false, 1, null);
    }

    private final void d3penA() {
        BgOcqi.eszJ2B0a.eLbhX59K(this.qLTwSRg, true);
        net.one97.paytm.passbook.utility.NUIvmoc.rtsRj(this.zigsCJW);
    }

    public static final void egsKh(UpiBannerItem aAnYcst, ItX6BnZf itX6BnZf, String str, View view) {
        String url = aAnYcst.getUrl();
        if (url == null || !StringsKt.contains$default((CharSequence) url, (CharSequence) "showUpiDefaultBankAlert=true", false, 2, (Object) null)) {
            AAnYcst aAnYcst2 = itX6BnZf.vo5p9AUA;
            if (aAnYcst2 != null) {
                aAnYcst2.eszJ2B0a(aAnYcst.getUrl());
            }
        } else {
            AAnYcst aAnYcst3 = itX6BnZf.vo5p9AUA;
            if (aAnYcst3 != null) {
                aAnYcst3.eLbhX59K();
            }
        }
        AAnYcst aAnYcst4 = itX6BnZf.vo5p9AUA;
        if (aAnYcst4 != null) {
            aAnYcst4.aXYSYCVY(str, CollectionsKt.arrayListOf(aAnYcst.getName()));
        }
    }

    private final GradientDrawable fk0tr(List list) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{IvVqPzQ.qLLw0g(((ANa7XE) list.get(1)).sMxPLer()), IvVqPzQ.qLLw0g(((ANa7XE) list.get(0)).sMxPLer())});
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    private final void jdF33N(String str) {
        AAnYcst aAnYcst = this.vo5p9AUA;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(str);
        }
    }

    public static final Unit myMyVU(TextView textView, String safeAmountIntoWords) {
        Intrinsics.checkNotNullParameter(safeAmountIntoWords, "safeAmountIntoWords");
        RNKsLmd.eszJ2B0a.ixFdeR(textView, safeAmountIntoWords);
        return Unit.INSTANCE;
    }

    public static final void nyeBEo(ItX6BnZf itX6BnZf, View view) {
        AAnYcst aAnYcst = itX6BnZf.vo5p9AUA;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY(SDKConstants.GA_CHECK_BALANCE_ACTION, CollectionsKt.arrayListOf("Started"));
        }
        AAnYcst aAnYcst2 = itX6BnZf.vo5p9AUA;
        if (aAnYcst2 != null) {
            aAnYcst2.oZ7qYn();
        }
    }

    public static final Unit sgXstV(TextView textView) {
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(textView);
        return Unit.INSTANCE;
    }

    public static final void wtGiK9b(ItX6BnZf itX6BnZf, View view) {
        itX6BnZf.jdF33N(GTMLoader.eszJ2B0a.xaBTL6e());
        AAnYcst aAnYcst = itX6BnZf.vo5p9AUA;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY("default_bank_clicked", null);
        }
    }

    public final boolean aNB31q(String str, String str2) {
        return RNKsLmd.eszJ2B0a.hFmLjv(str) && str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) "showUpiDefaultBankAlert=true", false, 2, (Object) null);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR
    public void bsO5Vo(Mg.JmXmcSi uthItem) {
        GradientDrawable gradientDrawableFk0tr;
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        Lg.RFQ3AA8 rfq3aa8 = uthItem instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) uthItem : null;
        if (rfq3aa8 != null) {
            UpiSinglePspBankAccount bank = rfq3aa8.getBank();
            if (bank != null) {
                this.cOkM2.setText(bank.getBank());
                TextView textView = this.zYD7SXW6;
                Resources resources = this.itemView.getContext().getResources();
                int i10 = net.one97.paytm.passbook.Gyx10a.passbook_saving_ac_no;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(resources.getString(i10, UvR31Td.zDWsfFRp(context, bank.getDisplayAccountNumber())));
                TextView textView2 = this.zYD7SXW6;
                net.one97.paytm.passbook.utility.AAnYcst aAnYcst = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a;
                textView2.setContentDescription(aAnYcst.zDWsfFRp(textView2.getText().toString()));
                TextView textView3 = this.cOkM2;
                textView3.setContentDescription(aAnYcst.zDWsfFRp(textView3.getText().toString()));
                if (!this.lxTJQA) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRZPJpxWz = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), bank.getLogoUrl(), null, 2, null).zPJpxWz(Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pass_upi_icon));
                    int i11 = this.aunfN;
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRZPJpxWz.nZaGFW(i11, i11).q1ORKN(), this.xINpNt2d, null, 2, null);
                }
                TextView textView4 = this.zigsCJW;
                Resources resources2 = this.itemView.getContext().getResources();
                UpiBankPspDetail pspLinkedAccount = bank.getPspLinkedAccount();
                textView4.setText(resources2.getString((pspLinkedAccount == null || !pspLinkedAccount.isMpinSet()) ? net.one97.paytm.passbook.Gyx10a.passbook_set_pin : net.one97.paytm.passbook.Gyx10a.passbook_check_balance));
                List<ANa7XE> gradientColor = rfq3aa8.getGradientColor();
                if (gradientColor != null && (gradientDrawableFk0tr = fk0tr(gradientColor)) != null) {
                    this.ca3iT.setBackground(gradientDrawableFk0tr);
                }
                this.gmzPK.setRadius(p497q7.Lx1jI.mTWLV(24.0f, this.itemView.getContext()));
            }
            if (RNKsLmd.eszJ2B0a.hFmLjv(rfq3aa8.getBank().getIfsc())) {
                this.vskcqLTQ.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.itemView.getContext(), net.one97.paytm.passbook.SFMiYa.failed_themed));
                this.pz7TsV.setText(net.one97.paytm.passbook.Gyx10a.passbook_receive_money_not_supported);
                ConstraintLayout constraintLayout = this.fdmP9GD;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                constraintLayout.setBackgroundColor(UvR31Td.dUI84(context3, net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak));
                this.fdmP9GD.setOnClickListener(null);
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.fdmP9GD, false, 1, null);
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.bBHqyf, false, 1, null);
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(this.dNE3s);
            } else {
                Boolean boolIsPrimary = rfq3aa8.isPrimary();
                if (boolIsPrimary == null) {
                    ConstraintLayout constraintLayout2 = this.fdmP9GD;
                    Context context4 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    constraintLayout2.setBackgroundColor(UvR31Td.dUI84(context4, net.one97.paytm.passbook.Bv3FS.backgroundOffset2Medium));
                    this.fdmP9GD.setVisibility(0);
                    this.bBHqyf.setVisibility(4);
                } else if (boolIsPrimary.booleanValue()) {
                    ConstraintLayout constraintLayout3 = this.fdmP9GD;
                    Context context5 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    constraintLayout3.setBackgroundColor(UvR31Td.dUI84(context5, net.one97.paytm.passbook.Bv3FS.backgroundOffset2Medium));
                    this.fdmP9GD.setVisibility(0);
                    this.bBHqyf.setVisibility(0);
                } else {
                    this.fdmP9GD.setVisibility(8);
                }
            }
            Lg.MY3jR checkBalanceStatus = rfq3aa8.getCheckBalanceStatus();
            if (checkBalanceStatus != null) {
                if (checkBalanceStatus.isLoading()) {
                    d3penA();
                } else {
                    ceTXybVl();
                    String availableBalance = checkBalanceStatus.getAvailableBalance();
                    if (availableBalance != null && availableBalance.length() > 0) {
                        f4bPf(availableBalance);
                    }
                }
            }
            if (this.lxTJQA) {
                return;
            }
            List<UpiBannerItem> upiBanner = rfq3aa8.getUpiBanner();
            if (upiBanner == null) {
                ShimmerFrameLayout shimmerFrameLayout = this.sRtu3PUY;
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.yxejkub();
                    return;
                }
                return;
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.sRtu3PUY;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.mTWLV();
            }
            ShimmerFrameLayout shimmerFrameLayout3 = this.sRtu3PUY;
            if (shimmerFrameLayout3 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(shimmerFrameLayout3);
            }
            ydGaB1bU(upiBanner, rfq3aa8.getBank().getIfsc());
            this.lxTJQA = true;
        }
    }

    public final void f4bPf(String str) {
        String string;
        Context context;
        try {
            String strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(Double.parseDouble(str));
            if (strOsx7Pl0E != null) {
                TextView textView = this.zigsCJW;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ConstraintLayout constraintLayout = this.xnFvJEz;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                TextView textView2 = this.lw3QOa;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.lw3QOa;
                if (textView3 != null) {
                    View view = this.itemView;
                    if (view == null || (context = view.getContext()) == null || (string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_pass_rupee, strOsx7Pl0E)) == null) {
                        string = vCeOCsg.ForuREpfQL;
                    }
                    net.one97.paytm.passbook.utility.NUIvmoc.aNB31q(textView3, string, ".", null, null, Integer.valueOf(net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceTitle2), null, 44, null);
                }
                final TextView textView4 = this.i2VlO;
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                Context context2 = textView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                net.one97.paytm.passbook.utility.NUIvmoc.jdF33N(rNKsLmd.jdF33N(context2, strOsx7Pl0E), new Function1() { // from class: net.one97.paytm.passbook.upipassbook.IMpOqqn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ItX6BnZf.myMyVU(textView4, (String) obj);
                    }
                }, new Function0() { // from class: net.one97.paytm.passbook.upipassbook.PGzD6265
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItX6BnZf.sgXstV(textView4);
                    }
                });
            }
        } catch (Exception e10) {
            TextView textView5 = this.zigsCJW;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = this.xnFvJEz;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            TextView textView6 = this.lw3QOa;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void ydGaB1bU(List list, String str) {
        LinearLayout linearLayout;
        int i10 = 0;
        for (Object obj : CollectionsKt.take(list, 3)) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UpiBannerItem aAnYcst = (UpiBannerItem) obj;
            if (i10 == 0) {
                linearLayout = this.ytgMq;
            } else if (i10 != 1) {
                linearLayout = i10 != 2 ? null : this.gzG2nSGx;
            } else {
                linearLayout = this.nhkrxQ;
            }
            if (linearLayout != null) {
                if (aNB31q(str, aAnYcst.getUrl())) {
                    net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(linearLayout);
                } else {
                    z3luKc(aAnYcst, "Position" + i11, linearLayout);
                }
            }
            i10 = i11;
        }
    }

    public final void z3luKc(final UpiBannerItem aAnYcst, final String str, LinearLayout linearLayout) {
        if (aAnYcst != null && linearLayout != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), aAnYcst.getImage_url(), null, 2, null);
            Drawable fallabackDrawable = aAnYcst.getFallabackDrawable();
            if (fallabackDrawable != null) {
                c1237MY3jRU4hrVG5i.zPJpxWz(fallabackDrawable);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, (ImageView) linearLayout.findViewById(net.one97.paytm.passbook.U080F.item_image), null, 2, null);
            ((TextView) linearLayout.findViewById(net.one97.paytm.passbook.U080F.item_title)).setText(aAnYcst.getName());
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.AliKj1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.egsKh(aAnYcst, this, str, view);
                }
            });
        }
        LinearLayout linearLayout2 = this.kEFka3;
        if (linearLayout2 != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(linearLayout2, false, 1, null);
        }
    }
}
