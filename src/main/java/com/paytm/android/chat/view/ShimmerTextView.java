package com.paytm.android.chat.view;

import Kc.AAnYcst;
import M2.XR9Xco;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.MY3jR;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.view.ShimmerTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u001e\u001a\u00020\f2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/paytm/android/chat/view/ShimmerTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "qLLw0g", "(Landroid/util/AttributeSet;)V", "", "text", "setText", "(Ljava/lang/String;)V", "shimmerCount", "setShimmer", "(I)V", "uTIfLNK0", "()V", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", SFConstants.VIEW, "listener", "setOnClickListener", "(Lkotlin/jvm/functions/Function1;)V", "LM2/XR9Xco;", "njNibPNp", "LM2/XR9Xco;", "binding", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShimmerTextView extends ConstraintLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public XR9Xco binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = XR9Xco.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        qLLw0g(null);
    }

    public static final void q1ORKN(Function1 function1, View view) {
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
    }

    private final void qLLw0g(AttributeSet attrs) {
        TextView textView;
        XR9Xco xR9Xco = this.binding;
        if (xR9Xco == null || (textView = xR9Xco.gmzPK) == null) {
            return;
        }
        textView.setText("");
    }

    public final void setOnClickListener(final Function1<? super View, Unit> listener) {
        TextView textView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        XR9Xco xR9Xco = this.binding;
        if (xR9Xco == null || (textView = xR9Xco.gmzPK) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: m3.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShimmerTextView.q1ORKN(listener, view);
            }
        });
    }

    public final void setShimmer(int shimmerCount) {
        ShimmerFrameLayout shimmerFrameLayout;
        ShimmerFrameLayout shimmerFrameLayout2;
        XR9Xco xR9Xco = this.binding;
        Context context = (xR9Xco == null || (shimmerFrameLayout2 = xR9Xco.vo5p9AUA) == null) ? null : shimmerFrameLayout2.getContext();
        if (context != null) {
            MY3jR mY3jREszJ2B0a = ((MY3jR.RFQ3AA8) ((MY3jR.RFQ3AA8) ((MY3jR.RFQ3AA8) new MY3jR.RFQ3AA8().c1pvtY(Bv3FS.z3luKc(context, AAnYcst.textPrimaryStrong)).eImdmIyv(context.getColor(NUIvmoc.white)).osx7Pl0E(1.0f)).mTWLV(shimmerCount - 1)).ivfTYNl(false)).eszJ2B0a();
            XR9Xco xR9Xco2 = this.binding;
            if (xR9Xco2 == null || (shimmerFrameLayout = xR9Xco2.vo5p9AUA) == null) {
                return;
            }
            shimmerFrameLayout.aXYSYCVY(mY3jREszJ2B0a);
        }
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        XR9Xco xR9Xco = this.binding;
        if (xR9Xco != null) {
            xR9Xco.gmzPK.setText(text);
        }
    }

    public final void uTIfLNK0() {
        ShimmerFrameLayout shimmerFrameLayout;
        XR9Xco xR9Xco = this.binding;
        if (xR9Xco == null || (shimmerFrameLayout = xR9Xco.vo5p9AUA) == null) {
            return;
        }
        shimmerFrameLayout.eLbhX59K();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = XR9Xco.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        qLLw0g(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = XR9Xco.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        qLLw0g(attributeSet);
    }
}
