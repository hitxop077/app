package com.paytm.android.chat.bottomsheet;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.view.ChatHeadView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0018\u0010\u0010J\u001d\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/paytm/android/chat/bottomsheet/ChatJoinGroupBottomSheet;", "Lcom/paytm/android/chat/bottomsheet/BottomSheetBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eLbhX59K", "()I", "", "eszJ2B0a", "()Z", "", "titleText", "", "setTitle", "(Ljava/lang/String;)V", "text", "Landroid/view/View$OnClickListener;", "listener", "setPrimaryBtn", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "setSecondaryBtn", "subTitleText", "setSubTitle", "url", "name", "setAvatarImage", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "xINpNt2d", "Lcom/airbnb/lottie/LottieAnimationView;", "btnLoader", "Landroid/widget/TextView;", "fdmP9GD", "Landroid/widget/TextView;", "primaryButton", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatJoinGroupBottomSheet extends BottomSheetBaseView {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView primaryButton;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public LottieAnimationView btnLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatJoinGroupBottomSheet(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setExpandable(false);
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public int eLbhX59K() {
        return Jg4Z0Io9.chat_bottom_sheet_join_group;
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public boolean eszJ2B0a() {
        return true;
    }

    public final void setAvatarImage(String url, String name) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        View mView = getMView();
        ChatHeadView chatHeadView = mView != null ? (ChatHeadView) mView.findViewById(JmXmcSi.avatar) : null;
        if (chatHeadView != null) {
            chatHeadView.setUI(url, name);
        }
    }

    public final void setPrimaryBtn(String text, View.OnClickListener listener) {
        View mView = getMView();
        TextView textView = mView != null ? (TextView) mView.findViewById(JmXmcSi.btn1) : null;
        this.primaryButton = textView;
        if (textView != null) {
            textView.setText(text);
        }
        TextView textView2 = this.primaryButton;
        if (textView2 != null) {
            textView2.setOnClickListener(listener);
        }
        View mView2 = getMView();
        this.btnLoader = mView2 != null ? (LottieAnimationView) mView2.findViewById(JmXmcSi.buttonLoader) : null;
    }

    public final void setSecondaryBtn(String text, View.OnClickListener listener) {
        View mView = getMView();
        TextView textView = mView != null ? (TextView) mView.findViewById(JmXmcSi.btn2) : null;
        if (textView != null) {
            textView.setText(text);
            textView.setOnClickListener(listener);
        }
    }

    public final void setSubTitle(String subTitleText) {
        TextView textView;
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.tvGroupCreatedOn)) == null) {
            return;
        }
        textView.setText(subTitleText);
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
