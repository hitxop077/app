package w21gkqr;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements tpy3g80.AAnYcst {
    public final int aXYSYCVY;
    public char dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public CharSequence ivfTYNl;
    public Intent osx7Pl0E;
    public Context q1ORKN;
    public Drawable qLLw0g;
    public char rjljd6i;
    public MenuItem.OnMenuItemClickListener uTIfLNK0;
    public CharSequence uYRSwDm;
    public CharSequence yxejkub;
    public CharSequence zDWsfFRp;
    public int oZ7qYn = 4096;
    public int zPJpxWz = 4096;
    public ColorStateList mTWLV = null;
    public PorterDuff.Mode rJCQt16 = null;
    public boolean jAM6dcNA = false;
    public boolean rtsRj = false;
    public int oyaOvpOs = 16;

    public MY3jR(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.q1ORKN = context;
        this.eszJ2B0a = i11;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i13;
        this.zDWsfFRp = charSequence;
    }

    @Override // tpy3g80.AAnYcst
    public tpy3g80.AAnYcst aXYSYCVY(androidx.core.view.AAnYcst aAnYcst) {
        throw new UnsupportedOperationException();
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    public final void eLbhX59K() {
        Drawable drawable = this.qLLw0g;
        if (drawable != null) {
            if (this.jAM6dcNA || this.rtsRj) {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawable);
                this.qLLw0g = drawableJAM6dcNA;
                Drawable drawableMutate = drawableJAM6dcNA.mutate();
                this.qLLw0g = drawableMutate;
                if (this.jAM6dcNA) {
                    kvnq9ju.MY3jR.yxejkub(drawableMutate, this.mTWLV);
                }
                if (this.rtsRj) {
                    kvnq9ju.MY3jR.mTWLV(this.qLLw0g, this.rJCQt16);
                }
            }
        }
    }

    @Override // tpy3g80.AAnYcst
    public androidx.core.view.AAnYcst eszJ2B0a() {
        return null;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.zPJpxWz;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.rjljd6i;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.uYRSwDm;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.aXYSYCVY;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.qLLw0g;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.mTWLV;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.rJCQt16;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.osx7Pl0E;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.eszJ2B0a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public int getNumericModifiers() {
        return this.oZ7qYn;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.dUI84;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.eLbhX59K;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.zDWsfFRp;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.ivfTYNl;
        return charSequence != null ? charSequence : this.zDWsfFRp;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.yxejkub;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.oyaOvpOs & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.oyaOvpOs & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.oyaOvpOs & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.oyaOvpOs & 8) == 0;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public tpy3g80.AAnYcst setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public tpy3g80.AAnYcst setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.rjljd6i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.oyaOvpOs = (z10 ? 1 : 0) | (this.oyaOvpOs & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.oyaOvpOs = (z10 ? 2 : 0) | (this.oyaOvpOs & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.oyaOvpOs = (z10 ? 16 : 0) | (this.oyaOvpOs & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.qLLw0g = drawable;
        eLbhX59K();
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.mTWLV = colorStateList;
        this.jAM6dcNA = true;
        eLbhX59K();
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.rJCQt16 = mode;
        this.rtsRj = true;
        eLbhX59K();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.osx7Pl0E = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.dUI84 = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.uTIfLNK0 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.dUI84 = c10;
        this.rjljd6i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.zDWsfFRp = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.ivfTYNl = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.oyaOvpOs = (this.oyaOvpOs & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public tpy3g80.AAnYcst setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.rjljd6i = Character.toLowerCase(c10);
        this.zPJpxWz = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public tpy3g80.AAnYcst setContentDescription(CharSequence charSequence) {
        this.uYRSwDm = charSequence;
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.dUI84 = c10;
        this.oZ7qYn = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.zDWsfFRp = this.q1ORKN.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public tpy3g80.AAnYcst setTooltipText(CharSequence charSequence) {
        this.yxejkub = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.qLLw0g = fc6oya3h.RFQ3AA8.osx7Pl0E(this.q1ORKN, i10);
        eLbhX59K();
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.dUI84 = c10;
        this.oZ7qYn = KeyEvent.normalizeMetaState(i10);
        this.rjljd6i = Character.toLowerCase(c11);
        this.zPJpxWz = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
