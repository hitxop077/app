package com.paytmbank.walletnew.passbook.statementDownload.activity;

import android.R;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.utils.CommonRequestUtils;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.Bak36;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HQRREN;
import com.paytmbank.walletnew.HTkVBZ3;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.JxWbA;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LastFinancialYearStatementDownloadResponse;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.MwFCYRl;
import com.paytmbank.walletnew.NUIvmoc;
import com.paytmbank.walletnew.NaInibRC;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.RHy3ULm;
import com.paytmbank.walletnew.RZwu3;
import com.paytmbank.walletnew.SAp9Bi1B;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.ZKBAd;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.statementDownload.SelectDurationActivity;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.q8;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.AXWzg4r;
import p497q7.IJQvNt;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p549s.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u008e\u00012\u00020\u00012\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u00022\u00020\u0005:\u0002\u008e\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J+\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u0007J\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0007J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J)\u0010'\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b,\u0010(J\u0011\u0010-\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0019H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0007J\u0019\u00104\u001a\u0002032\b\u0010&\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0007J\u0019\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010>H\u0014¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\b¢\u0006\u0004\bB\u0010\u0007J)\u0010G\u001a\u00020\b2\u0006\u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u00020\"2\b\u0010F\u001a\u0004\u0018\u00010EH\u0014¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00192\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\bH\u0004¢\u0006\u0004\bM\u0010\u0007J\u000f\u0010N\u001a\u00020\bH\u0004¢\u0006\u0004\bN\u0010\u0007J\r\u0010O\u001a\u00020\b¢\u0006\u0004\bO\u0010\u0007J\u001f\u0010Q\u001a\u00020\b2\u000e\u0010P\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¢\u0006\u0004\bQ\u0010RJ7\u0010X\u001a\u00020\b2\u0006\u0010S\u001a\u00020\"2\u000e\u0010T\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u000e\u0010W\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VH\u0016¢\u0006\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u0018\u0010d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010^R\u0018\u0010e\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010r\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010mR\u0018\u0010s\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010^R\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010}\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0014\u0010\u007f\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010~R\u0015\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010.R(\u0010\u0084\u0001\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0081\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0085\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u0087\u0001R(\u0010\u008c\u0001\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0081\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0083\u0001R\u0015\u0010:\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010.¨\u0006\u008f\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/statementDownload/activity/StatementDownloadActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/HQRREN;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/SKLHgO6;", "<init>", "()V", "", "openDateSelectorScreen", "updateEmailIdContainerView", "", "radioOption", "fromDate", "toDate", "sendCustomPulseEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "sendOpenScreenPulseEvent", "Landroid/widget/RadioButton;", "radio", "setRadioButton", "(Landroid/widget/RadioButton;)V", "radioButton", "Landroid/view/View;", "border", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setupDurationRadioView", "(Landroid/widget/RadioButton;Landroid/view/View;Z)V", "initWalletPassbookDowloadView", "initTollPassbookDowloadView", "message", "showPreviousYearStatementDownloadDialog", "(Ljava/lang/String;)V", "", "days", "sendStatementDurationEvent", "(I)V", "date", "getFormattedDate", "(Ljava/lang/String;)Ljava/lang/String;", "formatFrom", "formatTo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getFormattedDateForToll", "setToEndTime", "()Ljava/lang/String;", "checkForEmailExist", "downloadStatement", "(Z)V", "sendProceedClickedEvent", "", "getDateMillis", "(Ljava/lang/String;)J", "closeScreen", "showDownloadResponseDialog", "(Ljava/lang/String;Z)V", "email", "successMessage", "openStatementSentSuccessfullyBottomSheetDialogFragment", "(Ljava/lang/String;Ljava/lang/String;)V", "editEmailId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onProceedClicked", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/Menu;", "menu", "onPrepareOptionsMenu", "(Landroid/view/Menu;)Z", "showProgressDialog", "hideProgressDialog", "showNetworkDialog", "dataModel", "onResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "statusCode", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "error1", "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroid/widget/RadioGroup;", "radioGroup", "Landroid/widget/RadioGroup;", "from", "Ljava/lang/String;", "to", "Landroid/app/Dialog;", "mProgressDialog", "Landroid/app/Dialog;", "calleeFragment", "headerTitle", "mSelectDurationRbtn", "Landroid/widget/RadioButton;", "Landroid/widget/TextView;", "mEditEmailIdTv", "Landroid/widget/TextView;", "emailIdTv", "Landroid/widget/EditText;", "mDateFromEdt", "Landroid/widget/EditText;", "mDateToEdt", "Landroidx/core/widget/NestedScrollView;", "mScrollView", "Landroidx/core/widget/NestedScrollView;", "mEnterEmailIdEdt", "emailId", "Lcom/paytmbank/walletnew/q8;", "viewModel", "Lcom/paytmbank/walletnew/q8;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "onSelectDurationRbtnChanged", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getLastFinancialYearData", "()Lkotlin/Unit;", "lastFinancialYearData", "isComeFromWallet", "()Z", "isPreviousYearCSTFlowEnable", "getMessage", "", "getPaytmWalletStatementDownloadRequestHeaders", "()Ljava/util/Map;", "paytmWalletStatementDownloadRequestHeaders", "Lorg/json/JSONObject;", "getPaytmWalletStatementDownloadRequest", "()Lorg/json/JSONObject;", "paytmWalletStatementDownloadRequest", "getTollWalletStatementDownloadRequest", "tollWalletStatementDownloadRequest", "getTollWalletStatementDownloadRequestHeaders", "tollWalletStatementDownloadRequestHeaders", "getSuccessMessage", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatementDownloadActivity extends BaseActivity implements HQRREN, SKLHgO6 {
    private static final int ACCOUNT_STATEMENT_DOWNLOAD_LIMIT = 10;
    public static final String KEY_CALLING_FRAGMENT = "CallingFragment";
    public static final String KEY_DOWNLOAD_COUNT = "accountStatementDownloadCount";
    public static final String KEY_FROM = "from";
    public static final String KEY_HEADER_TITLE = "header_title";
    public static final String KEY_STATEMENT_DOWNLOAD_TIMESTAMP = "accountStatementDownloadTimestamp";
    public static final String KEY_TO = "to";
    public static final String PASSBOOK_WALLET_FRAGMENT = "PassbookWalletFragment";
    private static final int REQUEST_CODE_EDIT_EMAILID = 1;
    private static final int REQ_CODE = 5363;
    private static final String TOLL_ACCEPTED = "TOLL_REQUEST_ACCEPTED";
    public static final String TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT = "TransactionTollPassageHistoryFragment";
    private String emailId;
    private TextView emailIdTv;
    private String from;
    private String headerTitle;
    private EditText mDateFromEdt;
    private EditText mDateToEdt;
    private TextView mEditEmailIdTv;
    private EditText mEnterEmailIdEdt;
    private Dialog mProgressDialog;
    private NestedScrollView mScrollView;
    private RadioButton mSelectDurationRbtn;
    private RadioGroup radioGroup;
    private String to;
    private q8 viewModel;
    private String calleeFragment = PASSBOOK_WALLET_FRAGMENT;
    private final CompoundButton.OnCheckedChangeListener onSelectDurationRbtnChanged = new CompoundButton.OnCheckedChangeListener() { // from class: g9.RFQ3AA8
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            StatementDownloadActivity.onSelectDurationRbtnChanged$lambda$8(this.njNibPNp, compoundButton, z10);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ StatementDownloadActivity vo5p9AUA;

        public AAnYcst(boolean z10, StatementDownloadActivity statementDownloadActivity) {
            this.njNibPNp = z10;
            this.vo5p9AUA = statementDownloadActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.cancel();
            if (!this.njNibPNp || this.vo5p9AUA.isFinishing()) {
                return;
            }
            this.vo5p9AUA.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ArrayList {
        public MY3jR(String str, String str2, String str3, List list) {
            super(list);
            if (Intrinsics.areEqual(str, "Select a duration")) {
                addAll(Arrays.asList("", "", "", "", str2, str3));
            }
        }

        public /* bridge */ boolean a(String str) {
            return super.contains(str);
        }

        public /* bridge */ int b(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int c(String str) {
            return super.lastIndexOf(str);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return a((String) obj);
            }
            return false;
        }

        public /* bridge */ boolean d(String str) {
            return super.remove(str);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return b((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return c((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return d((String) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return a();
        }

        public /* bridge */ int a() {
            return super.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.cancel();
            if (Lx1jI.eGN7m5(StatementDownloadActivity.this)) {
                StatementDownloadActivity.this.downloadStatement(true);
            } else {
                StatementDownloadActivity.this.showNetworkDialog();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_lastFinancialYearData_$lambda$7(StatementDownloadActivity statementDownloadActivity, ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(zKBAd, "<destruct>");
        RHy3ULm rHy3ULmEszJ2B0a = zKBAd.eszJ2B0a();
        LastFinancialYearStatementDownloadResponse lastFinancialYearStatementDownloadResponse = (LastFinancialYearStatementDownloadResponse) zKBAd.aXYSYCVY();
        statementDownloadActivity.hideProgressDialog();
        if (rHy3ULmEszJ2B0a != RHy3ULm.SUCCESS) {
            String string = statementDownloadActivity.getString(KOcix7AQ.wallet_passbook_oops_something_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            statementDownloadActivity.showDownloadResponseDialog(string, false);
            return;
        }
        if (lastFinancialYearStatementDownloadResponse == null) {
            String string2 = statementDownloadActivity.getString(KOcix7AQ.wallet_passbook_oops_something_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            statementDownloadActivity.showDownloadResponseDialog(string2, false);
            return;
        }
        String statusMessage = lastFinancialYearStatementDownloadResponse.getStatusMessage();
        String statusCode = lastFinancialYearStatementDownloadResponse.getStatusCode();
        if (lastFinancialYearStatementDownloadResponse.getStatus() == null || !StringsKt.equals(lastFinancialYearStatementDownloadResponse.getStatus(), "SUCCESS", true)) {
            if (statusMessage == null || statusMessage.length() == 0) {
                statusMessage = statementDownloadActivity.getString(KOcix7AQ.wallet_passbook_oops_something_went_wrong);
            }
            if (statusCode == null || !(Intrinsics.areEqual(statusCode, CJRConstants.StatusCode_AM006) || Intrinsics.areEqual(statusCode, CJRConstants.StatusCode_AM007))) {
                statementDownloadActivity.showDownloadResponseDialog(statusMessage, false);
                return;
            } else {
                statementDownloadActivity.showPreviousYearStatementDownloadDialog(statusMessage);
                return;
            }
        }
        if (statusMessage == null || statusMessage.length() == 0) {
            statusMessage = statementDownloadActivity.getResources().getString(KOcix7AQ.wallet_passbook_msg_statement_sent_for_last_financial_year);
        }
        EditText editText = statementDownloadActivity.mEnterEmailIdEdt;
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        int length = strValueOf.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strValueOf.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string3 = strValueOf.subSequence(i10, length + 1).toString();
        if (string3.length() == 0) {
            TextView textView = statementDownloadActivity.emailIdTv;
            String strValueOf2 = String.valueOf(textView != null ? textView.getText() : null);
            int length2 = strValueOf2.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length2) {
                boolean z13 = Intrinsics.compare((int) strValueOf2.charAt(!z12 ? i11 : length2), 32) <= 0;
                if (z12) {
                    if (!z13) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z13) {
                    i11++;
                } else {
                    z12 = true;
                }
            }
            string3 = strValueOf2.subSequence(i11, length2 + 1).toString();
        }
        statementDownloadActivity.openStatementSentSuccessfullyBottomSheetDialogFragment(string3, statusMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downloadStatement(boolean checkForEmailExist) {
        String stringFromGTM;
        if (IJQvNt.aXYSYCVY(Lx1jI.ajI4U(this)) && !isComeFromWallet()) {
            if (checkForEmailExist) {
                androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
                mY3jR.setTitle(getString(KOcix7AQ.wallet_passbook_email_id_required));
                mY3jR.osx7Pl0E(getMessage());
                mY3jR.setPositiveButton(KOcix7AQ.wallet_passbook_proceed, new DialogInterface.OnClickListener() { // from class: g9.MY3jR
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        this.njNibPNp.editEmailId();
                    }
                });
                mY3jR.setNegativeButton(KOcix7AQ.wallet_passbook_cancel, new DialogInterface.OnClickListener() { // from class: g9.N1vNRFSd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        StatementDownloadActivity.downloadStatement$lambda$15(dialogInterface, i10);
                    }
                });
                mY3jR.uYRSwDm();
                return;
            }
            return;
        }
        new HashMap();
        new HashMap().put("screen_name", StatementDownloadActivity.class.getName());
        new JSONObject();
        if (TextUtils.isEmpty(this.from) || TextUtils.isEmpty(this.to)) {
            return;
        }
        String str = "";
        if (!StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true) ? (stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("async_toll_passbook_download")) != null : (stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("async_passbook_download")) != null) {
            str = stringFromGTM;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(this, str);
        setToEndTime();
        sendProceedClickedEvent();
        MwFCYRl mwFCYRl = StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true) ? new MwFCYRl(strAXYSYCVY, this, this, new RZwu3(), null, getPaytmWalletStatementDownloadRequestHeaders(), getPaytmWalletStatementDownloadRequest().toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, StatementDownloadActivity.class.getName()) : new MwFCYRl(strAXYSYCVY, this, this, new SAp9Bi1B(), null, getTollWalletStatementDownloadRequestHeaders(), getTollWalletStatementDownloadRequest().toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, StatementDownloadActivity.class.getName());
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog();
        } else {
            showProgressDialog();
            HTkVBZ3.eszJ2B0a(getApplicationContext()).aXYSYCVY(mwFCYRl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadStatement$lambda$15(DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void editEmailId() {
        Intent editEmailIdIntent = PassbookHelper.getImplListener().getEditEmailIdIntent(this);
        Intrinsics.checkNotNull(editEmailIdIntent);
        startActivityForResult(editEmailIdIntent, 1);
    }

    private final long getDateMillis(String date) {
        Date date2;
        try {
            date2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(date);
        } catch (ParseException unused) {
            date2 = null;
        }
        Intrinsics.checkNotNull(date2);
        return date2.getTime();
    }

    private final String getFormattedDate(String date) {
        return getFormattedDate(date, "dd/MM/yyyy", "yyyy-MM-dd HH:mm:ss");
    }

    private final String getFormattedDateForToll(String date) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd", getResources().getConfiguration().locale).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).parse(date));
        } catch (ParseException unused) {
            return null;
        }
    }

    private final Unit getLastFinancialYearData() {
        androidx.lifecycle.ZKBAd zKBAdHdY4U1I;
        q8 q8Var = this.viewModel;
        if (q8Var != null && (zKBAdHdY4U1I = q8Var.hdY4U1I()) != null) {
            zKBAdHdY4U1I.observe(this, new RNKsLmd() { // from class: g9.XbU7b
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    StatementDownloadActivity._get_lastFinancialYearData_$lambda$7(this.njNibPNp, (ZKBAd) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    private final String getMessage() {
        String string = getString(KOcix7AQ.wallet_passbook_msg_update_email_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final JSONObject getPaytmWalletStatementDownloadRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("from", this.from);
            jSONObject2.put("to", this.to);
            EditText editText = this.mEnterEmailIdEdt;
            if (editText != null && editText.getVisibility() == 0) {
                EditText editText2 = this.mEnterEmailIdEdt;
                if (NUIvmoc.zDWsfFRp(editText2 != null ? editText2.getText() : null)) {
                    EditText editText3 = this.mEnterEmailIdEdt;
                    this.emailId = String.valueOf(editText3 != null ? editText3.getText() : null);
                    EditText editText4 = this.mEnterEmailIdEdt;
                    jSONObject2.put("email", String.valueOf(editText4 != null ? editText4.getText() : null));
                }
            }
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", SFMiYa.RTB_FILTERED_USER_TXN_HISTORY);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private final Map<String, String> getPaytmWalletStatementDownloadRequestHeaders() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", VVpVRy.zDWsfFRp(this));
        map.put("Accept-Encoding", "gzip");
        return map;
    }

    private final String getSuccessMessage() {
        Editable text;
        Editable text2;
        RadioGroup radioGroup = this.radioGroup;
        Integer numValueOf = radioGroup != null ? Integer.valueOf(radioGroup.getCheckedRadioButtonId()) : null;
        int i10 = IN53Wicu.rd_duration_1month;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            String string = getString(KOcix7AQ.wallet_passbook_msg_statement_sent_for_1_month);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        int i11 = IN53Wicu.rd_duration_3_month;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            String string2 = getString(KOcix7AQ.wallet_passbook_msg_statement_sent_for_3_month);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        int i12 = IN53Wicu.rd_duration_6_month;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            String string3 = getString(KOcix7AQ.wallet_passbook_msg_statement_sent_for_6_month);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        int i13 = IN53Wicu.rd_duration_1_year;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            String string4 = getString(KOcix7AQ.wallet_passbook_msg_statement_sent_for_1_year);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        int i14 = IN53Wicu.rd_duration_current_fy;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            String string5 = getString(KOcix7AQ.wallet_passbook_msg_statement_sent_for_current_financial_year);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        int i15 = IN53Wicu.rd_duration_custom;
        if (numValueOf == null || numValueOf.intValue() != i15) {
            return "";
        }
        EditText editText = this.mDateFromEdt;
        Integer numValueOf2 = (editText == null || (text2 = editText.getText()) == null) ? null : Integer.valueOf(text2.length());
        Intrinsics.checkNotNull(numValueOf2);
        if (numValueOf2.intValue() <= 0) {
            return "";
        }
        EditText editText2 = this.mDateToEdt;
        Integer numValueOf3 = (editText2 == null || (text = editText2.getText()) == null) ? null : Integer.valueOf(text.length());
        Intrinsics.checkNotNull(numValueOf3);
        if (numValueOf3.intValue() <= 0) {
            return "";
        }
        int i16 = KOcix7AQ.wallet_passbook_msg_statement_sent_for_custom_time;
        EditText editText3 = this.mDateFromEdt;
        String strValueOf = String.valueOf(editText3 != null ? editText3.getText() : null);
        EditText editText4 = this.mDateToEdt;
        String string6 = getString(i16, strValueOf, String.valueOf(editText4 != null ? editText4.getText() : null));
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    private final JSONObject getTollWalletStatementDownloadRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("startIndex", 1);
            jSONObject2.put("fromDate", getFormattedDateForToll(this.from));
            jSONObject2.put("toDate", getFormattedDateForToll(this.to));
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private final Map<String, String> getTollWalletStatementDownloadRequestHeaders() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", VVpVRy.zDWsfFRp(this));
        map.put("tokentype", "OAUTH");
        map.put(CommonRequestUtils.CACHE_CONTROL_HEADER, "no-cache");
        return map;
    }

    private final void initTollPassbookDowloadView() {
        RadioGroup radioGroup = this.radioGroup;
        RadioButton radioButton = radioGroup != null ? (RadioButton) radioGroup.findViewById(IN53Wicu.rd_duration_1month) : null;
        Intrinsics.checkNotNull(radioButton);
        RadioGroup radioGroup2 = this.radioGroup;
        setupDurationRadioView(radioButton, radioGroup2 != null ? radioGroup2.findViewById(IN53Wicu.border_duration_1_month) : null, true);
        RadioGroup radioGroup3 = this.radioGroup;
        RadioButton radioButton2 = radioGroup3 != null ? (RadioButton) radioGroup3.findViewById(IN53Wicu.rd_duration_3_month) : null;
        Intrinsics.checkNotNull(radioButton2);
        RadioGroup radioGroup4 = this.radioGroup;
        setupDurationRadioView(radioButton2, radioGroup4 != null ? radioGroup4.findViewById(IN53Wicu.border_duration_3_month) : null, false);
        RadioGroup radioGroup5 = this.radioGroup;
        RadioButton radioButton3 = radioGroup5 != null ? (RadioButton) radioGroup5.findViewById(IN53Wicu.rd_duration_6_month) : null;
        Intrinsics.checkNotNull(radioButton3);
        RadioGroup radioGroup6 = this.radioGroup;
        setupDurationRadioView(radioButton3, radioGroup6 != null ? radioGroup6.findViewById(IN53Wicu.border_duration_6_month) : null, false);
        RadioGroup radioGroup7 = this.radioGroup;
        RadioButton radioButton4 = radioGroup7 != null ? (RadioButton) radioGroup7.findViewById(IN53Wicu.rd_duration_1_year) : null;
        Intrinsics.checkNotNull(radioButton4);
        RadioGroup radioGroup8 = this.radioGroup;
        setupDurationRadioView(radioButton4, radioGroup8 != null ? radioGroup8.findViewById(IN53Wicu.border_duration_1_year) : null, false);
        RadioGroup radioGroup9 = this.radioGroup;
        RadioButton radioButton5 = radioGroup9 != null ? (RadioButton) radioGroup9.findViewById(IN53Wicu.rd_duration_current_fy) : null;
        Intrinsics.checkNotNull(radioButton5);
        RadioGroup radioGroup10 = this.radioGroup;
        setupDurationRadioView(radioButton5, radioGroup10 != null ? radioGroup10.findViewById(IN53Wicu.border_duration_current_fy) : null, false);
        RadioGroup radioGroup11 = this.radioGroup;
        RadioButton radioButton6 = radioGroup11 != null ? (RadioButton) radioGroup11.findViewById(IN53Wicu.rd_duration_last_fy) : null;
        Intrinsics.checkNotNull(radioButton6);
        RadioGroup radioGroup12 = this.radioGroup;
        setupDurationRadioView(radioButton6, radioGroup12 != null ? radioGroup12.findViewById(IN53Wicu.border_duration_last_fy) : null, false);
        RadioGroup radioGroup13 = this.radioGroup;
        RadioButton radioButton7 = radioGroup13 != null ? (RadioButton) radioGroup13.findViewById(IN53Wicu.rd_duration_custom) : null;
        Intrinsics.checkNotNull(radioButton7);
        setupDurationRadioView(radioButton7, null, true);
    }

    private final void initWalletPassbookDowloadView() {
        RadioGroup radioGroup = this.radioGroup;
        RadioButton radioButton = radioGroup != null ? (RadioButton) radioGroup.findViewById(IN53Wicu.rd_duration_1month) : null;
        Intrinsics.checkNotNull(radioButton);
        RadioGroup radioGroup2 = this.radioGroup;
        setupDurationRadioView(radioButton, radioGroup2 != null ? radioGroup2.findViewById(IN53Wicu.border_duration_1_month) : null, PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.IS_ONE_MONTH_WALLET_STATEMENT_ENABLED, true));
        RadioGroup radioGroup3 = this.radioGroup;
        RadioButton radioButton2 = radioGroup3 != null ? (RadioButton) radioGroup3.findViewById(IN53Wicu.rd_duration_3_month) : null;
        Intrinsics.checkNotNull(radioButton2);
        RadioGroup radioGroup4 = this.radioGroup;
        setupDurationRadioView(radioButton2, radioGroup4 != null ? radioGroup4.findViewById(IN53Wicu.border_duration_3_month) : null, PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.IS_THREE_MONTH_WALLET_STATEMENT_ENABLED, true));
        RadioGroup radioGroup5 = this.radioGroup;
        RadioButton radioButton3 = radioGroup5 != null ? (RadioButton) radioGroup5.findViewById(IN53Wicu.rd_duration_6_month) : null;
        Intrinsics.checkNotNull(radioButton3);
        RadioGroup radioGroup6 = this.radioGroup;
        setupDurationRadioView(radioButton3, radioGroup6 != null ? radioGroup6.findViewById(IN53Wicu.border_duration_6_month) : null, PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.IS_SIX_MONTH_WALLET_STATEMENT_ENABLED, true));
        RadioGroup radioGroup7 = this.radioGroup;
        RadioButton radioButton4 = radioGroup7 != null ? (RadioButton) radioGroup7.findViewById(IN53Wicu.rd_duration_1_year) : null;
        Intrinsics.checkNotNull(radioButton4);
        RadioGroup radioGroup8 = this.radioGroup;
        setupDurationRadioView(radioButton4, radioGroup8 != null ? radioGroup8.findViewById(IN53Wicu.border_duration_1_year) : null, PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.IS_ONE_YEAR_WALLET_STATEMENT_ENABLED, true));
        boolean booleanFromGTM = PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.IS_CURRENT_FY_WALLET_STATEMENT_ENABLED, false);
        RadioGroup radioGroup9 = this.radioGroup;
        RadioButton radioButton5 = radioGroup9 != null ? (RadioButton) radioGroup9.findViewById(IN53Wicu.rd_duration_current_fy) : null;
        Intrinsics.checkNotNull(radioButton5);
        RadioGroup radioGroup10 = this.radioGroup;
        setupDurationRadioView(radioButton5, radioGroup10 != null ? radioGroup10.findViewById(IN53Wicu.border_duration_current_fy) : null, booleanFromGTM);
        boolean booleanFromGTM2 = PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.GTM_KEY_WALLET_PASSBOOK_STATEMENT_FINANCIAL_YEAR, true);
        RadioGroup radioGroup11 = this.radioGroup;
        RadioButton radioButton6 = radioGroup11 != null ? (RadioButton) radioGroup11.findViewById(IN53Wicu.rd_duration_last_fy) : null;
        Intrinsics.checkNotNull(radioButton6);
        RadioGroup radioGroup12 = this.radioGroup;
        setupDurationRadioView(radioButton6, radioGroup12 != null ? radioGroup12.findViewById(IN53Wicu.border_duration_last_fy) : null, booleanFromGTM2);
        RadioGroup radioGroup13 = this.radioGroup;
        RadioButton radioButton7 = radioGroup13 != null ? (RadioButton) radioGroup13.findViewById(IN53Wicu.rd_duration_custom) : null;
        Intrinsics.checkNotNull(radioButton7);
        setupDurationRadioView(radioButton7, null, PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.IS_CUSTOM_DURATION_WALLET_STATEMENT_ENABLED, true));
        if (booleanFromGTM) {
            RadioGroup radioGroup14 = this.radioGroup;
            TextView textView = radioGroup14 != null ? (TextView) radioGroup14.findViewById(IN53Wicu.label_duration_current_fy) : null;
            Intrinsics.checkNotNull(textView);
            q8 q8Var = this.viewModel;
            textView.setText(q8Var != null ? q8Var.pRC4y(0) : null);
            textView.setVisibility(0);
        }
        if (booleanFromGTM2) {
            RadioGroup radioGroup15 = this.radioGroup;
            TextView textView2 = radioGroup15 != null ? (TextView) radioGroup15.findViewById(IN53Wicu.label_duration_last_fy) : null;
            Intrinsics.checkNotNull(textView2);
            q8 q8Var2 = this.viewModel;
            textView2.setText(q8Var2 != null ? q8Var2.pRC4y(1) : null);
            textView2.setVisibility(0);
        }
    }

    private final boolean isComeFromWallet() {
        return StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true);
    }

    private final boolean isPreviousYearCSTFlowEnable() {
        return PassbookHelper.getImplListener().getBooleanFromGTM("pbIsCstFlowEnabledOneYear", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$13(StatementDownloadActivity statementDownloadActivity) {
        NestedScrollView nestedScrollView = statementDownloadActivity.mScrollView;
        Intrinsics.checkNotNull(nestedScrollView);
        nestedScrollView.rJCQt16(130);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(StatementDownloadActivity statementDownloadActivity, View view) {
        RadioGroup radioGroup = statementDownloadActivity.radioGroup;
        Intrinsics.checkNotNull(radioGroup);
        if (radioGroup.getCheckedRadioButtonId() < 0) {
            AXWzg4r.zPJpxWz(statementDownloadActivity, statementDownloadActivity.getString(KOcix7AQ.wallet_passbook_no_duration_selected), statementDownloadActivity.getString(KOcix7AQ.wallet_passbook_select_duration_to_proceed));
        } else {
            statementDownloadActivity.onProceedClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(StatementDownloadActivity statementDownloadActivity, View view) {
        if (statementDownloadActivity.isFinishing()) {
            return;
        }
        BaseActivity.Companion mY3jR = BaseActivity.INSTANCE;
        if (mY3jR.eszJ2B0a() == 1 || mY3jR.eszJ2B0a() == 0) {
            statementDownloadActivity.showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(StatementDownloadActivity statementDownloadActivity, View view) {
        EditText editText = statementDownloadActivity.mEnterEmailIdEdt;
        if (editText != null) {
            editText.setVisibility(0);
        }
        statementDownloadActivity.findViewById(IN53Wicu.emailIdContainerLl).setVisibility(8);
        EditText editText2 = statementDownloadActivity.mEnterEmailIdEdt;
        if (editText2 != null) {
            editText2.setText(Lx1jI.ajI4U(statementDownloadActivity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSelectDurationRbtnChanged$lambda$8(StatementDownloadActivity statementDownloadActivity, CompoundButton compoundButton, boolean z10) {
        if (z10) {
            statementDownloadActivity.openDateSelectorScreen();
        } else {
            statementDownloadActivity.findViewById(IN53Wicu.duration_ll).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openDateSelectorScreen() {
        Intent intent = new Intent(this, (Class<?>) SelectDurationActivity.class);
        if (StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true)) {
            intent.putExtra("removeDurationLimit", true);
        } else if (StringsKt.equals(this.calleeFragment, TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT, true)) {
            intent.putExtra("45daysCheck", true);
        }
        startActivityForResult(intent, REQ_CODE);
    }

    private final void openStatementSentSuccessfullyBottomSheetDialogFragment(String email, String successMessage) {
        Bak36 bak36 = new Bak36(successMessage, email, new Bak36.AAnYcst() { // from class: g9.W7Cnq5
            @Override // com.paytmbank.walletnew.Bak36.AAnYcst
            public final void onDismiss() {
                StatementDownloadActivity.openStatementSentSuccessfullyBottomSheetDialogFragment$lambda$16(this.eszJ2B0a);
            }
        });
        bak36.setCancelable(false);
        try {
            bak36.show(getSupportFragmentManager(), "StatementSentSuccessfullyBottomsheetDialogFragment");
        } catch (Exception e10) {
            GU39Hcg gU39HcgAXYSYCVY = GU39Hcg.aXYSYCVY();
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            gU39HcgAXYSYCVY.zDWsfFRp(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openStatementSentSuccessfullyBottomSheetDialogFragment$lambda$16(StatementDownloadActivity statementDownloadActivity) {
        if (statementDownloadActivity.isFinishing()) {
            return;
        }
        statementDownloadActivity.finish();
    }

    private final void sendCustomPulseEvents(String radioOption, String fromDate, String toDate) {
        PassbookHelper.getImplListener().sendNewCustomGTMEventsWithMultipleLabel(this, CJRConstants.GTM_EVENT_NEW_WALLET_PASSBOOK, "proceed_clicked", new MY3jR(radioOption, fromDate, toDate, Arrays.asList(CJRConstants.GTM_EVENT_NEW_WALLET_DURATION_SELECTED, radioOption)), null, CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN, "WALLET");
    }

    private final void sendOpenScreenPulseEvent() {
        PassbookHelper.getImplListener().sendOpenScreenGTMEventWithMultipleLabels(this, CJRConstants.GTM_EVENT_NEW_WALLET_PASSBOOK, null, null, null, CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN, "WALLET");
    }

    private final void sendProceedClickedEvent() {
        try {
            if (StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true)) {
                HashMap map = new HashMap();
                map.put("screenName", "/net/one97/paytm/passbook/select_duration");
                int iRound = Math.round(Math.abs(getDateMillis(this.to) - getDateMillis(this.from)) / 8.64E7f);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iRound);
                map.put("wallet_passjava.lang.Stringbook_statement_duration", sb2.toString());
                map.put("vertical_name", "WALLET");
                PassbookHelper.getImplListener().sendCustomEventWithMap("wallet_passbook_proceed_clicked", map, this);
            }
        } catch (Exception unused) {
        }
    }

    private final void sendStatementDurationEvent(int days) {
        try {
            HashMap map = new HashMap();
            if (StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true)) {
                map.put("new_wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
                map.put("new_wallet_passbook_statement_duration", days + " days");
                map.put("vertical_name", "WALLET");
                PassbookHelper.getImplListener().sendCustomEventWithMap("new_wallet_passbook_statement_proceed_clicked", map, getApplicationContext());
            }
        } catch (Exception unused) {
            String str = Lx1jI.eszJ2B0a;
        }
    }

    private final void setRadioButton(RadioButton radio) {
        radio.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.paytm_blue), fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.wallet_color_8a101010)}));
        radio.invalidate();
        radio.requestLayout();
    }

    private final String setToEndTime() {
        Date date;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);
        try {
            date = simpleDateFormat.parse(this.to);
        } catch (ParseException unused) {
            date = null;
        }
        if (date != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            this.to = simpleDateFormat.format(calendar.getTime());
        }
        return this.to;
    }

    private final void setupDurationRadioView(RadioButton radioButton, View border, boolean enabled) {
        if (!enabled) {
            radioButton.setVisibility(8);
            if (border != null) {
                border.setVisibility(8);
                return;
            }
            return;
        }
        setRadioButton(radioButton);
        radioButton.setVisibility(0);
        if (border != null) {
            border.setVisibility(0);
        }
    }

    private final void showDownloadResponseDialog(String message, boolean closeScreen) {
        if (isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.osx7Pl0E(message);
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_ok), new AAnYcst(closeScreen, this));
        mY3jR.uYRSwDm();
    }

    private final void showPreviousYearStatementDownloadDialog(String message) {
        com.paytmbank.walletnew.RFQ3AA8.rtsRj.vZVj6pRS(this, null, message, getString(KOcix7AQ.wallet_passbook_proceed), getString(KOcix7AQ.wallet_passbook_cancel), true, new DialogInterface.OnClickListener() { // from class: g9.GU39Hcg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                StatementDownloadActivity.showPreviousYearStatementDownloadDialog$lambda$11(this.njNibPNp, dialogInterface, i10);
            }
        }, new DialogInterface.OnClickListener() { // from class: g9.HicDZW
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                StatementDownloadActivity.showPreviousYearStatementDownloadDialog$lambda$12(dialogInterface, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPreviousYearStatementDownloadDialog$lambda$11(StatementDownloadActivity statementDownloadActivity, DialogInterface dialogInterface, int i10) {
        String strIvfTYNl = NaInibRC.rjljd6i().ivfTYNl();
        Intrinsics.checkNotNull(strIvfTYNl);
        if (StringsKt.startsWith$default(strIvfTYNl, "http", false, 2, (Object) null)) {
            try {
                statementDownloadActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strIvfTYNl)));
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(statementDownloadActivity, "No application can handle this request. Please install a webbrowser", 1).show();
            }
        } else {
            PassbookHelper.getImplListener().fireDeeplink(strIvfTYNl, statementDownloadActivity);
        }
        statementDownloadActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPreviousYearStatementDownloadDialog$lambda$12(DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    private final void updateEmailIdContainerView() {
        if (IJQvNt.aXYSYCVY(Lx1jI.ajI4U(this))) {
            findViewById(IN53Wicu.enterEmailIdEdt).setVisibility(0);
            findViewById(IN53Wicu.emailIdContainerLl).setVisibility(8);
            return;
        }
        findViewById(IN53Wicu.enterEmailIdEdt).setVisibility(8);
        findViewById(IN53Wicu.emailIdContainerLl).setVisibility(0);
        String strAjI4U = Lx1jI.ajI4U(this);
        Intrinsics.checkNotNullExpressionValue(strAjI4U, "getEmail(...)");
        View viewFindViewById = findViewById(IN53Wicu.emailIdTv);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(strAjI4U);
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

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        q8 q8Var;
        RadioGroup radioGroup;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_CODE) {
            if (requestCode == 1) {
                downloadStatement(false);
                return;
            }
            if (requestCode == 3 && resultCode == -1 && (q8Var = this.viewModel) != null) {
                String str = this.emailId;
                Intrinsics.checkNotNull(str);
                q8Var.mdZSo(1, str);
                return;
            }
            return;
        }
        if (resultCode != -1) {
            if (resultCode == 0 && (radioGroup = this.radioGroup) != null) {
                radioGroup.clearCheck();
                return;
            }
            return;
        }
        RadioGroup radioGroup2 = this.radioGroup;
        if (radioGroup2 != null) {
            radioGroup2.check(IN53Wicu.rd_duration_custom);
        }
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog();
            return;
        }
        if (data != null && data.hasExtra("from") && data.hasExtra("to")) {
            String stringExtra = data.getStringExtra("from");
            String stringExtra2 = data.getStringExtra("to");
            if (stringExtra == null || stringExtra2 == null) {
                return;
            }
            if (!isComeFromWallet()) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy");
                    sendStatementDurationEvent(Lx1jI.oyaOvpOs(simpleDateFormat.parse(stringExtra), simpleDateFormat.parse(stringExtra2)));
                } catch (ParseException unused) {
                }
                this.from = getFormattedDate(stringExtra, "dd MMM yyyy", "yyyy-MM-dd HH:mm:ss");
                String formattedDate = getFormattedDate(stringExtra2, "dd MMM yyyy", "yyyy-MM-dd HH:mm:ss");
                this.to = formattedDate;
                if (this.from == null || formattedDate == null) {
                    return;
                }
                downloadStatement(true);
                return;
            }
            findViewById(IN53Wicu.duration_ll).setVisibility(0);
            EditText editText = this.mDateFromEdt;
            if (editText != null) {
                editText.setText(getFormattedDate(stringExtra, "dd MMM yyyy", "dd/MM/yyyy"));
            }
            EditText editText2 = this.mDateToEdt;
            if (editText2 != null) {
                editText2.setText(getFormattedDate(stringExtra2, "dd MMM yyyy", "dd/MM/yyyy"));
            }
            NestedScrollView nestedScrollView = this.mScrollView;
            if (nestedScrollView != null) {
                nestedScrollView.post(new Runnable() { // from class: g9.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        StatementDownloadActivity.onActivityResult$lambda$13(this.njNibPNp);
                    }
                });
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_w_passbook_module_statement_duration);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        this.viewModel = (q8) new KpPYc30(this).eszJ2B0a(q8.class);
        setTitle(getString(KOcix7AQ.wallet_passbook_top_menu_passbook));
        if (getIntent() != null && !TextUtils.isEmpty(getIntent().getStringExtra("CallingFragment"))) {
            this.calleeFragment = getIntent().getStringExtra("CallingFragment");
        }
        String stringExtra = getIntent().getStringExtra("header_title");
        this.headerTitle = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            setTitle(this.headerTitle);
        }
        this.radioGroup = (RadioGroup) findViewById(IN53Wicu.id_passbook_dialog_radio_group);
        if (StringsKt.equals(this.calleeFragment, TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT, true)) {
            initTollPassbookDowloadView();
        } else {
            initWalletPassbookDowloadView();
        }
        this.mSelectDurationRbtn = (RadioButton) findViewById(IN53Wicu.rd_duration_custom);
        this.mEditEmailIdTv = (TextView) findViewById(IN53Wicu.editEmailIdTv);
        this.emailIdTv = (TextView) findViewById(IN53Wicu.emailIdTv);
        this.mScrollView = (NestedScrollView) findViewById(IN53Wicu.scroll_view);
        this.mEnterEmailIdEdt = (EditText) findViewById(IN53Wicu.enterEmailIdEdt);
        findViewById(IN53Wicu.id_proceed_btn).setOnClickListener(new View.OnClickListener() { // from class: g9.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatementDownloadActivity.onCreate$lambda$0(this.njNibPNp, view);
            }
        });
        findViewById(IN53Wicu.back_arrow_imv).setOnClickListener(new View.OnClickListener() { // from class: g9.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatementDownloadActivity.onCreate$lambda$1(this.njNibPNp, view);
            }
        });
        this.mDateFromEdt = (EditText) findViewById(IN53Wicu.fromDateEdt);
        this.mDateToEdt = (EditText) findViewById(IN53Wicu.toDateEdt);
        if (isComeFromWallet()) {
            updateEmailIdContainerView();
        }
        RadioButton radioButton = this.mSelectDurationRbtn;
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(this.onSelectDurationRbtnChanged);
        }
        TextView textView = this.mEditEmailIdTv;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: g9.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StatementDownloadActivity.onCreate$lambda$2(this.njNibPNp, view);
                }
            });
        }
        EditText editText = this.mDateFromEdt;
        if (editText != null) {
            editText.setOnClickListener(new View.OnClickListener() { // from class: g9.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.openDateSelectorScreen();
                }
            });
        }
        EditText editText2 = this.mDateToEdt;
        if (editText2 != null) {
            editText2.setOnClickListener(new View.OnClickListener() { // from class: g9.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.openDateSelectorScreen();
                }
            });
        }
        getLastFinancialYearData();
        sendOpenScreenPulseEvent();
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int statusCode, PBNetworkDataModel model, PBNetworkCustomError error1) {
        hideProgressDialog();
        if (isFinishing()) {
            return;
        }
        LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
        Intrinsics.checkNotNull(error1);
        if (liQxZ8.zDWsfFRp(this, error1)) {
            return;
        }
        if (error1.getStatusCode() == -1 || (error1.getStatusCode() != 410 && error1.getStatusCode() != 401 && error1.getStatusCode() != 403)) {
            liQxZ8.eLbhX59K(this, error1, StatementDownloadActivity.class.getName());
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("finish_activity", true);
        setResult(-1, intent);
        liQxZ8.aXYSYCVY(this, StatementDownloadActivity.class.getName(), null, error1, true, false);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return super.onPrepareOptionsMenu(menu);
    }

    public final void showNetworkDialog() {
        if (isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new RFQ3AA8());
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

    private final String getFormattedDate(String date, String formatFrom, String formatTo) {
        try {
            return new SimpleDateFormat(formatTo, Locale.ENGLISH).format(new SimpleDateFormat(formatFrom, getResources().getConfiguration().locale).parse(date));
        } catch (ParseException unused) {
            return null;
        }
    }

    @Override // com.paytmbank.walletnew.HQRREN
    public void onResponse(PBNetworkDataModel dataModel) {
        hideProgressDialog();
        if (isFinishing()) {
            return;
        }
        boolean z10 = false;
        if (dataModel instanceof RZwu3) {
            RZwu3 rZwu3 = (RZwu3) dataModel;
            if (StringsKt.equals("UTH_MONTH_COUNT_EXCEED", rZwu3.getStatusCode(), true) && isComeFromWallet() && isPreviousYearCSTFlowEnable()) {
                RadioGroup radioGroup = this.radioGroup;
                if (radioGroup != null) {
                    radioGroup.clearCheck();
                }
                String string = getString(KOcix7AQ.wallet_passbook_msg_previous_year_statement_download);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showPreviousYearStatementDownloadDialog(string);
                return;
            }
            if (!StringsKt.equals(SFMiYa.ACCEPTED, rZwu3.a(), true)) {
                String strB = rZwu3.b();
                Intrinsics.checkNotNullExpressionValue(strB, "getStatusMessage(...)");
                showDownloadResponseDialog(strB, false);
                return;
            } else {
                String strAjI4U = this.emailId;
                if (strAjI4U == null) {
                    strAjI4U = Lx1jI.ajI4U(this);
                } else {
                    Intrinsics.checkNotNull(strAjI4U);
                }
                Intrinsics.checkNotNull(strAjI4U);
                openStatementSentSuccessfullyBottomSheetDialogFragment(strAjI4U, getSuccessMessage());
            }
        }
        if (dataModel instanceof SAp9Bi1B) {
            String strA = ((SAp9Bi1B) dataModel).a();
            Intrinsics.checkNotNullExpressionValue(strA, "getStatusMessage(...)");
            if (StringsKt.equals(strA, TOLL_ACCEPTED, true)) {
                strA = getResources().getString(KOcix7AQ.wallet_passbook_toll_statement_accepted_msg);
            }
            showDownloadResponseDialog(strA, false);
        }
        if (dataModel instanceof JxWbA) {
            JxWbA jxWbA = (JxWbA) dataModel;
            String status = jxWbA.f2574a;
            Intrinsics.checkNotNullExpressionValue(status, "status");
            String message = jxWbA.f2575b;
            Intrinsics.checkNotNullExpressionValue(message, "message");
            if (StringsKt.equals("200", status, true)) {
                AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
                int iAXYSYCVY = aZpXlk8.aXYSYCVY(getApplicationContext(), KEY_DOWNLOAD_COUNT, 0, true);
                aZpXlk8.rjljd6i(getApplicationContext(), KEY_STATEMENT_DOWNLOAD_TIMESTAMP, System.currentTimeMillis(), true);
                aZpXlk8.oZ7qYn(getApplicationContext(), KEY_DOWNLOAD_COUNT, iAXYSYCVY + 1, true);
                z10 = true;
            }
            showDownloadResponseDialog(message, z10);
        }
    }

    public final void onProceedClicked() {
        Integer numValueOf;
        Editable text;
        Editable text2;
        Editable text3;
        Editable text4;
        Editable text5;
        Editable text6;
        Editable text7;
        Editable text8;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        Triple tripleQ621agW;
        EditText editText;
        Editable text9;
        CharSequence text10 = null;
        if (isComeFromWallet() && (editText = this.mEnterEmailIdEdt) != null && editText.getVisibility() == 0) {
            EditText editText2 = this.mEnterEmailIdEdt;
            if (editText2 != null) {
                text9 = editText2.getText();
            } else {
                text9 = null;
            }
            if (!NUIvmoc.zDWsfFRp(text9)) {
                String string = getString(KOcix7AQ.wallet_passbook_msg_enter_valid_email_id);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showDownloadResponseDialog(string, false);
                return;
            }
        }
        RadioGroup radioGroup = this.radioGroup;
        if (radioGroup != null) {
            numValueOf = Integer.valueOf(radioGroup.getCheckedRadioButtonId());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (iIntValue != 0) {
            Calendar calendar = Calendar.getInstance();
            this.to = simpleDateFormat.format(calendar.getTime());
            if (iIntValue == IN53Wicu.rd_duration_1month) {
                calendar.add(2, -1);
                this.from = simpleDateFormat.format(calendar.getTime());
                sendStatementDurationEvent(30);
                sendCustomPulseEvents("Last 1 month", null, null);
                downloadStatement(true);
                return;
            }
            if (iIntValue == IN53Wicu.rd_duration_3_month) {
                calendar.add(2, -3);
                this.from = simpleDateFormat.format(calendar.getTime());
                sendStatementDurationEvent(90);
                sendCustomPulseEvents("Last 3 months", null, null);
                downloadStatement(true);
                return;
            }
            if (iIntValue == IN53Wicu.rd_duration_6_month) {
                calendar.add(2, -6);
                this.from = simpleDateFormat.format(calendar.getTime());
                sendStatementDurationEvent(180);
                sendCustomPulseEvents(lqJkkIVotwJU.ppsissGPH, null, null);
                downloadStatement(true);
                return;
            }
            if (iIntValue == IN53Wicu.rd_duration_1_year) {
                calendar.add(2, -12);
                this.from = simpleDateFormat.format(calendar.getTime());
                sendStatementDurationEvent(365);
                sendCustomPulseEvents("Last 1 Year", null, null);
                downloadStatement(true);
                return;
            }
            if (iIntValue == IN53Wicu.rd_duration_current_fy) {
                q8 q8Var = this.viewModel;
                if (q8Var != null) {
                    tripleQ621agW = q8Var.q621agW(0);
                } else {
                    tripleQ621agW = null;
                }
                Intrinsics.checkNotNull(tripleQ621agW);
                String str = (String) tripleQ621agW.component1();
                String str2 = (String) tripleQ621agW.component2();
                this.from = str;
                this.to = str2;
                try {
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    sendStatementDurationEvent(Lx1jI.oyaOvpOs(simpleDateFormat2.parse(this.from), simpleDateFormat2.parse(this.to)));
                } catch (ParseException unused) {
                }
                sendCustomPulseEvents("Current Financial Year", null, null);
                downloadStatement(true);
                return;
            }
            if (iIntValue == IN53Wicu.rd_duration_last_fy) {
                sendCustomPulseEvents("Last Financial Year", null, null);
                EditText editText3 = this.mEnterEmailIdEdt;
                if (editText3 != null) {
                    text8 = editText3.getText();
                } else {
                    text8 = null;
                }
                String strValueOf = String.valueOf(text8);
                int length = strValueOf.length() - 1;
                int i12 = 0;
                boolean z12 = false;
                while (i12 <= length) {
                    if (!z12) {
                        i11 = i12;
                    } else {
                        i11 = length;
                    }
                    if (Intrinsics.compare((int) strValueOf.charAt(i11), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z12) {
                        if (!z11) {
                            z12 = true;
                        } else {
                            i12++;
                        }
                    } else if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                }
                String string2 = strValueOf.subSequence(i12, length + 1).toString();
                if (string2.length() == 0) {
                    TextView textView = this.emailIdTv;
                    if (textView != null) {
                        text10 = textView.getText();
                    }
                    String strValueOf2 = String.valueOf(text10);
                    int length2 = strValueOf2.length() - 1;
                    int i13 = 0;
                    boolean z13 = false;
                    while (i13 <= length2) {
                        if (!z13) {
                            i10 = i13;
                        } else {
                            i10 = length2;
                        }
                        if (Intrinsics.compare((int) strValueOf2.charAt(i10), 32) <= 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z13) {
                            if (!z10) {
                                z13 = true;
                            } else {
                                i13++;
                            }
                        } else if (!z10) {
                            break;
                        } else {
                            length2--;
                        }
                    }
                    string2 = strValueOf2.subSequence(i13, length2 + 1).toString();
                }
                showProgressDialog();
                q8 q8Var2 = this.viewModel;
                if (q8Var2 != null) {
                    q8Var2.mdZSo(1, string2);
                    return;
                }
                return;
            }
            if (iIntValue == IN53Wicu.rd_duration_custom) {
                if (isComeFromWallet()) {
                    EditText editText4 = this.mDateFromEdt;
                    if (editText4 == null || (text7 = editText4.getText()) == null || text7.length() != 0) {
                        EditText editText5 = this.mDateToEdt;
                        if (editText5 == null || (text6 = editText5.getText()) == null || text6.length() != 0) {
                            EditText editText6 = this.mDateFromEdt;
                            if (editText6 != null) {
                                text = editText6.getText();
                            } else {
                                text = null;
                            }
                            this.from = getFormattedDate(String.valueOf(text));
                            EditText editText7 = this.mDateToEdt;
                            if (editText7 != null) {
                                text2 = editText7.getText();
                            } else {
                                text2 = null;
                            }
                            this.to = getFormattedDate(String.valueOf(text2));
                            try {
                                SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("dd/MM/yyyy");
                                EditText editText8 = this.mDateFromEdt;
                                if (editText8 != null) {
                                    text4 = editText8.getText();
                                } else {
                                    text4 = null;
                                }
                                Date date = simpleDateFormat3.parse(String.valueOf(text4));
                                EditText editText9 = this.mDateToEdt;
                                if (editText9 != null) {
                                    text5 = editText9.getText();
                                } else {
                                    text5 = null;
                                }
                                sendStatementDurationEvent(Lx1jI.oyaOvpOs(date, simpleDateFormat3.parse(String.valueOf(text5))));
                            } catch (ParseException unused2) {
                            }
                            EditText editText10 = this.mDateFromEdt;
                            if (editText10 != null) {
                                text3 = editText10.getText();
                            } else {
                                text3 = null;
                            }
                            String strValueOf3 = String.valueOf(text3);
                            EditText editText11 = this.mDateToEdt;
                            if (editText11 != null) {
                                text10 = editText11.getText();
                            }
                            sendCustomPulseEvents("Select a duration", strValueOf3, String.valueOf(text10));
                            if (this.from != null && this.to != null) {
                                downloadStatement(true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Intent intent = new Intent(this, (Class<?>) SelectDurationActivity.class);
                if (StringsKt.equals(this.calleeFragment, PASSBOOK_WALLET_FRAGMENT, true)) {
                    intent.putExtra("removeDurationLimit", true);
                }
                startActivityForResult(intent, REQ_CODE);
            }
        }
    }
}
