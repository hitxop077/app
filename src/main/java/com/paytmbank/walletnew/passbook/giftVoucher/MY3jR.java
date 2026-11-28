package com.paytmbank.walletnew.passbook.giftVoucher;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.F2eIDhA8;
import com.paytmbank.walletnew.GMtmhHQ;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HQRREN;
import com.paytmbank.walletnew.HTkVBZ3;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IXjeG;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.MwFCYRl;
import com.paytmbank.walletnew.NkLCk;
import com.paytmbank.walletnew.OkJT6HP;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.Ws4p0;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u0080\u00012\u00060\u0001j\u0002`\u0002:\u0004\u0081\u0001\u0082\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0004J\r\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0004J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u0004J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0004J\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u0004J)\u0010 \u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00052\u000e\u0010(\u001a\n\u0018\u00010&j\u0004\u0018\u0001`'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J)\u00103\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0018\u0010F\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?R\u0018\u0010G\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010?R\u0018\u0010I\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010?R\u0018\u0010K\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010?R\u0018\u0010M\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010?R\u0018\u0010O\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010?R\u0018\u0010Q\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010?R\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010TR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010TR\u0018\u0010c\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010TR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010\\R\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010?R\u0018\u0010x\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010?R\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0083\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/giftVoucher/MY3jR;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", SFMiYa.CHANNELS_MERCHANT_TYPE, "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "n", "f", "o", "p", "h", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "giftVocherid", "b", "(Ljava/lang/String;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "response", "vskcqLTQ", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "error1", "yFlnvGrD", "(Ljava/lang/Throwable;)V", "Lcom/paytmbank/walletnew/GMtmhHQ;", "request", "Landroid/content/DialogInterface$OnCancelListener;", "cancelListener", "lF33E", "(Lcom/paytmbank/walletnew/GMtmhHQ;Landroid/content/Context;Landroid/content/DialogInterface$OnCancelListener;)V", "Landroid/widget/ImageView;", "njNibPNp", "Landroid/widget/ImageView;", "ivCloseDialog", "Lcom/paytmbank/walletnew/passbook/giftVoucher/MY3jR$AAnYcst;", "vo5p9AUA", "Lcom/paytmbank/walletnew/passbook/giftVoucher/MY3jR$AAnYcst;", "mListener", "Landroid/widget/TextView;", "gmzPK", "Landroid/widget/TextView;", "tvGvExpiryDate", "zYD7SXW6", "tvGvVoucherCode", "xINpNt2d", "tvGvFrom", "fdmP9GD", "tvRecipientName", "tvAmount", "pz7TsV", "tvGiftMessage", "dNE3s", "tvSuccessAmount", "i2VlO", "titleTvConfirm", "zigsCJW", "titleTvFailed", "ca3iT", "titleTvSuccess", "Landroid/widget/LinearLayout;", "bBHqyf", "Landroid/widget/LinearLayout;", "gvFailedLayout", "xnFvJEz", "gvSuccessLayout", "cOkM2", "gvConfirmLayout", "Lcom/airbnb/lottie/LottieAnimationView;", "sRtu3PUY", "Lcom/airbnb/lottie/LottieAnimationView;", "mGvnimationView", "ytgMq", "gvSuccessAnimationAiew", "lw3QOa", "mGvAnimLayout", "qLTwSRg", "gvSuccessAnimLayout", "Landroid/widget/Button;", "kEFka3", "Landroid/widget/Button;", "gvConfirmBtn", "Landroid/widget/RelativeLayout;", "nhkrxQ", "Landroid/widget/RelativeLayout;", "loadingThreedotsView", "gzG2nSGx", "loadingThreedotsLav", "Lcom/paytmbank/walletnew/NkLCk;", "aunfN", "Lcom/paytmbank/walletnew/NkLCk;", "mSubwalletStatusResponseList", "lxTJQA", "Ljava/lang/String;", "gvTitile", "c7YX1WU9", "gvAddedText", "unpHX", "gvFailedLayoutText", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "jac3rpKK", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "mBottomSheetBehaviorCallback", "zQo6G", "()Lkotlin/Unit;", "intentData", "egwiL", "AAnYcst", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends OkJT6HP {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public NkLCk mSubwalletStatusResponseList;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LinearLayout gvFailedLayout;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public TextView gvAddedText;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public LinearLayout gvConfirmLayout;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public TextView titleTvSuccess;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView tvSuccessAmount;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView tvRecipientName;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView tvGvExpiryDate;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public LottieAnimationView loadingThreedotsLav;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView titleTvConfirm;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final BottomSheetBehavior.W7Cnq5 mBottomSheetBehaviorCallback = new LNd998w();

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Button gvConfirmBtn;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public LinearLayout mGvAnimLayout;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String gvTitile;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public RelativeLayout loadingThreedotsView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ImageView ivCloseDialog;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView tvGiftMessage;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LinearLayout gvSuccessAnimLayout;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public LottieAnimationView mGvnimationView;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public TextView gvFailedLayoutText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AAnYcst mListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView tvAmount;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView tvGvFrom;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public LinearLayout gvSuccessLayout;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public LottieAnimationView gvSuccessAnimationAiew;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvGvVoucherCode;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView titleTvFailed;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onConfirm(String str);

        void onDismisDialog();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends BottomSheetBehavior.W7Cnq5 {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DialogInterface.OnShowListener {
        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialog).findViewById(IN53Wicu.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior.from(frameLayout).setState(3);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SKLHgO6 {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            MY3jR.this.yFlnvGrD(pBNetworkCustomError);
        }
    }

    public static final void dxmdhl6(MY3jR mY3jR, DialogInterface dialogInterface) {
        mY3jR.h();
        if (mY3jR.getActivity() == null || mY3jR.requireActivity().isFinishing()) {
            return;
        }
        mY3jR.dismiss();
    }

    private final void m() {
        ImageView imageView = this.ivCloseDialog;
        if (imageView != null) {
            imageView.setColorFilter(GOEop.icon_dark_medium_emphasis);
        }
    }

    public static final void oBgel(MY3jR mY3jR, PBNetworkDataModel pBNetworkDataModel) {
        mY3jR.vskcqLTQ(pBNetworkDataModel);
    }

    public static final void oXxpXY(MY3jR mY3jR, View view) {
        AAnYcst aAnYcst = mY3jR.mListener;
        Intrinsics.checkNotNull(aAnYcst);
        aAnYcst.onDismisDialog();
        mY3jR.dismiss();
    }

    public static final void tGEOvI2(MY3jR mY3jR, View view) {
        String strE;
        NkLCk nkLCk = mY3jR.mSubwalletStatusResponseList;
        if (nkLCk == null || (strE = nkLCk.e()) == null) {
            strE = "";
        }
        mY3jR.b(strE);
    }

    public static final void wPmIc(MY3jR mY3jR, Context context, GMtmhHQ gMtmhHQ, DialogInterface.OnCancelListener onCancelListener, DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.cancel();
        mY3jR.h();
        mY3jR.p();
        if (Lx1jI.eGN7m5(context)) {
            HTkVBZ3.eszJ2B0a(context.getApplicationContext()).aXYSYCVY(gMtmhHQ);
        } else {
            mY3jR.lF33E(gMtmhHQ, context, onCancelListener);
        }
    }

    public final void b(String giftVocherid) {
        String strRjljd6i;
        if (getActivity() == null || requireActivity().isFinishing()) {
            return;
        }
        F2eIDhA8.zDWsfFRp(getContext(), "gift_voucher", "gv_redeem_confirm_clicked", null, null, null, "/passbook/gift-voucher-redeem", "WALLET");
        p();
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("claimGiftCard", AddMoneyGTMConstants.GIFT_VOUCHER_CLAIM);
        if (stringFromGTM == null) {
            stringFromGTM = "";
        }
        String str = stringFromGTM;
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", giftVocherid);
            jSONObject.put("metadata", "Testing");
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", "SALES_TO_USER_CREDIT");
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        MwFCYRl mwFCYRl = new MwFCYRl(str, new HQRREN() { // from class: d9.W7Cnq5
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.oBgel(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        }, new RFQ3AA8(), new Ws4p0(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, MY3jR.class.getName());
        if (Lx1jI.eGN7m5(getActivity())) {
            p();
            HTkVBZ3.eszJ2B0a(getContext()).aXYSYCVY(mwFCYRl);
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                lF33E(mwFCYRl, activity, new DialogInterface.OnCancelListener() { // from class: d9.GU39Hcg
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.dxmdhl6(this.njNibPNp, dialogInterface);
                    }
                });
            }
        }
    }

    public final void f() {
        LinearLayout linearLayout = this.mGvAnimLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        IXjeG.eszJ2B0a.zDWsfFRp(this.mGvnimationView);
    }

    public final void h() {
        Button button = this.gvConfirmBtn;
        Intrinsics.checkNotNull(button);
        button.setVisibility(0);
        RelativeLayout relativeLayout = this.loadingThreedotsView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.loadingThreedotsLav);
    }

    public final void lF33E(final GMtmhHQ request, final Context context, final DialogInterface.OnCancelListener cancelListener) {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
        mY3jR.setTitle(context.getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(context.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(context.getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new DialogInterface.OnClickListener() { // from class: d9.HicDZW
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.wPmIc(this.njNibPNp, context, request, cancelListener, dialogInterface, i10);
            }
        });
        if (cancelListener != null) {
            mY3jR.oZ7qYn(cancelListener);
        }
        mY3jR.uYRSwDm();
    }

    public final void n() {
        LinearLayout linearLayout = this.mGvAnimLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        IXjeG.eszJ2B0a.eszJ2B0a(this.mGvnimationView);
    }

    public final void o() {
        LinearLayout linearLayout = this.gvSuccessAnimLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        IXjeG.eszJ2B0a.aXYSYCVY(this.gvSuccessAnimationAiew);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String strE;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1) {
            NkLCk nkLCk = this.mSubwalletStatusResponseList;
            if (nkLCk == null || (strE = nkLCk.e()) == null) {
                strE = "";
            }
            b(strE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.mListener = (AAnYcst) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement FragmentCommunicator");
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        zQo6G();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new N1vNRFSd());
        return bottomSheetDialog;
    }

    public final void p() {
        Button button = this.gvConfirmBtn;
        Intrinsics.checkNotNull(button);
        button.setVisibility(8);
        RelativeLayout relativeLayout = this.loadingThreedotsView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        IXjeG.eszJ2B0a.eLbhX59K(this.loadingThreedotsLav);
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        TextView textView;
        TextView textView2;
        String strD;
        String strD2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        View viewInflate = View.inflate(getContext(), UpCEL.wallet_pass_gift_voucher_dialog_fragment, null);
        dialog.setContentView(viewInflate);
        String giftVoucherTitleNew = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getActivity());
        String str = "";
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        this.gvTitile = giftVoucherTitleNew;
        this.ivCloseDialog = (ImageView) dialog.findViewById(IN53Wicu.iv_close);
        this.gvConfirmBtn = (Button) dialog.findViewById(IN53Wicu.gvConfirmBtn);
        this.tvGvExpiryDate = (TextView) dialog.findViewById(IN53Wicu.tvGvExpiryDate);
        this.tvGvVoucherCode = (TextView) dialog.findViewById(IN53Wicu.tvGvVoucherCode);
        this.tvGvFrom = (TextView) dialog.findViewById(IN53Wicu.tvGvFrom);
        this.tvRecipientName = (TextView) dialog.findViewById(IN53Wicu.tv_recipient_name);
        this.tvAmount = (TextView) dialog.findViewById(IN53Wicu.tv_amount);
        this.tvGiftMessage = (TextView) dialog.findViewById(IN53Wicu.tv_gift_message);
        this.gvAddedText = (TextView) dialog.findViewById(IN53Wicu.gvAddedText);
        this.tvSuccessAmount = (TextView) dialog.findViewById(IN53Wicu.tvSuccessAmount);
        this.titleTvConfirm = (TextView) dialog.findViewById(IN53Wicu.title_tv_confirm);
        if (TextUtils.isEmpty(this.gvTitile)) {
            this.gvTitile = "";
        }
        TextView textView3 = this.titleTvConfirm;
        if (textView3 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(KOcix7AQ.wallet_passbook_gv_redeem_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{this.gvTitile}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView3.setText(str2);
        }
        TextView textView4 = this.gvAddedText;
        if (textView4 != null) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getString(KOcix7AQ.wallet_passbook_gv_added);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str3 = String.format(string2, Arrays.copyOf(new Object[]{this.gvTitile}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView4.setText(str3);
        }
        TextView textView5 = (TextView) dialog.findViewById(IN53Wicu.title_tv_failed);
        this.titleTvFailed = textView5;
        if (textView5 != null) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String string3 = getString(KOcix7AQ.wallet_passbook_gv_failed);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str4 = String.format(string3, Arrays.copyOf(new Object[]{this.gvTitile}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView5.setText(str4);
        }
        TextView textView6 = (TextView) dialog.findViewById(IN53Wicu.title_tv_success);
        this.titleTvSuccess = textView6;
        if (textView6 != null) {
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String string4 = getString(KOcix7AQ.wallet_passbook_gv_success);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String str5 = String.format(string4, Arrays.copyOf(new Object[]{this.gvTitile}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textView6.setText(str5);
        }
        TextView textView7 = (TextView) dialog.findViewById(IN53Wicu.gvFailedLayoutText);
        this.gvFailedLayoutText = textView7;
        if (textView7 != null) {
            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
            String string5 = getString(KOcix7AQ.wallet_passbook_gv_fail_status);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String str6 = this.gvTitile;
            String str7 = String.format(string5, Arrays.copyOf(new Object[]{str6, str6}, 2));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            textView7.setText(str7);
        }
        this.mGvnimationView = (LottieAnimationView) dialog.findViewById(IN53Wicu.gv_animation_view);
        this.mGvAnimLayout = (LinearLayout) dialog.findViewById(IN53Wicu.gv_anim_layout);
        this.gvSuccessAnimationAiew = (LottieAnimationView) dialog.findViewById(IN53Wicu.gv_success_animation_view);
        this.gvSuccessAnimLayout = (LinearLayout) dialog.findViewById(IN53Wicu.gv_success_anim_layout);
        this.gvFailedLayout = (LinearLayout) dialog.findViewById(IN53Wicu.gvFailedLayout);
        this.gvSuccessLayout = (LinearLayout) dialog.findViewById(IN53Wicu.gvSuccessLayout);
        this.gvConfirmLayout = (LinearLayout) dialog.findViewById(IN53Wicu.gvConfirmLayout);
        this.loadingThreedotsView = (RelativeLayout) dialog.findViewById(IN53Wicu.loading_threedots_view);
        this.loadingThreedotsLav = (LottieAnimationView) dialog.findViewById(IN53Wicu.loading_threedots_lav);
        ImageView imageView = this.ivCloseDialog;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: d9.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.oXxpXY(this.njNibPNp, view);
                }
            });
        }
        try {
            Object parent = viewInflate.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundColor(getResources().getColor(R.color.transparent));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        Button button = this.gvConfirmBtn;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: d9.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.passbook.giftVoucher.MY3jR.tGEOvI2(this.njNibPNp, view);
                }
            });
        }
        try {
            String strUeK9oLv = Lx1jI.ueK9oLv(getActivity());
            NkLCk nkLCk = this.mSubwalletStatusResponseList;
            String strB = nkLCk != null ? nkLCk.b() : null;
            NkLCk nkLCk2 = this.mSubwalletStatusResponseList;
            String strC = nkLCk2 != null ? nkLCk2.c() : null;
            if (!TextUtils.isEmpty(strB)) {
                TextView textView8 = this.tvGvFrom;
                if (textView8 != null) {
                    StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                    String string6 = getString(KOcix7AQ.wallet_passbook_gv_from);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String str8 = String.format(string6, Arrays.copyOf(new Object[]{strB}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    textView8.setText(str8);
                }
            } else if (!TextUtils.isEmpty(strC) && (textView = this.tvGvFrom) != null) {
                StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                String string7 = getString(KOcix7AQ.wallet_passbook_gv_from);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String str9 = String.format(string7, Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                textView.setText(str9);
            }
            if (TextUtils.isEmpty(strUeK9oLv)) {
                TextView textView9 = this.tvRecipientName;
                if (textView9 != null) {
                    textView9.setText(Lx1jI.jQ1un5PA(getActivity()));
                }
            } else {
                TextView textView10 = this.tvRecipientName;
                if (textView10 != null) {
                    textView10.setText(strUeK9oLv);
                }
            }
            String string8 = getString(KOcix7AQ.wallet_passbook_wallet_rs);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            NkLCk nkLCk3 = this.mSubwalletStatusResponseList;
            if (!TextUtils.isEmpty(nkLCk3 != null ? nkLCk3.d() : null)) {
                NkLCk nkLCk4 = this.mSubwalletStatusResponseList;
                DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY((nkLCk4 == null || (strD2 = nkLCk4.d()) == null) ? 0.0d : Double.parseDouble(strD2)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                NkLCk nkLCk5 = this.mSubwalletStatusResponseList;
                String str10 = decimalFormat.format((nkLCk5 == null || (strD = nkLCk5.d()) == null) ? null : Double.valueOf(Double.parseDouble(strD)));
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                string8 = String.format(string8, Arrays.copyOf(new Object[]{str10}, 1));
                Intrinsics.checkNotNullExpressionValue(string8, "format(...)");
                TextView textView11 = this.tvAmount;
                if (textView11 != null) {
                    textView11.setText(string8);
                }
            }
            String strAx4dV = Lx1jI.ax4dV(getActivity());
            if (!TextUtils.isEmpty(strAx4dV)) {
                String giftVoucherTitleNew2 = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getActivity());
                if (giftVoucherTitleNew2 != null) {
                    str = giftVoucherTitleNew2;
                }
                TextView textView12 = this.tvGiftMessage;
                if (textView12 != null) {
                    StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                    String string9 = getString(KOcix7AQ.wallet_passbook_gv_message);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    String str11 = String.format(string9, Arrays.copyOf(new Object[]{strAx4dV, str}, 2));
                    Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                    textView12.setText(str11);
                }
                if (TextUtils.isEmpty(strAx4dV)) {
                    TextView textView13 = this.tvGiftMessage;
                    if (textView13 != null) {
                        textView13.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_message), Lx1jI.jQ1un5PA(getActivity()), str));
                    }
                } else {
                    TextView textView14 = this.tvGiftMessage;
                    if (textView14 != null) {
                        StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
                        String string10 = getString(KOcix7AQ.wallet_passbook_gv_message);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        String str12 = String.format(string10, Arrays.copyOf(new Object[]{strAx4dV, str}, 2));
                        Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                        textView14.setText(str12);
                    }
                }
            }
            NkLCk nkLCk6 = this.mSubwalletStatusResponseList;
            String strA = nkLCk6 != null ? nkLCk6.a() : null;
            NkLCk nkLCk7 = this.mSubwalletStatusResponseList;
            String strD3 = nkLCk7 != null ? nkLCk7.d() : null;
            if (!TextUtils.isEmpty(strA) && (textView2 = this.tvGvExpiryDate) != null) {
                StringCompanionObject stringCompanionObject11 = StringCompanionObject.INSTANCE;
                String string11 = getString(KOcix7AQ.wallet_passbook_gv_expiry);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                String str13 = String.format(string11, Arrays.copyOf(new Object[]{F2eIDhA8.eLbhX59K("dd-MM-yyyy", "dd MMM yyyy", strA)}, 1));
                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                textView2.setText(str13);
            }
            if (!TextUtils.isEmpty(strD3)) {
                String str14 = new DecimalFormat(F2eIDhA8.aXYSYCVY(strD3 != null ? Double.parseDouble(strD3) : 0.0d), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(strD3 != null ? Double.valueOf(Double.parseDouble(strD3)) : null);
                Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                StringCompanionObject stringCompanionObject12 = StringCompanionObject.INSTANCE;
                String str15 = String.format(string8, Arrays.copyOf(new Object[]{str14}, 1));
                Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                TextView textView15 = this.tvSuccessAmount;
                if (textView15 != null) {
                    textView15.setText(str15);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m();
        n();
    }

    public final void vskcqLTQ(PBNetworkDataModel response) {
        TextView textView;
        if (getActivity() == null || requireActivity().isFinishing() || !(response instanceof Ws4p0)) {
            return;
        }
        Ws4p0 ws4p0 = (Ws4p0) response;
        if (StringsKt.equals(ws4p0.a(), "SUCCESS", true)) {
            LinearLayout linearLayout = this.gvSuccessLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.gvConfirmLayout;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            TextView textView2 = this.titleTvFailed;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.titleTvConfirm;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.titleTvSuccess;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            f();
            o();
            AAnYcst aAnYcst = this.mListener;
            Intrinsics.checkNotNull(aAnYcst);
            NkLCk nkLCk = this.mSubwalletStatusResponseList;
            aAnYcst.onConfirm(nkLCk != null ? nkLCk.e() : null);
            return;
        }
        if (!StringsKt.equals(ws4p0.a(), "FAILURE", true)) {
            String string = getString(KOcix7AQ.wallet_passbook_failed_to_load_transaction_detail);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (!IJQvNt.aXYSYCVY(ws4p0.b()) && (string = ws4p0.b()) == null) {
                string = "";
            }
            Toast.makeText(getActivity(), string, 0).show();
            return;
        }
        TextView textView5 = this.titleTvFailed;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.gvFailedLayout;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        LinearLayout linearLayout4 = this.gvConfirmLayout;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        TextView textView6 = this.titleTvConfirm;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        if (!TextUtils.isEmpty(ws4p0.b()) && (textView = this.gvFailedLayoutText) != null) {
            textView.setText(ws4p0.b());
        }
        f();
    }

    public final void yFlnvGrD(Throwable error1) {
        if (getActivity() == null || requireActivity().isFinishing()) {
            return;
        }
        h();
        LiQxZ8.eszJ2B0a.eLbhX59K(getActivity(), error1, GiftVoucherRedeemActivity.class.getName());
    }

    public final Unit zQo6G() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("subwallet_data");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.SubwalletStatusResponseList");
            this.mSubwalletStatusResponseList = (NkLCk) serializable;
        }
        return Unit.INSTANCE;
    }
}
