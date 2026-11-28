package Yh;

import Mj.UpiSinglePspBankAccount;
import android.animation.Animator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.VVpVRy;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.upipassbook.UpiPassbookActivity;
import net.one97.paytm.passbook.upipassbook.viewmodel.UpiPassbookSharedViewModel;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CWlPQz9u;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.v2.home.ui.PassbookHomeActivityV2;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001kB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\tJ7\u0010\u0014\u001a\u00020\u00042&\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J9\u0010\u001b\u001a\u00020\u00042(\b\u0002\u0010\u001a\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u0019\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020-2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0002072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u0003J)\u0010?\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010JR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010FR\u0016\u0010\\\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010FR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010i\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006l"}, d2 = {"LYh/XbU7b;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "", "oTNo2", "", "dim", "bbm3Ae8Q", "(Z)V", "show", SDKConstants.CTA_ID_CHECK_BALANCE, "l67YuttP", "(ZZ)V", "rVUZ0kT", "Ljava/util/HashMap;", "", "LLg/MY3jR;", "Lkotlin/collections/HashMap;", "hashMap", "y2LsG", "(Ljava/util/HashMap;)V", "verQq", "wfoNLtWI", "zHXKq7", "bPMWP", "balanceMap", "iQdQxA", p524r4.HicDZW.KEY_ACC_REF_ID, "b2Rm3GCi", "(Ljava/lang/String;Z)V", "", "strId", "k5jtefQd", "(I)V", "cHqesYC", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStop", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "njNibPNp", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mainConstraintLayout", "vo5p9AUA", "Z", "pinScreenShownState", "Landroidx/constraintlayout/widget/Group;", "gmzPK", "Landroidx/constraintlayout/widget/Group;", "loaderContainerGroup", "", "zYD7SXW6", "J", "initialLoaderDelayDuration", "xINpNt2d", "initialLoaderContainerGroup", "Lcom/airbnb/lottie/LottieAnimationView;", "fdmP9GD", "Lcom/airbnb/lottie/LottieAnimationView;", "initailLottieAnimationLoader", "vskcqLTQ", "lottieAnimationLoader", "pz7TsV", "initialLoaderShowingState", "dNE3s", "I", "fetchBalanceEducationDisplayCount", "LYh/Bv3FS;", "i2VlO", "LYh/Bv3FS;", "passbookUpiFetchBalance", "zigsCJW", "educationPopupState", "LMj/AXWzg4r;", "ca3iT", "LMj/AXWzg4r;", "bankAccountData", "bBHqyf", "Ljava/lang/String;", "screenName", "xnFvJEz", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends net.one97.paytm.passbook.base.RFQ3AA8 {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public UpiSinglePspBankAccount bankAccountData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LottieAnimationView initailLottieAnimationLoader;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Group loaderContainerGroup;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Bv3FS passbookUpiFetchBalance;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ConstraintLayout mainConstraintLayout;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean pinScreenShownState;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView lottieAnimationLoader;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Group initialLoaderContainerGroup;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean educationPopupState;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public long initialLoaderDelayDuration = 500;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean initialLoaderShowingState = true;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int fetchBalanceEducationDisplayCount = 1;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String screenName = "/passbook_checkbalance_bottomsheet";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Animator.AnimatorListener {
        public final /* synthetic */ HashMap aXYSYCVY;

        public AAnYcst(HashMap map) {
            this.aXYSYCVY = map;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            XbU7b.this.iQdQxA(this.aXYSYCVY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: Yh.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager, String accRefId, boolean z10, boolean z11, String str) {
            Dialog dialog;
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(accRefId, "accRefId");
            if (fragmentManager.ixFdeR() || fragmentManager.tV9jQB5()) {
                return;
            }
            Fragment fragmentIQPti = fragmentManager.iQPti("PassbookCheckBalance");
            VVpVRy vVpVRy = fragmentIQPti instanceof VVpVRy ? (VVpVRy) fragmentIQPti : null;
            if (vVpVRy == null || !vVpVRy.isAdded() || (dialog = vVpVRy.getDialog()) == null || !dialog.isShowing()) {
                if (vVpVRy != null) {
                    vVpVRy.dismissAllowingStateLoss();
                }
                XbU7b xbU7b = new XbU7b();
                Bundle bundle = new Bundle();
                bundle.putString(p524r4.HicDZW.KEY_ACC_REF_ID, accRefId);
                bundle.putBoolean(SDKConstants.CTA_ID_CHECK_BALANCE, z10);
                bundle.putBoolean(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, z11);
                bundle.putString("screenName", str);
                xbU7b.setArguments(bundle);
                xbU7b.show(fragmentManager, "PassbookCheckBalance");
            }
        }

        public Companion() {
        }
    }

    public static final void aDAs2Wj(XbU7b xbU7b, boolean z10) {
        TextView textView;
        if (xbU7b.isAdded() && xbU7b.initialLoaderShowingState) {
            xbU7b.rVUZ0kT(false);
            Group group = xbU7b.initialLoaderContainerGroup;
            if (group != null) {
                NUIvmoc.eImdmIyv(group, false, 1, null);
            }
            if (z10) {
                xbU7b.k5jtefQd(Gyx10a.passbook_initiating_check_balance);
            } else {
                int i10 = Gyx10a.passbook_please_wait;
                xbU7b.k5jtefQd(i10);
                View view = xbU7b.getView();
                if (view != null && (textView = (TextView) view.findViewById(U080F.bank_progress_title)) != null) {
                    textView.setText(xbU7b.getString(i10));
                }
            }
            LottieAnimationView lottieAnimationView = xbU7b.initailLottieAnimationLoader;
            if (lottieAnimationView != null) {
                lottieAnimationView.resumeAnimation();
            }
            xbU7b.bbm3Ae8Q(true);
            CuakH3s9.eszJ2B0a.eszJ2B0a(xbU7b.getActivity(), "upi_pb_check_balance", "initial_loader", null, null, xbU7b.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        }
    }

    public static /* synthetic */ void dtqdTx(XbU7b xbU7b, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        xbU7b.l67YuttP(z10, z11);
    }

    public static final void eLTtT(XbU7b xbU7b, View view) {
        xbU7b.dismiss();
    }

    public static final void egPsQi(XbU7b xbU7b, View view) {
        xbU7b.dismiss();
    }

    public static /* synthetic */ void ii763sXT(XbU7b xbU7b, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = null;
        }
        xbU7b.iQdQxA(map);
    }

    public static final void ujRx4Hw0(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    public static final void xUx1Ru(XbU7b xbU7b, View view, View view2) {
        Group group;
        xbU7b.cHqesYC();
        dtqdTx(xbU7b, true, false, 2, null);
        if (view != null && (group = (Group) view.findViewById(U080F.group_education_popup)) != null) {
            NUIvmoc.jAM6dcNA(group);
        }
        xbU7b.bPMWP();
        CuakH3s9.eszJ2B0a.eszJ2B0a(xbU7b.getActivity(), "upi_pb_check_balance", "education_popup", CollectionsKt.arrayListOf(SDKConstants.KEY_PROCEED), null, xbU7b.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        xbU7b.educationPopupState = false;
    }

    public final void b2Rm3GCi(String accRefId, boolean checkBalance) {
        Bv3FS bv3FS = new Bv3FS(new RFQ3AA8(checkBalance), (UpiPassbookSharedViewModel) new KpPYc30(this).eszJ2B0a(UpiPassbookSharedViewModel.class), this.screenName);
        this.passbookUpiFetchBalance = bv3FS;
        bv3FS.uYRSwDm(accRefId);
    }

    public final void bPMWP() {
        Bv3FS bv3FS;
        if (this.bankAccountData != null && (bv3FS = this.passbookUpiFetchBalance) != null) {
            bv3FS.dUI84();
        }
        CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), "upi_pb_check_balance", "balance_requested", CollectionsKt.arrayListOf("Started"), null, this.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void bbm3Ae8Q(boolean dim) {
        Window window;
        Window window2;
        if (dim) {
            Dialog dialog = getDialog();
            if (dialog == null || (window2 = dialog.getWindow()) == null) {
                return;
            }
            window2.addFlags(2);
            return;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.clearFlags(2);
    }

    public final void cHqesYC() {
        C6.AAnYcst aAnYcstEszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.eTQUrp("checkBalanceEducationDisplayCount", aAnYcstEszJ2B0a.rJCQt16("checkBalanceEducationDisplayCount", 0, true) + 1, true);
        }
    }

    public final void iQdQxA(HashMap balanceMap) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        this.initialLoaderShowingState = false;
        FragmentActivity activity = getActivity();
        if (activity != null && (upiSinglePspBankAccount = this.bankAccountData) != null) {
            UpiPassbookActivity.Companion companion = UpiPassbookActivity.INSTANCE;
            Bundle arguments = getArguments();
            companion.eszJ2B0a(activity, upiSinglePspBankAccount, balanceMap, arguments != null ? Boolean.valueOf(arguments.getBoolean(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK)) : null);
        }
        CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), "upi_pb_check_balance", "upi_passbook_opened", null, null, "/upi_passbook", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        dismissAllowingStateLoss();
    }

    public final void k5jtefQd(int strId) {
        String string;
        ConstraintLayout constraintLayout = this.mainConstraintLayout;
        if (constraintLayout != null) {
            try {
                string = getString(strId);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                string = "";
            }
            constraintLayout.setContentDescription(string);
        }
    }

    public final void l67YuttP(boolean show, final boolean checkBalance) {
        if (show && this.initialLoaderDelayDuration >= 0) {
            this.initialLoaderShowingState = true;
            Group group = this.initialLoaderContainerGroup;
            if (group != null) {
                group.postDelayed(new Runnable() { // from class: Yh.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        XbU7b.aDAs2Wj(this.njNibPNp, checkBalance);
                    }
                }, this.initialLoaderDelayDuration);
                return;
            }
            return;
        }
        this.initialLoaderShowingState = false;
        Group group2 = this.initialLoaderContainerGroup;
        if (group2 != null) {
            NUIvmoc.jAM6dcNA(group2);
        }
        LottieAnimationView lottieAnimationView = this.initailLottieAnimationLoader;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    public final void oTNo2() {
        Group group;
        View view;
        TextView textView;
        String string;
        this.educationPopupState = true;
        dtqdTx(this, false, false, 2, null);
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.bankAccountData;
        if (upiSinglePspBankAccount != null && (view = getView()) != null && (textView = (TextView) view.findViewById(U080F.tv_cb_desc)) != null) {
            String str = "";
            textView.setText(getString(Gyx10a.passbook_cb_shortcut_desc, upiSinglePspBankAccount.getBank(), "", upiSinglePspBankAccount.getDisplayAccountNumber()));
            net.one97.paytm.passbook.utility.AAnYcst aAnYcst = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a;
            CharSequence text = textView.getText();
            if (text != null && (string = text.toString()) != null) {
                str = string;
            }
            textView.setContentDescription(aAnYcst.zDWsfFRp(str));
        }
        View view2 = getView();
        if (view2 != null && (group = (Group) view2.findViewById(U080F.group_education_popup)) != null) {
            NUIvmoc.eImdmIyv(group, false, 1, null);
        }
        k5jtefQd(Gyx10a.passbook_talkback_education_banner);
        bbm3Ae8Q(true);
        CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), "upi_pb_check_balance", "education_popup", CollectionsKt.arrayListOf("Displayed"), null, this.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        this.initialLoaderDelayDuration = gTMLoader.pGHyP();
        this.fetchBalanceEducationDisplayCount = gTMLoader.wZvYQ();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Yh.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                XbU7b.ujRx4Hw0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(VI3TfJlk.layout_upi_checkbalance, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.educationPopupState) {
            CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), "upi_pb_check_balance", "education_popup", CollectionsKt.arrayListOf("Dismissed"), null, this.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        }
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        bbm3Ae8Q(false);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.pinScreenShownState = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mainConstraintLayout = (ConstraintLayout) view.findViewById(U080F.pb_cb_container);
        this.loaderContainerGroup = (Group) view.findViewById(U080F.group_loading);
        this.lottieAnimationLoader = (LottieAnimationView) view.findViewById(U080F.cb_loader);
        this.initialLoaderContainerGroup = (Group) view.findViewById(U080F.group_progress_bank_find);
        this.initailLottieAnimationLoader = (LottieAnimationView) view.findViewById(U080F.progress_bank_find);
        Bundle arguments = getArguments();
        if (arguments != null && (string2 = arguments.getString("screenName")) != null && string2.length() != 0) {
            this.screenName = string2;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString(p524r4.HicDZW.KEY_ACC_REF_ID)) == null) {
            wfoNLtWI();
        } else {
            Bundle arguments3 = getArguments();
            boolean z10 = arguments3 != null ? arguments3.getBoolean(SDKConstants.CTA_ID_CHECK_BALANCE, false) : false;
            l67YuttP(true, z10);
            b2Rm3GCi(string, z10);
        }
        ImageView imageView = (ImageView) view.findViewById(U080F.iv_close);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: Yh.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XbU7b.egPsQi(this.njNibPNp, view2);
                }
            });
        }
        ImageView imageView2 = (ImageView) view.findViewById(U080F.iv_close_bank_progress);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: Yh.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XbU7b.eLTtT(this.njNibPNp, view2);
                }
            });
        }
        TextView textView = (TextView) view.findViewById(U080F.btn_proceed);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: Yh.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XbU7b.xUx1Ru(this.njNibPNp, view, view2);
                }
            });
        }
    }

    public final void rVUZ0kT(boolean show) {
        if (!show) {
            Group group = this.loaderContainerGroup;
            if (group != null) {
                NUIvmoc.jAM6dcNA(group);
            }
            LottieAnimationView lottieAnimationView = this.lottieAnimationLoader;
            if (lottieAnimationView != null) {
                lottieAnimationView.pauseAnimation();
                return;
            }
            return;
        }
        dtqdTx(this, false, false, 2, null);
        Group group2 = this.loaderContainerGroup;
        if (group2 != null) {
            NUIvmoc.eImdmIyv(group2, false, 1, null);
        }
        k5jtefQd(Gyx10a.passbook_fetching_balance);
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationLoader;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.resumeAnimation();
        }
        bbm3Ae8Q(true);
    }

    public final void verQq() {
        Group group;
        dtqdTx(this, false, false, 2, null);
        rVUZ0kT(false);
        View view = getView();
        if (view != null && (group = (Group) view.findViewById(U080F.group_education_popup)) != null) {
            NUIvmoc.jAM6dcNA(group);
        }
        this.educationPopupState = false;
    }

    public final void wfoNLtWI() {
        this.initialLoaderShowingState = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) PassbookHomeActivityV2.class);
            intent.setFlags(335544320);
            startActivity(intent);
            dismissAllowingStateLoss();
        }
    }

    public final void y2LsG(HashMap hashMap) {
        Group group = this.loaderContainerGroup;
        if (group != null) {
            NUIvmoc.eImdmIyv(group, false, 1, null);
        }
        LottieAnimationView lottieAnimationView = this.lottieAnimationLoader;
        if (lottieAnimationView != null) {
            lottieAnimationView.loop(false);
        }
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationLoader;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("pb_cb_success.lottie");
        }
        LottieAnimationView lottieAnimationView3 = this.lottieAnimationLoader;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
        LottieAnimationView lottieAnimationView4 = this.lottieAnimationLoader;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.addAnimatorListener(new AAnYcst(hashMap));
        }
        CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), "upi_pb_check_balance", "balance_requested", CollectionsKt.arrayListOf("Success"), null, this.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void zHXKq7() {
        if (CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).rJCQt16("checkBalanceEducationDisplayCount", 0, true) < this.fetchBalanceEducationDisplayCount) {
            oTNo2();
        } else {
            bPMWP();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Bv3FS.MY3jR {
        public final /* synthetic */ boolean aXYSYCVY;

        public RFQ3AA8(boolean z10) {
            this.aXYSYCVY = z10;
        }

        @Override // Yh.Bv3FS.MY3jR
        public void aXYSYCVY(UpiSinglePspBankAccount upiSinglePspBankAccount) {
            if (upiSinglePspBankAccount == null) {
                XbU7b.this.wfoNLtWI();
                CuakH3s9.eszJ2B0a.eszJ2B0a(XbU7b.this.getActivity(), "upi_pb_check_balance", "bank_not_found", null, null, XbU7b.this.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
            } else if (XbU7b.this.passbookUpiFetchBalance != null) {
                XbU7b.this.bankAccountData = upiSinglePspBankAccount;
                if (this.aXYSYCVY) {
                    XbU7b.this.zHXKq7();
                } else {
                    XbU7b.ii763sXT(XbU7b.this, null, 1, null);
                }
            }
        }

        @Override // Yh.Bv3FS.MY3jR
        public void eLbhX59K(HashMap map) {
            String message;
            if (map != null) {
                UpiSinglePspBankAccount upiSinglePspBankAccount = XbU7b.this.bankAccountData;
                Lg.MY3jR mY3jR = (Lg.MY3jR) map.get(upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getDerivedAccRefId() : null);
                if (mY3jR != null) {
                    XbU7b xbU7b = XbU7b.this;
                    String availableBalance = mY3jR.getAvailableBalance();
                    if (availableBalance == null || availableBalance.length() == 0) {
                        if (!mY3jR.isLoading() && (message = mY3jR.getMessage()) != null && message.length() != 0) {
                            CuakH3s9.eszJ2B0a.eszJ2B0a(xbU7b.getActivity(), "upi_pb_check_balance", "balance_requested", CollectionsKt.arrayListOf("Failure", mY3jR.getMessage()), null, xbU7b.screenName, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
                        }
                        if (StringsKt.equals(CJRConstants.ERROR_CB_BACK_PRESSED, mY3jR.getErrorConstant(), true)) {
                            xbU7b.dismissAllowingStateLoss();
                        } else if (StringsKt.equals(CJRConstants.ERROR_CB_PIN_POPUP_SHOWN, mY3jR.getErrorConstant(), true)) {
                            xbU7b.verQq();
                        }
                    } else {
                        try {
                            XbU7b.dtqdTx(xbU7b, false, false, 2, null);
                            xbU7b.y2LsG(map);
                        } catch (Exception e10) {
                            Ac.HicDZW.zDWsfFRp(e10);
                            xbU7b.iQdQxA(map);
                        }
                    }
                    if (!mY3jR.isLoading()) {
                        xbU7b.initialLoaderShowingState = false;
                    } else if (!xbU7b.pinScreenShownState) {
                        XbU7b.dtqdTx(xbU7b, true, false, 2, null);
                    } else {
                        xbU7b.initialLoaderShowingState = false;
                        xbU7b.rVUZ0kT(true);
                    }
                }
            }
        }

        @Override // Yh.Bv3FS.MY3jR
        public FragmentActivity getContainerActivity() {
            return XbU7b.this.getActivity();
        }

        @Override // Yh.Bv3FS.MY3jR
        public RkdvoZ zDWsfFRp() {
            return XbU7b.this;
        }

        @Override // Yh.Bv3FS.MY3jR
        public void eszJ2B0a(ArrayList arrayList) {
        }

        @Override // Yh.Bv3FS.MY3jR
        public void ivfTYNl(boolean z10) {
        }
    }
}
