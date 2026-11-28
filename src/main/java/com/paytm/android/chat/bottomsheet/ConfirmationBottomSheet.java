package com.paytm.android.chat.bottomsheet;

import Uc.AAnYcst;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/paytm/android/chat/bottomsheet/ConfirmationBottomSheet;", "Lcom/paytm/android/chat/bottomsheet/BottomSheetBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eLbhX59K", "()I", "", "titleText", "", "setTitle", "(Ljava/lang/String;)V", "text", "Landroid/view/View$OnClickListener;", "listener", "setPrimaryBtn", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "setSecondaryBtn", "setPrimaryBtnAsBlocker", "()V", "", "eszJ2B0a", "()Z", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationBottomSheet extends BottomSheetBaseView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmationBottomSheet(Context context) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        View viewFindViewById;
        super(new ContextThemeWrapper(context, AAnYcst.aXYSYCVY(false)));
        Intrinsics.checkNotNullParameter(context, "context");
        setExpandable(false);
        View mView = getMView();
        if (mView != null && (viewFindViewById = mView.findViewById(JmXmcSi.container)) != null) {
            viewFindViewById.setBackgroundColor(Bv3FS.z3luKc(context, Kc.AAnYcst.surface1));
        }
        View mView2 = getMView();
        if (mView2 != null && (textView3 = (TextView) mView2.findViewById(JmXmcSi.title)) != null) {
            textView3.setTextColor(Bv3FS.z3luKc(context, Kc.AAnYcst.textNeutralStrong));
        }
        View mView3 = getMView();
        if (mView3 != null && (textView2 = (TextView) mView3.findViewById(JmXmcSi.btn1)) != null) {
            textView2.setTextColor(Bv3FS.z3luKc(context, Kc.AAnYcst.textUniversalLight));
        }
        View mView4 = getMView();
        if (mView4 == null || (textView = (TextView) mView4.findViewById(JmXmcSi.btn2)) == null) {
            return;
        }
        textView.setTextColor(Bv3FS.z3luKc(context, Kc.AAnYcst.textPrimaryStrong));
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public int eLbhX59K() {
        return Jg4Z0Io9.chat_confirmation_bottomsheet;
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public boolean eszJ2B0a() {
        return true;
    }

    public final void setPrimaryBtn(String text, View.OnClickListener listener) {
        View mView = getMView();
        TextView textView = mView != null ? (TextView) mView.findViewById(JmXmcSi.btn1) : null;
        if (textView != null) {
            textView.setText(text);
        }
        if (textView != null) {
            textView.setOnClickListener(listener);
        }
    }

    public final void setPrimaryBtnAsBlocker() {
        View mView = getMView();
        TextView textView = mView != null ? (TextView) mView.findViewById(JmXmcSi.btn1) : null;
        if (textView != null) {
            textView.setBackground(RFQ3AA8.osx7Pl0E(textView.getContext(), AXWzg4r.chat_button_blocker_cta_border_background));
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(Bv3FS.z3luKc(context, Kc.AAnYcst.textNegativeStrong));
        }
    }

    public final void setSecondaryBtn(String text, View.OnClickListener listener) {
        View mView = getMView();
        TextView textView = mView != null ? (TextView) mView.findViewById(JmXmcSi.btn2) : null;
        if (textView != null) {
            textView.setText(text);
            textView.setOnClickListener(listener);
        }
    }

    public final void setTitle(String titleText) {
        TextView textView;
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.title)) == null) {
            return;
        }
        textView.setText(titleText);
    }
}
