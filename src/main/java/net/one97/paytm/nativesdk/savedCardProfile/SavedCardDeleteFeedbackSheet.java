package net.one97.paytm.nativesdk.savedCardProfile;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.SavedcardDeleteFeedbackLayoutBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.savedCardProfile.adapter.DeleteSavedCardsReasonsAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001WB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010I\u001a\u000204H\u0016J&\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020SH\u0016J\b\u0010U\u001a\u00020SH\u0002J\b\u0010V\u001a\u00020:H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R*\u0010B\u001a\u0012\u0012\u0004\u0012\u00020:0Cj\b\u0012\u0004\u0012\u00020:`DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006X"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/SavedCardDeleteFeedbackSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "closeButton", "Landroid/widget/ImageView;", "getCloseButton", "()Landroid/widget/ImageView;", "setCloseButton", "(Landroid/widget/ImageView;)V", "submitFeedbackButton", "Landroid/widget/Button;", "getSubmitFeedbackButton", "()Landroid/widget/Button;", "setSubmitFeedbackButton", "(Landroid/widget/Button;)V", "skipFeedbackButton", "getSkipFeedbackButton", "setSkipFeedbackButton", "rvDeleteReasons", "Landroidx/recyclerview/widget/RecyclerView;", "getRvDeleteReasons", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvDeleteReasons", "(Landroidx/recyclerview/widget/RecyclerView;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteFeedbackLayoutBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteFeedbackLayoutBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteFeedbackLayoutBinding;)V", "adapter1", "Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter;", "getAdapter1", "()Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter;", "setAdapter1", "(Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter;)V", "savedCardAfterFeedback", "Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardAfterFeedback;", "getSavedCardAfterFeedback", "()Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardAfterFeedback;", "setSavedCardAfterFeedback", "(Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardAfterFeedback;)V", "writeReasonText", "Landroid/widget/EditText;", "getWriteReasonText", "()Landroid/widget/EditText;", "setWriteReasonText", "(Landroid/widget/EditText;)V", "finalPosition", "", "getFinalPosition", "()I", "setFinalPosition", "(I)V", "finalReasonText", "", "getFinalReasonText", "()Ljava/lang/String;", "setFinalReasonText", "(Ljava/lang/String;)V", "eventString", "getEventString", "setEventString", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getLayoutId", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "", "initView", "enableSubmitFeedbackButton", "getVault", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SavedCardDeleteFeedbackSheet extends BaseBottomSheetDialogFragment {
    public static Context context;
    public DeleteSavedCardsReasonsAdapter adapter1;
    public SavedcardDeleteFeedbackLayoutBinding binding;
    public ImageView closeButton;
    private String eventString;
    private int finalPosition;
    private String finalReasonText;
    private ArrayList<String> list;
    public RecyclerView rvDeleteReasons;
    public DeleteSavedCardAfterFeedback savedCardAfterFeedback;
    public Button skipFeedbackButton;
    public Button submitFeedbackButton;
    public EditText writeReasonText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/SavedCardDeleteFeedbackSheet$Companion;", "", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getInstance", "Lnet/one97/paytm/nativesdk/savedCardProfile/SavedCardDeleteFeedbackSheet;", "c", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Context getContext() {
            Context context = SavedCardDeleteFeedbackSheet.context;
            if (context != null) {
                return context;
            }
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }

        @JvmStatic
        public final SavedCardDeleteFeedbackSheet getInstance(Context c10) {
            Intrinsics.checkNotNullParameter(c10, "c");
            setContext(c10);
            return new SavedCardDeleteFeedbackSheet(getContext());
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            SavedCardDeleteFeedbackSheet.context = context;
        }

        private Companion() {
        }
    }

    public SavedCardDeleteFeedbackSheet(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        this.finalPosition = -1;
        this.finalReasonText = "";
        this.eventString = SDKConstants.CARD_DELETE_FEEDBACK_OPTION;
        ArrayList<String> reasonList = DirectPaymentBL.getInstance().getReasonList(context2);
        Intrinsics.checkNotNullExpressionValue(reasonList, "getReasonList(...)");
        this.list = reasonList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableSubmitFeedbackButton() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextWrapWithTheme = SdkThemeUtils.wrapWithTheme(contextRequireContext);
        getSubmitFeedbackButton().setEnabled(true);
        getSubmitFeedbackButton().setBackgroundTintList(null);
        getSubmitFeedbackButton().setBackground(SdkThemeUtils.getDrawable(contextWrapWithTheme, R.drawable.nativesdk_button_blue));
        getSubmitFeedbackButton().setTextColor(SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.textNeutralInverse, R.color.pg_text_neutral_inverse));
    }

    @JvmStatic
    public static final SavedCardDeleteFeedbackSheet getInstance(Context context2) {
        return INSTANCE.getInstance(context2);
    }

    private final String getVault() {
        Integer num;
        if (GTMLoader.getInt(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED) == null) {
            return "";
        }
        return (GTMLoader.getInt(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED) == null || (num = GTMLoader.getInt(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED)) == null || num.intValue() != 1) ? SDKConstants.MULTI_VAULT : SDKConstants.SINGLE_VAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(SavedCardDeleteFeedbackSheet savedCardDeleteFeedbackSheet, View view) {
        if (savedCardDeleteFeedbackSheet.finalPosition != savedCardDeleteFeedbackSheet.list.size() - 1 || TextUtils.isEmpty(savedCardDeleteFeedbackSheet.getWriteReasonText().getText())) {
            savedCardDeleteFeedbackSheet.finalReasonText = savedCardDeleteFeedbackSheet.list.get(savedCardDeleteFeedbackSheet.finalPosition);
        } else {
            savedCardDeleteFeedbackSheet.finalReasonText = savedCardDeleteFeedbackSheet.getWriteReasonText().getText().toString();
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setDeleteCardFeedbackEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.DELETE_CARD_FEEDBACK, savedCardDeleteFeedbackSheet.eventString + (savedCardDeleteFeedbackSheet.finalPosition + 1), savedCardDeleteFeedbackSheet.getVault(), savedCardDeleteFeedbackSheet.finalReasonText, SDKConstants.PAYMENTS));
        savedCardDeleteFeedbackSheet.setSavedCardAfterFeedback(DeleteSavedCardAfterFeedback.INSTANCE.getInstance());
        FragmentManager fragmentManager = savedCardDeleteFeedbackSheet.getFragmentManager();
        if (fragmentManager != null) {
            savedCardDeleteFeedbackSheet.getSavedCardAfterFeedback().show(fragmentManager, DeleteSavedCardAfterFeedback.class.getSimpleName());
        }
        savedCardDeleteFeedbackSheet.dismissAllowingStateLoss();
    }

    public final DeleteSavedCardsReasonsAdapter getAdapter1() {
        DeleteSavedCardsReasonsAdapter deleteSavedCardsReasonsAdapter = this.adapter1;
        if (deleteSavedCardsReasonsAdapter != null) {
            return deleteSavedCardsReasonsAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter1");
        return null;
    }

    public final SavedcardDeleteFeedbackLayoutBinding getBinding() {
        SavedcardDeleteFeedbackLayoutBinding savedcardDeleteFeedbackLayoutBinding = this.binding;
        if (savedcardDeleteFeedbackLayoutBinding != null) {
            return savedcardDeleteFeedbackLayoutBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final ImageView getCloseButton() {
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeButton");
        return null;
    }

    public final String getEventString() {
        return this.eventString;
    }

    public final int getFinalPosition() {
        return this.finalPosition;
    }

    public final String getFinalReasonText() {
        return this.finalReasonText;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.savedcard_delete_feedback_layout;
    }

    public final ArrayList<String> getList() {
        return this.list;
    }

    public final RecyclerView getRvDeleteReasons() {
        RecyclerView recyclerView = this.rvDeleteReasons;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvDeleteReasons");
        return null;
    }

    public final DeleteSavedCardAfterFeedback getSavedCardAfterFeedback() {
        DeleteSavedCardAfterFeedback deleteSavedCardAfterFeedback = this.savedCardAfterFeedback;
        if (deleteSavedCardAfterFeedback != null) {
            return deleteSavedCardAfterFeedback;
        }
        Intrinsics.throwUninitializedPropertyAccessException("savedCardAfterFeedback");
        return null;
    }

    public final Button getSkipFeedbackButton() {
        Button button = this.skipFeedbackButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("skipFeedbackButton");
        return null;
    }

    public final Button getSubmitFeedbackButton() {
        Button button = this.submitFeedbackButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("submitFeedbackButton");
        return null;
    }

    public final EditText getWriteReasonText() {
        EditText editText = this.writeReasonText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("writeReasonText");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        setCloseButton(getBinding().ivDeleteCardCrossButton);
        setSubmitFeedbackButton(getBinding().btSubmitFeedback);
        setSkipFeedbackButton(getBinding().btSkipFeedback);
        setRvDeleteReasons(getBinding().rvSavedCardDelete);
        setWriteReasonText(getBinding().tvTellUsReason);
        RecyclerView rvDeleteReasons = getRvDeleteReasons();
        setAdapter1(new DeleteSavedCardsReasonsAdapter(this.list, new IMentionReasonToDeleteSaveCard() { // from class: net.one97.paytm.nativesdk.savedCardProfile.SavedCardDeleteFeedbackSheet$initView$1$1
            @Override // net.one97.paytm.nativesdk.savedCardProfile.IMentionReasonToDeleteSaveCard
            public void mentionReason(int pos, String reasonText) {
                Intrinsics.checkNotNullParameter(reasonText, "reasonText");
                if (pos == this.this$0.getList().size() - 1) {
                    ExtensionsKt.visible(this.this$0.getWriteReasonText());
                } else {
                    ExtensionsKt.gone(this.this$0.getWriteReasonText());
                }
                this.this$0.setFinalPosition(pos);
                this.this$0.enableSubmitFeedbackButton();
            }
        }));
        rvDeleteReasons.setLayoutManager(new LinearLayoutManager(rvDeleteReasons.getContext()));
        rvDeleteReasons.setAdapter(getAdapter1());
        getSubmitFeedbackButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.savedCardProfile.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SavedCardDeleteFeedbackSheet.initView$lambda$2(this.njNibPNp, view);
            }
        });
        getSkipFeedbackButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.savedCardProfile.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
        getCloseButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.savedCardProfile.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(SavedcardDeleteFeedbackLayoutBinding.inflate(inflater));
        setMView(getBinding().getRoot());
        return getMView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        DirectPaymentBL.getInstance().setReasonList();
        super.onDestroy();
    }

    public final void setAdapter1(DeleteSavedCardsReasonsAdapter deleteSavedCardsReasonsAdapter) {
        Intrinsics.checkNotNullParameter(deleteSavedCardsReasonsAdapter, "<set-?>");
        this.adapter1 = deleteSavedCardsReasonsAdapter;
    }

    public final void setBinding(SavedcardDeleteFeedbackLayoutBinding savedcardDeleteFeedbackLayoutBinding) {
        Intrinsics.checkNotNullParameter(savedcardDeleteFeedbackLayoutBinding, "<set-?>");
        this.binding = savedcardDeleteFeedbackLayoutBinding;
    }

    public final void setCloseButton(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.closeButton = imageView;
    }

    public final void setEventString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventString = str;
    }

    public final void setFinalPosition(int i10) {
        this.finalPosition = i10;
    }

    public final void setFinalReasonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.finalReasonText = str;
    }

    public final void setList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.list = arrayList;
    }

    public final void setRvDeleteReasons(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rvDeleteReasons = recyclerView;
    }

    public final void setSavedCardAfterFeedback(DeleteSavedCardAfterFeedback deleteSavedCardAfterFeedback) {
        Intrinsics.checkNotNullParameter(deleteSavedCardAfterFeedback, "<set-?>");
        this.savedCardAfterFeedback = deleteSavedCardAfterFeedback;
    }

    public final void setSkipFeedbackButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.skipFeedbackButton = button;
    }

    public final void setSubmitFeedbackButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.submitFeedbackButton = button;
    }

    public final void setWriteReasonText(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.writeReasonText = editText;
    }
}
