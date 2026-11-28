package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0011JK\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/TopSnackbar;", "", "<init>", "()V", "snackBarView", "Landroid/view/View;", "show", "", SFConstants.VIEW, "message", "", "duration", "", "bgColor", "", "txtColor", "imageResource", "(Landroid/view/View;Ljava/lang/CharSequence;JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "showSaveNewCardSnackBar", "hideTopSnackBarView", "hideSnackBar", "Ljava/lang/Runnable;", "context", "Landroid/content/Context;", "findSuitableParent", "Landroid/view/ViewGroup;", "v", "findSuitableSaveNewCardParent", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopSnackbar {
    private View snackBarView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/TopSnackbar$Companion;", "", "<init>", "()V", "resolveColor", "", "context", "Landroid/content/Context;", "color", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int resolveColor(Context context, int color) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                return fc6oya3h.RFQ3AA8.eLbhX59K(context, color);
            } catch (Resources.NotFoundException unused) {
                return color;
            }
        }

        private Companion() {
        }
    }

    private final ViewGroup findSuitableParent(View v10) {
        ViewGroup viewGroup = null;
        while (!(v10 instanceof CoordinatorLayout)) {
            if (v10 instanceof FrameLayout) {
                if (((FrameLayout) v10).getId() == 16908290) {
                    return (ViewGroup) v10;
                }
                viewGroup = (ViewGroup) v10;
            }
            if (v10 != null) {
                Object parent = v10.getParent();
                v10 = parent instanceof View ? (View) parent : null;
            }
            if (v10 == null) {
                System.out.print((Object) (viewGroup == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : "not-null"));
                return viewGroup;
            }
        }
        return (ViewGroup) v10;
    }

    private final ViewGroup findSuitableSaveNewCardParent(View v10) {
        ViewGroup viewGroup = null;
        while (!(v10 instanceof CoordinatorLayout) && !(v10 instanceof RelativeLayout)) {
            if (v10 instanceof FrameLayout) {
                if (((FrameLayout) v10).getId() == 16908290) {
                    return (ViewGroup) v10;
                }
                viewGroup = (ViewGroup) v10;
            }
            if (v10 != null) {
                Object parent = v10.getParent();
                v10 = parent instanceof View ? (View) parent : null;
            }
            if (v10 == null) {
                System.out.print((Object) (viewGroup == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : "not-null"));
                return viewGroup;
            }
        }
        return (ViewGroup) v10;
    }

    private final Runnable hideSnackBar(Context context) {
        return new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                TopSnackbar.hideSnackBar$lambda$4(this.njNibPNp);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideSnackBar$lambda$4(TopSnackbar topSnackbar) {
        View view = topSnackbar.snackBarView;
        if (view != null) {
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                view = null;
            }
            if (view.isShown()) {
                View view3 = topSnackbar.snackBarView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                } else {
                    view2 = view3;
                }
                view2.setVisibility(8);
            }
        }
    }

    @JvmStatic
    public static final int resolveColor(Context context, int i10) {
        return INSTANCE.resolveColor(context, i10);
    }

    public static /* synthetic */ void show$default(TopSnackbar topSnackbar, View view, CharSequence charSequence, long j10, Integer num, Integer num2, Integer num3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = 10000;
        }
        topSnackbar.show(view, charSequence, j10, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : num3);
    }

    public static /* synthetic */ void showSaveNewCardSnackBar$default(TopSnackbar topSnackbar, View view, CharSequence charSequence, long j10, Integer num, Integer num2, Integer num3, int i10, Object obj) throws IllegalAccessException {
        if ((i10 & 4) != 0) {
            j10 = 10000;
        }
        topSnackbar.showSaveNewCardSnackBar(view, charSequence, j10, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : num3);
    }

    public final void hideTopSnackBarView() {
        View view = null;
        new Handler(Looper.getMainLooper()).removeCallbacksAndMessages(null);
        View view2 = this.snackBarView;
        if (view2 != null) {
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            } else {
                view = view2;
            }
            view.setVisibility(8);
        }
    }

    public final void show(View view, CharSequence message) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        show$default(this, view, message, 0L, null, null, null, 60, null);
    }

    public final void showSaveNewCardSnackBar(View view, CharSequence message) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        showSaveNewCardSnackBar$default(this, view, message, 0L, null, null, null, 60, null);
    }

    public final void show(View view, CharSequence message, long j10) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        show$default(this, view, message, j10, null, null, null, 56, null);
    }

    public final void showSaveNewCardSnackBar(View view, CharSequence message, long j10) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        showSaveNewCardSnackBar$default(this, view, message, j10, null, null, null, 56, null);
    }

    public final void show(View view, CharSequence message, long j10, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        show$default(this, view, message, j10, num, null, null, 48, null);
    }

    public final void showSaveNewCardSnackBar(View view, CharSequence message, long j10, Integer num) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        showSaveNewCardSnackBar$default(this, view, message, j10, num, null, null, 48, null);
    }

    public final void show(View view, CharSequence message, long j10, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        show$default(this, view, message, j10, num, num2, null, 32, null);
    }

    public final void showSaveNewCardSnackBar(View view, CharSequence message, long j10, Integer num, Integer num2) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        showSaveNewCardSnackBar$default(this, view, message, j10, num, num2, null, 32, null);
    }

    public final void show(View view, CharSequence message, long duration, Integer bgColor, Integer txtColor, Integer imageResource) {
        int iColor;
        int iColor2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        View view2 = null;
        if (this.snackBarView == null) {
            ViewGroup viewGroupFindSuitableParent = findSuitableParent(view);
            if (viewGroupFindSuitableParent != null) {
                View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.pg_successpayment_snackbar, viewGroupFindSuitableParent, false);
                this.snackBarView = viewInflate;
                if (viewInflate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                    viewInflate = null;
                }
                viewGroupFindSuitableParent.addView(viewInflate, -1, -2);
            } else {
                throw new IllegalAccessException("unable to find view parent to add snackbar");
            }
        }
        View view3 = this.snackBarView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view3 = null;
        }
        if (view3.isShown()) {
            hideTopSnackBarView();
        }
        View view4 = this.snackBarView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view4 = null;
        }
        TextView textView = (TextView) view4.findViewById(R.id.textMessage);
        textView.setText(message);
        if (txtColor != null) {
            Companion companion = INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iColor = companion.resolveColor(context, txtColor.intValue());
        } else {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iColor = SafeColors.color(context2, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light);
        }
        textView.setTextColor(iColor);
        if (imageResource != null) {
            View view5 = this.snackBarView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                view5 = null;
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) view5.findViewById(R.id.img_logo);
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageResource(imageResource.intValue());
        }
        View view6 = this.snackBarView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view6 = null;
        }
        if (bgColor != null) {
            Companion companion2 = INSTANCE;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iColor2 = companion2.resolveColor(context3, bgColor.intValue());
        } else {
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iColor2 = SafeColors.color(context4, Kc.AAnYcst.backgroundPositiveStrong, R.color.pg_background_positive_strong);
        }
        view6.setBackgroundColor(iColor2);
        View view7 = this.snackBarView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
        } else {
            view2 = view7;
        }
        view2.setVisibility(0);
        Handler handler = new Handler(Looper.getMainLooper());
        Context context5 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        handler.postDelayed(hideSnackBar(context5), duration);
    }

    public final void showSaveNewCardSnackBar(View view, CharSequence message, long duration, Integer bgColor, Integer txtColor, Integer imageResource) throws IllegalAccessException {
        int iColor;
        int iColor2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        View view2 = null;
        if (this.snackBarView == null) {
            ViewGroup viewGroupFindSuitableSaveNewCardParent = findSuitableSaveNewCardParent(view);
            if (viewGroupFindSuitableSaveNewCardParent != null) {
                View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.pg_successpayment_snackbar, viewGroupFindSuitableSaveNewCardParent, false);
                this.snackBarView = viewInflate;
                if (viewInflate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                    viewInflate = null;
                }
                viewGroupFindSuitableSaveNewCardParent.addView(viewInflate, -1, -2);
            } else {
                throw new IllegalAccessException("unable to find view parent to add snackbar");
            }
        }
        View view3 = this.snackBarView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view3 = null;
        }
        if (view3.isShown()) {
            hideTopSnackBarView();
        }
        View view4 = this.snackBarView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view4 = null;
        }
        TextView textView = (TextView) view4.findViewById(R.id.textMessage);
        textView.setText(message);
        if (txtColor != null) {
            Companion companion = INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iColor = companion.resolveColor(context, txtColor.intValue());
        } else {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iColor = SafeColors.color(context2, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light);
        }
        textView.setTextColor(iColor);
        if (imageResource != null) {
            View view5 = this.snackBarView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                view5 = null;
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) view5.findViewById(R.id.img_logo);
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageResource(imageResource.intValue());
        }
        View view6 = this.snackBarView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view6 = null;
        }
        if (bgColor != null) {
            Companion companion2 = INSTANCE;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iColor2 = companion2.resolveColor(context3, bgColor.intValue());
        } else {
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iColor2 = SafeColors.color(context4, Kc.AAnYcst.backgroundPositiveStrong, R.color.pg_background_positive_strong);
        }
        view6.setBackgroundColor(iColor2);
        View view7 = this.snackBarView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
        } else {
            view2 = view7;
        }
        view2.setVisibility(0);
        Handler handler = new Handler(Looper.getMainLooper());
        Context context5 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        handler.postDelayed(hideSnackBar(context5), duration);
    }
}
