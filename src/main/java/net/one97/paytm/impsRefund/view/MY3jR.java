package net.one97.paytm.impsRefund.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.wallet.CJRBankDetails;
import net.one97.paytm.common.entity.wallet.CJRBankDetailsResponse;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.wallet.activity.AJRConfirmIFSCActivity;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u009b\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J)\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0007H\u0004¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0007H\u0004¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020 H\u0014¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-H\u0004¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0014¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0014¢\u0006\u0004\b2\u0010\u0004J\u001f\u00106\u001a\u00020\u00052\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b6\u00107R\"\u0010?\u001a\u0002088\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010C\u001a\u0002088\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R\"\u0010G\u001a\u0002088\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bD\u0010:\u001a\u0004\bE\u0010<\"\u0004\bF\u0010>R\"\u0010O\u001a\u00020H8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010S\u001a\u00020H8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010L\"\u0004\bR\u0010NR\"\u0010W\u001a\u00020H8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bT\u0010J\u001a\u0004\bU\u0010L\"\u0004\bV\u0010NR\"\u0010_\u001a\u00020X8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010c\u001a\u00020X8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b`\u0010Z\u001a\u0004\ba\u0010\\\"\u0004\bb\u0010^R\"\u0010g\u001a\u00020X8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bd\u0010Z\u001a\u0004\be\u0010\\\"\u0004\bf\u0010^R\"\u0010o\u001a\u00020h8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010s\u001a\u00020h8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bp\u0010j\u001a\u0004\bq\u0010l\"\u0004\br\u0010nR\"\u0010z\u001a\u0002038\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0004\b\u007f\u0010\nR(\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~\"\u0005\b\u0083\u0001\u0010\nR(\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010|\u001a\u0005\b\u0086\u0001\u0010~\"\u0005\b\u0087\u0001\u0010\nR(\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010|\u001a\u0005\b\u008a\u0001\u0010~\"\u0005\b\u008b\u0001\u0010\nR(\u0010\u0092\u0001\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010,\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u009a\u0001\u001a\u00030\u0093\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009c\u0001"}, d2 = {"Lnet/one97/paytm/impsRefund/view/MY3jR;", "Lsd/HicDZW;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "aDAs2Wj", "", "ifsc", "r3XKhbvb", "(Ljava/lang/String;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "bPMWP", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Landroid/widget/EditText;", "editText", "yuVF0a", "(Landroid/widget/EditText;)V", "Landroid/view/View;", SFConstants.VIEW, "oXxpXY", "(Landroid/view/View;)V", "v", "onClick", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "isVerified", "message", "rVUZ0kT", "(ZLjava/lang/String;)V", Constants.EVENTS_BANK_NAME, "verQq", "(Ljava/lang/String;Ljava/lang/String;)V", "accNumber", "oTNo2", "(Ljava/lang/String;)Z", "hKDYFgjB", "()Z", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "aIDER", "(Lcom/paytm/network/model/NetworkCustomError;)V", "o5jRF", "l67YuttP", "Landroid/widget/ImageView;", "imageView", "ifscCode", "dtqdTx", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "Landroidx/appcompat/widget/AppCompatEditText;", "njNibPNp", "Landroidx/appcompat/widget/AppCompatEditText;", "yhZm6", "()Landroidx/appcompat/widget/AppCompatEditText;", "ii763sXT", "(Landroidx/appcompat/widget/AppCompatEditText;)V", "mAccountNoOrVpaEdt", "vo5p9AUA", "zECWbFJ", "wfoNLtWI", "mAccountNameEdt", "gmzPK", "sxFvHXY", "b2Rm3GCi", "mIfscEdt", "Lcom/google/android/material/textfield/TextInputLayout;", "zYD7SXW6", "Lcom/google/android/material/textfield/TextInputLayout;", "ncaY0ovd", "()Lcom/google/android/material/textfield/TextInputLayout;", "ujRx4Hw0", "(Lcom/google/android/material/textfield/TextInputLayout;)V", "mAccountNoOrVpaTil", "xINpNt2d", "tGEOvI2", "iQdQxA", "mAccountNameTil", "fdmP9GD", "xdu68", "zqnm7T", "mIfscTil", "Landroid/widget/TextView;", "vskcqLTQ", "Landroid/widget/TextView;", "eKMa02P", "()Landroid/widget/TextView;", "eLTtT", "(Landroid/widget/TextView;)V", "mFindIfscTv", "pz7TsV", "y2LsG", "kNsovV", "mIfscVerifiedValueTv", "dNE3s", "nZA6mbkU", "xUx1Ru", "mIfscBankVerifiedTv", "Landroid/widget/RelativeLayout;", "i2VlO", "Landroid/widget/RelativeLayout;", "getMIfscParentLayout", "()Landroid/widget/RelativeLayout;", "nixfT0", "(Landroid/widget/RelativeLayout;)V", "mIfscParentLayout", "zigsCJW", "eYV4OT", "bbm3Ae8Q", "mIfscFilledRly", "ca3iT", "Landroid/widget/ImageView;", "cHqesYC", "()Landroid/widget/ImageView;", "gPR8wSDL", "(Landroid/widget/ImageView;)V", "mIfscVerifiedImage", "bBHqyf", "Ljava/lang/String;", "awwDYus", "()Ljava/lang/String;", "setMIfscCode", "mIfscCode", "xnFvJEz", "kizXFy", "setMBankName", "mBankName", "cOkM2", "oBgel", "setMAccountName", "mAccountName", "sRtu3PUY", "zQo6G", "setMAccountNoOrVpa", "mAccountNoOrVpa", "ytgMq", "Z", "k5jtefQd", "zHXKq7", "(Z)V", "isIfscVerified", "Lnet/one97/paytm/impsRefund/view/MY3jR$MY3jR;", "lw3QOa", "Lnet/one97/paytm/impsRefund/view/MY3jR$MY3jR;", "getMAccountNumberOrVpaSelected", "()Lnet/one97/paytm/impsRefund/view/MY3jR$MY3jR;", "egPsQi", "(Lnet/one97/paytm/impsRefund/view/MY3jR$MY3jR;)V", "mAccountNumberOrVpaSelected", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class MY3jR extends HicDZW implements View.OnClickListener {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String mIfscCode;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String mAccountName;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView mIfscVerifiedImage;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mIfscBankVerifiedTv;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextInputLayout mIfscTil;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatEditText mIfscEdt;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public RelativeLayout mIfscParentLayout;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public EnumC1636MY3jR mAccountNumberOrVpaSelected = EnumC1636MY3jR.ACCOUNT_NUMBER;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AppCompatEditText mAccountNoOrVpaEdt;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mIfscVerifiedValueTv;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String mAccountNoOrVpa;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AppCompatEditText mAccountNameEdt;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mFindIfscTv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextInputLayout mAccountNameTil;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String mBankName;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isIfscVerified;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextInputLayout mAccountNoOrVpaTil;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public RelativeLayout mIfscFilledRly;

    /* JADX INFO: renamed from: net.one97.paytm.impsRefund.view.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1636MY3jR {
        ACCOUNT_NUMBER,
        AADHAR,
        VPA;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1636MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements p352le.MY3jR {
        public N1vNRFSd() {
        }

        @Override // p352le.MY3jR
        public void mTWLV(NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            MY3jR.this.aIDER(error);
        }

        @Override // p352le.MY3jR
        public void onResponse(IJRPaytmDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            MY3jR.this.bPMWP(response);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements TextWatcher {
        public final /* synthetic */ TextInputLayout njNibPNp;

        public W7Cnq5(TextInputLayout textInputLayout) {
            this.njNibPNp = textInputLayout;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
            this.njNibPNp.setError(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ MY3jR aXYSYCVY;
        public final /* synthetic */ BottomSheetDialog eszJ2B0a;

        public XbU7b(BottomSheetDialog bottomSheetDialog, MY3jR mY3jR) {
            this.eszJ2B0a = bottomSheetDialog;
            this.aXYSYCVY = mY3jR;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.eszJ2B0a.cancel();
            Lx1jI.mO2eijT(this.aXYSYCVY.getActivity());
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    public static final boolean bnJzqfq(BottomSheetDialog bottomSheetDialog, MY3jR mY3jR, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        bottomSheetDialog.cancel();
        Lx1jI.mO2eijT(mY3jR.getActivity());
        return true;
    }

    public static final void eeNMl(MY3jR mY3jR, EditText editText) {
        Window window;
        try {
            FragmentActivity activity = mY3jR.getActivity();
            InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 1);
                FragmentActivity activity2 = mY3jR.getActivity();
                if (activity2 == null || (window = activity2.getWindow()) == null) {
                    return;
                }
                window.setSoftInputMode(20);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final boolean hTBFqFPh(EditText editText, TextInputLayout textInputLayout, MY3jR mY3jR, BottomSheetDialog bottomSheetDialog, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        if (TextUtils.isEmpty(editText.getText())) {
            textInputLayout.setError(mY3jR.getString(R.string.refund_account_does_not_match));
            return false;
        }
        if (!StringsKt.equals(editText.getText().toString(), mY3jR.mAccountNoOrVpa, true)) {
            textInputLayout.setError(mY3jR.getString(R.string.refund_account_does_not_match));
            return false;
        }
        bottomSheetDialog.cancel();
        mY3jR.l67YuttP();
        return false;
    }

    public static final void l9JoL(MY3jR mY3jR, EditText editText, BottomSheetDialog bottomSheetDialog, View view) {
        Lx1jI.mO2eijT(mY3jR.getActivity());
        editText.clearFocus();
        bottomSheetDialog.cancel();
    }

    private final void yuVF0a(final EditText editText) {
        editText.postDelayed(new Runnable() { // from class: Ud.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                net.one97.paytm.impsRefund.view.MY3jR.eeNMl(this.njNibPNp, editText);
            }
        }, 100L);
    }

    public static final void yx4qN1St(BottomSheetBehavior bottomSheetBehavior, MY3jR mY3jR, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
        Lx1jI.mO2eijT(mY3jR.getActivity());
    }

    public static final void zLvhw(EditText editText, TextInputLayout textInputLayout, MY3jR mY3jR, BottomSheetDialog bottomSheetDialog, View view) {
        if (TextUtils.isEmpty(editText.getText())) {
            textInputLayout.setError(mY3jR.getString(R.string.refund_account_does_not_match));
        } else if (!StringsKt.equals(editText.getText().toString(), mY3jR.mAccountNoOrVpa, true)) {
            textInputLayout.setError(mY3jR.getString(R.string.refund_account_does_not_match));
        } else {
            bottomSheetDialog.cancel();
            mY3jR.l67YuttP();
        }
    }

    public final void aDAs2Wj() {
        sxFvHXY().setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(11)});
        yhZm6().addTextChangedListener(new AAnYcst());
        zECWbFJ().addTextChangedListener(new RFQ3AA8());
        sxFvHXY().addTextChangedListener(new LNd998w());
    }

    public final void aIDER(NetworkCustomError error) {
        if (error != null) {
            if (StringsKt.equals("401", error.getMessage(), true)) {
                UvR31Td.uTIfLNK0(getActivity(), error, MY3jR.class.getName(), null, false);
            } else {
                Lx1jI.iu8f9oI(getActivity(), "Error", error.getAlertMessage());
            }
        }
    }

    /* JADX INFO: renamed from: awwDYus, reason: from getter */
    public final String getMIfscCode() {
        return this.mIfscCode;
    }

    public final void b2Rm3GCi(AppCompatEditText appCompatEditText) {
        Intrinsics.checkNotNullParameter(appCompatEditText, "<set-?>");
        this.mIfscEdt = appCompatEditText;
    }

    public final void bPMWP(IJRPaytmDataModel response) {
        String ifscCode;
        String bankName;
        if (response == null || !(response instanceof CJRBankDetails)) {
            return;
        }
        CJRBankDetails cJRBankDetails = (CJRBankDetails) response;
        if (!StringsKt.equals(cJRBankDetails.getStatusCode(), "SUCCESS", true)) {
            String statusMessage = cJRBankDetails.getStatusMessage();
            Intrinsics.checkNotNullExpressionValue(statusMessage, "getStatusMessage(...)");
            rVUZ0kT(false, statusMessage);
            return;
        }
        String str = "";
        rVUZ0kT(true, "");
        CJRBankDetailsResponse response2 = cJRBankDetails.getResponse();
        if (response2 == null || (ifscCode = response2.getIfscCode()) == null) {
            ifscCode = "";
        }
        CJRBankDetailsResponse response3 = cJRBankDetails.getResponse();
        if (response3 != null && (bankName = response3.getBankName()) != null) {
            str = bankName;
        }
        verQq(ifscCode, str);
    }

    public final void bbm3Ae8Q(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.mIfscFilledRly = relativeLayout;
    }

    public final ImageView cHqesYC() {
        ImageView imageView = this.mIfscVerifiedImage;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIfscVerifiedImage");
        return null;
    }

    public final void dtqdTx(ImageView imageView, String ifscCode) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (!TextUtils.isEmpty(ifscCode) && StringsKt.equals(ifscCode, "UPI", true)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireActivity(), 2131232698));
        } else {
            if (TextUtils.isEmpty(ifscCode) || (activity = getActivity()) == null) {
                return;
            }
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = VVpVRy.dhljW.eszJ2B0a(activity);
            FragmentActivity activity2 = getActivity();
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, net.one97.paytm.pluginupi.common.network.VVpVRy.eszJ2B0a(activity2 != null ? activity2.getApplicationContext() : null, ifscCode), null, 2, null).aB0u11(Integer.valueOf(R.drawable.ic_default_bank)).zPJpxWz(Integer.valueOf(R.drawable.ic_default_bank)), imageView, null, 2, null);
        }
    }

    public final TextView eKMa02P() {
        TextView textView = this.mFindIfscTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFindIfscTv");
        return null;
    }

    public final void eLTtT(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mFindIfscTv = textView;
    }

    public final RelativeLayout eYV4OT() {
        RelativeLayout relativeLayout = this.mIfscFilledRly;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIfscFilledRly");
        return null;
    }

    public final void egPsQi(EnumC1636MY3jR enumC1636MY3jR) {
        Intrinsics.checkNotNullParameter(enumC1636MY3jR, "<set-?>");
        this.mAccountNumberOrVpaSelected = enumC1636MY3jR;
    }

    public final void gPR8wSDL(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.mIfscVerifiedImage = imageView;
    }

    public boolean hKDYFgjB() {
        String str;
        String string;
        this.mAccountName = String.valueOf(zECWbFJ().getText());
        String strValueOf = String.valueOf(yhZm6().getText());
        this.mAccountNoOrVpa = strValueOf;
        if (this.mAccountNumberOrVpaSelected == EnumC1636MY3jR.ACCOUNT_NUMBER) {
            if (!oTNo2(strValueOf)) {
                ncaY0ovd().setError(getString(R.string.wallet_account_number_error));
                return false;
            }
            if (TextUtils.isEmpty(this.mIfscCode) || !this.isIfscVerified) {
                cHqesYC().setVisibility(8);
                eYV4OT().setVisibility(8);
                eKMa02P().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireActivity(), R.color.color_blue_ifsc));
                eKMa02P().setText(getString(R.string.verify));
                eKMa02P().setVisibility(0);
                xdu68().setVisibility(0);
                xdu68().setError(getString(R.string.wallet_ifsc_code_error));
                return false;
            }
            if (TextUtils.isEmpty(this.mAccountName) || !((str = this.mAccountName) == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() != 0)) {
                tGEOvI2().setError(getString(R.string.wallet_account_name_error));
                return false;
            }
            String str2 = this.mAccountNoOrVpa;
            if (StringsKt.equals(AddMoneyConstants.SENDER_BANK_IFSC, this.mIfscCode, true) && str2 != null && !StringsKt.isBlank(str2)) {
                int length = str2.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) str2.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (str2.subSequence(i10, length + 1).toString().length() < 12) {
                    ncaY0ovd().setError(getString(R.string.refund_paytm_ifsc_check));
                    return false;
                }
            }
        }
        return true;
    }

    public final void iQdQxA(TextInputLayout textInputLayout) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<set-?>");
        this.mAccountNameTil = textInputLayout;
    }

    public final void ii763sXT(AppCompatEditText appCompatEditText) {
        Intrinsics.checkNotNullParameter(appCompatEditText, "<set-?>");
        this.mAccountNoOrVpaEdt = appCompatEditText;
    }

    /* JADX INFO: renamed from: k5jtefQd, reason: from getter */
    public final boolean getIsIfscVerified() {
        return this.isIfscVerified;
    }

    public final void kNsovV(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mIfscVerifiedValueTv = textView;
    }

    /* JADX INFO: renamed from: kizXFy, reason: from getter */
    public final String getMBankName() {
        return this.mBankName;
    }

    public final TextView nZA6mbkU() {
        TextView textView = this.mIfscBankVerifiedTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIfscBankVerifiedTv");
        return null;
    }

    public final TextInputLayout ncaY0ovd() {
        TextInputLayout textInputLayout = this.mAccountNoOrVpaTil;
        if (textInputLayout != null) {
            return textInputLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAccountNoOrVpaTil");
        return null;
    }

    public final void nixfT0(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.mIfscParentLayout = relativeLayout;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    public void o5jRF() {
        String strReplace;
        View viewInflate = getLayoutInflater().inflate(R.layout.refund_new_account_bottomsheet, (ViewGroup) null);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireActivity());
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Ud.MY3jR
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                net.one97.paytm.impsRefund.view.MY3jR.yx4qN1St(bottomSheetBehaviorFrom, this, dialogInterface);
            }
        });
        bottomSheetBehaviorFrom.setBottomSheetCallback(new XbU7b(bottomSheetDialog, this));
        bottomSheetBehaviorFrom.setState(2);
        bottomSheetBehaviorFrom.setPeekHeight(Lx1jI.leZeY(getActivity()) - Lx1jI.mTWLV(150.0f, getActivity()));
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        bottomSheetDialog.show();
        bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: Ud.AAnYcst
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return net.one97.paytm.impsRefund.view.MY3jR.bnJzqfq(bottomSheetDialog, this, dialogInterface, i10, keyEvent);
            }
        });
        final EditText editText = (EditText) viewInflate.findViewById(R.id.edit_p2b_account_number);
        String str = this.mAccountNoOrVpa;
        if (str != null) {
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String string = str.subSequence(i10, length + 1).toString();
            if (string == null || (strReplace = new Regex("[0123456789]").replace(string, "")) == null || strReplace.length() != 0) {
                editText.setInputType(129);
            } else {
                editText.setInputType(2);
            }
        } else {
            editText.setInputType(129);
        }
        viewInflate.findViewById(R.id.cross_iv).setOnClickListener(new View.OnClickListener() { // from class: Ud.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.MY3jR.l9JoL(this.njNibPNp, editText, bottomSheetDialog, view);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R.id.name_tv);
        if (TextUtils.isEmpty(this.mAccountName)) {
            textView.setVisibility(8);
        } else {
            textView.setText(this.mAccountName);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.bank_name_tv);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.bankLogoName);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.bank_ifsc_tv);
        textView2.setVisibility(0);
        textView4.setText(getString(R.string.ifsc_code) + " " + this.mIfscCode);
        if (TextUtils.isEmpty(this.mBankName)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.mBankName);
        }
        if (TextUtils.isEmpty(this.mBankName)) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.mBankName);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.receiver_bank_iv);
        if (TextUtils.isEmpty(this.mIfscCode)) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            Intrinsics.checkNotNull(imageView);
            dtqdTx(imageView, this.mIfscCode);
        }
        final TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.float_p2b_account_number);
        Intrinsics.checkNotNull(editText);
        yuVF0a(editText);
        textInputLayout.setVisibility(0);
        textInputLayout.setHint(getString(R.string.refund_re_entr_acc_no));
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: Ud.LNd998w
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i11, KeyEvent keyEvent) {
                return net.one97.paytm.impsRefund.view.MY3jR.hTBFqFPh(editText, textInputLayout, this, bottomSheetDialog, textView5, i11, keyEvent);
            }
        });
        editText.addTextChangedListener(new W7Cnq5(textInputLayout));
        viewInflate.findViewById(R.id.w_custom_dialog_btn_positive).setOnClickListener(new View.OnClickListener() { // from class: Ud.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.MY3jR.zLvhw(editText, textInputLayout, this, bottomSheetDialog, view);
            }
        });
    }

    /* JADX INFO: renamed from: oBgel, reason: from getter */
    public final String getMAccountName() {
        return this.mAccountName;
    }

    public final boolean oTNo2(String accNumber) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        if (!TextUtils.isEmpty(accNumber)) {
            int length = accNumber.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) accNumber.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (accNumber.subSequence(i10, length + 1).toString().length() >= 6) {
                int length2 = accNumber.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) accNumber.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                if (accNumber.subSequence(i11, length2 + 1).toString().length() <= 18) {
                    int length3 = accNumber.length() - 1;
                    int i12 = 0;
                    boolean z14 = false;
                    while (i12 <= length3) {
                        boolean z15 = Intrinsics.compare((int) accNumber.charAt(!z14 ? i12 : length3), 32) <= 0;
                        if (z14) {
                            if (!z15) {
                                break;
                            }
                            length3--;
                        } else if (z15) {
                            i12++;
                        } else {
                            z14 = true;
                        }
                    }
                    if (new Regex("[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789]").replace(accNumber.subSequence(i12, length3 + 1).toString(), "").length() == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void oXxpXY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ii763sXT((AppCompatEditText) view.findViewById(R.id.account_number_et));
        wfoNLtWI((AppCompatEditText) view.findViewById(R.id.account_name_et));
        b2Rm3GCi((AppCompatEditText) view.findViewById(R.id.edit_p2b_ifsc_code));
        ujRx4Hw0((TextInputLayout) view.findViewById(R.id.account_til));
        iQdQxA((TextInputLayout) view.findViewById(R.id.account_name_til));
        zqnm7T((TextInputLayout) view.findViewById(R.id.float_p2b_ifsc_code));
        gPR8wSDL((ImageView) view.findViewById(R.id.ifsc_verified_image));
        nixfT0((RelativeLayout) view.findViewById(R.id.lyt_p2b_ifsc_code));
        bbm3Ae8Q((RelativeLayout) view.findViewById(R.id.ifsc_value_rl));
        kNsovV((TextView) view.findViewById(R.id.ifsc_verified_value));
        xUx1Ru((TextView) view.findViewById(R.id.bank_verified_value));
        eYV4OT().setOnClickListener(this);
        eLTtT((TextView) view.findViewById(R.id.txt_p2b_ifsc_code_state));
        eKMa02P().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireActivity(), R.color.color_blue_ifsc));
        eKMa02P().setOnClickListener(this);
        aDAs2Wj();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 106 && resultCode == -1 && data != null) {
            this.mIfscCode = data.getStringExtra("intent_extra_ifsc_code");
            this.mBankName = data.getStringExtra("intent_extra_bank_name");
            if (!TextUtils.isEmpty(this.mIfscCode)) {
                this.isIfscVerified = true;
                verQq(this.mIfscCode, this.mBankName);
                rVUZ0kT(true, "");
                ncaY0ovd().setError(null);
                xdu68().setError(null);
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        FragmentActivity activity;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.txt_p2b_ifsc_code_state) {
            if (numValueOf != null && numValueOf.intValue() == R.id.ifsc_value_rl) {
                eYV4OT().setVisibility(8);
                xdu68().setVisibility(0);
                return;
            }
            return;
        }
        xdu68().setError(null);
        Lx1jI.mO2eijT(getActivity());
        if (StringsKt.equals(eKMa02P().getText().toString(), getResources().getString(R.string.verify), true)) {
            if (p497q7.LNd998w.dhljW(getActivity())) {
                r3XKhbvb(String.valueOf(sxFvHXY().getText()));
                return;
            } else {
                Lx1jI.iu8f9oI(getActivity(), getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
                return;
            }
        }
        if (!StringsKt.equals(eKMa02P().getText().toString(), getResources().getString(R.string.find_ifsc), true) || (activity = getActivity()) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(SFMiYa.SHOW_IFSC_NEW_DESIGN, true);
        intent.setClass(activity, AJRConfirmIFSCActivity.class);
        activity.startActivityForResult(intent, 106);
    }

    public final void r3XKhbvb(String ifsc) {
        if (p497q7.LNd998w.dhljW(getActivity())) {
            p601tl.LNd998w.eLbhX59K(getActivity(), ifsc, new N1vNRFSd());
        } else {
            Lx1jI.iu8f9oI(getActivity(), getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
        }
    }

    public final void rVUZ0kT(boolean isVerified, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.isIfscVerified = isVerified;
        if (isVerified) {
            xdu68().setVisibility(8);
            cHqesYC().setVisibility(0);
            eYV4OT().setVisibility(0);
            eKMa02P().setVisibility(8);
            zECWbFJ().requestFocus();
            return;
        }
        if (isVerified) {
            throw new NoWhenBranchMatchedException();
        }
        eKMa02P().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireActivity(), R.color.color_blue_ifsc));
        eKMa02P().setText(getString(R.string.find_ifsc));
        eKMa02P().setVisibility(0);
        xdu68().setError(message);
    }

    public final AppCompatEditText sxFvHXY() {
        AppCompatEditText appCompatEditText = this.mIfscEdt;
        if (appCompatEditText != null) {
            return appCompatEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIfscEdt");
        return null;
    }

    public final TextInputLayout tGEOvI2() {
        TextInputLayout textInputLayout = this.mAccountNameTil;
        if (textInputLayout != null) {
            return textInputLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAccountNameTil");
        return null;
    }

    public final void ujRx4Hw0(TextInputLayout textInputLayout) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<set-?>");
        this.mAccountNoOrVpaTil = textInputLayout;
    }

    public final void verQq(String ifsc, String bankName) {
        this.mIfscCode = ifsc;
        this.mBankName = bankName;
        y2LsG().setText(ifsc);
        nZA6mbkU().setText(bankName);
        sxFvHXY().setText(this.mIfscCode);
    }

    public final void wfoNLtWI(AppCompatEditText appCompatEditText) {
        Intrinsics.checkNotNullParameter(appCompatEditText, "<set-?>");
        this.mAccountNameEdt = appCompatEditText;
    }

    public final void xUx1Ru(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mIfscBankVerifiedTv = textView;
    }

    public final TextInputLayout xdu68() {
        TextInputLayout textInputLayout = this.mIfscTil;
        if (textInputLayout != null) {
            return textInputLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIfscTil");
        return null;
    }

    public final TextView y2LsG() {
        TextView textView = this.mIfscVerifiedValueTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIfscVerifiedValueTv");
        return null;
    }

    public final AppCompatEditText yhZm6() {
        AppCompatEditText appCompatEditText = this.mAccountNoOrVpaEdt;
        if (appCompatEditText != null) {
            return appCompatEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAccountNoOrVpaEdt");
        return null;
    }

    public final AppCompatEditText zECWbFJ() {
        AppCompatEditText appCompatEditText = this.mAccountNameEdt;
        if (appCompatEditText != null) {
            return appCompatEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAccountNameEdt");
        return null;
    }

    public final void zHXKq7(boolean z10) {
        this.isIfscVerified = z10;
    }

    /* JADX INFO: renamed from: zQo6G, reason: from getter */
    public final String getMAccountNoOrVpa() {
        return this.mAccountNoOrVpa;
    }

    public final void zqnm7T(TextInputLayout textInputLayout) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<set-?>");
        this.mIfscTil = textInputLayout;
    }

    public void l67YuttP() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            MY3jR.this.egPsQi(EnumC1636MY3jR.ACCOUNT_NUMBER);
            MY3jR.this.ncaY0ovd().setError(null);
            MY3jR.this.tGEOvI2().setError(null);
            MY3jR.this.xdu68().setError(null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (charSequence != null && charSequence.length() == 0) {
                MY3jR.this.eKMa02P().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(MY3jR.this.requireActivity(), R.color.color_blue_ifsc));
                MY3jR.this.zHXKq7(false);
                MY3jR.this.cHqesYC().setVisibility(8);
                MY3jR.this.eKMa02P().setText(MY3jR.this.getString(R.string.find_ifsc));
                MY3jR.this.eKMa02P().setVisibility(0);
                MY3jR.this.xdu68().setError(null);
                return;
            }
            if (charSequence != null && charSequence.length() == 11) {
                if (MY3jR.this.getIsIfscVerified()) {
                    return;
                }
                MY3jR mY3jR = MY3jR.this;
                mY3jR.r3XKhbvb(String.valueOf(mY3jR.sxFvHXY().getText()));
                return;
            }
            MY3jR.this.zHXKq7(false);
            MY3jR.this.cHqesYC().setVisibility(8);
            MY3jR.this.eKMa02P().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(MY3jR.this.requireActivity(), R.color.color_blue_ifsc));
            MY3jR.this.eKMa02P().setText(MY3jR.this.getString(R.string.verify));
            MY3jR.this.eKMa02P().setVisibility(0);
            MY3jR.this.xdu68().setError(null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            MY3jR.this.ncaY0ovd().setError(null);
            MY3jR.this.tGEOvI2().setError(null);
            MY3jR.this.xdu68().setError(null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
