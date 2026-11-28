package K9;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import com.google.gson.Gson;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.travel.train.databinding.PreTIrctcUserIdEditTextLayoutBinding;
import com.travel.train.databinding.PreTNewUserIrctcDetailsBottomsheetLayoutBinding;
import com.travel.train.model.CJRIRCTCUserStatus;
import com.travel.train.model.CJRNewErrorFormat;
import com.travel.train.model.CJRNewUserIrctcDetails;
import com.travel.train.model.CJRTrainNetworkErrorModel;
import com.travel.train.model.CJRTrainRecentBooking;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.viewmodel.CJRTrainIrctcPageViewModel;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 f2\u00020\u0001:\u0001gB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J!\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u0004*\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0016J!\u0010+\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J-\u0010:\u001a\u0004\u0018\u0001092\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0004H\u0016¢\u0006\u0004\bD\u0010\u0003J\u000f\u0010E\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\u0003J\u0017\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006h"}, d2 = {"LK9/ItX6BnZf;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initValues", "cHqesYC", "initViewModel", "initView", "", "action", "label", "eLTtT", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/TextView;", "tvDescription", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "textToHighlight", "xUx1Ru", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "b2Rm3GCi", "(Ljava/lang/String;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "colorResId", "xdu68", "(Landroidx/constraintlayout/widget/ConstraintLayout;I)V", "sxFvHXY", "rVUZ0kT", "zHXKq7", "aVvcBYIN", "bPMWP", "egPsQi", "Lcom/travel/train/model/CJRIRCTCUserStatus;", "cjrIrctcUserStatus", "eYV4OT", "(Lcom/travel/train/model/CJRIRCTCUserStatus;)V", "newUserId", "awwDYus", "statusCode", "Lcom/paytm/network/model/NetworkCustomError;", "networkError", "y2LsG", "(ILcom/paytm/network/model/NetworkCustomError;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "onResume", "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Lcom/travel/train/databinding/PreTNewUserIrctcDetailsBottomsheetLayoutBinding;", "njNibPNp", "Lcom/travel/train/databinding/PreTNewUserIrctcDetailsBottomsheetLayoutBinding;", "mBinding", "Lcom/travel/train/viewmodel/CJRTrainIrctcPageViewModel;", "vo5p9AUA", "Lcom/travel/train/viewmodel/CJRTrainIrctcPageViewModel;", "mViewModel", "LL9/RFQ3AA8;", "gmzPK", "LL9/RFQ3AA8;", "mIrctcUserIdListener", "Lcom/travel/train/model/CJRTrainRecentBooking$RecentBookingBody;", "zYD7SXW6", "Lcom/travel/train/model/CJRTrainRecentBooking$RecentBookingBody;", "mCJRTrainRecentBookingDetails", "Landroid/app/ProgressDialog;", "xINpNt2d", "Landroid/app/ProgressDialog;", "mProgressDialog", "", "fdmP9GD", "Z", "isIrctcUserIdError", "vskcqLTQ", "Ljava/lang/String;", "mIrctcUserId", "pz7TsV", "MY3jR", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItX6BnZf extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isIrctcUserIdError;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public L9.RFQ3AA8 mIrctcUserIdListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PreTNewUserIrctcDetailsBottomsheetLayoutBinding mBinding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJRTrainIrctcPageViewModel mViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String mIrctcUserId = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public CJRTrainRecentBooking.RecentBookingBody mCJRTrainRecentBookingDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: renamed from: K9.ItX6BnZf$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItX6BnZf eszJ2B0a(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            ItX6BnZf itX6BnZf = new ItX6BnZf();
            itX6BnZf.setArguments(args);
            return itX6BnZf;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ClickableSpan {
        public RFQ3AA8() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding;
            EditText editText;
            PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding2;
            EditText editText2;
            PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding3;
            EditText editText3;
            Intrinsics.checkNotNullParameter(widget, "widget");
            Editable text = null;
            ItX6BnZf.this.eLTtT("enter_irctc_userid_forgot_password", null);
            com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding = ItX6BnZf.this.mBinding;
            if (!nUIvmoc.zDWsfFRp(String.valueOf((preTNewUserIrctcDetailsBottomsheetLayoutBinding == null || (preTIrctcUserIdEditTextLayoutBinding3 = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout) == null || (editText3 = preTIrctcUserIdEditTextLayoutBinding3.etIrctcUserId) == null) ? null : editText3.getText()))) {
                ItX6BnZf itX6BnZf = ItX6BnZf.this;
                itX6BnZf.b2Rm3GCi(itX6BnZf.getString(F9.W7Cnq5.username_validation_condition_text));
                return;
            }
            PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding2 = ItX6BnZf.this.mBinding;
            if (preTNewUserIrctcDetailsBottomsheetLayoutBinding2 != null && (preTIrctcUserIdEditTextLayoutBinding2 = preTNewUserIrctcDetailsBottomsheetLayoutBinding2.includeIrctcUserIdEditTextLayout) != null && (editText2 = preTIrctcUserIdEditTextLayoutBinding2.etIrctcUserId) != null) {
                nUIvmoc.aXYSYCVY(editText2);
            }
            L9.RFQ3AA8 rfq3aa8 = ItX6BnZf.this.mIrctcUserIdListener;
            if (rfq3aa8 != null) {
                PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding3 = ItX6BnZf.this.mBinding;
                if (preTNewUserIrctcDetailsBottomsheetLayoutBinding3 != null && (preTIrctcUserIdEditTextLayoutBinding = preTNewUserIrctcDetailsBottomsheetLayoutBinding3.includeIrctcUserIdEditTextLayout) != null && (editText = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId) != null) {
                    text = editText.getText();
                }
                rfq3aa8.oqgjooY(String.valueOf(text));
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            ds2.setUnderlineText(false);
        }
    }

    public static final Unit aDAs2Wj(PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding, ItX6BnZf itX6BnZf) {
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        if (nUIvmoc.zDWsfFRp(preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout.etIrctcUserId.getText().toString())) {
            itX6BnZf.mIrctcUserId = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout.etIrctcUserId.getText().toString();
            EditText etIrctcUserId = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout.etIrctcUserId;
            Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
            nUIvmoc.aXYSYCVY(etIrctcUserId);
            CJRTrainIrctcPageViewModel cJRTrainIrctcPageViewModel = itX6BnZf.mViewModel;
            if (cJRTrainIrctcPageViewModel != null) {
                cJRTrainIrctcPageViewModel.pYrsb(itX6BnZf.mIrctcUserId);
            }
        } else {
            itX6BnZf.eLTtT("enter_irctc_userid_proceed_error", itX6BnZf.mIrctcUserId);
            itX6BnZf.b2Rm3GCi(itX6BnZf.getString(F9.W7Cnq5.username_validation_condition_text));
        }
        return Unit.INSTANCE;
    }

    private final void aVvcBYIN() {
        ProgressDialog progressDialog;
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        ProgressDialog progressDialog2 = this.mProgressDialog;
        if (nUIvmoc.zPJpxWz(progressDialog2 != null ? Boolean.valueOf(progressDialog2.isShowing()) : null)) {
            return;
        }
        ProgressDialog progressDialog3 = new ProgressDialog(getContext());
        progressDialog3.setProgressStyle(0);
        progressDialog3.setMessage(getString(F9.W7Cnq5.irctc_userid_verifing));
        progressDialog3.setCancelable(true);
        progressDialog3.setCanceledOnTouchOutside(false);
        this.mProgressDialog = progressDialog3;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || !isAdded() || (progressDialog = this.mProgressDialog) == null) {
            return;
        }
        progressDialog.show();
    }

    private final void awwDYus(String newUserId) {
        Context applicationContext;
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        C6.AAnYcst aAnYcstELbhX59K = com.travel.train.utils.VI3TfJlk.eszJ2B0a.eLbhX59K(applicationContext);
        if (TextUtils.isEmpty(newUserId)) {
            aAnYcstELbhX59K.wtGiK9b(p497q7.SFMiYa.NEW_USER_FLAG, null, false);
        } else {
            aAnYcstELbhX59K.wtGiK9b(p497q7.SFMiYa.NEW_USER_FLAG, newUserId, false);
        }
    }

    private final void bPMWP() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        progressDialog.cancel();
    }

    public static final void dtqdTx(ItX6BnZf itX6BnZf, PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding, View view) {
        itX6BnZf.eLTtT("enter_irctc_userid_create_account", null);
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        EditText etIrctcUserId = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout.etIrctcUserId;
        Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
        nUIvmoc.aXYSYCVY(etIrctcUserId);
        L9.RFQ3AA8 rfq3aa8 = itX6BnZf.mIrctcUserIdListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aJzbOa5L();
        }
    }

    public static final Unit iQdQxA(ItX6BnZf itX6BnZf, CJRIRCTCUserStatus cJRIRCTCUserStatus) {
        if (cJRIRCTCUserStatus != null) {
            itX6BnZf.egPsQi();
            itX6BnZf.eYV4OT(cJRIRCTCUserStatus);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ii763sXT(ItX6BnZf itX6BnZf, CJRTrainNetworkErrorModel cJRTrainNetworkErrorModel) {
        if (cJRTrainNetworkErrorModel != null) {
            itX6BnZf.eLTtT("enter_irctc_userid_proceed_error", itX6BnZf.mIrctcUserId);
            itX6BnZf.y2LsG(cJRTrainNetworkErrorModel.getmStatusCode(), cJRTrainNetworkErrorModel.getmCustomError());
        }
        return Unit.INSTANCE;
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mViewModel = (CJRTrainIrctcPageViewModel) new KpPYc30(this, new N9.JQAVH(new N9.JQAVH.MY3jR(N9.JQAVH.AAnYcst.IRCTC_PAGE).eLbhX59K(H9.MY3jR.aXYSYCVY.eszJ2B0a(new I9.MY3jR(activity))))).eszJ2B0a(CJRTrainIrctcPageViewModel.class);
        }
    }

    public static final void k5jtefQd(ItX6BnZf itX6BnZf, PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding, View view) {
        itX6BnZf.eLTtT("enter_irctc_userid_closed", null);
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        EditText etIrctcUserId = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout.etIrctcUserId;
        Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
        nUIvmoc.aXYSYCVY(etIrctcUserId);
        itX6BnZf.dismissAllowingStateLoss();
    }

    public static final void l67YuttP(ItX6BnZf itX6BnZf, PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding, View view) {
        itX6BnZf.eLTtT("enter_irctc_userid_forgot_userid", null);
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        EditText etIrctcUserId = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId;
        Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
        nUIvmoc.aXYSYCVY(etIrctcUserId);
        L9.RFQ3AA8 rfq3aa8 = itX6BnZf.mIrctcUserIdListener;
        if (rfq3aa8 != null) {
            rfq3aa8.o8XBpFs();
        }
    }

    public static final void oTNo2(ItX6BnZf itX6BnZf, PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding, View view, boolean z10) {
        if (z10) {
            if (itX6BnZf.isIrctcUserIdError) {
                ConstraintLayout clIrctcUserIdEditText = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
                Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText, "clIrctcUserIdEditText");
                itX6BnZf.xdu68(clIrctcUserIdEditText, F9.AAnYcst.color_fd5154);
                return;
            } else {
                ConstraintLayout clIrctcUserIdEditText2 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
                Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText2, "clIrctcUserIdEditText");
                itX6BnZf.xdu68(clIrctcUserIdEditText2, F9.AAnYcst.color_1145e2);
                return;
            }
        }
        if (itX6BnZf.isIrctcUserIdError) {
            ConstraintLayout clIrctcUserIdEditText3 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
            Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText3, "clIrctcUserIdEditText");
            itX6BnZf.xdu68(clIrctcUserIdEditText3, F9.AAnYcst.color_fd5154);
        } else {
            ConstraintLayout clIrctcUserIdEditText4 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
            Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText4, "clIrctcUserIdEditText");
            itX6BnZf.xdu68(clIrctcUserIdEditText4, F9.AAnYcst.color_21101010);
        }
    }

    private final void rVUZ0kT() {
        final PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTNewUserIrctcDetailsBottomsheetLayoutBinding != null) {
            preTNewUserIrctcDetailsBottomsheetLayoutBinding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: K9.JmXmcSi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.k5jtefQd(this.njNibPNp, preTNewUserIrctcDetailsBottomsheetLayoutBinding, view);
                }
            });
            final PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout;
            preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: K9.Jg4Z0Io9
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    ItX6BnZf.oTNo2(this.njNibPNp, preTIrctcUserIdEditTextLayoutBinding, view, z10);
                }
            });
            com.travel.train.utils.NUIvmoc.mTWLV(com.travel.train.utils.NUIvmoc.eszJ2B0a, preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId, null, new Function1() { // from class: K9.XR9Xco
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ItX6BnZf.verQq(this.njNibPNp, (String) obj);
                }
            }, null, 5, null);
            preTIrctcUserIdEditTextLayoutBinding.tvForgotId.setOnClickListener(new View.OnClickListener() { // from class: K9.H8UuVVi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.l67YuttP(this.njNibPNp, preTIrctcUserIdEditTextLayoutBinding, view);
                }
            });
            preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvCreateNewIrctcAccount.setOnClickListener(new View.OnClickListener() { // from class: K9.LksRT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.dtqdTx(this.njNibPNp, preTNewUserIrctcDetailsBottomsheetLayoutBinding, view);
                }
            });
            CJRTrainUtils.eTQUrp(preTNewUserIrctcDetailsBottomsheetLayoutBinding.btnProceed, new Function0() { // from class: K9.RkdvoZ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ItX6BnZf.aDAs2Wj(preTNewUserIrctcDetailsBottomsheetLayoutBinding, this);
                }
            });
        }
    }

    public static final ItX6BnZf ujRx4Hw0(Bundle bundle) {
        return INSTANCE.eszJ2B0a(bundle);
    }

    public static final Unit verQq(ItX6BnZf itX6BnZf, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (itX6BnZf.isIrctcUserIdError) {
            itX6BnZf.b2Rm3GCi(null);
            itX6BnZf.isIrctcUserIdError = false;
        }
        return Unit.INSTANCE;
    }

    public static final Unit wfoNLtWI(ItX6BnZf itX6BnZf, Boolean bool) {
        if (bool.booleanValue()) {
            itX6BnZf.aVvcBYIN();
        } else {
            itX6BnZf.bPMWP();
        }
        return Unit.INSTANCE;
    }

    private final void xdu68(ConstraintLayout constraintLayout, int i10) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(constraintLayout.getContext(), F9.LNd998w.pre_t_background_transaparent_border_4271ff_rounded_8dp);
        if (drawableOsx7Pl0E != null) {
            try {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawableOsx7Pl0E);
                Intrinsics.checkNotNullExpressionValue(drawableJAM6dcNA, "wrap(...)");
                kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), i10));
                drawableOsx7Pl0E = drawableJAM6dcNA;
            } catch (Exception unused) {
            }
            constraintLayout.setBackground(drawableOsx7Pl0E);
        }
    }

    private final void zHXKq7() {
        CJRTrainIrctcPageViewModel cJRTrainIrctcPageViewModel = this.mViewModel;
        if (cJRTrainIrctcPageViewModel != null) {
            cJRTrainIrctcPageViewModel.hOufK().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: K9.IMpOqqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ItX6BnZf.wfoNLtWI(this.njNibPNp, (Boolean) obj);
                }
            }));
            cJRTrainIrctcPageViewModel.xaBTL6e().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: K9.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ItX6BnZf.iQdQxA(this.njNibPNp, (CJRIRCTCUserStatus) obj);
                }
            }));
            cJRTrainIrctcPageViewModel.mO2eijT().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: K9.AliKj1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ItX6BnZf.ii763sXT(this.njNibPNp, (CJRTrainNetworkErrorModel) obj);
                }
            }));
        }
    }

    public final void b2Rm3GCi(String errorMessage) {
        PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTNewUserIrctcDetailsBottomsheetLayoutBinding != null) {
            if (TextUtils.isEmpty(errorMessage)) {
                PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout;
                TextView textView = preTIrctcUserIdEditTextLayoutBinding.tvErrorMessage;
                textView.setText("");
                com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
                nUIvmoc.eLbhX59K(textView);
                ConstraintLayout clIrctcUserIdEditText = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
                Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText, "clIrctcUserIdEditText");
                xdu68(clIrctcUserIdEditText, F9.AAnYcst.color_1145e2);
                TextView textView2 = preTIrctcUserIdEditTextLayoutBinding.tvHint;
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView2.getContext(), F9.AAnYcst.color_8A101010));
                nUIvmoc.uYRSwDm(preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvDescription);
                return;
            }
            this.isIrctcUserIdError = true;
            com.travel.train.utils.NUIvmoc nUIvmoc2 = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            nUIvmoc2.eLbhX59K(preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvDescription);
            PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding2 = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout;
            ConstraintLayout clIrctcUserIdEditText2 = preTIrctcUserIdEditTextLayoutBinding2.clIrctcUserIdEditText;
            Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText2, "clIrctcUserIdEditText");
            int i10 = F9.AAnYcst.color_fd5154;
            xdu68(clIrctcUserIdEditText2, i10);
            TextView textView3 = preTIrctcUserIdEditTextLayoutBinding2.tvHint;
            textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView3.getContext(), i10));
            TextView textView4 = preTIrctcUserIdEditTextLayoutBinding2.tvErrorMessage;
            textView4.setText(errorMessage);
            nUIvmoc2.uYRSwDm(textView4);
            EditText etIrctcUserId = preTIrctcUserIdEditTextLayoutBinding2.etIrctcUserId;
            Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
            nUIvmoc2.qLLw0g(etIrctcUserId);
        }
    }

    public final void cHqesYC() {
        CJRNewUserIrctcDetails newUserIrctcDetails;
        Context context = getContext();
        if (context != null) {
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
            if (recentBookingBody == null || (newUserIrctcDetails = recentBookingBody.getNewUserIrctcDetails()) == null) {
                this.mCJRTrainRecentBookingDetails = CJRTrainUtils.sgXstV(context, true);
                return;
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getTitle())) {
                newUserIrctcDetails.setTitle(getString(F9.W7Cnq5.pre_t_enter_irctc_user_id));
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getSubTitle())) {
                newUserIrctcDetails.setSubTitle(getString(F9.W7Cnq5.irctc_user_id));
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getForgotIdText())) {
                newUserIrctcDetails.setForgotIdText(getString(F9.W7Cnq5.pre_t_forgot_id));
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getDescription())) {
                newUserIrctcDetails.setDescription(getString(F9.W7Cnq5.pre_t_irctc_password_description));
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getForgotPasswordText())) {
                newUserIrctcDetails.setForgotPasswordText(getString(F9.W7Cnq5.train_forgot_password));
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getButtonText())) {
                newUserIrctcDetails.setButtonText(getString(F9.W7Cnq5.proceed));
            }
            if (TextUtils.isEmpty(newUserIrctcDetails.getNewUserText())) {
                newUserIrctcDetails.setNewUserText(getString(F9.W7Cnq5.pre_t_create_new_irctc_account));
            }
        }
    }

    public final void eLTtT(String action, String label) {
        Context context = getContext();
        if (context != null) {
            if (label != null) {
                CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.eszJ2B0a(), label, com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), null, action, "/trains/traveller-details", context, CJRTrainUtils.oyaOvpOs(context));
            } else {
                CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.eszJ2B0a(), com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), null, null, action, "/trains/traveller-details", context, CJRTrainUtils.oyaOvpOs(context));
            }
        }
    }

    public final void eYV4OT(CJRIRCTCUserStatus cjrIrctcUserStatus) {
        CJRIRCTCUserStatus.IRCTCUserMessage userMessage;
        String result;
        L9.RFQ3AA8 rfq3aa8;
        String varified;
        String str;
        String mobile;
        String varified2;
        String result2;
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        CJRIRCTCUserStatus.IRCTCUserStaus status = cjrIrctcUserStatus.getStatus();
        Boolean boolValueOf = null;
        if (!nUIvmoc.zPJpxWz((status == null || (result2 = status.getResult()) == null) ? null : Boolean.valueOf(StringsKt.equals(result2, "success", true)))) {
            CJRIRCTCUserStatus.IRCTCUserStaus status2 = cjrIrctcUserStatus.getStatus();
            if (status2 != null && (result = status2.getResult()) != null) {
                boolValueOf = Boolean.valueOf(StringsKt.equals(result, "failure", true));
            }
            if (nUIvmoc.zPJpxWz(boolValueOf)) {
                eLTtT("enter_irctc_userid_proceed_error", this.mIrctcUserId);
                CJRIRCTCUserStatus.IRCTCUserStaus status3 = cjrIrctcUserStatus.getStatus();
                if (status3 == null || (userMessage = status3.getUserMessage()) == null) {
                    return;
                }
                CJRTrainUtils.ydGaB1bU(getContext(), userMessage.getTittle(), userMessage.getMessage());
                return;
            }
            return;
        }
        this.isIrctcUserIdError = false;
        eLTtT("enter_irctc_userid_proceed_success", this.mIrctcUserId);
        CJRIRCTCUserStatus.IRCTCUserBody userBody = cjrIrctcUserStatus.getUserBody();
        if (nUIvmoc.zPJpxWz((userBody == null || (varified2 = userBody.getVarified()) == null) ? null : Boolean.valueOf(StringsKt.equals(varified2, "true", true)))) {
            CJRIRCTCUserStatus.IRCTCUserBody userBody2 = cjrIrctcUserStatus.getUserBody();
            if (nUIvmoc.zPJpxWz((userBody2 == null || (mobile = userBody2.getMobile()) == null) ? null : Boolean.valueOf(StringsKt.equals(mobile, "true", true)))) {
                CJRIRCTCUserStatus.IRCTCUserBody userBody3 = cjrIrctcUserStatus.getUserBody();
                if (nUIvmoc.zPJpxWz((userBody3 == null || (str = userBody3.getmEmail()) == null) ? null : Boolean.valueOf(StringsKt.equals(str, "true", true)))) {
                    CJRTrainUtils.eLbhX59K(getContext(), this.mIrctcUserId);
                    String str2 = cjrIrctcUserStatus.getUserBody().getmNewUser();
                    if (str2 == null) {
                        str2 = "";
                    }
                    awwDYus(str2);
                    L9.RFQ3AA8 rfq3aa9 = this.mIrctcUserIdListener;
                    if (rfq3aa9 != null) {
                        rfq3aa9.iqeJCB(null, this.mIrctcUserId);
                    }
                    dismissAllowingStateLoss();
                    return;
                }
            }
        }
        CJRIRCTCUserStatus.IRCTCUserBody userBody4 = cjrIrctcUserStatus.getUserBody();
        if (userBody4 != null && (varified = userBody4.getVarified()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt.equals(varified, SDKConstants.FALSE, true));
        }
        if (!nUIvmoc.zPJpxWz(boolValueOf) || (rfq3aa8 = this.mIrctcUserIdListener) == null) {
            return;
        }
        rfq3aa8.gbFHS2(cjrIrctcUserStatus);
    }

    public final void egPsQi() {
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (recentBookingBody != null) {
            recentBookingBody.setNewExistingUserId("");
            recentBookingBody.setNewExistingUserIdErrorMessage("");
        }
    }

    public final void initValues() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("train_recent_bookings") : null;
        this.mCJRTrainRecentBookingDetails = serializable instanceof CJRTrainRecentBooking.RecentBookingBody ? (CJRTrainRecentBooking.RecentBookingBody) serializable : null;
        cHqesYC();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
        if (context instanceof L9.RFQ3AA8) {
            this.mIrctcUserIdListener = (L9.RFQ3AA8) context;
        }
        if (getParentFragment() instanceof L9.RFQ3AA8) {
            androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.travel.train.trainlistener.IJRUserIdListener");
            this.mIrctcUserIdListener = (L9.RFQ3AA8) parentFragment;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        eLTtT("enter_irctc_userid_closed", null);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, F9.GU39Hcg.TrainBottomSheetStyle);
        initValues();
        initViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBindingInflate = PreTNewUserIrctcDetailsBottomsheetLayoutBinding.inflate(inflater, container, false);
        this.mBinding = preTNewUserIrctcDetailsBottomsheetLayoutBindingInflate;
        if (preTNewUserIrctcDetailsBottomsheetLayoutBindingInflate != null) {
            return preTNewUserIrctcDetailsBottomsheetLayoutBindingInflate.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mBinding = null;
        this.mIrctcUserIdListener = null;
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.cancel();
            this.mProgressDialog = null;
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        L9.RFQ3AA8 rfq3aa8 = this.mIrctcUserIdListener;
        if (rfq3aa8 != null) {
            rfq3aa8.i8UtiT();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ssvz6b3.MY3jR.aXYSYCVY(activity);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        sxFvHXY();
        rVUZ0kT();
        zHXKq7();
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(this, tag);
        uvR31TdRtsRj.uTIfLNK0();
    }

    public final void sxFvHXY() {
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding;
        PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTNewUserIrctcDetailsBottomsheetLayoutBinding == null || (preTIrctcUserIdEditTextLayoutBinding = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout) == null) {
            return;
        }
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (!TextUtils.isEmpty(recentBookingBody != null ? recentBookingBody.getNewExistingUserId() : null)) {
            EditText editText = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId;
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody2 = this.mCJRTrainRecentBookingDetails;
            editText.setText(recentBookingBody2 != null ? recentBookingBody2.getNewExistingUserId() : null);
            com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            EditText etIrctcUserId = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId;
            Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
            nUIvmoc.qLLw0g(etIrctcUserId);
        }
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody3 = this.mCJRTrainRecentBookingDetails;
        b2Rm3GCi(recentBookingBody3 != null ? recentBookingBody3.getNewExistingUserIdErrorMessage() : null);
    }

    public final void xUx1Ru(TextView tvDescription, String description, String textToHighlight) {
        if (TextUtils.isEmpty(textToHighlight)) {
            tvDescription.setText(description);
            return;
        }
        String str = description + " " + textToHighlight;
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, textToHighlight, 0, false, 6, (Object) null);
        int length = textToHighlight.length() + iIndexOf$default;
        spannableString.setSpan(new RFQ3AA8(), iIndexOf$default, length, 17);
        spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(tvDescription.getContext(), F9.AAnYcst.color_1145e2)), iIndexOf$default, length, 17);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 17);
        tvDescription.setMovementMethod(LinkMovementMethod.getInstance());
        tvDescription.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    public final void y2LsG(int statusCode, NetworkCustomError networkError) {
        byte[] bArr;
        try {
            Object cJRNewErrorFormat = new CJRNewErrorFormat();
            if (networkError != null) {
                NetworkResponse networkResponse = networkError.networkResponse;
                if (networkResponse != null && (bArr = networkResponse.data) != null) {
                    try {
                        cJRNewErrorFormat = new Gson().fromJson(new String(bArr, Charsets.UTF_8), (Class<Object>) CJRNewErrorFormat.class);
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
                if (statusCode != 401 && statusCode != 410) {
                    if (!TextUtils.isEmpty(networkError.getMessage()) && (statusCode == 449 || statusCode == 499 || statusCode == 502 || statusCode == 503 || statusCode == 504)) {
                        CJRTrainUtils.ydGaB1bU(getContext(), networkError.getMessage(), networkError.getMessage());
                        return;
                    }
                    if (((CJRNewErrorFormat) cJRNewErrorFormat).getStatus() != null && ((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage() != null && !TextUtils.isEmpty(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getTitle()) && !TextUtils.isEmpty(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage())) {
                        if (!TextUtils.isEmpty(networkError.getFullUrl())) {
                            String fullUrl = networkError.getFullUrl();
                            Intrinsics.checkNotNullExpressionValue(fullUrl, "getFullUrl(...)");
                            String appManagerStringValue = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "");
                            Intrinsics.checkNotNullExpressionValue(appManagerStringValue, "getAppManagerStringValue(...)");
                            if (StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) appManagerStringValue, false, 2, (Object) null)) {
                                b2Rm3GCi(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage());
                                return;
                            }
                        }
                        CJRTrainUtils.ydGaB1bU(getContext(), ((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getTitle(), ((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage());
                        return;
                    }
                    if (!TextUtils.isEmpty(networkError.getAlertTitle()) && !TextUtils.isEmpty(networkError.getAlertMessage())) {
                        if (!TextUtils.isEmpty(networkError.getFullUrl())) {
                            String fullUrl2 = networkError.getFullUrl();
                            Intrinsics.checkNotNullExpressionValue(fullUrl2, "getFullUrl(...)");
                            String appManagerStringValue2 = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "");
                            Intrinsics.checkNotNullExpressionValue(appManagerStringValue2, "getAppManagerStringValue(...)");
                            if (StringsKt.contains$default((CharSequence) fullUrl2, (CharSequence) appManagerStringValue2, false, 2, (Object) null)) {
                                b2Rm3GCi(networkError.getAlertMessage());
                                return;
                            }
                        }
                        CJRTrainUtils.ydGaB1bU(getContext(), networkError.getAlertTitle(), networkError.getAlertMessage());
                        return;
                    }
                    if (TextUtils.isEmpty(networkError.getMessage()) || com.travel.train.utils.SFMiYa.eszJ2B0a().reportError(getContext(), networkError, p497q7.SFMiYa.TRAIN_ERROR_MAIL)) {
                        CJRTrainUtils.ydGaB1bU(getContext(), getString(F9.W7Cnq5.network_error_heading), getString(F9.W7Cnq5.network_error_message_train));
                        return;
                    }
                    if (StringsKt.equals(networkError.getMessage(), "parsing_error", true)) {
                        CJRTrainUtils.ydGaB1bU(getContext(), getString(F9.W7Cnq5.error_data_display), getString(F9.W7Cnq5.trains_message_error_data_display));
                        return;
                    }
                    CJRTrainUtils.ydGaB1bU(getContext(), getString(F9.W7Cnq5.network_error_heading), getString(F9.W7Cnq5.network_error_message_train) + " " + networkError.getUrl());
                    return;
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("url", networkError.getUrl());
                    com.travel.train.utils.SFMiYa.eszJ2B0a().showSessionTimeoutAlert(activity, null, bundle, networkError, false, true);
                }
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    private final void initView() {
        CJRNewUserIrctcDetails newUserIrctcDetails;
        PreTNewUserIrctcDetailsBottomsheetLayoutBinding preTNewUserIrctcDetailsBottomsheetLayoutBinding;
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (recentBookingBody == null || (newUserIrctcDetails = recentBookingBody.getNewUserIrctcDetails()) == null || (preTNewUserIrctcDetailsBottomsheetLayoutBinding = this.mBinding) == null) {
            return;
        }
        TextView textView = preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(textView, YiyAhAFssd.lyGak);
        com.travel.train.utils.NUIvmoc.uTIfLNK0(textView, newUserIrctcDetails.getTitle());
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding = preTNewUserIrctcDetailsBottomsheetLayoutBinding.includeIrctcUserIdEditTextLayout;
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        TextView tvHint = preTIrctcUserIdEditTextLayoutBinding.tvHint;
        Intrinsics.checkNotNullExpressionValue(tvHint, "tvHint");
        nUIvmoc.q1ORKN(tvHint, newUserIrctcDetails.getSubTitle());
        ImageView imageView = preTIrctcUserIdEditTextLayoutBinding.ivUserIcon;
        if (TextUtils.isEmpty(newUserIrctcDetails.getUserIcon())) {
            nUIvmoc.eLbhX59K(imageView);
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).aXYSYCVY(), newUserIrctcDetails.getUserIcon(), null, 2, null), imageView, null, 2, null);
        }
        EditText etIrctcUserId = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId;
        Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
        nUIvmoc.qLLw0g(etIrctcUserId);
        TextView tvForgotId = preTIrctcUserIdEditTextLayoutBinding.tvForgotId;
        Intrinsics.checkNotNullExpressionValue(tvForgotId, "tvForgotId");
        nUIvmoc.q1ORKN(tvForgotId, newUserIrctcDetails.getForgotIdText());
        TextView textView2 = preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvDescription;
        if (TextUtils.isEmpty(newUserIrctcDetails.getDescription())) {
            nUIvmoc.eLbhX59K(textView2);
        } else {
            Intrinsics.checkNotNull(textView2);
            String description = newUserIrctcDetails.getDescription();
            Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
            String forgotPasswordText = newUserIrctcDetails.getForgotPasswordText();
            Intrinsics.checkNotNullExpressionValue(forgotPasswordText, "getForgotPasswordText(...)");
            xUx1Ru(textView2, description, forgotPasswordText);
        }
        Button button = preTNewUserIrctcDetailsBottomsheetLayoutBinding.btnProceed;
        String buttonText = newUserIrctcDetails.getButtonText();
        if (buttonText == null) {
            buttonText = "";
        }
        button.setText(buttonText);
        TextView textView3 = preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvCreateNewIrctcAccount;
        Intrinsics.checkNotNull(textView3);
        nUIvmoc.q1ORKN(textView3, newUserIrctcDetails.getNewUserText());
        textView3.setPaintFlags(preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvCreateNewIrctcAccount.getPaintFlags() | 8);
        ImageView imageView2 = preTNewUserIrctcDetailsBottomsheetLayoutBinding.ivIrctcIcon;
        if (!TextUtils.isEmpty(newUserIrctcDetails.getIrctcIcon())) {
            TextView tvCreateNewIrctcAccount = preTNewUserIrctcDetailsBottomsheetLayoutBinding.tvCreateNewIrctcAccount;
            Intrinsics.checkNotNullExpressionValue(tvCreateNewIrctcAccount, "tvCreateNewIrctcAccount");
            if (tvCreateNewIrctcAccount.getVisibility() == 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = imageView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2).aXYSYCVY(), newUserIrctcDetails.getIrctcIcon(), null, 2, null), imageView2, null, 2, null);
                return;
            }
        }
        nUIvmoc.eLbhX59K(imageView2);
    }
}
