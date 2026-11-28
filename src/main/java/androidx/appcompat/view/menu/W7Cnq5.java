package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements tpy3g80.AAnYcst {
    public final int aXYSYCVY;
    public Intent dUI84;
    public final int eLbhX59K;
    public View eTQUrp;
    public final int eszJ2B0a;
    public ContextMenu.ContextMenuInfo gA0EO;
    public CharSequence ivfTYNl;
    public CharSequence jAM6dcNA;
    public int mK94T;
    public Runnable mTWLV;
    public androidx.core.view.AAnYcst nyeBEo;
    public char oZ7qYn;
    public CharSequence osx7Pl0E;
    public Drawable q1ORKN;
    public MenuItem.OnMenuItemClickListener rJCQt16;
    public CharSequence rtsRj;
    public N1vNRFSd uYRSwDm;
    public MenuItem.OnActionExpandListener wtGiK9b;
    public Bv3FS yxejkub;
    public final int zDWsfFRp;
    public char zPJpxWz;
    public int rjljd6i = 4096;
    public int qLLw0g = 4096;
    public int uTIfLNK0 = 0;
    public ColorStateList oyaOvpOs = null;
    public PorterDuff.Mode n84TFkA9 = null;
    public boolean bsO5Vo = false;
    public boolean sMxPLer = false;
    public boolean c1pvtY = false;
    public int eImdmIyv = 16;
    public boolean jdF33N = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.core.view.AAnYcst.InterfaceC0576AAnYcst {
        public MY3jR() {
        }

        @Override // androidx.core.view.AAnYcst.InterfaceC0576AAnYcst
        public void onActionProviderVisibilityChanged(boolean z10) {
            W7Cnq5 w7Cnq5 = W7Cnq5.this;
            w7Cnq5.uYRSwDm.sgXstV(w7Cnq5);
        }
    }

    public W7Cnq5(N1vNRFSd n1vNRFSd, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.uYRSwDm = n1vNRFSd;
        this.eszJ2B0a = i11;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.ivfTYNl = charSequence;
        this.mK94T = i14;
    }

    public static void zDWsfFRp(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    @Override // tpy3g80.AAnYcst
    public tpy3g80.AAnYcst aXYSYCVY(androidx.core.view.AAnYcst aAnYcst) {
        androidx.core.view.AAnYcst aAnYcst2 = this.nyeBEo;
        if (aAnYcst2 != null) {
            aAnYcst2.zPJpxWz();
        }
        this.eTQUrp = null;
        this.nyeBEo = aAnYcst;
        this.uYRSwDm.ydGaB1bU(true);
        androidx.core.view.AAnYcst aAnYcst3 = this.nyeBEo;
        if (aAnYcst3 != null) {
            aAnYcst3.q1ORKN(new MY3jR());
        }
        return this;
    }

    public void bsO5Vo(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.gA0EO = contextMenuInfo;
    }

    public void c1pvtY(Bv3FS bv3FS) {
        this.yxejkub = bv3FS;
        bv3FS.setHeaderTitle(getTitle());
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.mK94T & 8) == 0) {
            return false;
        }
        if (this.eTQUrp == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.wtGiK9b;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.uYRSwDm.osx7Pl0E(this);
        }
        return false;
    }

    public char dUI84() {
        return this.uYRSwDm.d3penA() ? this.zPJpxWz : this.oZ7qYn;
    }

    public boolean eImdmIyv(boolean z10) {
        int i10 = this.eImdmIyv;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.eImdmIyv = i11;
        return i10 != i11;
    }

    public void eLbhX59K() {
        this.uYRSwDm.myMyVU(this);
    }

    public boolean eTQUrp() {
        return this.uYRSwDm.f4bPf() && dUI84() != 0;
    }

    @Override // tpy3g80.AAnYcst
    public androidx.core.view.AAnYcst eszJ2B0a() {
        return this.nyeBEo;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public boolean expandActionView() {
        if (!zPJpxWz()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.wtGiK9b;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.uYRSwDm.uTIfLNK0(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public View getActionView() {
        View view = this.eTQUrp;
        if (view != null) {
            return view;
        }
        androidx.core.view.AAnYcst aAnYcst = this.nyeBEo;
        if (aAnYcst == null) {
            return null;
        }
        View viewIvfTYNl = aAnYcst.ivfTYNl(this);
        this.eTQUrp = viewIvfTYNl;
        return viewIvfTYNl;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.qLLw0g;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.zPJpxWz;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.jAM6dcNA;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.aXYSYCVY;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.q1ORKN;
        if (drawable != null) {
            return ivfTYNl(drawable);
        }
        if (this.uTIfLNK0 == 0) {
            return null;
        }
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.uYRSwDm.sMxPLer(), this.uTIfLNK0);
        this.uTIfLNK0 = 0;
        this.q1ORKN = drawableAXYSYCVY;
        return ivfTYNl(drawableAXYSYCVY);
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.oyaOvpOs;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.n84TFkA9;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.dUI84;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.eszJ2B0a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.gA0EO;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public int getNumericModifiers() {
        return this.rjljd6i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.oZ7qYn;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.eLbhX59K;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.yxejkub;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.ivfTYNl;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.osx7Pl0E;
        return charSequence != null ? charSequence : this.ivfTYNl;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.rtsRj;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.yxejkub != null;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.jdF33N;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.eImdmIyv & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.eImdmIyv & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.eImdmIyv & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.AAnYcst aAnYcst = this.nyeBEo;
        if (aAnYcst == null || !aAnYcst.oZ7qYn()) {
            return (this.eImdmIyv & 8) == 0;
        }
        return (this.eImdmIyv & 8) == 0 && this.nyeBEo.eLbhX59K();
    }

    public final Drawable ivfTYNl(Drawable drawable) {
        if (drawable != null && this.c1pvtY && (this.bsO5Vo || this.sMxPLer)) {
            drawable = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
            if (this.bsO5Vo) {
                kvnq9ju.MY3jR.yxejkub(drawable, this.oyaOvpOs);
            }
            if (this.sMxPLer) {
                kvnq9ju.MY3jR.mTWLV(drawable, this.n84TFkA9);
            }
            this.c1pvtY = false;
        }
        return drawable;
    }

    public void jAM6dcNA(boolean z10) {
        this.jdF33N = z10;
        this.uYRSwDm.ydGaB1bU(false);
    }

    public boolean mK94T() {
        return this.uYRSwDm.wtGiK9b();
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public tpy3g80.AAnYcst setActionView(int i10) {
        Context contextSMxPLer = this.uYRSwDm.sMxPLer();
        setActionView(LayoutInflater.from(contextSMxPLer).inflate(i10, (ViewGroup) new LinearLayout(contextSMxPLer), false));
        return this;
    }

    public void n84TFkA9(boolean z10) {
        if (z10) {
            this.eImdmIyv |= 32;
        } else {
            this.eImdmIyv &= -33;
        }
    }

    public boolean nyeBEo() {
        return (this.mK94T & 4) == 4;
    }

    public String oZ7qYn() {
        char cDUI84 = dUI84();
        if (cDUI84 == 0) {
            return "";
        }
        Resources resources = this.uYRSwDm.sMxPLer().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.uYRSwDm.sMxPLer()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(phbrmr.GU39Hcg.abc_prepend_shortcut_label));
        }
        int i10 = this.uYRSwDm.d3penA() ? this.qLLw0g : this.rjljd6i;
        zDWsfFRp(sb2, i10, 65536, resources.getString(phbrmr.GU39Hcg.abc_menu_meta_shortcut_label));
        zDWsfFRp(sb2, i10, 4096, resources.getString(phbrmr.GU39Hcg.abc_menu_ctrl_shortcut_label));
        zDWsfFRp(sb2, i10, 2, resources.getString(phbrmr.GU39Hcg.abc_menu_alt_shortcut_label));
        zDWsfFRp(sb2, i10, 1, resources.getString(phbrmr.GU39Hcg.abc_menu_shift_shortcut_label));
        zDWsfFRp(sb2, i10, 4, resources.getString(phbrmr.GU39Hcg.abc_menu_sym_shortcut_label));
        zDWsfFRp(sb2, i10, 8, resources.getString(phbrmr.GU39Hcg.abc_menu_function_shortcut_label));
        if (cDUI84 == '\b') {
            sb2.append(resources.getString(phbrmr.GU39Hcg.abc_menu_delete_shortcut_label));
        } else if (cDUI84 == '\n') {
            sb2.append(resources.getString(phbrmr.GU39Hcg.abc_menu_enter_shortcut_label));
        } else if (cDUI84 != ' ') {
            sb2.append(cDUI84);
        } else {
            sb2.append(resources.getString(phbrmr.GU39Hcg.abc_menu_space_shortcut_label));
        }
        return sb2.toString();
    }

    public int osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public void oyaOvpOs(boolean z10) {
        this.eImdmIyv = (z10 ? 4 : 0) | (this.eImdmIyv & (-5));
    }

    public boolean q1ORKN() {
        return (this.eImdmIyv & 32) == 32;
    }

    public boolean qLLw0g() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.rJCQt16;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        N1vNRFSd n1vNRFSd = this.uYRSwDm;
        if (n1vNRFSd.oZ7qYn(n1vNRFSd, this)) {
            return true;
        }
        Runnable runnable = this.mTWLV;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.dUI84 != null) {
            try {
                this.uYRSwDm.sMxPLer().startActivity(this.dUI84);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        androidx.core.view.AAnYcst aAnYcst = this.nyeBEo;
        return aAnYcst != null && aAnYcst.osx7Pl0E();
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public tpy3g80.AAnYcst setActionView(View view) {
        int i10;
        this.eTQUrp = view;
        this.nyeBEo = null;
        if (view != null && view.getId() == -1 && (i10 = this.eszJ2B0a) > 0) {
            view.setId(i10);
        }
        this.uYRSwDm.myMyVU(this);
        return this;
    }

    public CharSequence rjljd6i(JQAVH.MY3jR mY3jR) {
        return (mY3jR == null || !mY3jR.eLbhX59K()) ? getTitle() : getTitleCondensed();
    }

    public void rtsRj(boolean z10) {
        int i10 = this.eImdmIyv;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.eImdmIyv = i11;
        if (i10 != i11) {
            this.uYRSwDm.ydGaB1bU(false);
        }
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public tpy3g80.AAnYcst setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.zPJpxWz == c10) {
            return this;
        }
        this.zPJpxWz = Character.toLowerCase(c10);
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.eImdmIyv;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.eImdmIyv = i11;
        if (i10 != i11) {
            this.uYRSwDm.ydGaB1bU(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.eImdmIyv & 4) != 0) {
            this.uYRSwDm.kOOHmYh(this);
            return this;
        }
        rtsRj(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.eImdmIyv |= 16;
        } else {
            this.eImdmIyv &= -17;
        }
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.uTIfLNK0 = 0;
        this.q1ORKN = drawable;
        this.c1pvtY = true;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.oyaOvpOs = colorStateList;
        this.bsO5Vo = true;
        this.c1pvtY = true;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.n84TFkA9 = mode;
        this.sMxPLer = true;
        this.c1pvtY = true;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.dUI84 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.oZ7qYn == c10) {
            return this;
        }
        this.oZ7qYn = c10;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.wtGiK9b = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.rJCQt16 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.oZ7qYn = c10;
        this.zPJpxWz = Character.toLowerCase(c11);
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.mK94T = i10;
        this.uYRSwDm.myMyVU(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.ivfTYNl = charSequence;
        this.uYRSwDm.ydGaB1bU(false);
        Bv3FS bv3FS = this.yxejkub;
        if (bv3FS != null) {
            bv3FS.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.osx7Pl0E = charSequence;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (eImdmIyv(z10)) {
            this.uYRSwDm.sgXstV(this);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.ivfTYNl;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public boolean uTIfLNK0() {
        return (this.eImdmIyv & 4) != 0;
    }

    public boolean uYRSwDm() {
        return (this.mK94T & 1) == 1;
    }

    public boolean yxejkub() {
        return (this.mK94T & 2) == 2;
    }

    public boolean zPJpxWz() {
        androidx.core.view.AAnYcst aAnYcst;
        if ((this.mK94T & 8) != 0) {
            if (this.eTQUrp == null && (aAnYcst = this.nyeBEo) != null) {
                this.eTQUrp = aAnYcst.ivfTYNl(this);
            }
            if (this.eTQUrp != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public tpy3g80.AAnYcst setContentDescription(CharSequence charSequence) {
        this.jAM6dcNA = charSequence;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public tpy3g80.AAnYcst setTooltipText(CharSequence charSequence) {
        this.rtsRj = charSequence;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.zPJpxWz == c10 && this.qLLw0g == i10) {
            return this;
        }
        this.zPJpxWz = Character.toLowerCase(c10);
        this.qLLw0g = KeyEvent.normalizeMetaState(i10);
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.oZ7qYn == c10 && this.rjljd6i == i10) {
            return this;
        }
        this.oZ7qYn = c10;
        this.rjljd6i = KeyEvent.normalizeMetaState(i10);
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // tpy3g80.AAnYcst, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.oZ7qYn = c10;
        this.rjljd6i = KeyEvent.normalizeMetaState(i10);
        this.zPJpxWz = Character.toLowerCase(c11);
        this.qLLw0g = KeyEvent.normalizeMetaState(i11);
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.q1ORKN = null;
        this.uTIfLNK0 = i10;
        this.c1pvtY = true;
        this.uYRSwDm.ydGaB1bU(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.uYRSwDm.sMxPLer().getString(i10));
    }
}
