package net.one97.paytm.design.element.nudge;

import Kc.LNd998w;
import Kc.Lx1jI;
import Kc.N1vNRFSd;
import Pc.W7Cnq5;
import Yc.AAnYcst;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.element.nudge.PaytmNudgeContentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jq\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001b\u0010(\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001b\u0010+\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!R\u001b\u0010.\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010!R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u001f\u001a\u0004\b6\u00107R\u001b\u0010;\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001f\u001a\u0004\b:\u00107R\u001b\u0010>\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u001f\u001a\u0004\b=\u00102R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u001f\u001a\u0004\bA\u0010BR\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010E¨\u0006I"}, d2 = {"Lnet/one97/paytm/design/element/nudge/PaytmNudgeContentView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "title", "subtitle", "buttonText", "", "startIconResId", "Lkotlin/Function0;", "", "onDismiss", "onButtonClick", "", "showEndIcon", "endIconResId", "LNc/AAnYcst;", "nudgeType", "eTQUrp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZILNc/AAnYcst;)V", "hasStartIcon", "hasSubtitle", "hasButton", "hasEndIcon", "isFloatingNudge", "bsO5Vo", "(ZZZZZ)V", "njNibPNp", "Lkotlin/Lazy;", "getDimen4dp", "()I", "dimen4dp", "vo5p9AUA", "getDimen8dp", "dimen8dp", "gmzPK", "getDimen12dp", "dimen12dp", "zYD7SXW6", "getDimen20dp", "dimen20dp", "xINpNt2d", "getDimen40dp", "dimen40dp", "Landroid/widget/ImageView;", "fdmP9GD", "getIconView", "()Landroid/widget/ImageView;", "iconView", "Lnet/one97/paytm/design/element/PaytmTextView;", "vskcqLTQ", "getTitleTextView", "()Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "pz7TsV", "getSubtitleTextView", "subtitleTextView", "dNE3s", "getCloseButton", "closeButton", "Landroid/widget/TextView;", "i2VlO", "getButtonView", "()Landroid/widget/TextView;", "buttonView", "zigsCJW", "Lkotlin/jvm/functions/Function0;", "onDismissListener", "ca3iT", "onButtonClickListener", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmNudgeContentView extends ConstraintLayout {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Function0 onButtonClickListener;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy closeButton;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy iconView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy dimen12dp;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy buttonView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy dimen4dp;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy subtitleTextView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy dimen8dp;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy titleTextView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy dimen40dp;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy dimen20dp;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Function0 onDismissListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmNudgeContentView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dimen4dp = LazyKt.lazy(new Function0() { // from class: Nc.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeContentView.gA0EO(this.njNibPNp));
            }
        });
        this.dimen8dp = LazyKt.lazy(new Function0() { // from class: Nc.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeContentView.fk0tr(this.njNibPNp));
            }
        });
        this.dimen12dp = LazyKt.lazy(new Function0() { // from class: Nc.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeContentView.nyeBEo(this.njNibPNp));
            }
        });
        this.dimen20dp = LazyKt.lazy(new Function0() { // from class: Nc.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeContentView.wtGiK9b(this.njNibPNp));
            }
        });
        this.dimen40dp = LazyKt.lazy(new Function0() { // from class: Nc.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeContentView.jdF33N(this.njNibPNp));
            }
        });
        this.iconView = LazyKt.lazy(new Function0() { // from class: Nc.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeContentView.z3luKc(context, this);
            }
        });
        this.titleTextView = LazyKt.lazy(new Function0() { // from class: Nc.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeContentView.ceTXybVl(context);
            }
        });
        this.subtitleTextView = LazyKt.lazy(new Function0() { // from class: Nc.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeContentView.egsKh(context);
            }
        });
        this.closeButton = LazyKt.lazy(new Function0() { // from class: Nc.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeContentView.eImdmIyv(context, this);
            }
        });
        this.buttonView = LazyKt.lazy(new Function0() { // from class: Nc.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeContentView.sMxPLer(context, this);
            }
        });
        setId(View.generateViewId());
    }

    public static final void c1pvtY(PaytmNudgeContentView paytmNudgeContentView, View view) {
        Function0 function0 = paytmNudgeContentView.onButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function1 = paytmNudgeContentView.onDismissListener;
        if (function1 != null) {
            function1.invoke();
        }
    }

    public static final PaytmTextView ceTXybVl(Context context) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setId(View.generateViewId());
        paytmTextView.setTextAppearance(context, Lx1jI.Body_Bold);
        paytmTextView.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        paytmTextView.setMaxLines(2);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        return paytmTextView;
    }

    public static final ImageView eImdmIyv(Context context, final PaytmNudgeContentView paytmNudgeContentView) {
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        imageView.setImageResource(N1vNRFSd.pods_close);
        imageView.setLayoutParams(new ConstraintLayout.LayoutParams(paytmNudgeContentView.getDimen20dp(), paytmNudgeContentView.getDimen20dp()));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Nc.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmNudgeContentView.mK94T(this.njNibPNp, view);
            }
        });
        return imageView;
    }

    public static final PaytmTextView egsKh(Context context) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setId(View.generateViewId());
        paytmTextView.setTextAppearance(context, Lx1jI.Subtext_Medium);
        paytmTextView.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        paytmTextView.setMaxLines(4);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        return paytmTextView;
    }

    public static final int fk0tr(PaytmNudgeContentView paytmNudgeContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeContentView, LNd998w.dimen_8dp);
    }

    public static final int gA0EO(PaytmNudgeContentView paytmNudgeContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeContentView, LNd998w.dimen_04);
    }

    private final TextView getButtonView() {
        return (TextView) this.buttonView.getValue();
    }

    private final ImageView getCloseButton() {
        return (ImageView) this.closeButton.getValue();
    }

    private final int getDimen12dp() {
        return ((Number) this.dimen12dp.getValue()).intValue();
    }

    private final int getDimen20dp() {
        return ((Number) this.dimen20dp.getValue()).intValue();
    }

    private final int getDimen40dp() {
        return ((Number) this.dimen40dp.getValue()).intValue();
    }

    private final int getDimen4dp() {
        return ((Number) this.dimen4dp.getValue()).intValue();
    }

    private final int getDimen8dp() {
        return ((Number) this.dimen8dp.getValue()).intValue();
    }

    private final ImageView getIconView() {
        return (ImageView) this.iconView.getValue();
    }

    private final PaytmTextView getSubtitleTextView() {
        return (PaytmTextView) this.subtitleTextView.getValue();
    }

    private final PaytmTextView getTitleTextView() {
        return (PaytmTextView) this.titleTextView.getValue();
    }

    public static final int jdF33N(PaytmNudgeContentView paytmNudgeContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeContentView, LNd998w.dimen_40dp);
    }

    public static final void mK94T(PaytmNudgeContentView paytmNudgeContentView, View view) {
        Function0 function0 = paytmNudgeContentView.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final int nyeBEo(PaytmNudgeContentView paytmNudgeContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeContentView, LNd998w.dimen_12dp);
    }

    public static final TextView sMxPLer(Context context, final PaytmNudgeContentView paytmNudgeContentView) {
        TextView textView = new TextView(context);
        textView.setId(View.generateViewId());
        textView.setTextAppearance(Lx1jI.Subtext);
        textView.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        textView.setOnClickListener(new View.OnClickListener() { // from class: Nc.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmNudgeContentView.c1pvtY(this.njNibPNp, view);
            }
        });
        textView.setTextColor(RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.black));
        textView.setBackground(RFQ3AA8.osx7Pl0E(context, N1vNRFSd.rounded_white_button));
        textView.setPadding(paytmNudgeContentView.getDimen12dp(), paytmNudgeContentView.getDimen8dp(), paytmNudgeContentView.getDimen12dp(), paytmNudgeContentView.getDimen8dp());
        textView.setIncludeFontPadding(false);
        return textView;
    }

    public static final int wtGiK9b(PaytmNudgeContentView paytmNudgeContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeContentView, LNd998w.dimen_20dp);
    }

    public static final ImageView z3luKc(Context context, PaytmNudgeContentView paytmNudgeContentView) {
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(new ConstraintLayout.LayoutParams(paytmNudgeContentView.getDimen40dp(), paytmNudgeContentView.getDimen40dp()));
        return imageView;
    }

    public final void bsO5Vo(boolean hasStartIcon, boolean hasSubtitle, boolean hasButton, boolean hasEndIcon, boolean isFloatingNudge) {
        if (hasStartIcon) {
            ImageView iconView = getIconView();
            addView(iconView);
            AAnYcst.mTWLV(iconView, 0, 1, null);
            AAnYcst.oyaOvpOs(iconView);
            AAnYcst.aXYSYCVY(iconView);
        }
        PaytmTextView titleTextView = getTitleTextView();
        addView(titleTextView);
        if (hasStartIcon) {
            AAnYcst.rJCQt16(titleTextView, getIconView(), getDimen8dp());
        } else {
            AAnYcst.mTWLV(titleTextView, 0, 1, null);
        }
        AAnYcst.oyaOvpOs(titleTextView);
        AAnYcst.uTIfLNK0(titleTextView, 0.0f);
        AAnYcst.dUI84(titleTextView, true);
        if (!isFloatingNudge && hasButton) {
            AAnYcst.zPJpxWz(titleTextView, getButtonView(), getDimen8dp());
        } else if (hasEndIcon) {
            AAnYcst.zPJpxWz(titleTextView, getCloseButton(), getDimen8dp());
        } else {
            AAnYcst.rjljd6i(titleTextView, 0, 1, null);
        }
        if (!hasSubtitle) {
            AAnYcst.aXYSYCVY(titleTextView);
        }
        if (hasSubtitle) {
            PaytmTextView subtitleTextView = getSubtitleTextView();
            addView(subtitleTextView);
            AAnYcst.rtsRj(subtitleTextView, getTitleTextView(), 0, 2, null);
            AAnYcst.n84TFkA9(subtitleTextView, getTitleTextView(), getDimen4dp());
            AAnYcst.aXYSYCVY(subtitleTextView);
            AAnYcst.dUI84(subtitleTextView, true);
            AAnYcst.uTIfLNK0(subtitleTextView, 0.0f);
            if (!isFloatingNudge && hasButton) {
                AAnYcst.zPJpxWz(subtitleTextView, getButtonView(), getDimen8dp());
            } else if (hasEndIcon) {
                AAnYcst.zPJpxWz(subtitleTextView, getCloseButton(), getDimen8dp());
            } else {
                AAnYcst.rjljd6i(subtitleTextView, 0, 1, null);
            }
        }
        if (!isFloatingNudge && hasButton) {
            TextView buttonView = getButtonView();
            addView(buttonView);
            if (hasEndIcon) {
                AAnYcst.zPJpxWz(buttonView, getCloseButton(), getDimen4dp());
            } else {
                AAnYcst.rjljd6i(buttonView, 0, 1, null);
            }
            AAnYcst.oyaOvpOs(buttonView);
            AAnYcst.aXYSYCVY(buttonView);
        }
        if (hasEndIcon) {
            ImageView closeButton = getCloseButton();
            addView(closeButton);
            if (isFloatingNudge) {
                AAnYcst.eImdmIyv(closeButton, 0.0f);
            }
            AAnYcst.rjljd6i(closeButton, 0, 1, null);
            AAnYcst.oyaOvpOs(closeButton);
            AAnYcst.aXYSYCVY(closeButton);
        }
    }

    public final void eTQUrp(String title, String subtitle, String buttonText, Integer startIconResId, Function0 onDismiss, Function0 onButtonClick, boolean showEndIcon, int endIconResId, Nc.AAnYcst nudgeType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(nudgeType, "nudgeType");
        int iELbhX59K = RFQ3AA8.eLbhX59K(getContext(), Kc.RFQ3AA8.white);
        this.onDismissListener = onDismiss;
        this.onButtonClickListener = onButtonClick;
        setBackground(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.nudge_bg));
        setPadding(getDimen12dp(), getDimen12dp(), getDimen12dp(), getDimen12dp());
        int i10 = 8;
        if (startIconResId != null) {
            ImageView iconView = getIconView();
            iconView.setImageResource(startIconResId.intValue());
            iconView.setVisibility(0);
        } else {
            getIconView().setVisibility(8);
        }
        PaytmTextView titleTextView = getTitleTextView();
        titleTextView.setText(title);
        titleTextView.setTextColor(iELbhX59K);
        titleTextView.setIncludeFontPadding(false);
        PaytmTextView subtitleTextView = getSubtitleTextView();
        subtitleTextView.setText(subtitle);
        subtitleTextView.setTextColor(iELbhX59K);
        if (subtitle != null && subtitle.length() != 0) {
            i10 = 0;
        }
        subtitleTextView.setVisibility(i10);
        subtitleTextView.setIncludeFontPadding(false);
        if (showEndIcon) {
            ImageView closeButton = getCloseButton();
            closeButton.setImageResource(endIconResId);
            closeButton.setImageTintList(ColorStateList.valueOf(iELbhX59K));
        }
        if (buttonText != null && buttonText.length() != 0) {
            getButtonView().setText(buttonText);
        }
        bsO5Vo(startIconResId != null, !(subtitle == null || subtitle.length() == 0), !(buttonText == null || buttonText.length() == 0), showEndIcon, nudgeType == Nc.AAnYcst.FLOATING);
    }
}
