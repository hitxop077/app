package com.paytmbank.walletnew.passbook.transactionDetail;

import Ac.HicDZW;
import Ac.RFQ3AA8;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.F2eIDhA8;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IXjeG;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0004J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0004J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0004J7\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001a2\u000e\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\u0004R\u0018\u0010.\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00109R\"\u0010@\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/paytmbank/walletnew/passbook/transactionDetail/PassbookTransactionDetailsActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/SKLHgO6;", "<init>", "()V", "", "orderId", "gmzPK", "(Ljava/lang/String;)Ljava/lang/String;", "", "h", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "showLoader", "hideLoader", "xINpNt2d", "i2VlO", "", "statusCode", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Ljava/lang/Runnable;", "taskRunnable", "nimiGA", "(Ljava/lang/Runnable;)V", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "transaction", "z4RQA", "(Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)Ljava/lang/String;", "vo5p9AUA", "(Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)V", "njNibPNp", "fdmP9GD", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "mTransactionInstance", "Ljava/lang/String;", "mTabName", "Landroidx/fragment/app/UvR31Td;", "Landroidx/fragment/app/UvR31Td;", "mTransaction", "Lcom/airbnb/lottie/LottieAnimationView;", "zYD7SXW6", "Lcom/airbnb/lottie/LottieAnimationView;", "mLoader", "Landroid/widget/RelativeLayout;", "Landroid/widget/RelativeLayout;", "mLoaderContainerLl", "I", "getMSubWalletType", "()I", "setMSubWalletType", "(I)V", "mSubWalletType", "vskcqLTQ", "Ljava/lang/Runnable;", "mShareScreenTask", "pz7TsV", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookTransactionDetailsActivity extends BaseActivity implements SKLHgO6 {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UvR31Td mTransaction;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PBCJRTransaction mTransactionInstance;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mTabName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Runnable mShareScreenTask;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public RelativeLayout mLoaderContainerLl;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public LottieAnimationView mLoader;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            PassbookTransactionDetailsActivity.this.h();
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean ivfTYNl(Context context, String str, String str2, View view) {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipData clipDataNewPlainText = ClipData.newPlainText("label", str);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
            Toast.makeText(context, str2, 0).show();
            return true;
        }

        public final String eLbhX59K(String str) {
            if (str == null) {
                return null;
            }
            return Lx1jI.fk0tr(str, StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null) ? "##,##,##,##,###.00" : "##,##,##,##,###.##");
        }

        public final void zDWsfFRp(final Context context, View view, final String str, final String str2) {
            if (context == null || view == null || str == null || str2 == null) {
                return;
            }
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: k9.AAnYcst
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return PassbookTransactionDetailsActivity.Companion.ivfTYNl(context, str, str2, view2);
                }
            });
        }

        public Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x0120, code lost:
        
            if (r2.equals("49") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x012a, code lost:
        
            if (r2.equals("36") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x0133, code lost:
        
            if (r2.equals("22") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x013c, code lost:
        
            if (r2.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL) == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x0145, code lost:
        
            if (r2.equals("11") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x014e, code lost:
        
            if (r2.equals("8") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x0157, code lost:
        
            if (r2.equals("7") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x0160, code lost:
        
            if (r2.equals("5") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x0168, code lost:
        
            return new com.paytmbank.walletnew.RK6Szfs();
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x016f, code lost:
        
            if (r2.equals("4") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:131:0x0178, code lost:
        
            if (r2.equals("2") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x0180, code lost:
        
            return new com.paytmbank.walletnew.QijDsxJ();
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:0x0187, code lost:
        
            if (r2.equals("1") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x0194, code lost:
        
            return new com.paytmbank.walletnew.YeV2nDL();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0061, code lost:
        
            if (r2.equals("57") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x006b, code lost:
        
            if (r2.equals("56") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0075, code lost:
        
            if (r2.equals("55") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x007f, code lost:
        
            if (r2.equals("47") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0089, code lost:
        
            if (r2.equals("46") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0093, code lost:
        
            if (r2.equals("45") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x009d, code lost:
        
            if (r2.equals("44") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00a7, code lost:
        
            if (r2.equals(com.paytmbank.walletnew.utilitycommon.AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID) == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00b1, code lost:
        
            if (r2.equals("15") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x00bb, code lost:
        
            if (r2.equals("14") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x00c6, code lost:
        
            if (r2.equals(tggxc6x.FzJ.qYkcJkCHDCbfS.xjbO) == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x00d0, code lost:
        
            if (r2.equals(p497q7.SFMiYa.EVENTS_VERTICAL_ID) == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x00da, code lost:
        
            if (r2.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID) == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x00e4, code lost:
        
            if (r2.equals("69") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x00ee, code lost:
        
            if (r2.equals("68") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x00f8, code lost:
        
            if (r2.equals("29") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0102, code lost:
        
            if (r2.equals("28") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x010c, code lost:
        
            if (r2.equals("53") == false) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x0116, code lost:
        
            if (r2.equals("50") == false) goto L137;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.fragment.app.Fragment aXYSYCVY(java.lang.String r2, boolean r3) {
            /*
                Method dump skipped, instruction units count: 440
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity.Companion.aXYSYCVY(java.lang.String, boolean):androidx.fragment.app.Fragment");
        }
    }

    private final String gmzPK(String orderId) {
        if (TextUtils.isEmpty(orderId)) {
            return "";
        }
        if (orderId != null) {
            try {
                Long.parseLong(orderId);
            } catch (Exception unused) {
                Intrinsics.checkNotNull(orderId);
                String strSubstring = orderId.substring(StringsKt.indexOf$default((CharSequence) orderId, RFQ3AA8.GTM_CONSTANTS_SEPERATER, 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        Intrinsics.checkNotNull(orderId);
        return orderId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        showLoader();
        Runnable runnable = this.mShareScreenTask;
        Intrinsics.checkNotNull(runnable);
        runnable.run();
    }

    public static final void ldrPnFf5(JmXmcSi jmXmcSi, PassbookTransactionDetailsActivity passbookTransactionDetailsActivity, PBCJRTransaction pBCJRTransaction, View view) {
        jmXmcSi.cancel();
        Intent intent = new Intent(passbookTransactionDetailsActivity, PassbookHelper.getImplListener().getAJROrderSummaryActivityClass());
        intent.putExtra("From", "Order_history");
        if (!TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMTxnDescription1() : null)) {
            intent.putExtra("order_id", passbookTransactionDetailsActivity.gmzPK(pBCJRTransaction != null ? pBCJRTransaction.getMTxnDescription1() : null));
        }
        passbookTransactionDetailsActivity.startActivity(intent);
    }

    public final void fdmP9GD() {
        String str;
        String str2;
        String str3;
        String str4;
        int i10 = this.mSubWalletType;
        if (i10 == -1) {
            return;
        }
        if (i10 == PassbookType.TOLL.getValue()) {
            str = "passbook_fastag_wallet";
            str2 = "fastag_wallet_passbook_need_help_clicked";
            str4 = "/passbook/fastag-wallet/txn-detail";
        } else if (this.mSubWalletType == PassbookType.FOOD_WALLET.getValue()) {
            str = "passbook_food_wallet";
            str2 = "food_wallet_passbook_need_help_clicked";
            str4 = "/passbook/food-wallet/txn-detail";
        } else {
            if (this.mSubWalletType != PassbookType.GIFT_CARDS.getValue()) {
                if (this.mSubWalletType == PassbookType.PAYTM_WALLET.getValue()) {
                    str = "passbook_wallet";
                    str2 = "wallet_passbook_need_help_clicked";
                    str4 = "/passbook/wallet/txn-detail";
                } else if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    F2eIDhA8.zDWsfFRp(this, "WALLET", "gv_added_needhelp_clicked", null, null, null, "/passbook/gift-voucher/recent", "WALLET");
                    return;
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                F2eIDhA8.ivfTYNl(this, str, str2, null, null, str3);
            }
            str = "passbook_gift_wallet";
            str2 = "gift_wallet_passbook_need_help_clicked";
            str4 = "/passbook/gift-wallet/txn-detail";
        }
        str3 = str4;
        F2eIDhA8.ivfTYNl(this, str, str2, null, null, str3);
    }

    public final void hideLoader() {
        if (isFinishing()) {
            return;
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.mLoader);
        RelativeLayout relativeLayout = this.mLoaderContainerLl;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    public final void nimiGA(Runnable taskRunnable) {
        this.mShareScreenTask = taskRunnable;
        i2VlO();
        if (PassbookAppUtils.isVersionQAndAbove()) {
            h();
        } else {
            VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "Passbook", getLocalClassName(), "", new AAnYcst());
        }
    }

    public final void njNibPNp(final PBCJRTransaction transaction) {
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(getString(KOcix7AQ.wallet_passbook_needhelp_dialog_title));
        jmXmcSi.zDWsfFRp(getString(KOcix7AQ.wallet_passbook_contact_us_order_history));
        jmXmcSi.eLbhX59K(-3, getResources().getString(KOcix7AQ.wallet_passbook_go_to_order_history), new View.OnClickListener() { // from class: k9.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PassbookTransactionDetailsActivity.ldrPnFf5(jmXmcSi, this, transaction, view);
            }
        });
        jmXmcSi.setCancelable(true);
        jmXmcSi.show();
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_transaction_detail);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        this.mLoaderContainerLl = (RelativeLayout) findViewById(IN53Wicu.loader_ll);
        this.mLoader = (LottieAnimationView) findViewById(IN53Wicu.wallet_loader);
        this.mTransactionInstance = (PBCJRTransaction) getIntent().getSerializableExtra("passbook_detail_data");
        this.mTabName = getIntent().getStringExtra("EXTENDED_TXN_INFO");
        this.mSubWalletType = getIntent().getIntExtra("sub_wallet_type", -1);
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (pBCJRTransaction != null) {
            vo5p9AUA(pBCJRTransaction);
        } else {
            finish();
        }
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int statusCode, PBNetworkDataModel model, PBNetworkCustomError error) {
        LiQxZ8.eszJ2B0a.eLbhX59K(this, error, PassbookTransactionDetailsActivity.class.getSimpleName());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Serializable serializableExtra = intent.getSerializableExtra("passbook_detail_data");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.PBCJRTransaction");
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) serializableExtra;
        this.mTransactionInstance = pBCJRTransaction;
        vo5p9AUA(pBCJRTransaction);
    }

    public final void showLoader() {
        if (isFinishing()) {
            return;
        }
        IXjeG.eszJ2B0a.eLbhX59K(this.mLoader);
        RelativeLayout relativeLayout = this.mLoaderContainerLl;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    public final void vo5p9AUA(PBCJRTransaction transaction) {
        String mType;
        if (transaction != null) {
            try {
                mType = transaction.getMType();
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
                finish();
                return;
            }
        } else {
            mType = null;
        }
        String mTxnStatus = transaction != null ? transaction.getMTxnStatus() : null;
        if (TextUtils.isEmpty(mType)) {
            return;
        }
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(mType);
        Fragment fragmentAXYSYCVY = companion.aXYSYCVY(mType, StringsKt.equals("SUCCESS", mTxnStatus, true));
        if (fragmentAXYSYCVY == null) {
            finish();
            return;
        }
        this.mTransaction = getSupportFragmentManager().rtsRj();
        Bundle bundle = new Bundle();
        bundle.putSerializable("passbook_detail_data", this.mTransactionInstance);
        bundle.putSerializable("EXTENDED_TXN_INFO", this.mTabName);
        bundle.putInt("sub_wallet_type", this.mSubWalletType);
        fragmentAXYSYCVY.setArguments(bundle);
        UvR31Td uvR31Td = this.mTransaction;
        Intrinsics.checkNotNull(uvR31Td);
        uvR31Td.oyaOvpOs(IN53Wicu.container_ll, fragmentAXYSYCVY);
        UvR31Td uvR31Td2 = this.mTransaction;
        Intrinsics.checkNotNull(uvR31Td2);
        uvR31Td2.qLLw0g();
    }

    public final void xINpNt2d() {
        fdmP9GD();
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (!TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMTxnDesc1() : null)) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            String mTxnDesc1 = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc1() : null;
            Intrinsics.checkNotNull(mTxnDesc1);
            if (StringsKt.startsWith$default(mTxnDesc1, "Paytm", false, 2, (Object) null)) {
                PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
                if (!Intrinsics.areEqual(pBCJRTransaction3 != null ? pBCJRTransaction3.getMType() : null, "7")) {
                    njNibPNp(this.mTransactionInstance);
                    return;
                }
            }
        }
        PassbookHelper.getImplListener().openCSTOrderIssueClass(this, this.mTransactionInstance);
    }

    public final String z4RQA(PBCJRTransaction transaction) {
        if (transaction == null) {
            return null;
        }
        if (transaction.getFormattedTxnTime() == null) {
            try {
                return new SimpleDateFormat("dd MMM, yyyy hh:mm a", Locale.US).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(transaction.getMTxnDate()));
            } catch (ParseException unused) {
                return "";
            }
        }
        return transaction.getMTxnDate() + ", " + transaction.getFormattedTxnTime();
    }

    public final void i2VlO() {
        String str;
        String str2;
        String str3;
        String str4;
        if (isFinishing()) {
            return;
        }
        if (this.mSubWalletType == PassbookType.TOLL.getValue()) {
            str = "passbook_fastag_wallet";
            str2 = "fastag_wallet_passbook_share_clicked";
            str4 = "/passbook/fastag-wallet/txn-detail";
        } else if (this.mSubWalletType == PassbookType.FOOD_WALLET.getValue()) {
            str = jGfEYZZVjlBl.tXWytC;
            str2 = "food_wallet_passbook_share_clicked";
            str4 = "/passbook/food-wallet/txn-detail";
        } else if (this.mSubWalletType == PassbookType.GIFT_CARDS.getValue()) {
            str = "passbook_gift_wallet";
            str2 = "gift_wallet_recent_txn_clicked";
            str4 = "/passbook/gift-wallet/txn-detail";
        } else {
            if (this.mSubWalletType == PassbookType.PAYTM_WALLET.getValue()) {
                str = "passbook_wallet";
                str2 = "wallet_passbook_share_clicked";
                str4 = "/passbook/wallet/txn-detail";
            } else if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                F2eIDhA8.zDWsfFRp(this, "WALLET", "gv_added_share_clicked", null, null, null, "/passbook/gift-voucher", "WALLET");
                return;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            F2eIDhA8.ivfTYNl(this, str, str2, null, null, str3);
        }
        str3 = str4;
        F2eIDhA8.ivfTYNl(this, str, str2, null, null, str3);
    }
}
