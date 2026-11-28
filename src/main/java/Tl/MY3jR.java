package Tl;

import Sl.GU39Hcg;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRFailedOrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRMetroTicketCancelledOrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRPendingOrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p298jm.Bv3FS;
import p298jm.HicDZW;
import p298jm.LNd998w;
import p329km.XbU7b;
import p360lm.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR implements HicDZW, LNd998w, Bv3FS {
    public CJROrderSummaryViewModel gmzPK;
    public final LNd998w njNibPNp;
    public final Bv3FS vo5p9AUA;

    public MY3jR(LNd998w textRepository, Bv3FS gtmEventListener) {
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
        this.njNibPNp = textRepository;
        this.vo5p9AUA = gtmEventListener;
    }

    @Override // p298jm.LNd998w
    public String aB0u11(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.aB0u11(context);
    }

    @Override // p298jm.LNd998w
    public String aNB31q(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.aNB31q(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String akPTh9t(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.akPTh9t(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public SpannableString asrpyB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.asrpyB(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String ax4dV(CJROSActionResponseV2 cJROSActionResponseV2) {
        return this.njNibPNp.ax4dV(cJROSActionResponseV2);
    }

    @Override // p298jm.LNd998w
    public String bJd1xA(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 cJROSActionResponseV2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.bJd1xA(context, rechargeItem, cJROSActionResponseV2);
    }

    @Override // p298jm.LNd998w
    public boolean bYzRfh(CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        if ("18".equals(rechargeItem.getItemStatus()) || SFMiYa.ITEM_STATUS_235.equals(rechargeItem.getItemStatus())) {
            return true;
        }
        return this.njNibPNp.bYzRfh(rechargeItem);
    }

    @Override // p298jm.HicDZW
    public int baBvqf(boolean z10) {
        return net.one97.paytm.recharge.SFMiYa.content_view_banner_status_order;
    }

    @Override // p298jm.LNd998w
    public boolean bsO5Vo(CJROrderedCart cjrOrderedCart) {
        Intrinsics.checkNotNullParameter(cjrOrderedCart, "cjrOrderedCart");
        return StringsKt.equals(SFMiYa.ITEM_STATUS_235, cjrOrderedCart.getItemStatus(), true) | this.njNibPNp.bsO5Vo(cjrOrderedCart) | StringsKt.equals("18", cjrOrderedCart.getItemStatus(), true);
    }

    @Override // p298jm.LNd998w
    public String c1pvtY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.c1pvtY(context);
    }

    @Override // p298jm.HicDZW
    public Bundle cNOKsX() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", net.one97.paytm.recharge.ordersummary.fragment.MY3jR.class.getName());
        return bundle;
    }

    @Override // p298jm.HicDZW
    public boolean cSo0B() {
        return eszJ2B0a().wZvYQ();
    }

    @Override // p298jm.LNd998w
    public void ceTXybVl(CJROrderSummaryViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp.ceTXybVl(viewModel);
    }

    @Override // p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.d3penA(context, cJROSActionResponseV2);
    }

    @Override // p298jm.LNd998w
    public String dSqtT(Context context, List tickets) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        return this.njNibPNp.dSqtT(context, tickets);
    }

    @Override // p298jm.LNd998w
    public String dUI84(Context context, CJRContributionData contributionData, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contributionData, "contributionData");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.dUI84(context, contributionData, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public List dhljW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.dhljW(context);
    }

    @Override // p298jm.HicDZW
    public String e0iijGfH() {
        String name = GU39Hcg.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p298jm.LNd998w
    public String e13FQ6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.e13FQ6(context);
    }

    @Override // p298jm.LNd998w
    public String eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.eImdmIyv(context);
    }

    @Override // p298jm.HicDZW
    public Bundle eS7gMnr() {
        CJROrderedCart cJROrderedCartZnIff = eszJ2B0a().znIff();
        if (cJROrderedCartZnIff == null || !eszJ2B0a().bYzRfh(cJROrderedCartZnIff)) {
            Bundle bundle = new Bundle();
            bundle.putString("recharge.component.name", CJRFailedOrderSummary.class.getName());
            bundle.putInt("recharge.layout.id", net.one97.paytm.recharge.SFMiYa.failed_pending_order_summary_base);
            bundle.putInt("recharge.logo.id", net.one97.paytm.recharge.Bv3FS.ic_recharge_order_summary_failed);
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("recharge.component.name", CJRMetroTicketCancelledOrderSummary.class.getName());
        bundle2.putInt("recharge.layout.id", net.one97.paytm.recharge.SFMiYa.content_metro_ticket_cancelled_order_summary);
        bundle2.putInt("recharge.logo.id", net.one97.paytm.recharge.Bv3FS.ic_metro_ticket_status_purchased);
        return bundle2;
    }

    @Override // p298jm.LNd998w
    public String eTQUrp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.eTQUrp(context);
    }

    @Override // p298jm.LNd998w
    public String egsKh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.egsKh(context);
    }

    @Override // p298jm.LNd998w
    public String elpzZmY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.elpzZmY(context);
    }

    public final CJROrderSummaryViewModel eszJ2B0a() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.gmzPK;
        if (cJROrderSummaryViewModel != null) {
            return cJROrderSummaryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // p298jm.LNd998w
    public SpannableString f4bPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.f4bPf(context);
    }

    @Override // p298jm.HicDZW
    public Bundle fDw2PHn() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", CJRPendingOrderSummary.class.getName());
        bundle.putInt("recharge.layout.id", net.one97.paytm.recharge.SFMiYa.failed_pending_order_summary_base);
        return bundle;
    }

    @Override // p298jm.LNd998w
    public String fIz14cTt() {
        return this.njNibPNp.fIz14cTt();
    }

    @Override // p298jm.Bv3FS
    public String fJF5ikJ(String str, String str2) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String payTypeLabel;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        String operatorLabel;
        CJROrderedCart cJROrderedCartZnIff = eszJ2B0a().znIff();
        if (cJROrderedCartZnIff != null && (productDetail2 = cJROrderedCartZnIff.getProductDetail()) != null && (attributes2 = productDetail2.getAttributes()) != null && (operatorLabel = attributes2.getOperatorLabel()) != null) {
            str = operatorLabel;
        }
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && (payTypeLabel = attributes.getPayTypeLabel()) != null) {
            str2 = payTypeLabel;
        }
        return this.vo5p9AUA.fJF5ikJ(str, str2);
    }

    @Override // p298jm.LNd998w
    public String fk0tr(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.fk0tr(context, z10);
    }

    @Override // p298jm.LNd998w
    public String gA0EO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.gA0EO(context);
    }

    @Override // p298jm.LNd998w
    public String gGesuy64(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.gGesuy64(context);
    }

    @Override // p298jm.LNd998w
    public int gOqrBax(Context context, CJROrderedCart rechargeItem, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.gOqrBax(context, rechargeItem, z10);
    }

    @Override // p298jm.LNd998w
    public SpannableString gbFHS2(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.gbFHS2(context, transactionDetail);
    }

    @Override // p298jm.Bv3FS
    public String getScreenName() {
        return this.vo5p9AUA.getScreenName();
    }

    @Override // p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.h50zL1N(context);
    }

    @Override // p298jm.LNd998w
    public String hFmLjv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.hFmLjv(context);
    }

    @Override // p298jm.LNd998w
    public StringBuilder hOK23P5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // p298jm.LNd998w
    public String htsFy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.htsFy(context);
    }

    @Override // p298jm.LNd998w
    public String hykDcAq() {
        return this.njNibPNp.hykDcAq();
    }

    @Override // p298jm.LNd998w
    public boolean iH2Sq1o7(CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.iH2Sq1o7(rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String iQJlO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        String string = context.getString(Gyx10a.metro_fetching_vertical, ((XbU7b) lNd998w).zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String iQPti(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.iQPti(context);
    }

    @Override // p298jm.LNd998w
    public String iqeJCB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.iqeJCB(context);
    }

    @Override // p298jm.LNd998w
    public String ixFdeR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.ixFdeR(context);
    }

    @Override // p298jm.LNd998w
    public List jAMNa31d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998w;
        ArrayList arrayList = new ArrayList();
        arrayList.add(context.getString(Gyx10a.money_deducted_message_1));
        arrayList.add(context.getString(Gyx10a.money_deducted_message_2));
        arrayList.add(context.getString(Gyx10a.metro_money_deducted_message_3, xbU7b.eLbhX59K(), xbU7b.zDWsfFRp()));
        arrayList.add(context.getString(Gyx10a.money_deducted_message_4));
        return arrayList;
    }

    @Override // p298jm.LNd998w
    public String jNLC3lHE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.jNLC3lHE(context);
    }

    @Override // p298jm.LNd998w
    public String jQ1un5PA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.jQ1un5PA(context);
    }

    @Override // p298jm.HicDZW
    public W7Cnq5.MY3jR.EnumC1550MY3jR jdF33N() {
        return null;
    }

    @Override // p298jm.LNd998w
    public String jwHWK(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.jwHWK(context, orderedItem);
    }

    @Override // p298jm.HicDZW
    public String k3b39g5() {
        String name = Sl.HicDZW.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p298jm.LNd998w
    public String k85yoboL(ArrayList arrayList) {
        return this.njNibPNp.k85yoboL(arrayList);
    }

    @Override // p298jm.LNd998w
    public Pair kOOHmYh(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.kOOHmYh(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String ksKCnVS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.ksKCnVS(context);
    }

    @Override // p298jm.LNd998w
    public String leZeY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.leZeY(context);
    }

    @Override // p298jm.LNd998w
    public String m7KrVcu(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.m7KrVcu(context, orderedItem);
    }

    @Override // p298jm.Bv3FS
    public void mK94T(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.vo5p9AUA.mK94T(screenName);
    }

    @Override // p298jm.LNd998w
    public String mTWLV() {
        return this.njNibPNp.mTWLV();
    }

    @Override // p298jm.Bv3FS
    public void myMyVU(CJROrderSummary cJROrderSummary) {
        this.vo5p9AUA.myMyVU(cJROrderSummary);
    }

    @Override // p298jm.LNd998w
    public String n84TFkA9(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.n84TFkA9(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String nCkWf() {
        return this.njNibPNp.nCkWf();
    }

    @Override // p298jm.LNd998w
    public boolean nZaGFW(IJRPaytmDataModel iJRPaytmDataModel, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.nZaGFW(iJRPaytmDataModel, orderedItem);
    }

    @Override // p298jm.HicDZW
    public String nyeBEo() {
        String name = Sl.MY3jR.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p298jm.LNd998w
    public String o2Yc6s8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.o2Yc6s8(context);
    }

    @Override // p298jm.LNd998w
    public String oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oZ7qYn(context);
    }

    @Override // p298jm.LNd998w
    public String oZuW0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oZuW0(context);
    }

    @Override // p298jm.LNd998w
    public String oqgjooY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oqgjooY(context);
    }

    @Override // p298jm.LNd998w
    public String osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.osx7Pl0E(context);
    }

    @Override // p298jm.LNd998w
    public String owktvLvb(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.owktvLvb(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public SpannableString oyaOvpOs(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oyaOvpOs(context, cJROSActionResponseV2);
    }

    @Override // p298jm.LNd998w
    public String pGHyP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pGHyP(context);
    }

    @Override // p298jm.LNd998w
    public String pIeOLUO0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pIeOLUO0(context);
    }

    @Override // p298jm.HicDZW
    public boolean pXVfQS() {
        return false;
    }

    @Override // p298jm.LNd998w
    public SpannableString pe41HzYS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        return new SpannableString(context.getString(Gyx10a.metro_pending_notify_message, ((XbU7b) lNd998w).zDWsfFRp()));
    }

    @Override // p298jm.LNd998w
    public Pair pfHToxF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pfHToxF(context);
    }

    @Override // p298jm.LNd998w
    public String pjLCAo(Context context, CJRRefund cJRRefund) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pjLCAo(context, cJRRefund);
    }

    @Override // p298jm.LNd998w
    public String pv6OM(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.pv6OM(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pwNLHN6(context);
    }

    @Override // p298jm.HicDZW
    public void q1ORKN(CJROrderSummaryViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.gmzPK = viewModel;
        this.njNibPNp.ceTXybVl(viewModel);
    }

    @Override // p298jm.Bv3FS
    public void qCP0O(String str, String str2, String str3, String str4) {
        this.vo5p9AUA.qCP0O(str, str2, str3, str4);
    }

    @Override // p298jm.LNd998w
    public String qLLw0g(String str, String responsePaymentMethod, Context context) {
        Intrinsics.checkNotNullParameter(responsePaymentMethod, "responsePaymentMethod");
        return this.njNibPNp.qLLw0g(str, responsePaymentMethod, context);
    }

    @Override // p298jm.LNd998w
    public String qTUhfZ(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.qTUhfZ(context, rechargeItem);
    }

    @Override // p298jm.HicDZW
    public String r1Qlf() {
        String name = Sl.HicDZW.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p298jm.LNd998w
    public String r5PETn(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.r5PETn(context, transactionDetail);
    }

    @Override // p298jm.HicDZW
    public String rD35B() {
        String name = CJRProcessingOrderSummaryLayout.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p298jm.LNd998w
    public String rE2D9ww(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.rE2D9ww(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public String rJCQt16(CJROSActionResponseV2 cJROSActionResponseV2) {
        return this.njNibPNp.rJCQt16(cJROSActionResponseV2);
    }

    @Override // p298jm.LNd998w
    public String rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.rjljd6i(context);
    }

    @Override // p298jm.LNd998w
    public String rrOpSI(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 cJROSActionResponseV2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.rrOpSI(context, rechargeItem, cJROSActionResponseV2);
    }

    @Override // p298jm.LNd998w
    public String rxiMtKDl(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.rxiMtKDl(context, transactionDetail);
    }

    @Override // p298jm.LNd998w
    public String sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.sMxPLer(context);
    }

    @Override // p298jm.Bv3FS
    public void sVizei(String str, HashMap labelMap) {
        Intrinsics.checkNotNullParameter(labelMap, "labelMap");
        this.vo5p9AUA.sVizei(str, labelMap);
    }

    @Override // p298jm.Bv3FS
    public void sendOpenScreenEvent(Context context, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.vo5p9AUA.sendOpenScreenEvent(context, screenName);
    }

    @Override // p298jm.Bv3FS
    public void sgCXktTD(String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.vo5p9AUA.sgCXktTD(categoryName);
    }

    @Override // p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        int i10 = Gyx10a.metro_order_status_banner;
        String strZDWsfFRp = ((XbU7b) lNd998w).zDWsfFRp();
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        return new SpannableString(context.getString(i10, strZDWsfFRp));
    }

    @Override // p298jm.LNd998w
    public List supclA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.supclA(context);
    }

    @Override // p298jm.LNd998w
    public String sxIF4R1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.sxIF4R1(context);
    }

    @Override // p298jm.LNd998w
    public String tF6en9aP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.tF6en9aP(context);
    }

    @Override // p298jm.LNd998w
    public String tLvuDX9(Context context, CJRTransactionDetails transactionDetail, CJRRefund refundDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        Intrinsics.checkNotNullParameter(refundDetail, "refundDetail");
        return this.njNibPNp.tLvuDX9(context, transactionDetail, refundDetail);
    }

    @Override // p298jm.LNd998w
    public String tV9jQB5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.tV9jQB5(context);
    }

    @Override // p298jm.LNd998w
    public ArrayList uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.uTIfLNK0(context);
    }

    @Override // p298jm.LNd998w
    public void uYRSwDm(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        this.njNibPNp.uYRSwDm(orderSummary);
    }

    @Override // p298jm.LNd998w
    public boolean wZvYQ() {
        return this.njNibPNp.wZvYQ();
    }

    @Override // p298jm.HicDZW
    public boolean wtGiK9b() {
        return false;
    }

    @Override // p298jm.LNd998w
    public String wzitIAJ8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.wzitIAJ8(context);
    }

    @Override // p298jm.LNd998w
    public String xAepMXB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.xAepMXB(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String yRR2N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.yRR2N(context);
    }

    @Override // p298jm.LNd998w
    public boolean yRhi0ouT(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.yRhi0ouT(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public String ydGaB1bU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.ydGaB1bU(context);
    }

    @Override // p298jm.LNd998w
    public String yeAakhkZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.yeAakhkZ(context);
    }

    @Override // p298jm.Bv3FS
    public String yiLiUsMh(String str, String str2) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String payTypeLabel;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        String operatorLabel;
        CJROrderedCart cJROrderedCartZnIff = eszJ2B0a().znIff();
        if (cJROrderedCartZnIff != null && (productDetail2 = cJROrderedCartZnIff.getProductDetail()) != null && (attributes2 = productDetail2.getAttributes()) != null && (operatorLabel = attributes2.getOperatorLabel()) != null) {
            str = operatorLabel;
        }
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && (payTypeLabel = attributes.getPayTypeLabel()) != null) {
            str2 = payTypeLabel;
        }
        return this.vo5p9AUA.yiLiUsMh(str, str2);
    }

    @Override // p298jm.LNd998w
    public String yxejkub(CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.yxejkub(orderedItem);
    }

    @Override // p298jm.LNd998w
    public Pair z3luKc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.z3luKc(context);
    }

    @Override // p298jm.LNd998w
    public String zPJpxWz(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.zPJpxWz(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String zgyCN88q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998w;
        String string = context.getString(Gyx10a.operator_hyphen_number, xbU7b.eLbhX59K(), xbU7b.zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String zlPyDfl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.zlPyDfl(context);
    }
}
