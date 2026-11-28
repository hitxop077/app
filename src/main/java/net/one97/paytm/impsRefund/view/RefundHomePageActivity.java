package net.one97.paytm.impsRefund.view;

import Rd.LNd998w;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.impsdatamodel.CJRAccountBodyResponse;
import net.one97.paytm.common.entity.impsdatamodel.CJRFetchRefundAccount;
import net.one97.paytm.common.entity.impsdatamodel.CJRRefundAccountDetail;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.impsRefund.view.RefundHomePageActivity;
import net.one97.paytm.pluginupi.common.utils.ItX6BnZf;
import net.one97.paytm.utils.UvR31Td;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0014¢\u0006\u0004\b!\u0010\u0004J%\u0010&\u001a\u00020\u00072\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u00142\u0006\u0010)\u001a\u00020\u001d¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u001d¢\u0006\u0004\b,\u0010 J\r\u0010-\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u0004J/\u00104\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u0010)\u001a\u00020\u001d¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u00072\u0006\u00106\u001a\u000202¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0004J\r\u0010:\u001a\u00020\u0007¢\u0006\u0004\b:\u0010\u0004J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\u0004R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010=R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010=R\u0016\u0010@\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010=R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0016\u0010H\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0016\u0010K\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010M¨\u0006Q"}, d2 = {"Lnet/one97/paytm/impsRefund/view/RefundHomePageActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "LRd/LNd998w;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/common/entity/impsdatamodel/CJRFetchRefundAccount;", "dataModel", "ceTXybVl", "(Lnet/one97/paytm/common/entity/impsdatamodel/CJRFetchRefundAccount;)V", "showSuccessSnackBar", "xINpNt2d", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "wtGiK9b", "(Lcom/paytm/network/model/NetworkCustomError;)V", "", "msg", "zDWsfFRp", "(Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "Landroid/app/Dialog;", "fdmP9GD", "(Landroid/app/Activity;)Landroid/app/Dialog;", "", "doShow", "rjljd6i", "(Z)V", "onDestroy", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/impsdatamodel/CJRRefundAccountDetail;", "Lkotlin/collections/ArrayList;", "dataList", "vo5p9AUA", "(Ljava/util/ArrayList;)V", "assetId", "doAddToStack", "njNibPNp", "(Ljava/lang/String;Z)V", "gmzPK", "c7YX1WU9", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/Fragment;", "fragment", "", "frameId", "ytgMq", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;IZ)V", "color", "setStatusBarColor", "(I)V", "onBackPressed", "qLTwSRg", "unpHX", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTvHeading", "mTvDesc", "mTvKnowMore", "LRd/RFQ3AA8;", "zYD7SXW6", "LRd/RFQ3AA8;", "mPresenter", "Landroid/app/Dialog;", "mProgressDialogNoText", "Z", "mIsUpiBankLoaded", "vskcqLTQ", "I", "mBackStackCount", "pz7TsV", "Ljava/lang/String;", "mBankRefundGtmTitle", "dNE3s", "KEY_BANK_INSTANT_REFUND_TITLE", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefundHomePageActivity extends PaytmActivity implements LNd998w {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final String KEY_BANK_INSTANT_REFUND_TITLE = "bank_instant_refund_title";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean mIsUpiBankLoaded;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTvKnowMore;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView mTvHeading;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mBankRefundGtmTitle;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTvDesc;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int mBackStackCount;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Dialog mProgressDialogNoText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Rd.RFQ3AA8 mPresenter;

    public static final void i2VlO(RefundHomePageActivity refundHomePageActivity, View view) {
        refundHomePageActivity.qLTwSRg();
    }

    public static final void nhkrxQ(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.dismiss();
    }

    public static final void sRtu3PUY(RefundHomePageActivity refundHomePageActivity) {
        if (refundHomePageActivity.mIsUpiBankLoaded && refundHomePageActivity.mBackStackCount > refundHomePageActivity.getSupportFragmentManager().cNOKsX()) {
            refundHomePageActivity.mIsUpiBankLoaded = false;
            Rd.RFQ3AA8 rfq3aa8 = refundHomePageActivity.mPresenter;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                rfq3aa8 = null;
            }
            rfq3aa8.start();
        }
        refundHomePageActivity.mBackStackCount = refundHomePageActivity.getSupportFragmentManager().cNOKsX();
        refundHomePageActivity.unpHX();
    }

    public static final void xnFvJEz(RefundHomePageActivity refundHomePageActivity, View view) {
        refundHomePageActivity.onBackPressed();
    }

    public final void c7YX1WU9() {
        this.mIsUpiBankLoaded = true;
    }

    @Override // Rd.LNd998w
    public void ceTXybVl(CJRFetchRefundAccount dataModel) {
        List<CJRRefundAccountDetail> refundAccounts;
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        if (dataModel.getBody() != null) {
            CJRAccountBodyResponse body = dataModel.getBody();
            if (((body == null || (refundAccounts = body.getRefundAccounts()) == null) ? 0 : refundAccounts.size()) >= 1) {
                List<CJRRefundAccountDetail> refundAccounts2 = dataModel.getBody().getRefundAccounts();
                Intrinsics.checkNotNull(refundAccounts2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.impsdatamodel.CJRRefundAccountDetail>");
                vo5p9AUA((ArrayList) refundAccounts2);
            } else {
                gmzPK(true);
            }
        } else {
            gmzPK(true);
        }
        unpHX();
    }

    public final Dialog fdmP9GD(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.lyt_progress_bar);
            Window window = dialog.getWindow();
            if (window == null) {
                return dialog;
            }
            window.setBackgroundDrawableResource(android.R.color.transparent);
            return dialog;
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public final void gmzPK(boolean doAddToStack) {
        this.mIsUpiBankLoaded = true;
    }

    public final void njNibPNp(String assetId, boolean doAddToStack) {
        ytgMq(getSupportFragmentManager(), AAnYcst.INSTANCE.eszJ2B0a(assetId), R.id.fragment_container, doAddToStack);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().cNOKsX() <= 1) {
            finish();
        }
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_refund_home_page);
        setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.color_f3f7f8));
        this.mBankRefundGtmTitle = GTMLoader.pGHyP().mO2eijT(this.KEY_BANK_INSTANT_REFUND_TITLE);
        this.mTvHeading = (TextView) findViewById(R.id.tv_heading);
        this.mTvDesc = (TextView) findViewById(R.id.tv_sub_heading);
        TextView textView = null;
        if (TextUtils.isEmpty(this.mBankRefundGtmTitle)) {
            TextView textView2 = this.mTvDesc;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvDesc");
                textView2 = null;
            }
            textView2.setText(getString(R.string.refund_bank_refund_desc));
        } else {
            TextView textView3 = this.mTvDesc;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvDesc");
                textView3 = null;
            }
            textView3.setText(this.mBankRefundGtmTitle);
        }
        TextView textView4 = (TextView) findViewById(R.id.tv_know_more);
        this.mTvKnowMore = textView4;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvKnowMore");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: Ud.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RefundHomePageActivity.i2VlO(this.njNibPNp, view);
            }
        });
        Td.RFQ3AA8 rfq3aa8 = new Td.RFQ3AA8(this, Sd.AAnYcst.dUI84.aXYSYCVY(this));
        this.mPresenter = rfq3aa8;
        rfq3aa8.start();
        View viewFindViewById = findViewById(R.id.iv_back_arrow);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: Ud.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RefundHomePageActivity.xnFvJEz(this.njNibPNp, view);
            }
        });
        getSupportFragmentManager().uYRSwDm(new FragmentManager.SFMiYa() { // from class: Ud.AXWzg4r
            @Override // androidx.fragment.app.FragmentManager.SFMiYa
            public final void onBackStackChanged() {
                RefundHomePageActivity.sRtu3PUY(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Rd.RFQ3AA8 rfq3aa8 = this.mPresenter;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            rfq3aa8 = null;
        }
        rfq3aa8.destroy();
    }

    public final void qLTwSRg() {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_refund_know_more, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        ((ImageView) viewInflate.findViewById(R.id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: Ud.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RefundHomePageActivity.nhkrxQ(bottomSheetDialog, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_know_more_1)).setText(getString(R.string.refund_know_more_text_1));
        ((TextView) viewInflate.findViewById(R.id.tv_know_more_2)).setText(getString(R.string.refund_know_more_text_2));
        ((TextView) viewInflate.findViewById(R.id.tv_know_more_3)).setText(getString(R.string.refund_know_more_text_3));
        bottomSheetDialog.show();
    }

    @Override // Rd.LNd998w
    public void rjljd6i(boolean doShow) {
        Dialog dialog;
        Dialog dialog2;
        try {
            if (!doShow) {
                Dialog dialog3 = this.mProgressDialogNoText;
                if (dialog3 == null || dialog3 == null || !dialog3.isShowing() || (dialog = this.mProgressDialogNoText) == null) {
                    return;
                }
                dialog.dismiss();
                return;
            }
            if (this.mProgressDialogNoText == null) {
                this.mProgressDialogNoText = fdmP9GD(this);
            }
            Dialog dialog4 = this.mProgressDialogNoText;
            if (dialog4 != null) {
                if ((dialog4 == null || !dialog4.isShowing()) && (dialog2 = this.mProgressDialogNoText) != null) {
                    dialog2.show();
                }
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void setStatusBarColor(int color) {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            window.addFlags(Integer.MIN_VALUE);
            decorView.setSystemUiVisibility(8192);
            window.setStatusBarColor(color);
        }
    }

    public final void showSuccessSnackBar() {
        ItX6BnZf itX6BnZfZDWsfFRp = ItX6BnZf.aXYSYCVY(this).oZ7qYn(R.layout.layout_refund_snack_bar).osx7Pl0E(ItX6BnZf.RFQ3AA8.SHORT).zPJpxWz(true).zDWsfFRp(findViewById(R.id.main_content));
        itX6BnZfZDWsfFRp.rjljd6i();
        ((TextView) itX6BnZfZDWsfFRp.dUI84().findViewById(R.id.tv_snack_bar_message)).setText(getString(R.string.refund_bank_account_refund_added));
    }

    public final void unpHX() {
        TextView textView = null;
        if (this.mIsUpiBankLoaded) {
            TextView textView2 = this.mTvHeading;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvHeading");
            } else {
                textView = textView2;
            }
            textView.setText(getString(R.string.refund_upi_select_bank_title));
            return;
        }
        TextView textView3 = this.mTvHeading;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvHeading");
        } else {
            textView = textView3;
        }
        textView.setText(getString(R.string.refund_bank_refund));
    }

    public final void vo5p9AUA(ArrayList dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("RefundBankListFragment");
        if (fragmentIQPti == null || !(fragmentIQPti instanceof RFQ3AA8)) {
            ytgMq(getSupportFragmentManager(), RFQ3AA8.INSTANCE.eszJ2B0a(dataList), R.id.fragment_container, false);
        } else {
            ((RFQ3AA8) fragmentIQPti).k5jtefQd(dataList);
        }
    }

    @Override // Rd.LNd998w
    public void wtGiK9b(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (StringsKt.equals("401", error.getMessage(), true)) {
            UvR31Td.uTIfLNK0(this, error, RefundHomePageActivity.class.getName(), null, false);
        } else {
            Lx1jI.iu8f9oI(this, "Error", error.getAlertMessage());
        }
    }

    public final void xINpNt2d() {
        Rd.RFQ3AA8 rfq3aa8 = this.mPresenter;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            rfq3aa8 = null;
        }
        rfq3aa8.aXYSYCVY();
    }

    public final void ytgMq(FragmentManager fragmentManager, Fragment fragment, int frameId, boolean doAddToStack) {
        androidx.fragment.app.UvR31Td uvR31TdRtsRj;
        androidx.fragment.app.UvR31Td uvR31TdELbhX59K;
        androidx.fragment.app.UvR31Td uvR31TdOZ7qYn;
        androidx.fragment.app.UvR31Td uvR31TdRtsRj2;
        androidx.fragment.app.UvR31Td uvR31TdELbhX59K2;
        androidx.fragment.app.UvR31Td uvR31TdOZ7qYn2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (doAddToStack) {
            if (fragmentManager == null || (uvR31TdRtsRj2 = fragmentManager.rtsRj()) == null || (uvR31TdELbhX59K2 = uvR31TdRtsRj2.eLbhX59K(frameId, fragment, fragment.getClass().getSimpleName())) == null || (uvR31TdOZ7qYn2 = uvR31TdELbhX59K2.oZ7qYn(null)) == null) {
                return;
            }
            uvR31TdOZ7qYn2.qLLw0g();
            return;
        }
        if (fragmentManager == null || (uvR31TdRtsRj = fragmentManager.rtsRj()) == null || (uvR31TdELbhX59K = uvR31TdRtsRj.eLbhX59K(frameId, fragment, fragment.getClass().getSimpleName())) == null || (uvR31TdOZ7qYn = uvR31TdELbhX59K.oZ7qYn(null)) == null) {
            return;
        }
        uvR31TdOZ7qYn.qLLw0g();
    }

    @Override // Rd.LNd998w
    public void zDWsfFRp(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (TextUtils.isEmpty(msg)) {
            msg = getString(R.string.something_wrong_try_again);
        }
        Lx1jI.iu8f9oI(this, getString(R.string.error), msg);
    }
}
