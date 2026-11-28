package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u000eJ/\u0010.\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010/J/\u00102\u001a\u00020\b2\u0006\u00100\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010/J\u0019\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J!\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u00020\u000bH\u0017¢\u0006\u0004\b5\u00108J+\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0004\b5\u0010;J#\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u0001032\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b5\u0010<J)\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010?J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\nJ\u000f\u0010A\u001a\u00020\bH\u0017¢\u0006\u0004\bA\u0010\nJ\u0019\u0010C\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\bC\u00106J\u0017\u0010D\u001a\u00020\b2\u0006\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\bD\u0010\u000eJ\u0019\u0010E\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\bE\u00106J\u001f\u0010G\u001a\u00020\b2\u0006\u00100\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000bH\u0016¢\u0006\u0004\bG\u0010\u0012J\u001f\u0010H\u001a\u00020\b2\u0006\u00100\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000bH\u0016¢\u0006\u0004\bH\u0010\u0012J\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020$H\u0016¢\u0006\u0004\bJ\u0010'J\r\u0010L\u001a\u00020K¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010SR\u0014\u0010X\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010SR\u0016\u0010[\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R#\u0010h\u001a\n c*\u0004\u0018\u00010b0b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010SR\u0014\u0010l\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010S¨\u0006m"}, d2 = {"Lnet/one97/paytm/design/element/PaytmBottomNavBar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "eLbhX59K", "()V", "", "menuId", "ivfTYNl", "(I)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lkotlin/Function1;", "Landroid/view/MenuItem;", "listener", "setOnNavigationItemReselectedListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "", "elevation", "setElevation", "(F)V", "minHeight", "setMinimumHeight", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "Landroid/view/View;", "child", "addView", "(Landroid/view/View;)V", "index", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", "removeAllViews", "removeAllViewsInLayout", SFConstants.VIEW, "removeView", "removeViewAt", "removeViewInLayout", "count", "removeViews", "removeViewsInLayout", "alpha", "setAlpha", "Landroid/view/Menu;", "getMenu", "()Landroid/view/Menu;", "getNavigationItemSelectedListener", "()Lkotlin/jvm/functions/Function1;", "getBackgroundDrawable", "()Landroid/graphics/drawable/Drawable;", "njNibPNp", "I", "bottomNavBarHeight", "vo5p9AUA", "startEndPaddings", "gmzPK", "topBottomPaddings", "zYD7SXW6", "Landroid/view/Menu;", "menu", "xINpNt2d", "Lkotlin/jvm/functions/Function1;", "selectedListener", "fdmP9GD", "Landroid/graphics/drawable/Drawable;", "backgroundDrawable", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "vskcqLTQ", "Lkotlin/Lazy;", "getLayoutInflator", "()Landroid/view/LayoutInflater;", "layoutInflator", "pz7TsV", "minMenuItemCount", "dNE3s", "maxMenuItemCount", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBottomNavBar extends LinearLayout {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final int maxMenuItemCount;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Drawable backgroundDrawable;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int topBottomPaddings;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int bottomNavBarHeight;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final int minMenuItemCount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int startEndPaddings;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy layoutInflator;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Function1 selectedListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Menu menu;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBottomNavBar(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final LayoutInflater getLayoutInflator() {
        return (LayoutInflater) this.layoutInflator.getValue();
    }

    public static final LayoutInflater osx7Pl0E(Context context) {
        return LayoutInflater.from(context);
    }

    public static final void zDWsfFRp(PaytmBottomNavBar paytmBottomNavBar, MenuItem menuItem, View view) {
        Function1 function1 = paytmBottomNavBar.selectedListener;
        if (function1 != null) {
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedListener");
                function1 = null;
            }
            function1.invoke(menuItem);
        }
    }

    public final void eLbhX59K() {
        super.removeAllViews();
        Menu menu = this.menu;
        if (menu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menu");
            menu = null;
        }
        int size = menu.size();
        for (int i10 = 0; i10 < size; i10++) {
            final MenuItem item = menu.getItem(i10);
            View viewInflate = getLayoutInflator().inflate(Kc.GU39Hcg.paytmbottomnavbar_tab, (ViewGroup) this, false);
            View viewFindViewById = viewInflate.findViewById(Kc.W7Cnq5.icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            View viewFindViewById2 = viewInflate.findViewById(Kc.W7Cnq5.title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ((ImageView) viewFindViewById).setImageDrawable(item.getIcon());
            ((PaytmTextView) viewFindViewById2).setText(item.getTitle());
            viewInflate.setClickable(true);
            viewInflate.setFocusable(true);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.design.element.I1KGSb0S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaytmBottomNavBar.zDWsfFRp(this.njNibPNp, item, view);
                }
            });
            super.addView(viewInflate);
        }
    }

    public final Drawable getBackgroundDrawable() {
        return this.backgroundDrawable;
    }

    public final Menu getMenu() {
        Menu menu = this.menu;
        if (menu != null) {
            return menu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menu");
        return null;
    }

    public final Function1<MenuItem, Unit> getNavigationItemSelectedListener() {
        Function1<MenuItem, Unit> function1 = this.selectedListener;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedListener");
        return null;
    }

    public final void ivfTYNl(int menuId) {
        this.menu = new androidx.appcompat.view.menu.N1vNRFSd(getContext());
        try {
            MenuInflater menuInflater = new MenuInflater(getContext());
            Menu menu = this.menu;
            if (menu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menu");
                menu = null;
            }
            menuInflater.inflate(menuId, menu);
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            eLbhX59K();
        } catch (RuntimeException unused) {
            throw new IllegalArgumentException("Please verify menuId passed");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        getLayoutParams().width = -2;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        super.removeAllViewsInLayout();
    }

    public final void setOnNavigationItemReselectedListener(Function1<? super MenuItem, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.selectedListener = listener;
    }

    public /* synthetic */ PaytmBottomNavBar(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmBottomNavBar(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iAXYSYCVY = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.dimen_56);
        this.bottomNavBarHeight = iAXYSYCVY;
        int iAXYSYCVY2 = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.dimen_14);
        this.startEndPaddings = iAXYSYCVY2;
        int iAXYSYCVY3 = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.dimen_08);
        this.topBottomPaddings = iAXYSYCVY3;
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.bottom_nav_bar_background);
        this.backgroundDrawable = drawableOsx7Pl0E;
        this.layoutInflator = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.RNKsLmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmBottomNavBar.osx7Pl0E(context);
            }
        });
        this.minMenuItemCount = 2;
        this.maxMenuItemCount = 5;
        super.setBackground(drawableOsx7Pl0E);
        super.setBackgroundTintList(null);
        super.setElevation(0.0f);
        super.setMinimumHeight(iAXYSYCVY);
        super.setPadding(iAXYSYCVY2, iAXYSYCVY3, iAXYSYCVY2, iAXYSYCVY3);
        int[] PaytmBottomNavBar = Kc.Bv3FS.PaytmBottomNavBar;
        Intrinsics.checkNotNullExpressionValue(PaytmBottomNavBar, "PaytmBottomNavBar");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmBottomNavBar, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(Kc.Bv3FS.PaytmBottomNavBar_menu, 0);
        if (resourceId > 0) {
            ivfTYNl(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        super.addView(child, index);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
    }
}
