package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.LNd998w;
import Kc.N1vNRFSd;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import com.google.android.material.appbar.MaterialToolbar;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kvnq9ju.MY3jR;
import net.one97.paytm.design.v3.components.PaytmToolbarV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b)\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\"\u0010\u001fJ\u0011\u0010$\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0015J\u0019\u0010'\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b'\u0010*J\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\u0015J\u0019\u0010.\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b.\u0010*J\u0017\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0015J\u0017\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0015J\u0019\u00104\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b6\u0010*J\u0019\u00107\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b7\u0010*J\u0017\u00107\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0015J\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0015J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0015J\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0015J\u001f\u0010H\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010CJ\u0017\u0010J\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0015J\u0019\u0010L\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\bL\u0010*J\u0017\u0010L\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0015R\u0018\u0010O\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001d\u0010]\u001a\u0004\u0018\u00010(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010SR\u0014\u0010d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010S¨\u0006e"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmToolbarV3;", "Lcom/google/android/material/appbar/MaterialToolbar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "color", "", "qLLw0g", "(Landroid/view/MenuItem;I)V", "", "title", "setTitle", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", "subtitle", "setSubtitle", "inflateMenu", "maxItems", "setMaxMenuItems$design_release", "setMaxMenuItems", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setNavigationIconEnabled$design_release", "(Z)V", "setNavigationIconEnabled", SFMiYa.IS_DARK_ENABLED, "setDarkTheme$design_release", "setDarkTheme", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "setNavigationIcon", "Landroid/graphics/drawable/Drawable;", "drawable", "(Landroid/graphics/drawable/Drawable;)V", "navigationIconTint", "setNavigationIconTint", "background", "setBackground", "setBackgroundColor", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "setBackgroundDrawable", "setLogo", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "", "elevation", "setElevation", "(F)V", "contentInsetStart", "contentInsetEnd", "setContentInsetsRelative", "(II)V", "insetStartWithNavigation", "setContentInsetStartWithNavigation", "contentInsetLeft", "contentInsetRight", "setContentInsetsAbsolute", "insetEndWithActions", "setContentInsetEndWithActions", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "setCollapseIcon", "pz7TsV", "Ljava/lang/CharSequence;", "headerTitle", "dNE3s", "headerSubtitle", "i2VlO", "I", "maxMenuItems", "zigsCJW", "Lkotlin/Lazy;", "getMinToolbarHeight", "()I", "minToolbarHeight", "ca3iT", "getNavigationIconDefault", "()Landroid/graphics/drawable/Drawable;", "navigationIconDefault", "bBHqyf", "Z", "darkTheme", "xnFvJEz", "darkColorTint", "cOkM2", "lightColorTint", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmToolbarV3 extends MaterialToolbar {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final int lightColorTint;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy navigationIconDefault;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CharSequence headerSubtitle;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int maxMenuItems;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CharSequence headerTitle;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final int darkColorTint;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy minToolbarHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmToolbarV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getMinToolbarHeight() {
        return ((Number) this.minToolbarHeight.getValue()).intValue();
    }

    private final Drawable getNavigationIconDefault() {
        return (Drawable) this.navigationIconDefault.getValue();
    }

    private final void qLLw0g(MenuItem item, int color) {
        Drawable icon = item.getIcon();
        if (icon == null) {
            return;
        }
        Drawable drawableJAM6dcNA = MY3jR.jAM6dcNA(icon);
        Intrinsics.checkNotNullExpressionValue(drawableJAM6dcNA, "wrap(...)");
        MY3jR.uYRSwDm(drawableJAM6dcNA, color);
        item.setIcon(drawableJAM6dcNA);
    }

    public static final int rjljd6i(PaytmToolbarV3 paytmToolbarV3) {
        return W7Cnq5.aXYSYCVY(paytmToolbarV3, LNd998w.header_height_default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable zPJpxWz(Context context) {
        return RFQ3AA8.osx7Pl0E(context, N1vNRFSd.ic_arrow_with_tail_left);
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: getSubtitle, reason: from getter */
    public CharSequence getHeaderSubtitle() {
        return this.headerSubtitle;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public CharSequence getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.google.android.material.appbar.MaterialToolbar, androidx.appcompat.widget.Toolbar
    public void inflateMenu(int resId) {
        super.inflateMenu(resId);
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        setDarkTheme$design_release(this.darkTheme);
    }

    public final void setDarkTheme$design_release(boolean isDark) {
        this.darkTheme = isDark;
        Menu menu = getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        int size = menu.size();
        for (int i10 = 0; i10 < size; i10++) {
            qLLw0g(menu.getItem(i10), this.darkTheme ? this.darkColorTint : this.lightColorTint);
        }
        if (getNavigationIcon() != null) {
            setNavigationIconEnabled$design_release(true);
        }
    }

    public final void setMaxMenuItems$design_release(int maxItems) {
        this.maxMenuItems = maxItems;
    }

    public final void setNavigationIconEnabled$design_release(boolean enabled) {
        super.setNavigationIconTint(this.darkTheme ? this.darkColorTint : this.lightColorTint);
        super.setNavigationIcon(enabled ? getNavigationIconDefault() : null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence subtitle) {
        this.headerSubtitle = subtitle;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence title) {
        this.headerTitle = title;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmToolbarV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setCollapseIcon(Drawable icon) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(Drawable drawable) {
    }

    @Override // com.google.android.material.appbar.MaterialToolbar, androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int resId) {
        this.headerSubtitle = getContext().getString(resId);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int resId) {
        this.headerTitle = getContext().getString(resId);
    }

    public /* synthetic */ PaytmToolbarV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.toolbarStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmToolbarV3(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maxMenuItems = 2;
        this.minToolbarHeight = LazyKt.lazy(new Function0() { // from class: dd.A1EmNsWL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmToolbarV3.rjljd6i(this.njNibPNp));
            }
        });
        this.navigationIconDefault = LazyKt.lazy(new Function0() { // from class: dd.AWBQ0Hz
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmToolbarV3.zPJpxWz(context);
            }
        });
        this.darkTheme = true;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        this.darkColorTint = xbU7b.eLbhX59K(this, AAnYcst.backgroundNeutralInverse);
        this.lightColorTint = xbU7b.eLbhX59K(this, AAnYcst.backgroundNeutralStrong);
        super.setBackgroundColor(RFQ3AA8.eLbhX59K(context, R.color.transparent));
        super.setContentInsetStartWithNavigation(0);
        super.setContentInsetsRelative(0, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_10));
        super.setElevation(0.0f);
        if (getMinimumHeight() < getMinToolbarHeight()) {
            super.setMinimumHeight(getMinToolbarHeight());
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setCollapseIcon(int resId) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetEndWithActions(int insetEndWithActions) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetStartWithNavigation(int insetStartWithNavigation) {
    }

    @Override // com.google.android.material.appbar.MaterialToolbar, android.view.View
    public void setElevation(float elevation) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(int resId) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int resId) {
    }

    @Override // com.google.android.material.appbar.MaterialToolbar
    public void setNavigationIconTint(int navigationIconTint) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsAbsolute(int contentInsetLeft, int contentInsetRight) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsRelative(int contentInsetStart, int contentInsetEnd) {
    }
}
