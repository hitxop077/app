package w21gkqr;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends w21gkqr.AAnYcst implements MenuItem {
    public Method ivfTYNl;
    public final tpy3g80.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends FrameLayout implements nozcevf.RFQ3AA8 {
        public final CollapsibleActionView njNibPNp;

        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(View view) {
            super(view.getContext());
            this.njNibPNp = (CollapsibleActionView) view;
            addView(view);
        }

        @Override // nozcevf.RFQ3AA8
        public void aXYSYCVY() {
            this.njNibPNp.onActionViewCollapsed();
        }

        public View eszJ2B0a() {
            return (View) this.njNibPNp;
        }

        @Override // nozcevf.RFQ3AA8
        public void zDWsfFRp() {
            this.njNibPNp.onActionViewExpanded();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements MenuItem.OnMenuItemClickListener {
        public final MenuItem.OnMenuItemClickListener eszJ2B0a;

        public LNd998w(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.eszJ2B0a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.eszJ2B0a.onMenuItemClick(RFQ3AA8.this.eLbhX59K(menuItem));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.core.view.AAnYcst implements ActionProvider.VisibilityListener {
        public final ActionProvider ivfTYNl;
        public androidx.core.view.AAnYcst.InterfaceC0576AAnYcst zDWsfFRp;

        public MY3jR(Context context, ActionProvider actionProvider) {
            super(context);
            this.ivfTYNl = actionProvider;
        }

        @Override // androidx.core.view.AAnYcst
        public boolean aXYSYCVY() {
            return this.ivfTYNl.hasSubMenu();
        }

        @Override // androidx.core.view.AAnYcst
        public void dUI84(SubMenu subMenu) {
            this.ivfTYNl.onPrepareSubMenu(RFQ3AA8.this.zDWsfFRp(subMenu));
        }

        @Override // androidx.core.view.AAnYcst
        public boolean eLbhX59K() {
            return this.ivfTYNl.isVisible();
        }

        @Override // androidx.core.view.AAnYcst
        public View ivfTYNl(MenuItem menuItem) {
            return this.ivfTYNl.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.AAnYcst
        public boolean oZ7qYn() {
            return this.ivfTYNl.overridesItemVisibility();
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z10) {
            androidx.core.view.AAnYcst.InterfaceC0576AAnYcst interfaceC0576AAnYcst = this.zDWsfFRp;
            if (interfaceC0576AAnYcst != null) {
                interfaceC0576AAnYcst.onActionProviderVisibilityChanged(z10);
            }
        }

        @Override // androidx.core.view.AAnYcst
        public boolean osx7Pl0E() {
            return this.ivfTYNl.onPerformDefaultAction();
        }

        @Override // androidx.core.view.AAnYcst
        public void q1ORKN(androidx.core.view.AAnYcst.InterfaceC0576AAnYcst interfaceC0576AAnYcst) {
            this.zDWsfFRp = interfaceC0576AAnYcst;
            this.ivfTYNl.setVisibilityListener(interfaceC0576AAnYcst != null ? this : null);
        }

        @Override // androidx.core.view.AAnYcst
        public View zDWsfFRp() {
            return this.ivfTYNl.onCreateActionView();
        }
    }

    /* JADX INFO: renamed from: w21gkqr.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class MenuItemOnActionExpandListenerC2307RFQ3AA8 implements MenuItem.OnActionExpandListener {
        public final MenuItem.OnActionExpandListener eszJ2B0a;

        public MenuItemOnActionExpandListenerC2307RFQ3AA8(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.eszJ2B0a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.eszJ2B0a.onMenuItemActionCollapse(RFQ3AA8.this.eLbhX59K(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.eszJ2B0a.onMenuItemActionExpand(RFQ3AA8.this.eLbhX59K(menuItem));
        }
    }

    public RFQ3AA8(Context context, tpy3g80.AAnYcst aAnYcst) {
        super(context);
        if (aAnYcst == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.zDWsfFRp = aAnYcst;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.zDWsfFRp.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.zDWsfFRp.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        androidx.core.view.AAnYcst aAnYcstEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
        if (aAnYcstEszJ2B0a instanceof MY3jR) {
            return ((MY3jR) aAnYcstEszJ2B0a).ivfTYNl;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.zDWsfFRp.getActionView();
        return actionView instanceof AAnYcst ? ((AAnYcst) actionView).eszJ2B0a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.zDWsfFRp.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.zDWsfFRp.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.zDWsfFRp.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.zDWsfFRp.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.zDWsfFRp.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.zDWsfFRp.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.zDWsfFRp.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.zDWsfFRp.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.zDWsfFRp.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.zDWsfFRp.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.zDWsfFRp.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.zDWsfFRp.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.zDWsfFRp.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return zDWsfFRp(this.zDWsfFRp.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.zDWsfFRp.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.zDWsfFRp.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.zDWsfFRp.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.zDWsfFRp.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.zDWsfFRp.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.zDWsfFRp.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.zDWsfFRp.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.zDWsfFRp.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.zDWsfFRp.isVisible();
    }

    public void oZ7qYn(boolean z10) {
        try {
            if (this.ivfTYNl == null) {
                this.ivfTYNl = this.zDWsfFRp.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.ivfTYNl.invoke(this.zDWsfFRp, Boolean.valueOf(z10));
        } catch (Exception unused) {
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        MY3jR mY3jR = new MY3jR(this.eszJ2B0a, actionProvider);
        tpy3g80.AAnYcst aAnYcst = this.zDWsfFRp;
        if (actionProvider == null) {
            mY3jR = null;
        }
        aAnYcst.aXYSYCVY(mY3jR);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new AAnYcst(view);
        }
        this.zDWsfFRp.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.zDWsfFRp.setAlphabeticShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.zDWsfFRp.setCheckable(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.zDWsfFRp.setChecked(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.zDWsfFRp.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.zDWsfFRp.setEnabled(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.zDWsfFRp.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.zDWsfFRp.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.zDWsfFRp.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.zDWsfFRp.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.zDWsfFRp.setNumericShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.zDWsfFRp.setOnActionExpandListener(onActionExpandListener != null ? new MenuItemOnActionExpandListenerC2307RFQ3AA8(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.zDWsfFRp.setOnMenuItemClickListener(onMenuItemClickListener != null ? new LNd998w(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.zDWsfFRp.setShortcut(c10, c11);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i10) {
        this.zDWsfFRp.setShowAsAction(i10);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i10) {
        this.zDWsfFRp.setShowAsActionFlags(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.zDWsfFRp.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.zDWsfFRp.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.zDWsfFRp.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        return this.zDWsfFRp.setVisible(z10);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.zDWsfFRp.setAlphabeticShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.zDWsfFRp.setIcon(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.zDWsfFRp.setNumericShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.zDWsfFRp.setShortcut(c10, c11, i10, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.zDWsfFRp.setTitle(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i10) {
        this.zDWsfFRp.setActionView(i10);
        View actionView = this.zDWsfFRp.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.zDWsfFRp.setActionView(new AAnYcst(actionView));
        }
        return this;
    }
}
