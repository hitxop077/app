package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity;
import com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utils.KYCInfoListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\t2\u000e\u0010\u001b\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\u0006J\u0017\u0010/\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u000bJ\u000f\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010\u0006J\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J%\u00107\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u0001052\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u0010\u0006J\u0019\u0010;\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010D\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010?R\u0016\u0010F\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010?R\u0016\u0010I\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010?R\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010HR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006o"}, d2 = {"Lcom/paytmbank/walletnew/XMwSY;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/SFbvWn$MY3jR;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onClick", "Lcom/paytmbank/walletnew/passbook/beans/CJRP2BStatus;", "response", "h50zL1N", "(Lcom/paytmbank/walletnew/passbook/beans/CJRP2BStatus;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "networkError", "zlPyDfl", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "catQJwg", "zECWbFJ", "ekiPo", "oBgel", "mEx3H", "wPmIc", "dxmdhl6", "oXxpXY", "k1LND7E1", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "lF33E", "Lcom/paytmbank/walletnew/FGEj4;", "status", "tGEOvI2", "(Lcom/paytmbank/walletnew/FGEj4;)V", "", "stateColor", "kizXFy", "(Ljava/lang/String;Ljava/lang/Integer;)V", "fNlKEW8", "kycstate", "eKMa02P", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/widget/RelativeLayout;", "njNibPNp", "Landroid/widget/RelativeLayout;", "rlDownloadStatement", "vo5p9AUA", "rlSendMoneyLayout", "gmzPK", "rlAddMoneyLayout", "zYD7SXW6", "rlViewSpendAnalytics", "xINpNt2d", "Landroid/view/View;", "mSpendAnalyticsDividerView", "Landroid/content/Context;", "fdmP9GD", "Landroid/content/Context;", "mContext", "Landroid/widget/TextView;", "vskcqLTQ", "Landroid/widget/TextView;", "tvWalletDownloadStatement", "pz7TsV", "Ljava/lang/String;", p497q7.SFMiYa.KEY_KYC_STATE, "Lcom/paytmbank/walletnew/SFbvWn;", "dNE3s", "Lcom/paytmbank/walletnew/SFbvWn;", "presenter", "i2VlO", "Lcom/paytmbank/walletnew/passbook/beans/CJRP2BStatus;", "mP2BStatus", "", "zigsCJW", "Z", "sendMoneyToBankClicked", "ca3iT", "rlAutomaticAddMoney", "bBHqyf", "viewAutoAddMoneyDivider", "Landroid/widget/ImageView;", "xnFvJEz", "Landroid/widget/ImageView;", "ivAamNew", "Landroidx/appcompat/widget/AppCompatTextView;", "cOkM2", "Landroidx/appcompat/widget/AppCompatTextView;", "tvSubscriptionStatus", "sRtu3PUY", "Ljava/lang/Integer;", "isKycExpired", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XMwSY extends W8ZYB implements View.OnClickListener, SFbvWn.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public View viewAutoAddMoneyDivider;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AppCompatTextView tvSubscriptionStatus;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public RelativeLayout rlAutomaticAddMoney;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public SFbvWn presenter;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RelativeLayout rlAddMoneyLayout;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public CJRP2BStatus mP2BStatus;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RelativeLayout rlDownloadStatement;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String kycState;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Integer isKycExpired;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RelativeLayout rlSendMoneyLayout;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView tvWalletDownloadStatement;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public View mSpendAnalyticsDividerView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ImageView ivAamNew;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RelativeLayout rlViewSpendAnalytics;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean sendMoneyToBankClicked;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[FGEj4.values().length];
            try {
                iArr[FGEj4.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FGEj4.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements KYCInfoListener {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.utils.KYCInfoListener
        public void getIsKycExpired(Integer num) {
            XMwSY.this.isKycExpired = num;
        }
    }

    private final void initViews(View view) {
        this.mContext = view.getContext();
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context context = this.mContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        implListener.getIsKycExpired(context, new RFQ3AA8());
        Context context3 = this.mContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context3 = null;
        }
        this.presenter = new SFbvWn(context3);
        this.rlDownloadStatement = (RelativeLayout) view.findViewById(IN53Wicu.rl_download_statement);
        this.rlSendMoneyLayout = (RelativeLayout) view.findViewById(IN53Wicu.rl_send_money_layout);
        this.rlAddMoneyLayout = (RelativeLayout) view.findViewById(IN53Wicu.rl_add_money_layout);
        this.rlViewSpendAnalytics = (RelativeLayout) view.findViewById(IN53Wicu.rl_view_spend_analytics);
        this.mSpendAnalyticsDividerView = view.findViewById(IN53Wicu.view_SA_divider);
        this.tvWalletDownloadStatement = (TextView) view.findViewById(IN53Wicu.tv_download_statement);
        this.tvSubscriptionStatus = (AppCompatTextView) view.findViewById(IN53Wicu.tvSubscriptionStatus);
        this.ivAamNew = (ImageView) view.findViewById(IN53Wicu.ivAamNew);
        this.rlAutomaticAddMoney = (RelativeLayout) view.findViewById(IN53Wicu.rlAutomaticAddMoney);
        this.viewAutoAddMoneyDivider = view.findViewById(IN53Wicu.viewAutoAddMoneyDivider);
        RelativeLayout relativeLayout = this.rlAutomaticAddMoney;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlAutomaticAddMoney");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(0);
        RelativeLayout relativeLayout2 = this.rlAddMoneyLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
            relativeLayout2 = null;
        }
        relativeLayout2.setVisibility(0);
        View view2 = this.mSpendAnalyticsDividerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpendAnalyticsDividerView");
            view2 = null;
        }
        view2.setVisibility(4);
        View view3 = this.viewAutoAddMoneyDivider;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewAutoAddMoneyDivider");
            view3 = null;
        }
        view3.setVisibility(4);
        RelativeLayout relativeLayout3 = this.rlDownloadStatement;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlDownloadStatement");
            relativeLayout3 = null;
        }
        relativeLayout3.setOnClickListener(this);
        RelativeLayout relativeLayout4 = this.rlSendMoneyLayout;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlSendMoneyLayout");
            relativeLayout4 = null;
        }
        relativeLayout4.setOnClickListener(this);
        RelativeLayout relativeLayout5 = this.rlAddMoneyLayout;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
            relativeLayout5 = null;
        }
        relativeLayout5.setOnClickListener(this);
        RelativeLayout relativeLayout6 = this.rlAutomaticAddMoney;
        if (relativeLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlAutomaticAddMoney");
            relativeLayout6 = null;
        }
        relativeLayout6.setOnClickListener(this);
        RelativeLayout relativeLayout7 = this.rlViewSpendAnalytics;
        if (relativeLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlViewSpendAnalytics");
            relativeLayout7 = null;
        }
        relativeLayout7.setOnClickListener(this);
        XrElQq xrElQq = XrElQq.rtsRj;
        Context context4 = this.mContext;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context2 = context4;
        }
        this.kycState = eKMa02P(xrElQq.cD2sVQK(context2));
        fNlKEW8();
        k1LND7E1();
        a(view);
    }

    public static /* synthetic */ void ncaY0ovd(XMwSY xMwSY, String str, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        xMwSY.kizXFy(str, num);
    }

    public static final void zQo6G(XMwSY xMwSY, PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel instanceof UserCheckSubscriptionStatus) {
            UserCheckSubscriptionStatus userCheckSubscriptionStatus = (UserCheckSubscriptionStatus) pBNetworkDataModel;
            String statusCode = userCheckSubscriptionStatus.getStatusCode();
            SubscriptionResponse response = userCheckSubscriptionStatus.getResponse();
            if (statusCode != null && StringsKt.equals(statusCode, "USD_1027", true)) {
                xMwSY.tGEOvI2(FGEj4.NEW);
                return;
            }
            if (response != null) {
                String statusOfSubscription = response.getStatusOfSubscription();
                if (TextUtils.isEmpty(statusOfSubscription)) {
                    return;
                }
                if (StringsKt.equals$default(statusOfSubscription, "ACTIVE", false, 2, null)) {
                    xMwSY.tGEOvI2(FGEj4.ACTIVE);
                    return;
                }
                if (StringsKt.equals$default(statusOfSubscription, "INACTIVE", false, 2, null)) {
                    xMwSY.tGEOvI2(FGEj4.INACTIVE);
                    return;
                }
                if (StringsKt.equals$default(statusOfSubscription, "DISABLED_BY_USER", false, 2, null) || StringsKt.equals$default(statusOfSubscription, "FAILED", false, 2, null)) {
                    xMwSY.tGEOvI2(FGEj4.SET_UP);
                    return;
                }
                if (StringsKt.equals$default(statusOfSubscription, "IN_PROGRESS", false, 2, null) || StringsKt.equals$default(statusOfSubscription, "PENDING", false, 2, null)) {
                    xMwSY.tGEOvI2(FGEj4.PENDING);
                } else if (StringsKt.equals$default(statusOfSubscription, "PAUSED_BY_USER", false, 2, null)) {
                    xMwSY.tGEOvI2(FGEj4.PAUSED);
                }
            }
        }
    }

    public final void a(View view) {
        try {
            if (PassbookHelper.getImplListener().isWalletAutoAddMoneyCTAEnabled()) {
                IPassbookListener implListener = PassbookHelper.getImplListener();
                Mjg9EEu mjg9EEu = Mjg9EEu.eszJ2B0a;
                if (implListener.getBooleanFromGTM(mjg9EEu.eszJ2B0a(), true)) {
                    if (PassbookHelper.getImplListener().getBooleanFromGTM(mjg9EEu.eLbhX59K(), true)) {
                        lF33E();
                        return;
                    }
                    return;
                }
            }
            RelativeLayout relativeLayout = this.rlAutomaticAddMoney;
            View view2 = null;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlAutomaticAddMoney");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(8);
            View view3 = this.viewAutoAddMoneyDivider;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewAutoAddMoneyDivider");
            } else {
                view2 = view3;
            }
            view2.setVisibility(8);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void catQJwg() {
        PassbookHelper.getImplListener().fireDeeplink(NaInibRC.rjljd6i().eLbhX59K(), getActivity());
        F2eIDhA8.zDWsfFRp(getContext(), "Passbook", "AAM_clicked_L2", null, null, null, "Wallet Passbook", "WALLET");
    }

    public final void dxmdhl6() {
        Intent intent;
        Intent intent2;
        Context context = this.mContext;
        Serializable serializableExtra = null;
        Context context2 = null;
        serializableExtra = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        if (!p497q7.Lx1jI.eGN7m5(context)) {
            Context context3 = this.mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context3;
            }
            Toast.makeText(context2, getResources().getString(KOcix7AQ.wallet_passbook_err_nonetwork_msg), 1).show();
            return;
        }
        try {
            FragmentActivity activity = getActivity();
            if (((activity == null || (intent2 = activity.getIntent()) == null) ? null : intent2.getSerializableExtra("extra_home_data")) != null) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (intent = activity2.getIntent()) != null) {
                    serializableExtra = intent.getSerializableExtra("extra_home_data");
                }
                CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) F2eIDhA8.eszJ2B0a(serializableExtra, CJRHomePageItem.class);
                if (cJRHomePageItem != null) {
                    if (Intrinsics.areEqual("wallet_to_ppb", cJRHomePageItem.getPushFeatureType())) {
                        oXxpXY();
                        return;
                    } else if (Intrinsics.areEqual("cash_ledger", cJRHomePageItem.getPushFeatureType())) {
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
        oXxpXY();
    }

    public final String eKMa02P(String kycstate) {
        for (CJRConstants.MY3jR mY3jR : CJRConstants.MY3jR.values()) {
            if (kycstate != null) {
                throw null;
            }
        }
        return "";
    }

    public final void ekiPo() {
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context context = this.mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        implListener.sendCustomGTMEvents(context, "passbook", "add_money_to_wallet", null, "", "/passbook/wallet", "WALLET");
        CxQyMX.eszJ2B0a().eLbhX59K(getActivity());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0139  */
    /* JADX WARN: Code duplicated, block: B:93:0x013d  */
    public final void fNlKEW8() {
        String[] strArr;
        RelativeLayout relativeLayout;
        View view;
        List<String> listSplit;
        List listEmptyList;
        IPassbookListener implListener = PassbookHelper.getImplListener();
        View view2 = null;
        if (implListener != null && !implListener.isWalletAddMoneyCTAEnabled()) {
            RelativeLayout relativeLayout2 = this.rlAddMoneyLayout;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(8);
            View view3 = this.mSpendAnalyticsDividerView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSpendAnalyticsDividerView");
            } else {
                view2 = view3;
            }
            view2.setVisibility(8);
            return;
        }
        IPassbookListener implListener2 = PassbookHelper.getImplListener();
        Context context = this.mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        String addMoneyPassbookHide = implListener2.getAddMoneyPassbookHide(context);
        if (p497q7.IJQvNt.aXYSYCVY(addMoneyPassbookHide)) {
            return;
        }
        if (addMoneyPassbookHide == null || (listSplit = new Regex(",").split(addMoneyPassbookHide, 0)) == null) {
            strArr = null;
        } else {
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
            }
            if (listEmptyList != null) {
                strArr = (String[]) listEmptyList.toArray(new String[0]);
            } else {
                strArr = null;
            }
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str : strArr) {
            if (!Intrinsics.areEqual("no_kyc", str)) {
                if (Intrinsics.areEqual("min_kyc", str)) {
                    IPassbookListener implListener3 = PassbookHelper.getImplListener();
                    Context context2 = this.mContext;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context2 = null;
                    }
                    if (implListener3.getKYCUserStatus(context2) != 0) {
                        return;
                    }
                    IPassbookListener implListener4 = PassbookHelper.getImplListener();
                    Context context3 = this.mContext;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context3 = null;
                    }
                    if (!implListener4.getIsMinKyc(context3)) {
                        return;
                    }
                } else if (Intrinsics.areEqual("no_kyc_expired", str)) {
                    Integer num = this.isKycExpired;
                    if (num == null || num.intValue() != 1) {
                    }
                } else {
                    if (Intrinsics.areEqual("full_kyc", str)) {
                        IPassbookListener implListener5 = PassbookHelper.getImplListener();
                        Context context4 = this.mContext;
                        if (context4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context4 = null;
                        }
                        if (implListener5.getKYCUserStatus(context4) == 1) {
                        }
                    } else {
                        continue;
                    }
                }
                if (this.rlAddMoneyLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
                }
                relativeLayout = this.rlAddMoneyLayout;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
                    relativeLayout = null;
                }
                relativeLayout.setVisibility(8);
                view = this.mSpendAnalyticsDividerView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpendAnalyticsDividerView");
                } else {
                    view2 = view;
                }
                view2.setVisibility(8);
                return;
            }
            IPassbookListener implListener6 = PassbookHelper.getImplListener();
            Context context5 = this.mContext;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context5 = null;
            }
            if (implListener6.getKYCUserStatus(context5) == 0) {
                IPassbookListener implListener7 = PassbookHelper.getImplListener();
                Context context6 = this.mContext;
                if (context6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context6 = null;
                }
                if (!implListener7.getIsMinKyc(context6)) {
                    if (this.rlAddMoneyLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
                    }
                    relativeLayout = this.rlAddMoneyLayout;
                    if (relativeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
                        relativeLayout = null;
                    }
                    relativeLayout.setVisibility(8);
                    view = this.mSpendAnalyticsDividerView;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSpendAnalyticsDividerView");
                    } else {
                        view2 = view;
                    }
                    view2.setVisibility(8);
                    return;
                }
            } else {
                continue;
            }
        }
    }

    @Override // com.paytmbank.walletnew.SFbvWn.MY3jR
    public void h50zL1N(CJRP2BStatus response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                this.mP2BStatus = response;
                wPmIc();
            }
        }
    }

    public final void k1LND7E1() {
        RelativeLayout relativeLayout = null;
        if (PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.PASS_GTM_KEY_SPEND_ANALYTICS_ENABLED_NEW, true)) {
            RelativeLayout relativeLayout2 = this.rlViewSpendAnalytics;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlViewSpendAnalytics");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(0);
            return;
        }
        View view = this.mSpendAnalyticsDividerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpendAnalyticsDividerView");
            view = null;
        }
        view.setVisibility(8);
        RelativeLayout relativeLayout3 = this.rlViewSpendAnalytics;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlViewSpendAnalytics");
        } else {
            relativeLayout = relativeLayout3;
        }
        relativeLayout.setVisibility(8);
    }

    public final void kizXFy(String status, Integer stateColor) {
        AppCompatTextView appCompatTextView = this.tvSubscriptionStatus;
        AppCompatTextView appCompatTextView2 = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubscriptionStatus");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(0);
        AppCompatTextView appCompatTextView3 = this.tvSubscriptionStatus;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubscriptionStatus");
            appCompatTextView3 = null;
        }
        if (status == null) {
            status = "Failed";
        }
        appCompatTextView3.setText(status);
        Context context = getContext();
        if (context != null) {
            AppCompatTextView appCompatTextView4 = this.tvSubscriptionStatus;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSubscriptionStatus");
                appCompatTextView4 = null;
            }
            if (appCompatTextView4 != null) {
                appCompatTextView4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, stateColor != null ? stateColor.intValue() : GOEop.wallet_pass_color_ff9d00));
            }
            AppCompatTextView appCompatTextView5 = this.tvSubscriptionStatus;
            if (appCompatTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSubscriptionStatus");
            } else {
                appCompatTextView2 = appCompatTextView5;
            }
            if (appCompatTextView2 != null) {
                appCompatTextView2.setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, stateColor != null ? stateColor.intValue() : GOEop.wallet_pass_color_ff9d00)));
            }
        }
    }

    public final void lF33E() {
        AQlgAz.eszJ2B0a.eLbhX59K(getContext(), new HQRREN() { // from class: com.paytmbank.walletnew.BA3G2h
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                XMwSY.zQo6G(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        }, new AAnYcst());
    }

    public final void mEx3H() {
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context context = this.mContext;
        TextView textView = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        implListener.sendCustomGTMEvents(context, "passbook", "wallet_download_statement", null, "", "/passbook/wallet", "WALLET");
        SFbvWn sFbvWn = this.presenter;
        if (sFbvWn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            sFbvWn = null;
        }
        sFbvWn.ivfTYNl();
        SFbvWn sFbvWn2 = this.presenter;
        if (sFbvWn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            sFbvWn2 = null;
        }
        sFbvWn2.eszJ2B0a();
        if (NaInibRC.rjljd6i().mK94T()) {
            PassbookHelper.getImplListener().fireDeeplink(NaInibRC.rjljd6i().eImdmIyv(), getActivity());
            return;
        }
        Context context2 = this.mContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context2 = null;
        }
        Intent intent = new Intent(context2, (Class<?>) StatementDownloadActivity.class);
        TextView textView2 = this.tvWalletDownloadStatement;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWalletDownloadStatement");
        } else {
            textView = textView2;
        }
        intent.putExtra("header_title", textView.getText().toString());
        intent.putExtra("CallingFragment", StatementDownloadActivity.PASSBOOK_WALLET_FRAGMENT);
        startActivityForResult(intent, 131);
    }

    public final void oBgel() {
        Context context;
        Context context2;
        if (PassbookHelper.getImplListener().getBooleanFromGTM("passSendMoneyToBankDeeplinkEnabled", true)) {
            PassbookHelper.getImplListener().fireDeeplink(NaInibRC.rjljd6i().n84TFkA9(), getActivity());
            this.sendMoneyToBankClicked = true;
            return;
        }
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context context3 = this.mContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        } else {
            context = context3;
        }
        implListener.sendCustomGTMEvents(context, "passbook", "send_money_wallet_to_bank", null, "", "/passbook/wallet", "WALLET");
        Context context4 = this.mContext;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context4 = null;
        }
        if (!p497q7.Lx1jI.eGN7m5(context4)) {
            XrElQq.rtsRj.adXMZ(getActivity());
            return;
        }
        IPassbookListener implListener2 = PassbookHelper.getImplListener();
        Context context5 = this.mContext;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context5 = null;
        }
        String p2BBlockedStateStatus = implListener2.getP2BBlockedStateStatus(context5);
        List listSplit$default = (TextUtils.isEmpty(p2BBlockedStateStatus) || p2BBlockedStateStatus == null) ? null : StringsKt.split$default((CharSequence) p2BBlockedStateStatus, new String[]{","}, false, 0, 6, (Object) null);
        if (listSplit$default != null && CollectionsKt.contains(listSplit$default, this.kycState)) {
            PassbookHelper.getImplListener().fireDeeplink(PassbookHelper.getImplListener().getStringFromGTM("pbUpgradeWalletDeeplink", "paytmmp://upgrade_wallet"), getActivity());
            return;
        }
        SFbvWn sFbvWn = this.presenter;
        if (sFbvWn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            sFbvWn = null;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        sFbvWn.eLbhX59K((AppCompatActivity) activity, this);
        Context context6 = this.mContext;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context2 = null;
        } else {
            context2 = context6;
        }
        F2eIDhA8.ivfTYNl(context2, "passbook_wallet", "passbook_wallet_send_money_clicked", null, null, "/passbook/wallet/");
    }

    public final void oXxpXY() {
        Intent intent;
        IPassbookListener implListener = PassbookHelper.getImplListener();
        FragmentActivity activity = getActivity();
        CJRP2BStatus cJRP2BStatus = this.mP2BStatus;
        if (cJRP2BStatus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mP2BStatus");
            cJRP2BStatus = null;
        }
        Intent intentOpenAJRTransferToBankActivityClass = implListener.openAJRTransferToBankActivityClass(activity, cJRP2BStatus);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            int intExtra = intent.getIntExtra(CJRConstants.EXTRA_MODULE_OPEN_SOURCE, 0);
            if (intentOpenAJRTransferToBankActivityClass != null) {
                intentOpenAJRTransferToBankActivityClass.putExtra(CJRConstants.EXTRA_MODULE_OPEN_SOURCE, intExtra);
            }
        }
        FragmentActivity activity3 = getActivity();
        if ((activity3 == null || !activity3.isFinishing()) && intentOpenAJRTransferToBankActivityClass != null) {
            startActivityForResult(intentOpenAJRTransferToBankActivityClass, 127);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentActivity activity;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 131 && data != null && data.getBooleanExtra("finish_activity", false) && (activity = getActivity()) != null) {
            activity.finish();
        }
        if (requestCode == 3 && resultCode == -1) {
            lF33E();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent;
        if (view != null) {
            RelativeLayout relativeLayout = this.rlDownloadStatement;
            Object obj = null;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlDownloadStatement");
                relativeLayout = null;
            }
            if (Intrinsics.areEqual(view, relativeLayout)) {
                mEx3H();
                F2eIDhA8.zDWsfFRp(getContext(), "uth_passbook", "paytm_wallet_item_clicked", "request_statement", null, null, "/uth_passbook/paytm_wallet", "WALLET");
                return;
            }
            RelativeLayout relativeLayout2 = this.rlSendMoneyLayout;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlSendMoneyLayout");
                relativeLayout2 = null;
            }
            if (Intrinsics.areEqual(view, relativeLayout2)) {
                oBgel();
                FragmentActivity activity = getActivity();
                if (activity != null && (intent = activity.getIntent()) != null) {
                    int intExtra = intent.getIntExtra(CJRConstants.EXTRA_MODULE_OPEN_SOURCE, 0);
                    if (intExtra == 0) {
                        obj = "Homepage";
                    } else if (intExtra == 1) {
                        obj = "Bank";
                    }
                }
                F2eIDhA8.zDWsfFRp(getContext(), "uth_passbook", "paytm_wallet_item_clicked", "send_money_from_wallet_to_bank", obj, null, "/uth_passbook/paytm_wallet", "WALLET");
                return;
            }
            RelativeLayout relativeLayout3 = this.rlAddMoneyLayout;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlAddMoneyLayout");
                relativeLayout3 = null;
            }
            if (Intrinsics.areEqual(view, relativeLayout3)) {
                ekiPo();
                F2eIDhA8.zDWsfFRp(getContext(), "uth_passbook", "paytm_wallet_item_clicked", "add_money_to_wallet", null, null, "/uth_passbook/paytm_wallet", "WALLET");
                return;
            }
            RelativeLayout relativeLayout4 = this.rlViewSpendAnalytics;
            if (relativeLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlViewSpendAnalytics");
                relativeLayout4 = null;
            }
            if (Intrinsics.areEqual(view, relativeLayout4)) {
                zECWbFJ();
                F2eIDhA8.zDWsfFRp(getContext(), "uth_passbook", "paytm_wallet_item_clicked", "view_spend_analytics", null, null, "/uth_passbook/paytm_wallet", "WALLET");
                return;
            }
            RelativeLayout relativeLayout5 = this.rlAutomaticAddMoney;
            if (relativeLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlAutomaticAddMoney");
            } else {
                obj = relativeLayout5;
            }
            if (Intrinsics.areEqual(view, obj)) {
                catQJwg();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.wallet_pass_sub_wallet_header, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        super.onResume();
        if (this.sendMoneyToBankClicked && PassbookHelper.getImplListener().getBooleanFromGTM("passSendMoneyToBankDeeplinkEnabled", true)) {
            this.sendMoneyToBankClicked = false;
            if (getActivity() instanceof PassbookL2Activity) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity");
                ((PassbookL2Activity) activity).getMDataModel().sMxPLer();
                FragmentActivity activity2 = getActivity();
                Fragment fragmentYRhi0ouT = null;
                Fragment fragmentYRhi0ouT2 = (activity2 == null || (supportFragmentManager2 = activity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager2.yRhi0ouT(IN53Wicu.l2Fragment);
                Intrinsics.checkNotNull(fragmentYRhi0ouT2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
                ((PassbookL2Fragment) fragmentYRhi0ouT2).fetchBalance();
                FragmentActivity activity3 = getActivity();
                if (activity3 != null && (supportFragmentManager = activity3.getSupportFragmentManager()) != null) {
                    fragmentYRhi0ouT = supportFragmentManager.yRhi0ouT(IN53Wicu.l2Fragment);
                }
                Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
                ((PassbookL2Fragment) fragmentYRhi0ouT).fetchTransactions();
            }
        }
    }

    public final void tGEOvI2(FGEj4 status) {
        int i10 = MY3jR.eszJ2B0a[status.ordinal()];
        ImageView imageView = null;
        if (i10 == 1) {
            ImageView imageView2 = this.ivAamNew;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAamNew");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(0);
            return;
        }
        if (i10 != 2) {
            Context context = getContext();
            ncaY0ovd(this, context != null ? context.getString(status.b()) : null, null, 2, null);
        } else {
            Context context2 = getContext();
            kizXFy(context2 != null ? context2.getString(status.b()) : null, Integer.valueOf(GOEop.wallet_pass_color_11bf80));
        }
    }

    public final void wPmIc() {
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            if (this.mP2BStatus == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mP2BStatus");
            }
            CJRP2BStatus cJRP2BStatus = this.mP2BStatus;
            SFbvWn sFbvWn = null;
            if (cJRP2BStatus == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mP2BStatus");
                cJRP2BStatus = null;
            }
            if (cJRP2BStatus.getResponse() != null) {
                CJRP2BStatus cJRP2BStatus2 = this.mP2BStatus;
                if (cJRP2BStatus2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mP2BStatus");
                    cJRP2BStatus2 = null;
                }
                if (cJRP2BStatus2.getResponse().a()) {
                    dxmdhl6();
                    return;
                }
            }
            IPassbookListener implListener = PassbookHelper.getImplListener();
            Context context = this.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            String cSTHelpineCallingNumber = implListener.getCSTHelpineCallingNumber(context);
            if (TextUtils.isEmpty(cSTHelpineCallingNumber)) {
                cSTHelpineCallingNumber = "0120 3888 388";
            }
            String str = cSTHelpineCallingNumber;
            String string = getString(KOcix7AQ.wallet_passbook_help_text_send_to_bnk_err, str != null ? StringsKt.replace$default(str, " ", "", false, 4, (Object) null) : null, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SFbvWn sFbvWn2 = this.presenter;
            if (sFbvWn2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                sFbvWn = sFbvWn2;
            }
            Spanned spannedFromHtml = Html.fromHtml(string);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            sFbvWn.aXYSYCVY(spannedFromHtml, (AppCompatActivity) activity2);
        }
    }

    public final void zECWbFJ() {
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context context = this.mContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        implListener.sendCustomGTMEvents(context, "passbook", "wallet_view_spend_analytics", null, "", "/passbook/wallet", "WALLET");
        Context context3 = this.mContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context2 = context3;
        }
        startActivity(new Intent(context2, (Class<?>) SpendAnalyticsMainActivity.class));
    }

    @Override // com.paytmbank.walletnew.SFbvWn.MY3jR
    public void zlPyDfl(PBNetworkCustomError networkError) {
        LiQxZ8.eszJ2B0a.eLbhX59K(getActivity(), networkError, XMwSY.class.getName());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SKLHgO6 {
        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        }
    }
}
