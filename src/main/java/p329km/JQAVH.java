package p329km;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment;
import net.one97.paytm.recharge.ordersummary.fragment.MY3jR;
import net.one97.paytm.recharge.ordersummary.widget.CJRProcessingOrderSummaryLayoutV8;
import org.json.JSONObject;
import p237hm.AL02fFI;
import p237hm.FsJiNjAN;
import p237hm.Jg4Z0Io9;
import p237hm.VI3TfJlk;
import p298jm.Bv3FS;
import p298jm.HicDZW;
import p298jm.LNd998w;
import p360lm.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class JQAVH implements HicDZW, LNd998w, Bv3FS {
    public CJROrderSummaryViewModel gmzPK;
    public final LNd998w njNibPNp;
    public final Bv3FS vo5p9AUA;

    public JQAVH(LNd998w textRepository, Bv3FS gtmEventListener) {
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

    public final LNd998w aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // p298jm.LNd998w
    public String akPTh9t(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String strOwktvLvb = owktvLvb(context, orderedItem);
        if (TextUtils.isEmpty(strOwktvLvb)) {
            String string = context.getString(Gyx10a.please_note);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(Gyx10a.v8_os_cancel_bottom_sheet_title, strOwktvLvb);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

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

    public boolean bYzRfh(CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.bYzRfh(rechargeItem);
    }

    @Override // p298jm.HicDZW
    public int baBvqf(boolean z10) {
        return SFMiYa.content_view_banner_status_order;
    }

    public boolean bsO5Vo(CJROrderedCart cjrOrderedCart) {
        Intrinsics.checkNotNullParameter(cjrOrderedCart, "cjrOrderedCart");
        return this.njNibPNp.bsO5Vo(cjrOrderedCart);
    }

    @Override // p298jm.LNd998w
    public String c1pvtY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.c1pvtY(context);
    }

    @Override // p298jm.HicDZW
    public Bundle cNOKsX() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", MY3jR.class.getName());
        return bundle;
    }

    @Override // p298jm.HicDZW
    public boolean cSo0B() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel;
        CJROrderSummaryViewModel cJROrderSummaryViewModel2;
        CJROrderSummaryViewModel cJROrderSummaryViewModel3;
        List listKHUok5hr;
        CJROrderSummaryViewModel cJROrderSummaryViewModel4 = this.gmzPK;
        boolean z10 = cJROrderSummaryViewModel4 != null && cJROrderSummaryViewModel4.getIsFromPostPaymentScreen() && (!((cJROrderSummaryViewModel2 = this.gmzPK) == null || (listKHUok5hr = cJROrderSummaryViewModel2.kHUok5hr()) == null || listKHUok5hr.size() != 1) || ((cJROrderSummaryViewModel3 = this.gmzPK) != null && cJROrderSummaryViewModel3.getAllSuccess()));
        CJROrderSummaryViewModel cJROrderSummaryViewModel5 = this.gmzPK;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel5);
        if (cJROrderSummaryViewModel5.kHUok5hr().size() == 1 || ((cJROrderSummaryViewModel = this.gmzPK) != null && cJROrderSummaryViewModel.getAllSuccess())) {
            return z10 || GTMLoader.eszJ2B0a.k85yoboL();
        }
        return z10;
    }

    @Override // p298jm.LNd998w
    public void ceTXybVl(CJROrderSummaryViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp.ceTXybVl(viewModel);
    }

    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String string;
        String fulfillmentResponse;
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        String strJAM6dcNA = "";
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (string = itemLevelActions.getMessage()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            LNd998w lNd998w = this.njNibPNp;
            Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
            XbU7b xbU7b = (XbU7b) lNd998w;
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.gmzPK;
            Intrinsics.checkNotNull(cJROrderSummaryViewModel);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
            String lowerCase = null;
            CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
            try {
                CJRFullFillmentObject fullFillmentOject = cJROrderedCartZnIff.getFullFillmentOject();
                if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                    fulfillmentResponse = "";
                }
                JSONObject jSONObject = new JSONObject(fulfillmentResponse);
                W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
                strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_ID);
                if (TextUtils.isEmpty(strJAM6dcNA)) {
                    strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            if (StringsKt.equals("postpaid", attributes != null ? attributes.getPaytype() : null, true)) {
                if (TextUtils.isEmpty(strJAM6dcNA)) {
                    int i10 = Gyx10a.v8_os_default_post_action_mobile_postpaid;
                    String strIvfTYNl = xbU7b.ivfTYNl();
                    if (strIvfTYNl != null) {
                        lowerCase = strIvfTYNl.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    string = context.getString(i10, lowerCase);
                } else {
                    int i11 = Gyx10a.v8_os_ref_num_post_action_mobile_postpaid_prepaid_dth;
                    String strIvfTYNl2 = xbU7b.ivfTYNl();
                    if (strIvfTYNl2 != null) {
                        lowerCase = strIvfTYNl2.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    string = context.getString(i11, lowerCase, xbU7b.eLbhX59K(), strJAM6dcNA);
                }
            } else if (TextUtils.isEmpty(strJAM6dcNA)) {
                int i12 = Gyx10a.v8_os_default_post_action_mobile_prepaid;
                String strIvfTYNl3 = xbU7b.ivfTYNl();
                if (strIvfTYNl3 != null) {
                    lowerCase = strIvfTYNl3.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                string = context.getString(i12, lowerCase);
            } else {
                int i13 = Gyx10a.v8_os_ref_num_post_action_mobile_postpaid_prepaid_dth;
                String strIvfTYNl4 = xbU7b.ivfTYNl();
                if (strIvfTYNl4 != null) {
                    lowerCase = strIvfTYNl4.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                string = context.getString(i13, lowerCase, xbU7b.eLbhX59K(), strJAM6dcNA);
            }
        }
        return W7Cnq5.eszJ2B0a.uTIfLNK0(string, strJAM6dcNA);
    }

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
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.gmzPK;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        String strOwktvLvb = owktvLvb(context, cJROrderedCartZnIff);
        if (TextUtils.isEmpty(strOwktvLvb)) {
            String[] stringArray = context.getResources().getStringArray(net.one97.paytm.recharge.HicDZW.recharge_summary_imps_cancel_messages);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            return ArraysKt.toList(stringArray);
        }
        List listAsList = Arrays.asList(context.getString(Gyx10a.v8_os_cancel_bottom_sheet_message, strOwktvLvb));
        Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
        return listAsList;
    }

    @Override // p298jm.HicDZW
    public String e0iijGfH() {
        String name = FJRMobileOrderDetailsFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public String e13FQ6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.e13FQ6(context);
    }

    public String eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.eImdmIyv(context);
    }

    public final CJROrderSummaryViewModel eLbhX59K() {
        return this.gmzPK;
    }

    @Override // p298jm.HicDZW
    public Bundle eS7gMnr() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", VI3TfJlk.class.getName());
        return bundle;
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

    public final Bv3FS eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // p298jm.LNd998w
    public SpannableString f4bPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.f4bPf(context);
    }

    @Override // p298jm.HicDZW
    public Bundle fDw2PHn() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", VI3TfJlk.class.getName());
        return bundle;
    }

    @Override // p298jm.LNd998w
    public String fIz14cTt() {
        return this.njNibPNp.fIz14cTt();
    }

    public String fJF5ikJ(String str, String str2) {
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

    public SpannableString gbFHS2(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.gbFHS2(context, transactionDetail);
    }

    @Override // p298jm.Bv3FS
    public String getScreenName() {
        return this.vo5p9AUA.getScreenName();
    }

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
        return this.njNibPNp.hOK23P5(context);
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

    public String iQJlO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.iQJlO(context);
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
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.gmzPK;
            Intrinsics.checkNotNull(cJROrderSummaryViewModel);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel.znIff();
            Object metaDataResponse = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null;
            Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
            if (map == null || (str = (String) map.get("pay_mode")) == null) {
                str = "";
            }
            if (StringsKt.equals(SDKConstants.TYPE_BANK_MANDATE, str, true)) {
                String[] stringArray = context.getResources().getStringArray(net.one97.paytm.recharge.HicDZW.v8_os_money_deducted_messages_emandate);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                return ArraysKt.toList(stringArray);
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            cJRRechargeUtilities.debugLog("Unable to find e-mandate flag");
            cJRRechargeUtilities.debugLogExceptions(e10);
        }
        String[] stringArray2 = context.getResources().getStringArray(net.one97.paytm.recharge.HicDZW.v8_os_money_deducted_messages);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        return ArraysKt.toList(stringArray2);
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
        String string = context.getString(Gyx10a.v8_os_cancel_bottom_sheet_btn_wait);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.HicDZW
    public String k3b39g5() {
        String name = Jg4Z0Io9.class.getName();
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
        return (iJRPaytmDataModel instanceof CJROrderSummary) && orderedItem.getRefund() != null;
    }

    @Override // p298jm.HicDZW
    public String nyeBEo() {
        String name = FsJiNjAN.class.getName();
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
        String payTypeDisplayLabel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        CJROrderSummaryProductDetail productDetail = orderedItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        CJROrderSummaryProductDetail productDetail2 = orderedItem.getProductDetail();
        CJRAttributes attributes2 = productDetail2 != null ? productDetail2.getAttributes() : null;
        if (StringsKt.equals("postpaid", attributes != null ? attributes.getPaytype() : null, true)) {
            String string = context.getString(Gyx10a.bill_payment);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (attributes2 == null || (payTypeDisplayLabel = attributes2.getPayTypeDisplayLabel()) == null) {
            payTypeDisplayLabel = "";
        }
        String strEszJ2B0a = mY3jR.eszJ2B0a(payTypeDisplayLabel);
        return strEszJ2B0a == null ? "" : strEszJ2B0a;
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

    public SpannableString pe41HzYS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pe41HzYS(context);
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

    public String pv6OM(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.pv6OM(context, rechargeItem);
    }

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
        String name = AL02fFI.class.getName();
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
        String name = CJRProcessingOrderSummaryLayoutV8.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p298jm.LNd998w
    public String rE2D9ww(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String string = context.getString(Gyx10a.v8_os_cancel_bottom_sheet_btn_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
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

    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.gmzPK;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
        int i10 = Gyx10a.recharge_order_status_success;
        String strZDWsfFRp = ((XbU7b) lNd998w).zDWsfFRp();
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        String string = context.getString(i10, strZDWsfFRp);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new SpannableString(upperCase + " " + strZPJpxWz);
    }

    @Override // p298jm.LNd998w
    public List supclA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.supclA(context);
    }

    @Override // p298jm.LNd998w
    public String sxIF4R1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zlPyDfl(context);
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
        return true;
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

    public String yiLiUsMh(String str, String str2) {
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

    public String zPJpxWz(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.zPJpxWz(context, rechargeItem);
    }

    public String zgyCN88q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.zgyCN88q(context);
    }

    public String zlPyDfl(Context context) {
        String strCapitalize;
        String strCapitalize2;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = this.njNibPNp;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998w;
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.gmzPK;
        String rechargeNumberDisplayLabel = null;
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel != null ? cJROrderSummaryViewModel.znIff() : null;
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null) {
            rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel();
        }
        boolean zIsEmpty = TextUtils.isEmpty(rechargeNumberDisplayLabel);
        String str = "";
        if (!zIsEmpty) {
            String strELbhX59K = xbU7b.eLbhX59K();
            return (strELbhX59K == null || (strCapitalize = StringsKt.capitalize(strELbhX59K)) == null) ? "" : strCapitalize;
        }
        int i10 = Gyx10a.v8_os_order_storefront_mobile_bill_payment_title;
        String strELbhX59K2 = xbU7b.eLbhX59K();
        if (strELbhX59K2 != null && (strCapitalize2 = StringsKt.capitalize(strELbhX59K2)) != null) {
            str = strCapitalize2;
        }
        String string = context.getString(i10, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
