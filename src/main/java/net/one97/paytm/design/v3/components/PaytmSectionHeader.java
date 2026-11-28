package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.JQAVH;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.Lx1jI;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.v3.components.PaytmSectionHeader;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001bJ\u0017\u0010!\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b!\u0010$J\u0017\u0010&\u001a\u00020\n2\b\b\u0001\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b&\u0010$J\u0017\u0010)\u001a\u00020\n2\b\b\u0001\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010)\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b)\u0010,J\u0017\u0010-\u001a\u00020\n2\b\b\u0001\u0010(\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\u001bJ\u0017\u0010-\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b-\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u0010\u001fJ\u0017\u00101\u001a\u00020\n2\b\b\u0001\u00100\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u001bJ\u0017\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b1\u0010$J\u0017\u00103\u001a\u00020\n2\b\b\u0001\u00100\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u001bJ\u0017\u00103\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b3\u0010$J\u0017\u00104\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u0010$J\u0017\u00104\u001a\u00020\n2\b\b\u0001\u00100\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u001bJ\u0017\u00106\u001a\u00020\n2\b\b\u0002\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u001bJ\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001b\u0010M\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010G\u001a\u0004\bL\u0010IR\u001b\u0010P\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010G\u001a\u0004\bO\u0010IR\u001b\u0010S\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010IR.\u0010Y\u001a\u0004\u0018\u00010\"2\b\u0010+\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010$R.\u0010]\u001a\u0004\u0018\u00010\"2\b\u0010+\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010$R\u0018\u0010`\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010j\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010mR\u0014\u0010r\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010;R\u0018\u0010t\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010UR\u0018\u0010v\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010UR\u0018\u0010x\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010UR\u001e\u0010|\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u001e\u0010~\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R\u001f\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010{R \u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010{R \u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010{¨\u0006\u0085\u0001"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmSectionHeader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "gA0EO", "()V", "eImdmIyv", "(Landroid/util/AttributeSet;I)V", "setupClickListeners", "size", "oyaOvpOs", "(I)I", "rtsRj", "n84TFkA9", "bsO5Vo", "trailingElementId", "egsKh", "(Ljava/lang/Integer;)V", "trailingAction", "setTrailing", "(I)V", "", "isOffset", "setBackgroundColorBasedOnOffset", "(Z)V", "titleResId", "setTitle", "", "title", "(Ljava/lang/String;)V", "subtitleResId", "setSubtitle", "subtitle", "iconResId", "setPrimaryIconHeader", "Landroid/graphics/drawable/Drawable;", "value", "(Landroid/graphics/drawable/Drawable;)V", "setSecondaryIconHeader", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "textResId", "setLinkText", "text", "setButtonText", "setHeaderOnlyTextView", "headerSize", "setHeaderSize", "getSectionHeaderTrailing", "()I", "Landroid/widget/TextView;", "njNibPNp", "Landroid/widget/TextView;", "titleTextView", "vo5p9AUA", "subtitleTextView", "Landroid/widget/ImageView;", "gmzPK", "Landroid/widget/ImageView;", "primaryIconView", "zYD7SXW6", "secondaryIconView", "Landroid/content/res/ColorStateList;", "xINpNt2d", "Lkotlin/Lazy;", "getTitleTextColor", "()Landroid/content/res/ColorStateList;", "titleTextColor", "fdmP9GD", "getSubtitleTextColor", "subtitleTextColor", "vskcqLTQ", "getHeaderOnlyTextColor", "headerOnlyTextColor", "pz7TsV", "getIconColor", "iconColor", "dNE3s", "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "setTitleText", "titleText", "i2VlO", "getSubtitleText", "setSubtitleText", "subtitleText", "zigsCJW", "Landroid/graphics/drawable/Drawable;", "primaryIcon", "ca3iT", "secondaryIcon", "bBHqyf", "I", "sectionHeaderSize", "xnFvJEz", "sectionHeaderTrailing", "cOkM2", "Z", "sectionHeaderOffsetBg", "Lnet/one97/paytm/design/v3/components/PaytmButtonV3;", "sRtu3PUY", "Lnet/one97/paytm/design/v3/components/PaytmButtonV3;", "linkButton", "ytgMq", "strokeButton", "lw3QOa", "headerOnlyTextView", "qLTwSRg", "linkButtonText", "kEFka3", "strokeButtonText", "nhkrxQ", "headerOnlyText", "Lkotlin/Function0;", "gzG2nSGx", "Lkotlin/jvm/functions/Function0;", "onLinkButtonClickListener", "aunfN", "onStrokeButtonClickListener", "lxTJQA", "onTextClickListener", "c7YX1WU9", "onPrimaryIconClickListener", "unpHX", "onSecondaryIconClickListener", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSectionHeader extends ConstraintLayout {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Function0 onStrokeButtonClickListener;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public int sectionHeaderSize;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Function0 onPrimaryIconClickListener;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean sectionHeaderOffsetBg;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Drawable secondaryIcon;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String titleText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy subtitleTextColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ImageView primaryIconView;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public Function0 onLinkButtonClickListener;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String subtitleText;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String strokeButtonText;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final TextView headerOnlyTextView;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public Function0 onTextClickListener;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String headerOnlyText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final TextView titleTextView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy iconColor;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String linkButtonText;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final PaytmButtonV3 linkButton;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Function0 onSecondaryIconClickListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final TextView subtitleTextView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy headerOnlyTextColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy titleTextColor;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public int sectionHeaderTrailing;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final PaytmButtonV3 strokeButton;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ImageView secondaryIconView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Drawable primaryIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSectionHeader(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final ColorStateList c1pvtY(PaytmSectionHeader paytmSectionHeader) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmSectionHeader, AAnYcst.iconNeutralStrong));
    }

    private final void eImdmIyv(AttributeSet attrs, int defStyleAttr) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] SectionHeaderView = Bv3FS.SectionHeaderView;
        Intrinsics.checkNotNullExpressionValue(SectionHeaderView, "SectionHeaderView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, SectionHeaderView, defStyleAttr, 0);
        setTitleText(typedArrayObtainStyledAttributes.getString(Bv3FS.SectionHeaderView_sectionHeaderTitle));
        setSubtitleText(typedArrayObtainStyledAttributes.getString(Bv3FS.SectionHeaderView_sectionHeaderSubtitle));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(Bv3FS.SectionHeaderView_sectionHeaderPrimaryIcon);
        if (drawable != null) {
            this.primaryIcon = drawable;
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(Bv3FS.SectionHeaderView_sectionHeaderSecondaryIcon);
        if (drawable2 != null) {
            this.secondaryIcon = drawable2;
        }
        this.sectionHeaderSize = typedArrayObtainStyledAttributes.getInt(Bv3FS.SectionHeaderView_headerSectionSize, 0);
        this.sectionHeaderTrailing = typedArrayObtainStyledAttributes.getInt(Bv3FS.SectionHeaderView_sectionHeaderTrailing, 0);
        this.sectionHeaderOffsetBg = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.SectionHeaderView_sectionHeaderOffsetBg, true);
        this.linkButtonText = typedArrayObtainStyledAttributes.getString(Bv3FS.SectionHeaderView_sectionHeaderLinkText);
        this.strokeButtonText = typedArrayObtainStyledAttributes.getString(Bv3FS.SectionHeaderView_sectionHeaderButtonText);
        this.headerOnlyText = typedArrayObtainStyledAttributes.getString(Bv3FS.SectionHeaderView_sectionHeaderOnlyText);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void eTQUrp(PaytmSectionHeader paytmSectionHeader, View view) {
        Function0 function0 = paytmSectionHeader.onSecondaryIconClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final ColorStateList fk0tr(PaytmSectionHeader paytmSectionHeader) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmSectionHeader, AAnYcst.textNeutralModerate));
    }

    private final void gA0EO() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.oyaOvpOs = 0;
        layoutParams.rjljd6i = 0;
        layoutParams.z3luKc = 0.0f;
        int i10 = this.sectionHeaderTrailing;
        if (i10 == 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.myMyVU = 0.7f;
            layoutParams.n84TFkA9 = this.primaryIconView.getId();
        } else if (i10 == 1) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.myMyVU = 0.7f;
            layoutParams.n84TFkA9 = this.linkButton.getId();
        } else if (i10 == 2) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.myMyVU = 0.7f;
            layoutParams.n84TFkA9 = this.headerOnlyTextView.getId();
        } else if (i10 != 3) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.bsO5Vo = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.myMyVU = 0.7f;
            layoutParams.n84TFkA9 = this.strokeButton.getId();
        }
        this.titleTextView.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams2.oyaOvpOs = this.titleTextView.getId();
        layoutParams2.zPJpxWz = this.titleTextView.getId();
        layoutParams2.bsO5Vo = this.titleTextView.getId();
        layoutParams2.q1ORKN = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = W7Cnq5.aXYSYCVY(this, LNd998w.dimen_2dp);
        this.subtitleTextView.setLayoutParams(layoutParams2);
        int i11 = LNd998w.dimen_24dp;
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, W7Cnq5.aXYSYCVY(this, i11));
        layoutParams3.n84TFkA9 = this.secondaryIconView.getId();
        layoutParams3.rjljd6i = this.titleTextView.getId();
        layoutParams3.q1ORKN = this.titleTextView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
        layoutParams3.myMyVU = 0.3f;
        this.primaryIconView.setLayoutParams(layoutParams3);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(W7Cnq5.aXYSYCVY(this, i11), W7Cnq5.aXYSYCVY(this, i11));
        layoutParams4.bsO5Vo = 0;
        layoutParams4.rjljd6i = this.titleTextView.getId();
        layoutParams4.q1ORKN = this.titleTextView.getId();
        this.secondaryIconView.setLayoutParams(layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams5.bsO5Vo = 0;
        layoutParams5.rjljd6i = this.titleTextView.getId();
        layoutParams5.q1ORKN = this.titleTextView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams5).width = 0;
        layoutParams5.myMyVU = 0.3f;
        this.linkButton.setLayoutParams(layoutParams5);
        ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams6.bsO5Vo = 0;
        layoutParams6.rjljd6i = this.titleTextView.getId();
        layoutParams6.q1ORKN = this.titleTextView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams6).width = 0;
        layoutParams6.myMyVU = 0.3f;
        this.strokeButton.setLayoutParams(layoutParams6);
        ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams7.bsO5Vo = 0;
        layoutParams7.rjljd6i = this.titleTextView.getId();
        layoutParams7.q1ORKN = this.titleTextView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams7).width = 0;
        layoutParams7.myMyVU = 0.3f;
        this.headerOnlyTextView.setLayoutParams(layoutParams7);
    }

    private final ColorStateList getHeaderOnlyTextColor() {
        return (ColorStateList) this.headerOnlyTextColor.getValue();
    }

    private final ColorStateList getIconColor() {
        return (ColorStateList) this.iconColor.getValue();
    }

    private final ColorStateList getSubtitleTextColor() {
        return (ColorStateList) this.subtitleTextColor.getValue();
    }

    private final ColorStateList getTitleTextColor() {
        return (ColorStateList) this.titleTextColor.getValue();
    }

    public static final void jdF33N(PaytmSectionHeader paytmSectionHeader, View view) {
        Function0 function0 = paytmSectionHeader.onTextClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void mK94T(PaytmSectionHeader paytmSectionHeader, View view) {
        Function0 function0 = paytmSectionHeader.onPrimaryIconClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void nyeBEo(PaytmSectionHeader paytmSectionHeader, View view) {
        Function0 function0 = paytmSectionHeader.onLinkButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final ColorStateList sMxPLer(PaytmSectionHeader paytmSectionHeader) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmSectionHeader, AAnYcst.textNeutralStrong));
    }

    public static /* synthetic */ void setBackgroundColorBasedOnOffset$default(PaytmSectionHeader paytmSectionHeader, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = paytmSectionHeader.sectionHeaderOffsetBg;
        }
        paytmSectionHeader.setBackgroundColorBasedOnOffset(z10);
    }

    public static /* synthetic */ void setHeaderSize$default(PaytmSectionHeader paytmSectionHeader, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmSectionHeader.sectionHeaderSize;
        }
        paytmSectionHeader.setHeaderSize(i10);
    }

    public static /* synthetic */ void setTrailing$default(PaytmSectionHeader paytmSectionHeader, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmSectionHeader.sectionHeaderTrailing;
        }
        paytmSectionHeader.setTrailing(i10);
    }

    private final void setupClickListeners() {
        this.primaryIconView.setOnClickListener(new View.OnClickListener() { // from class: dd.ArqY6z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmSectionHeader.mK94T(this.njNibPNp, view);
            }
        });
        this.secondaryIconView.setOnClickListener(new View.OnClickListener() { // from class: dd.ANdw3bYe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmSectionHeader.eTQUrp(this.njNibPNp, view);
            }
        });
        this.linkButton.setOnClickListener(new View.OnClickListener() { // from class: dd.EzDLb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmSectionHeader.nyeBEo(this.njNibPNp, view);
            }
        });
        this.strokeButton.setOnClickListener(new View.OnClickListener() { // from class: dd.I8loLBkM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmSectionHeader.wtGiK9b(this.njNibPNp, view);
            }
        });
        this.headerOnlyTextView.setOnClickListener(new View.OnClickListener() { // from class: dd.SiyNFU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmSectionHeader.jdF33N(this.njNibPNp, view);
            }
        });
    }

    public static final void wtGiK9b(PaytmSectionHeader paytmSectionHeader, View view) {
        Function0 function0 = paytmSectionHeader.onStrokeButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final ColorStateList z3luKc(PaytmSectionHeader paytmSectionHeader) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmSectionHeader, AAnYcst.textNeutralStrong));
    }

    public final void bsO5Vo() {
        String str = this.headerOnlyText;
        if (str == null || str.length() <= 0) {
            this.headerOnlyTextView.setVisibility(8);
        } else {
            this.headerOnlyTextView.setVisibility(0);
        }
    }

    public final void egsKh(Integer trailingElementId) {
        ViewGroup.LayoutParams layoutParams = this.titleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (trailingElementId != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.7f;
            layoutParams2.n84TFkA9 = trailingElementId.intValue();
            layoutParams2.bsO5Vo = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 1.0f;
            layoutParams2.n84TFkA9 = -1;
            layoutParams2.bsO5Vo = 0;
        }
        this.titleTextView.setLayoutParams(layoutParams2);
    }

    public final int getSectionHeaderTrailing() {
        return this.sectionHeaderTrailing;
    }

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void n84TFkA9() {
        String str = this.strokeButtonText;
        if (str == null || str.length() <= 0) {
            this.strokeButton.setVisibility(8);
        } else {
            this.strokeButton.setVisibility(0);
        }
    }

    public final int oyaOvpOs(int size) {
        if (size == 0) {
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return n1vNRFSd.ivfTYNl(context, AAnYcst.paytmTextAppearanceTitle2Bold, "SectionHeaderView");
        }
        if (size == 1) {
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.eszJ2B0a;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return n1vNRFSd2.ivfTYNl(context2, AAnYcst.paytmTextAppearanceTitle3Bold, "SectionHeaderView");
        }
        if (size == 2) {
            N1vNRFSd n1vNRFSd3 = N1vNRFSd.eszJ2B0a;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            return n1vNRFSd3.ivfTYNl(context3, AAnYcst.paytmTextAppearanceTitle4Bold, "SectionHeaderView");
        }
        if (size != 3) {
            N1vNRFSd n1vNRFSd4 = N1vNRFSd.eszJ2B0a;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            return n1vNRFSd4.ivfTYNl(context4, AAnYcst.paytmTextAppearanceTitle4Bold, "SectionHeaderView");
        }
        N1vNRFSd n1vNRFSd5 = N1vNRFSd.eszJ2B0a;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        return n1vNRFSd5.ivfTYNl(context5, AAnYcst.paytmTextAppearanceBodyBold, "SectionHeaderView");
    }

    public final int rtsRj(int size) {
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return n1vNRFSd.ivfTYNl(context, AAnYcst.paytmTextAppearanceBodyMedium, "SectionHeaderView");
    }

    public final void setBackgroundColorBasedOnOffset(boolean isOffset) {
        this.sectionHeaderOffsetBg = isOffset;
        if (isOffset) {
            setBackgroundColor(XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.backgroundOffset2Medium, "PaytmSectionHeaderWithOffset"));
        } else {
            setBackgroundColor(XbU7b.eszJ2B0a.aXYSYCVY(getContext(), AAnYcst.transparent, "PaytmSectionHeaderWithoutOffset"));
        }
        String str = this.titleText;
        if (str == null || str.length() <= 0) {
            setPadding(0, 0, 0, 0);
            return;
        }
        int i10 = LNd998w.dimen_12dp;
        setPadding(W7Cnq5.aXYSYCVY(this, i10), W7Cnq5.aXYSYCVY(this, i10), W7Cnq5.aXYSYCVY(this, i10), W7Cnq5.aXYSYCVY(this, i10));
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void setButtonText(int textResId) {
        String string = getContext().getString(textResId);
        this.strokeButtonText = string;
        this.strokeButton.setText(string);
        n84TFkA9();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.titleTextView.setEnabled(enabled);
        this.subtitleTextView.setEnabled(enabled);
        this.primaryIconView.setEnabled(enabled);
        this.secondaryIconView.setEnabled(enabled);
        setAlpha(enabled ? 1.0f : 0.6f);
    }

    public final void setHeaderOnlyTextView(String text) {
        this.headerOnlyText = text;
        this.headerOnlyTextView.setText(text);
        bsO5Vo();
    }

    public final void setHeaderSize(int headerSize) {
        this.sectionHeaderSize = headerSize;
        this.titleTextView.setTextAppearance(oyaOvpOs(headerSize));
    }

    public final void setLinkText(int textResId) {
        this.linkButtonText = getContext().getString(textResId);
    }

    public final void setPrimaryIconHeader(int iconResId) {
        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), iconResId);
        this.primaryIcon = drawableOsx7Pl0E;
        this.primaryIconView.setImageDrawable(drawableOsx7Pl0E);
    }

    public final void setSecondaryIconHeader(int iconResId) {
        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), iconResId);
        this.secondaryIcon = drawableOsx7Pl0E;
        this.secondaryIconView.setImageDrawable(drawableOsx7Pl0E);
    }

    public final void setSubtitle(int subtitleResId) {
        setSubtitleText(getContext().getString(subtitleResId));
    }

    public final void setSubtitleText(String str) {
        this.subtitleText = str;
        this.subtitleTextView.setText(str);
        this.subtitleTextView.setVisibility((str == null || StringsKt.isBlank(str)) ? 8 : 0);
    }

    public final void setTitle(int titleResId) {
        setTitleText(getContext().getString(titleResId));
    }

    public final void setTitleText(String str) {
        this.titleText = str;
        this.titleTextView.setText(str);
        this.titleTextView.setVisibility((str == null || StringsKt.isBlank(str)) ? 8 : 0);
    }

    public final void setTrailing(int trailingAction) {
        this.sectionHeaderTrailing = trailingAction;
        if (trailingAction == 0) {
            this.strokeButton.setVisibility(8);
            this.linkButton.setVisibility(8);
            this.headerOnlyTextView.setVisibility(8);
            setPrimaryIconHeader(this.primaryIcon);
            setSecondaryIconHeader(this.secondaryIcon);
            egsKh(Integer.valueOf(this.primaryIconView.getId()));
            return;
        }
        if (trailingAction == 1) {
            this.strokeButton.setVisibility(8);
            this.primaryIconView.setVisibility(8);
            this.secondaryIconView.setVisibility(8);
            this.headerOnlyTextView.setVisibility(8);
            this.linkButton.setVisibility(0);
            egsKh(Integer.valueOf(this.linkButton.getId()));
            return;
        }
        if (trailingAction == 2) {
            this.primaryIconView.setVisibility(8);
            this.secondaryIconView.setVisibility(8);
            this.linkButton.setVisibility(8);
            this.strokeButton.setVisibility(8);
            this.headerOnlyTextView.setVisibility(0);
            egsKh(Integer.valueOf(this.headerOnlyTextView.getId()));
            return;
        }
        if (trailingAction != 3) {
            this.primaryIconView.setVisibility(8);
            this.secondaryIconView.setVisibility(8);
            this.linkButton.setVisibility(8);
            this.strokeButton.setVisibility(8);
            this.headerOnlyTextView.setVisibility(8);
            egsKh(null);
            return;
        }
        this.primaryIconView.setVisibility(8);
        this.secondaryIconView.setVisibility(8);
        this.linkButton.setVisibility(8);
        this.headerOnlyTextView.setVisibility(8);
        this.strokeButton.setVisibility(0);
        egsKh(Integer.valueOf(this.strokeButton.getId()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSectionHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setLinkText(String text) {
        this.linkButtonText = text;
        this.linkButton.setText(text);
        if (text == null || text.length() <= 0) {
            this.linkButton.setVisibility(8);
        } else {
            this.linkButton.setVisibility(0);
        }
    }

    public final void setSubtitle(String subtitle) {
        setSubtitleText(subtitle);
    }

    public final void setTitle(String title) {
        setTitleText(title);
    }

    public /* synthetic */ PaytmSectionHeader(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void setPrimaryIconHeader(Drawable value) {
        this.primaryIcon = value;
        this.primaryIconView.setImageDrawable(value);
        this.primaryIconView.setVisibility(value != null ? 0 : 8);
    }

    public final void setSecondaryIconHeader(Drawable value) {
        this.secondaryIcon = value;
        this.secondaryIconView.setImageDrawable(value);
        this.secondaryIconView.setVisibility(value != null ? 0 : 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmSectionHeader(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleTextColor = LazyKt.lazy(new Function0() { // from class: dd.S104V
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmSectionHeader.z3luKc(this.njNibPNp);
            }
        });
        this.subtitleTextColor = LazyKt.lazy(new Function0() { // from class: dd.Xad7syi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmSectionHeader.fk0tr(this.njNibPNp);
            }
        });
        this.headerOnlyTextColor = LazyKt.lazy(new Function0() { // from class: dd.MHwrO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmSectionHeader.sMxPLer(this.njNibPNp);
            }
        });
        this.iconColor = LazyKt.lazy(new Function0() { // from class: dd.DuA2vx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmSectionHeader.c1pvtY(this.njNibPNp);
            }
        });
        this.sectionHeaderOffsetBg = true;
        TextView textView = new TextView(context);
        textView.setId(View.generateViewId());
        Lx1jI.mTWLV(textView, oyaOvpOs(this.sectionHeaderSize));
        textView.setTextColor(getTitleTextColor());
        textView.setMaxLines(1);
        textView.setGravity(16);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.titleTextView = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(View.generateViewId());
        Lx1jI.mTWLV(textView2, rtsRj(this.sectionHeaderSize));
        textView2.setTextColor(getSubtitleTextColor());
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        this.subtitleTextView = textView2;
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        imageView.setImageTintList(getIconColor());
        imageView.setClickable(true);
        imageView.setFocusable(true);
        int i11 = JQAVH.default_action_content_description;
        imageView.setContentDescription(context.getString(i11));
        this.primaryIconView = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(View.generateViewId());
        imageView2.setScaleType(scaleType);
        imageView2.setImageTintList(getIconColor());
        imageView2.setClickable(true);
        imageView2.setFocusable(true);
        imageView2.setContentDescription(context.getString(i11));
        this.secondaryIconView = imageView2;
        PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(context, null, 0, 6, null);
        paytmButtonV3.setId(View.generateViewId());
        PaytmButtonV3.setButtonStyle$default(paytmButtonV3, 2, 2, 0, true, 4, null);
        paytmButtonV3.setVisibility(8);
        this.linkButton = paytmButtonV3;
        PaytmButtonV3 paytmButtonV4 = new PaytmButtonV3(context, null, 0, 6, null);
        paytmButtonV4.setId(View.generateViewId());
        PaytmButtonV3.setButtonStyle$default(paytmButtonV4, 1, 2, 0, true, 4, null);
        paytmButtonV4.setVisibility(8);
        this.strokeButton = paytmButtonV4;
        TextView textView3 = new TextView(context);
        textView3.setId(View.generateViewId());
        Lx1jI.mTWLV(textView3, N1vNRFSd.eszJ2B0a.ivfTYNl(context, AAnYcst.paytmTextAppearanceSubTextMedium, "SectionHeaderView"));
        textView3.setBackgroundColor(RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.transparent));
        textView3.setTextColor(getHeaderOnlyTextColor());
        textView3.setMaxLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setVisibility(8);
        this.headerOnlyTextView = textView3;
        addView(textView);
        addView(textView2);
        addView(imageView);
        addView(imageView2);
        addView(paytmButtonV3);
        addView(paytmButtonV4);
        addView(textView3);
        eImdmIyv(attributeSet, i10);
        setBackgroundColorBasedOnOffset$default(this, false, 1, null);
        textView.setTextAppearance(oyaOvpOs(this.sectionHeaderSize));
        textView2.setTextAppearance(rtsRj(this.sectionHeaderSize));
        setLinkText(this.linkButtonText);
        setButtonText(this.strokeButtonText);
        setHeaderOnlyTextView(this.headerOnlyText);
        setTrailing$default(this, 0, 1, null);
        gA0EO();
        setupClickListeners();
        String str = this.titleText;
        if (str != null && str.length() > 0) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    public final void setButtonText(String text) {
        this.strokeButtonText = text;
        this.strokeButton.setText(text);
        n84TFkA9();
    }

    public final void setHeaderOnlyTextView(int textResId) {
        String string = getContext().getString(textResId);
        this.headerOnlyText = string;
        this.headerOnlyTextView.setText(string);
        bsO5Vo();
    }
}
