package com.paytm.android.chat.bottomsheet;

import Q2.RFQ3AA8;
import R2.N1vNRFSd;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.bottomsheet.ChatRenameGroupBS;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0011J\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\r¨\u00067"}, d2 = {"Lcom/paytm/android/chat/bottomsheet/ChatRenameGroupBS;", "Lcom/paytm/android/chat/bottomsheet/BottomSheetBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eLbhX59K", "()I", "Lcom/paytm/android/chat/bottomsheet/ChatRenameGroupBS$MY3jR;", "listener", "", "setClickListener", "(Lcom/paytm/android/chat/bottomsheet/ChatRenameGroupBS$MY3jR;)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "hint", "setHint", "contentDesc", "setInputBoxContentDescription", "uYRSwDm", "()V", "setBottomSheetTitle", "content", "setBottomSheetContent", "ctaText", "setPrimaryBtnText", "setPrimaryBtnContentDesc", "", "eszJ2B0a", "()Z", "LR2/N1vNRFSd;", "xINpNt2d", "LR2/N1vNRFSd;", "getAnalyticsManager", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "LQ2/RFQ3AA8;", "fdmP9GD", "LQ2/RFQ3AA8;", "getAccessibilityManager", "()LQ2/RFQ3AA8;", "setAccessibilityManager", "(LQ2/RFQ3AA8;)V", "accessibilityManager", "vskcqLTQ", "Lcom/paytm/android/chat/bottomsheet/ChatRenameGroupBS$MY3jR;", "getListener", "()Lcom/paytm/android/chat/bottomsheet/ChatRenameGroupBS$MY3jR;", "setListener", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatRenameGroupBS extends BottomSheetBaseView {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RFQ3AA8 accessibilityManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public MY3jR listener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public N1vNRFSd analyticsManager;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRenameGroupBS(Context context) {
        ImageView imageView;
        TextInputEditText textInputEditText;
        Button button;
        View viewFindViewById;
        super(new ContextThemeWrapper(context, Uc.AAnYcst.aXYSYCVY(false)));
        Intrinsics.checkNotNullParameter(context, "context");
        View mView = getMView();
        if (mView != null && (viewFindViewById = mView.findViewById(JmXmcSi.container)) != null) {
            viewFindViewById.setBackgroundColor(Bv3FS.z3luKc(context, Kc.AAnYcst.surface1));
        }
        View mView2 = getMView();
        if (mView2 != null && (button = (Button) mView2.findViewById(JmXmcSi.btnChange)) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p2.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatRenameGroupBS.q1ORKN(this.njNibPNp, view);
                }
            });
        }
        View mView3 = getMView();
        if (mView3 != null && (textInputEditText = (TextInputEditText) mView3.findViewById(JmXmcSi.etGroupName)) != null) {
            textInputEditText.requestFocus();
            textInputEditText.addTextChangedListener(new AAnYcst(context));
        }
        View mView4 = getMView();
        if (mView4 != null && (imageView = (ImageView) mView4.findViewById(JmXmcSi.btnClose)) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: p2.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatRenameGroupBS.uTIfLNK0(this.njNibPNp, view);
                }
            });
        }
        setAnalyticsManager(N2.MY3jR.eszJ2B0a().osx7Pl0E());
        setAccessibilityManager(N2.MY3jR.eszJ2B0a().getAccessibilityManager());
        setExpandable(false);
    }

    public static final void q1ORKN(ChatRenameGroupBS chatRenameGroupBS, View view) {
        TextInputEditText textInputEditText;
        MY3jR mY3jR = chatRenameGroupBS.listener;
        if (mY3jR != null) {
            View mView = chatRenameGroupBS.getMView();
            mY3jR.eszJ2B0a(String.valueOf((mView == null || (textInputEditText = (TextInputEditText) mView.findViewById(JmXmcSi.etGroupName)) == null) ? null : textInputEditText.getText()));
        }
    }

    public static final void uTIfLNK0(ChatRenameGroupBS chatRenameGroupBS, View view) {
        chatRenameGroupBS.aXYSYCVY();
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public int eLbhX59K() {
        return Jg4Z0Io9.chat_bottom_sheet_group_name;
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public boolean eszJ2B0a() {
        return true;
    }

    public final RFQ3AA8 getAccessibilityManager() {
        RFQ3AA8 rfq3aa8 = this.accessibilityManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    public final N1vNRFSd getAnalyticsManager() {
        N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final MY3jR getListener() {
        return this.listener;
    }

    public final void setAccessibilityManager(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.accessibilityManager = rfq3aa8;
    }

    public final void setAnalyticsManager(N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<set-?>");
        this.analyticsManager = n1vNRFSd;
    }

    public final void setBottomSheetContent(String content) {
        TextView textView;
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.txtSubTitle)) == null) {
            return;
        }
        Bv3FS.bsO5Vo(textView, content);
        textView.setContentDescription(content);
    }

    public final void setBottomSheetTitle(String title) {
        TextView textView;
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.txtTitle)) == null) {
            return;
        }
        Bv3FS.bsO5Vo(textView, title);
        textView.setContentDescription(title);
    }

    public final void setClickListener(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setHint(String hint) {
        TextInputLayout textInputLayout;
        Intrinsics.checkNotNullParameter(hint, "hint");
        View mView = getMView();
        if (mView == null || (textInputLayout = (TextInputLayout) mView.findViewById(JmXmcSi.tilGroupName)) == null) {
            return;
        }
        textInputLayout.setHint(hint);
    }

    public final void setInputBoxContentDescription(String contentDesc) {
        TextInputEditText textInputEditText;
        Intrinsics.checkNotNullParameter(contentDesc, "contentDesc");
        View mView = getMView();
        if (mView == null || (textInputEditText = (TextInputEditText) mView.findViewById(JmXmcSi.etGroupName)) == null) {
            return;
        }
        RFQ3AA8.MY3jR.aXYSYCVY(getAccessibilityManager(), textInputEditText, contentDesc, true, null, 8, null);
    }

    public final void setListener(MY3jR mY3jR) {
        this.listener = mY3jR;
    }

    public final void setPrimaryBtnContentDesc(String contentDesc) {
        Button button;
        Intrinsics.checkNotNullParameter(contentDesc, "contentDesc");
        View mView = getMView();
        if (mView == null || (button = (Button) mView.findViewById(JmXmcSi.btnChange)) == null) {
            return;
        }
        RFQ3AA8.MY3jR.aXYSYCVY(getAccessibilityManager(), button, contentDesc, true, null, 8, null);
    }

    public final void setPrimaryBtnText(String ctaText) {
        Button button;
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        View mView = getMView();
        if (mView == null || (button = (Button) mView.findViewById(JmXmcSi.btnChange)) == null) {
            return;
        }
        button.setText(ctaText);
        button.setContentDescription(ctaText);
    }

    public final void setTitle(String title) {
        TextInputEditText textInputEditText;
        View mView = getMView();
        if (mView == null || (textInputEditText = (TextInputEditText) mView.findViewById(JmXmcSi.etGroupName)) == null) {
            return;
        }
        textInputEditText.setText(title);
    }

    public final void uYRSwDm() {
        TextInputLayout textInputLayout;
        View mView = getMView();
        if (mView == null || (textInputLayout = (TextInputLayout) mView.findViewById(JmXmcSi.tilGroupName)) == null) {
            return;
        }
        textInputLayout.setCounterEnabled(true);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public final /* synthetic */ Context vo5p9AUA;

        public AAnYcst(Context context) {
            this.vo5p9AUA = context;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Button button;
            Button button2;
            Button button3;
            Button button4;
            if (charSequence == null || charSequence.length() != 0) {
                View mView = ChatRenameGroupBS.this.getMView();
                if (mView != null && (button2 = (Button) mView.findViewById(JmXmcSi.btnChange)) != null) {
                    Context context = this.vo5p9AUA;
                    button2.setBackgroundTintList(context.getColorStateList(Bv3FS.egsKh(context, Kc.AAnYcst.backgroundPrimaryStrong)));
                }
                View mView2 = ChatRenameGroupBS.this.getMView();
                if (mView2 == null || (button = (Button) mView2.findViewById(JmXmcSi.btnChange)) == null) {
                    return;
                }
                button.setTextColor(Bv3FS.z3luKc(this.vo5p9AUA, Kc.AAnYcst.textUniversalLight));
                return;
            }
            View mView3 = ChatRenameGroupBS.this.getMView();
            if (mView3 != null && (button4 = (Button) mView3.findViewById(JmXmcSi.btnChange)) != null) {
                Context context2 = this.vo5p9AUA;
                button4.setBackgroundTintList(context2.getColorStateList(Bv3FS.egsKh(context2, Kc.AAnYcst.backgroundNeutralWeak)));
            }
            View mView4 = ChatRenameGroupBS.this.getMView();
            if (mView4 == null || (button3 = (Button) mView4.findViewById(JmXmcSi.btnChange)) == null) {
                return;
            }
            button3.setTextColor(Bv3FS.z3luKc(this.vo5p9AUA, Kc.AAnYcst.textNeutralMedium));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
