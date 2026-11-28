package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.InteractiveScrollView;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J#\u0010\r\u001a\u00020\u00052\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00108\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0018\u0010:\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u0018\u0010<\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00101R\u0018\u0010>\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00101R\u0018\u0010@\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00101R\u0018\u0010B\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00101R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00101R\u0018\u0010J\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010L\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010ER\u0018\u0010N\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010ER\u0018\u0010P\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00101R\u0018\u0010R\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00101R\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00101R\u0018\u0010i\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010o\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u00101R\u0018\u0010s\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010lR\u0018\u0010u\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u00101R\u0018\u0010w\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u00101R\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010}\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u00101R\u0018\u0010\u007f\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010lR\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010ER\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/paytmbank/walletnew/YeV2nDL;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "", "oBgel", "zECWbFJ", "Lnet/one97/paytm/common/entity/ExtendedTxnInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletExtendedTxnInfo;", p497q7.SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION, "", "isToShowAmount", "bPMWP", "(Lnet/one97/paytm/common/entity/ExtendedTxnInfo;Z)V", "dxmdhl6", "lF33E", "catQJwg", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/graphics/Bitmap;", "sxFvHXY", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "onPause", "fNlKEW8", "awwDYus", "yhZm6", "nZA6mbkU", "eKMa02P", "tGEOvI2", "ncaY0ovd", "zQo6G", "mEx3H", "k1LND7E1", "kizXFy", "oXxpXY", "ekiPo", "Landroid/widget/TextView;", "njNibPNp", "Landroid/widget/TextView;", "mTxt1Tv", "vo5p9AUA", "mTxt2Tv", "gmzPK", "mTxt3Tv", "zYD7SXW6", "mTxt4Tv", "xINpNt2d", "mTxt5Tv", "fdmP9GD", "mTxt6Tv", "vskcqLTQ", "mStatusTv", "pz7TsV", "mAmountTv", "dNE3s", "mDateTimeTv", "Landroid/widget/ImageView;", "i2VlO", "Landroid/widget/ImageView;", "mStatusImv", "zigsCJW", "mTitle1Tv", "ca3iT", "mImv1", "bBHqyf", "mImv2", "xnFvJEz", "mImv3", "cOkM2", "mTitle2Tv", "sRtu3PUY", "mRepeatPaymentTv", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "ytgMq", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "mTransactionInstance", "", "lw3QOa", "Ljava/lang/String;", "mTabName", "Landroid/widget/LinearLayout;", "qLTwSRg", "Landroid/widget/LinearLayout;", "mTransactionDetailLayout", "kEFka3", "txnReversalLayout", "Lcom/paytmbank/walletnew/passbook/utility/InteractiveScrollView;", "nhkrxQ", "Lcom/paytmbank/walletnew/passbook/utility/InteractiveScrollView;", "mScrollView", "gzG2nSGx", "mOnHoldTv", "aunfN", "Landroid/view/View;", "mSepratorView", "Landroid/widget/RelativeLayout;", "lxTJQA", "Landroid/widget/RelativeLayout;", "mTopContainerRl", "c7YX1WU9", "mNeedHelpRl", "unpHX", "mRecentTransactionTv", "jac3rpKK", "mRecentTransactionRl", "egwiL", "tvClosingBalance", "hPPIn", "deviderClosingBalance", "", "tEbMphw", "I", "mSubWalletType", "vzUOf", "mTagTv", "tsE7SX", "mRepeatPaymentRl", "rNBr2J6", "mBackArrow", "Ljava/lang/Runnable;", "gWHlGdCk", "Ljava/lang/Runnable;", "shareScreenRunnable", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YeV2nDL extends W8ZYB {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public View mSepratorView;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ImageView mImv2;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public RelativeLayout mNeedHelpRl;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView mTitle2Tv;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView mImv1;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mDateTimeTv;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView tvClosingBalance;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mTxt6Tv;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final Runnable shareScreenRunnable = new Runnable() { // from class: com.paytmbank.walletnew.RoO7B
        @Override // java.lang.Runnable
        public final void run() {
            YeV2nDL.rVUZ0kT(this.njNibPNp);
        }
    };

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTxt3Tv;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView mOnHoldTv;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView deviderClosingBalance;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ImageView mStatusImv;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public RelativeLayout mRecentTransactionRl;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public LinearLayout txnReversalLayout;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String mTabName;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public RelativeLayout mTopContainerRl;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public InteractiveScrollView mScrollView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView mTxt1Tv;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mAmountTv;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LinearLayout mTransactionDetailLayout;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public ImageView mBackArrow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView mRepeatPaymentTv;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public RelativeLayout mRepeatPaymentRl;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public TextView mRecentTransactionTv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTxt2Tv;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mStatusTv;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView mTagTv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTxt5Tv;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ImageView mImv3;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public PBCJRTransaction mTransactionInstance;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTxt4Tv;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mTitle1Tv;

    private final void bPMWP(ExtendedTxnInfo transactions, boolean isToShowAmount) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_transaction_breakups_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        LinearLayout linearLayout = this.mTransactionDetailLayout;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        }
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.transaction_type_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        int value = PassbookType.GIFT_VOUCHER.getValue();
        String subWalletType = transactions.getSubWalletType();
        Intrinsics.checkNotNullExpressionValue(subWalletType, "getSubWalletType(...)");
        if (value == Integer.parseInt(subWalletType)) {
            textView.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_id), transactions.getDisplayName(), transactions.getWalletId()));
        } else {
            textView.setText(transactions.getDisplayName());
        }
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.amount_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        if (!isToShowAmount) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        try {
            textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_rupee), p497q7.Lx1jI.wtGiK9b(transactions.getAmount())));
        } catch (NumberFormatException unused) {
            textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_rupee), p497q7.Lx1jI.wtGiK9b(transactions.getAmount())));
        }
    }

    public static final void cHqesYC(YeV2nDL yeV2nDL, View view) {
        yeV2nDL.ekiPo();
    }

    private final void catQJwg() {
        TextView textView;
        if (getContext() == null) {
            return;
        }
        RelativeLayout relativeLayout = this.mRecentTransactionRl;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.mRecentTransactionRl;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Do6pME6L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YeV2nDL.cHqesYC(this.njNibPNp, view);
                }
            });
        }
        IY86dI iY86dI = IY86dI.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNull(contextRequireContext);
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction);
        String strZDWsfFRp = iY86dI.zDWsfFRp(contextRequireContext, pBCJRTransaction);
        TextView textView2 = this.mRecentTransactionTv;
        if (textView2 != null) {
            textView2.setText(strZDWsfFRp);
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        if (TextUtils.isEmpty(pBCJRTransaction2 != null ? pBCJRTransaction2.getRecentName() : null)) {
            return;
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        if (!StringsKt.equals("1", pBCJRTransaction3 != null ? pBCJRTransaction3.getMType() : null, true) || (textView = this.mRecentTransactionTv) == null) {
            return;
        }
        int i10 = KOcix7AQ.wallet_passbook_recent_transaction_with_;
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        textView.setText(getString(i10, pBCJRTransaction4 != null ? pBCJRTransaction4.getRecentName() : null));
    }

    private final void dxmdhl6() {
        if (getContext() != null && isAdded() && getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).nimiGA(this.shareScreenRunnable);
        }
    }

    public static final void eYV4OT(YeV2nDL yeV2nDL) {
        if (yeV2nDL.getActivity() == null || !(yeV2nDL.getActivity() instanceof PassbookTransactionDetailsActivity)) {
            return;
        }
        FragmentActivity activity = yeV2nDL.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
        ((PassbookTransactionDetailsActivity) activity).hideLoader();
    }

    public static final void k5jtefQd(YeV2nDL yeV2nDL, View view) {
        FragmentActivity activity;
        if (!yeV2nDL.isAdded() || (activity = yeV2nDL.getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public static final void l67YuttP(YeV2nDL yeV2nDL, View view) {
        yeV2nDL.oXxpXY();
    }

    private final void lF33E() {
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity) && isAdded()) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).xINpNt2d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    private final void oBgel() {
        String str;
        PBCJRTransaction.MY3jR tagInfo;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        ExtendedTxnInfo extendedTxnInfo2;
        String subWalletType;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo3;
        zECWbFJ();
        String string = getString(KOcix7AQ.wallet_passbook_closing_balance_rs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnStatus() : null;
        if (StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            ImageView imageView = this.mStatusImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_success_themed);
            ImageView imageView2 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(8);
        } else if (StringsKt.equals("PENDING", mTxnStatus, true) || StringsKt.equals(CJRConstants.STATUS_REFUND_BACK, mTxnStatus, true)) {
            ImageView imageView3 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else {
            ImageView imageView4 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setImageResource(VxC6IxVA.wallet_failed_themed);
        }
        boolean zRJCQt16 = NaInibRC.rjljd6i().rJCQt16();
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        if (pBCJRTransaction3 == null) {
            return;
        }
        if (pBCJRTransaction3.getExtendedTxnInfo() != null) {
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction4 != null ? pBCJRTransaction4.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo4);
            if (extendedTxnInfo4.size() > 0 && zRJCQt16) {
                PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction5 != null ? pBCJRTransaction5.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo5);
                int size = extendedTxnInfo5.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size) {
                        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction6 != null ? pBCJRTransaction6.getExtendedTxnInfo() : null;
                        Intrinsics.checkNotNull(extendedTxnInfo6);
                        ExtendedTxnInfo extendedTxnInfo7 = extendedTxnInfo6.get(i10);
                        Intrinsics.checkNotNull(extendedTxnInfo7);
                        if (!TextUtils.isEmpty(extendedTxnInfo7.getClosingBalance()) && (pBCJRTransaction = this.mTransactionInstance) != null && (extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo()) != null && (extendedTxnInfo2 = extendedTxnInfo.get(i10)) != null && (subWalletType = extendedTxnInfo2.getSubWalletType()) != null && this.mSubWalletType == Integer.parseInt(subWalletType)) {
                            PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
                            ExtendedTxnInfo extendedTxnInfo8 = (pBCJRTransaction7 == null || (extendedTxnInfo3 = pBCJRTransaction7.getExtendedTxnInfo()) == null) ? null : extendedTxnInfo3.get(i10);
                            Intrinsics.checkNotNull(extendedTxnInfo8);
                            String closingBalance = extendedTxnInfo8.getClosingBalance();
                            Intrinsics.checkNotNullExpressionValue(closingBalance, "getClosingBalance(...)");
                            DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(closingBalance)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                            PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction8);
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction8.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo9);
                            ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i10);
                            Intrinsics.checkNotNull(extendedTxnInfo10);
                            String closingBalance2 = extendedTxnInfo10.getClosingBalance();
                            Intrinsics.checkNotNullExpressionValue(closingBalance2, "getClosingBalance(...)");
                            str = decimalFormat.format(Double.parseDouble(closingBalance2));
                            break;
                        }
                        i10++;
                    } else {
                        str = null;
                        break;
                    }
                }
            } else {
                str = null;
                break;
            }
        } else {
            str = null;
            break;
        }
        if (!zRJCQt16 || this.mSubWalletType == -1) {
            TextView textView = this.tvClosingBalance;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.deviderClosingBalance;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = this.tvClosingBalance;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.deviderClosingBalance;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (TextUtils.isEmpty(str)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(string, Arrays.copyOf(new Object[]{"--.--"}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextView textView5 = this.tvClosingBalance;
                if (textView5 != null) {
                    textView5.setText(str2);
                }
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str3 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                TextView textView6 = this.tvClosingBalance;
                if (textView6 != null) {
                    textView6.setText(str3);
                }
            }
        }
        PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
        if (pBCJRTransaction9 == null) {
            return;
        }
        Intrinsics.checkNotNull(pBCJRTransaction9);
        if (pBCJRTransaction9.getTagInfo() != null) {
            PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
            if (!TextUtils.isEmpty((pBCJRTransaction10 == null || (tagInfo = pBCJRTransaction10.getTagInfo()) == null) ? null : tagInfo.getTag())) {
                TextView textView7 = this.mTagTv;
                if (textView7 != null) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction11);
                    PBCJRTransaction.MY3jR tagInfo2 = pBCJRTransaction11.getTagInfo();
                    Intrinsics.checkNotNull(tagInfo2);
                    textView7.setText(tagInfo2.getTag());
                }
                TextView textView8 = this.mTagTv;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
            }
        }
        PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
        p497q7.Lx1jI.ovlLw(PassbookTransactionDetailsActivity.INSTANCE.eLbhX59K(pBCJRTransaction12 != null ? pBCJRTransaction12.getMTxnAmount() : null), this.mAmountTv);
        TextView textView9 = this.mDateTimeTv;
        if (textView9 != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            textView9.setText(((PassbookTransactionDetailsActivity) activity).z4RQA(this.mTransactionInstance));
        }
        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
        if (StringsKt.equals("1", pBCJRTransaction13 != null ? pBCJRTransaction13.getMType() : null, true)) {
            kizXFy();
        } else {
            PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
            if (StringsKt.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID, pBCJRTransaction14 != null ? pBCJRTransaction14.getMType() : null, true)) {
                k1LND7E1();
            } else {
                PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                if (StringsKt.equals("22", pBCJRTransaction15 != null ? pBCJRTransaction15.getMType() : null, true)) {
                    zQo6G();
                } else {
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    if (StringsKt.equals("8", pBCJRTransaction16 != null ? pBCJRTransaction16.getMType() : null, true)) {
                        mEx3H();
                    } else {
                        PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                        if (StringsKt.equals("13", pBCJRTransaction17 != null ? pBCJRTransaction17.getMType() : null, true)) {
                            nZA6mbkU();
                        } else {
                            PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                            if (StringsKt.equals("14", pBCJRTransaction18 != null ? pBCJRTransaction18.getMType() : null, true)) {
                                ncaY0ovd();
                            } else {
                                PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
                                if (StringsKt.equals("15", pBCJRTransaction19 != null ? pBCJRTransaction19.getMType() : null, true)) {
                                    yhZm6();
                                } else {
                                    PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
                                    if (StringsKt.equals("47", pBCJRTransaction20 != null ? pBCJRTransaction20.getMType() : null, true)) {
                                        eKMa02P();
                                    } else {
                                        PBCJRTransaction pBCJRTransaction21 = this.mTransactionInstance;
                                        if (StringsKt.equals(AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID, pBCJRTransaction21 != null ? pBCJRTransaction21.getMType() : null, true)) {
                                            awwDYus();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        catQJwg();
    }

    public static final void oTNo2(YeV2nDL yeV2nDL, View view) {
        yeV2nDL.dxmdhl6();
    }

    public static final void rVUZ0kT(YeV2nDL yeV2nDL) {
        String str;
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", yeV2nDL.getString(KOcix7AQ.wallet_passbook_post_payment_share_subject));
            PBCJRTransaction pBCJRTransaction = yeV2nDL.mTransactionInstance;
            if (pBCJRTransaction != null) {
                str = pBCJRTransaction.getMTxnDesc1();
            } else {
                str = "";
            }
            intent.putExtra("android.intent.extra.TEXT", str);
            Bitmap bitmapSxFvHXY = yeV2nDL.sxFvHXY(yeV2nDL.getView());
            if (bitmapSxFvHXY == null) {
                return;
            }
            Context contextRequireContext = yeV2nDL.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Uri uriFromBitmapLegacyOrQ = PassbookAppUtils.getUriFromBitmapLegacyOrQ(contextRequireContext, bitmapSxFvHXY);
            if (uriFromBitmapLegacyOrQ == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", uriFromBitmapLegacyOrQ);
            Intent intentCreateChooser = Intent.createChooser(intent, yeV2nDL.getString(KOcix7AQ.wallet_passbook_post_payment_share_title));
            Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
            PackageManager packageManager = yeV2nDL.requireContext().getPackageManager();
            Intrinsics.checkNotNull(packageManager);
            if (intentCreateChooser.resolveActivity(packageManager) != null) {
                yeV2nDL.startActivity(intentCreateChooser);
            } else {
                Toast.makeText(yeV2nDL.getActivity(), yeV2nDL.getString(KOcix7AQ.wallet_passbook_no_app_found), 1).show();
            }
        } catch (Exception unused) {
        }
    }

    public static final void verQq(YeV2nDL yeV2nDL, View view) {
        yeV2nDL.lF33E();
    }

    public static final void xdu68(YeV2nDL yeV2nDL, DialogInterface dialogInterface, int i10) {
        yeV2nDL.ekiPo();
    }

    public static final void y2LsG(YeV2nDL yeV2nDL, String str, View view) {
        Intent intent = new Intent(yeV2nDL.getContext(), PassbookHelper.getImplListener().getAJROrderSummaryActivityClass());
        intent.putExtra("From", "Order_history");
        intent.putExtra("order_id", str);
        yeV2nDL.startActivity(intent);
    }

    private final void zECWbFJ() {
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mNarration2 = null;
        if (TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMNarration2() : null)) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            mNarration2 = StringsKt.equals("CR", pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnType() : null, true) ? getString(KOcix7AQ.wallet_passbook_money_received) : getString(KOcix7AQ.wallet_passbook_money_sent);
        } else {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mNarration2 = pBCJRTransaction3.getMNarration2();
            }
        }
        TextView textView = this.mStatusTv;
        if (textView != null) {
            textView.setText(mNarration2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0188  */
    /* JADX WARN: Code duplicated, block: B:104:0x018f  */
    /* JADX WARN: Code duplicated, block: B:107:0x019c  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:112:0x01af  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:119:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:129:0x0209  */
    /* JADX WARN: Code duplicated, block: B:130:0x0210  */
    /* JADX WARN: Code duplicated, block: B:132:0x0215  */
    /* JADX WARN: Code duplicated, block: B:134:0x0220  */
    /* JADX WARN: Code duplicated, block: B:135:0x0227  */
    /* JADX WARN: Code duplicated, block: B:139:0x0231  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    /* JADX WARN: Code duplicated, block: B:94:0x0156  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void awwDYus() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction4;
        String mWalletOrderId3;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        if (getContext() == null || this.mTransactionInstance == null) {
            return;
        }
        TextView textView5 = this.mRepeatPaymentTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDesc1() : null)) {
            TextView textView6 = this.mTitle1Tv;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        } else {
            TextView textView7 = this.mTitle1Tv;
            if (textView7 != null) {
                textView7.setText(KOcix7AQ.wallet_passbook_by1);
            }
            TextView textView8 = this.mTxt1Tv;
            if (textView8 != null) {
                textView8.setText(KOcix7AQ.wallet_passbook_paytm);
            }
            TextView textView9 = this.mTxt3Tv;
            if (textView9 != null) {
                PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                textView9.setText(pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnDesc1() : null);
            }
            TextView textView10 = this.mTxt2Tv;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction7 != null ? pBCJRTransaction7.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        if ((pBCJRTransaction8 != null ? pBCJRTransaction8.getExtendedTxnInfo() : null) == null) {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pBCJRTransaction = this.mTransactionInstance;
            if (pBCJRTransaction != null) {
                extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            } else {
                extendedTxnInfo = null;
            }
            if (extendedTxnInfo != null) {
                PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction9);
                extendedTxnInfo2 = pBCJRTransaction9.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo2);
                if (extendedTxnInfo2.size() > 0) {
                    PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction10);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction10.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo3);
                    ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(0);
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    string = extendedTxnInfo4.getDisplayName();
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction4 = this.mTransactionInstance;
                    if (pBCJRTransaction4 != null) {
                        mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                    } else {
                        mWalletOrderId3 = null;
                    }
                    textView4.setText(String.format(string2, mWalletOrderId3));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string3, mWalletOrderId));
                }
            }
            PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
            Context context4 = getContext();
            TextView textView12 = this.mTxt6Tv;
            pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
            } else {
                mWalletOrderId2 = null;
            }
            companion.zDWsfFRp(context4, textView12, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView2 = this.mImv2;
                Intrinsics.checkNotNull(imageView2);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView2.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView3 = this.mImv2;
                Intrinsics.checkNotNull(imageView3);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView3.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context5 = getContext();
            Drawable drawableOsx7Pl0E3 = context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setBackground(drawableOsx7Pl0E3);
        } else {
            PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction11 != null ? pBCJRTransaction11.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo5);
            if (extendedTxnInfo5.size() <= 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo = null;
                }
                if (extendedTxnInfo != null) {
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction12);
                    extendedTxnInfo2 = pBCJRTransaction12.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    if (extendedTxnInfo2.size() > 0) {
                        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction13);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction13.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo6);
                        ExtendedTxnInfo extendedTxnInfo7 = extendedTxnInfo6.get(0);
                        Intrinsics.checkNotNull(extendedTxnInfo7);
                        string = extendedTxnInfo7.getDisplayName();
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction4 = this.mTransactionInstance;
                        if (pBCJRTransaction4 != null) {
                            mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                        } else {
                            mWalletOrderId3 = null;
                        }
                        textView4.setText(String.format(string4, mWalletOrderId3));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string5, mWalletOrderId));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context6 = getContext();
                TextView textView13 = this.mTxt6Tv;
                pBCJRTransaction3 = this.mTransactionInstance;
                if (pBCJRTransaction3 != null) {
                    mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                } else {
                    mWalletOrderId2 = null;
                }
                companion2.zDWsfFRp(context6, textView13, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView5 = this.mImv2;
                    Intrinsics.checkNotNull(imageView5);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView5.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView6 = this.mImv2;
                    Intrinsics.checkNotNull(imageView6);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView6.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context7 = getContext();
                if (context7 != null) {
                }
                ImageView imageView7 = this.mImv2;
                Intrinsics.checkNotNull(imageView7);
                imageView7.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView14 = this.mTxt4Tv;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                TextView textView15 = this.mTxt5Tv;
                if (textView15 != null) {
                    textView15.setVisibility(8);
                }
                ImageView imageView8 = this.mImv2;
                Intrinsics.checkNotNull(imageView8);
                imageView8.setVisibility(8);
                PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction14 != null ? pBCJRTransaction14.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo8);
                int size = extendedTxnInfo8.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction15 != null ? pBCJRTransaction15.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo10);
                    ExtendedTxnInfo extendedTxnInfo11 = extendedTxnInfo10;
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo12 = pBCJRTransaction16 != null ? pBCJRTransaction16.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo12);
                    bPMWP(extendedTxnInfo11, extendedTxnInfo12.size() > 1);
                }
                TextView textView16 = this.mTxt6Tv;
                if (textView16 != null) {
                    String string6 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                    PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                    textView16.setText(String.format(string6, pBCJRTransaction17 != null ? pBCJRTransaction17.getMWalletOrderId() : null));
                }
                PassbookTransactionDetailsActivity.Companion companion3 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context8 = getContext();
                TextView textView17 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                companion3.zDWsfFRp(context8, textView17, pBCJRTransaction18 != null ? pBCJRTransaction18.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        }
        TextView textView18 = this.mOnHoldTv;
        if (textView18 != null) {
            textView18.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:105:0x0181  */
    /* JADX WARN: Code duplicated, block: B:107:0x0185  */
    /* JADX WARN: Code duplicated, block: B:109:0x018f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0194  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01af  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01da  */
    /* JADX WARN: Code duplicated, block: B:126:0x01df  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x012c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0136  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0142  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:96:0x0168  */
    /* JADX WARN: Code duplicated, block: B:99:0x016d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void eKMa02P() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        PBCJRTransaction pBCJRTransaction4;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        PBCJRTransaction pBCJRTransaction5;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo3;
        ExtendedTxnInfo extendedTxnInfo4;
        TextView textView5;
        if (getContext() == null || this.mTransactionInstance == null) {
            return;
        }
        TextView textView6 = this.mRepeatPaymentTv;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        TextView textView7 = this.mTitle1Tv;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_from1);
        }
        TextView textView8 = this.mTxt2Tv;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        TextView textView9 = this.mTxt1Tv;
        if (textView9 != null) {
            textView9.setText(KOcix7AQ.wallet_passbook_paytm);
        }
        TextView textView10 = this.mTxt3Tv;
        if (textView10 != null) {
            PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
            textView10.setText(pBCJRTransaction6 != null ? pBCJRTransaction6.getMNarration() : null);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction7 != null ? pBCJRTransaction7.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_to_your);
        }
        tGEOvI2();
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        if ((pBCJRTransaction8 != null ? pBCJRTransaction8.getExtendedTxnInfo() : null) == null) {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            pBCJRTransaction = this.mTransactionInstance;
            if (pBCJRTransaction != null) {
                extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            } else {
                extendedTxnInfo = null;
            }
            if (extendedTxnInfo != null) {
                pBCJRTransaction4 = this.mTransactionInstance;
                if (pBCJRTransaction4 != null) {
                    extendedTxnInfo2 = pBCJRTransaction4.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo2 = null;
                }
                Intrinsics.checkNotNull(extendedTxnInfo2);
                if (extendedTxnInfo2.size() > 0) {
                    pBCJRTransaction5 = this.mTransactionInstance;
                    if (pBCJRTransaction5 != null || (extendedTxnInfo3 = pBCJRTransaction5.getExtendedTxnInfo()) == null || (extendedTxnInfo4 = extendedTxnInfo3.get(0)) == null) {
                        string = null;
                    } else {
                        string = extendedTxnInfo4.getDisplayName();
                    }
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction3 = this.mTransactionInstance;
                    if (pBCJRTransaction3 != null) {
                        mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                    } else {
                        mWalletOrderId2 = null;
                    }
                    textView4.setText(String.format(string2, mWalletOrderId2));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string3, mWalletOrderId));
                }
            }
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView2 = this.mImv2;
                Intrinsics.checkNotNull(imageView2);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView2.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView3 = this.mImv2;
                Intrinsics.checkNotNull(imageView3);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView3.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context4 = getContext();
            Drawable drawableOsx7Pl0E3 = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setBackground(drawableOsx7Pl0E3);
        } else {
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction9 != null ? pBCJRTransaction9.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo5);
            if (extendedTxnInfo5.size() < 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo = null;
                }
                if (extendedTxnInfo != null) {
                    pBCJRTransaction4 = this.mTransactionInstance;
                    if (pBCJRTransaction4 != null) {
                        extendedTxnInfo2 = pBCJRTransaction4.getExtendedTxnInfo();
                    } else {
                        extendedTxnInfo2 = null;
                    }
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    if (extendedTxnInfo2.size() > 0) {
                        pBCJRTransaction5 = this.mTransactionInstance;
                        if (pBCJRTransaction5 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction3 = this.mTransactionInstance;
                        if (pBCJRTransaction3 != null) {
                            mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                        } else {
                            mWalletOrderId2 = null;
                        }
                        textView4.setText(String.format(string4, mWalletOrderId2));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string5, mWalletOrderId));
                    }
                }
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView5 = this.mImv2;
                    Intrinsics.checkNotNull(imageView5);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView5.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView6 = this.mImv2;
                    Intrinsics.checkNotNull(imageView6);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView6.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context5 = getContext();
                if (context5 != null) {
                }
                ImageView imageView7 = this.mImv2;
                Intrinsics.checkNotNull(imageView7);
                imageView7.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView12 = this.mTxt4Tv;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
                TextView textView13 = this.mTxt5Tv;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                }
                ImageView imageView8 = this.mImv2;
                Intrinsics.checkNotNull(imageView8);
                imageView8.setVisibility(8);
                PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction10 != null ? pBCJRTransaction10.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo6);
                int size = extendedTxnInfo6.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction11 != null ? pBCJRTransaction11.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo7);
                    ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo8);
                    ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8;
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction12);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo10 = pBCJRTransaction12.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo10);
                    bPMWP(extendedTxnInfo9, extendedTxnInfo10.size() > 1);
                }
                TextView textView14 = this.mTxt6Tv;
                if (textView14 != null) {
                    String string6 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                    PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                    textView14.setText(String.format(string6, pBCJRTransaction13 != null ? pBCJRTransaction13.getMWalletOrderId() : null));
                }
                PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                Context context6 = getContext();
                TextView textView15 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                companion.zDWsfFRp(context6, textView15, pBCJRTransaction14 != null ? pBCJRTransaction14.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        }
        TextView textView16 = this.mTxt5Tv;
        if (textView16 != null) {
            textView16.setVisibility(0);
        }
        if (!TextUtils.isEmpty(p497q7.Lx1jI.jQ1un5PA(getContext())) && (textView5 = this.mTxt5Tv) != null) {
            textView5.setText(p497q7.Lx1jI.jQ1un5PA(getContext()));
        }
        TextView textView17 = this.mOnHoldTv;
        if (textView17 != null) {
            textView17.setVisibility(8);
        }
    }

    public final void ekiPo() {
        if (getContext() == null) {
            return;
        }
        if (!p497q7.Lx1jI.eGN7m5(getActivity())) {
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(requireContext());
            mY3jR.setTitle(getString(KOcix7AQ.wallet_passbook_no_connection));
            mY3jR.osx7Pl0E(getString(KOcix7AQ.wallet_passbook_no_internet));
            mY3jR.qLLw0g(getString(KOcix7AQ.wallet_passbook_network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.YwPP2dLC
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    YeV2nDL.xdu68(this.njNibPNp, dialogInterface, i10);
                }
            });
            mY3jR.uYRSwDm();
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) RecentTransactionsActivity.class);
        intent.putExtra("data", this.mTransactionInstance);
        startActivity(intent);
        if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            F2eIDhA8.zDWsfFRp(getContext(), "gift_voucher", "gv_added_recent_link_clicked", null, null, null, "/passbook/gift-voucher", "WALLET");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k1LND7E1() {
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction != null ? pBCJRTransaction.getMTxnStatus() : null;
        if (StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            ImageView imageView = this.mStatusImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else {
            StringsKt.equals("PENDING", mTxnStatus, true);
        }
        TextView textView2 = this.mTitle1Tv;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_by1);
        }
        TextView textView3 = this.mTxt1Tv;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.wallet_passbook_pass_paytm_payments_bank));
        }
        TextView textView4 = this.mTxt2Tv;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.mTxt3Tv;
        if (textView5 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView5.setText((pBCJRTransaction2 != null ? pBCJRTransaction2.getMNarration() : null));
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction3 != null ? pBCJRTransaction3.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView6 = this.mTitle2Tv;
        if (textView6 != null) {
            textView6.setText(KOcix7AQ.wallet_passbook_from_your);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        if ((pBCJRTransaction4 != null ? pBCJRTransaction4.getExtendedTxnInfo() : null) != null) {
            PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction5);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo = pBCJRTransaction5.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo);
            if (extendedTxnInfo.size() > 1) {
                TextView textView7 = this.mTxt4Tv;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
                TextView textView8 = this.mTxt5Tv;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
                ImageView imageView3 = this.mImv2;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setVisibility(8);
                PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo2 = pBCJRTransaction6 != null ? pBCJRTransaction6.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo2);
                int size = extendedTxnInfo2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction7 != null ? pBCJRTransaction7.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo3);
                    ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(i10);
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    ExtendedTxnInfo extendedTxnInfo5 = extendedTxnInfo4;
                    PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction8 != null ? pBCJRTransaction8.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo6);
                    bPMWP(extendedTxnInfo5, extendedTxnInfo6.size() > 1);
                }
                if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    TextView textView9 = this.mTxt6Tv;
                    if (textView9 != null) {
                        String string = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                        textView9.setText(String.format(string, pBCJRTransaction9 != null ? pBCJRTransaction9.getMWalletOrderId() : null));
                    }
                } else {
                    TextView textView10 = this.mTxt6Tv;
                    if (textView10 != null) {
                        String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                        textView10.setText(String.format(string2, pBCJRTransaction10 != null ? pBCJRTransaction10.getMWalletOrderId() : null));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                Context context2 = getContext();
                TextView textView11 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                companion.zDWsfFRp(context2, textView11, pBCJRTransaction11 != null ? pBCJRTransaction11.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                return;
            }
        }
        String string3 = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
        if ((pBCJRTransaction12 != null ? pBCJRTransaction12.getExtendedTxnInfo() : null) != null) {
            PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction13);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction13.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo7);
            if (extendedTxnInfo7.size() > 0) {
                PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction14 != null ? pBCJRTransaction14.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo8);
                ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8.get(0);
                Intrinsics.checkNotNull(extendedTxnInfo9);
                string3 = extendedTxnInfo9.getDisplayName();
            }
        }
        TextView textView12 = this.mTxt4Tv;
        if (textView12 != null) {
            textView12.setText(string3);
        }
        TextView textView13 = this.mTxt5Tv;
        if (textView13 != null) {
            textView13.setVisibility(8);
        }
        int i11 = this.mSubWalletType;
        PassbookType passbookType = PassbookType.GIFT_VOUCHER;
        if (i11 == passbookType.getValue()) {
            TextView textView14 = this.mTxt6Tv;
            if (textView14 != null) {
                String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                textView14.setText(String.format(string4, pBCJRTransaction15 != null ? pBCJRTransaction15.getMWalletOrderId() : null));
            }
        } else {
            TextView textView15 = this.mTxt6Tv;
            if (textView15 != null) {
                String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                textView15.setText(String.format(string5, pBCJRTransaction16 != null ? pBCJRTransaction16.getMWalletOrderId() : null));
            }
        }
        PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
        Context context3 = getContext();
        TextView textView16 = this.mTxt6Tv;
        PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
        companion2.zDWsfFRp(context3, textView16, pBCJRTransaction17 != null ? pBCJRTransaction17.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        if (this.mSubWalletType == passbookType.getValue()) {
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            Context context4 = getContext();
            imageView4.setImageDrawable(context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_gift_voucher_success_icon) : null);
        } else {
            ImageView imageView5 = this.mImv2;
            Intrinsics.checkNotNull(imageView5);
            Context context5 = getContext();
            imageView5.setImageDrawable(context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_ic_wallet) : null);
        }
        Context context6 = getContext();
        Drawable drawableOsx7Pl0E = context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView6 = this.mImv2;
        Intrinsics.checkNotNull(imageView6);
        imageView6.setBackground(drawableOsx7Pl0E);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void kizXFy() {
        ExtendedTxnInfo extendedTxnInfo;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        ExtendedTxnInfo extendedTxnInfo3;
        ExtendedTxnInfo extendedTxnInfo4;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo5;
        if (getContext() == null) {
            return;
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction != null ? pBCJRTransaction.getMTxnStatus() : null;
        if (!StringsKt.equals("SUCCESS", mTxnStatus, true) && !StringsKt.equals("PENDING", mTxnStatus, true)) {
            if (StringsKt.equals(CJRConstants.STATUS_REFUND_BACK, mTxnStatus, true)) {
                ImageView imageView = this.mStatusImv;
                Intrinsics.checkNotNull(imageView);
                imageView.setImageResource(VxC6IxVA.wallet_failed_themed);
            } else if (StringsKt.equals("AWAITING_CONFIRMATION", mTxnStatus, true)) {
                ImageView imageView2 = this.mStatusImv;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setImageResource(VxC6IxVA.wallet_pending_themed);
            }
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        if (Intrinsics.areEqual(pBCJRTransaction2 != null ? pBCJRTransaction2.getMType() : null, "1")) {
            TextView textView2 = this.mTitle1Tv;
            if (textView2 != null) {
                textView2.setText(KOcix7AQ.wallet_passbook_to);
            }
        } else {
            TextView textView3 = this.mTitle1Tv;
            if (textView3 != null) {
                textView3.setText(KOcix7AQ.wallet_passbook_at);
            }
        }
        TextView textView4 = this.mTxt1Tv;
        if (textView4 != null) {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView4.setText(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnTo() : null);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        final String mTxnDescription1 = pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnDescription1() : null;
        TextView textView5 = this.mTxt2Tv;
        if (textView5 != null) {
            textView5.setText(String.format(getString(KOcix7AQ.wallet_passbook_order_id_with_value_and_colon), mTxnDescription1));
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        if (!TextUtils.isEmpty(pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDesc1() : null)) {
            PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
            String mTxnDesc1 = pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnDesc1() : null;
            Intrinsics.checkNotNull(mTxnDesc1);
            if (StringsKt.startsWith$default(mTxnDesc1, "Paytm", false, 2, (Object) null)) {
                TextView textView6 = this.mTxt2Tv;
                if (textView6 != null) {
                    textView6.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.paytm_blue));
                }
                TextView textView7 = this.mTxt2Tv;
                if (textView7 != null) {
                    textView7.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.BYxfGM7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            YeV2nDL.y2LsG(this.njNibPNp, mTxnDescription1, view);
                        }
                    });
                }
            }
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        if (TextUtils.isEmpty(pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnDesc3() : null)) {
            TextView textView8 = this.mTxt3Tv;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        } else {
            TextView textView9 = this.mTxt3Tv;
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            TextView textView10 = this.mTxt3Tv;
            if (textView10 != null) {
                PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                textView10.setText(pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnDesc3() : null);
            }
            TextView textView11 = this.mTxt2Tv;
            if (textView11 != null) {
                textView11.setTypeface(Typeface.create("sans-serif-light", 0));
            }
            ImageView imageView3 = this.mImv3;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setVisibility(0);
            ImageView imageView4 = this.mImv1;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 10, 0, 0);
            TextView textView12 = this.mTxt2Tv;
            if (textView12 != null) {
                textView12.setLayoutParams(layoutParams);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView5 = this.mImv3;
            Intrinsics.checkNotNull(imageView5);
            Context context = imageView5.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction9 != null ? pBCJRTransaction9.getMImageUrl() : null, null, 2, null), this.mImv3, null, 2, null);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView6 = this.mImv1;
        Intrinsics.checkNotNull(imageView6);
        Context context2 = imageView6.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a2 = mY3jR2.eszJ2B0a(context2);
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a2, pBCJRTransaction10 != null ? pBCJRTransaction10.getMImageUrl() : null, null, 2, null).oZ7qYn(), this.mImv1, null, 2, null);
        TextView textView13 = this.mTitle2Tv;
        if (textView13 != null) {
            textView13.setText(KOcix7AQ.wallet_passbook_from_your);
        }
        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
        if ((pBCJRTransaction11 != null ? pBCJRTransaction11.getExtendedTxnInfo() : null) != null) {
            PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction12 != null ? pBCJRTransaction12.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo6);
            if (extendedTxnInfo6.size() > 1) {
                TextView textView14 = this.mTxt4Tv;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                ImageView imageView7 = this.mImv2;
                Intrinsics.checkNotNull(imageView7);
                imageView7.setVisibility(8);
                PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction13 != null ? pBCJRTransaction13.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo7);
                int size = extendedTxnInfo7.size();
                for (int i10 = 0; i10 < size; i10++) {
                    PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction14 != null ? pBCJRTransaction14.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo8);
                    ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8.get(i10);
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9;
                    PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                    Integer numValueOf = (pBCJRTransaction15 == null || (extendedTxnInfo5 = pBCJRTransaction15.getExtendedTxnInfo()) == null) ? null : Integer.valueOf(extendedTxnInfo5.size());
                    Intrinsics.checkNotNull(numValueOf);
                    bPMWP(extendedTxnInfo10, numValueOf.intValue() > 1);
                }
                if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    TextView textView15 = this.mTxt5Tv;
                    if (textView15 != null) {
                        String string = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                        textView15.setText(String.format(string, pBCJRTransaction16 != null ? pBCJRTransaction16.getMWalletOrderId() : null));
                    }
                } else {
                    TextView textView16 = this.mTxt5Tv;
                    if (textView16 != null) {
                        String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                        PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                        textView16.setText(String.format(string2, pBCJRTransaction17 != null ? pBCJRTransaction17.getMWalletOrderId() : null));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                Context context3 = getContext();
                TextView textView17 = this.mTxt5Tv;
                PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                companion.zDWsfFRp(context3, textView17, pBCJRTransaction18 != null ? pBCJRTransaction18.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                TextView textView18 = this.mTxt6Tv;
                if (textView18 != null) {
                    textView18.setVisibility(8);
                    return;
                }
                return;
            }
        }
        String string3 = getString(KOcix7AQ.wallet_passbook_your_paytm_wallet);
        PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
        if ((pBCJRTransaction19 != null ? pBCJRTransaction19.getExtendedTxnInfo() : null) != null) {
            PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction20);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo11 = pBCJRTransaction20.getExtendedTxnInfo();
            Integer numValueOf2 = extendedTxnInfo11 != null ? Integer.valueOf(extendedTxnInfo11.size()) : null;
            Intrinsics.checkNotNull(numValueOf2);
            if (numValueOf2.intValue() > 0) {
                PBCJRTransaction pBCJRTransaction21 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction21);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo12 = pBCJRTransaction21.getExtendedTxnInfo();
                string3 = (extendedTxnInfo12 == null || (extendedTxnInfo4 = extendedTxnInfo12.get(0)) == null) ? null : extendedTxnInfo4.getDisplayName();
            }
        }
        TextView textView19 = this.mTxt4Tv;
        if (textView19 != null) {
            textView19.setText(string3);
        }
        PassbookType passbookType = PassbookType.GIFT_VOUCHER;
        int value = passbookType.getValue();
        PBCJRTransaction pBCJRTransaction22 = this.mTransactionInstance;
        String subWalletType = (pBCJRTransaction22 == null || (extendedTxnInfo2 = pBCJRTransaction22.getExtendedTxnInfo()) == null || (extendedTxnInfo3 = extendedTxnInfo2.get(0)) == null) ? null : extendedTxnInfo3.getSubWalletType();
        Intrinsics.checkNotNull(subWalletType);
        if (value == Integer.parseInt(subWalletType)) {
            TextView textView20 = this.mTxt4Tv;
            if (textView20 != null) {
                String string4 = getString(KOcix7AQ.wallet_passbook_gv_id);
                PBCJRTransaction pBCJRTransaction23 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction23);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo13 = pBCJRTransaction23.getExtendedTxnInfo();
                textView20.setText(String.format(string4, string3, (extendedTxnInfo13 == null || (extendedTxnInfo = extendedTxnInfo13.get(0)) == null) ? null : extendedTxnInfo.getWalletId()));
            }
        } else {
            TextView textView21 = this.mTxt4Tv;
            if (textView21 != null) {
                textView21.setText(string3);
            }
        }
        TextView textView22 = this.mTxt6Tv;
        if (textView22 != null) {
            textView22.setVisibility(8);
        }
        if (this.mSubWalletType == passbookType.getValue()) {
            TextView textView23 = this.mTxt5Tv;
            if (textView23 != null) {
                String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                PBCJRTransaction pBCJRTransaction24 = this.mTransactionInstance;
                textView23.setText(String.format(string5, pBCJRTransaction24 != null ? pBCJRTransaction24.getMWalletOrderId() : null));
            }
        } else {
            TextView textView24 = this.mTxt5Tv;
            if (textView24 != null) {
                String string6 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                PBCJRTransaction pBCJRTransaction25 = this.mTransactionInstance;
                textView24.setText(String.format(string6, pBCJRTransaction25 != null ? pBCJRTransaction25.getMWalletOrderId() : null));
            }
        }
        PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
        Context context4 = getContext();
        TextView textView25 = this.mTxt5Tv;
        PBCJRTransaction pBCJRTransaction26 = this.mTransactionInstance;
        companion2.zDWsfFRp(context4, textView25, pBCJRTransaction26 != null ? pBCJRTransaction26.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        if (this.mSubWalletType == passbookType.getValue()) {
            ImageView imageView8 = this.mImv2;
            Intrinsics.checkNotNull(imageView8);
            Context context5 = getContext();
            imageView8.setImageDrawable(context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_gift_voucher_success_icon) : null);
        } else {
            ImageView imageView9 = this.mImv2;
            Intrinsics.checkNotNull(imageView9);
            Context context6 = getContext();
            imageView9.setImageDrawable(context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, VxC6IxVA.wallet_pass_ic_wallet) : null);
        }
        Context context7 = getContext();
        Drawable drawableOsx7Pl0E = context7 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context7, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView10 = this.mImv2;
        Intrinsics.checkNotNull(imageView10);
        imageView10.setBackground(drawableOsx7Pl0E);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018b  */
    /* JADX WARN: Code duplicated, block: B:104:0x019f  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:123:0x01da  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x0212  */
    /* JADX WARN: Code duplicated, block: B:135:0x0217  */
    /* JADX WARN: Code duplicated, block: B:138:0x0229  */
    /* JADX WARN: Code duplicated, block: B:140:0x0234  */
    /* JADX WARN: Code duplicated, block: B:141:0x023b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0240  */
    /* JADX WARN: Code duplicated, block: B:145:0x024b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0252  */
    /* JADX WARN: Code duplicated, block: B:150:0x025c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0166  */
    /* JADX WARN: Code duplicated, block: B:93:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:0x0175  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x017c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0181  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void mEx3H() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction4;
        String mWalletOrderId3;
        PBCJRTransaction pBCJRTransaction5;
        String mTxnDesc1;
        PBCJRTransaction pBCJRTransaction6;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        ExtendedTxnInfo extendedTxnInfo3;
        TextView textView5 = this.mRepeatPaymentTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mTitle1Tv;
        if (textView6 != null) {
            textView6.setText(KOcix7AQ.wallet_passbook_for1);
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnDesc1() : null)) {
            TextView textView7 = this.mTxt3Tv;
            if (textView7 != null) {
                PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                textView7.setText(pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnDesc3() : null);
            }
        } else {
            TextView textView8 = this.mTxt3Tv;
            if (textView8 != null) {
                PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                textView8.setText(pBCJRTransaction9 != null ? pBCJRTransaction9.getMTxnDesc1() : null);
            }
        }
        TextView textView9 = this.mTxt1Tv;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        TextView textView10 = this.mTxt2Tv;
        if (textView10 != null) {
            textView10.setVisibility(8);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction10 != null ? pBCJRTransaction10.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
        if ((pBCJRTransaction11 != null ? pBCJRTransaction11.getExtendedTxnInfo() : null) == null) {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            pBCJRTransaction = this.mTransactionInstance;
            if (pBCJRTransaction != null) {
                extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            } else {
                extendedTxnInfo = null;
            }
            if (extendedTxnInfo != null) {
                pBCJRTransaction6 = this.mTransactionInstance;
                if (pBCJRTransaction6 != null) {
                    extendedTxnInfo2 = pBCJRTransaction6.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo2 = null;
                }
                Intrinsics.checkNotNull(extendedTxnInfo2);
                if (extendedTxnInfo2.size() > 0) {
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction12);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction12.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    extendedTxnInfo3 = extendedTxnInfo4.get(0);
                    if (extendedTxnInfo3 != null) {
                        string = extendedTxnInfo3.getDisplayName();
                    } else {
                        string = null;
                    }
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                pBCJRTransaction5 = this.mTransactionInstance;
                if (pBCJRTransaction5 != null) {
                    mTxnDesc1 = pBCJRTransaction5.getMTxnDesc1();
                } else {
                    mTxnDesc1 = null;
                }
                textView2.setText(mTxnDesc1);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction4 = this.mTransactionInstance;
                    if (pBCJRTransaction4 != null) {
                        mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                    } else {
                        mWalletOrderId3 = null;
                    }
                    textView4.setText(String.format(string2, mWalletOrderId3));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string3, mWalletOrderId));
                }
            }
            PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
            Context context4 = getContext();
            TextView textView12 = this.mTxt6Tv;
            pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
            } else {
                mWalletOrderId2 = null;
            }
            companion.zDWsfFRp(context4, textView12, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView2 = this.mImv2;
                Intrinsics.checkNotNull(imageView2);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView2.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView3 = this.mImv2;
                Intrinsics.checkNotNull(imageView3);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView3.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context5 = getContext();
            Drawable drawableOsx7Pl0E3 = context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setBackground(drawableOsx7Pl0E3);
        } else {
            PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction13 != null ? pBCJRTransaction13.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo5);
            if (extendedTxnInfo5.size() <= 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo = null;
                }
                if (extendedTxnInfo != null) {
                    pBCJRTransaction6 = this.mTransactionInstance;
                    if (pBCJRTransaction6 != null) {
                        extendedTxnInfo2 = pBCJRTransaction6.getExtendedTxnInfo();
                    } else {
                        extendedTxnInfo2 = null;
                    }
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    if (extendedTxnInfo2.size() > 0) {
                        PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction14);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction14.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo6);
                        extendedTxnInfo3 = extendedTxnInfo6.get(0);
                        if (extendedTxnInfo3 != null) {
                            string = extendedTxnInfo3.getDisplayName();
                        } else {
                            string = null;
                        }
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    pBCJRTransaction5 = this.mTransactionInstance;
                    if (pBCJRTransaction5 != null) {
                        mTxnDesc1 = pBCJRTransaction5.getMTxnDesc1();
                    } else {
                        mTxnDesc1 = null;
                    }
                    textView2.setText(mTxnDesc1);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction4 = this.mTransactionInstance;
                        if (pBCJRTransaction4 != null) {
                            mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                        } else {
                            mWalletOrderId3 = null;
                        }
                        textView4.setText(String.format(string4, mWalletOrderId3));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string5, mWalletOrderId));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context6 = getContext();
                TextView textView13 = this.mTxt6Tv;
                pBCJRTransaction3 = this.mTransactionInstance;
                if (pBCJRTransaction3 != null) {
                    mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                } else {
                    mWalletOrderId2 = null;
                }
                companion2.zDWsfFRp(context6, textView13, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView5 = this.mImv2;
                    Intrinsics.checkNotNull(imageView5);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView5.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView6 = this.mImv2;
                    Intrinsics.checkNotNull(imageView6);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView6.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context7 = getContext();
                if (context7 != null) {
                }
                ImageView imageView7 = this.mImv2;
                Intrinsics.checkNotNull(imageView7);
                imageView7.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView14 = this.mTxt4Tv;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                TextView textView15 = this.mTxt5Tv;
                if (textView15 != null) {
                    textView15.setVisibility(8);
                }
                ImageView imageView8 = this.mImv2;
                Intrinsics.checkNotNull(imageView8);
                imageView8.setVisibility(8);
                PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction15);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction15.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo7);
                int size = extendedTxnInfo7.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction16 != null ? pBCJRTransaction16.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo8);
                    ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9;
                    PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction17);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo11 = pBCJRTransaction17.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo11);
                    bPMWP(extendedTxnInfo10, extendedTxnInfo11.size() > 1);
                }
                if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    TextView textView16 = this.mTxt6Tv;
                    if (textView16 != null) {
                        String string6 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                        textView16.setText(String.format(string6, pBCJRTransaction18 != null ? pBCJRTransaction18.getMWalletOrderId() : null));
                    }
                } else {
                    TextView textView17 = this.mTxt6Tv;
                    if (textView17 != null) {
                        String string7 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                        PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
                        textView17.setText(String.format(string7, pBCJRTransaction19 != null ? pBCJRTransaction19.getMWalletOrderId() : null));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion3 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context8 = getContext();
                TextView textView18 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
                companion3.zDWsfFRp(context8, textView18, pBCJRTransaction20 != null ? pBCJRTransaction20.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        }
        TextView textView19 = this.mOnHoldTv;
        if (textView19 != null) {
            textView19.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x016b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0172  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0192  */
    /* JADX WARN: Code duplicated, block: B:86:0x019f  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void nZA6mbkU() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        TextView textView5;
        if (getContext() == null) {
            return;
        }
        TextView textView6 = this.mRepeatPaymentTv;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        TextView textView7 = this.mTitle1Tv;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_gv_to);
        }
        TextView textView8 = this.mTxt2Tv;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        TextView textView9 = this.mTxt1Tv;
        if (textView9 != null) {
            textView9.setText(KOcix7AQ.wallet_passbook_paytm);
        }
        TextView textView10 = this.mTxt3Tv;
        if (textView10 != null) {
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            textView10.setText(pBCJRTransaction4 != null ? pBCJRTransaction4.getMNarration() : null);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction5 != null ? pBCJRTransaction5.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_pass_from_your);
        }
        tGEOvI2();
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        if (pBCJRTransaction6 == null) {
            return;
        }
        if (pBCJRTransaction6.getExtendedTxnInfo() != null) {
            PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction7);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction7.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo3);
            if (extendedTxnInfo3.size() < 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo = null;
                }
                if (extendedTxnInfo != null) {
                    PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction8);
                    extendedTxnInfo2 = pBCJRTransaction8.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    if (extendedTxnInfo2.size() > 0) {
                        PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction9);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction9.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo4);
                        ExtendedTxnInfo extendedTxnInfo5 = extendedTxnInfo4.get(0);
                        Intrinsics.checkNotNull(extendedTxnInfo5);
                        string = extendedTxnInfo5.getDisplayName();
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction3 = this.mTransactionInstance;
                        if (pBCJRTransaction3 != null) {
                            mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                        } else {
                            mWalletOrderId2 = null;
                        }
                        textView4.setText(String.format(string2, mWalletOrderId2));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string3, mWalletOrderId));
                    }
                }
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView2 = this.mImv2;
                    Intrinsics.checkNotNull(imageView2);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView2.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView3 = this.mImv2;
                    Intrinsics.checkNotNull(imageView3);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView3.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context4 = getContext();
                Drawable drawableOsx7Pl0E3 = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
                ImageView imageView4 = this.mImv2;
                Intrinsics.checkNotNull(imageView4);
                imageView4.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView12 = this.mTxt4Tv;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
                TextView textView13 = this.mTxt5Tv;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                }
                ImageView imageView5 = this.mImv2;
                Intrinsics.checkNotNull(imageView5);
                imageView5.setVisibility(8);
                PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction10);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction10.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo6);
                int size = extendedTxnInfo6.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction11);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction11.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo7);
                    ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo8);
                    ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8;
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction12);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo10 = pBCJRTransaction12.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo10);
                    bPMWP(extendedTxnInfo9, extendedTxnInfo10.size() > 1);
                }
                TextView textView14 = this.mTxt6Tv;
                if (textView14 != null) {
                    String string4 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                    PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                    textView14.setText(String.format(string4, pBCJRTransaction13 != null ? pBCJRTransaction13.getMWalletOrderId() : null));
                }
                PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                Context context5 = getContext();
                TextView textView15 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                companion.zDWsfFRp(context5, textView15, pBCJRTransaction14 != null ? pBCJRTransaction14.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        } else {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pBCJRTransaction = this.mTransactionInstance;
            if (pBCJRTransaction != null) {
                extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            } else {
                extendedTxnInfo = null;
            }
            if (extendedTxnInfo != null) {
                PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction15);
                extendedTxnInfo2 = pBCJRTransaction15.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo2);
                if (extendedTxnInfo2.size() > 0) {
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction16);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo11 = pBCJRTransaction16.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo11);
                    ExtendedTxnInfo extendedTxnInfo12 = extendedTxnInfo11.get(0);
                    Intrinsics.checkNotNull(extendedTxnInfo12);
                    string = extendedTxnInfo12.getDisplayName();
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction3 = this.mTransactionInstance;
                    if (pBCJRTransaction3 != null) {
                        mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                    } else {
                        mWalletOrderId2 = null;
                    }
                    textView4.setText(String.format(string5, mWalletOrderId2));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string6 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string6, mWalletOrderId));
                }
            }
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView6 = this.mImv2;
                Intrinsics.checkNotNull(imageView6);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView6.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView7 = this.mImv2;
                Intrinsics.checkNotNull(imageView7);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView7.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context6 = getContext();
            if (context6 != null) {
            }
            ImageView imageView8 = this.mImv2;
            Intrinsics.checkNotNull(imageView8);
            imageView8.setBackground(drawableOsx7Pl0E3);
        }
        TextView textView16 = this.mTxt5Tv;
        if (textView16 != null) {
            textView16.setVisibility(0);
        }
        if (!TextUtils.isEmpty(p497q7.Lx1jI.jQ1un5PA(getContext())) && (textView5 = this.mTxt5Tv) != null) {
            textView5.setText(p497q7.Lx1jI.jQ1un5PA(getContext()));
        }
        TextView textView17 = this.mOnHoldTv;
        if (textView17 != null) {
            textView17.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:122:0x0204  */
    /* JADX WARN: Code duplicated, block: B:123:0x0209  */
    /* JADX WARN: Code duplicated, block: B:126:0x021b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0226  */
    /* JADX WARN: Code duplicated, block: B:129:0x022d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0232  */
    /* JADX WARN: Code duplicated, block: B:133:0x023d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0244  */
    /* JADX WARN: Code duplicated, block: B:138:0x024e  */
    /* JADX WARN: Code duplicated, block: B:82:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x016c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:87:0x0174  */
    /* JADX WARN: Code duplicated, block: B:89:0x0178  */
    /* JADX WARN: Code duplicated, block: B:90:0x017d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0187  */
    /* JADX WARN: Code duplicated, block: B:95:0x018b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0190  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ncaY0ovd() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction4;
        String mWalletOrderId3;
        PBCJRTransaction pBCJRTransaction5;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        PBCJRTransaction pBCJRTransaction6;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo3;
        TextView textView5 = this.mRepeatPaymentTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnStatus() : null;
        if (StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            ImageView imageView = this.mStatusImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_pending_themed);
            ImageView imageView2 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(8);
        } else {
            StringsKt.equals("PENDING", mTxnStatus, true);
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnDesc1() : null)) {
            TextView textView6 = this.mTitle1Tv;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        } else {
            TextView textView7 = this.mTitle1Tv;
            if (textView7 != null) {
                textView7.setText(KOcix7AQ.wallet_passbook_by1);
            }
            TextView textView8 = this.mTxt1Tv;
            if (textView8 != null) {
                textView8.setText(KOcix7AQ.wallet_passbook_paytm);
            }
            TextView textView9 = this.mTxt3Tv;
            if (textView9 != null) {
                PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                textView9.setText(pBCJRTransaction9 != null ? pBCJRTransaction9.getMTxnDesc1() : null);
            }
            TextView textView10 = this.mTxt2Tv;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView3 = this.mImv1;
        Intrinsics.checkNotNull(imageView3);
        Context context3 = imageView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction10 != null ? pBCJRTransaction10.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
        if ((pBCJRTransaction11 != null ? pBCJRTransaction11.getExtendedTxnInfo() : null) == null) {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pBCJRTransaction = this.mTransactionInstance;
            if (pBCJRTransaction != null) {
                extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            } else {
                extendedTxnInfo = null;
            }
            if (extendedTxnInfo != null) {
                pBCJRTransaction5 = this.mTransactionInstance;
                if (pBCJRTransaction5 != null) {
                    extendedTxnInfo2 = pBCJRTransaction5.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo2 = null;
                }
                Intrinsics.checkNotNull(extendedTxnInfo2);
                if (extendedTxnInfo2.size() > 0) {
                    pBCJRTransaction6 = this.mTransactionInstance;
                    if (pBCJRTransaction6 != null) {
                        extendedTxnInfo3 = pBCJRTransaction6.getExtendedTxnInfo();
                    } else {
                        extendedTxnInfo3 = null;
                    }
                    Intrinsics.checkNotNull(extendedTxnInfo3);
                    ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(0);
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    string = extendedTxnInfo4.getDisplayName();
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction4 = this.mTransactionInstance;
                    if (pBCJRTransaction4 != null) {
                        mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                    } else {
                        mWalletOrderId3 = null;
                    }
                    textView4.setText(String.format(string2, mWalletOrderId3));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string3, mWalletOrderId));
                }
            }
            PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
            Context context4 = getContext();
            TextView textView12 = this.mTxt6Tv;
            pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
            } else {
                mWalletOrderId2 = null;
            }
            companion.zDWsfFRp(context4, textView12, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView4 = this.mImv2;
                Intrinsics.checkNotNull(imageView4);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView4.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView5 = this.mImv2;
                Intrinsics.checkNotNull(imageView5);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView5.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context5 = getContext();
            Drawable drawableOsx7Pl0E3 = context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView6 = this.mImv2;
            Intrinsics.checkNotNull(imageView6);
            imageView6.setBackground(drawableOsx7Pl0E3);
        } else {
            PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction12 != null ? pBCJRTransaction12.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo5);
            if (extendedTxnInfo5.size() <= 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo = null;
                }
                if (extendedTxnInfo != null) {
                    pBCJRTransaction5 = this.mTransactionInstance;
                    if (pBCJRTransaction5 != null) {
                        extendedTxnInfo2 = pBCJRTransaction5.getExtendedTxnInfo();
                    } else {
                        extendedTxnInfo2 = null;
                    }
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    if (extendedTxnInfo2.size() > 0) {
                        pBCJRTransaction6 = this.mTransactionInstance;
                        if (pBCJRTransaction6 != null) {
                            extendedTxnInfo3 = pBCJRTransaction6.getExtendedTxnInfo();
                        } else {
                            extendedTxnInfo3 = null;
                        }
                        Intrinsics.checkNotNull(extendedTxnInfo3);
                        ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo3.get(0);
                        Intrinsics.checkNotNull(extendedTxnInfo6);
                        string = extendedTxnInfo6.getDisplayName();
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction4 = this.mTransactionInstance;
                        if (pBCJRTransaction4 != null) {
                            mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                        } else {
                            mWalletOrderId3 = null;
                        }
                        textView4.setText(String.format(string4, mWalletOrderId3));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string5, mWalletOrderId));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context6 = getContext();
                TextView textView13 = this.mTxt6Tv;
                pBCJRTransaction3 = this.mTransactionInstance;
                if (pBCJRTransaction3 != null) {
                    mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                } else {
                    mWalletOrderId2 = null;
                }
                companion2.zDWsfFRp(context6, textView13, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView7 = this.mImv2;
                    Intrinsics.checkNotNull(imageView7);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView7.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView8 = this.mImv2;
                    Intrinsics.checkNotNull(imageView8);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView8.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context7 = getContext();
                if (context7 != null) {
                }
                ImageView imageView9 = this.mImv2;
                Intrinsics.checkNotNull(imageView9);
                imageView9.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView14 = this.mTxt4Tv;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                TextView textView15 = this.mTxt5Tv;
                if (textView15 != null) {
                    textView15.setVisibility(8);
                }
                ImageView imageView10 = this.mImv2;
                Intrinsics.checkNotNull(imageView10);
                imageView10.setVisibility(8);
                PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction13);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction13.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo7);
                int size = extendedTxnInfo7.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction14);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction14.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo8);
                    ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9;
                    PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction15);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo11 = pBCJRTransaction15.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo11);
                    bPMWP(extendedTxnInfo10, extendedTxnInfo11.size() > 1);
                }
                TextView textView16 = this.mTxt6Tv;
                if (textView16 != null) {
                    String string6 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    textView16.setText(String.format(string6, pBCJRTransaction16 != null ? pBCJRTransaction16.getMWalletOrderId() : null));
                }
                PassbookTransactionDetailsActivity.Companion companion3 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context8 = getContext();
                TextView textView17 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                companion3.zDWsfFRp(context8, textView17, pBCJRTransaction17 != null ? pBCJRTransaction17.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        }
        TextView textView18 = this.mOnHoldTv;
        if (textView18 != null) {
            textView18.setVisibility(8);
        }
    }

    public final void oXxpXY() {
        IPassbookListener implListener = PassbookHelper.getImplListener();
        FragmentActivity activity = getActivity();
        String onHoldBlogURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOnHoldBlogURL();
        Context context = getContext();
        implListener.openWebViewActivity(activity, onHoldBlogURL, context != null ? context.getString(KOcix7AQ.wallet_passbook_on_hold_txn_text) : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_fragment_transaction_offline_payment, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        new Handler().postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.TcrplH
            @Override // java.lang.Runnable
            public final void run() {
                YeV2nDL.eYV4OT(this.njNibPNp);
            }
        }, 1000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        int i10 = IN53Wicu.back_arrow_imv;
        view.findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.WYXH6d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YeV2nDL.k5jtefQd(this.njNibPNp, view2);
            }
        });
        view.findViewById(IN53Wicu.share_imv).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.DoCnA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YeV2nDL.oTNo2(this.njNibPNp, view2);
            }
        });
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("passbook_detail_data") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.PBCJRTransaction");
        this.mTransactionInstance = (PBCJRTransaction) serializable;
        Serializable serializable2 = arguments.getSerializable("EXTENDED_TXN_INFO");
        this.mTabName = serializable2 instanceof String ? (String) serializable2 : null;
        this.mSubWalletType = arguments.getInt("sub_wallet_type", -1);
        this.mStatusTv = (TextView) view.findViewById(IN53Wicu.status_tv);
        this.mAmountTv = (TextView) view.findViewById(IN53Wicu.amount_tv);
        this.mDateTimeTv = (TextView) view.findViewById(IN53Wicu.date_time_tv);
        this.mTagTv = (TextView) view.findViewById(IN53Wicu.tagTv);
        this.mStatusImv = (ImageView) view.findViewById(IN53Wicu.status_icon);
        this.mImv1 = (ImageView) view.findViewById(IN53Wicu.imv1);
        this.mTitle1Tv = (TextView) view.findViewById(IN53Wicu.title1_tv);
        this.mImv2 = (ImageView) view.findViewById(IN53Wicu.imv2);
        this.mImv3 = (ImageView) view.findViewById(IN53Wicu.imv3);
        this.mTitle2Tv = (TextView) view.findViewById(IN53Wicu.title2_tv);
        this.mNeedHelpRl = (RelativeLayout) view.findViewById(IN53Wicu.need_help_rl);
        this.mRepeatPaymentTv = (TextView) view.findViewById(IN53Wicu.repeat_payment_tv);
        this.mOnHoldTv = (TextView) view.findViewById(IN53Wicu.on_hold_tv);
        this.mRepeatPaymentRl = (RelativeLayout) view.findViewById(IN53Wicu.repeat_payment_rl);
        TextView textView = this.mOnHoldTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.mBackArrow = (ImageView) view.findViewById(i10);
        this.mRecentTransactionTv = (TextView) view.findViewById(IN53Wicu.recent_transaction_tv);
        this.mRecentTransactionRl = (RelativeLayout) view.findViewById(IN53Wicu.recent_transaction_rl);
        InteractiveScrollView interactiveScrollView = (InteractiveScrollView) view.findViewById(IN53Wicu.scroll_view);
        this.mScrollView = interactiveScrollView;
        if (interactiveScrollView != null) {
            interactiveScrollView.setOnBottomReachedListener(new InteractiveScrollView.MY3jR() { // from class: com.paytmbank.walletnew.OlbvI
                @Override // com.paytmbank.walletnew.passbook.utility.InteractiveScrollView.MY3jR
                public final void a() {
                    YeV2nDL.wPmIc();
                }
            });
        }
        this.mTxt1Tv = (TextView) view.findViewById(IN53Wicu.txt1);
        this.mTxt2Tv = (TextView) view.findViewById(IN53Wicu.txt2);
        this.mTxt3Tv = (TextView) view.findViewById(IN53Wicu.txt3);
        this.mTxt4Tv = (TextView) view.findViewById(IN53Wicu.txt4);
        this.mTxt5Tv = (TextView) view.findViewById(IN53Wicu.txt5);
        this.mTxt6Tv = (TextView) view.findViewById(IN53Wicu.txt6);
        this.mSepratorView = view.findViewById(IN53Wicu.seprator_view);
        this.mTopContainerRl = (RelativeLayout) view.findViewById(IN53Wicu.top_container_rl);
        this.mTransactionDetailLayout = (LinearLayout) view.findViewById(IN53Wicu.transaction_details_layout);
        this.txnReversalLayout = (LinearLayout) view.findViewById(IN53Wicu.txnReversalLayout);
        RelativeLayout relativeLayout = this.mNeedHelpRl;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.J4GSBH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    YeV2nDL.verQq(this.njNibPNp, view2);
                }
            });
        }
        TextView textView2 = this.mOnHoldTv;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.HNT2T7wl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    YeV2nDL.l67YuttP(this.njNibPNp, view2);
                }
            });
        }
        this.tvClosingBalance = (TextView) view.findViewById(IN53Wicu.tvClosingBalance);
        this.deviderClosingBalance = (TextView) view.findViewById(IN53Wicu.deviderClosingBalance);
        try {
            oBgel();
        } catch (Exception unused) {
        }
        fNlKEW8();
    }

    public final Bitmap sxFvHXY(View view) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        ImageView imageView = this.mBackArrow;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        TextView textView = this.deviderClosingBalance;
        Integer numValueOf = textView != null ? Integer.valueOf(textView.getVisibility()) : null;
        TextView textView2 = this.deviderClosingBalance;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.tvClosingBalance;
        Integer numValueOf2 = textView3 != null ? Integer.valueOf(textView3.getVisibility()) : null;
        TextView textView4 = this.tvClosingBalance;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        Integer numValueOf3 = (view == null || (viewFindViewById4 = view.findViewById(IN53Wicu.share_imv)) == null) ? null : Integer.valueOf(viewFindViewById4.getVisibility());
        if (view != null && (viewFindViewById3 = view.findViewById(IN53Wicu.share_imv)) != null) {
            viewFindViewById3.setVisibility(8);
        }
        Integer numValueOf4 = (view == null || (viewFindViewById2 = view.findViewById(IN53Wicu.bottom_btn_ll)) == null) ? null : Integer.valueOf(viewFindViewById2.getVisibility());
        if (view != null && (viewFindViewById = view.findViewById(IN53Wicu.bottom_btn_ll)) != null) {
            viewFindViewById.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.mRecentTransactionRl;
        Integer numValueOf5 = relativeLayout != null ? Integer.valueOf(relativeLayout.getVisibility()) : null;
        if (view == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        View viewFindViewById5 = view.findViewById(IN53Wicu.share_imv);
        Intrinsics.checkNotNull(numValueOf3);
        viewFindViewById5.setVisibility(numValueOf3.intValue());
        View viewFindViewById6 = view.findViewById(IN53Wicu.bottom_btn_ll);
        Intrinsics.checkNotNull(numValueOf4);
        viewFindViewById6.setVisibility(numValueOf4.intValue());
        RelativeLayout relativeLayout2 = this.mRecentTransactionRl;
        if (relativeLayout2 != null) {
            Intrinsics.checkNotNull(numValueOf5);
            relativeLayout2.setVisibility(numValueOf5.intValue());
        }
        ImageView imageView2 = this.mBackArrow;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(0);
        TextView textView5 = this.deviderClosingBalance;
        if (textView5 != null) {
            Intrinsics.checkNotNull(numValueOf);
            textView5.setVisibility(numValueOf.intValue());
        }
        TextView textView6 = this.tvClosingBalance;
        if (textView6 != null) {
            Intrinsics.checkNotNull(numValueOf2);
            textView6.setVisibility(numValueOf2.intValue());
        }
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).hideLoader();
        }
        return bitmapCreateBitmap;
    }

    public final void tGEOvI2() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_txn_against_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.tvAgainst);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.tvReversalReq);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tvTxnId);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        textView.setVisibility(0);
        textView.setText(KOcix7AQ.wallet_passbook_against);
        textView2.setVisibility(0);
        textView2.setText(KOcix7AQ.wallet_passbook_txn_rev_req);
        textView3.setVisibility(0);
        String string = getString(KOcix7AQ.wallet_passbook_txn_id);
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        textView3.setText(String.format(string, pBCJRTransaction != null ? pBCJRTransaction.getMTxnDescription1() : null));
        LinearLayout linearLayout = this.txnReversalLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.txnReversalLayout;
        if (linearLayout2 != null) {
            linearLayout2.addView(viewInflate);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:101:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0178  */
    /* JADX WARN: Code duplicated, block: B:84:0x017c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0186  */
    /* JADX WARN: Code duplicated, block: B:87:0x018b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0198  */
    /* JADX WARN: Code duplicated, block: B:91:0x019c  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bf  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void yhZm6() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        PBCJRTransaction pBCJRTransaction4;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        ExtendedTxnInfo extendedTxnInfo3;
        if (getContext() == null || this.mTransactionInstance == null) {
            return;
        }
        TextView textView5 = this.mRepeatPaymentTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mTitle1Tv;
        if (textView6 != null) {
            textView6.setText(KOcix7AQ.wallet_passbook_by1);
        }
        TextView textView7 = this.mTxt1Tv;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_paytm);
        }
        TextView textView8 = this.mTxt3Tv;
        if (textView8 != null) {
            PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
            textView8.setText(pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDesc1() : null);
        }
        TextView textView9 = this.mTxt2Tv;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction6);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction6.getMImageUrl(), null, 2, null), this.mImv1, null, 2, null);
        TextView textView10 = this.mTitle2Tv;
        if (textView10 != null) {
            textView10.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction7);
        if (pBCJRTransaction7.getExtendedTxnInfo() != null) {
            PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction8);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction8.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo4);
            if (extendedTxnInfo4.size() < 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                pBCJRTransaction = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction);
                if (pBCJRTransaction.getExtendedTxnInfo() != null) {
                    PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction9);
                    extendedTxnInfo = pBCJRTransaction9.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo);
                    if (extendedTxnInfo.size() > 0) {
                        pBCJRTransaction4 = this.mTransactionInstance;
                        if (pBCJRTransaction4 != null || (extendedTxnInfo2 = pBCJRTransaction4.getExtendedTxnInfo()) == null || (extendedTxnInfo3 = extendedTxnInfo2.get(0)) == null) {
                            string = null;
                        } else {
                            string = extendedTxnInfo3.getDisplayName();
                        }
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction3 = this.mTransactionInstance;
                        if (pBCJRTransaction3 != null) {
                            mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                        } else {
                            mWalletOrderId2 = null;
                        }
                        textView4.setText(String.format(string2, mWalletOrderId2));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string3, mWalletOrderId));
                    }
                }
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView2 = this.mImv2;
                    Intrinsics.checkNotNull(imageView2);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView2.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView3 = this.mImv2;
                    Intrinsics.checkNotNull(imageView3);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView3.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context4 = getContext();
                Drawable drawableOsx7Pl0E3 = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
                ImageView imageView4 = this.mImv2;
                Intrinsics.checkNotNull(imageView4);
                imageView4.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView11 = this.mTxt4Tv;
                if (textView11 != null) {
                    textView11.setVisibility(8);
                }
                TextView textView12 = this.mTxt5Tv;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
                ImageView imageView5 = this.mImv2;
                Intrinsics.checkNotNull(imageView5);
                imageView5.setVisibility(8);
                PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction10 != null ? pBCJRTransaction10.getExtendedTxnInfo() : null;
                Intrinsics.checkNotNull(extendedTxnInfo5);
                int size = extendedTxnInfo5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction11);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction11.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo6);
                    ExtendedTxnInfo extendedTxnInfo7 = extendedTxnInfo6.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo7);
                    ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7;
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction12);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction12.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    bPMWP(extendedTxnInfo8, extendedTxnInfo9.size() > 1);
                }
                TextView textView13 = this.mTxt6Tv;
                if (textView13 != null) {
                    String string4 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                    PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                    textView13.setText(String.format(string4, pBCJRTransaction13 != null ? pBCJRTransaction13.getMWalletOrderId() : null));
                }
                PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                Context context5 = getContext();
                TextView textView14 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                companion.zDWsfFRp(context5, textView14, pBCJRTransaction14 != null ? pBCJRTransaction14.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        } else {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            pBCJRTransaction = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction);
            if (pBCJRTransaction.getExtendedTxnInfo() != null) {
                PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction15);
                extendedTxnInfo = pBCJRTransaction15.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo);
                if (extendedTxnInfo.size() > 0) {
                    pBCJRTransaction4 = this.mTransactionInstance;
                    if (pBCJRTransaction4 != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction3 = this.mTransactionInstance;
                    if (pBCJRTransaction3 != null) {
                        mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                    } else {
                        mWalletOrderId2 = null;
                    }
                    textView4.setText(String.format(string5, mWalletOrderId2));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string6 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string6, mWalletOrderId));
                }
            }
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView6 = this.mImv2;
                Intrinsics.checkNotNull(imageView6);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView6.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView7 = this.mImv2;
                Intrinsics.checkNotNull(imageView7);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView7.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context6 = getContext();
            if (context6 != null) {
            }
            ImageView imageView8 = this.mImv2;
            Intrinsics.checkNotNull(imageView8);
            imageView8.setBackground(drawableOsx7Pl0E3);
        }
        TextView textView15 = this.mOnHoldTv;
        if (textView15 != null) {
            textView15.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01df  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:109:0x0208  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225  */
    /* JADX WARN: Code duplicated, block: B:115:0x022c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0239  */
    /* JADX WARN: Code duplicated, block: B:120:0x023d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0247  */
    /* JADX WARN: Code duplicated, block: B:123:0x024c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0259  */
    /* JADX WARN: Code duplicated, block: B:127:0x025d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0267  */
    /* JADX WARN: Code duplicated, block: B:130:0x026c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0284  */
    /* JADX WARN: Code duplicated, block: B:135:0x0289  */
    /* JADX WARN: Code duplicated, block: B:138:0x029b  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ce  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zQo6G() {
        String string;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        int i10;
        PassbookType passbookType;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        PBCJRTransaction pBCJRTransaction3;
        String mWalletOrderId2;
        Context context;
        Drawable drawableOsx7Pl0E;
        Context context2;
        Drawable drawableOsx7Pl0E2;
        TextView textView4;
        PBCJRTransaction pBCJRTransaction4;
        String mWalletOrderId3;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        TextView textView5 = this.mRepeatPaymentTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnStatus() : null;
        if (StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            ImageView imageView = this.mStatusImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(0);
            ImageView imageView2 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else if (StringsKt.equals("AWAITING_CONFIRMATION", mTxnStatus, true)) {
            ImageView imageView3 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setVisibility(0);
            ImageView imageView4 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else if (StringsKt.equals("PENDING", mTxnStatus, true)) {
            ImageView imageView5 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView5);
            imageView5.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else if (!StringsKt.equals(CJRConstants.STATUS_REFUND_BACK, mTxnStatus, true)) {
            ImageView imageView6 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView6);
            imageView6.setImageResource(VxC6IxVA.wallet_failed_themed);
        }
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnDesc1() : null)) {
            TextView textView6 = this.mTitle1Tv;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        } else {
            TextView textView7 = this.mTitle1Tv;
            if (textView7 != null) {
                textView7.setText(KOcix7AQ.wallet_passbook_by1);
            }
            TextView textView8 = this.mTxt1Tv;
            if (textView8 != null) {
                textView8.setText(KOcix7AQ.wallet_passbook_paytm);
            }
            TextView textView9 = this.mTxt3Tv;
            if (textView9 != null) {
                PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
                textView9.setText("For " + (pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnDesc1() : null));
            }
            TextView textView10 = this.mTxt2Tv;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView7 = this.mImv1;
        Intrinsics.checkNotNull(imageView7);
        Context context3 = imageView7.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction8 != null ? pBCJRTransaction8.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
        if ((pBCJRTransaction9 != null ? pBCJRTransaction9.getExtendedTxnInfo() : null) == null) {
            string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pBCJRTransaction = this.mTransactionInstance;
            if (pBCJRTransaction != null) {
                extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            } else {
                extendedTxnInfo = null;
            }
            if (extendedTxnInfo != null) {
                PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction10);
                extendedTxnInfo2 = pBCJRTransaction10.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo2);
                if (extendedTxnInfo2.size() > 0) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction11);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction11.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo3);
                    ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(0);
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    string = extendedTxnInfo4.getDisplayName();
                }
            }
            textView = this.mTxt4Tv;
            if (textView != null) {
                textView.setText(string);
            }
            textView2 = this.mTxt5Tv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i10 = this.mSubWalletType;
            passbookType = PassbookType.GIFT_VOUCHER;
            if (i10 == passbookType.getValue()) {
                textView4 = this.mTxt6Tv;
                if (textView4 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    pBCJRTransaction4 = this.mTransactionInstance;
                    if (pBCJRTransaction4 != null) {
                        mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                    } else {
                        mWalletOrderId3 = null;
                    }
                    textView4.setText(String.format(string2, mWalletOrderId3));
                }
            } else {
                textView3 = this.mTxt6Tv;
                if (textView3 != null) {
                    String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(String.format(string3, mWalletOrderId));
                }
            }
            PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
            Context context4 = getContext();
            TextView textView12 = this.mTxt6Tv;
            pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
            } else {
                mWalletOrderId2 = null;
            }
            companion.zDWsfFRp(context4, textView12, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            if (this.mSubWalletType == passbookType.getValue()) {
                ImageView imageView8 = this.mImv2;
                Intrinsics.checkNotNull(imageView8);
                context2 = getContext();
                if (context2 != null) {
                    drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                } else {
                    drawableOsx7Pl0E2 = null;
                }
                imageView8.setImageDrawable(drawableOsx7Pl0E2);
            } else {
                ImageView imageView9 = this.mImv2;
                Intrinsics.checkNotNull(imageView9);
                context = getContext();
                if (context != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                } else {
                    drawableOsx7Pl0E = null;
                }
                imageView9.setImageDrawable(drawableOsx7Pl0E);
            }
            Context context5 = getContext();
            Drawable drawableOsx7Pl0E3 = context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView10 = this.mImv2;
            Intrinsics.checkNotNull(imageView10);
            imageView10.setBackground(drawableOsx7Pl0E3);
        } else {
            PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction12 != null ? pBCJRTransaction12.getExtendedTxnInfo() : null;
            Intrinsics.checkNotNull(extendedTxnInfo5);
            if (extendedTxnInfo5.size() <= 1) {
                string = getString(KOcix7AQ.wallet_passbook_paytm_wallet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                } else {
                    extendedTxnInfo = null;
                }
                if (extendedTxnInfo != null) {
                    PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction13);
                    extendedTxnInfo2 = pBCJRTransaction13.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    if (extendedTxnInfo2.size() > 0) {
                        PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction14);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction14.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo6);
                        ExtendedTxnInfo extendedTxnInfo7 = extendedTxnInfo6.get(0);
                        Intrinsics.checkNotNull(extendedTxnInfo7);
                        string = extendedTxnInfo7.getDisplayName();
                    }
                }
                textView = this.mTxt4Tv;
                if (textView != null) {
                    textView.setText(string);
                }
                textView2 = this.mTxt5Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                i10 = this.mSubWalletType;
                passbookType = PassbookType.GIFT_VOUCHER;
                if (i10 == passbookType.getValue()) {
                    textView4 = this.mTxt6Tv;
                    if (textView4 != null) {
                        String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        pBCJRTransaction4 = this.mTransactionInstance;
                        if (pBCJRTransaction4 != null) {
                            mWalletOrderId3 = pBCJRTransaction4.getMWalletOrderId();
                        } else {
                            mWalletOrderId3 = null;
                        }
                        textView4.setText(String.format(string4, mWalletOrderId3));
                    }
                } else {
                    textView3 = this.mTxt6Tv;
                    if (textView3 != null) {
                        String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(String.format(string5, mWalletOrderId));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context6 = getContext();
                TextView textView13 = this.mTxt6Tv;
                pBCJRTransaction3 = this.mTransactionInstance;
                if (pBCJRTransaction3 != null) {
                    mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
                } else {
                    mWalletOrderId2 = null;
                }
                companion2.zDWsfFRp(context6, textView13, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                if (this.mSubWalletType == passbookType.getValue()) {
                    ImageView imageView11 = this.mImv2;
                    Intrinsics.checkNotNull(imageView11);
                    context2 = getContext();
                    if (context2 != null) {
                        drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_gift_voucher_success_icon);
                    } else {
                        drawableOsx7Pl0E2 = null;
                    }
                    imageView11.setImageDrawable(drawableOsx7Pl0E2);
                } else {
                    ImageView imageView12 = this.mImv2;
                    Intrinsics.checkNotNull(imageView12);
                    context = getContext();
                    if (context != null) {
                        drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_ic_wallet);
                    } else {
                        drawableOsx7Pl0E = null;
                    }
                    imageView12.setImageDrawable(drawableOsx7Pl0E);
                }
                Context context7 = getContext();
                if (context7 != null) {
                }
                ImageView imageView13 = this.mImv2;
                Intrinsics.checkNotNull(imageView13);
                imageView13.setBackground(drawableOsx7Pl0E3);
            } else {
                TextView textView14 = this.mTxt4Tv;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                TextView textView15 = this.mTxt5Tv;
                if (textView15 != null) {
                    textView15.setVisibility(8);
                }
                ImageView imageView14 = this.mImv2;
                Intrinsics.checkNotNull(imageView14);
                imageView14.setVisibility(8);
                PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction15);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction15.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo8);
                int size = extendedTxnInfo8.size();
                for (int i11 = 0; i11 < size; i11++) {
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction16 != null ? pBCJRTransaction16.getExtendedTxnInfo() : null;
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i11);
                    Intrinsics.checkNotNull(extendedTxnInfo10);
                    ExtendedTxnInfo extendedTxnInfo11 = extendedTxnInfo10;
                    PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction17);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo12 = pBCJRTransaction17.getExtendedTxnInfo();
                    Integer numValueOf = extendedTxnInfo12 != null ? Integer.valueOf(extendedTxnInfo12.size()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    bPMWP(extendedTxnInfo11, numValueOf.intValue() > 1);
                }
                if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    TextView textView16 = this.mTxt6Tv;
                    if (textView16 != null) {
                        String string6 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                        PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction18);
                        textView16.setText(String.format(string6, pBCJRTransaction18.getMWalletOrderId()));
                    }
                } else {
                    TextView textView17 = this.mTxt6Tv;
                    if (textView17 != null) {
                        String string7 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                        PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
                        textView17.setText(String.format(string7, pBCJRTransaction19 != null ? pBCJRTransaction19.getMWalletOrderId() : null));
                    }
                }
                PassbookTransactionDetailsActivity.Companion companion3 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context8 = getContext();
                TextView textView18 = this.mTxt6Tv;
                PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
                companion3.zDWsfFRp(context8, textView18, pBCJRTransaction20 != null ? pBCJRTransaction20.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            }
        }
        TextView textView19 = this.mOnHoldTv;
        if (textView19 != null) {
            textView19.setVisibility(8);
        }
    }

    public static final void wPmIc() {
    }

    public final void fNlKEW8() {
    }
}
