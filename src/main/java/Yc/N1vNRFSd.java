package Yc;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final TypedValue aXYSYCVY(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public final int eLbhX59K(Context context, int i10, String errorMessageComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorMessageComponent, "errorMessageComponent");
        TypedValue typedValueAXYSYCVY = aXYSYCVY(context, i10);
        if (typedValueAXYSYCVY != null) {
            return TypedValue.complexToDimensionPixelSize(typedValueAXYSYCVY.data, context.getResources().getDisplayMetrics());
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$s requires a value for the %2$s attribute to be set in the app theme. Please update your theme to inherit from Theme.Paytm (or a descendant).", Arrays.copyOf(new Object[]{errorMessageComponent, context.getResources().getResourceName(i10)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        throw new IllegalArgumentException(str);
    }

    public final Typeface eszJ2B0a(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(context, typedValue.resourceId);
        TextPaint textPaint = new TextPaint();
        textAppearanceSpan.updateDrawState(textPaint);
        return textPaint.getTypeface();
    }

    public final int ivfTYNl(Context context, int i10, String errorMessageComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorMessageComponent, "errorMessageComponent");
        TypedValue typedValueAXYSYCVY = aXYSYCVY(context, i10);
        if (typedValueAXYSYCVY != null) {
            return typedValueAXYSYCVY.data;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$s requires a value for the %2$s attribute to be set in the app theme. Please update your theme to inherit from Theme.Paytm (or a descendant).", Arrays.copyOf(new Object[]{errorMessageComponent, context.getResources().getResourceName(i10)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        throw new IllegalArgumentException(str);
    }

    public final int osx7Pl0E(View componentView, int i10) {
        Intrinsics.checkNotNullParameter(componentView, "componentView");
        Context context = componentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String canonicalName = componentView.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = componentView.getClass().getName();
        }
        Intrinsics.checkNotNull(canonicalName);
        return ivfTYNl(context, i10, canonicalName);
    }

    public final int zDWsfFRp(View componentView, int i10) {
        Intrinsics.checkNotNullParameter(componentView, "componentView");
        Context context = componentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String canonicalName = componentView.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = componentView.getClass().getName();
        }
        Intrinsics.checkNotNull(canonicalName);
        return eLbhX59K(context, i10, canonicalName);
    }
}
