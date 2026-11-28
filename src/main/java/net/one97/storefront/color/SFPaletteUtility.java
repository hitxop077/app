package net.one97.storefront.color;

import Yc.XbU7b;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.graphics.IvVqPzQ;
import fc6oya3h.RFQ3AA8;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.model.SFBaseColorModel;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.color.model.SFBorderColor;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J,\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0007J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0007J4\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\t2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00190!2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\"\u0010#\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'H\u0007J\u001a\u0010(\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010)\u001a\u00020'H\u0002J \u0010*\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J,\u0010-\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020/2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J,\u00100\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020/2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u0018\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020.H\u0007J\u0018\u00105\u001a\u00020\u00192\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020.H\u0007J,\u00106\u001a\u0002072\u0006\u0010\u0010\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J,\u00109\u001a\u0002072\u0006\u0010\u0010\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u001a\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020;H\u0002J\"\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010=2\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020;H\u0002J)\u0010D\u001a\u00020\u00192\u0006\u00102\u001a\u0002032\u0006\u0010E\u001a\u0002072\n\b\u0002\u0010C\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0002\u0010FJ)\u0010G\u001a\u00020\u00192\u0006\u00102\u001a\u0002032\u0006\u0010E\u001a\u0002072\n\b\u0002\u0010C\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0002\u0010FR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R#\u0010\b\u001a\n \u0006*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006H"}, d2 = {"Lnet/one97/storefront/color/SFPaletteUtility;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "appContext", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "appContext$delegate", "Lkotlin/Lazy;", "createSfTextColor", "Lnet/one97/storefront/color/model/SFTextColor;", "colorEnum", "Lnet/one97/storefront/color/SFPalette$TEXT;", "defaultColor", "", "sfDrivenColor", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "createSfTextColorXML", "setSfTextColor", "", "textView", "Landroid/widget/TextView;", "sfTextColor", "setSfTextColorOnDataBinding", "setColorSafely", "context", "fieldSetter", "Lkotlin/Function1;", "finalColor", "resolveColor", "sfColorModel", "Lnet/one97/storefront/color/model/SFBaseColorModel;", "forceResolve", "", "resolveColorSafely", "isLastStep", "getColorFromPods", "colorAttribute", "Lnet/one97/storefront/color/SFPalette$SFColorAttribute;", "createSfBgColor", "Lnet/one97/storefront/color/model/SFBgColor;", "Lnet/one97/storefront/color/SFPalette$BG;", "createSfBgColorXML", "setSfBgColor", SFConstants.VIEW, "Landroid/view/View;", "sfBgColor", "setSfBgColorOnDataBinding", "createSfBorderColor", "Lnet/one97/storefront/color/model/SFBorderColor;", "Lnet/one97/storefront/color/SFPalette$BORDER;", "createSfBorderColorXML", "getStrokeWidthFromDrawable", "", "drawable", "Landroid/graphics/drawable/Drawable;", "defaultWidth", "createDrawableWithBorder", "Landroid/graphics/drawable/GradientDrawable;", "existingBackground", "borderColor", "strokeWidth", "setSfBorderColor", "sfBorderColor", "(Landroid/view/View;Lnet/one97/storefront/color/model/SFBorderColor;Ljava/lang/Float;)V", "setSfBorderColorOnDataBinding", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPaletteUtility {
    public static final int $stable;
    public static final SFPaletteUtility INSTANCE;
    private static String TAG;

    /* JADX INFO: renamed from: appContext$delegate, reason: from kotlin metadata */
    private static final Lazy appContext;

    /* JADX INFO: renamed from: net.one97.storefront.color.SFPaletteUtility$setSfBgColorOnDataBinding$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, View.class, "setBackgroundColor", "setBackgroundColor(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i10) {
            ((View) this.receiver).setBackgroundColor(i10);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.color.SFPaletteUtility$setSfTextColorOnDataBinding$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, TextView.class, "setTextColor", "setTextColor(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i10) {
            ((TextView) this.receiver).setTextColor(i10);
        }
    }

    static {
        SFPaletteUtility sFPaletteUtility = new SFPaletteUtility();
        INSTANCE = sFPaletteUtility;
        TAG = sFPaletteUtility.getClass().getSimpleName();
        appContext = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.color.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFPaletteUtility.appContext_delegate$lambda$0();
            }
        });
        $stable = 8;
    }

    private SFPaletteUtility() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context appContext_delegate$lambda$0() {
        return SFArtifact.getInstance().getContext();
    }

    private final GradientDrawable createDrawableWithBorder(Drawable existingBackground, int borderColor, float strokeWidth) {
        if (existingBackground instanceof GradientDrawable) {
            Drawable.ConstantState constantState = ((GradientDrawable) existingBackground).getConstantState();
            Drawable drawableNewDrawable = constantState != null ? constantState.newDrawable() : null;
            GradientDrawable gradientDrawable = drawableNewDrawable instanceof GradientDrawable ? (GradientDrawable) drawableNewDrawable : null;
            if (gradientDrawable == null) {
                gradientDrawable = new GradientDrawable();
            }
            gradientDrawable.setStroke((int) strokeWidth, borderColor);
            return gradientDrawable;
        }
        if (existingBackground instanceof ColorDrawable) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(((ColorDrawable) existingBackground).getColor());
            gradientDrawable2.setStroke((int) strokeWidth, borderColor);
            return gradientDrawable2;
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(0);
        gradientDrawable3.setStroke((int) strokeWidth, borderColor);
        return gradientDrawable3;
    }

    @JvmStatic
    public static final SFBgColor createSfBgColor(SFPalette.BG colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        return createSfBgColorXML(colorEnum, resolveColorSafely$default(INSTANCE, defaultColor, false, 2, null), sfDrivenColor, customAction);
    }

    @JvmStatic
    public static final SFBgColor createSfBgColorXML(SFPalette.BG colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        SFBgColor sFBgColor = new SFBgColor(colorEnum, defaultColor, sfDrivenColor, customAction);
        sFBgColor.setResolvedColor(true);
        return sFBgColor;
    }

    @JvmStatic
    public static final SFBorderColor createSfBorderColor(SFPalette.BORDER colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        return createSfBorderColorXML(colorEnum, resolveColorSafely$default(INSTANCE, defaultColor, false, 2, null), sfDrivenColor, customAction);
    }

    @JvmStatic
    public static final SFBorderColor createSfBorderColorXML(SFPalette.BORDER colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        SFBorderColor sFBorderColor = new SFBorderColor(colorEnum, defaultColor, sfDrivenColor, customAction);
        sFBorderColor.setResolvedColor(true);
        return sFBorderColor;
    }

    @JvmStatic
    public static final SFTextColor createSfTextColor(SFPalette.TEXT colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        return createSfTextColorXML(colorEnum, resolveColorSafely$default(INSTANCE, defaultColor, false, 2, null), sfDrivenColor, customAction);
    }

    @JvmStatic
    public static final SFTextColor createSfTextColorXML(SFPalette.TEXT colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        SFTextColor sFTextColor = new SFTextColor(colorEnum, defaultColor, sfDrivenColor, customAction);
        sFTextColor.setResolvedColor(true);
        return sFTextColor;
    }

    private final Context getAppContext() {
        return (Context) appContext.getValue();
    }

    private final int getColorFromPods(Context context, SFPalette.SFColorAttribute colorAttribute, int defaultColor) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            int iQLLw0g = IvVqPzQ.qLLw0g(XbU7b.dUI84(XbU7b.eszJ2B0a, context, colorAttribute.getAttrResId(), null, 4, null));
            colorAttribute.toString();
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(iQLLw0g));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Integer numValueOf = Integer.valueOf(defaultColor);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = numValueOf;
        }
        int iIntValue = ((Number) objM429constructorimpl).intValue();
        Objects.toString(colorAttribute);
        return iIntValue;
    }

    private final float getStrokeWidthFromDrawable(Drawable drawable, float defaultWidth) {
        if (!(drawable instanceof GradientDrawable) || ((GradientDrawable) drawable).getConstantState() == null) {
            return defaultWidth;
        }
        return 1.0f;
    }

    @JvmStatic
    public static final int resolveColor(Context context, SFBaseColorModel sfColorModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfColorModel, "sfColorModel");
        return resolveColor$default(context, sfColorModel, false, 4, null);
    }

    public static /* synthetic */ int resolveColor$default(Context context, SFBaseColorModel sFBaseColorModel, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return resolveColor(context, sFBaseColorModel, z10);
    }

    private final int resolveColorSafely(int defaultColor, boolean isLastStep) {
        Object objM429constructorimpl;
        ISFCommunicationListener communicationListener;
        if (isLastStep && (communicationListener = SFArtifact.getInstance().getCommunicationListener()) != null && communicationListener.isDebug()) {
            throw new RuntimeException("default color is still not resolved at last step, this will work on release builds, but will show transparent make sure to use SFPaletteUtility to create color models only");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(RFQ3AA8.eLbhX59K(INSTANCE.getAppContext(), defaultColor)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Integer numValueOf = Integer.valueOf(RFQ3AA8.eLbhX59K(getAppContext(), R.color.transparent));
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = numValueOf;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    public static /* synthetic */ int resolveColorSafely$default(SFPaletteUtility sFPaletteUtility, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return sFPaletteUtility.resolveColorSafely(i10, z10);
    }

    private final void setColorSafely(Context context, Function1<? super Integer, Unit> fieldSetter, int finalColor, int defaultColor) {
        try {
            fieldSetter.invoke(Integer.valueOf(finalColor));
        } catch (Exception e10) {
            e10.getMessage();
            try {
                fieldSetter.invoke(Integer.valueOf(defaultColor));
            } catch (Exception e11) {
                e11.getLocalizedMessage();
                fieldSetter.invoke(Integer.valueOf(RFQ3AA8.eLbhX59K(context, R.color.sf_white)));
            }
        }
    }

    @JvmStatic
    public static final void setSfBgColor(View view, SFBgColor sfBgColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sfBgColor, "sfBgColor");
        if (!sfBgColor.getResolvedColor()) {
            sfBgColor = createSfBgColor(sfBgColor.getColorEnum(), sfBgColor.getDefaultColor(), sfBgColor.getSfDrivenColor(), sfBgColor.getCustomAction());
        }
        LogUtils.d(TAG, "setSfBgColor called with sfBgColorClone -> " + sfBgColor);
        setSfBgColorOnDataBinding(view, sfBgColor);
    }

    @JvmStatic
    public static final void setSfBgColorOnDataBinding(View view, SFBgColor sfBgColor) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sfBgColor, "sfBgColor");
        SFPalette.SFColorAttribute colorName = sfBgColor.getColorEnum().getColorName();
        sfBgColor.getDefaultColor();
        sfBgColor.getSfDrivenColor();
        Objects.toString(colorName);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iResolveColor$default = resolveColor$default(context, sfBgColor, false, 4, null);
        if (sfBgColor.getColorEnum() != SFPalette.BG.ITEM_RIPPLE_COLOR) {
            if (!(view.getBackground() instanceof GradientDrawable)) {
                SFPaletteUtility sFPaletteUtility = INSTANCE;
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                sFPaletteUtility.setColorSafely(context2, new AnonymousClass2(view), iResolveColor$default, sfBgColor.getDefaultColor());
                return;
            }
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.clearColorFilter();
            gradientDrawable.setColor(iResolveColor$default);
            return;
        }
        if (sfBgColor.getCustomAction() != null) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            view.setForeground(widgetUtil.setCustomForeground(context3, Integer.valueOf(LNd998w.osx7Pl0E(12)), sfBgColor.getCustomAction()));
            return;
        }
        Context context4 = view.getContext();
        try {
            Result.Companion companion = Result.INSTANCE;
            String sfDrivenColor = sfBgColor.getSfDrivenColor();
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(sfDrivenColor != null ? Integer.parseInt(sfDrivenColor) : R.drawable.sf_item_list_ripple));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Integer numValueOf = Integer.valueOf(R.drawable.sf_item_list_ripple);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = numValueOf;
        }
        view.setForeground(RFQ3AA8.osx7Pl0E(context4, ((Number) objM429constructorimpl).intValue()));
    }

    @JvmStatic
    public static final void setSfBorderColor(View view, SFBorderColor sfBorderColor, Float strokeWidth) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sfBorderColor, "sfBorderColor");
        if (!sfBorderColor.getResolvedColor()) {
            sfBorderColor = createSfBorderColor(sfBorderColor.getColorEnum(), sfBorderColor.getDefaultColor(), sfBorderColor.getSfDrivenColor(), sfBorderColor.getCustomAction());
        }
        setSfBorderColorOnDataBinding(view, sfBorderColor, strokeWidth);
    }

    public static /* synthetic */ void setSfBorderColor$default(View view, SFBorderColor sFBorderColor, Float f10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = null;
        }
        setSfBorderColor(view, sFBorderColor, f10);
    }

    @JvmStatic
    public static final void setSfBorderColorOnDataBinding(View view, SFBorderColor sfBorderColor, Float strokeWidth) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sfBorderColor, "sfBorderColor");
        SFPalette.SFColorAttribute colorName = sfBorderColor.getColorEnum().getColorName();
        sfBorderColor.getDefaultColor();
        sfBorderColor.getSfDrivenColor();
        Objects.toString(colorName);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackground(INSTANCE.createDrawableWithBorder(view.getBackground(), resolveColor$default(context, sfBorderColor, false, 4, null), strokeWidth != null ? strokeWidth.floatValue() : INSTANCE.getStrokeWidthFromDrawable(view.getBackground(), 1.0f)));
    }

    public static /* synthetic */ void setSfBorderColorOnDataBinding$default(View view, SFBorderColor sFBorderColor, Float f10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = null;
        }
        setSfBorderColorOnDataBinding(view, sFBorderColor, f10);
    }

    @JvmStatic
    public static final void setSfTextColor(TextView textView, SFTextColor sfTextColor) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(sfTextColor, "sfTextColor");
        if (!sfTextColor.getResolvedColor()) {
            sfTextColor = createSfTextColor(sfTextColor.getColorEnum(), sfTextColor.getDefaultColor(), sfTextColor.getSfDrivenColor(), sfTextColor.getCustomAction());
        }
        setSfTextColorOnDataBinding(textView, sfTextColor);
    }

    @JvmStatic
    public static final void setSfTextColorOnDataBinding(TextView textView, SFTextColor sfTextColor) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(sfTextColor, "sfTextColor");
        SFPalette.TEXT colorEnum = sfTextColor.getColorEnum();
        SFPalette.SFColorAttribute colorName = sfTextColor.getColorEnum().getColorName();
        sfTextColor.getDefaultColor();
        sfTextColor.getSfDrivenColor();
        Objects.toString(colorEnum);
        Objects.toString(colorName);
        Objects.toString(textView);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iResolveColor$default = resolveColor$default(context, sfTextColor, false, 4, null);
        SFPaletteUtility sFPaletteUtility = INSTANCE;
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        sFPaletteUtility.setColorSafely(context2, new AnonymousClass1(textView), iResolveColor$default, sfTextColor.getDefaultColor());
    }

    @JvmStatic
    public static final int resolveColor(Context context, SFBaseColorModel sfColorModel, boolean forceResolve) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfColorModel, "sfColorModel");
        SFPalette.SFColorAttribute colorAttribute = sfColorModel.getColorAttribute();
        int defaultColor = sfColorModel.getResolvedColor() ? sfColorModel.getDefaultColor() : INSTANCE.resolveColorSafely(sfColorModel.getDefaultColor(), true);
        String sfDrivenColor = sfColorModel.getSfDrivenColor();
        CustomAction customAction = sfColorModel.getCustomAction();
        CustomActionHelper customActionHelper = CustomActionHelper.INSTANCE;
        Activity hostActivity = customActionHelper.getHostActivity(context, customAction);
        if (hostActivity != null) {
            context = hostActivity;
        }
        Objects.toString(sfColorModel.getColorEnum());
        customActionHelper.isPaytmColorSupported(customAction);
        if (customActionHelper.isPaytmColorSupported(customAction) || forceResolve) {
            defaultColor = INSTANCE.getColorFromPods(context, colorAttribute, defaultColor);
        }
        return (sfDrivenColor == null || sfDrivenColor.length() == 0) ? defaultColor : SFSColorUtils.getParsedColor(sfDrivenColor, context, defaultColor, true);
    }
}
