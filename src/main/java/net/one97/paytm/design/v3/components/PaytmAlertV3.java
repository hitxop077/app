package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.Lx1jI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.v3.components.PaytmAlertV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\rJ\u0019\u0010\u001f\u001a\u00020\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\rJ\u0017\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b$\u0010\u001aJ\u0017\u0010%\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b%\u0010\u001aJ\u0017\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b+\u0010)J!\u0010,\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u0010/J\u000f\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b2\u0010/J\u000f\u00103\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u0010/J\u0017\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010/J\u000f\u00109\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010/J\u000f\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010/J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0015J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010\u0015J\u000f\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010/R\u0018\u0010@\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010DR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010DR\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010DR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010ZR\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010?R\u0018\u0010k\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010?R\u0018\u0010n\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010mR\u0014\u0010t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010DR\u0014\u0010v\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010DR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{¨\u0006}"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmAlertV3;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "contextType", "", "setContext", "(I)V", SFMiYa.EXTRA_LAYOUT_TYPE, "setLayout", "headerSize", "setHeaderSize", "trailing", "setTrailing", "getAlertV3Trailing", "()I", "getLayout", "", "title", "setTitle", "(Ljava/lang/String;)V", "subtitle", "setSubtitle", "iconRes", "setIcon", "setLeadingIcon", "(Ljava/lang/Integer;)V", "size", "setLeadingIconSize", "text", "setButtonText", "setFilledButtonText", "Landroid/view/View$OnClickListener;", "listener", "setOnIconClickListener", "(Landroid/view/View$OnClickListener;)V", "setOnFilledButtonClickListener", "setOnStrokeButtonClickListener", "yxejkub", "(Landroid/util/AttributeSet;I)V", "oyaOvpOs", "()V", "rtsRj", "n84TFkA9", "sMxPLer", "bsO5Vo", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "subtitleParams", "setSubtitleEndConstraints", "(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;)V", "c1pvtY", "eImdmIyv", "setupClickListeners", "getTextAppearanceForSize", "getSubtitleTextAppearanceForSize", "updateVisibility", "njNibPNp", "Ljava/lang/String;", "titleText", "vo5p9AUA", "subtitleText", "gmzPK", "I", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "zYD7SXW6", "leadingIcon", "xINpNt2d", "leadingIconSize", "fdmP9GD", "alertV3Size", "vskcqLTQ", "alertV3Trailing", "pz7TsV", "alertV3Context", "dNE3s", "alertV3Layout", "Lnet/one97/paytm/design/v3/components/PaytmButtonV3;", "i2VlO", "Lnet/one97/paytm/design/v3/components/PaytmButtonV3;", "strokeButton", "zigsCJW", "filledButton", "Landroid/widget/ImageView;", "ca3iT", "Landroid/widget/ImageView;", "iconView", "Landroid/widget/LinearLayout;", "bBHqyf", "Landroid/widget/LinearLayout;", "leadingIconContainer", "xnFvJEz", "leadingIconView", "Lnet/one97/paytm/design/element/PaytmTextView;", "cOkM2", "Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "sRtu3PUY", "subtitleTextView", "ytgMq", "strokeButtonText", "lw3QOa", "filledButtonText", "qLTwSRg", "Landroid/view/View$OnClickListener;", "onIconClickListener", "kEFka3", "onStrokeButtonClickListener", "nhkrxQ", "onFilledButtonClickListener", "gzG2nSGx", "titleTextColor", "aunfN", "subtitleTextColor", "Landroid/content/res/ColorStateList;", "lxTJQA", "Lkotlin/Lazy;", "getIconColor", "()Landroid/content/res/ColorStateList;", "iconColor", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmAlertV3 extends ConstraintLayout {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final int subtitleTextColor;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final LinearLayout leadingIconContainer;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final PaytmTextView titleTextView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final ImageView iconView;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int alertV3Layout;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int alertV3Size;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int icon;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final int titleTextColor;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final PaytmButtonV3 strokeButton;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public View.OnClickListener onStrokeButtonClickListener;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String filledButtonText;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy iconColor;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public View.OnClickListener onFilledButtonClickListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String titleText;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int alertV3Context;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public View.OnClickListener onIconClickListener;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final PaytmTextView subtitleTextView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String subtitleText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int alertV3Trailing;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int leadingIconSize;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final ImageView leadingIconView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String strokeButtonText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int leadingIcon;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final PaytmButtonV3 filledButton;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmAlertV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ColorStateList getIconColor() {
        return (ColorStateList) this.iconColor.getValue();
    }

    private final int getSubtitleTextAppearanceForSize() {
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return n1vNRFSd.ivfTYNl(context, AAnYcst.paytmTextAppearanceSubTextRegular, "PaytmAlertV3SubtitleTextAppearance");
    }

    private final int getTextAppearanceForSize() {
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return n1vNRFSd.ivfTYNl(context, AAnYcst.paytmTextAppearanceSubTextBold, "PaytmAlertV3TitleTextAppearance");
    }

    public static final void jAM6dcNA(PaytmAlertV3 paytmAlertV3, View view) {
        View.OnClickListener onClickListener = paytmAlertV3.onFilledButtonClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static final void mTWLV(PaytmAlertV3 paytmAlertV3, View view) {
        View.OnClickListener onClickListener = paytmAlertV3.onIconClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static final void rJCQt16(PaytmAlertV3 paytmAlertV3, View view) {
        View.OnClickListener onClickListener = paytmAlertV3.onStrokeButtonClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static /* synthetic */ void setContext$default(PaytmAlertV3 paytmAlertV3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmAlertV3.alertV3Context;
        }
        paytmAlertV3.setContext(i10);
    }

    public static /* synthetic */ void setHeaderSize$default(PaytmAlertV3 paytmAlertV3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmAlertV3.alertV3Size;
        }
        paytmAlertV3.setHeaderSize(i10);
    }

    public static /* synthetic */ void setLayout$default(PaytmAlertV3 paytmAlertV3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmAlertV3.alertV3Layout;
        }
        paytmAlertV3.setLayout(i10);
    }

    public static /* synthetic */ void setLeadingIcon$default(PaytmAlertV3 paytmAlertV3, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        paytmAlertV3.setLeadingIcon(num);
    }

    private final void setSubtitleEndConstraints(ConstraintLayout.LayoutParams subtitleParams) {
        int i10 = this.alertV3Trailing;
        if (i10 == 0) {
            subtitleParams.n84TFkA9 = this.iconView.getId();
            subtitleParams.bsO5Vo = -1;
            return;
        }
        if (i10 == 1) {
            subtitleParams.n84TFkA9 = this.strokeButton.getId();
            subtitleParams.bsO5Vo = -1;
        } else if (i10 == 2) {
            subtitleParams.n84TFkA9 = this.filledButton.getId();
            subtitleParams.bsO5Vo = -1;
        } else if (i10 != 3) {
            subtitleParams.n84TFkA9 = -1;
            subtitleParams.bsO5Vo = 0;
        } else {
            subtitleParams.n84TFkA9 = this.filledButton.getId();
            subtitleParams.bsO5Vo = -1;
        }
    }

    public static /* synthetic */ void setTrailing$default(PaytmAlertV3 paytmAlertV3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmAlertV3.alertV3Trailing;
        }
        paytmAlertV3.setTrailing(i10);
    }

    private final void setupClickListeners() {
        this.iconView.setOnClickListener(new View.OnClickListener() { // from class: dd.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmAlertV3.mTWLV(this.njNibPNp, view);
            }
        });
        this.strokeButton.setOnClickListener(new View.OnClickListener() { // from class: dd.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmAlertV3.rJCQt16(this.njNibPNp, view);
            }
        });
        this.filledButton.setOnClickListener(new View.OnClickListener() { // from class: dd.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmAlertV3.jAM6dcNA(this.njNibPNp, view);
            }
        });
    }

    public static final ColorStateList uYRSwDm(PaytmAlertV3 paytmAlertV3) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmAlertV3, AAnYcst.iconNeutralStrong));
    }

    public final void bsO5Vo() {
        ViewGroup.LayoutParams layoutParams = this.subtitleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        setSubtitleEndConstraints(layoutParams2);
        String str = this.titleText;
        if (str == null || StringsKt.isBlank(str)) {
            layoutParams2.rjljd6i = 0;
            layoutParams2.q1ORKN = 0;
            layoutParams2.zPJpxWz = -1;
        } else {
            layoutParams2.rjljd6i = -1;
            layoutParams2.q1ORKN = -1;
            layoutParams2.zPJpxWz = this.titleTextView.getId();
        }
        String str2 = this.subtitleText;
        if (str2 == null || StringsKt.isBlank(str2)) {
            this.subtitleTextView.setVisibility(8);
        } else {
            this.subtitleTextView.setVisibility(0);
        }
        this.subtitleTextView.setLayoutParams(layoutParams2);
        c1pvtY();
    }

    public final void c1pvtY() {
        ViewGroup.LayoutParams layoutParams = this.iconView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.rjljd6i = 0;
        layoutParams2.q1ORKN = 0;
        layoutParams2.zPJpxWz = -1;
        this.iconView.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.filledButton.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        layoutParams4.rjljd6i = 0;
        layoutParams4.q1ORKN = 0;
        layoutParams4.zPJpxWz = -1;
        this.filledButton.setLayoutParams(layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = this.strokeButton.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
        layoutParams6.rjljd6i = 0;
        layoutParams6.q1ORKN = 0;
        layoutParams6.zPJpxWz = -1;
        this.strokeButton.setLayoutParams(layoutParams6);
    }

    public final void eImdmIyv() {
        this.iconView.setVisibility(8);
        this.strokeButton.setVisibility(8);
        this.filledButton.setVisibility(8);
        int i10 = this.alertV3Trailing;
        if (i10 == 0) {
            this.iconView.setVisibility(0);
            return;
        }
        if (i10 == 1) {
            this.strokeButton.setVisibility(0);
            return;
        }
        if (i10 == 2) {
            this.filledButton.setVisibility(0);
        } else {
            if (i10 != 3) {
                return;
            }
            this.iconView.setVisibility(0);
            this.filledButton.setVisibility(0);
        }
    }

    public final int getAlertV3Trailing() {
        return this.alertV3Trailing;
    }

    /* JADX INFO: renamed from: getLayout, reason: from getter */
    public final int getAlertV3Layout() {
        return this.alertV3Layout;
    }

    public final void n84TFkA9() {
        if (this.leadingIcon == 0) {
            ViewGroup.LayoutParams layoutParams = this.titleTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.oyaOvpOs = 0;
            layoutParams2.rtsRj = -1;
            layoutParams2.setMarginStart(0);
            this.titleTextView.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = this.subtitleTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.oyaOvpOs = 0;
            layoutParams4.rtsRj = -1;
            layoutParams4.setMarginStart(0);
            this.subtitleTextView.setLayoutParams(layoutParams4);
            return;
        }
        ViewGroup.LayoutParams layoutParams5 = this.titleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
        layoutParams6.oyaOvpOs = -1;
        layoutParams6.rtsRj = this.leadingIconContainer.getId();
        int i10 = LNd998w.dimen_8dp;
        layoutParams6.setMarginStart(W7Cnq5.aXYSYCVY(this, i10));
        this.titleTextView.setLayoutParams(layoutParams6);
        ViewGroup.LayoutParams layoutParams7 = this.subtitleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
        layoutParams8.oyaOvpOs = -1;
        layoutParams8.rtsRj = this.leadingIconContainer.getId();
        layoutParams8.setMarginStart(W7Cnq5.aXYSYCVY(this, i10));
        this.subtitleTextView.setLayoutParams(layoutParams8);
    }

    public final void oyaOvpOs() {
        int iAXYSYCVY;
        int i10 = this.alertV3Context;
        boolean z10 = true;
        if (i10 == 0) {
            iAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.backgroundPrimaryWeak, "PaytmAlertV3Primary");
        } else if (i10 == 1) {
            iAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.backgroundPositiveWeak, "PaytmAlertV3Positive");
        } else if (i10 != 2) {
            iAXYSYCVY = i10 != 3 ? XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.backgroundPrimaryWeak, "PaytmAlertV3Default") : XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.backgroundNoticeWeak, "PaytmAlertV3Notice");
        } else {
            iAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.backgroundNegativeWeak, "PaytmAlertV3Negative");
        }
        int i11 = this.alertV3Layout;
        float fAXYSYCVY = 0.0f;
        if (i11 != 0 && i11 == 1) {
            fAXYSYCVY = W7Cnq5.aXYSYCVY(this, LNd998w.radius_max);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(fAXYSYCVY);
        gradientDrawable.setColor(iAXYSYCVY);
        setBackground(gradientDrawable);
        String str = this.titleText;
        boolean z11 = str == null || StringsKt.isBlank(str);
        String str2 = this.subtitleText;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            z10 = false;
        }
        if (z11 && z10) {
            setPadding(0, 0, 0, 0);
            return;
        }
        int i12 = LNd998w.dimen_12dp;
        setPadding(W7Cnq5.aXYSYCVY(this, i12), W7Cnq5.aXYSYCVY(this, i12), W7Cnq5.aXYSYCVY(this, i12), W7Cnq5.aXYSYCVY(this, i12));
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void rtsRj() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams.oyaOvpOs = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = W7Cnq5.aXYSYCVY(this, LNd998w.dimen_12dp);
        this.leadingIconContainer.setLayoutParams(layoutParams);
        int i10 = LNd998w.dimen_16dp;
        this.leadingIconView.setLayoutParams(new LinearLayout.LayoutParams(W7Cnq5.aXYSYCVY(this, i10), W7Cnq5.aXYSYCVY(this, i10)));
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams2.oyaOvpOs = 0;
        layoutParams2.rjljd6i = 0;
        layoutParams2.q1ORKN = 0;
        layoutParams2.z3luKc = 0.0f;
        int i11 = this.alertV3Trailing;
        if (i11 == 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = this.iconView.getId();
        } else if (i11 == 1) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = this.strokeButton.getId();
        } else if (i11 == 2) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = this.filledButton.getId();
        } else if (i11 != 3) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.bsO5Vo = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.6f;
            layoutParams2.n84TFkA9 = this.filledButton.getId();
        }
        this.titleTextView.setLayoutParams(layoutParams2);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams3.oyaOvpOs = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = W7Cnq5.aXYSYCVY(this, LNd998w.dimen_2dp);
        this.subtitleTextView.setLayoutParams(layoutParams3);
        int i12 = LNd998w.dimen_24dp;
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(W7Cnq5.aXYSYCVY(this, i12), W7Cnq5.aXYSYCVY(this, i12));
        layoutParams4.bsO5Vo = 0;
        layoutParams4.rjljd6i = 0;
        layoutParams4.q1ORKN = 0;
        this.iconView.setLayoutParams(layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams5.n84TFkA9 = this.iconView.getId();
        layoutParams5.rjljd6i = 0;
        layoutParams5.q1ORKN = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams5).width = -2;
        layoutParams5.myMyVU = 0.0f;
        int i13 = LNd998w.dimen_8dp;
        layoutParams5.setMarginEnd(W7Cnq5.aXYSYCVY(this, i13));
        this.filledButton.setLayoutParams(layoutParams5);
        ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams6.n84TFkA9 = this.iconView.getId();
        layoutParams6.rjljd6i = 0;
        layoutParams6.q1ORKN = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams6).width = -2;
        layoutParams6.myMyVU = 0.0f;
        layoutParams6.setMarginEnd(W7Cnq5.aXYSYCVY(this, i13));
        this.strokeButton.setLayoutParams(layoutParams6);
        n84TFkA9();
        sMxPLer();
        bsO5Vo();
    }

    public final void sMxPLer() {
        ViewGroup.LayoutParams layoutParams = this.titleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int i10 = this.alertV3Trailing;
        if (i10 == 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = this.iconView.getId();
            layoutParams2.bsO5Vo = -1;
            layoutParams2.setMarginEnd(W7Cnq5.aXYSYCVY(this, LNd998w.dimen_8dp));
        } else if (i10 == 1) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = this.strokeButton.getId();
            layoutParams2.bsO5Vo = -1;
            layoutParams2.setMarginEnd(W7Cnq5.aXYSYCVY(this, LNd998w.dimen_8dp));
        } else if (i10 == 2) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = this.filledButton.getId();
            layoutParams2.bsO5Vo = -1;
            layoutParams2.setMarginEnd(W7Cnq5.aXYSYCVY(this, LNd998w.dimen_8dp));
        } else if (i10 != 3) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.0f;
            layoutParams2.n84TFkA9 = -1;
            layoutParams2.bsO5Vo = 0;
            layoutParams2.setMarginEnd(0);
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.6f;
            layoutParams2.n84TFkA9 = this.filledButton.getId();
            layoutParams2.bsO5Vo = -1;
            layoutParams2.setMarginEnd(W7Cnq5.aXYSYCVY(this, LNd998w.dimen_8dp));
        }
        String str = this.subtitleText;
        if (str == null || StringsKt.isBlank(str)) {
            layoutParams2.rjljd6i = 0;
            layoutParams2.q1ORKN = 0;
            layoutParams2.zPJpxWz = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
        } else {
            layoutParams2.rjljd6i = 0;
            layoutParams2.q1ORKN = -1;
            layoutParams2.zPJpxWz = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
        }
        this.titleTextView.setLayoutParams(layoutParams2);
    }

    public final void setButtonText(String text) {
        this.strokeButtonText = text;
        if (text == null || StringsKt.isBlank(text)) {
            this.strokeButton.setVisibility(8);
            return;
        }
        this.strokeButton.setText(text);
        if (this.alertV3Trailing == 1) {
            this.strokeButton.setVisibility(0);
        }
    }

    public final void setContext(int contextType) {
        this.alertV3Context = contextType;
        oyaOvpOs();
    }

    public final void setFilledButtonText(String text) {
        this.filledButtonText = text;
        if (text == null || StringsKt.isBlank(text)) {
            this.filledButton.setVisibility(8);
            return;
        }
        this.filledButton.setText(text);
        int i10 = this.alertV3Trailing;
        if (i10 == 2 || i10 == 3) {
            this.filledButton.setVisibility(0);
        }
    }

    public final void setHeaderSize(int headerSize) {
        this.alertV3Size = headerSize;
        this.titleTextView.setTextAppearance(getTextAppearanceForSize());
    }

    public final void setIcon(int iconRes) {
        this.icon = iconRes;
        if (iconRes == 0) {
            this.iconView.setVisibility(8);
            return;
        }
        this.iconView.setImageResource(iconRes);
        this.iconView.setImageTintList(getIconColor());
        int i10 = this.alertV3Trailing;
        if (i10 == 0 || i10 == 3) {
            this.iconView.setVisibility(0);
        }
    }

    public final void setLayout(int layoutType) {
        this.alertV3Layout = layoutType;
        oyaOvpOs();
    }

    public final void setLeadingIcon(Integer iconRes) {
        if (iconRes == null || iconRes.intValue() == 0) {
            this.leadingIcon = 0;
            this.leadingIconView.setVisibility(8);
        } else {
            this.leadingIcon = iconRes.intValue();
            this.leadingIconView.setImageResource(iconRes.intValue());
            this.leadingIconView.setImageTintList(getIconColor());
            this.leadingIconView.setVisibility(0);
        }
        n84TFkA9();
    }

    public final void setLeadingIconSize(int size) {
        this.leadingIconSize = size;
        int iAXYSYCVY = size == 0 ? W7Cnq5.aXYSYCVY(this, LNd998w.dimen_16dp) : W7Cnq5.aXYSYCVY(this, LNd998w.dimen_25dp);
        ViewGroup.LayoutParams layoutParams = this.leadingIconView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = iAXYSYCVY;
        layoutParams2.height = iAXYSYCVY;
        this.leadingIconView.setLayoutParams(layoutParams2);
    }

    public final void setOnFilledButtonClickListener(View.OnClickListener listener) {
        this.onFilledButtonClickListener = listener;
    }

    public final void setOnIconClickListener(View.OnClickListener listener) {
        this.onIconClickListener = listener;
    }

    public final void setOnStrokeButtonClickListener(View.OnClickListener listener) {
        this.onStrokeButtonClickListener = listener;
    }

    public final void setSubtitle(String subtitle) {
        this.subtitleText = subtitle;
        this.subtitleTextView.setText(subtitle);
        updateVisibility();
        bsO5Vo();
    }

    public final void setTitle(String title) {
        this.titleText = title;
        this.titleTextView.setText(title);
        updateVisibility();
        n84TFkA9();
        bsO5Vo();
    }

    public final void setTrailing(int trailing) {
        this.alertV3Trailing = trailing;
        eImdmIyv();
        rtsRj();
        sMxPLer();
        bsO5Vo();
    }

    public final void updateVisibility() {
        String str = this.titleText;
        boolean z10 = true;
        int i10 = 0;
        boolean z11 = str == null || StringsKt.isBlank(str);
        String str2 = this.subtitleText;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            z10 = false;
        }
        if (z11 && z10) {
            i10 = 8;
        }
        setVisibility(i10);
    }

    public final void yxejkub(AttributeSet attrs, int defStyleAttr) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, Bv3FS.PaytmAlertV3, defStyleAttr, 0);
        this.titleText = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmAlertV3_alertV3Title);
        this.subtitleText = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmAlertV3_alertV3Subtitle);
        this.icon = typedArrayObtainStyledAttributes.getResourceId(Bv3FS.PaytmAlertV3_alertV3Icon, 0);
        this.leadingIcon = typedArrayObtainStyledAttributes.getResourceId(Bv3FS.PaytmAlertV3_alertV3LeadingIcon, 0);
        this.leadingIconSize = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAlertV3_alertV3LeadingIconSize, 0);
        this.alertV3Size = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAlertV3_alertV3Size, 0);
        this.alertV3Trailing = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAlertV3_alertV3Trailing, 0);
        this.alertV3Context = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAlertV3_alertV3Context, 0);
        this.alertV3Layout = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAlertV3_alertV3Layout, 0);
        this.strokeButtonText = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmAlertV3_alertV3ButtonText);
        this.filledButtonText = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmAlertV3_alertV3FilledButtonText);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmAlertV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmAlertV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAlertV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int i11 = AAnYcst.textNeutralStrong;
        int iAXYSYCVY = xbU7b.aXYSYCVY(context, i11, "PaytmAlertV3TitleText");
        this.titleTextColor = iAXYSYCVY;
        int iAXYSYCVY2 = xbU7b.aXYSYCVY(context, i11, "PaytmAlertV3SubtitleText");
        this.subtitleTextColor = iAXYSYCVY2;
        this.iconColor = LazyKt.lazy(new Function0() { // from class: dd.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAlertV3.uYRSwDm(this.njNibPNp);
            }
        });
        PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(context, null, 0, 6, null);
        paytmButtonV3.setId(View.generateViewId());
        PaytmButtonV3.setButtonStyle$default(paytmButtonV3, 1, 2, 0, false, 12, null);
        this.strokeButton = paytmButtonV3;
        PaytmButtonV3 paytmButtonV4 = new PaytmButtonV3(context, null, 0, 6, null);
        paytmButtonV4.setId(View.generateViewId());
        PaytmButtonV3.setButtonStyle$default(paytmButtonV4, 0, 2, 0, false, 12, null);
        this.filledButton = paytmButtonV4;
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        imageView.setImageResource(Kc.N1vNRFSd.pods_close);
        imageView.setImageTintList(getIconColor());
        imageView.setVisibility(8);
        this.iconView = imageView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(View.generateViewId());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(48);
        linearLayout.setPadding(0, W7Cnq5.aXYSYCVY(linearLayout, LNd998w.dimen_3dp), 0, 0);
        this.leadingIconContainer = linearLayout;
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(View.generateViewId());
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setClickable(true);
        imageView2.setFocusable(true);
        imageView2.setVisibility(8);
        this.leadingIconView = imageView2;
        linearLayout.addView(imageView2);
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setId(View.generateViewId());
        Lx1jI.mTWLV(paytmTextView, getTextAppearanceForSize());
        paytmTextView.setTextColor(iAXYSYCVY);
        paytmTextView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        paytmTextView.setEllipsize(truncateAt);
        this.titleTextView = paytmTextView;
        PaytmTextView paytmTextView2 = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView2.setId(View.generateViewId());
        Lx1jI.mTWLV(paytmTextView2, getSubtitleTextAppearanceForSize());
        paytmTextView2.setTextColor(iAXYSYCVY2);
        paytmTextView2.setMaxLines(1);
        paytmTextView2.setEllipsize(truncateAt);
        this.subtitleTextView = paytmTextView2;
        addView(linearLayout);
        addView(paytmTextView);
        addView(paytmTextView2);
        addView(imageView);
        addView(paytmButtonV3);
        addView(paytmButtonV4);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        yxejkub(attributeSet, i10);
        setContext$default(this, 0, 1, null);
        oyaOvpOs();
        paytmTextView.setTextAppearance(getTextAppearanceForSize());
        paytmTextView2.setTextAppearance(getSubtitleTextAppearanceForSize());
        setButtonText(this.strokeButtonText);
        setFilledButtonText(this.filledButtonText);
        setIcon(this.icon);
        setLeadingIcon(Integer.valueOf(this.leadingIcon));
        setLeadingIconSize(this.leadingIconSize);
        rtsRj();
        setupClickListeners();
        updateVisibility();
        imageView2.setImageTintList(getIconColor());
    }
}
