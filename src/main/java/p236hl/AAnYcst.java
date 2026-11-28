package p236hl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public MY3jR(View view, Function0 function0) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setVisibility(4);
            Function0 function0 = this.aXYSYCVY;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final int eLbhX59K(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDimensionPixelSize(i10);
    }

    public static final void eszJ2B0a(View view, Activity activity, Point toCenter, float f10, float f11, long j10, Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(toCenter, "toCenter");
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, toCenter.x, toCenter.y, f10, f11);
        animatorCreateCircularReveal.setDuration(j10);
        animatorCreateCircularReveal.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorCreateCircularReveal.addListener(new MY3jR(view, function0));
        animatorCreateCircularReveal.start();
    }

    public static /* synthetic */ View ivfTYNl(ViewGroup viewGroup, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return zDWsfFRp(viewGroup, i10, z10);
    }

    public static final void osx7Pl0E(TextView textView, String text) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        textView.setText(Html.fromHtml(text, 63));
    }

    public static final View zDWsfFRp(ViewGroup viewGroup, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, z10);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
