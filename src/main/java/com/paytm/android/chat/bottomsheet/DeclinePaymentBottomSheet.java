package com.paytm.android.chat.bottomsheet;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.bottomsheet.DeclinePaymentBottomSheet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/paytm/android/chat/bottomsheet/DeclinePaymentBottomSheet;", "Lcom/paytm/android/chat/bottomsheet/BottomSheetBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eLbhX59K", "()I", "Lcom/paytm/android/chat/bottomsheet/DeclinePaymentBottomSheet$MY3jR;", "listener", "", "setClickListener", "(Lcom/paytm/android/chat/bottomsheet/DeclinePaymentBottomSheet$MY3jR;)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "", "eszJ2B0a", "()Z", "xINpNt2d", "Lcom/paytm/android/chat/bottomsheet/DeclinePaymentBottomSheet$MY3jR;", "getListener", "()Lcom/paytm/android/chat/bottomsheet/DeclinePaymentBottomSheet$MY3jR;", "setListener", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeclinePaymentBottomSheet extends BottomSheetBaseView {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MY3jR listener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclinePaymentBottomSheet(Context context) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View mView = getMView();
        if (mView != null && (textView4 = (TextView) mView.findViewById(JmXmcSi.btnDecline)) != null) {
            textView4.setText(LksRT6.chat_decline_bottomsheet_btn_decline);
        }
        View mView2 = getMView();
        if (mView2 != null && (textView3 = (TextView) mView2.findViewById(JmXmcSi.btnClose)) != null) {
            textView3.setText(LksRT6.chat_decline_bottomsheet_btn_go_back);
        }
        View mView3 = getMView();
        if (mView3 != null && (textView2 = (TextView) mView3.findViewById(JmXmcSi.btnDecline)) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: p2.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeclinePaymentBottomSheet.q1ORKN(this.njNibPNp, view);
                }
            });
        }
        View mView4 = getMView();
        if (mView4 != null && (textView = (TextView) mView4.findViewById(JmXmcSi.btnClose)) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: p2.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeclinePaymentBottomSheet.uTIfLNK0(this.njNibPNp, view);
                }
            });
        }
        setExpandable(false);
    }

    public static final void q1ORKN(DeclinePaymentBottomSheet declinePaymentBottomSheet, View view) {
        MY3jR mY3jR = declinePaymentBottomSheet.listener;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        declinePaymentBottomSheet.aXYSYCVY();
    }

    public static final void uTIfLNK0(DeclinePaymentBottomSheet declinePaymentBottomSheet, View view) {
        declinePaymentBottomSheet.aXYSYCVY();
    }

    @Override // com.paytm.android.chat.bottomsheet.BottomSheetBaseView
    public int eLbhX59K() {
        return Jg4Z0Io9.chat_decline_bottom_sheet;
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

    public final void setListener(MY3jR mY3jR) {
        this.listener = mY3jR;
    }

    public final void setTitle(String title) {
        TextView textView;
        Intrinsics.checkNotNullParameter(title, "title");
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(JmXmcSi.title)) == null) {
            return;
        }
        textView.setText(title);
    }
}
