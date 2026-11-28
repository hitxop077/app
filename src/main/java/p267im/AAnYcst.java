package p267im;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.W7Cnq5;
import androidx.core.view.B7egvu;
import androidx.core.widget.Lx1jI;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import p269io.reactivex.rxjava3.subjects.RFQ3AA8;
import p298jm.XbU7b;
import p360lm.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends XbU7b {
    public final String sRtu3PUY;

    public static final void sgXstV(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    @Override // p267im.XbU7b
    public void onBind(int i10) {
        Object[] objArr;
        LinearLayout linearLayoutC1pvtY = c1pvtY();
        if (linearLayoutC1pvtY != null) {
            linearLayoutC1pvtY.removeAllViews();
        }
        if (i10 == 0) {
            if (Intrinsics.areEqual(eImdmIyv().getItemStatus(), "6")) {
                eTQUrp().setVisibility(8);
                nyeBEo().setVisibility(0);
                nyeBEo().setImageResource(Bv3FS.ic_os_status_previous_type2);
            } else {
                eTQUrp().setImageResource(Bv3FS.ic_os_status_success_type2);
            }
            TextView textViewZ3luKc = z3luKc();
            CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl = ceTXybVl();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textViewZ3luKc.setText(cJROrderSummaryViewModelCeTXybVl.f4bPf(context));
            Lx1jI.mTWLV(z3luKc(), NUIvmoc.OSPreviousStatusTitle);
            CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl2 = ceTXybVl();
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLeZeY = cJROrderSummaryViewModelCeTXybVl2.leZeY(context2);
            if (!TextUtils.isEmpty(strLeZeY)) {
                wtGiK9b().setText(strLeZeY);
                wtGiK9b().setVisibility(0);
            }
            if (Intrinsics.areEqual(eImdmIyv().getItemStatus(), "6") || Intrinsics.areEqual(eImdmIyv().getItemStatus(), "7")) {
                B7egvu.ax4dV(mK94T(), W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), Bv3FS.shape_os_success_line));
            } else {
                B7egvu.ax4dV(mK94T(), W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), Bv3FS.shape_os_pending_line));
            }
            mK94T().setVisibility(0);
            return;
        }
        if (i10 != 4) {
            super.onBind(i10);
            return;
        }
        lm.W7Cnq5.MY3jR.EnumC1550MY3jR enumC1550MY3jR = lm.W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS;
        if (enumC1550MY3jR == ceTXybVl().jdF33N()) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl3 = ceTXybVl();
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            objArr = new Object[]{cJROrderSummaryViewModelCeTXybVl3.pwNLHN6(context3), Integer.valueOf(JQAVH.recharge_order_success)};
        } else {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl4 = ceTXybVl();
            Context context4 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            objArr = new Object[]{cJROrderSummaryViewModelCeTXybVl4.pwNLHN6(context4), Integer.valueOf(JQAVH.recharge_order_success)};
        }
        egsKh().onNext(objArr);
        eTQUrp().setImageResource(Bv3FS.ic_os_status_pending_type3);
        TextView textViewZ3luKc2 = z3luKc();
        CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl5 = ceTXybVl();
        Context context5 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        textViewZ3luKc2.setText(cJROrderSummaryViewModelCeTXybVl5.ksKCnVS(context5));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl6 = ceTXybVl();
        Context context6 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        String strBJd1xA = cJROrderSummaryViewModelCeTXybVl6.bJd1xA(context6, eImdmIyv(), fk0tr());
        if (!TextUtils.isEmpty(strBJd1xA)) {
            jdF33N().setText(strBJd1xA);
            jdF33N().setVisibility(0);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelCeTXybVl7 = ceTXybVl();
        Context context7 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        String strANB31q = cJROrderSummaryViewModelCeTXybVl7.aNB31q(context7, eImdmIyv());
        if (!TextUtils.isEmpty(strANB31q)) {
            wtGiK9b().setText(strANB31q);
            wtGiK9b().setVisibility(0);
        }
        CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
        Context context8 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, context8, 1, 2, eImdmIyv(), ceTXybVl(), sMxPLer(), false, false, 192, null);
        if (cJRRechargeItemActionsListViewZDWsfFRp != null) {
            c1pvtY().setVisibility(0);
            c1pvtY().addView(cJRRechargeItemActionsListViewZDWsfFRp);
        }
        String string = enumC1550MY3jR == ceTXybVl().jdF33N() ? this.itemView.getContext().getString(Gyx10a.os_help_my_pay_why_processing) : this.itemView.getContext().getString(Gyx10a.v8_os_help_cc_why_processing);
        Context context9 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        View viewEszJ2B0a = companion.eszJ2B0a(context9, NUIvmoc.OSStatusActionTextWhyProcessing, string);
        viewEszJ2B0a.setTag(new Pair(this.sRtu3PUY, null));
        viewEszJ2B0a.setOnClickListener(this);
        ViewGroup.LayoutParams layoutParams = viewEszJ2B0a.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = p497q7.Lx1jI.bsO5Vo(16);
        viewEszJ2B0a.setLayoutParams(layoutParams2);
        c1pvtY().addView(viewEszJ2B0a);
        c1pvtY().setVisibility(0);
        if (ceTXybVl().getIsFromPostPaymentScreen()) {
            sMxPLer().gYrer6(null);
        }
    }

    @Override // p267im.XbU7b, android.view.View.OnClickListener
    public void onClick(View view) {
        String string;
        List listListOf;
        String string2;
        String strIvfTYNl;
        Object tag = view != null ? view.getTag() : null;
        if (tag instanceof Pair) {
            if (!Intrinsics.areEqual(((Pair) tag).getFirst(), this.sRtu3PUY)) {
                super.onClick(view);
                return;
            }
            if (this.itemView.getContext() != null && (sMxPLer() instanceof XbU7b)) {
                if (lm.W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == ceTXybVl().jdF33N()) {
                    strIvfTYNl = GU39Hcg.xINpNt2d.ivfTYNl();
                    string2 = this.itemView.getContext().getString(Gyx10a.os_help_my_pay_why_processing);
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNull(context);
                    string = context.getString(Gyx10a.okay_got_it);
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNull(context2);
                    String string3 = context2.getString(Gyx10a.os_help_my_pay_why_processing_message_new_1);
                    Context context3 = this.itemView.getContext();
                    Intrinsics.checkNotNull(context3);
                    listListOf = CollectionsKt.listOf((Object[]) new String[]{string3, context3.getString(Gyx10a.os_help_my_pay_why_processing_message_new_2)});
                } else {
                    GU39Hcg.MY3jR mY3jR = GU39Hcg.xINpNt2d;
                    String strN84TFkA9 = mY3jR.n84TFkA9();
                    jm.Bv3FS.MY3jR.eszJ2B0a(ceTXybVl(), mY3jR.oyaOvpOs(), null, null, null, 14, null);
                    String string4 = this.itemView.getContext().getString(Gyx10a.v8_os_help_cc_why_processing);
                    Context context4 = this.itemView.getContext();
                    Intrinsics.checkNotNull(context4);
                    string = context4.getString(Gyx10a.okay_got_it);
                    Context context5 = this.itemView.getContext();
                    Intrinsics.checkNotNull(context5);
                    String string5 = context5.getString(Gyx10a.v8_os_why_processing_message_new_1);
                    Context context6 = this.itemView.getContext();
                    Intrinsics.checkNotNull(context6);
                    listListOf = CollectionsKt.listOf((Object[]) new String[]{string5, context6.getString(Gyx10a.v8_os_why_processing_message_new_2)});
                    string2 = string4;
                    strIvfTYNl = strN84TFkA9;
                }
                p206gm.Lx1jI lx1jITGEOvI2 = p206gm.Lx1jI.INSTANCE.eszJ2B0a(string2, string, null, listListOf).oBgel(strIvfTYNl).tGEOvI2(ceTXybVl());
                lx1jITGEOvI2.zECWbFJ(new DialogInterface.OnClickListener() { // from class: im.MY3jR
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        AAnYcst.sgXstV(dialogInterface, i10);
                    }
                });
                FragmentManager supportFragmentManager = sMxPLer().getSupportFragmentManager();
                if (supportFragmentManager != null) {
                    lx1jITGEOvI2.show(supportFragmentManager, p206gm.Lx1jI.class.getSimpleName());
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(View itemView, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem, CJROSActionResponseV2 cJROSActionResponseV2, boolean z10, RFQ3AA8 titleTextObservable, p298jm.RFQ3AA8 rfq3aa8) {
        super(itemView, viewModel, orderedItem, cJROSActionResponseV2, z10, titleTextObservable, rfq3aa8);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(titleTextObservable, "titleTextObservable");
        Intrinsics.checkNotNullParameter(rfq3aa8, jGfEYZZVjlBl.HTyJzMkc);
        this.sRtu3PUY = "why.processing";
    }
}
