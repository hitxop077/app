package com.paytmbank.walletnew.p2b.view.activity;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.walletnew.AzO4U;
import com.paytmbank.walletnew.C7hy1o;
import com.paytmbank.walletnew.CLofV;
import com.paytmbank.walletnew.DbVfpSJ;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.J7VuS2H;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.Ln4GY;
import com.paytmbank.walletnew.M5kWDf;
import com.paytmbank.walletnew.PxxW8Q1;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.WKileomV;
import com.paytmbank.walletnew.p2b.view.CustomView.P2BShimmerFrameLayout;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankPostTxnActivity;
import com.paytmbank.walletnew.r7;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.P2BHelper;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.f;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import fc6oya3h.RFQ3AA8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006JG\u0010\u001e\u001a\u00020\u00072*\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060\u0017j\u0002`\u00180\u0015j\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060\u0017j\u0002`\u0018`\u00192\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0006J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u0006J\u001f\u0010,\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0006J\u000f\u00103\u001a\u00020\u0007H\u0014¢\u0006\u0004\b3\u0010\u0006J\u0019\u00105\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0006J\u0019\u0010:\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00072\u0006\u0010=\u001a\u00020<H\u0014¢\u0006\u0004\b>\u0010?J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b\u000b\u0010@R\u001e\u0010D\u001a\n\u0018\u00010Aj\u0004\u0018\u0001`B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010CR\"\u0010K\u001a\u00020E8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bF\u0010H\"\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010fR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010T¨\u0006o"}, d2 = {"Lcom/paytmbank/walletnew/p2b/view/activity/SendMoneyToBankPostTxnActivity;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankActivity;", "Lcom/paytmbank/walletnew/J7VuS2H;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "init", "hideProgressBar", "findViews", "b", "c", "f", "Landroid/app/Activity;", "activity", "z4RQA", "(Landroid/app/Activity;)V", "xnFvJEz", "fdmP9GD", "xINpNt2d", "Ljava/util/LinkedHashMap;", "", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "sfWidgets", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "Lcom/paytmbank/walletnew/walletlibalias/WalletStoreFrontGAHandler;", "gaListener", "njNibPNp", "(Ljava/util/LinkedHashMap;Lnet/one97/storefront/common/StoreFrontGAHandler;)V", "i2VlO", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "openPassbook", "shareScreen", "gmzPK", "", "isToShow", "isToEnableShare", "ivfTYNl", "(ZZ)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "hideLoader", "onDestroy", "isVisible", "k85yoboL", "(Ljava/lang/Boolean;)V", "onBackPressed", "Lcom/paytmbank/walletnew/C7hy1o;", "listener", "pv6OM", "(Lcom/paytmbank/walletnew/C7hy1o;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "(Z)V", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "Lcom/paytmbank/walletnew/walletlibalias/WalletSFWidget;", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "mHomewidget", "Lcom/paytmbank/walletnew/r7;", "vo5p9AUA", "Lcom/paytmbank/walletnew/r7;", "()Lcom/paytmbank/walletnew/r7;", "ldrPnFf5", "(Lcom/paytmbank/walletnew/r7;)V", "viewModel", "Landroid/app/Dialog;", "Landroid/app/Dialog;", "mProgressDialog", "Landroid/widget/RelativeLayout;", "zYD7SXW6", "Landroid/widget/RelativeLayout;", "mRlToolbar", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "mIVBack", "mIVShare", "vskcqLTQ", "Ljava/lang/Boolean;", "isDetailedViewVisible", "pz7TsV", "Lcom/paytmbank/walletnew/C7hy1o;", "detailsListenr", "Landroidx/constraintlayout/widget/ConstraintLayout;", "dNE3s", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clParentDummyView", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2BShimmerFrameLayout;", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2BShimmerFrameLayout;", "shimmerProgress", "Landroid/widget/FrameLayout;", "zigsCJW", "Landroid/widget/FrameLayout;", "fl_deals_fragment", "ca3iT", "fl_bottom_navigation", "", "bBHqyf", "Ljava/lang/String;", "source", "mIVPoweredByPPBL", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SendMoneyToBankPostTxnActivity extends WalletBaseActivity implements J7VuS2H, View.OnClickListener {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public FrameLayout fl_bottom_navigation;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ConstraintLayout clParentDummyView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ImageView mIVShare;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Dialog mProgressDialog;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public P2BShimmerFrameLayout shimmerProgress;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SFWidget mHomewidget;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public C7hy1o detailsListenr;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public r7 viewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Boolean isDetailedViewVisible = Boolean.FALSE;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView mIVBack;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ImageView mIVPoweredByPPBL;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RelativeLayout mRlToolbar;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public FrameLayout fl_deals_fragment;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            if (context == null || arrayList == null) {
                return;
            }
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            String str;
            boolean z10 = false;
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                if (arrayList != null && (str = (String) arrayList.get(0)) != null && str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    z10 = true;
                }
                if (z10) {
                    SendMoneyToBankPostTxnActivity.this.f();
                }
            }
        }
    }

    private final void hideProgressBar() {
        Dialog dialog;
        try {
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                Boolean boolValueOf = Boolean.valueOf(dialog2.isShowing());
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue() || (dialog = this.mProgressDialog) == null) {
                    return;
                }
                dialog.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    private final void init() {
        c();
        b();
        fdmP9GD();
    }

    public static final void nimiGA(SendMoneyToBankPostTxnActivity sendMoneyToBankPostTxnActivity, SanitizedResponseModel sanitizedResponseModel) {
        sendMoneyToBankPostTxnActivity.njNibPNp(sanitizedResponseModel.getSfWidgets(), sanitizedResponseModel.getGaListener());
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void a() {
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().openAddMoneyViaDeepLink(this, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        if (companion.getP2bInteractionListener().restringBase(newBase) != null) {
            super.attachBaseContext(companion.getP2bInteractionListener().restringBase(newBase));
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final void b() {
        getSupportFragmentManager().rtsRj().aXYSYCVY(IN53Wicu.fl_passbook_navigation_controller, new WKileomV()).qLLw0g();
    }

    public final void c() {
        getSupportFragmentManager().rtsRj().aXYSYCVY(IN53Wicu.fl_transaction_details, new AzO4U()).qLLw0g();
    }

    public final void f() {
        try {
            z4RQA(this);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", getString(KOcix7AQ.p2b_share_subject));
            int i10 = KOcix7AQ.p2b_share_message;
            r7 r7VarVo5p9AUA = vo5p9AUA();
            String strLRish = r7VarVo5p9AUA != null ? r7VarVo5p9AUA.lRish() : null;
            r7 r7VarVo5p9AUA2 = vo5p9AUA();
            String string = getString(i10, strLRish, CLofV.oZ7qYn(r7VarVo5p9AUA2 != null ? r7VarVo5p9AUA2.lAA5v0F() : null, 4, 2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            intent.putExtra("android.intent.extra.TEXT", string);
            f fVar = f.eszJ2B0a;
            View viewFindViewById = findViewById(IN53Wicu.scrollViewContainer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Uri uriOZ7qYn = f.oZ7qYn(this, fVar.eszJ2B0a(viewFindViewById));
            if (uriOZ7qYn == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", uriOZ7qYn);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(KOcix7AQ.p2b_share_title));
            hideProgressBar();
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(KOcix7AQ.p2b_no_app_found), 1).show();
            }
        } catch (Exception unused) {
            hideProgressBar();
        }
    }

    public final void fdmP9GD() {
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("p2b_home_url", "");
        if (stringfromGTM != null) {
            xINpNt2d();
            vo5p9AUA().vZ7b2(stringfromGTM);
        }
    }

    public final void findViews() {
        this.mRlToolbar = (RelativeLayout) findViewById(IN53Wicu.toolbar);
        ImageView imageView = (ImageView) findViewById(IN53Wicu.backArrowImv);
        this.mIVBack = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = (ImageView) findViewById(IN53Wicu.shareImv);
        this.mIVShare = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        this.clParentDummyView = (ConstraintLayout) findViewById(IN53Wicu.dummyviewparent);
        this.fl_bottom_navigation = (FrameLayout) findViewById(IN53Wicu.fl_passbook_navigation_controller);
        this.fl_deals_fragment = (FrameLayout) findViewById(IN53Wicu.fl_deals_container);
        this.shimmerProgress = (P2BShimmerFrameLayout) findViewById(IN53Wicu.dummyview);
        this.mIVPoweredByPPBL = (ImageView) findViewById(IN53Wicu.powered_by_paytm_payments_bank);
    }

    public final void gmzPK() {
        Intent intent = getIntent();
        if (intent != null) {
            vo5p9AUA().i8UtiT(Double.valueOf(intent.getDoubleExtra(DbVfpSJ.eTQUrp, 0.0d)));
            Serializable serializableExtra = intent.getSerializableExtra(DbVfpSJ.wtGiK9b);
            if (serializableExtra != null) {
                r7 r7VarVo5p9AUA = vo5p9AUA();
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBP2BStatus");
                r7VarVo5p9AUA.q621agW((PxxW8Q1) serializableExtra);
            }
            Intent intent2 = getIntent();
            Boolean boolValueOf = intent2 != null ? Boolean.valueOf(intent2.hasExtra(DbVfpSJ.bsO5Vo)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() && (intent.getSerializableExtra(DbVfpSJ.bsO5Vo) instanceof Ln4GY)) {
                AfGFIA afGFIARGuJugJ = vo5p9AUA().rGuJugJ();
                Serializable serializableExtra2 = intent.getSerializableExtra(DbVfpSJ.bsO5Vo);
                Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBSendMoney");
                afGFIARGuJugJ.setValue((Ln4GY) serializableExtra2);
            } else {
                Intent intent3 = getIntent();
                Boolean boolValueOf2 = intent3 != null ? Boolean.valueOf(intent3.hasExtra(DbVfpSJ.bsO5Vo)) : null;
                Intrinsics.checkNotNull(boolValueOf2);
                if (boolValueOf2.booleanValue() && (intent.getSerializableExtra(DbVfpSJ.bsO5Vo) instanceof M5kWDf)) {
                    AfGFIA afGFIARGuJugJ2 = vo5p9AUA().rGuJugJ();
                    Serializable serializableExtra3 = intent.getSerializableExtra(DbVfpSJ.bsO5Vo);
                    Intrinsics.checkNotNull(serializableExtra3, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBValidateTransaction");
                    afGFIARGuJugJ2.setValue((M5kWDf) serializableExtra3);
                }
            }
            vo5p9AUA().dQccS3(intent.getStringExtra(DbVfpSJ.sMxPLer));
            vo5p9AUA().zY0gbzI(intent.getStringExtra(DbVfpSJ.eImdmIyv));
            vo5p9AUA().lLajV96G(intent.getStringExtra(DbVfpSJ.c1pvtY));
            vo5p9AUA().mO2eijT(intent.getStringExtra(DbVfpSJ.mK94T));
            vo5p9AUA().xaBTL6e(intent.getStringExtra(DbVfpSJ.nyeBEo));
            vo5p9AUA().mdZSo(Double.valueOf(intent.getDoubleExtra(DbVfpSJ.zDWsfFRp, 0.0d)));
            vo5p9AUA().aaT6EaG(intent.getStringExtra(DbVfpSJ.eLbhX59K));
            vo5p9AUA().wsnPLH(Boolean.valueOf(intent.getBooleanExtra("is_self", false)));
            vo5p9AUA().vtWRdB6(intent.getStringExtra(DbVfpSJ.dUI84));
            this.source = intent.getStringExtra("key_source");
        }
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void hideLoader() {
        hideProgressBar();
    }

    public final void i2VlO() {
        ConstraintLayout constraintLayout = this.clParentDummyView;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        P2BShimmerFrameLayout p2BShimmerFrameLayout = this.shimmerProgress;
        if (p2BShimmerFrameLayout != null) {
            p2BShimmerFrameLayout.qLLw0g();
        }
        FrameLayout frameLayout = this.fl_deals_fragment;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.fl_bottom_navigation;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void ivfTYNl(boolean isToShow, boolean isToEnableShare) {
        if (!isToShow) {
            RelativeLayout relativeLayout = this.mRlToolbar;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            ImageView imageView = this.mIVPoweredByPPBL;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = this.mRlToolbar;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        ImageView imageView2 = this.mIVPoweredByPPBL;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (isToEnableShare) {
            ImageView imageView3 = this.mIVShare;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView4 = this.mIVShare;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void k85yoboL(Boolean isVisible) {
        this.isDetailedViewVisible = isVisible;
    }

    public final void ldrPnFf5(r7 r7Var) {
        Intrinsics.checkNotNullParameter(r7Var, "<set-?>");
        this.viewModel = r7Var;
    }

    public final void njNibPNp(LinkedHashMap sfWidgets, StoreFrontGAHandler gaListener) {
        IWidgetProvider iWidgetProvider = (IWidgetProvider) sfWidgets.get(104);
        SFWidget widget = iWidgetProvider != null ? iWidgetProvider.getWidget(this, gaListener) : null;
        this.mHomewidget = widget;
        if (widget instanceof IStaticWidget) {
            AfGFIA afGFIAUGNMI = vo5p9AUA().uGNMI();
            SFWidget sFWidget = this.mHomewidget;
            Intrinsics.checkNotNull(sFWidget, "null cannot be cast to non-null type net.one97.storefront.widgets.blueprints.IStaticWidget");
            afGFIAUGNMI.setValue((IStaticWidget) sFWidget);
            int i10 = IN53Wicu.lyt_bottom_tab_bar;
            ((FrameLayout) findViewById(i10)).setVisibility(0);
            FrameLayout frameLayout = (FrameLayout) findViewById(i10);
            SFWidget sFWidget2 = this.mHomewidget;
            Intrinsics.checkNotNull(sFWidget2, "null cannot be cast to non-null type net.one97.storefront.widgets.blueprints.IStaticWidget");
            frameLayout.addView(((IStaticWidget) sFWidget2).getView());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Boolean bool = this.isDetailedViewVisible;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                C7hy1o c7hy1o = this.detailsListenr;
                if (c7hy1o != null) {
                    c7hy1o.v8p4FNN();
                    return;
                } else {
                    super.onBackPressed();
                    return;
                }
            }
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = IN53Wicu.shareImv;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            shareScreen();
            return;
        }
        int i11 = IN53Wicu.backArrowImv;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            onBackPressed();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.p2b_activity_post_transaction);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        findViews();
        KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = KpPYc30.MY3jR.Companion;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        ldrPnFf5((r7) new KpPYc30(this, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(r7.class));
        vo5p9AUA().znIff();
        init();
        gmzPK();
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(this, "P2B", "Confirmation_screen_loaded", null, this.source, null, "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r7 r7VarVo5p9AUA = vo5p9AUA();
        if (r7VarVo5p9AUA != null) {
            r7VarVo5p9AUA.vY04b();
        }
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void openPassbook() {
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().openPassBookViaDeepLink(this, null);
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void pv6OM(C7hy1o listener) {
        this.detailsListenr = listener;
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void shareScreen() {
        if (f.dUI84()) {
            f();
        } else {
            VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "P2B", getLocalClassName(), "", new MY3jR());
        }
    }

    public final r7 vo5p9AUA() {
        r7 r7Var = this.viewModel;
        if (r7Var != null) {
            return r7Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void xINpNt2d() {
        vo5p9AUA().cS1hSU().observe(this, new RNKsLmd() { // from class: Y8.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SendMoneyToBankPostTxnActivity.nimiGA(this.njNibPNp, (SanitizedResponseModel) obj);
            }
        });
    }

    public final void xnFvJEz() {
        ConstraintLayout constraintLayout = this.clParentDummyView;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        P2BShimmerFrameLayout p2BShimmerFrameLayout = this.shimmerProgress;
        if (p2BShimmerFrameLayout != null) {
            p2BShimmerFrameLayout.q1ORKN();
        }
        FrameLayout frameLayout = this.fl_deals_fragment;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.fl_bottom_navigation;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
    }

    public final void z4RQA(Activity activity) {
        Dialog dialog;
        try {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = P2BHelper.INSTANCE.getWalletStyleProgressDialog(activity);
            }
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                Boolean boolValueOf = Boolean.valueOf(dialog2.isShowing());
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue() || (dialog = this.mProgressDialog) == null) {
                    return;
                }
                dialog.show();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.J7VuS2H
    public void b(boolean isToShow) {
        if (isToShow) {
            i2VlO();
        } else {
            xnFvJEz();
        }
    }
}
