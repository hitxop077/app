package net.one97.paytm.recharge.ordersummary.activity;

import Ml.JQAVH;
import Nl.LNd998w;
import Ql.AAnYcst;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import net.one97.paytm.recharge.common.utils.ItX6BnZf;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Can be merged with AJRechargeOrderSummaryActivity")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u0006J5\u0010)\u001a\u00020\t2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u00132\b\b\u0002\u0010'\u001a\u00020\u00132\b\b\u0002\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010*J=\u00102\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u0010\u0006J\u001f\u00107\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\r2\u0006\u00106\u001a\u00020\u0013¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0011¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0006J\u001d\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010\u0006R$\u0010H\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u001eR$\u0010N\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010:\"\u0004\bL\u0010MR$\u0010R\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010J\u001a\u0004\bP\u0010:\"\u0004\bQ\u0010MR\"\u0010\u0014\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010T¨\u0006["}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/activity/CJRBaseOrderSummaryActivity;", "Lnet/one97/paytm/recharge/common/activity/CJRRechargeBaseActivity;", "", "LMl/JQAVH;", "Lnet/one97/paytm/DuA2vx;", "<init>", "()V", "LNl/MY3jR;", "request", "", "utI2b6", "(LNl/MY3jR;)V", "hideProgressDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "orderId", "", "afterCancelRecharge", "Lom/AAnYcst;", "hawkEyeModel", "vzUOf", "(Ljava/lang/String;ZLom/AAnYcst;)V", "tEbMphw", "(Ljava/lang/String;Lom/AAnYcst;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "response", "rIHX3", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "vtWRdB6", "url", "pJRO5", "(Ljava/lang/String;Ljava/lang/String;)V", "unpHX", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedList", "repeat", "repeatAmount", "redirectToChat", "qfNLGfG", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ZZZ)V", Item.KEY_TAG, "", "statusCode", "Lcom/paytm/network/model/IJRPaytmDataModel;", "model", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "onBackPressed", "inLoadPageBundle", "finishActivity", "dUMDR3", "(Landroid/os/Bundle;Z)V", "xDFeab8G", "()Ljava/lang/String;", "gmzPK", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "rechargeCart", "Ljava/lang/Class;", "jjhZYMmG", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)Ljava/lang/Class;", "show", "dismiss", "bBHqyf", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "gWHlGdCk", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "lMYBjm1Z", "mOrderSummary", "xnFvJEz", "Ljava/lang/String;", "rNBr2J6", "pLwVUFgf", "(Ljava/lang/String;)V", "mFrom", "cOkM2", "getMOrderNo", "setMOrderNo", "mOrderNo", "sRtu3PUY", "Z", "tsE7SX", "()Z", "rVVCuD", "(Z)V", "ytgMq", "mHomeLaunchCalled", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CJRBaseOrderSummaryActivity extends CJRRechargeBaseActivity implements JQAVH, DuA2vx {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public CJROrderSummary mOrderSummary;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String mOrderNo;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean afterCancelRecharge;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String mFrom;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean mHomeLaunchCalled;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRBaseOrderSummaryActivity.this.pz7TsV(tag, i10, iJRPaytmDataModel, networkCustomError, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRBaseOrderSummaryActivity.this.hideProgressDialog();
            if (iJRPaytmDataModel instanceof CJROrderSummary) {
                CJRBaseOrderSummaryActivity.this.rIHX3((CJROrderSummary) iJRPaytmDataModel);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressDialog() {
        try {
            removeProgressDialog();
        } catch (IllegalStateException unused) {
        }
    }

    public static /* synthetic */ void iKLSkMU1(CJRBaseOrderSummaryActivity cJRBaseOrderSummaryActivity, CJROrderedCart cJROrderedCart, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleRepeatRetryForRecharge");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            z12 = false;
        }
        cJRBaseOrderSummaryActivity.qfNLGfG(cJROrderedCart, z10, z11, z12);
    }

    public static final void jac3rpKK(CJRBaseOrderSummaryActivity cJRBaseOrderSummaryActivity, DialogInterface dialogInterface, int i10) {
        cJRBaseOrderSummaryActivity.finish();
    }

    public final void dUMDR3(Bundle inLoadPageBundle, boolean finishActivity) {
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cJRHomePageItem.setUrl(mY3jR.aXYSYCVY(applicationContext).bsO5Vo("home_url", "", true));
        Intent intentELbhX59K = Ql.MY3jR.eszJ2B0a.eLbhX59K(this);
        if (inLoadPageBundle != null) {
            intentELbhX59K.putExtra(SFMiYa.EXTRA_INTENT_LOAD_BANNER_FROM_ORDERSUMMARY, inLoadPageBundle);
        }
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        intentELbhX59K.putExtra(SFMiYa.CLEAR_MOBILE_DATA, true);
        intentELbhX59K.putExtra("resultant fragment type", xDFeab8G());
        if (!TextUtils.isEmpty(this.mFrom) && StringsKt.equals(this.mFrom, "Payment", true)) {
            intentELbhX59K.putExtra(SFMiYa.INTENT_EXTRA_RESET_FF, true);
        }
        startActivity(intentELbhX59K);
        if (finishActivity) {
            finish();
        }
    }

    /* JADX INFO: renamed from: gWHlGdCk, reason: from getter */
    public final CJROrderSummary getMOrderSummary() {
        return this.mOrderSummary;
    }

    public Class jjhZYMmG(CJRRechargeCart rechargeCart) {
        return Ql.MY3jR.eszJ2B0a.zDWsfFRp();
    }

    public final void lMYBjm1Z(CJROrderSummary cJROrderSummary) {
        this.mOrderSummary = cJROrderSummary;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (TextUtils.isEmpty(this.mFrom) || (!(StringsKt.equals(this.mFrom, "Payment", true) || StringsKt.equals(this.mFrom, SFMiYa.PAYTM_AUTOMATIC, true)) || this.mOrderSummary == null || this.mHomeLaunchCalled)) {
            if (!StringsKt.equals("recharge_chat", this.mFrom, true)) {
                Intent intent = new Intent();
                intent.putExtra("extra_action_updated", false);
                setResult(-1, intent);
            }
            finish();
            return;
        }
        this.mHomeLaunchCalled = true;
        dUMDR3(null, false);
        CJROrderSummary cJROrderSummary = this.mOrderSummary;
        ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary != null ? cJROrderSummary.getOrderedCartList() : null;
        Intrinsics.checkNotNull(orderedCartList);
        CJROrderedCart cJROrderedCart = orderedCartList.get(0);
        Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
        iKLSkMU1(this, cJROrderedCart, false, false, false, 12, null);
        finish();
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String id2;
        setTheme(NUIvmoc.WhiteStatusBarTheme);
        super.onCreate(savedInstanceState);
        this.mFrom = getIntent().getStringExtra("From");
        this.mOrderNo = getIntent().getStringExtra("order_id");
        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
        if (itX6BnZf.osx7Pl0E() != null) {
            CJROrderSummary cJROrderSummaryOsx7Pl0E = itX6BnZf.osx7Pl0E();
            itX6BnZf.zPJpxWz(null);
            if (cJROrderSummaryOsx7Pl0E == null || (id2 = cJROrderSummaryOsx7Pl0E.getId()) == null || !StringsKt.equals(id2, this.mOrderNo, true)) {
                return;
            }
            this.mOrderSummary = cJROrderSummaryOsx7Pl0E;
        }
    }

    public final void pJRO5(String url, String orderId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intent intent = new Intent(this, (Class<?>) Ql.MY3jR.eszJ2B0a.aXYSYCVY());
        intent.putExtra("resultant activity", jjhZYMmG(null).getName());
        Bundle bundle = new Bundle();
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setUrlType("order_summary");
        cJRHomePageItem.setUrl(url);
        bundle.putSerializable("extra_home_data", cJRHomePageItem);
        bundle.putString("order_id", orderId);
        bundle.putString("origin", "deeplinking");
        intent.putExtra("resultant activity_bundle", bundle);
        startActivity(intent);
        finish();
    }

    public final void pLwVUFgf(String str) {
        this.mFrom = str;
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, Ml.JQAVH
    public void pz7TsV(String tag, int statusCode, IJRPaytmDataModel model, NetworkCustomError error, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        hideProgressDialog();
        removeProgressDialog();
        CJRRechargeUtilities.handleError$default(CJRRechargeUtilities.INSTANCE, tag, this, null, error, false, 0, hawkEyeModel, 52, null);
    }

    public void qfNLGfG(CJROrderedCart orderedList, boolean repeat, boolean repeatAmount, boolean redirectToChat) {
        Intrinsics.checkNotNullParameter(orderedList, "orderedList");
    }

    public final void rIHX3(CJROrderSummary response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (getIntent().hasExtra("intent_extra_wallet_paytm_assist_gtmevents")) {
                Serializable serializableExtra = getIntent().getSerializableExtra("intent_extra_wallet_paytm_assist_gtmevents");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.PaytmAssistGAEventsData");
                AAnYcst.eszJ2B0a.q1ORKN(this.mOrderSummary, (Mxizm49z) serializableExtra, this);
            }
        } catch (Throwable unused) {
        }
        vtWRdB6(response);
    }

    /* JADX INFO: renamed from: rNBr2J6, reason: from getter */
    public final String getMFrom() {
        return this.mFrom;
    }

    public final void rVVCuD(boolean z10) {
        this.afterCancelRecharge = z10;
    }

    public void tEbMphw(String orderId, p451om.AAnYcst hawkEyeModel) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(hawkEyeModel, "hawkEyeModel");
        String strKOOHmYh = GTMLoader.eszJ2B0a.kOOHmYh(orderId);
        if (strKOOHmYh == null) {
            strKOOHmYh = "";
        }
        if (TextUtils.isEmpty(strKOOHmYh)) {
            unpHX();
            return;
        }
        if (TextUtils.isEmpty(CJRRechargeUtilities.INSTANCE.getSSOToken(this))) {
            pJRO5(strKOOHmYh, orderId);
            return;
        }
        String str = ((Object) Bv3FS.osx7Pl0E(strKOOHmYh, this)) + SFMiYa.ORDER_HISTORY_URL;
        if (getIntent() != null && (stringExtra = getIntent().getStringExtra("pg_screen")) != null) {
            str = ((Object) str) + SFMiYa.ORDER_PG_SCREEN_URL + stringExtra;
        }
        HashMap map = new HashMap();
        map.put("sso_token", VVpVRy.zDWsfFRp(this));
        Nl.AAnYcst aAnYcst = new Nl.AAnYcst("fetch_order_detail", str, new MY3jR(), new CJROrderSummary(), map, hawkEyeModel);
        aAnYcst.oZ7qYn("order_detail_request");
        utI2b6(aAnYcst);
    }

    /* JADX INFO: renamed from: tsE7SX, reason: from getter */
    public final boolean getAfterCancelRecharge() {
        return this.afterCancelRecharge;
    }

    public final void unpHX() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(Gyx10a.error));
        builder.setMessage(getResources().getString(Gyx10a.msg_invalid_url)).setCancelable(false).setPositiveButton(getResources().getString(Gyx10a.ok_re), new DialogInterface.OnClickListener() { // from class: cm.LNd998w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                CJRBaseOrderSummaryActivity.jac3rpKK(this.njNibPNp, dialogInterface, i10);
            }
        });
        builder.create().show();
    }

    public final void utI2b6(Nl.MY3jR request) {
        if (Lx1jI.eGN7m5(this)) {
            showProgressDialog(this, getString(Gyx10a.please_wait_re));
            LNd998w.zDWsfFRp(getApplicationContext()).eszJ2B0a(request);
        } else {
            if (isFinishing()) {
                return;
            }
            sRtu3PUY(request);
        }
    }

    public void vtWRdB6(CJROrderSummary response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.mOrderSummary = response;
    }

    public final void vzUOf(String orderId, boolean afterCancelRecharge, p451om.AAnYcst hawkEyeModel) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(hawkEyeModel, "hawkEyeModel");
        this.afterCancelRecharge = afterCancelRecharge;
        tEbMphw(orderId, hawkEyeModel);
    }

    public final String xDFeab8G() {
        return SFMiYa.URL_TYPE_MAIN;
    }

    public void dismiss() {
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity
    public void gmzPK() {
    }

    public void show() {
    }
}
