package net.one97.paytm.nativesdk.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.NativeRetryLayoutBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.storefront.modal.sfcommon.Item;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001c\u001a\u00020\rH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/RetryBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/NativeRetryLayoutBinding;", "show", "", "manager", "Landroidx/fragment/app/FragmentManager;", Item.KEY_TAG, "getLayoutId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initView", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RetryBottomSheet extends BaseBottomSheetDialogFragment {
    public static final String MESSAGE = "message";
    public static final String TAG = "RetryBottomSheet";
    private NativeRetryLayoutBinding binding;
    private String message;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/RetryBottomSheet$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "MESSAGE", "getInstance", "Lnet/one97/paytm/nativesdk/widget/RetryBottomSheet;", "message", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final RetryBottomSheet getInstance(String message) {
            Bundle bundle = new Bundle();
            bundle.putString("message", message);
            RetryBottomSheet retryBottomSheet = new RetryBottomSheet();
            retryBottomSheet.setArguments(bundle);
            return retryBottomSheet;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final RetryBottomSheet getInstance(String str) {
        return INSTANCE.getInstance(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(RetryBottomSheet retryBottomSheet, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        NativeRetryLayoutBinding nativeRetryLayoutBinding = retryBottomSheet.binding;
        if (nativeRetryLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nativeRetryLayoutBinding = null;
        }
        nativeRetryLayoutBinding.nativeMessage.setText(it2);
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.native_retry_layout;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        ExtensionsKt.isNotNullNotBlank(this.message, new Function1() { // from class: net.one97.paytm.nativesdk.widget.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RetryBottomSheet.initView$lambda$0(this.njNibPNp, (String) obj);
            }
        });
        NativeRetryLayoutBinding nativeRetryLayoutBinding = this.binding;
        if (nativeRetryLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nativeRetryLayoutBinding = null;
        }
        nativeRetryLayoutBinding.btnProceed.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.widget.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        if (savedInstanceState == null || (string = savedInstanceState.getString("message")) == null) {
            string = "";
        }
        this.message = string;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        NativeRetryLayoutBinding nativeRetryLayoutBindingInflate = NativeRetryLayoutBinding.inflate(LayoutInflater.from(getContext()));
        this.binding = nativeRetryLayoutBindingInflate;
        if (nativeRetryLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nativeRetryLayoutBindingInflate = null;
        }
        return nativeRetryLayoutBindingInflate.getRoot();
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        UvR31Td uvR31TdRtsRj = manager.rtsRj();
        if (uvR31TdRtsRj != null) {
            uvR31TdRtsRj.ivfTYNl(this, tag);
        }
        if (uvR31TdRtsRj != null) {
            uvR31TdRtsRj.qLLw0g();
        }
    }
}
