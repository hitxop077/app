package p267im;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.W7Cnq5;
import androidx.core.view.B7egvu;
import androidx.core.widget.Lx1jI;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import p298jm.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class XbU7b extends RecyclerView.GMtmhHQ implements View.OnClickListener {
    public final LinearLayout bBHqyf;
    public final View cOkM2;
    public final TextView ca3iT;
    public final ImageView dNE3s;
    public final RFQ3AA8 fdmP9GD;
    public final CJROSActionResponseV2 gmzPK;
    public final TextView i2VlO;
    public final CJROrderSummaryViewModel njNibPNp;
    public final ImageView pz7TsV;
    public final CJROrderedCart vo5p9AUA;
    public final String vskcqLTQ;
    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 xINpNt2d;
    public final View xnFvJEz;
    public final boolean zYD7SXW6;
    public final TextView zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(View itemView, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem, CJROSActionResponseV2 cJROSActionResponseV2, boolean z10, p269io.reactivex.rxjava3.subjects.RFQ3AA8 titleTextObservable, RFQ3AA8 actionListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(titleTextObservable, "titleTextObservable");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.njNibPNp = viewModel;
        this.vo5p9AUA = orderedItem;
        this.gmzPK = cJROSActionResponseV2;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = titleTextObservable;
        this.fdmP9GD = actionListener;
        this.vskcqLTQ = "money.deducted";
        this.pz7TsV = (ImageView) itemView.findViewById(VVpVRy.status_logo);
        this.dNE3s = (ImageView) itemView.findViewById(VVpVRy.status_previous);
        this.i2VlO = (TextView) itemView.findViewById(VVpVRy.title);
        this.zigsCJW = (TextView) itemView.findViewById(VVpVRy.subtitle);
        this.ca3iT = (TextView) itemView.findViewById(VVpVRy.status_time);
        this.bBHqyf = (LinearLayout) itemView.findViewById(VVpVRy.lytActions);
        this.xnFvJEz = itemView.findViewById(VVpVRy.separator);
        this.cOkM2 = itemView.findViewById(VVpVRy.separator_top);
    }

    public static final void d3penA(XbU7b xbU7b, DialogInterface dialogInterface, int i10) {
        if (i10 == -2) {
            xbU7b.fdmP9GD.mpAwBV(xbU7b.vo5p9AUA);
        }
    }

    public static final void f4bPf(View view, DialogInterface dialogInterface) {
        view.setEnabled(true);
        view.setClickable(true);
    }

    public final LinearLayout c1pvtY() {
        return this.bBHqyf;
    }

    public final CJROrderSummaryViewModel ceTXybVl() {
        return this.njNibPNp;
    }

    public final CJROrderedCart eImdmIyv() {
        return this.vo5p9AUA;
    }

    public final ImageView eTQUrp() {
        return this.pz7TsV;
    }

    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 egsKh() {
        return this.xINpNt2d;
    }

    public final CJROSActionResponseV2 fk0tr() {
        return this.gmzPK;
    }

    public final TextView jdF33N() {
        return this.zigsCJW;
    }

    public final View mK94T() {
        return this.xnFvJEz;
    }

    public final ImageView nyeBEo() {
        return this.dNE3s;
    }

    public void onBind(int i10) {
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        LinearLayout linearLayout = this.bBHqyf;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        CJROSActionItemV2 cJROSActionItemV2 = null;
        Object obj = null;
        cJROSActionItemV2 = null;
        cJROSActionItemV2 = null;
        switch (i10) {
            case 0:
                this.pz7TsV.setVisibility(8);
                this.dNE3s.setVisibility(0);
                this.dNE3s.setImageResource(Bv3FS.ic_os_status_previous_type2);
                TextView textView = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(cJROrderSummaryViewModel.f4bPf(context));
                Lx1jI.mTWLV(this.i2VlO, NUIvmoc.OSPreviousStatusTitle);
                CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                String strLeZeY = cJROrderSummaryViewModel2.leZeY(context2);
                if (!TextUtils.isEmpty(strLeZeY)) {
                    this.ca3iT.setText(strLeZeY);
                    this.ca3iT.setVisibility(0);
                }
                if (this.njNibPNp.bsO5Vo(this.vo5p9AUA) || Intrinsics.areEqual(this.vo5p9AUA.getItemStatus(), "7")) {
                    B7egvu.ax4dV(this.xnFvJEz, W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), Bv3FS.shape_os_success_line));
                } else {
                    B7egvu.ax4dV(this.xnFvJEz, W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), Bv3FS.shape_os_pending_line));
                }
                this.xnFvJEz.setVisibility(0);
                break;
            case 1:
                CJROrderSummaryViewModel cJROrderSummaryViewModel3 = this.njNibPNp;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                this.xINpNt2d.onNext(new Object[]{cJROrderSummaryViewModel3.tV9jQB5(context3), Integer.valueOf(JQAVH.recharge_order_failed)});
                this.pz7TsV.setImageResource(Bv3FS.ic_os_status_failed_type2);
                TextView textView2 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel4 = this.njNibPNp;
                Context context4 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView2.setText(cJROrderSummaryViewModel4.elpzZmY(context4));
                CJROrderSummaryViewModel cJROrderSummaryViewModel5 = this.njNibPNp;
                Context context5 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                String strYdGaB1bU = cJROrderSummaryViewModel5.ydGaB1bU(context5);
                if (!TextUtils.isEmpty(strYdGaB1bU)) {
                    this.zigsCJW.setText(strYdGaB1bU);
                    this.zigsCJW.setVisibility(0);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel6 = this.njNibPNp;
                Context context6 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                String strLeZeY2 = cJROrderSummaryViewModel6.leZeY(context6);
                if (!TextUtils.isEmpty(strLeZeY2)) {
                    this.ca3iT.setText(strLeZeY2);
                    this.ca3iT.setVisibility(0);
                }
                CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
                Context context7 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, context7, 1, 2, this.vo5p9AUA, this.njNibPNp, this.fdmP9GD, false, false, 192, null);
                if (cJRRechargeItemActionsListViewZDWsfFRp != null) {
                    this.bBHqyf.setVisibility(0);
                    this.bBHqyf.addView(cJRRechargeItemActionsListViewZDWsfFRp);
                }
                break;
            case 2:
                CJROrderSummaryViewModel cJROrderSummaryViewModel7 = this.njNibPNp;
                Context context8 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                this.xINpNt2d.onNext(new Object[]{cJROrderSummaryViewModel7.sMxPLer(context8), Integer.valueOf(JQAVH.recharge_order_pending)});
                this.pz7TsV.setImageResource(Bv3FS.ic_os_status_pending_type2);
                TextView textView3 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel8 = this.njNibPNp;
                Context context9 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                textView3.setText(cJROrderSummaryViewModel8.c1pvtY(context9));
                CJROrderSummaryViewModel cJROrderSummaryViewModel9 = this.njNibPNp;
                Context context10 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                String strYdGaB1bU2 = cJROrderSummaryViewModel9.ydGaB1bU(context10);
                if (!TextUtils.isEmpty(strYdGaB1bU2)) {
                    this.zigsCJW.setText(strYdGaB1bU2);
                    this.zigsCJW.setVisibility(0);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel10 = this.njNibPNp;
                Context context11 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                String strLeZeY3 = cJROrderSummaryViewModel10.leZeY(context11);
                if (!TextUtils.isEmpty(strLeZeY3)) {
                    this.ca3iT.setText(strLeZeY3);
                    this.ca3iT.setVisibility(0);
                }
                CJRRechargeItemActionsListView.Companion companion2 = CJRRechargeItemActionsListView.INSTANCE;
                Context context12 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp2 = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion2, context12, 1, 2, this.vo5p9AUA, this.njNibPNp, this.fdmP9GD, false, false, 192, null);
                if (cJRRechargeItemActionsListViewZDWsfFRp2 != null) {
                    this.bBHqyf.setVisibility(0);
                    this.bBHqyf.addView(cJRRechargeItemActionsListViewZDWsfFRp2);
                } else {
                    Context context13 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                    int i11 = NUIvmoc.OSStatusActionTextBGGrayBorder;
                    String string = this.itemView.getContext().getString(Gyx10a.v8_os_action_money_deducted);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    View viewEszJ2B0a = companion2.eszJ2B0a(context13, i11, string);
                    viewEszJ2B0a.setTag(new Pair(this.vskcqLTQ, null));
                    viewEszJ2B0a.setOnClickListener(this);
                    ViewGroup.LayoutParams layoutParams = viewEszJ2B0a.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.topMargin = p497q7.Lx1jI.bsO5Vo(16);
                    viewEszJ2B0a.setLayoutParams(layoutParams2);
                    this.bBHqyf.addView(viewEszJ2B0a);
                    this.bBHqyf.setVisibility(0);
                }
                View view = this.xnFvJEz;
                W7Cnq5 w7Cnq5AXYSYCVY = W7Cnq5.aXYSYCVY();
                Context context14 = this.itemView.getContext();
                int i12 = Bv3FS.shape_os_pending_line;
                B7egvu.ax4dV(view, w7Cnq5AXYSYCVY.eLbhX59K(context14, i12));
                B7egvu.ax4dV(this.cOkM2, W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), i12));
                this.xnFvJEz.setVisibility(0);
                this.cOkM2.setVisibility(0);
                break;
            case 3:
            case 9:
                CJROrderSummaryViewModel cJROrderSummaryViewModel11 = this.njNibPNp;
                Context context15 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
                this.xINpNt2d.onNext(new Object[]{cJROrderSummaryViewModel11.eImdmIyv(context15), Integer.valueOf(JQAVH.recharge_order_failed)});
                CJROrderSummaryViewModel cJROrderSummaryViewModel12 = this.njNibPNp;
                if (cJROrderSummaryViewModel12.nZaGFW(cJROrderSummaryViewModel12.getOrderSummary(), this.vo5p9AUA) || this.njNibPNp.iH2Sq1o7(this.vo5p9AUA)) {
                    this.pz7TsV.setVisibility(8);
                    this.dNE3s.setVisibility(0);
                    this.dNE3s.setImageResource(Bv3FS.ic_os_status_previous_type2);
                    Lx1jI.mTWLV(this.i2VlO, NUIvmoc.OSPreviousStatusTitle);
                    Lx1jI.mTWLV(this.zigsCJW, NUIvmoc.OSPreviousStatusSubTitle);
                } else {
                    this.pz7TsV.setImageResource(Bv3FS.ic_os_status_failed_type2);
                }
                TextView textView4 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel13 = this.njNibPNp;
                Context context16 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
                textView4.setText(cJROrderSummaryViewModel13.e13FQ6(context16));
                CJROrderSummaryViewModel cJROrderSummaryViewModel14 = this.njNibPNp;
                Context context17 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context17, "getContext(...)");
                String strBJd1xA = cJROrderSummaryViewModel14.bJd1xA(context17, this.vo5p9AUA, this.gmzPK);
                if (!TextUtils.isEmpty(strBJd1xA)) {
                    this.zigsCJW.setText(strBJd1xA);
                    this.zigsCJW.setVisibility(0);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel15 = this.njNibPNp;
                Context context18 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context18, "getContext(...)");
                String strANB31q = cJROrderSummaryViewModel15.aNB31q(context18, this.vo5p9AUA);
                if (!TextUtils.isEmpty(strANB31q)) {
                    this.ca3iT.setText(strANB31q);
                    this.ca3iT.setVisibility(0);
                }
                CJRRechargeItemActionsListView.Companion companion3 = CJRRechargeItemActionsListView.INSTANCE;
                Context context19 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context19, "getContext(...)");
                CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp3 = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion3, context19, 1, 2, this.vo5p9AUA, this.njNibPNp, this.fdmP9GD, false, false, 192, null);
                if (cJRRechargeItemActionsListViewZDWsfFRp3 != null) {
                    this.bBHqyf.setVisibility(0);
                    this.bBHqyf.addView(cJRRechargeItemActionsListViewZDWsfFRp3);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel16 = this.njNibPNp;
                if (cJROrderSummaryViewModel16.nZaGFW(cJROrderSummaryViewModel16.getOrderSummary(), this.vo5p9AUA) || this.njNibPNp.iH2Sq1o7(this.vo5p9AUA)) {
                    View view2 = this.xnFvJEz;
                    W7Cnq5 w7Cnq5AXYSYCVY2 = W7Cnq5.aXYSYCVY();
                    Context context20 = this.itemView.getContext();
                    int i13 = Bv3FS.shape_os_success_line;
                    B7egvu.ax4dV(view2, w7Cnq5AXYSYCVY2.eLbhX59K(context20, i13));
                    B7egvu.ax4dV(this.cOkM2, W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), i13));
                    this.xnFvJEz.setVisibility(0);
                    this.cOkM2.setVisibility(0);
                }
                break;
            case 4:
                CJROrderSummaryViewModel cJROrderSummaryViewModel17 = this.njNibPNp;
                Context context21 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context21, "getContext(...)");
                this.xINpNt2d.onNext(new Object[]{cJROrderSummaryViewModel17.pwNLHN6(context21), Integer.valueOf(JQAVH.recharge_order_pending)});
                this.pz7TsV.setImageResource(Bv3FS.ic_os_status_pending_type2);
                TextView textView5 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel18 = this.njNibPNp;
                Context context22 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context22, "getContext(...)");
                textView5.setText(cJROrderSummaryViewModel18.ksKCnVS(context22));
                CJROrderSummaryViewModel cJROrderSummaryViewModel19 = this.njNibPNp;
                Context context23 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context23, "getContext(...)");
                String strBJd1xA2 = cJROrderSummaryViewModel19.bJd1xA(context23, this.vo5p9AUA, this.gmzPK);
                if (!TextUtils.isEmpty(strBJd1xA2)) {
                    this.zigsCJW.setText(strBJd1xA2);
                    this.zigsCJW.setVisibility(0);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel20 = this.njNibPNp;
                Context context24 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context24, "getContext(...)");
                String strANB31q2 = cJROrderSummaryViewModel20.aNB31q(context24, this.vo5p9AUA);
                if (!TextUtils.isEmpty(strANB31q2)) {
                    this.ca3iT.setText(strANB31q2);
                    this.ca3iT.setVisibility(0);
                }
                CJRRechargeItemActionsListView.Companion companion4 = CJRRechargeItemActionsListView.INSTANCE;
                Context context25 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context25, "getContext(...)");
                CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp4 = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion4, context25, 1, 2, this.vo5p9AUA, this.njNibPNp, this.fdmP9GD, false, false, 192, null);
                if (cJRRechargeItemActionsListViewZDWsfFRp4 != null) {
                    this.bBHqyf.setVisibility(0);
                    this.bBHqyf.addView(cJRRechargeItemActionsListViewZDWsfFRp4);
                }
                if (this.njNibPNp.getIsFromPostPaymentScreen() || this.zYD7SXW6) {
                    this.fdmP9GD.gYrer6(null);
                }
                break;
            case 5:
                CJROrderSummaryViewModel cJROrderSummaryViewModel21 = this.njNibPNp;
                Context context26 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context26, "getContext(...)");
                this.xINpNt2d.onNext(new Object[]{cJROrderSummaryViewModel21.pGHyP(context26), Integer.valueOf(JQAVH.recharge_order_cancelled)});
                this.pz7TsV.setVisibility(8);
                this.cOkM2.setVisibility(0);
                this.dNE3s.setVisibility(0);
                this.dNE3s.setImageResource(Bv3FS.ic_os_status_previous_type2);
                TextView textView6 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel22 = this.njNibPNp;
                Context context27 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context27, "getContext(...)");
                textView6.setText(cJROrderSummaryViewModel22.wzitIAJ8(context27));
                Lx1jI.mTWLV(this.i2VlO, NUIvmoc.OSPreviousStatusTitle);
                CJROrderSummaryViewModel cJROrderSummaryViewModel23 = this.njNibPNp;
                Context context28 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context28, "getContext(...)");
                String strANB31q3 = cJROrderSummaryViewModel23.aNB31q(context28, this.vo5p9AUA);
                if (!TextUtils.isEmpty(strANB31q3)) {
                    this.ca3iT.setText(strANB31q3);
                    this.ca3iT.setVisibility(0);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel24 = this.njNibPNp;
                if (cJROrderSummaryViewModel24.nZaGFW(cJROrderSummaryViewModel24.getOrderSummary(), this.vo5p9AUA)) {
                    View view3 = this.xnFvJEz;
                    W7Cnq5 w7Cnq5AXYSYCVY3 = W7Cnq5.aXYSYCVY();
                    Context context29 = this.itemView.getContext();
                    int i14 = Bv3FS.shape_os_success_line;
                    B7egvu.ax4dV(view3, w7Cnq5AXYSYCVY3.eLbhX59K(context29, i14));
                    B7egvu.ax4dV(this.cOkM2, W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), i14));
                    this.xnFvJEz.setVisibility(0);
                    this.cOkM2.setVisibility(0);
                } else {
                    B7egvu.ax4dV(this.cOkM2, W7Cnq5.aXYSYCVY().eLbhX59K(this.itemView.getContext(), Bv3FS.shape_os_success_line));
                    this.cOkM2.setVisibility(0);
                }
                CJRRechargeItemActionsListView.Companion companion5 = CJRRechargeItemActionsListView.INSTANCE;
                Context context30 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context30, "getContext(...)");
                CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp5 = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion5, context30, 1, 2, this.vo5p9AUA, this.njNibPNp, this.fdmP9GD, false, false, 192, null);
                if (cJRRechargeItemActionsListViewZDWsfFRp5 != null) {
                    this.bBHqyf.setVisibility(0);
                    this.bBHqyf.addView(cJRRechargeItemActionsListViewZDWsfFRp5);
                }
                break;
            case 7:
                this.pz7TsV.setImageResource(Bv3FS.ic_os_status_pending_type3);
                TextView textView7 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel25 = this.njNibPNp;
                Context context31 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context31, "getContext(...)");
                textView7.setText(cJROrderSummaryViewModel25.fk0tr(context31, false));
                CJROrderSummaryViewModel cJROrderSummaryViewModel26 = this.njNibPNp;
                Context context32 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context32, "getContext(...)");
                String strRrOpSI = cJROrderSummaryViewModel26.rrOpSI(context32, this.vo5p9AUA, this.gmzPK);
                if (!TextUtils.isEmpty(strRrOpSI)) {
                    this.zigsCJW.setText(strRrOpSI);
                    this.zigsCJW.setVisibility(0);
                }
                CJROrderSummaryViewModel cJROrderSummaryViewModel27 = this.njNibPNp;
                Context context33 = this.itemView.getContext();
                Intrinsics.checkNotNull(context33);
                if (cJROrderSummaryViewModel27.yRhi0ouT(context33, this.vo5p9AUA)) {
                    CJROSActionResponseV2 cJROSActionResponseV2 = this.gmzPK;
                    if (cJROSActionResponseV2 != null && (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) != null && (actions = itemLevelActions.getActions()) != null) {
                        for (Object obj2 : actions) {
                            CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) obj2;
                            if (StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_IMPS_REFUND(), cJROSActionItemV3.getmType(), true) && CJROrderSummaryViewModel.nTsRtF9(this.njNibPNp, cJROSActionItemV3, 1, false, 4, null)) {
                                obj = obj2;
                                cJROSActionItemV2 = (CJROSActionItemV2) obj;
                            }
                        }
                        cJROSActionItemV2 = (CJROSActionItemV2) obj;
                    }
                    if (cJROSActionItemV2 != null) {
                        CJRRechargeItemActionsListView.Companion companion6 = CJRRechargeItemActionsListView.INSTANCE;
                        Context context34 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context34, "getContext(...)");
                        int i15 = NUIvmoc.OSStatusActionTextMerchantIMPS;
                        String label = cJROSActionItemV2.getLabel();
                        Intrinsics.checkNotNullExpressionValue(label, "getLabel(...)");
                        View viewEszJ2B0a2 = companion6.eszJ2B0a(context34, i15, label);
                        viewEszJ2B0a2.setTag(new Pair(cJROSActionItemV2.getmType(), cJROSActionItemV2));
                        viewEszJ2B0a2.setOnClickListener(this);
                        ViewGroup.LayoutParams layoutParams3 = viewEszJ2B0a2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                        layoutParams4.topMargin = p497q7.Lx1jI.bsO5Vo(16);
                        viewEszJ2B0a2.setLayoutParams(layoutParams4);
                        this.bBHqyf.addView(viewEszJ2B0a2);
                        this.bBHqyf.setVisibility(0);
                    }
                }
                break;
            case 8:
                this.pz7TsV.setImageResource(Bv3FS.ic_os_status_pending_type3);
                TextView textView8 = this.i2VlO;
                CJROrderSummaryViewModel cJROrderSummaryViewModel28 = this.njNibPNp;
                Context context35 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context35, "getContext(...)");
                textView8.setText(cJROrderSummaryViewModel28.m7KrVcu(context35, this.vo5p9AUA));
                Lx1jI.mTWLV(this.i2VlO, NUIvmoc.OSPreviousStatusTitle);
                this.i2VlO.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), JQAVH.recharge_next_order));
                break;
        }
    }

    public void onClick(final View view) {
        Object tag = view != null ? view.getTag() : null;
        if (tag instanceof Pair) {
            Pair pair = (Pair) tag;
            if (Intrinsics.areEqual(pair.getFirst(), this.vskcqLTQ)) {
                this.fdmP9GD.rJf1uA1G(new DialogInterface.OnClickListener() { // from class: im.LNd998w
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        XbU7b.d3penA(this.njNibPNp, dialogInterface, i10);
                    }
                });
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_IMPS_REFUND())) {
                view.setEnabled(false);
                view.setClickable(false);
                RFQ3AA8 rfq3aa8 = this.fdmP9GD;
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                rfq3aa8.mHsPVeZ1(null, (CJROSActionItemV2) second, new DialogInterface.OnDismissListener() { // from class: im.N1vNRFSd
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        XbU7b.f4bPf(view, dialogInterface);
                    }
                });
            }
        }
    }

    public final RFQ3AA8 sMxPLer() {
        return this.fdmP9GD;
    }

    public final TextView wtGiK9b() {
        return this.ca3iT;
    }

    public final TextView z3luKc() {
        return this.i2VlO;
    }
}
