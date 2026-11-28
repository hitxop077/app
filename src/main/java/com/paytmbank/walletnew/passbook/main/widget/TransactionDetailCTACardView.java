package com.paytmbank.walletnew.passbook.main.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\nR\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/walletnew/passbook/main/widget/TransactionDetailCTACardView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "layout", "", "setView", "(I)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "iconRes", "setIcon", "", "show", "setDivider", "(Z)V", "eszJ2B0a", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "mView", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionDetailCTACardView extends LinearLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionDetailCTACardView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        eszJ2B0a(UpCEL.wallet_pass_transaction_cta);
    }

    private final void setView(int layout) {
        setMView(LayoutInflater.from(getContext()).inflate(layout, (ViewGroup) this, false));
        removeAllViews();
        addView(getMView());
    }

    public final void eszJ2B0a(int layout) {
        setView(layout);
    }

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void setDivider(boolean show) {
        if (show) {
            getMView().findViewById(IN53Wicu.ctaDivider).setVisibility(0);
        } else {
            getMView().findViewById(IN53Wicu.ctaDivider).setVisibility(8);
        }
    }

    public final void setIcon(int iconRes) {
        ((AppCompatImageView) getMView().findViewById(IN53Wicu.ivCtaIcon)).setImageResource(iconRes);
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        PassbookAppUtils passbookAppUtils = PassbookAppUtils.INSTANCE;
        View viewFindViewById = getMView().findViewById(IN53Wicu.tvCtaTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        passbookAppUtils.setTrimmedText((TextView) viewFindViewById, title);
    }
}
