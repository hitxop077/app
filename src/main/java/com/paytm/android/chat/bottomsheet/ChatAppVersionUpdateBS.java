package com.paytm.android.chat.bottomsheet;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.bottomsheet.ChatAppVersionUpdateBS;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/paytm/android/chat/bottomsheet/ChatAppVersionUpdateBS;", "Lcom/paytm/android/chat/bottomsheet/BottomSheetBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eLbhX59K", "()I", "", "title", "", "setTitle", "(Ljava/lang/String;)V", SFMiYa.UTILITY_KEY_DESCRIPTION, "setDescription", "Lcom/paytm/android/chat/bottomsheet/ChatAppVersionUpdateBS$MY3jR;", "listener", "setClickListener", "(Lcom/paytm/android/chat/bottomsheet/ChatAppVersionUpdateBS$MY3jR;)V", "", "eszJ2B0a", "()Z", "xINpNt2d", "Lcom/paytm/android/chat/bottomsheet/ChatAppVersionUpdateBS$MY3jR;", "getListener", "()Lcom/paytm/android/chat/bottomsheet/ChatAppVersionUpdateBS$MY3jR;", "setListener", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatAppVersionUpdateBS extends BottomSheetBaseView {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MY3jR listener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatAppVersionUpdateBS(Context context) {
        ImageView imageView;
        TextView textView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View mView = getMView();
        if (mView != null && (textView = (TextView) mView.findViewById(JmXmcSi.btnProceed)) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: p2.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatAppVersionUpdateBS.q1ORKN(this.njNibPNp, view);
                }
            });
        }
        View mView2 = getMView();
        if (mView2 != null && (imageView = (ImageView) mView2.findViewById(JmXmcSi.btnClose)) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: p2.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatAppVersionUpdateBS.uTIfLNK0(this.njNibPNp, view);
                }
            });
        }
        setExpandable(false);
    }

    public static final void q1ORKN(ChatAppVersionUpdateBS chatAppVersionUpdateBS, View view) {
        MY3jR mY3jR = chatAppVersionUpdateBS.listener;
        if (mY3jR != null) {
            mY3jR.onClick();
        }
    }

    public static final void uTIfLNK0(ChatAppVersionUpdateBS chatAppVersionUpdateBS, View view) {
        chatAppVersionUpdateBS.aXYSYCVY();
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public int eLbhX59K() {
        return Jg4Z0Io9.chat_bottom_sheet_min_support;
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public boolean eszJ2B0a() {
        return true;
    }

    public final MY3jR getListener() {
        return this.listener;
    }

    public final void setClickListener(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setDescription(String description) {
        TextView textView;
        Intrinsics.checkNotNullParameter(description, "description");
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.txtSubTitle)) == null) {
            return;
        }
        textView.setText(description);
    }

    public final void setListener(MY3jR mY3jR) {
        this.listener = mY3jR;
    }

    public final void setTitle(String title) {
        TextView textView;
        Intrinsics.checkNotNullParameter(title, "title");
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.txtTitle)) == null) {
            return;
        }
        textView.setText(title);
    }
}
