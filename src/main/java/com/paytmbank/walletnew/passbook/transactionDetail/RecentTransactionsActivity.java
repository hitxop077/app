package com.paytmbank.walletnew.passbook.transactionDetail;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.GMtmhHQ;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HPlog;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IXjeG;
import com.paytmbank.walletnew.IY86dI;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.N6;
import com.paytmbank.walletnew.NUIvmoc;
import com.paytmbank.walletnew.QpOuCt;
import com.paytmbank.walletnew.Rdh1Vb;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u001d\u0010\u0019\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u00108R\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u00108R\u0016\u0010P\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u00108R\u0016\u0010R\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010>R\u0016\u0010T\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u00108R\u0016\u0010U\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010>R\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010LR\u0016\u0010\\\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u00108R\"\u0010b\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010%R\"\u0010g\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010!¨\u0006i"}, d2 = {"Lcom/paytmbank/walletnew/passbook/transactionDetail/RecentTransactionsActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "<init>", "()V", "", "initViews", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "tEbMphw", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "transactionList", "i2VlO", "(Ljava/util/ArrayList;)V", "", "hide", "ytgMq", "(Z)V", "state", "nhkrxQ", "(I)V", "qLTwSRg", "transaction", "xnFvJEz", "(Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)V", "Lcom/paytmbank/walletnew/N6;", "njNibPNp", "Lcom/paytmbank/walletnew/N6;", "jac3rpKK", "()Lcom/paytmbank/walletnew/N6;", "nimiGA", "(Lcom/paytmbank/walletnew/N6;)V", "viewModel", "Lcom/paytmbank/walletnew/Rdh1Vb;", "vo5p9AUA", "Lcom/paytmbank/walletnew/Rdh1Vb;", "c7YX1WU9", "()Lcom/paytmbank/walletnew/Rdh1Vb;", "kbvYIwF", "(Lcom/paytmbank/walletnew/Rdh1Vb;)V", "adapter", "Landroid/widget/TextView;", "gmzPK", "Landroid/widget/TextView;", "totalReceivedTv", "zYD7SXW6", "totalSentTv", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "backArrow", "Landroidx/recyclerview/widget/RecyclerView;", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView;", "transactionsListRv", "Lcom/airbnb/lottie/LottieAnimationView;", "vskcqLTQ", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "pz7TsV", "msgTv", "Landroidx/appcompat/widget/AppCompatImageView;", "dNE3s", "Landroidx/appcompat/widget/AppCompatImageView;", "retryBtn", "titleTv", "zigsCJW", "textView2", "ca3iT", "imv2", "bBHqyf", "sub_title1", "imv1", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cOkM2", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constLayout", "sRtu3PUY", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "payer_payee_icon_with_text", "lw3QOa", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "unpHX", "()Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "ldrPnFf5", "mTransaction", "I", "getMTxnIndex", "()I", "setMTxnIndex", "mTxnIndex", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentTransactionsActivity extends BaseActivity {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView sub_title1;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ConstraintLayout constLayout;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView imv2;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AppCompatImageView retryBtn;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView transactionsListRv;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView totalReceivedTv;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView titleTv;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public PBCJRTransaction mTransaction;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public N6 viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView msgTv;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public int mTxnIndex = 1;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AppCompatImageView icon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Rdh1Vb adapter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView loader;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView backArrow;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ImageView imv1;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView payer_payee_icon_with_text;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView totalSentTv;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView textView2;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity.MY3jR
        public void eszJ2B0a(PBCJRTransaction transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Intent intent = new Intent(RecentTransactionsActivity.this, (Class<?>) PassbookTransactionDetailsActivity.class);
            intent.putExtra("passbook_detail_data", transaction);
            RecentTransactionsActivity.this.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(PBCJRTransaction pBCJRTransaction);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final void fdmP9GD(RecentTransactionsActivity recentTransactionsActivity, boolean z10) {
        LottieAnimationView lottieAnimationView = null;
        if (z10) {
            LottieAnimationView lottieAnimationView2 = recentTransactionsActivity.loader;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
                lottieAnimationView2 = null;
            }
            lottieAnimationView2.setVisibility(0);
            IXjeG iXjeG = IXjeG.eszJ2B0a;
            LottieAnimationView lottieAnimationView3 = recentTransactionsActivity.loader;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
            } else {
                lottieAnimationView = lottieAnimationView3;
            }
            iXjeG.eLbhX59K(lottieAnimationView);
            return;
        }
        IXjeG iXjeG2 = IXjeG.eszJ2B0a;
        LottieAnimationView lottieAnimationView4 = recentTransactionsActivity.loader;
        if (lottieAnimationView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            lottieAnimationView4 = null;
        }
        iXjeG2.ivfTYNl(lottieAnimationView4);
        LottieAnimationView lottieAnimationView5 = recentTransactionsActivity.loader;
        if (lottieAnimationView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            lottieAnimationView = lottieAnimationView5;
        }
        lottieAnimationView.setVisibility(8);
    }

    public static final void gmzPK(RecentTransactionsActivity recentTransactionsActivity, PBNetworkCustomError pBNetworkCustomError) {
        RecentTransactionsActivity recentTransactionsActivity2;
        recentTransactionsActivity.jac3rpKK().vY04b(false);
        PBNetworkCustomError pBNetworkCustomError2 = pBNetworkCustomError == null ? new PBNetworkCustomError() : pBNetworkCustomError;
        if ((pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 401) && ((pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 403) && (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 410))) {
            recentTransactionsActivity2 = recentTransactionsActivity;
        } else {
            recentTransactionsActivity2 = recentTransactionsActivity;
            LiQxZ8.eszJ2B0a.aXYSYCVY(recentTransactionsActivity2, RecentTransactionsActivity.class.getName(), null, pBNetworkCustomError2, false, true);
        }
        if (LiQxZ8.eszJ2B0a.zDWsfFRp(recentTransactionsActivity2, pBNetworkCustomError2)) {
            return;
        }
        TextView textView = recentTransactionsActivity2.msgTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgTv");
            textView = null;
        }
        textView.setText(pBNetworkCustomError != null ? pBNetworkCustomError.getAlertMessage() : null);
        TextView textView3 = recentTransactionsActivity2.msgTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgTv");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(0);
    }

    private final void initViews() {
        this.totalReceivedTv = (TextView) findViewById(IN53Wicu.totalReceivedTv);
        this.totalSentTv = (TextView) findViewById(IN53Wicu.totalSentTv);
        this.backArrow = (ImageView) findViewById(IN53Wicu.backArrow);
        this.transactionsListRv = (RecyclerView) findViewById(IN53Wicu.transactionsListRv);
        this.loader = (LottieAnimationView) findViewById(IN53Wicu.loader);
        this.msgTv = (TextView) findViewById(IN53Wicu.msgTv);
        this.retryBtn = (AppCompatImageView) findViewById(IN53Wicu.retryBtn);
        this.titleTv = (TextView) findViewById(IN53Wicu.titleTv);
        this.textView2 = (TextView) findViewById(IN53Wicu.textView2);
        this.imv2 = (ImageView) findViewById(IN53Wicu.imv2);
        this.sub_title1 = (TextView) findViewById(IN53Wicu.sub_title1);
        this.imv1 = (ImageView) findViewById(IN53Wicu.imv1);
        this.constLayout = (ConstraintLayout) findViewById(IN53Wicu.constLayout);
        this.icon = (AppCompatImageView) findViewById(IN53Wicu.icon);
        this.payer_payee_icon_with_text = (TextView) findViewById(IN53Wicu.payer_payee_icon_with_text);
        ImageView imageView = this.backArrow;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: k9.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentTransactionsActivity.sRtu3PUY(this.njNibPNp, view);
            }
        });
        kbvYIwF(new Rdh1Vb(new AAnYcst()));
        RecyclerView recyclerView = this.transactionsListRv;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transactionsListRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        RecyclerView recyclerView2 = this.transactionsListRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transactionsListRv");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(c7YX1WU9());
        jac3rpKK().ueK9oLv().observe(this, new RNKsLmd() { // from class: k9.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                RecentTransactionsActivity.fdmP9GD(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
        jac3rpKK().vZ7b2().observe(this, new RFQ3AA8(new Function1() { // from class: k9.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecentTransactionsActivity.z4RQA(this.njNibPNp, (GMtmhHQ) obj);
            }
        }));
        jac3rpKK().hk3cm().observe(this, new RNKsLmd() { // from class: k9.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                RecentTransactionsActivity.xINpNt2d(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        });
        jac3rpKK().hdY4U1I().observe(this, new RNKsLmd() { // from class: k9.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                RecentTransactionsActivity.gmzPK(this.njNibPNp, (PBNetworkCustomError) obj);
            }
        });
        AppCompatImageView appCompatImageView = this.retryBtn;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: k9.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentTransactionsActivity.vo5p9AUA(this.njNibPNp, view);
            }
        });
        TextView textView2 = this.titleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView2 = null;
        }
        textView2.setText(IY86dI.eszJ2B0a.eszJ2B0a(this, unpHX()));
        PBCJRTransaction pBCJRTransactionUnpHX = unpHX();
        if (!TextUtils.isEmpty(pBCJRTransactionUnpHX != null ? pBCJRTransactionUnpHX.getRecentName() : null) && Intrinsics.areEqual("1", unpHX().getMType())) {
            TextView textView3 = this.titleTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            } else {
                textView = textView3;
            }
            textView.setText(getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, unpHX().getRecentName()));
        }
        xnFvJEz(unpHX());
    }

    public static final void njNibPNp(RecentTransactionsActivity recentTransactionsActivity, DialogInterface dialogInterface) {
        TextView textView = recentTransactionsActivity.msgTv;
        AppCompatImageView appCompatImageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgTv");
            textView = null;
        }
        textView.setText(recentTransactionsActivity.getString(KOcix7AQ.wallet_passbook_failed_to_load_transactions));
        TextView textView2 = recentTransactionsActivity.msgTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgTv");
            textView2 = null;
        }
        textView2.setVisibility(0);
        AppCompatImageView appCompatImageView2 = recentTransactionsActivity.retryBtn;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        appCompatImageView.setVisibility(0);
    }

    public static final void sRtu3PUY(RecentTransactionsActivity recentTransactionsActivity, View view) {
        recentTransactionsActivity.onBackPressed();
    }

    public static final void vo5p9AUA(RecentTransactionsActivity recentTransactionsActivity, View view) {
        recentTransactionsActivity.jac3rpKK().pRC4y(recentTransactionsActivity.unpHX());
        TextView textView = recentTransactionsActivity.msgTv;
        AppCompatImageView appCompatImageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgTv");
            textView = null;
        }
        textView.setVisibility(8);
        AppCompatImageView appCompatImageView2 = recentTransactionsActivity.retryBtn;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        appCompatImageView.setVisibility(8);
    }

    public static final void xINpNt2d(RecentTransactionsActivity recentTransactionsActivity, PBNetworkDataModel pBNetworkDataModel) {
        TextView textView = recentTransactionsActivity.msgTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgTv");
            textView = null;
        }
        textView.setVisibility(8);
        AppCompatImageView appCompatImageView = recentTransactionsActivity.retryBtn;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            appCompatImageView = null;
        }
        appCompatImageView.setVisibility(8);
        if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof QpOuCt)) {
            return;
        }
        QpOuCt qpOuCt = (QpOuCt) pBNetworkDataModel;
        if (StringsKt.equals("SUCCESS", qpOuCt.getStatusCode(), true)) {
            ArrayList arrayListB = qpOuCt.b();
            IY86dI iY86dI = IY86dI.eszJ2B0a;
            Intrinsics.checkNotNull(arrayListB);
            List listELbhX59K = iY86dI.eLbhX59K(arrayListB);
            arrayListB.clear();
            arrayListB.addAll(listELbhX59K);
            if (arrayListB.size() > 0) {
                N6 n6Jac3rpKK = recentTransactionsActivity.jac3rpKK();
                n6Jac3rpKK.q621agW(n6Jac3rpKK.i8UtiT() + arrayListB.size());
                Rdh1Vb rdh1VbC7YX1WU9 = recentTransactionsActivity.c7YX1WU9();
                Intrinsics.checkNotNull(arrayListB);
                rdh1VbC7YX1WU9.qLLw0g(arrayListB);
                recentTransactionsActivity.c7YX1WU9().notifyDataSetChanged();
                Intrinsics.checkNotNull(arrayListB);
                recentTransactionsActivity.i2VlO(arrayListB);
            } else {
                if (recentTransactionsActivity.jac3rpKK().i8UtiT() == 0) {
                    TextView textView3 = recentTransactionsActivity.msgTv;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("msgTv");
                        textView3 = null;
                    }
                    textView3.setText(recentTransactionsActivity.getString(KOcix7AQ.wallet_passbook_no_transaction_found));
                    TextView textView4 = recentTransactionsActivity.msgTv;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("msgTv");
                    } else {
                        textView2 = textView4;
                    }
                    textView2.setVisibility(0);
                }
                recentTransactionsActivity.jac3rpKK().n40GqHTQ(true);
            }
            recentTransactionsActivity.jac3rpKK().vY04b(false);
        }
    }

    public static final Unit z4RQA(final RecentTransactionsActivity recentTransactionsActivity, GMtmhHQ gMtmhHQ) {
        com.paytmbank.walletnew.RFQ3AA8.rtsRj.p7HVIC(gMtmhHQ, recentTransactionsActivity, new DialogInterface.OnCancelListener() { // from class: k9.HicDZW
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                RecentTransactionsActivity.njNibPNp(this.njNibPNp, dialogInterface);
            }
        });
        return Unit.INSTANCE;
    }

    public final Rdh1Vb c7YX1WU9() {
        Rdh1Vb rdh1Vb = this.adapter;
        if (rdh1Vb != null) {
            return rdh1Vb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void i2VlO(ArrayList transactionList) {
        byte b10;
        TextView textView;
        TextView textView2;
        Iterator it2 = transactionList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        double d10 = 0.0d;
        double d11 = 0.0d;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) next;
            if (pBCJRTransaction.getMTxnAmount() != null) {
                if (StringsKt.equals("DR", pBCJRTransaction.getMTxnType(), true)) {
                    String mTxnAmount = pBCJRTransaction.getMTxnAmount();
                    d11 += mTxnAmount != null ? Double.parseDouble(mTxnAmount) : 0.0d;
                } else {
                    String mTxnAmount2 = pBCJRTransaction.getMTxnAmount();
                    d10 += mTxnAmount2 != null ? Double.parseDouble(mTxnAmount2) : 0.0d;
                }
            }
        }
        IY86dI iY86dI = IY86dI.eszJ2B0a;
        boolean z10 = false;
        ImageView imageView = null;
        TextView textView3 = null;
        if (!iY86dI.ivfTYNl(unpHX())) {
            if (Intrinsics.areEqual(unpHX().getMType(), "5") && Intrinsics.areEqual(unpHX().getMTxnType(), "DR")) {
                TextView textView4 = this.totalReceivedTv;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("totalReceivedTv");
                    textView4 = null;
                }
                textView4.setText("--.--");
                ImageView imageView2 = this.imv2;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imv2");
                    imageView2 = null;
                }
                imageView2.setVisibility(8);
                b10 = false;
            } else {
                nhkrxQ(4);
            }
            if (!iY86dI.dUI84(unpHX())) {
                if (Intrinsics.areEqual(unpHX().getMType(), "5") || !Intrinsics.areEqual(unpHX().getMTxnType(), "DR")) {
                    qLTwSRg(4);
                } else {
                    TextView textView5 = this.totalSentTv;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("totalSentTv");
                        textView5 = null;
                    }
                    textView5.setText("--.--");
                    ImageView imageView3 = this.imv1;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imv1");
                    } else {
                        imageView = imageView3;
                    }
                    imageView.setVisibility(8);
                }
                if (!b10 == true || z10) {
                }
                ytgMq(true);
                return;
            }
            textView = this.totalSentTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("totalSentTv");
                textView = null;
            }
            textView.setText(getString(KOcix7AQ.wallet_passbook_simple_amount, NUIvmoc.eLbhX59K(String.valueOf(d11))));
            textView2 = this.sub_title1;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sub_title1");
            } else {
                textView3 = textView2;
            }
            textView3.setText(iY86dI.oZ7qYn(this, unpHX()));
            qLTwSRg(0);
            z10 = true;
            if (b10 == true) {
            }
        }
        TextView textView6 = this.totalReceivedTv;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalReceivedTv");
            textView6 = null;
        }
        textView6.setText(getString(KOcix7AQ.wallet_passbook_simple_amount, NUIvmoc.eLbhX59K(String.valueOf(d10))));
        TextView textView7 = this.textView2;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView2");
            textView7 = null;
        }
        textView7.setText(iY86dI.osx7Pl0E(this, unpHX()));
        nhkrxQ(0);
        b10 = true;
        if (!iY86dI.dUI84(unpHX())) {
            textView = this.totalSentTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("totalSentTv");
                textView = null;
            }
            textView.setText(getString(KOcix7AQ.wallet_passbook_simple_amount, NUIvmoc.eLbhX59K(String.valueOf(d11))));
            textView2 = this.sub_title1;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sub_title1");
            } else {
                textView3 = textView2;
            }
            textView3.setText(iY86dI.oZ7qYn(this, unpHX()));
            qLTwSRg(0);
        } else {
            if (Intrinsics.areEqual(unpHX().getMType(), "5")) {
            }
            qLTwSRg(4);
        }
        z10 = true;
        if (b10 == true) {
        }
    }

    public final N6 jac3rpKK() {
        N6 n10 = this.viewModel;
        if (n10 != null) {
            return n10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void kbvYIwF(Rdh1Vb rdh1Vb) {
        Intrinsics.checkNotNullParameter(rdh1Vb, "<set-?>");
        this.adapter = rdh1Vb;
    }

    public final void ldrPnFf5(PBCJRTransaction pBCJRTransaction) {
        Intrinsics.checkNotNullParameter(pBCJRTransaction, "<set-?>");
        this.mTransaction = pBCJRTransaction;
    }

    public final void nhkrxQ(int state) {
        TextView textView = this.textView2;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView2");
            textView = null;
        }
        textView.setVisibility(state);
        TextView textView2 = this.totalReceivedTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalReceivedTv");
            textView2 = null;
        }
        textView2.setVisibility(state);
        if (Intrinsics.areEqual(unpHX().getMType(), SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL) || Intrinsics.areEqual(unpHX().getMType(), "36") || Intrinsics.areEqual(unpHX().getMType(), "53")) {
            ImageView imageView2 = this.imv2;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imv2");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView3 = this.imv2;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imv2");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(8);
    }

    public final void nimiGA(N6 n10) {
        Intrinsics.checkNotNullParameter(n10, "<set-?>");
        this.viewModel = n10;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1) {
            jac3rpKK().pRC4y(unpHX());
        }
        if (requestCode == 1234) {
            jac3rpKK().pRC4y(unpHX());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BaseActivity.Companion companion = BaseActivity.INSTANCE;
        if (companion.eszJ2B0a() == 1 || companion.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_recent_transactions);
        Serializable serializableExtra = getIntent().getSerializableExtra("data");
        PBCJRTransaction pBCJRTransaction = serializableExtra instanceof PBCJRTransaction ? (PBCJRTransaction) serializableExtra : null;
        if (pBCJRTransaction == null) {
            finish();
            return;
        }
        ldrPnFf5(pBCJRTransaction);
        this.mTxnIndex = getIntent().getIntExtra("index", 0);
        nimiGA((N6) new KpPYc30(this).eszJ2B0a(N6.class));
        initViews();
        if (TextUtils.isEmpty(HPlog.aXYSYCVY(this))) {
            finish();
        } else {
            jac3rpKK().pRC4y(unpHX());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        tEbMphw();
        Serializable serializableExtra = intent.getSerializableExtra("data");
        PBCJRTransaction pBCJRTransaction = serializableExtra instanceof PBCJRTransaction ? (PBCJRTransaction) serializableExtra : null;
        if (pBCJRTransaction == null) {
            finish();
        } else {
            ldrPnFf5(pBCJRTransaction);
            jac3rpKK().pRC4y(pBCJRTransaction);
        }
    }

    public final void qLTwSRg(int state) {
        TextView textView = this.sub_title1;
        ConstraintLayout constraintLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sub_title1");
            textView = null;
        }
        textView.setVisibility(state);
        TextView textView2 = this.totalSentTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalSentTv");
            textView2 = null;
        }
        textView2.setVisibility(state);
        ImageView imageView = this.imv1;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imv1");
            imageView = null;
        }
        imageView.setVisibility(state);
        if (state == 4) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            ConstraintLayout constraintLayout2 = this.constLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("constLayout");
                constraintLayout2 = null;
            }
            rfq3aa8.mTWLV(constraintLayout2);
            int i10 = IN53Wicu.textView2;
            int i11 = IN53Wicu.iconRl;
            rfq3aa8.rtsRj(i10, 3, i11, 3);
            rfq3aa8.oyaOvpOs(i10, 6, i11, 7, 30);
            ConstraintLayout constraintLayout3 = this.constLayout;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("constLayout");
            } else {
                constraintLayout = constraintLayout3;
            }
            rfq3aa8.rjljd6i(constraintLayout);
        }
    }

    public final void tEbMphw() {
        c7YX1WU9().zPJpxWz();
        jac3rpKK().pYrsb();
        TextView textView = this.totalReceivedTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalReceivedTv");
            textView = null;
        }
        int i10 = KOcix7AQ.wallet_passbook_simple_amount;
        textView.setText(getString(i10, "---"));
        TextView textView3 = this.totalSentTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalSentTv");
        } else {
            textView2 = textView3;
        }
        textView2.setText(getString(i10, "---"));
        ytgMq(false);
    }

    public final PBCJRTransaction unpHX() {
        PBCJRTransaction pBCJRTransaction = this.mTransaction;
        if (pBCJRTransaction != null) {
            return pBCJRTransaction;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTransaction");
        return null;
    }

    public final void xnFvJEz(PBCJRTransaction transaction) {
        Integer[] numArr = {Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.wallet_color_ffc756)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.wallet_color_5697ff)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.wallet_color_7ae3b4)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.wallet_color_ffa67a))};
        AppCompatImageView appCompatImageView = null;
        TextView textView = null;
        if (Intrinsics.areEqual(transaction.getMType(), "5")) {
            if (transaction.getPayeeInitials() == null) {
                AppCompatImageView appCompatImageView2 = this.icon;
                if (appCompatImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                    appCompatImageView2 = null;
                }
                appCompatImageView2.setVisibility(0);
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), transaction.getMImageUrl(), null, 2, null).oZ7qYn();
                AppCompatImageView appCompatImageView3 = this.icon;
                if (appCompatImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                    appCompatImageView3 = null;
                }
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn, appCompatImageView3, null, 2, null);
                return;
            }
            AppCompatImageView appCompatImageView4 = this.icon;
            if (appCompatImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                appCompatImageView4 = null;
            }
            appCompatImageView4.setVisibility(8);
            TextView textView2 = this.payer_payee_icon_with_text;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payer_payee_icon_with_text");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.payer_payee_icon_with_text;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payer_payee_icon_with_text");
                textView3 = null;
            }
            textView3.setText(transaction.getPayeeInitials());
            TextView textView4 = this.payer_payee_icon_with_text;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payer_payee_icon_with_text");
            } else {
                textView = textView4;
            }
            Drawable background = textView.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(numArr[this.mTxnIndex % 4].intValue());
            return;
        }
        TextView textView5 = this.payer_payee_icon_with_text;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payer_payee_icon_with_text");
            textView5 = null;
        }
        textView5.setVisibility(8);
        AppCompatImageView appCompatImageView5 = this.icon;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
            appCompatImageView5 = null;
        }
        appCompatImageView5.setVisibility(0);
        if (URLUtil.isValidUrl(transaction.getMImageUrl())) {
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn2 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), transaction.getMImageUrl(), null, 2, null).oZ7qYn();
            AppCompatImageView appCompatImageView6 = this.icon;
            if (appCompatImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                appCompatImageView6 = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn2, appCompatImageView6, null, 2, null);
            return;
        }
        String mTxnType = transaction.getMTxnType();
        if (mTxnType != null && StringsKt.equals(mTxnType, "CR", true)) {
            if (transaction.getMNarration() != null) {
                String mNarration = transaction.getMNarration();
                Intrinsics.checkNotNull(mNarration);
                if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) CJRConstants.ADDED, false, 2, (Object) null)) {
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn3 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), CJRConstants.ADD_MONEY_URL, null, 2, null).oZ7qYn();
                    AppCompatImageView appCompatImageView7 = this.icon;
                    if (appCompatImageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                        appCompatImageView7 = null;
                    }
                    VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn3, appCompatImageView7, null, 2, null);
                    return;
                }
            }
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn4 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), CJRConstants.REFUND_MONEY_URL, null, 2, null).oZ7qYn();
            AppCompatImageView appCompatImageView8 = this.icon;
            if (appCompatImageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                appCompatImageView8 = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn4, appCompatImageView8, null, 2, null);
            return;
        }
        if (mTxnType == null || !StringsKt.equals(mTxnType, "DR", true)) {
            return;
        }
        if (StringsKt.equals(transaction.getMType(), "22", true)) {
            String mNarration2 = transaction.getMNarration();
            Intrinsics.checkNotNull(mNarration2);
            String string = getString(KOcix7AQ.wallet_passbook_auth);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (StringsKt.contains$default((CharSequence) mNarration2, (CharSequence) string, false, 2, (Object) null)) {
                AppCompatImageView appCompatImageView9 = this.icon;
                if (appCompatImageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                } else {
                    appCompatImageView = appCompatImageView9;
                }
                appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_on_hold_txn);
                return;
            }
        }
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn5 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), CJRConstants.SENT_MONEY_URL, null, 2, null).oZ7qYn();
        AppCompatImageView appCompatImageView10 = this.icon;
        if (appCompatImageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
            appCompatImageView10 = null;
        }
        VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn5, appCompatImageView10, null, 2, null);
    }

    public final void ytgMq(boolean hide) {
        int i10 = hide ? 4 : 0;
        nhkrxQ(i10);
        qLTwSRg(i10);
    }
}
