package net.one97.paytm.nativesdk.common.view;

import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/InfoBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "message", "", "<init>", "(Ljava/lang/String;)V", "infoMessage", "getInfoMessage", "()Ljava/lang/String;", "setInfoMessage", "tvCloseButton", "Landroid/widget/TextView;", "tvInfoMessage", "getTvInfoMessage", "()Landroid/widget/TextView;", "setTvInfoMessage", "(Landroid/widget/TextView;)V", "getLayoutId", "", "initView", "", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InfoBottomSheet extends BaseBottomSheetDialogFragment {
    private String infoMessage;
    private TextView tvCloseButton;
    public TextView tvInfoMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/InfoBottomSheet$Companion;", "", "<init>", "()V", "getInstance", "Lnet/one97/paytm/nativesdk/common/view/InfoBottomSheet;", "message", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final InfoBottomSheet getInstance(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new InfoBottomSheet(message);
        }

        private Companion() {
        }
    }

    public InfoBottomSheet(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.infoMessage = message;
    }

    @JvmStatic
    public static final InfoBottomSheet getInstance(String str) {
        return INSTANCE.getInstance(str);
    }

    public final String getInfoMessage() {
        return this.infoMessage;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.info_bottom_sheet_dialog;
    }

    public final TextView getTvInfoMessage() {
        TextView textView = this.tvInfoMessage;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvInfoMessage");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        setTvInfoMessage((TextView) getMView().findViewById(R.id.tvInfoMessage));
        this.tvCloseButton = (TextView) getMView().findViewById(R.id.tvOkGotIt);
        getTvInfoMessage().setText(this.infoMessage);
        TextView textView = this.tvCloseButton;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCloseButton");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.view.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
    }

    public final void setInfoMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.infoMessage = str;
    }

    public final void setTvInfoMessage(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvInfoMessage = textView;
    }
}
