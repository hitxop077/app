package net.one97.paytm.passbook.uthdetails.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\nR\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/widget/TransactionDetailCTACardView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "layout", "", "setViewInitOps", "(I)V", "", "title", "eLbhX59K", "(Ljava/lang/String;)V", "iconRes", "aXYSYCVY", "", "show", "eszJ2B0a", "(Z)V", "zDWsfFRp", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", SFConstants.VIEW, "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionDetailCTACardView extends LinearLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionDetailCTACardView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        zDWsfFRp(VI3TfJlk.pass_transaction_cta);
    }

    private final void setViewInitOps(int layout) {
        setView(LayoutInflater.from(getContext()).inflate(layout, (ViewGroup) this, false));
        removeAllViews();
        addView(getView());
    }

    public final void aXYSYCVY(int iconRes) {
        ((AppCompatImageView) getView().findViewById(U080F.ivCtaIcon)).setImageResource(iconRes);
    }

    public final void eLbhX59K(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        View viewFindViewById = getView().findViewById(U080F.tvCtaTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        rNKsLmd.ixFdeR((TextView) viewFindViewById, title);
    }

    public final void eszJ2B0a(boolean show) {
        if (show) {
            getView().findViewById(U080F.ctaDivider).setVisibility(0);
        } else {
            getView().findViewById(U080F.ctaDivider).setVisibility(8);
        }
    }

    public final View getView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException(SFConstants.VIEW);
        return null;
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public final void zDWsfFRp(int layout) {
        setViewInitOps(layout);
    }
}
