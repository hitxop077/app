package com.paytmbank.walletnew.passbook.giftVoucher;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.HicDZW;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.F2eIDhA8;
import com.paytmbank.walletnew.GMtmhHQ;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HQRREN;
import com.paytmbank.walletnew.HTkVBZ3;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IXjeG;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.MwFCYRl;
import com.paytmbank.walletnew.NaInibRC;
import com.paytmbank.walletnew.NkLCk;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.ZTg5voY;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.giftVoucher.GiftVoucherRedeemActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import fc6oya3h.RFQ3AA8;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0005J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010\u001cJ\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b(\u0010)J)\u0010/\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0005R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\u0016\u0010@\u001a\u0004\u0018\u00010?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u00190Bj\b\u0012\u0004\u0012\u00020\u0019`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/paytmbank/walletnew/passbook/giftVoucher/GiftVoucherRedeemActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/passbook/giftVoucher/AAnYcst$LNd998w;", "Lcom/paytmbank/walletnew/passbook/giftVoucher/MY3jR$AAnYcst;", "<init>", "()V", "", "fetchGitVoucherList", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "response1", "onAPIResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "error1", "onAPIError", "(Ljava/lang/Throwable;)V", "Lcom/paytmbank/walletnew/GMtmhHQ;", "request", "Landroid/content/Context;", "context", "Landroid/content/DialogInterface$OnCancelListener;", "cancelListener", "showNetworkDialog", "(Lcom/paytmbank/walletnew/GMtmhHQ;Landroid/content/Context;Landroid/content/DialogInterface$OnCancelListener;)V", "Lcom/paytmbank/walletnew/NkLCk;", "subwalletStatusResponseList", "showAlertDialog", "(Lcom/paytmbank/walletnew/NkLCk;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "loadJSONFromAsset", "()Ljava/lang/String;", "showLoader", "hideLoader", "onClick", "tranId", "onConfirm", "(Ljava/lang/String;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDismisDialog", "Landroidx/recyclerview/widget/RecyclerView;", "gvRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/airbnb/lottie/LottieAnimationView;", "mLoaderView", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/paytmbank/walletnew/passbook/giftVoucher/AAnYcst;", "mAdapter", "Lcom/paytmbank/walletnew/passbook/giftVoucher/AAnYcst;", "Landroid/widget/TextView;", "noGvData", "Landroid/widget/TextView;", "gvHeadingText", "Lcom/google/android/material/textfield/TextInputLayout;", "editInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mGVResponseLists", "Ljava/util/ArrayList;", "gvTitile", "Ljava/lang/String;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiftVoucherRedeemActivity extends BaseActivity implements AAnYcst.LNd998w, com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.AAnYcst {
    private final TextInputLayout editInputLayout;
    private TextView gvHeadingText;
    private RecyclerView gvRecycleView;
    private String gvTitile;
    private AAnYcst mAdapter;
    private final ArrayList<NkLCk> mGVResponseLists = new ArrayList<>();
    private LottieAnimationView mLoaderView;
    private TextView noGvData;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            GiftVoucherRedeemActivity.this.onAPIError(pBNetworkCustomError);
        }
    }

    private final void fetchGitVoucherList() {
        String strRjljd6i;
        String strDUI84 = NaInibRC.rjljd6i().dUI84();
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ppiType", AddMoneyConstants.ADD_MONEY_DESTINATION_GV);
            jSONObject2.put("ppiStatus", "UNCLAIMED");
            jSONObject.put("request", jSONObject2);
            jSONObject.put("metadata", "Testing");
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", "SALES_TO_USER_CREDIT");
        } catch (JSONException unused) {
        }
        MwFCYRl mwFCYRl = new MwFCYRl(strDUI84, new HQRREN() { // from class: d9.RFQ3AA8
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                this.njNibPNp.onAPIResponse((PBNetworkDataModel) obj);
            }
        }, new MY3jR(), new ZTg5voY(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, GiftVoucherRedeemActivity.class.getName());
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog(mwFCYRl, this, new DialogInterface.OnCancelListener() { // from class: d9.LNd998w
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    GiftVoucherRedeemActivity.fetchGitVoucherList$lambda$2(this.njNibPNp, dialogInterface);
                }
            });
        } else {
            showLoader();
            HTkVBZ3.zDWsfFRp(mwFCYRl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchGitVoucherList$lambda$2(GiftVoucherRedeemActivity giftVoucherRedeemActivity, DialogInterface dialogInterface) {
        giftVoucherRedeemActivity.hideLoader();
        if (giftVoucherRedeemActivity.isFinishing()) {
            return;
        }
        giftVoucherRedeemActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAPIError(Throwable error1) {
        if (isFinishing()) {
            return;
        }
        hideLoader();
        LiQxZ8.eszJ2B0a.eLbhX59K(this, error1, GiftVoucherRedeemActivity.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAPIResponse(PBNetworkDataModel response1) {
        if (response1 instanceof ZTg5voY) {
            hideLoader();
            ZTg5voY zTg5voY = (ZTg5voY) response1;
            if (!StringsKt.equals("SUCCESS", zTg5voY.getStatusCode(), true)) {
                String string = getString(KOcix7AQ.wallet_passbook_failed_to_load_transaction_detail);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!IJQvNt.aXYSYCVY(zTg5voY.b()) && (string = zTg5voY.b()) == null) {
                    string = "";
                }
                Toast.makeText(this, string, 0).show();
                return;
            }
            if (zTg5voY.a() != null && zTg5voY.a().a() != null) {
                ArrayList arrayListA = zTg5voY.a().a();
                Intrinsics.checkNotNullExpressionValue(arrayListA, "getSubwalletStatusResponseList(...)");
                this.mGVResponseLists.addAll(arrayListA);
                AAnYcst aAnYcst = this.mAdapter;
                Intrinsics.checkNotNull(aAnYcst);
                aAnYcst.notifyDataSetChanged();
                return;
            }
            TextView textView = this.noGvData;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.noGvData;
            if (textView2 != null) {
                textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_no_data), this.gvTitile));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(GiftVoucherRedeemActivity giftVoucherRedeemActivity, View view) {
        F2eIDhA8.zDWsfFRp(giftVoucherRedeemActivity, "gift_voucher", "gv_redeem_back_clicked", null, null, null, "/passbook/gift-voucher-redeem", "WALLET");
        BaseActivity.Companion mY3jR = BaseActivity.INSTANCE;
        if (mY3jR.eszJ2B0a() == 1 || mY3jR.eszJ2B0a() == 0) {
            giftVoucherRedeemActivity.showLogoutDialog();
        } else {
            giftVoucherRedeemActivity.finish();
        }
    }

    private final void showAlertDialog(NkLCk subwalletStatusResponseList) {
        com.paytmbank.walletnew.passbook.giftVoucher.MY3jR mY3jR = new com.paytmbank.walletnew.passbook.giftVoucher.MY3jR();
        mY3jR.setCancelable(false);
        Bundle bundle = new Bundle();
        bundle.putSerializable("subwallet_data", subwalletStatusResponseList);
        mY3jR.setArguments(bundle);
        mY3jR.show(getSupportFragmentManager(), "Alert");
    }

    private final void showNetworkDialog(final GMtmhHQ request, final Context context, final DialogInterface.OnCancelListener cancelListener) {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
        mY3jR.setTitle(context.getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(context.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(context.getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new DialogInterface.OnClickListener() { // from class: d9.AAnYcst
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                GiftVoucherRedeemActivity.showNetworkDialog$lambda$3(this.njNibPNp, context, request, cancelListener, dialogInterface, i10);
            }
        });
        if (cancelListener != null) {
            mY3jR.oZ7qYn(cancelListener);
        }
        mY3jR.uYRSwDm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkDialog$lambda$3(GiftVoucherRedeemActivity giftVoucherRedeemActivity, Context context, GMtmhHQ gMtmhHQ, DialogInterface.OnCancelListener onCancelListener, DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.cancel();
        giftVoucherRedeemActivity.hideLoader();
        giftVoucherRedeemActivity.showLoader();
        if (Lx1jI.eGN7m5(context)) {
            HTkVBZ3.eszJ2B0a(context.getApplicationContext()).aXYSYCVY(gMtmhHQ);
        } else {
            giftVoucherRedeemActivity.showNetworkDialog(gMtmhHQ, context, onCancelListener);
        }
    }

    public final void hideLoader() {
        LottieAnimationView lottieAnimationView = this.mLoaderView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.mLoaderView);
    }

    public final String loadJSONFromAsset() {
        try {
            InputStream inputStreamOpen = getAssets().open("gv.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return new String(bArr, UTF_8);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1234) {
            fetchGitVoucherList();
        }
        if (resultCode == -1) {
            if (requestCode == 3) {
                fetchGitVoucherList();
            }
            AAnYcst aAnYcst = this.mAdapter;
            if (aAnYcst != null) {
                Intrinsics.checkNotNull(aAnYcst);
                if (aAnYcst.getItemCount() == 0) {
                    setResult(-1, new Intent());
                    finish();
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.giftVoucher.AAnYcst.LNd998w
    public void onClick(NkLCk subwalletStatusResponseList) {
        Intrinsics.checkNotNullParameter(subwalletStatusResponseList, "subwalletStatusResponseList");
        F2eIDhA8.zDWsfFRp(getApplicationContext(), "gift_voucher", "gv_redeembutton_clicked", null, null, null, "/passbook/gift-voucher-redeem", "WALLET");
        showAlertDialog(subwalletStatusResponseList);
    }

    @Override // com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.AAnYcst
    public void onConfirm(String tranId) {
        int size = this.mGVResponseLists.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 < this.mGVResponseLists.size() && StringsKt.equals(this.mGVResponseLists.get(i10).e(), tranId, true)) {
                ArrayList<NkLCk> arrayList = this.mGVResponseLists;
                if (arrayList.contains(arrayList.get(i10))) {
                    ArrayList<NkLCk> arrayList2 = this.mGVResponseLists;
                    arrayList2.remove(arrayList2.get(i10));
                    AAnYcst aAnYcst = this.mAdapter;
                    Intrinsics.checkNotNull(aAnYcst);
                    aAnYcst.notifyDataSetChanged();
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_gift_voucher_redeem);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        String giftVoucherTitleNew = PassbookHelper.getImplListener().getGiftVoucherTitleNew(this);
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        this.gvTitile = giftVoucherTitleNew;
        this.gvRecycleView = (RecyclerView) findViewById(IN53Wicu.gvRecycleView);
        this.noGvData = (TextView) findViewById(IN53Wicu.noGvData);
        this.mLoaderView = (LottieAnimationView) findViewById(IN53Wicu.gift_voucher_loader);
        TextView textView = (TextView) findViewById(IN53Wicu.gvHeadingText);
        this.gvHeadingText = textView;
        if (textView != null) {
            textView.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_redeem_header), this.gvTitile));
        }
        this.mAdapter = new AAnYcst(this.mGVResponseLists, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getApplicationContext());
        RecyclerView recyclerView = this.gvRecycleView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.gvRecycleView;
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(new HicDZW());
        }
        RecyclerView recyclerView3 = this.gvRecycleView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.mAdapter);
        }
        androidx.recyclerview.widget.Lx1jI lx1jI = new androidx.recyclerview.widget.Lx1jI(this, 1);
        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(this, VxC6IxVA.wallet_pass_gv_divider);
        Intrinsics.checkNotNull(drawableOsx7Pl0E);
        lx1jI.eLbhX59K(drawableOsx7Pl0E);
        RecyclerView recyclerView4 = this.gvRecycleView;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(lx1jI);
        }
        fetchGitVoucherList();
        ((ImageView) findViewById(IN53Wicu.back_arrow)).setOnClickListener(new View.OnClickListener() { // from class: d9.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftVoucherRedeemActivity.onCreate$lambda$0(this.njNibPNp, view);
            }
        });
    }

    @Override // com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.AAnYcst
    public void onDismisDialog() {
        AAnYcst aAnYcst = this.mAdapter;
        if (aAnYcst != null) {
            Intrinsics.checkNotNull(aAnYcst);
            if (aAnYcst.getItemCount() == 0) {
                setResult(-1, new Intent());
                finish();
            }
        }
    }

    public final void showLoader() {
        LottieAnimationView lottieAnimationView = this.mLoaderView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        IXjeG.eszJ2B0a.eLbhX59K(this.mLoaderView);
    }
}
