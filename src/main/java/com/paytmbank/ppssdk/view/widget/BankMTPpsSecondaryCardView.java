package com.paytmbank.ppssdk.view.widget;

import M8.AliKj1I;
import M8.Ctz0A;
import M8.KPH7ZX6;
import M8.KeEzd6Yp;
import M8.MwFCYRl;
import M8.ROakya;
import M8.SiyNFU;
import M8.SvaBAkIt;
import M8.UhFXwfhx;
import M8.WNxFDvX;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.view.widget.BankMTPpsSecondaryCardView;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00106\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/paytmbank/ppssdk/view/widget/BankMTPpsSecondaryCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "", "setData", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "sharedViewModel", "setSharedViewModel", "(Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;)V", "Lcom/paytmbank/ppssdk/R0;", "analyticsViewModel", "setAnalyticsViewModel", "(Lcom/paytmbank/ppssdk/R0;)V", "", "i2VlO", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "LM8/UhFXwfhx;", "zigsCJW", "Lkotlin/Lazy;", "getBinding", "()LM8/UhFXwfhx;", "binding", "Landroid/view/View;", "bBHqyf", "Landroid/view/View;", "getCbButtonView", "()Landroid/view/View;", "setCbButtonView", "(Landroid/view/View;)V", "cbButtonView", "Landroid/view/ViewGroup;", "xnFvJEz", "Landroid/view/ViewGroup;", "getCbvParent", "()Landroid/view/ViewGroup;", "setCbvParent", "(Landroid/view/ViewGroup;)V", "cbvParent", "cOkM2", "getCbvTextView", "setCbvTextView", "cbvTextView", "LM8/AliKj1I;", "sRtu3PUY", "LM8/AliKj1I;", "getCbvParentBinding", "()LM8/AliKj1I;", "setCbvParentBinding", "(LM8/AliKj1I;)V", "cbvParentBinding", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMTPpsSecondaryCardView extends CardView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public View cbButtonView;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public View cbvTextView;
    public BankPPSPostTxnEventSharedViewModelBankPPS ca3iT;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String TAG;
    public BankPPSPostTransactionUIDataModel lw3QOa;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AliKj1I cbvParentBinding;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ViewGroup cbvParent;
    public R0 ytgMq;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankMTPpsSecondaryCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final UhFXwfhx getBinding() {
        return (UhFXwfhx) this.binding.getValue();
    }

    public static final UhFXwfhx osx7Pl0E(Context context, BankMTPpsSecondaryCardView bankMTPpsSecondaryCardView) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(SvaBAkIt.bank_pps_secondary_card_view, (ViewGroup) bankMTPpsSecondaryCardView, false);
        bankMTPpsSecondaryCardView.addView(viewInflate);
        int i10 = KeEzd6Yp.cardTitleTv;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
        if (textView != null) {
            i10 = KeEzd6Yp.conRefId;
            if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                i10 = KeEzd6Yp.copyTv;
                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                if (textView2 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.divider1))) != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.divider2))) != null) {
                    i10 = KeEzd6Yp.layoutRefNum;
                    if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                        i10 = KeEzd6Yp.meta_info_list;
                        LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(viewInflate, i10);
                        if (linearLayout != null) {
                            i10 = KeEzd6Yp.refIdLabel;
                            TextView textView3 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                            if (textView3 != null) {
                                i10 = KeEzd6Yp.refIdNumber;
                                TextView textView4 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                if (textView4 != null) {
                                    i10 = KeEzd6Yp.referenceDescTv;
                                    TextView textView5 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                    if (textView5 != null) {
                                        i10 = KeEzd6Yp.timeAndDateTv;
                                        TextView textView6 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                        if (textView6 != null) {
                                            i10 = KeEzd6Yp.timelineLl;
                                            LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(viewInflate, i10);
                                            if (linearLayout2 != null) {
                                                i10 = KeEzd6Yp.topGl;
                                                if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                    i10 = KeEzd6Yp.tvUmn;
                                                    TextView textView7 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                    if (textView7 != null) {
                                                        i10 = KeEzd6Yp.tvUmnCopy;
                                                        TextView textView8 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                        if (textView8 != null) {
                                                            return new UhFXwfhx((ConstraintLayout) viewInflate, textView, textView2, viewEszJ2B0a, viewEszJ2B0a2, linearLayout, textView3, textView4, textView5, textView6, linearLayout2, textView7, textView8);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public static final void rjljd6i(BankMTPpsSecondaryCardView bankMTPpsSecondaryCardView, BankPPSCTA bankPPSCTA, View view) {
        if (bankMTPpsSecondaryCardView.ytgMq != null) {
            Context context = bankMTPpsSecondaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = bankMTPpsSecondaryCardView.lw3QOa;
            Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("secondary_card_cta_clicked", "eventDescription");
            Ctz0A ctz0AELbhX59K = new Ctz0A("secondary_card_cta_clicked").eLbhX59K("event_action", "secondary_card_cta_clicked");
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AELbhX59K.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY(bankPPSCTA.getLabel(), 6);
        }
        if (Intrinsics.areEqual(bankPPSCTA.getDeeplink(), "CHECK_BALANCE")) {
            bankMTPpsSecondaryCardView.cbButtonView = view;
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankMTPpsSecondaryCardView.ca3iT;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.ctaClicked(bankPPSCTA);
        }
    }

    public static final void zPJpxWz(BankMTPpsSecondaryCardView bankMTPpsSecondaryCardView, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, View view) {
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        String referenceNo;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        if (bankMTPpsSecondaryCardView.ytgMq != null) {
            Context context = bankMTPpsSecondaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("txn_id_copy_cta_clicked", "eventDescription");
            Ctz0A ctz0AEszJ2B0a = new Ctz0A("txn_id_copy_cta_clicked").eLbhX59K("event_action", "txn_id_copy_cta_clicked").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY("Copy Text", 6);
        }
        BankPPSTxnMeta bankPPSTxnMeta = bankPPSPostTransactionUIDataModel.getBankPPSTxnMeta();
        if (bankPPSTxnMeta == null || (bankPPSTxnReferenceInfo = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) == null || (referenceNo = bankPPSTxnReferenceInfo.getReferenceNo()) == null || (bankPPSPostTxnEventSharedViewModelBankPPS = bankMTPpsSecondaryCardView.ca3iT) == null) {
            return;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.copyTextToClipBoard(referenceNo, false);
    }

    public final void dUI84() {
        ViewParent parent;
        View view = this.cbButtonView;
        if (view == null || (parent = view.getParent()) == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.cbvParent = viewGroup;
        View viewEszJ2B0a = WNxFDvX.eszJ2B0a(viewGroup, SvaBAkIt.bank_pps_layout_fetch_avail_balance_cta);
        this.cbvTextView = viewEszJ2B0a;
        if (viewEszJ2B0a != null) {
            int i10 = KeEzd6Yp.amountTv;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i10);
            if (textView != null) {
                i10 = KeEzd6Yp.balGroup;
                Group group = (Group) AAnYcst.eszJ2B0a(viewEszJ2B0a, i10);
                if (group != null) {
                    i10 = KeEzd6Yp.fetchingBalanceTv;
                    if (((TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i10)) != null) {
                        i10 = KeEzd6Yp.progress;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i10);
                        if (lottieAnimationView != null) {
                            i10 = KeEzd6Yp.progressGroup;
                            Group group2 = (Group) AAnYcst.eszJ2B0a(viewEszJ2B0a, i10);
                            if (group2 != null) {
                                this.cbvParentBinding = new AliKj1I((ConstraintLayout) viewEszJ2B0a, textView, group, lottieAnimationView, group2);
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i10)));
        }
        View view2 = this.cbvTextView;
        if (view2 != null) {
            View view3 = this.cbButtonView;
            view2.setLayoutParams(view3 != null ? view3.getLayoutParams() : null);
        }
        View view4 = this.cbButtonView;
        if (view4 != null) {
            BankPpsExtensions.INSTANCE.gone(view4);
        }
        ViewGroup viewGroup2 = this.cbvParent;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        ViewGroup viewGroup3 = this.cbvParent;
        if (viewGroup3 != null) {
            viewGroup3.addView(this.cbButtonView);
        }
        ViewGroup viewGroup4 = this.cbvParent;
        if (viewGroup4 != null) {
            viewGroup4.addView(this.cbvTextView);
        }
        View view5 = this.cbvTextView;
        if (view5 != null) {
            BankPpsExtensions.INSTANCE.show(view5);
        }
    }

    public final View getCbButtonView() {
        return this.cbButtonView;
    }

    public final ViewGroup getCbvParent() {
        return this.cbvParent;
    }

    public final AliKj1I getCbvParentBinding() {
        return this.cbvParentBinding;
    }

    public final View getCbvTextView() {
        return this.cbvTextView;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void oZ7qYn(LinearLayout linearLayout, final BankPPSCTA bankPPSCTA) {
        TextView textView = new TextView(linearLayout.getContext());
        BankPpsExtensions.INSTANCE.setCTABg(textView, bankPPSCTA.getTheme());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i10 = KPH7ZX6.bank_pps_dimen_10dp;
        Intrinsics.checkNotNullParameter(context, "<this>");
        layoutParams.setMargins(0, 0, 0, context.getResources().getDimensionPixelSize(i10));
        textView.setLayoutParams(layoutParams);
        textView.setText(bankPPSCTA.getLabel());
        if (Intrinsics.areEqual(bankPPSCTA.getDeeplink(), "CHECK_BALANCE")) {
            this.cbButtonView = textView.getRootView();
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: Q8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankMTPpsSecondaryCardView.rjljd6i(this.njNibPNp, bankPPSCTA, view);
            }
        });
        linearLayout.addView(textView);
    }

    public final void q1ORKN(ArrayList arrayList, String str) {
        View progressLine;
        BankPPSCTA bankPPSCTA;
        ArrayList arrayList2 = arrayList;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            LinearLayout timelineLl = getBinding().zigsCJW;
            Intrinsics.checkNotNullExpressionValue(timelineLl, "timelineLl");
            bankPpsExtensions.gone(timelineLl);
            return;
        }
        BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
        LinearLayout timelineLl2 = getBinding().zigsCJW;
        Intrinsics.checkNotNullExpressionValue(timelineLl2, "timelineLl");
        bankPpsExtensions2.show(timelineLl2);
        getBinding().zigsCJW.removeAllViews();
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            BankPPSTimeline bankPPSTimeline = (BankPPSTimeline) obj;
            LinearLayout timelineLl3 = getBinding().zigsCJW;
            Intrinsics.checkNotNullExpressionValue(timelineLl3, "timelineLl");
            View viewEszJ2B0a = WNxFDvX.eszJ2B0a(timelineLl3, SvaBAkIt.bank_pps_timeline_node_item);
            int i13 = KeEzd6Yp.bottomGl;
            if (((Guideline) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13)) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewEszJ2B0a;
                i13 = KeEzd6Yp.ctasLl;
                LinearLayout ctasLl = (LinearLayout) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                if (ctasLl != null) {
                    i13 = KeEzd6Yp.descTv;
                    TextView descTv = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                    if (descTv != null && (progressLine = AAnYcst.eszJ2B0a(viewEszJ2B0a, (i13 = KeEzd6Yp.progressLine))) != null) {
                        i13 = KeEzd6Yp.statusIv;
                        ImageView statusIv = (ImageView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                        if (statusIv != null) {
                            i13 = KeEzd6Yp.titleTv;
                            TextView titleTv = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                            if (titleTv != null) {
                                Intrinsics.checkNotNullExpressionValue(new SiyNFU(constraintLayout, ctasLl, descTv, progressLine, statusIv, titleTv), "bind(...)");
                                Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
                                WNxFDvX.aXYSYCVY(titleTv, bankPPSTimeline.getTitle());
                                String message = bankPPSTimeline.getMessage();
                                if (message == null || message.length() == 0) {
                                    descTv.setVisibility(8);
                                } else {
                                    Intrinsics.checkNotNullExpressionValue(descTv, "descTv");
                                    String message2 = bankPPSTimeline.getMessage();
                                    if (message2 == null) {
                                        message2 = "";
                                    }
                                    WNxFDvX.aXYSYCVY(descTv, message2);
                                    descTv.setVisibility(0);
                                }
                                BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                                int statusNodeStatusDrawable = bankMTPpsUtils.getStatusNodeStatusDrawable(bankPPSTimeline.getNodeStatusRes());
                                String imageurl = bankPPSTimeline.getImageurl();
                                if (imageurl == null || imageurl.length() == 0) {
                                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                                    Context context = getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA(str, str + "post-transaction"), Integer.valueOf(statusNodeStatusDrawable), null, 2, null).aB0u11(Integer.valueOf(statusNodeStatusDrawable)).zPJpxWz(Integer.valueOf(statusNodeStatusDrawable)).osx7Pl0E(), statusIv, null, 2, null);
                                } else {
                                    String imageurl2 = bankPPSTimeline.getImageurl();
                                    if (imageurl2 != null) {
                                        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
                                        bankMTPpsUtils.loadImagewithErrorIcon(imageurl2, statusIv, statusNodeStatusDrawable);
                                    }
                                }
                                ArrayList<BankPPSCTA> bankPPSCTAS = bankPPSTimeline.getBankPPSCTAS();
                                if (bankPPSCTAS != null && (bankPPSCTA = (BankPPSCTA) CollectionsKt.firstOrNull((List) bankPPSCTAS)) != null) {
                                    int i14 = MwFCYRl.eszJ2B0a[bankPPSCTA.getType().ordinal()];
                                    if (i14 != 1 && i14 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Intrinsics.checkNotNullExpressionValue(ctasLl, "ctasLl");
                                    oZ7qYn(ctasLl, bankPPSCTA);
                                }
                                if (i11 == arrayList.size() - 1) {
                                    BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
                                    Intrinsics.checkNotNullExpressionValue(progressLine, "progressLine");
                                    bankPpsExtensions3.gone(progressLine);
                                }
                                getBinding().zigsCJW.addView(viewEszJ2B0a);
                                arrayList2 = arrayList;
                                i11 = i12;
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i13)));
        }
    }

    public final void qLLw0g(String availableBalance) {
        TextView textView;
        Group group;
        Intrinsics.checkNotNullParameter(availableBalance, "availableBalance");
        View view = this.cbButtonView;
        Object tag = view != null ? view.getTag() : null;
        View view2 = this.cbvTextView;
        if (view2 != null) {
            view2.getId();
        }
        Objects.toString(tag);
        dUI84();
        uTIfLNK0();
        AliKj1I aliKj1I = this.cbvParentBinding;
        if (aliKj1I != null && (group = aliKj1I.gmzPK) != null) {
            BankPpsExtensions.INSTANCE.show(group);
        }
        AliKj1I aliKj1I2 = this.cbvParentBinding;
        if (aliKj1I2 == null || (textView = aliKj1I2.vo5p9AUA) == null) {
            return;
        }
        WNxFDvX.aXYSYCVY(textView, availableBalance);
    }

    public final void setAnalyticsViewModel(R0 analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.ytgMq = analyticsViewModel;
    }

    public final void setCbButtonView(View view) {
        this.cbButtonView = view;
    }

    public final void setCbvParent(ViewGroup viewGroup) {
        this.cbvParent = viewGroup;
    }

    public final void setCbvParentBinding(AliKj1I aliKj1I) {
        this.cbvParentBinding = aliKj1I;
    }

    public final void setCbvTextView(View view) {
        this.cbvTextView = view;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    public final void setData(final BankPPSPostTransactionUIDataModel data) {
        String header;
        String referenceDescription;
        ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo2;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo3;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo4;
        String referenceNo;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo5;
        String referenceLabel;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo6;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo7;
        String referenceDescription2;
        String header2;
        if (data == null) {
            BankPpsExtensions.INSTANCE.gone(this);
            return;
        }
        BankPPSTxnMeta bankPPSTxnMeta = data.getBankPPSTxnMeta();
        ArrayList<BankPPSTimeline> timeLine = bankPPSTxnMeta != null ? bankPPSTxnMeta.getTimeLine() : null;
        if (timeLine == null || timeLine.isEmpty() || data.isFdProcessing()) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            View divider1 = getBinding().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(divider1, "divider1");
            bankPpsExtensions.gone(divider1);
        } else {
            BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
            View divider2 = getBinding().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(divider2, "divider1");
            bankPpsExtensions2.show(divider2);
        }
        BankPPSTxnMeta bankPPSTxnMeta2 = data.getBankPPSTxnMeta();
        ArrayList<BankPPSTimeline> timeLine2 = bankPPSTxnMeta2 != null ? bankPPSTxnMeta2.getTimeLine() : null;
        if (timeLine2 == null || timeLine2.isEmpty()) {
            BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
            View divider3 = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(divider3, "divider2");
            bankPpsExtensions3.gone(divider3);
        } else {
            BankPPSTxnMeta bankPPSTxnMeta3 = data.getBankPPSTxnMeta();
            ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo2 = bankPPSTxnMeta3 != null ? bankPPSTxnMeta3.getBankPPPSMetaInfo() : null;
            if (bankPPPSMetaInfo2 == null || bankPPPSMetaInfo2.isEmpty()) {
                BankPpsExtensions bankPpsExtensions4 = BankPpsExtensions.INSTANCE;
                View divider4 = getBinding().xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(divider4, "divider2");
                bankPpsExtensions4.gone(divider4);
            } else {
                BankPpsExtensions bankPpsExtensions5 = BankPpsExtensions.INSTANCE;
                View divider5 = getBinding().xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(divider5, "divider2");
                bankPpsExtensions5.show(divider5);
            }
        }
        this.lw3QOa = data;
        if (data.isFdProcessing()) {
            getBinding().vo5p9AUA.setVisibility(8);
            getBinding().pz7TsV.setVisibility(8);
            getBinding().vskcqLTQ.setVisibility(8);
            getBinding().dNE3s.setVisibility(8);
            getBinding().gmzPK.setVisibility(8);
            getBinding().i2VlO.setVisibility(8);
            BankPpsExtensions bankPpsExtensions6 = BankPpsExtensions.INSTANCE;
            LinearLayout metaInfoList = getBinding().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(metaInfoList, "metaInfoList");
            bankPpsExtensions6.gone(metaInfoList);
            TextView tvUmn = getBinding().ca3iT;
            Intrinsics.checkNotNullExpressionValue(tvUmn, "tvUmn");
            bankPpsExtensions6.gone(tvUmn);
            TextView tvUmnCopy = getBinding().bBHqyf;
            Intrinsics.checkNotNullExpressionValue(tvUmnCopy, "tvUmnCopy");
            bankPpsExtensions6.gone(tvUmnCopy);
        } else {
            TextView cardTitleTv = getBinding().vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(cardTitleTv, "cardTitleTv");
            BankPPSTxnMeta bankPPSTxnMeta4 = data.getBankPPSTxnMeta();
            if (bankPPSTxnMeta4 == null || (header = bankPPSTxnMeta4.getHeader()) == null) {
                header = "";
            }
            WNxFDvX.aXYSYCVY(cardTitleTv, header);
            TextView textView = getBinding().vo5p9AUA;
            BankPPSTxnMeta bankPPSTxnMeta5 = data.getBankPPSTxnMeta();
            textView.setVisibility((bankPPSTxnMeta5 == null || (header2 = bankPPSTxnMeta5.getHeader()) == null || header2.length() == 0) ? 8 : 0);
            BankPpsExtensions bankPpsExtensions7 = BankPpsExtensions.INSTANCE;
            TextView tvUmn2 = getBinding().ca3iT;
            Intrinsics.checkNotNullExpressionValue(tvUmn2, "tvUmn");
            bankPpsExtensions7.gone(tvUmn2);
            TextView tvUmnCopy2 = getBinding().bBHqyf;
            Intrinsics.checkNotNullExpressionValue(tvUmnCopy2, "tvUmnCopy");
            bankPpsExtensions7.gone(tvUmnCopy2);
            TextView textView2 = getBinding().dNE3s;
            BankPPSTxnMeta bankPPSTxnMeta6 = data.getBankPPSTxnMeta();
            textView2.setVisibility((bankPPSTxnMeta6 == null || (bankPPSTxnReferenceInfo7 = bankPPSTxnMeta6.getBankPPSTxnReferenceInfo()) == null || (referenceDescription2 = bankPPSTxnReferenceInfo7.getReferenceDescription()) == null || referenceDescription2.length() == 0) ? 8 : 0);
            TextView referenceDescTv = getBinding().dNE3s;
            Intrinsics.checkNotNullExpressionValue(referenceDescTv, "referenceDescTv");
            BankPPSTxnMeta bankPPSTxnMeta7 = data.getBankPPSTxnMeta();
            if (bankPPSTxnMeta7 == null || (bankPPSTxnReferenceInfo6 = bankPPSTxnMeta7.getBankPPSTxnReferenceInfo()) == null || (referenceDescription = bankPPSTxnReferenceInfo6.getReferenceDescription()) == null) {
                referenceDescription = "";
            }
            WNxFDvX.aXYSYCVY(referenceDescTv, referenceDescription);
            TextView textView3 = getBinding().vskcqLTQ;
            BankPPSTxnMeta bankPPSTxnMeta8 = data.getBankPPSTxnMeta();
            textView3.setVisibility((bankPPSTxnMeta8 == null || (bankPPSTxnReferenceInfo5 = bankPPSTxnMeta8.getBankPPSTxnReferenceInfo()) == null || (referenceLabel = bankPPSTxnReferenceInfo5.getReferenceLabel()) == null || referenceLabel.length() == 0) ? 8 : 0);
            TextView textView4 = getBinding().pz7TsV;
            BankPPSTxnMeta bankPPSTxnMeta9 = data.getBankPPSTxnMeta();
            textView4.setVisibility((bankPPSTxnMeta9 == null || (bankPPSTxnReferenceInfo4 = bankPPSTxnMeta9.getBankPPSTxnReferenceInfo()) == null || (referenceNo = bankPPSTxnReferenceInfo4.getReferenceNo()) == null || referenceNo.length() == 0) ? 8 : 0);
            TextView textView5 = getBinding().vskcqLTQ;
            BankPPSTxnMeta bankPPSTxnMeta10 = data.getBankPPSTxnMeta();
            textView5.setText((bankPPSTxnMeta10 == null || (bankPPSTxnReferenceInfo3 = bankPPSTxnMeta10.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo3.getReferenceLabel());
            TextView textView6 = getBinding().pz7TsV;
            BankPPSTxnMeta bankPPSTxnMeta11 = data.getBankPPSTxnMeta();
            textView6.setText((bankPPSTxnMeta11 == null || (bankPPSTxnReferenceInfo2 = bankPPSTxnMeta11.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo2.getReferenceNo());
            TextView textView7 = getBinding().gmzPK;
            BankPPSTxnMeta bankPPSTxnMeta12 = data.getBankPPSTxnMeta();
            textView7.setVisibility((bankPPSTxnMeta12 == null || (bankPPSTxnReferenceInfo = bankPPSTxnMeta12.getBankPPSTxnReferenceInfo()) == null || !bankPPSTxnReferenceInfo.getIstxnNoCopyEnabled()) ? 8 : 0);
            getBinding().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Q8.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankMTPpsSecondaryCardView.zPJpxWz(this.njNibPNp, data, view);
                }
            });
            getBinding().i2VlO.setVisibility(0);
            getBinding().i2VlO.setText(BankMTPpsUtils.INSTANCE.getDateFromMiliSeconds(Long.valueOf(Long.parseLong(data.getTimeStamp())), "dd MMM yyyy , hh:mm aa"));
            BankPPSTxnMeta bankPPSTxnMeta13 = data.getBankPPSTxnMeta();
            if (bankPPSTxnMeta13 != null && (bankPPPSMetaInfo = bankPPSTxnMeta13.getBankPPPSMetaInfo()) != null) {
                if (!bankPPPSMetaInfo.isEmpty()) {
                    LinearLayout metaInfoList2 = getBinding().fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(metaInfoList2, "metaInfoList");
                    bankPpsExtensions7.show(metaInfoList2);
                    getBinding().fdmP9GD.removeAllViews();
                    int size = bankPPPSMetaInfo.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        BankPPPSMetaInfo bankPPPSMetaInfo3 = bankPPPSMetaInfo.get(i10);
                        i10++;
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BankPPPSMetaInfo bankPPPSMetaInfo4 = bankPPPSMetaInfo3;
                        LinearLayout metaInfoList3 = getBinding().fdmP9GD;
                        Intrinsics.checkNotNullExpressionValue(metaInfoList3, "metaInfoList");
                        View viewEszJ2B0a = WNxFDvX.eszJ2B0a(metaInfoList3, SvaBAkIt.bank_pps_meta_info_node_item);
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewEszJ2B0a;
                        int i13 = KeEzd6Yp.ctasMi;
                        LinearLayout ctasMi = (LinearLayout) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                        if (ctasMi != null) {
                            i13 = KeEzd6Yp.metaLabelTv;
                            TextView metaLabelTv = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                            if (metaLabelTv != null) {
                                Intrinsics.checkNotNullExpressionValue(new ROakya(constraintLayout, ctasMi, metaLabelTv), "bind(...)");
                                Intrinsics.checkNotNullExpressionValue(metaLabelTv, "metaLabelTv");
                                String label = bankPPPSMetaInfo4.getLabel();
                                if (label == null) {
                                    label = "";
                                }
                                WNxFDvX.aXYSYCVY(metaLabelTv, label);
                                String label2 = bankPPPSMetaInfo4.getLabel();
                                metaLabelTv.setVisibility((label2 == null || label2.length() == 0) ? 8 : 0);
                                BankPPSCTA bankPPSCTA = bankPPPSMetaInfo4.getBankPPSCTA();
                                if (bankPPSCTA != null) {
                                    int i14 = MwFCYRl.eszJ2B0a[bankPPSCTA.getType().ordinal()];
                                    if (i14 == 1) {
                                        Intrinsics.checkNotNullExpressionValue(ctasMi, "ctasMi");
                                        oZ7qYn(ctasMi, bankPPPSMetaInfo4.getBankPPSCTA());
                                    } else {
                                        if (i14 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Intrinsics.checkNotNullExpressionValue(ctasMi, "ctasMi");
                                        oZ7qYn(ctasMi, bankPPPSMetaInfo4.getBankPPSCTA());
                                    }
                                }
                                getBinding().fdmP9GD.addView(viewEszJ2B0a);
                                i11 = i12;
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i13)));
                    }
                }
                LinearLayout metaInfoList4 = getBinding().fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(metaInfoList4, "metaInfoList");
                bankPpsExtensions7.gone(metaInfoList4);
            }
        }
        BankPPSTxnMeta bankPPSTxnMeta14 = data.getBankPPSTxnMeta();
        q1ORKN(bankPPSTxnMeta14 != null ? bankPPSTxnMeta14.getTimeLine() : null, data.getSource().toString());
    }

    public final void setSharedViewModel(BankPPSPostTxnEventSharedViewModelBankPPS sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.ca3iT = sharedViewModel;
    }

    public final void uTIfLNK0() {
        Group group;
        Group group2;
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        AliKj1I aliKj1I = this.cbvParentBinding;
        bankMTPpsUtils.stopWalletLoader(aliKj1I != null ? aliKj1I.zYD7SXW6 : null);
        AliKj1I aliKj1I2 = this.cbvParentBinding;
        if (aliKj1I2 != null && (group2 = aliKj1I2.xINpNt2d) != null) {
            BankPpsExtensions.INSTANCE.gone(group2);
        }
        AliKj1I aliKj1I3 = this.cbvParentBinding;
        if (aliKj1I3 == null || (group = aliKj1I3.gmzPK) == null) {
            return;
        }
        BankPpsExtensions.INSTANCE.gone(group);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankMTPpsSecondaryCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankMTPpsSecondaryCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankMTPpsSecondaryCardView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "MTPPSDK";
        this.binding = LazyKt.lazy(new Function0() { // from class: Q8.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankMTPpsSecondaryCardView.osx7Pl0E(context, this);
            }
        });
    }
}
