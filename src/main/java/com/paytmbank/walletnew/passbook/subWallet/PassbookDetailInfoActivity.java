package com.paytmbank.walletnew.passbook.subWallet;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AAnYcst;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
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
import com.paytmbank.walletnew.QpOuCt;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.subWallet.PassbookDetailInfoActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import fc6oya3h.RFQ3AA8;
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
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\u00060\u0001j\u0002`\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J)\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0005¢\u0006\u0004\b(\u0010\u0004J\r\u0010)\u001a\u00020\u0005¢\u0006\u0004\b)\u0010\u0004R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/paytmbank/walletnew/passbook/subWallet/PassbookDetailInfoActivity;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankActivity;", "<init>", "()V", "", "checkUserLogin", "requestForLogin", "", "transactionId", "fetchTransactionDetail", "(Ljava/lang/String;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "response", "onAPIResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "error1", "onAPIError", "(Ljava/lang/Throwable;)V", "Lcom/paytmbank/walletnew/GMtmhHQ;", "request", "Landroid/content/Context;", "context", "Landroid/content/DialogInterface$OnCancelListener;", "cancelListener", "showNetworkDialog", "(Lcom/paytmbank/walletnew/GMtmhHQ;Landroid/content/Context;Landroid/content/DialogInterface$OnCancelListener;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "showLoader", "hideLoader", "Lcom/airbnb/lottie/LottieAnimationView;", "mLoaderView", "Lcom/airbnb/lottie/LottieAnimationView;", "mTransactionId", "Ljava/lang/String;", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookDetailInfoActivity extends WalletBaseActivity {
    private static final int REQUEST_CODE_SIGN_IN = 0;
    private LottieAnimationView mLoaderView;
    private String mTransactionId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            PassbookDetailInfoActivity.this.onAPIError(pBNetworkCustomError);
        }
    }

    private final void checkUserLogin() {
        if (Lx1jI.ywA25jds(this)) {
            fetchTransactionDetail(this.mTransactionId);
        } else {
            requestForLogin();
        }
    }

    private final void fetchTransactionDetail(String transactionId) {
        String strRjljd6i;
        String strC1pvtY = NaInibRC.rjljd6i().c1pvtY();
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("lastLimit", 1);
            jSONObject2.put("startLimit", 0);
            jSONObject2.put("id", transactionId);
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        MwFCYRl mwFCYRl = new MwFCYRl(strC1pvtY, new HQRREN() { // from class: h9.AAnYcst
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                this.njNibPNp.onAPIResponse((PBNetworkDataModel) obj);
            }
        }, new MY3jR(), new QpOuCt(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookDetailInfoActivity.class.getName());
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog(mwFCYRl, this, new DialogInterface.OnCancelListener() { // from class: h9.RFQ3AA8
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    PassbookDetailInfoActivity.fetchTransactionDetail$lambda$2(this.njNibPNp, dialogInterface);
                }
            });
        } else {
            showLoader();
            HTkVBZ3.zDWsfFRp(mwFCYRl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchTransactionDetail$lambda$2(PassbookDetailInfoActivity passbookDetailInfoActivity, DialogInterface dialogInterface) {
        passbookDetailInfoActivity.hideLoader();
        if (passbookDetailInfoActivity.isFinishing()) {
            return;
        }
        passbookDetailInfoActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAPIError(Throwable error1) {
        LiQxZ8.eszJ2B0a.eLbhX59K(this, error1, PassbookDetailInfoActivity.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAPIResponse(PBNetworkDataModel response) {
        if (response instanceof QpOuCt) {
            QpOuCt qpOuCt = (QpOuCt) response;
            if (StringsKt.equals("SUCCESS", qpOuCt.getStatusCode(), true)) {
                ArrayList<PBCJRTransaction> arrayList = qpOuCt.f2854g;
                if (arrayList == null || arrayList.size() == 0) {
                    Toast.makeText(this, KOcix7AQ.wallet_passbook_no_transaction_found, 0).show();
                    if (isFinishing()) {
                        return;
                    }
                    finish();
                    return;
                }
                PBCJRTransaction pBCJRTransaction = qpOuCt.f2854g.get(0);
                Intrinsics.checkNotNullExpressionValue(pBCJRTransaction, "get(...)");
                Intent intent = new Intent(this, (Class<?>) PassbookTransactionDetailsActivity.class);
                intent.putExtra("passbook_detail_data", pBCJRTransaction);
                intent.putExtra("EXTENDED_TXN_INFO", "getTabName()");
                startActivity(intent);
            } else {
                String string = getString(KOcix7AQ.wallet_passbook_failed_to_load_transaction_detail);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!IJQvNt.aXYSYCVY(qpOuCt.a()) && (string = qpOuCt.a()) == null) {
                    string = "";
                }
                Toast.makeText(this, string, 0).show();
            }
            if (isFinishing()) {
                return;
            }
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(PassbookDetailInfoActivity passbookDetailInfoActivity, DialogInterface dialogInterface, int i10) {
        if (passbookDetailInfoActivity.isFinishing()) {
            return;
        }
        passbookDetailInfoActivity.finish();
    }

    private final void requestForLogin() {
        startActivityForResult(new Intent(this, PassbookHelper.getImplListener().getAuthActivityClass()), 0);
    }

    private final void showNetworkDialog(final GMtmhHQ request, final Context context, final DialogInterface.OnCancelListener cancelListener) {
        AAnYcst.MY3jR mY3jR = new AAnYcst.MY3jR(context);
        mY3jR.setTitle(context.getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(context.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(context.getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new DialogInterface.OnClickListener() { // from class: h9.LNd998w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PassbookDetailInfoActivity.showNetworkDialog$lambda$3(this.njNibPNp, context, request, cancelListener, dialogInterface, i10);
            }
        });
        if (cancelListener != null) {
            mY3jR.oZ7qYn(cancelListener);
        }
        mY3jR.uYRSwDm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkDialog$lambda$3(PassbookDetailInfoActivity passbookDetailInfoActivity, Context context, GMtmhHQ gMtmhHQ, DialogInterface.OnCancelListener onCancelListener, DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.cancel();
        passbookDetailInfoActivity.hideLoader();
        passbookDetailInfoActivity.showLoader();
        if (Lx1jI.eGN7m5(context)) {
            HTkVBZ3.eszJ2B0a(context.getApplicationContext()).aXYSYCVY(gMtmhHQ);
        } else {
            passbookDetailInfoActivity.showNetworkDialog(gMtmhHQ, context, onCancelListener);
        }
    }

    public final void hideLoader() {
        LottieAnimationView lottieAnimationView = this.mLoaderView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.mLoaderView);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0) {
            if (Lx1jI.ywA25jds(this)) {
                checkUserLogin();
            } else if (!isFinishing()) {
                finish();
            }
        }
        if (requestCode == 3 && resultCode == -1) {
            fetchTransactionDetail(this.mTransactionId);
        }
        if (requestCode == 1234) {
            fetchTransactionDetail(this.mTransactionId);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_passbook_detail_info);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        this.mLoaderView = (LottieAnimationView) findViewById(IN53Wicu.wallet_loader);
        String stringExtra = getIntent().getStringExtra("id");
        this.mTransactionId = stringExtra;
        if (IJQvNt.aXYSYCVY(stringExtra)) {
            XrElQq.rtsRj.jbLylZb7(this, getString(KOcix7AQ.wallet_passbook_error), getString(KOcix7AQ.wallet_passbook_transcation_not_available), new DialogInterface.OnClickListener() { // from class: h9.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    PassbookDetailInfoActivity.onCreate$lambda$0(this.njNibPNp, dialogInterface, i10);
                }
            });
        } else {
            checkUserLogin();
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
