package com.paytmbank.walletnew.passbook.spendanalytics.activities;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AAnYcst;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.C1os3;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HQRREN;
import com.paytmbank.walletnew.HTkVBZ3;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.Ie0aog2;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.MwFCYRl;
import com.paytmbank.walletnew.NUIvmoc;
import com.paytmbank.walletnew.QpOuCt;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.S973Qs5;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.Ycisj;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsTransactionDetailActivity;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import fc6oya3h.RFQ3AA8;
import java.text.ParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u00022\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0004¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000e\u0010\u0007J\u001f\u0010\u0010\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0014\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u000e\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&R$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010&R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/paytmbank/walletnew/passbook/spendanalytics/activities/SpendAnalyticsTransactionDetailActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/HQRREN;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/SKLHgO6;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "showProgressDialog", "hideProgressDialog", "dataModel", "onResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "statusCode", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "error1", "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroid/content/DialogInterface$OnClickListener;", "positiveClickListener", "showNetworkDialog", "(Landroid/content/DialogInterface$OnClickListener;)V", "", "payeeID", "selectedMonth", "ldrPnFf5", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/QpOuCt;", "response", "nimiGA", "(Lcom/paytmbank/walletnew/QpOuCt;)V", "njNibPNp", "Lcom/paytmbank/walletnew/QpOuCt;", "getResponse", "()Lcom/paytmbank/walletnew/QpOuCt;", "setResponse", "Landroid/app/Dialog;", "vo5p9AUA", "Landroid/app/Dialog;", "mProgressDialog", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpendAnalyticsTransactionDetailActivity extends BaseActivity implements HQRREN, SKLHgO6 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public QpOuCt response;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Dialog mProgressDialog;

    public static final void kbvYIwF(SpendAnalyticsTransactionDetailActivity spendAnalyticsTransactionDetailActivity, String str, String str2, DialogInterface dialogInterface, int i10) throws ParseException {
        spendAnalyticsTransactionDetailActivity.ldrPnFf5(str, str2);
    }

    public static final void z4RQA(SpendAnalyticsTransactionDetailActivity spendAnalyticsTransactionDetailActivity, View view) {
        spendAnalyticsTransactionDetailActivity.finish();
    }

    public final void hideProgressDialog() {
        try {
            Dialog dialog = this.mProgressDialog;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    Dialog dialog2 = this.mProgressDialog;
                    Intrinsics.checkNotNull(dialog2);
                    dialog2.dismiss();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void ldrPnFf5(final String payeeID, final String selectedMonth) throws ParseException {
        if (payeeID == null) {
            return;
        }
        C1os3 c1os3 = C1os3.eszJ2B0a;
        String strOsx7Pl0E = c1os3.osx7Pl0E(selectedMonth);
        String strIvfTYNl = c1os3.ivfTYNl(selectedMonth);
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if ((bankSSOToken != null ? XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        MwFCYRl mwFCYRlEszJ2B0a = Ycisj.eszJ2B0a.eszJ2B0a(this, strOsx7Pl0E, "0", strIvfTYNl, payeeID, "100", this, this);
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog(new DialogInterface.OnClickListener() { // from class: f9.O5Z56VT6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) throws ParseException {
                    SpendAnalyticsTransactionDetailActivity.kbvYIwF(this.njNibPNp, payeeID, selectedMonth, dialogInterface, i10);
                }
            });
        } else {
            showProgressDialog();
            HTkVBZ3.eszJ2B0a(this).aXYSYCVY(mwFCYRlEszJ2B0a);
        }
    }

    public final void nimiGA(QpOuCt response) {
        View viewFindViewById = findViewById(IN53Wicu.historyRecyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new Ie0aog2(this, response != null ? response.b() : null));
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws ParseException {
        String str;
        String str2;
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_activity_spend_by_one_category_history);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.gray), true);
        S973Qs5 s973Qs5 = (S973Qs5) getIntent().getSerializableExtra("request_store_history");
        String str3 = s973Qs5 != null ? s973Qs5.f2979a : null;
        if (s973Qs5 == null || (str = s973Qs5.f2984f) == null) {
            str = "";
        }
        ldrPnFf5(str3, str);
        View viewFindViewById = findViewById(IN53Wicu.backArrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((ImageButton) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: f9.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpendAnalyticsTransactionDetailActivity.z4RQA(this.njNibPNp, view);
            }
        });
        View viewFindViewById2 = findViewById(IN53Wicu.categoryItemName);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        if (TextUtils.isEmpty(s973Qs5 != null ? s973Qs5.f2982d : null)) {
            if (StringsKt.equals(s973Qs5 != null ? s973Qs5.f2979a : null, "others", true)) {
                textView.setText(QrScanSessionLogger.ACTION_OTHERS);
            }
        } else {
            textView.setText(s973Qs5 != null ? s973Qs5.f2982d : null);
        }
        View viewFindViewById3 = findViewById(IN53Wicu.amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        String string = getString(KOcix7AQ.wallet_passbook_rs_symbol);
        String strOsx7Pl0E = NUIvmoc.osx7Pl0E(s973Qs5 != null ? s973Qs5.f2983e : null);
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getFormattedAmount(...)");
        textView2.setText(string + StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null));
        View viewFindViewById4 = findViewById(IN53Wicu.noOfPayments);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        if (s973Qs5 == null || (str2 = s973Qs5.f2982d) == null || !Intrinsics.areEqual(str2, "Transfers")) {
            if (Intrinsics.areEqual(s973Qs5 != null ? s973Qs5.f2980b : null, "1")) {
                textView3.setText(s973Qs5.f2980b + " Payment");
            } else {
                textView3.setText((s973Qs5 != null ? s973Qs5.f2980b : null) + " Payments");
            }
        } else if (Intrinsics.areEqual(s973Qs5.f2980b, "1")) {
            textView3.setText(s973Qs5.f2980b + " Transfer");
        } else {
            textView3.setText(s973Qs5.f2980b + " Transfers");
        }
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), s973Qs5 != null ? s973Qs5.f2981c : null, null, 2, null).oZ7qYn(), (ImageView) findViewById(IN53Wicu.favStoreIcon), null, 2, null);
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int statusCode, PBNetworkDataModel model, PBNetworkCustomError error1) {
        hideProgressDialog();
        if (!isFinishing()) {
            PBNetworkCustomError pBNetworkCustomError = error1 == null ? new PBNetworkCustomError() : error1;
            LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
            if (!liQxZ8.zDWsfFRp(this, pBNetworkCustomError)) {
                if ((error1 == null || error1.getStatusCode() != -1) && ((error1 != null && error1.getStatusCode() == 410) || ((error1 != null && error1.getStatusCode() == 401) || (error1 != null && error1.getStatusCode() == 403)))) {
                    liQxZ8.aXYSYCVY(this, SpendAnalyticsTransactionDetailActivity.class.getName(), null, error1, true, false);
                } else {
                    liQxZ8.eLbhX59K(this, error1, SpendAnalyticsTransactionDetailActivity.class.getName());
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity
    public void showNetworkDialog(DialogInterface.OnClickListener positiveClickListener) {
        Intrinsics.checkNotNullParameter(positiveClickListener, "positiveClickListener");
        AAnYcst.MY3jR mY3jR = new AAnYcst.MY3jR(this);
        mY3jR.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), positiveClickListener);
        mY3jR.uYRSwDm();
    }

    public final void showProgressDialog() {
        try {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = XrElQq.rtsRj.yTRok27e(this);
            }
            Dialog dialog = this.mProgressDialog;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    return;
                }
                Dialog dialog2 = this.mProgressDialog;
                Intrinsics.checkNotNull(dialog2);
                dialog2.show();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.HQRREN
    public void onResponse(PBNetworkDataModel dataModel) {
        if (!isFinishing() && (dataModel instanceof QpOuCt)) {
            QpOuCt qpOuCt = (QpOuCt) dataModel;
            this.response = qpOuCt;
            if (StringsKt.equals("SUCCESS", qpOuCt != null ? qpOuCt.a() : null, true)) {
                nimiGA(this.response);
            } else {
                String string = getString(KOcix7AQ.wallet_passbook_alert);
                QpOuCt qpOuCt2 = this.response;
                Lx1jI.iu8f9oI(this, string, qpOuCt2 != null ? qpOuCt2.a() : null);
            }
            hideProgressDialog();
        }
    }
}
