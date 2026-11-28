package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ObservableInt;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u001a\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u0018\u0010\u0017\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0007\u001a\u001a\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u001a\u0010\u001c\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u001d"}, d2 = {"setImageUrl", "", "imageView", "Landroid/widget/ImageView;", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "", "defaultResourceId", "", "drawableStartCompat", SFConstants.VIEW, "Landroid/widget/TextView;", "drawableInt", "Landroidx/databinding/ObservableInt;", "onDelayClick", "Landroid/view/View;", "listener", "Landroid/view/View$OnClickListener;", "setTextStyle", "isBold", "", "setErrorMessage", "Lcom/google/android/material/textfield/TextInputLayout;", "errorMessage", "setLotteieAnimationController", "Lcom/airbnb/lottie/LottieAnimationView;", "showAnimation", "setInsufficientBalanceAwareTextColor", "textView", "drawableEndCompat", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BindingAdaptersKt {
    public static final void drawableEndCompat(TextView view, ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (observableInt == null || observableInt.get() <= 0) {
            view.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            view.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), observableInt.get()), (Drawable) null);
        }
    }

    public static final void drawableStartCompat(TextView view, ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setCompoundDrawablesWithIntrinsicBounds((observableInt == null || observableInt.get() <= 0) ? null : fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), observableInt.get()), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static final void onDelayClick(View view, final View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        view.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.Utils.BindingAdaptersKt.onDelayClick.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0L, 1, null);
            }

            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View v10) {
                listener.onClick(v10);
            }
        });
    }

    public static final void setErrorMessage(TextInputLayout view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setError(str);
    }

    public static final void setImageUrl(ImageView imageView, String str, int i10) {
        Drawable drawableIvfTYNl;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (TextUtils.isEmpty(str) && i10 == -1) {
            ExtensionsKt.invisible(imageView);
            return;
        }
        if ((str == null || str.length() == 0) && i10 > 0) {
            imageView.setImageResource(i10);
            return;
        }
        try {
            drawableIvfTYNl = z6zhp7pd.GU39Hcg.ivfTYNl(imageView.getResources(), i10, null);
        } catch (Exception unused) {
            drawableIvfTYNl = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), str, null, 2, null).zPJpxWz(drawableIvfTYNl).aB0u11(drawableIvfTYNl), imageView, null, 2, null);
    }

    public static final void setInsufficientBalanceAwareTextColor(TextView textView, String str) {
        int iColor;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (str == null || !StringsKt.equals(str, textView.getContext().getString(R.string.pg_native_insufficent_balance), true)) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iColor = SafeColors.color(context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong);
        } else {
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iColor = SafeColors.color(context2, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong);
        }
        textView.setTextColor(iColor);
    }

    public static final void setLotteieAnimationController(LottieAnimationView view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z10) {
            ExtensionsKt.startAnimation(view);
        } else {
            ExtensionsKt.stopAnimation(view);
        }
    }

    public static final void setTextStyle(TextView view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z10) {
            view.setTypeface(null, 1);
        } else {
            view.setTypeface(null, 0);
        }
    }
}
