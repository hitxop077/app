package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J-\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010:\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010'R\u0016\u0010<\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010@\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00103R\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010'R\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u00103R\u0016\u0010N\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010'R\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010'R\u0016\u0010V\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u00103R\u0016\u0010X\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u00103R\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/paytmbank/walletnew/Ajd5o7l;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "ekiPo", "mEx3H", "fNlKEW8", "catQJwg", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/graphics/Bitmap;", "wPmIc", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "lF33E", "k1LND7E1", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "njNibPNp", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "mTransactionInstance", "", "vo5p9AUA", "Ljava/lang/Integer;", "mSubWalletType", "Landroidx/appcompat/widget/AppCompatImageView;", "gmzPK", "Landroidx/appcompat/widget/AppCompatImageView;", "share_imv", "Landroid/widget/RelativeLayout;", "zYD7SXW6", "Landroid/widget/RelativeLayout;", "need_help_rl", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "iv_need_help_arrow", "Landroid/widget/TextView;", "fdmP9GD", "Landroid/widget/TextView;", "status_tv", "vskcqLTQ", "amount_tv", "pz7TsV", "date_time_tv", "dNE3s", "status_icon", "i2VlO", "title1_tv", "zigsCJW", "title2_tv", "ca3iT", "txt1", "bBHqyf", "txt3", "xnFvJEz", "txt7", "cOkM2", "imv1", "Landroidx/constraintlayout/widget/ConstraintLayout;", "sRtu3PUY", "Landroidx/constraintlayout/widget/ConstraintLayout;", "extendedTxnInfoLayout1", "ytgMq", "extendedInfoText", "lw3QOa", "extendedInfoIcon", "Landroid/widget/LinearLayout;", "qLTwSRg", "Landroid/widget/LinearLayout;", "extendedTxnInfoLayout2", "kEFka3", "back_arrow_imv", "nhkrxQ", "deviderClosingBalance", "gzG2nSGx", "tvClosingBalance", "Ljava/lang/Runnable;", "aunfN", "Ljava/lang/Runnable;", "shareScreenRunnable", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Ajd5o7l extends W8ZYB {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Runnable shareScreenRunnable = new Runnable() { // from class: com.paytmbank.walletnew.CrSacdnj
        @Override // java.lang.Runnable
        public final void run() {
            Ajd5o7l.dxmdhl6(this.njNibPNp);
        }
    };

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView txt3;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AppCompatImageView imv1;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public TextView txt1;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AppCompatImageView status_icon;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView status_tv;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatImageView share_imv;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView tvClosingBalance;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView title1_tv;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public AppCompatImageView back_arrow_imv;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public AppCompatImageView extendedInfoIcon;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView deviderClosingBalance;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PBCJRTransaction mTransactionInstance;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView date_time_tv;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LinearLayout extendedTxnInfoLayout2;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ConstraintLayout extendedTxnInfoLayout1;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Integer mSubWalletType;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView amount_tv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView iv_need_help_arrow;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView txt7;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView extendedInfoText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RelativeLayout need_help_rl;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView title2_tv;

    private final void catQJwg() {
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity) && isAdded()) {
            FragmentActivity activity = getActivity();
            PassbookTransactionDetailsActivity passbookTransactionDetailsActivity = activity instanceof PassbookTransactionDetailsActivity ? (PassbookTransactionDetailsActivity) activity : null;
            if (passbookTransactionDetailsActivity != null) {
                passbookTransactionDetailsActivity.xINpNt2d();
            }
        }
    }

    public static final void dxmdhl6(Ajd5o7l ajd5o7l) {
        String str;
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", ajd5o7l.getString(KOcix7AQ.wallet_passbook_post_payment_share_subject));
            PBCJRTransaction pBCJRTransaction = ajd5o7l.mTransactionInstance;
            if (pBCJRTransaction != null) {
                str = pBCJRTransaction.getMTxnDesc1();
            } else {
                str = "";
            }
            intent.putExtra("android.intent.extra.TEXT", str);
            View view = ajd5o7l.getView();
            Bitmap bitmapWPmIc = view != null ? ajd5o7l.wPmIc(view) : null;
            if (bitmapWPmIc != null) {
                Context contextRequireContext = ajd5o7l.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Uri uriFromBitmapLegacyOrQ = PassbookAppUtils.getUriFromBitmapLegacyOrQ(contextRequireContext, bitmapWPmIc);
                if (uriFromBitmapLegacyOrQ == null) {
                    return;
                }
                intent.putExtra("android.intent.extra.STREAM", uriFromBitmapLegacyOrQ);
                Intent intentCreateChooser = Intent.createChooser(intent, ajd5o7l.getString(KOcix7AQ.wallet_passbook_post_payment_share_title));
                Context context = ajd5o7l.getContext();
                if ((context != null ? intentCreateChooser.resolveActivity(context.getPackageManager()) : null) != null) {
                    ajd5o7l.startActivity(intentCreateChooser);
                } else {
                    Toast.makeText(ajd5o7l.getActivity(), ajd5o7l.getString(KOcix7AQ.wallet_passbook_no_app_found), 1).show();
                }
            }
        } catch (Exception unused) {
        }
    }

    private final void ekiPo() {
        Euf8CtfI euf8CtfI = Euf8CtfI.eszJ2B0a;
        ImageView imageView = this.iv_need_help_arrow;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_need_help_arrow");
            imageView = null;
        }
        euf8CtfI.eLbhX59K(imageView);
    }

    private final void fNlKEW8() {
        if (isAdded() && getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            PassbookTransactionDetailsActivity passbookTransactionDetailsActivity = activity instanceof PassbookTransactionDetailsActivity ? (PassbookTransactionDetailsActivity) activity : null;
            if (passbookTransactionDetailsActivity != null) {
                passbookTransactionDetailsActivity.nimiGA(this.shareScreenRunnable);
            }
        }
    }

    private final void initViews(View view) {
        this.share_imv = (AppCompatImageView) view.findViewById(IN53Wicu.share_imv);
        this.need_help_rl = (RelativeLayout) view.findViewById(IN53Wicu.need_help_rl);
        this.iv_need_help_arrow = (ImageView) view.findViewById(IN53Wicu.iv_need_help_arrow);
        this.status_tv = (TextView) view.findViewById(IN53Wicu.status_tv);
        this.amount_tv = (TextView) view.findViewById(IN53Wicu.amount_tv);
        this.date_time_tv = (TextView) view.findViewById(IN53Wicu.date_time_tv);
        this.status_icon = (AppCompatImageView) view.findViewById(IN53Wicu.status_icon);
        this.title1_tv = (TextView) view.findViewById(IN53Wicu.title1_tv);
        this.title2_tv = (TextView) view.findViewById(IN53Wicu.title2_tv);
        this.txt1 = (TextView) view.findViewById(IN53Wicu.txt1);
        this.txt3 = (TextView) view.findViewById(IN53Wicu.txt3);
        this.txt7 = (TextView) view.findViewById(IN53Wicu.txt7);
        this.imv1 = (AppCompatImageView) view.findViewById(IN53Wicu.imv1);
        this.extendedTxnInfoLayout1 = (ConstraintLayout) view.findViewById(IN53Wicu.extendedTxnInfoLayout1);
        this.extendedInfoText = (TextView) view.findViewById(IN53Wicu.extendedInfoText);
        this.extendedInfoIcon = (AppCompatImageView) view.findViewById(IN53Wicu.extendedInfoIcon);
        this.extendedTxnInfoLayout2 = (LinearLayout) view.findViewById(IN53Wicu.extendedTxnInfoLayout2);
        this.back_arrow_imv = (AppCompatImageView) view.findViewById(IN53Wicu.back_arrow_imv);
        this.deviderClosingBalance = (TextView) view.findViewById(IN53Wicu.deviderClosingBalance);
        this.tvClosingBalance = (TextView) view.findViewById(IN53Wicu.tvClosingBalance);
    }

    private final void mEx3H() {
        String mImageUrl;
        String mTxnType;
        String statusIcon;
        TextView textView = this.status_tv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_tv");
            textView = null;
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        textView.setText(pBCJRTransaction != null ? pBCJRTransaction.getMNarration2() : null);
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        String strELbhX59K = PassbookTransactionDetailsActivity.INSTANCE.eLbhX59K(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnAmount() : null);
        TextView textView2 = this.amount_tv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amount_tv");
            textView2 = null;
        }
        p497q7.Lx1jI.ovlLw(strELbhX59K, textView2);
        TextView textView3 = this.date_time_tv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("date_time_tv");
            textView3 = null;
        }
        PassbookTransactionDetailsActivity passbookTransactionDetailsActivity = (PassbookTransactionDetailsActivity) getActivity();
        textView3.setText(passbookTransactionDetailsActivity != null ? passbookTransactionDetailsActivity.z4RQA(this.mTransactionInstance) : null);
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        if (pBCJRTransaction3 != null && (statusIcon = pBCJRTransaction3.getStatusIcon()) != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            AppCompatImageView appCompatImageView = this.status_icon;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_icon");
                appCompatImageView = null;
            }
            Context context = appCompatImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), statusIcon, null, 2, null);
            AppCompatImageView appCompatImageView2 = this.status_icon;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_icon");
                appCompatImageView2 = null;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, appCompatImageView2, null, 2, null);
        }
        k1LND7E1();
        TextView textView4 = this.title1_tv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title1_tv");
            textView4 = null;
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        textView4.setText(pBCJRTransaction4 != null ? pBCJRTransaction4.getTxnHeading1() : null);
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        if (pBCJRTransaction5 != null && (mTxnType = pBCJRTransaction5.getMTxnType()) != null) {
            if (mTxnType.contentEquals("CR")) {
                TextView textView5 = this.txt1;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txt1");
                    textView5 = null;
                }
                PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                textView5.setText(pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnFrom() : null);
            } else if (mTxnType.contentEquals("DR")) {
                TextView textView6 = this.txt1;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txt1");
                    textView6 = null;
                }
                PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
                textView6.setText(pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnTo() : null);
            }
        }
        TextView textView7 = this.txt3;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txt3");
            textView7 = null;
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        textView7.setText(pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnDesc1() : null);
        PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
        if (pBCJRTransaction9 != null && (mImageUrl = pBCJRTransaction9.getMImageUrl()) != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            AppCompatImageView appCompatImageView3 = this.imv1;
            if (appCompatImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imv1");
                appCompatImageView3 = null;
            }
            Context context2 = appCompatImageView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), mImageUrl, null, 2, null);
            AppCompatImageView appCompatImageView4 = this.imv1;
            if (appCompatImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imv1");
                appCompatImageView4 = null;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2, appCompatImageView4, null, 2, null);
        }
        TextView textView8 = this.title2_tv;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title2_tv");
            textView8 = null;
        }
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        textView8.setText(pBCJRTransaction10 != null ? pBCJRTransaction10.getTxnHeading2() : null);
        lF33E();
        TextView textView9 = this.txt7;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txt7");
            textView9 = null;
        }
        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
        textView9.setText(pBCJRTransaction11 != null ? pBCJRTransaction11.getTxnHeading3() : null);
    }

    public static final void oBgel(Ajd5o7l ajd5o7l, View view) {
        ajd5o7l.catQJwg();
    }

    public static final void oXxpXY(Ajd5o7l ajd5o7l, View view) {
        ajd5o7l.fNlKEW8();
    }

    public final void k1LND7E1() {
        String str;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        String closingBalance;
        String closingBalance2;
        String subWalletType;
        String string = getString(KOcix7AQ.wallet_passbook_closing_balance_rs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (pBCJRTransaction == null || (extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo()) == null || extendedTxnInfo.size() <= 0) {
            str = null;
            break;
        }
        int size = extendedTxnInfo.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                str = null;
                break;
            }
            ExtendedTxnInfo extendedTxnInfo2 = extendedTxnInfo.get(i10);
            if (!TextUtils.isEmpty(extendedTxnInfo2 != null ? extendedTxnInfo2.getClosingBalance() : null)) {
                Integer num = this.mSubWalletType;
                ExtendedTxnInfo extendedTxnInfo3 = extendedTxnInfo.get(i10);
                if (Intrinsics.areEqual(num, (extendedTxnInfo3 == null || (subWalletType = extendedTxnInfo3.getSubWalletType()) == null) ? null : Integer.valueOf(Integer.parseInt(subWalletType)))) {
                    ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo.get(i10);
                    DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY((extendedTxnInfo4 == null || (closingBalance2 = extendedTxnInfo4.getClosingBalance()) == null) ? 0.0d : Double.parseDouble(closingBalance2)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                    ExtendedTxnInfo extendedTxnInfo5 = extendedTxnInfo.get(i10);
                    str = decimalFormat.format((extendedTxnInfo5 == null || (closingBalance = extendedTxnInfo5.getClosingBalance()) == null) ? null : Double.valueOf(Double.parseDouble(closingBalance)));
                    break;
                }
            }
            i10++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextView textView = this.date_time_tv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("date_time_tv");
            textView = null;
        }
        PassbookTransactionDetailsActivity passbookTransactionDetailsActivity = (PassbookTransactionDetailsActivity) getActivity();
        String strZ4RQA = passbookTransactionDetailsActivity != null ? passbookTransactionDetailsActivity.z4RQA(this.mTransactionInstance) : null;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(strZ4RQA + " | " + str2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_fragment_txn_detail_generic, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        ekiPo();
        Bundle arguments = getArguments();
        RelativeLayout relativeLayout = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("passbook_detail_data") : null;
        this.mTransactionInstance = serializable instanceof PBCJRTransaction ? (PBCJRTransaction) serializable : null;
        this.mSubWalletType = arguments != null ? Integer.valueOf(arguments.getInt("sub_wallet_type", -1)) : null;
        AppCompatImageView appCompatImageView = this.share_imv;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("share_imv");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.UK50Z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Ajd5o7l.oXxpXY(this.njNibPNp, view2);
            }
        });
        try {
            mEx3H();
        } catch (Exception unused) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        RelativeLayout relativeLayout2 = this.need_help_rl;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("need_help_rl");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.J3Vy3MM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Ajd5o7l.oBgel(this.njNibPNp, view2);
            }
        });
    }

    public final Bitmap wPmIc(View view) {
        PassbookTransactionDetailsActivity passbookTransactionDetailsActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        AppCompatImageView appCompatImageView = this.back_arrow_imv;
        TextView textView = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back_arrow_imv");
            appCompatImageView = null;
        }
        appCompatImageView.setVisibility(8);
        TextView textView2 = this.deviderClosingBalance;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviderClosingBalance");
            textView2 = null;
        }
        int visibility = textView2.getVisibility();
        TextView textView3 = this.deviderClosingBalance;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviderClosingBalance");
            textView3 = null;
        }
        textView3.setVisibility(8);
        TextView textView4 = this.tvClosingBalance;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClosingBalance");
            textView4 = null;
        }
        int visibility2 = textView4.getVisibility();
        TextView textView5 = this.tvClosingBalance;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClosingBalance");
            textView5 = null;
        }
        textView5.setVisibility(8);
        int i10 = IN53Wicu.share_imv;
        int visibility3 = view.findViewById(i10).getVisibility();
        view.findViewById(i10).setVisibility(8);
        int i11 = IN53Wicu.bottom_btn_ll;
        int visibility4 = view.findViewById(i11).getVisibility();
        view.findViewById(i11).setVisibility(8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        view.findViewById(i10).setVisibility(visibility3);
        view.findViewById(i11).setVisibility(visibility4);
        AppCompatImageView appCompatImageView2 = this.back_arrow_imv;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back_arrow_imv");
            appCompatImageView2 = null;
        }
        appCompatImageView2.setVisibility(0);
        TextView textView6 = this.deviderClosingBalance;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviderClosingBalance");
            textView6 = null;
        }
        textView6.setVisibility(visibility);
        TextView textView7 = this.tvClosingBalance;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClosingBalance");
        } else {
            textView = textView7;
        }
        textView.setVisibility(visibility2);
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity) && (passbookTransactionDetailsActivity = (PassbookTransactionDetailsActivity) getActivity()) != null) {
            passbookTransactionDetailsActivity.hideLoader();
        }
        return bitmapCreateBitmap;
    }

    public final void lF33E() {
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        String walletLogo;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (pBCJRTransaction == null || (extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo()) == null || extendedTxnInfo.isEmpty()) {
            return;
        }
        if (extendedTxnInfo.size() == 1) {
            ConstraintLayout constraintLayout = this.extendedTxnInfoLayout1;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException(RMYshdd.ZFiADAuMmtDHUdt);
                constraintLayout = null;
            }
            constraintLayout.setVisibility(0);
            TextView textView = this.extendedInfoText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedInfoText");
                textView = null;
            }
            ExtendedTxnInfo extendedTxnInfo2 = extendedTxnInfo.get(0);
            textView.setText(extendedTxnInfo2 != null ? extendedTxnInfo2.getDisplayName() : null);
            ExtendedTxnInfo extendedTxnInfo3 = extendedTxnInfo.get(0);
            if (extendedTxnInfo3 == null || (walletLogo = extendedTxnInfo3.getWalletLogo()) == null) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            AppCompatImageView appCompatImageView = this.extendedInfoIcon;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedInfoIcon");
                appCompatImageView = null;
            }
            Context context = appCompatImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), walletLogo, null, 2, null);
            AppCompatImageView appCompatImageView2 = this.extendedInfoIcon;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedInfoIcon");
                appCompatImageView2 = null;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, appCompatImageView2, null, 2, null);
            return;
        }
        if (extendedTxnInfo.size() > 1) {
            LinearLayout linearLayout = this.extendedTxnInfoLayout2;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedTxnInfoLayout2");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            for (ExtendedTxnInfo extendedTxnInfo4 : extendedTxnInfo) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                int i10 = UpCEL.wallet_pass_extended_txn_info_layout;
                LinearLayout linearLayout2 = this.extendedTxnInfoLayout2;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extendedTxnInfoLayout2");
                    linearLayout2 = null;
                }
                View viewInflate = layoutInflaterFrom.inflate(i10, (ViewGroup) linearLayout2, false);
                ((TextView) viewInflate.findViewById(IN53Wicu.extendedInfoText2)).setText(extendedTxnInfo4 != null ? extendedTxnInfo4.getDisplayName() : null);
                TextView textView2 = (TextView) viewInflate.findViewById(IN53Wicu.extendedInfoAmount);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getString(KOcix7AQ.wallet_passbook_pass_rupee);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{extendedTxnInfo4 != null ? HPlog.eszJ2B0a(extendedTxnInfo4.getAmount()) : null}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
                LinearLayout linearLayout3 = this.extendedTxnInfoLayout2;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extendedTxnInfoLayout2");
                    linearLayout3 = null;
                }
                linearLayout3.addView(viewInflate);
            }
        }
    }
}
