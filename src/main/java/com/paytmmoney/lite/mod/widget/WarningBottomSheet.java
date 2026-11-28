package com.paytmmoney.lite.mod.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import androidx.lifecycle.RkdvoZ;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytmmoney.lite.mod.R;
import com.paytmmoney.lite.mod.widget.WarningBottomSheet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/paytmmoney/lite/mod/widget/WarningBottomSheet;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/view/View;", "rootView", "", "initViews", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/widget/Button;", "yes_btn", "Landroid/widget/Button;", "no_btn", "Lcom/paytmmoney/lite/mod/widget/WarningBottomSheet$Listener;", "listener", "Lcom/paytmmoney/lite/mod/widget/WarningBottomSheet$Listener;", "Companion", "Listener", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WarningBottomSheet extends RFQ3AA8 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Listener listener;
    private Button no_btn;
    private Button yes_btn;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/paytmmoney/lite/mod/widget/WarningBottomSheet$Companion;", "", "()V", "newInstance", "Lcom/paytmmoney/lite/mod/widget/WarningBottomSheet;", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WarningBottomSheet newInstance() {
            WarningBottomSheet warningBottomSheet = new WarningBottomSheet();
            warningBottomSheet.setArguments(new Bundle());
            return warningBottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytmmoney/lite/mod/widget/WarningBottomSheet$Listener;", "", "okClick", "", "id", "", "(Ljava/lang/Integer;)V", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void okClick$default(Listener listener, Integer num, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: okClick");
                }
                if ((i10 & 1) != 0) {
                    num = null;
                }
                listener.okClick(num);
            }
        }

        void okClick(Integer id2);
    }

    private final void initViews(View rootView) {
        View viewFindViewById = rootView.findViewById(R.id.yes_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.yes_btn = (Button) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.no_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.no_btn = (Button) viewFindViewById2;
        Button button = this.yes_btn;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yes_btn");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: u9.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WarningBottomSheet.initViews$lambda$0(this.njNibPNp, view);
            }
        });
        Button button3 = this.no_btn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("no_btn");
        } else {
            button2 = button3;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: u9.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WarningBottomSheet.initViews$lambda$1(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$0(WarningBottomSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Listener listener = this$0.listener;
        if (listener != null) {
            listener.okClick(Integer.valueOf(view.getId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$1(WarningBottomSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Listener listener = this$0.listener;
        if (listener != null) {
            listener.okClick(Integer.valueOf(view.getId()));
        }
        this$0.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getParentFragment() instanceof Listener) {
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.paytmmoney.lite.mod.widget.WarningBottomSheet.Listener");
            this.listener = (Listener) parentFragment;
        } else if (context instanceof Listener) {
            this.listener = (Listener) context;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        View viewInflate = View.inflate(getContext(), R.layout.pm_warning_sheet_layout, null);
        dialog.setContentView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
        ViewParent parent = viewInflate.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            viewGroup.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent));
        }
    }
}
