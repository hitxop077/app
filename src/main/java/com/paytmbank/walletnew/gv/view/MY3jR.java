package com.paytmbank.walletnew.gv.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HKw5x78;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.JnqQe;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.OkJT6HP;
import com.paytmbank.walletnew.Qhv76;
import com.paytmbank.walletnew.STpyeugG;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.XlD7V;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import g13xi.W7Cnq5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0001iB\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005BE\b\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0004\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b*\u0010(J\u0019\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u00101J#\u00103\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b3\u00101J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010\u0005J\u0017\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001dH\u0017¢\u0006\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010ER\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010NR\u0018\u0010U\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010NR\u0018\u0010W\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010NR\u0018\u0010Y\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010NR\u0016\u0010\\\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lcom/paytmbank/walletnew/gv/view/MY3jR;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "Lcom/paytmbank/walletnew/HKw5x78;", "<init>", "()V", "", "senderName", "receiverName", "amount", SFMiYa.AUTOMATIC_EXPIRY_DATE, SFMiYa.CONTACT_MSG, "", "isSelf", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "f", "d", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytmbank/walletnew/gv/view/MY3jR$MY3jR;", "listner", "wPmIc", "(Lcom/paytmbank/walletnew/gv/view/MY3jR$MY3jR;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "getAmount", "()D", "getMobileNumber", "()Ljava/lang/String;", "getGiftMessage", "getReceiverName", "errorMessage", "onPaymentCombinationError", "(Ljava/lang/String;)V", "displayName", "phoneNumber", "onPaymentCombinationSuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "errorCode", "onWalletLimitFailure", "onWalletLimitSuccess", "showSessionTimeOut", "doShow", "showLoader", "(Z)V", "dialog", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/widget/ImageView;", "njNibPNp", "Landroid/widget/ImageView;", "ivCloseDialog", "vo5p9AUA", "Lcom/paytmbank/walletnew/gv/view/MY3jR$MY3jR;", "mListener", "gmzPK", "Ljava/lang/String;", "zYD7SXW6", "xINpNt2d", "fdmP9GD", "vskcqLTQ", "pz7TsV", "Ljava/lang/Boolean;", "Landroid/widget/TextView;", "dNE3s", "Landroid/widget/TextView;", "mReciepentName", "i2VlO", "mSenderName", "zigsCJW", "mAmount", "ca3iT", "mExpiryDate", "bBHqyf", "mProceed", "xnFvJEz", "mMessage", "cOkM2", "Z", "mIsNumberVerified", "Lcom/paytmbank/walletnew/Qhv76;", "sRtu3PUY", "Lcom/paytmbank/walletnew/Qhv76;", "mPresenter", "Lcom/paytmbank/walletnew/XlD7V;", "ytgMq", "Lcom/paytmbank/walletnew/XlD7V;", "mCustomWalletLoaderDialog", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "lw3QOa", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "mBottomSheetBehaviorCallback", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends OkJT6HP implements HKw5x78 {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView mProceed;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean mIsNumberVerified;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public TextView mExpiryDate;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mReciepentName;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String expiryDate;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String senderName;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView mSenderName;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final BottomSheetBehavior.W7Cnq5 mBottomSheetBehaviorCallback = new AAnYcst();

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ImageView ivCloseDialog;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Boolean isSelf;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Qhv76 mPresenter;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public InterfaceC1291MY3jR mListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String contact;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String amount;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView mMessage;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public XlD7V mCustomWalletLoaderDialog;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String receiverName;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mAmount;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BottomSheetBehavior.W7Cnq5 {
        public AAnYcst() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 5) {
                MY3jR.this.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.gv.view.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1291MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements View.OnClickListener {
        public final /* synthetic */ CJRAddMoneyHelper njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        public N1vNRFSd(CJRAddMoneyHelper cJRAddMoneyHelper, MY3jR mY3jR) {
            this.njNibPNp = cJRAddMoneyHelper;
            this.vo5p9AUA = mY3jR;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            CJRAddMoneyHelper cJRAddMoneyHelper = this.njNibPNp;
            if (cJRAddMoneyHelper != null) {
                cJRAddMoneyHelper.isProceedButtonClicked = true;
            }
            if (!Lx1jI.eGN7m5(this.vo5p9AUA.getActivity())) {
                this.vo5p9AUA.f();
                return;
            }
            if (TextUtils.isEmpty(this.vo5p9AUA.amount)) {
                Toast.makeText(this.vo5p9AUA.getContext(), this.vo5p9AUA.getString(KOcix7AQ.some_went_wrong), 0).show();
                return;
            }
            String str = this.vo5p9AUA.amount;
            Intrinsics.checkNotNull(str);
            String strReplace$default = StringsKt.replace$default(str, ",", "", false, 4, (Object) null);
            Qhv76 qhv76 = this.vo5p9AUA.mPresenter;
            Intrinsics.checkNotNull(qhv76);
            double d10 = Double.parseDouble(strReplace$default);
            String str2 = this.vo5p9AUA.contact;
            Boolean bool = this.vo5p9AUA.isSelf;
            Intrinsics.checkNotNull(bool);
            qhv76.ivfTYNl(d10, str2, bool.booleanValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements DialogInterface.OnShowListener {
        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialog).findViewById(W7Cnq5.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior.from(frameLayout).setState(3);
            }
        }
    }

    public MY3jR() {
    }

    public static final void dxmdhl6(MY3jR mY3jR, View view) {
        mY3jR.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        final JmXmcSi jmXmcSi = new JmXmcSi(getActivity());
        jmXmcSi.setTitle(getResources().getString(KOcix7AQ.no_connection));
        jmXmcSi.zDWsfFRp(getResources().getString(KOcix7AQ.no_internet));
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.walletnew.gv.view.MY3jR.yhZm6(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    public static final void oBgel(JmXmcSi jmXmcSi, MY3jR mY3jR, View view) {
        jmXmcSi.dismiss();
        mY3jR.d();
    }

    public static final void oXxpXY(JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final void tGEOvI2(JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final void yhZm6(JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public final void d() {
        if (getActivity() == null) {
            return;
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        addMoneyListener.performSignOut(fragmentActivityRequireActivity, false, null);
        IAddMoneyListener addMoneyListener2 = companion.getAddMoneyListener();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        Intent aJRAuthActivityIntent = addMoneyListener2.getAJRAuthActivityIntent(fragmentActivityRequireActivity2);
        aJRAuthActivityIntent.addFlags(67108864);
        aJRAuthActivityIntent.addFlags(268435456);
        startActivity(aJRAuthActivityIntent);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public double getAmount() {
        String str = this.amount;
        Intrinsics.checkNotNull(str);
        return Double.parseDouble(StringsKt.replace$default(str, ",", "", false, 4, (Object) null));
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public String getGiftMessage() {
        return null;
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    /* JADX INFO: renamed from: getMobileNumber, reason: from getter */
    public String getContact() {
        return this.contact;
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public String getReceiverName() {
        return this.receiverName;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        showLoader(false);
        if (resultCode == -1) {
            if (requestCode == 104 || requestCode == 1006) {
                Boolean bool = this.isSelf;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    if (getActivity() != null) {
                        FragmentActivity activity = getActivity();
                        if ((activity != null ? activity.getApplicationContext() : null) != null) {
                            if (data != null) {
                                Context applicationContext = requireActivity().getApplicationContext();
                                Intrinsics.checkNotNull(applicationContext);
                                data.setClass(applicationContext, AddMoneyToGvSelfStatusActivity.class);
                            }
                            if (data != null) {
                                data.putExtra("From", "GV_FLOW");
                            }
                        }
                    }
                } else if (getActivity() != null) {
                    FragmentActivity activity2 = getActivity();
                    if ((activity2 != null ? activity2.getApplicationContext() : null) != null && data != null) {
                        Context applicationContext2 = requireActivity().getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext2);
                        data.setClass(applicationContext2, AddMoneyToGVStatusActivity.class);
                    }
                }
                if (data != null) {
                    data.putExtra("order_id", data.getStringExtra("intent_extra_wallet_order_id"));
                }
                if (data != null) {
                    data.putExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, true);
                }
                if (data != null) {
                    startActivity(data);
                }
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    activity3.finish();
                }
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new RFQ3AA8());
        return bottomSheetDialog;
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onPaymentCombinationError(String errorMessage) {
        this.mIsNumberVerified = false;
        String string = getString(KOcix7AQ.uam_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.uam_gv_sent_error);
        if (TextUtils.isEmpty(errorMessage)) {
            errorMessage = string2;
        }
        MkXy0K3.aXYSYCVY(getContext(), "gift_voucher", "gv_phonenumber_edit_error ", "/gift-voucher", null, null);
        final JmXmcSi jmXmcSi = new JmXmcSi(getContext());
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMessage);
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.walletnew.gv.view.MY3jR.oXxpXY(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onPaymentCombinationSuccess(String displayName, String phoneNumber) {
        if (!TextUtils.isEmpty(displayName)) {
            this.receiverName = displayName;
        }
        this.mIsNumberVerified = true;
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onWalletLimitFailure(String errorCode, String errorMessage) {
        if (isAdded()) {
            String string = getString(KOcix7AQ.uam_error);
            if (StringsKt.equals("AuthFailureError", errorCode, true)) {
                string = getString(KOcix7AQ.session_time_out);
            }
            String string2 = getString(KOcix7AQ.uam_error_random);
            if (TextUtils.isEmpty(errorMessage)) {
                errorMessage = string2;
            }
            final JmXmcSi jmXmcSi = new JmXmcSi(getContext());
            jmXmcSi.setTitle(string);
            jmXmcSi.zDWsfFRp(errorMessage);
            jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.gv.view.MY3jR.tGEOvI2(jmXmcSi, view);
                }
            });
            jmXmcSi.show();
        }
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onWalletLimitSuccess() {
        Qhv76 qhv76 = this.mPresenter;
        if (qhv76 != null) {
            Intrinsics.checkNotNull(qhv76);
            Boolean bool = this.isSelf;
            Intrinsics.checkNotNull(bool);
            qhv76.a(bool.booleanValue());
        }
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        View viewInflate = View.inflate(getContext(), UpCEL.gift_voucher_preview, null);
        dialog.setContentView(viewInflate);
        this.ivCloseDialog = (ImageView) dialog.findViewById(IN53Wicu.iv_close);
        this.mReciepentName = (TextView) dialog.findViewById(IN53Wicu.tv_gv_recipient_name);
        if (TextUtils.isEmpty(this.receiverName)) {
            TextView textView = this.mReciepentName;
            if (textView != null) {
                textView.setText(this.contact);
            }
        } else {
            TextView textView2 = this.mReciepentName;
            if (textView2 != null) {
                textView2.setText(this.receiverName);
            }
        }
        TextView textView3 = (TextView) dialog.findViewById(IN53Wicu.tv_gv_sender_name);
        this.mSenderName = textView3;
        if (textView3 != null) {
            textView3.setText("From: " + this.senderName);
        }
        TextView textView4 = (TextView) dialog.findViewById(IN53Wicu.tv_gv_card_amount);
        this.mAmount = textView4;
        if (textView4 != null) {
            textView4.setText(getString(KOcix7AQ.rupees) + " " + this.amount);
        }
        TextView textView5 = (TextView) dialog.findViewById(IN53Wicu.expiry_date);
        this.mExpiryDate = textView5;
        if (textView5 != null) {
            textView5.setText("Expiry: " + this.expiryDate);
        }
        TextView textView6 = (TextView) dialog.findViewById(IN53Wicu.tv_gv_card_gift_message);
        this.mMessage = textView6;
        if (textView6 != null) {
            textView6.setText("Hey! Hope you like this gift voucher");
        }
        this.mProceed = (TextView) dialog.findViewById(IN53Wicu.btn_proceed);
        CJRAddMoneyHelper cJRAddMoneyHelper = new CJRAddMoneyHelper(false);
        cJRAddMoneyHelper.isProceedButtonClicked = true;
        cJRAddMoneyHelper.onAttachToFragment(getActivity(), new LNd998w());
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if ((activity != null ? activity.getApplicationContext() : null) != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Context applicationContext = fragmentActivityRequireActivity != null ? fragmentActivityRequireActivity.getApplicationContext() : null;
                Intrinsics.checkNotNull(applicationContext);
                JnqQe jnqQeELbhX59K = YPuLKyXn.eLbhX59K(applicationContext, getActivity());
                Intrinsics.checkNotNullExpressionValue(jnqQeELbhX59K, "provideAddMoneyToGvRepository(...)");
                this.mPresenter = new STpyeugG(this, jnqQeELbhX59K, cJRAddMoneyHelper);
            }
        }
        TextView textView7 = this.mProceed;
        if (textView7 != null) {
            textView7.setOnClickListener(new N1vNRFSd(cJRAddMoneyHelper, this));
        }
        ImageView imageView = this.ivCloseDialog;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: W8.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.gv.view.MY3jR.dxmdhl6(this.njNibPNp, view);
                }
            });
        }
        try {
            Object parent = viewInflate.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundColor(getResources().getColor(GOEop.transparent));
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean doShow) {
        try {
            if (this.mCustomWalletLoaderDialog == null) {
                this.mCustomWalletLoaderDialog = new XlD7V(getContext());
            }
            if (!doShow) {
                XlD7V xlD7V = this.mCustomWalletLoaderDialog;
                if (xlD7V != null) {
                    xlD7V.eszJ2B0a();
                    return;
                }
                return;
            }
            XlD7V xlD7V2 = this.mCustomWalletLoaderDialog;
            if (xlD7V2 != null) {
                xlD7V2.aXYSYCVY(getString(KOcix7AQ.uam_processing_request));
                XlD7V xlD7V3 = this.mCustomWalletLoaderDialog;
                if (xlD7V3 != null) {
                    xlD7V3.eLbhX59K();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void showSessionTimeOut() {
        final JmXmcSi jmXmcSi = new JmXmcSi(getContext());
        jmXmcSi.setTitle(getResources().getString(KOcix7AQ.session_time_out));
        jmXmcSi.zDWsfFRp(getResources().getString(KOcix7AQ.uam_session_timed_out_msg));
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.walletnew.gv.view.MY3jR.oBgel(jmXmcSi, this, view);
            }
        });
        jmXmcSi.show();
    }

    public final void wPmIc(InterfaceC1291MY3jR listner) {
        this.mListener = listner;
    }

    public MY3jR(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.senderName = str;
        this.receiverName = str2;
        this.amount = str3;
        this.expiryDate = str4;
        this.contact = str5;
        this.isSelf = bool;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements IJRAddMoneyHelperListener {
        public LNd998w() {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isFromThirdPartyApp() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isManualPromoAppmanagerEnabled() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isOROffersFlowEnabled() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyInvalidAmountEntered(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyRequestComplete() {
            MY3jR.this.showLoader(false);
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyVerifyResponse(String appliedPromoCode) {
            Intrinsics.checkNotNullParameter(appliedPromoCode, "appliedPromoCode");
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyRequestStart() {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void handlePromoClick(String str) {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void isExtraVerifyCall(boolean z10) {
        }
    }
}
