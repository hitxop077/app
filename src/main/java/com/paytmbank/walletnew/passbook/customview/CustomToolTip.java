package com.paytmbank.walletnew.passbook.customview;

import Ac.HicDZW;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.walletnew.C1os3;
import com.paytmbank.walletnew.Euf8CtfI;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.NUIvmoc;
import com.paytmbank.walletnew.Response;
import com.paytmbank.walletnew.SpendAnalyticsDistribution;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VaWqGHV;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJM\u0010\u001a\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00100\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010'R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/paytmbank/walletnew/passbook/customview/CustomToolTip;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "chartPositions", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/LQxb1W8;", "Lkotlin/collections/ArrayList;", "amountList", "position", "Lcom/paytmbank/walletnew/VaWqGHV;", "spendAnalyticsPresenter", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "tvAmtSpent", "", "chartType", "", "aXYSYCVY", "([ILjava/util/ArrayList;ILcom/paytmbank/walletnew/VaWqGHV;Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;Ljava/lang/String;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "eszJ2B0a", "()V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "mView", "vo5p9AUA", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "tvPopupCategory", "Landroidx/constraintlayout/widget/ConstraintLayout;", "gmzPK", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootRl", "zYD7SXW6", "tvPopupAmount", "xINpNt2d", "tvPopupTotalPayments", "fdmP9GD", "I", "mHeight", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomToolTip extends RelativeLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int mHeight;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ConstraintLayout rootRl;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public WalletRoboTextView tvPopupCategory;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public WalletRoboTextView tvPopupTotalPayments;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public WalletRoboTextView tvPopupAmount;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomToolTip(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void aXYSYCVY(int[] chartPositions, ArrayList amountList, int position, VaWqGHV spendAnalyticsPresenter, WalletRoboTextView tvAmtSpent, String chartType) {
        String str;
        String cnt;
        Intrinsics.checkNotNullParameter(chartPositions, "chartPositions");
        Intrinsics.checkNotNullParameter(amountList, "amountList");
        Intrinsics.checkNotNullParameter(spendAnalyticsPresenter, "spendAnalyticsPresenter");
        Intrinsics.checkNotNullParameter(tvAmtSpent, "tvAmtSpent");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        try {
            Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), VxC6IxVA.wallet_pass_tooltip_bg);
            int iBsO5Vo = Lx1jI.bsO5Vo(170);
            if (chartPositions.length > 1) {
                if (chartPositions[1] - iBsO5Vo >= 0) {
                    ViewGroup.LayoutParams layoutParams = getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = chartPositions[1] - iBsO5Vo;
                    WalletRoboTextView walletRoboTextView = this.tvPopupCategory;
                    if (walletRoboTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPopupCategory");
                        walletRoboTextView = null;
                    }
                    walletRoboTextView.setPadding(0, 0, 0, 0);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = chartPositions[1] + NUIvmoc.eszJ2B0a(130.0f, getContext());
                    drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), VxC6IxVA.wallet_pass_tooltip_bg_flipped);
                    WalletRoboTextView walletRoboTextView2 = this.tvPopupCategory;
                    if (walletRoboTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPopupCategory");
                        walletRoboTextView2 = null;
                    }
                    walletRoboTextView2.setPadding(0, Lx1jI.mTWLV(10.0f, getContext()), 0, 0);
                }
            }
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).leftMargin = NUIvmoc.eszJ2B0a(14.0f, getContext());
            ConstraintLayout constraintLayout = this.rootRl;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootRl");
                constraintLayout = null;
            }
            constraintLayout.setBackground(drawableOsx7Pl0E);
            Response response = (amountList.isEmpty() || amountList.size() <= position) ? null : (Response) amountList.get(position);
            if (response != null) {
                ArrayList arrayListELbhX59K = spendAnalyticsPresenter.eLbhX59K(amountList, tvAmtSpent);
                if (arrayListELbhX59K.size() > position) {
                    str = arrayListELbhX59K.get(position) + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE;
                } else {
                    str = "";
                }
                if (chartType.contentEquals("money_spent_chart")) {
                    WalletRoboTextView walletRoboTextView3 = this.tvPopupCategory;
                    if (walletRoboTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPopupCategory");
                        walletRoboTextView3 = null;
                    }
                    SpendAnalyticsDistribution distribution = response.getDistribution();
                    walletRoboTextView3.setText((distribution != null ? distribution.getKey() : null) + " " + str);
                } else if (chartType.contentEquals("money_received_chart")) {
                    WalletRoboTextView walletRoboTextView4 = this.tvPopupCategory;
                    if (walletRoboTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPopupCategory");
                        walletRoboTextView4 = null;
                    }
                    C1os3 c1os3 = C1os3.eszJ2B0a;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    SpendAnalyticsDistribution distribution2 = response.getDistribution();
                    walletRoboTextView4.setText(c1os3.aXYSYCVY(context, distribution2 != null ? distribution2.getKey() : null) + " " + str);
                }
                WalletRoboTextView walletRoboTextView5 = this.tvPopupAmount;
                if (walletRoboTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPopupAmount");
                    walletRoboTextView5 = null;
                }
                SpendAnalyticsDistribution distribution3 = response.getDistribution();
                String strOsx7Pl0E = NUIvmoc.osx7Pl0E(distribution3 != null ? distribution3.getSum() : null);
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getFormattedAmount(...)");
                walletRoboTextView5.setText("₹" + StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null));
                SpendAnalyticsDistribution distribution4 = response.getDistribution();
                if (distribution4 == null || (cnt = distribution4.getCnt()) == null || !cnt.contentEquals("1")) {
                    WalletRoboTextView walletRoboTextView6 = this.tvPopupTotalPayments;
                    if (walletRoboTextView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPopupTotalPayments");
                        walletRoboTextView6 = null;
                    }
                    SpendAnalyticsDistribution distribution5 = response.getDistribution();
                    walletRoboTextView6.setText((distribution5 != null ? distribution5.getCnt() : null) + " Transfers");
                    return;
                }
                WalletRoboTextView walletRoboTextView7 = this.tvPopupTotalPayments;
                if (walletRoboTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPopupTotalPayments");
                    walletRoboTextView7 = null;
                }
                SpendAnalyticsDistribution distribution6 = response.getDistribution();
                walletRoboTextView7.setText((distribution6 != null ? distribution6.getCnt() : null) + " Transfer");
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final void eszJ2B0a() {
        removeAllViews();
        View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_sa_chart_popup, (ViewGroup) this, false);
        this.mView = viewInflate;
        View view = null;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            viewInflate = null;
        }
        this.tvPopupCategory = (WalletRoboTextView) viewInflate.findViewById(IN53Wicu.tvPopupCategory);
        View view2 = this.mView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view2 = null;
        }
        int i10 = IN53Wicu.rootRl;
        this.rootRl = (ConstraintLayout) view2.findViewById(i10);
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        this.tvPopupAmount = (WalletRoboTextView) view3.findViewById(IN53Wicu.tvPopupAmount);
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        this.tvPopupTotalPayments = (WalletRoboTextView) view4.findViewById(IN53Wicu.tvPopupTotalPayments);
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        this.rootRl = (ConstraintLayout) view5.findViewById(i10);
        View view6 = this.mView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view6 = null;
        }
        ImageView imageView = (ImageView) view6.findViewById(IN53Wicu.ivPopupImage);
        if (imageView != null) {
            Euf8CtfI.eszJ2B0a.eLbhX59K(imageView);
        }
        View view7 = this.mView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view = view7;
        }
        addView(view);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mHeight = View.MeasureSpec.getSize(heightMeasureSpec);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomToolTip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomToolTip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        eszJ2B0a();
    }
}
