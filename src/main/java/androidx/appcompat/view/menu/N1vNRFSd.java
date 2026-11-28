package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.Q5YIo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements tpy3g80.MY3jR {
    public static final int[] eTQUrp = {1, 4, 5, 3, 2, 0};
    public final Resources aXYSYCVY;
    public W7Cnq5 c1pvtY;
    public boolean eLbhX59K;
    public final Context eszJ2B0a;
    public MY3jR ivfTYNl;
    public boolean mK94T;
    public View mTWLV;
    public ContextMenu.ContextMenuInfo uTIfLNK0;
    public CharSequence uYRSwDm;
    public Drawable yxejkub;
    public boolean zDWsfFRp;
    public int q1ORKN = 0;
    public boolean rJCQt16 = false;
    public boolean jAM6dcNA = false;
    public boolean rtsRj = false;
    public boolean oyaOvpOs = false;
    public boolean n84TFkA9 = false;
    public ArrayList bsO5Vo = new ArrayList();
    public CopyOnWriteArrayList sMxPLer = new CopyOnWriteArrayList();
    public boolean eImdmIyv = false;
    public ArrayList osx7Pl0E = new ArrayList();
    public ArrayList dUI84 = new ArrayList();
    public boolean oZ7qYn = true;
    public ArrayList rjljd6i = new ArrayList();
    public ArrayList zPJpxWz = new ArrayList();
    public boolean qLLw0g = true;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        boolean osx7Pl0E(W7Cnq5 w7Cnq5);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(N1vNRFSd n1vNRFSd);

        boolean eszJ2B0a(N1vNRFSd n1vNRFSd, MenuItem menuItem);
    }

    public N1vNRFSd(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = context.getResources();
        zlPyDfl(true);
    }

    public static int jdF33N(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = eTQUrp;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public static int mTWLV(ArrayList arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((W7Cnq5) arrayList.get(size)).osx7Pl0E() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    public boolean aNB31q(MenuItem menuItem, int i10) {
        return fIz14cTt(menuItem, null, i10);
    }

    public void aXYSYCVY(HicDZW hicDZW) {
        eLbhX59K(hicDZW, this.eszJ2B0a);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return eszJ2B0a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public N1vNRFSd akPTh9t(Drawable drawable) {
        oqgjooY(0, null, 0, drawable, null);
        return this;
    }

    public void baBvqf(boolean z10) {
        this.mK94T = z10;
    }

    public String bsO5Vo() {
        return "android:menu:actionviewstates";
    }

    public void bzHsCEa(MY3jR mY3jR) {
        this.ivfTYNl = mY3jR;
    }

    public W7Cnq5 c1pvtY() {
        return this.c1pvtY;
    }

    public boolean ceTXybVl() {
        return this.eImdmIyv;
    }

    @Override // android.view.Menu
    public void clear() {
        W7Cnq5 w7Cnq5 = this.c1pvtY;
        if (w7Cnq5 != null) {
            osx7Pl0E(w7Cnq5);
        }
        this.osx7Pl0E.clear();
        ydGaB1bU(true);
    }

    public void clearHeader() {
        this.yxejkub = null;
        this.uYRSwDm = null;
        this.mTWLV = null;
        ydGaB1bU(false);
    }

    @Override // android.view.Menu
    public void close() {
        ivfTYNl(true);
    }

    public boolean d3penA() {
        return this.eLbhX59K;
    }

    public final W7Cnq5 dUI84(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new W7Cnq5(this, i10, i11, i12, i13, charSequence, i14);
    }

    public N1vNRFSd dhljW(CharSequence charSequence) {
        oqgjooY(0, charSequence, 0, null, null);
        return this;
    }

    public Drawable eImdmIyv() {
        return this.yxejkub;
    }

    public void eLbhX59K(HicDZW hicDZW, Context context) {
        this.sMxPLer.add(new WeakReference(hicDZW));
        hicDZW.oZ7qYn(context, this);
        this.qLLw0g = true;
    }

    public View eTQUrp() {
        return this.mTWLV;
    }

    public boolean egsKh() {
        return !this.rJCQt16;
    }

    public MenuItem eszJ2B0a(int i10, int i11, int i12, CharSequence charSequence) {
        int iJdF33N = jdF33N(i12);
        W7Cnq5 w7Cnq5DUI84 = dUI84(i10, i11, i12, iJdF33N, charSequence, this.q1ORKN);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.uTIfLNK0;
        if (contextMenuInfo != null) {
            w7Cnq5DUI84.bsO5Vo(contextMenuInfo);
        }
        ArrayList arrayList = this.osx7Pl0E;
        arrayList.add(mTWLV(arrayList, iJdF33N), w7Cnq5DUI84);
        ydGaB1bU(true);
        return w7Cnq5DUI84;
    }

    public boolean f4bPf() {
        return this.zDWsfFRp;
    }

    public boolean fIz14cTt(MenuItem menuItem, HicDZW hicDZW, int i10) {
        W7Cnq5 w7Cnq5 = (W7Cnq5) menuItem;
        if (w7Cnq5 == null || !w7Cnq5.isEnabled()) {
            return false;
        }
        boolean zQLLw0g = w7Cnq5.qLLw0g();
        androidx.core.view.AAnYcst aAnYcstEszJ2B0a = w7Cnq5.eszJ2B0a();
        boolean z10 = aAnYcstEszJ2B0a != null && aAnYcstEszJ2B0a.aXYSYCVY();
        if (w7Cnq5.zPJpxWz()) {
            boolean zExpandActionView = w7Cnq5.expandActionView() | zQLLw0g;
            if (zExpandActionView) {
                ivfTYNl(true);
            }
            return zExpandActionView;
        }
        if (!w7Cnq5.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                ivfTYNl(true);
            }
            return zQLLw0g;
        }
        if ((i10 & 4) == 0) {
            ivfTYNl(false);
        }
        if (!w7Cnq5.hasSubMenu()) {
            w7Cnq5.c1pvtY(new Bv3FS(sMxPLer(), this, w7Cnq5));
        }
        Bv3FS bv3FS = (Bv3FS) w7Cnq5.getSubMenu();
        if (z10) {
            aAnYcstEszJ2B0a.dUI84(bv3FS);
        }
        boolean zQ1ORKN = q1ORKN(bv3FS, hicDZW) | zQLLw0g;
        if (!zQ1ORKN) {
            ivfTYNl(true);
        }
        return zQ1ORKN;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i11);
            if (w7Cnq5.getItemId() == i10) {
                return w7Cnq5;
            }
            if (w7Cnq5.hasSubMenu() && (menuItemFindItem = w7Cnq5.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public Resources gA0EO() {
        return this.aXYSYCVY;
    }

    public void gOqrBax(Bundle bundle) {
        qLLw0g(bundle);
    }

    public void gbFHS2() {
        if (this.rJCQt16) {
            return;
        }
        this.rJCQt16 = true;
        this.jAM6dcNA = false;
        this.rtsRj = false;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return (MenuItem) this.osx7Pl0E.get(i10);
    }

    public void hOK23P5(Bundle bundle) {
        zPJpxWz(bundle);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.mK94T) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((W7Cnq5) this.osx7Pl0E.get(i10)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public N1vNRFSd htsFy(int i10) {
        oqgjooY(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return jAM6dcNA(i10, keyEvent) != null;
    }

    public final void ivfTYNl(boolean z10) {
        if (this.n84TFkA9) {
            return;
        }
        this.n84TFkA9 = true;
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW = (HicDZW) weakReference.get();
            if (hicDZW == null) {
                this.sMxPLer.remove(weakReference);
            } else {
                hicDZW.eszJ2B0a(this, z10);
            }
        }
        this.n84TFkA9 = false;
    }

    public W7Cnq5 jAM6dcNA(int i10, KeyEvent keyEvent) {
        ArrayList arrayList = this.bsO5Vo;
        arrayList.clear();
        rtsRj(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (W7Cnq5) arrayList.get(0);
        }
        boolean zD3penA = d3penA();
        for (int i11 = 0; i11 < size; i11++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) arrayList.get(i11);
            char alphabeticShortcut = zD3penA ? w7Cnq5.getAlphabeticShortcut() : w7Cnq5.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zD3penA && alphabeticShortcut == '\b' && i10 == 67))) {
                return w7Cnq5;
            }
        }
        return null;
    }

    public N1vNRFSd jNLC3lHE(int i10) {
        this.q1ORKN = i10;
        return this;
    }

    public void kOOHmYh(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.osx7Pl0E.size();
        gbFHS2();
        for (int i10 = 0; i10 < size; i10++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i10);
            if (w7Cnq5.getGroupId() == groupId && w7Cnq5.uTIfLNK0() && w7Cnq5.isCheckable()) {
                w7Cnq5.rtsRj(w7Cnq5 == menuItem);
            }
        }
        oFBLnx7();
    }

    public void m7KrVcu(HicDZW hicDZW) {
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW2 = (HicDZW) weakReference.get();
            if (hicDZW2 == null || hicDZW2 == hicDZW) {
                this.sMxPLer.remove(weakReference);
            }
        }
    }

    public CharSequence mK94T() {
        return this.uYRSwDm;
    }

    public void myMyVU(W7Cnq5 w7Cnq5) {
        this.qLLw0g = true;
        ydGaB1bU(true);
    }

    public ArrayList n84TFkA9() {
        oyaOvpOs();
        return this.rjljd6i;
    }

    public ArrayList nyeBEo() {
        oyaOvpOs();
        return this.zPJpxWz;
    }

    public void oFBLnx7() {
        this.rJCQt16 = false;
        if (this.jAM6dcNA) {
            this.jAM6dcNA = false;
            ydGaB1bU(this.rtsRj);
        }
    }

    public boolean oZ7qYn(N1vNRFSd n1vNRFSd, MenuItem menuItem) {
        MY3jR mY3jR = this.ivfTYNl;
        return mY3jR != null && mY3jR.eszJ2B0a(n1vNRFSd, menuItem);
    }

    public final void oqgjooY(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesGA0EO = gA0EO();
        if (view != null) {
            this.mTWLV = view;
            this.uYRSwDm = null;
            this.yxejkub = null;
        } else {
            if (i10 > 0) {
                this.uYRSwDm = resourcesGA0EO.getText(i10);
            } else if (charSequence != null) {
                this.uYRSwDm = charSequence;
            }
            if (i11 > 0) {
                this.yxejkub = fc6oya3h.RFQ3AA8.osx7Pl0E(sMxPLer(), i11);
            } else if (drawable != null) {
                this.yxejkub = drawable;
            }
            this.mTWLV = null;
        }
        ydGaB1bU(false);
    }

    public boolean osx7Pl0E(W7Cnq5 w7Cnq5) {
        boolean zDUI84 = false;
        if (!this.sMxPLer.isEmpty() && this.c1pvtY == w7Cnq5) {
            gbFHS2();
            for (WeakReference weakReference : this.sMxPLer) {
                HicDZW hicDZW = (HicDZW) weakReference.get();
                if (hicDZW != null) {
                    zDUI84 = hicDZW.dUI84(this, w7Cnq5);
                    if (zDUI84) {
                        break;
                    }
                } else {
                    this.sMxPLer.remove(weakReference);
                }
            }
            oFBLnx7();
            if (zDUI84) {
                this.c1pvtY = null;
            }
        }
        return zDUI84;
    }

    public void oyaOvpOs() {
        ArrayList arrayListZ3luKc = z3luKc();
        if (this.qLLw0g) {
            boolean zOsx7Pl0E = false;
            for (WeakReference weakReference : this.sMxPLer) {
                HicDZW hicDZW = (HicDZW) weakReference.get();
                if (hicDZW == null) {
                    this.sMxPLer.remove(weakReference);
                } else {
                    zOsx7Pl0E |= hicDZW.osx7Pl0E();
                }
            }
            if (zOsx7Pl0E) {
                this.rjljd6i.clear();
                this.zPJpxWz.clear();
                int size = arrayListZ3luKc.size();
                for (int i10 = 0; i10 < size; i10++) {
                    W7Cnq5 w7Cnq5 = (W7Cnq5) arrayListZ3luKc.get(i10);
                    if (w7Cnq5.q1ORKN()) {
                        this.rjljd6i.add(w7Cnq5);
                    } else {
                        this.zPJpxWz.add(w7Cnq5);
                    }
                }
            } else {
                this.rjljd6i.clear();
                this.zPJpxWz.clear();
                this.zPJpxWz.addAll(z3luKc());
            }
            this.qLLw0g = false;
        }
    }

    public N1vNRFSd pXVfQS(View view) {
        oqgjooY(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return aNB31q(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        W7Cnq5 w7Cnq5JAM6dcNA = jAM6dcNA(i10, keyEvent);
        boolean zANB31q = w7Cnq5JAM6dcNA != null ? aNB31q(w7Cnq5JAM6dcNA, i11) : false;
        if ((i11 & 2) != 0) {
            ivfTYNl(true);
        }
        return zANB31q;
    }

    public final boolean q1ORKN(Bv3FS bv3FS, HicDZW hicDZW) {
        if (this.sMxPLer.isEmpty()) {
            return false;
        }
        boolean zQ1ORKN = hicDZW != null ? hicDZW.q1ORKN(bv3FS) : false;
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW2 = (HicDZW) weakReference.get();
            if (hicDZW2 == null) {
                this.sMxPLer.remove(weakReference);
            } else if (!zQ1ORKN) {
                zQ1ORKN = hicDZW2.q1ORKN(bv3FS);
            }
        }
        return zQ1ORKN;
    }

    public final void qLLw0g(Bundle bundle) {
        Parcelable parcelableZDWsfFRp;
        if (this.sMxPLer.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW = (HicDZW) weakReference.get();
            if (hicDZW == null) {
                this.sMxPLer.remove(weakReference);
            } else {
                int id2 = hicDZW.getId();
                if (id2 > 0 && (parcelableZDWsfFRp = hicDZW.zDWsfFRp()) != null) {
                    sparseArray.put(id2, parcelableZDWsfFRp);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public int rJCQt16(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((W7Cnq5) this.osx7Pl0E.get(i11)).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iUYRSwDm = uYRSwDm(i10);
        if (iUYRSwDm >= 0) {
            int size = this.osx7Pl0E.size() - iUYRSwDm;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || ((W7Cnq5) this.osx7Pl0E.get(iUYRSwDm)).getGroupId() != i10) {
                    break;
                }
                sVizei(iUYRSwDm, false);
                i11 = i12;
            }
            ydGaB1bU(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        sVizei(rJCQt16(i10), true);
    }

    public final void rjljd6i(boolean z10) {
        if (this.sMxPLer.isEmpty()) {
            return;
        }
        gbFHS2();
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW = (HicDZW) weakReference.get();
            if (hicDZW == null) {
                this.sMxPLer.remove(weakReference);
            } else {
                hicDZW.ivfTYNl(z10);
            }
        }
        oFBLnx7();
    }

    public void rrOpSI(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(bsO5Vo());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((Bv3FS) item.getSubMenu()).rrOpSI(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void rtsRj(List list, int i10, KeyEvent keyEvent) {
        boolean zD3penA = d3penA();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.osx7Pl0E.size();
            for (int i11 = 0; i11 < size; i11++) {
                W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i11);
                if (w7Cnq5.hasSubMenu()) {
                    ((N1vNRFSd) w7Cnq5.getSubMenu()).rtsRj(list, i10, keyEvent);
                }
                char alphabeticShortcut = zD3penA ? w7Cnq5.getAlphabeticShortcut() : w7Cnq5.getNumericShortcut();
                if ((modifiers & 69647) == ((zD3penA ? w7Cnq5.getAlphabeticModifiers() : w7Cnq5.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zD3penA && alphabeticShortcut == '\b' && i10 == 67)) && w7Cnq5.isEnabled()) {
                        list.add(w7Cnq5);
                    }
                }
            }
        }
    }

    public Context sMxPLer() {
        return this.eszJ2B0a;
    }

    public final void sVizei(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.osx7Pl0E.size()) {
            return;
        }
        this.osx7Pl0E.remove(i10);
        if (z10) {
            ydGaB1bU(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.osx7Pl0E.size();
        for (int i11 = 0; i11 < size; i11++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i11);
            if (w7Cnq5.getGroupId() == i10) {
                w7Cnq5.oyaOvpOs(z11);
                w7Cnq5.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.eImdmIyv = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.osx7Pl0E.size();
        for (int i11 = 0; i11 < size; i11++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i11);
            if (w7Cnq5.getGroupId() == i10) {
                w7Cnq5.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.osx7Pl0E.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i11);
            if (w7Cnq5.getGroupId() == i10 && w7Cnq5.eImdmIyv(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            ydGaB1bU(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.eLbhX59K = z10;
        ydGaB1bU(false);
    }

    public void sgXstV(W7Cnq5 w7Cnq5) {
        this.oZ7qYn = true;
        ydGaB1bU(true);
    }

    @Override // android.view.Menu
    public int size() {
        return this.osx7Pl0E.size();
    }

    public boolean uTIfLNK0(W7Cnq5 w7Cnq5) {
        boolean zELbhX59K = false;
        if (this.sMxPLer.isEmpty()) {
            return false;
        }
        gbFHS2();
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW = (HicDZW) weakReference.get();
            if (hicDZW != null) {
                zELbhX59K = hicDZW.eLbhX59K(this, w7Cnq5);
                if (zELbhX59K) {
                    break;
                }
            } else {
                this.sMxPLer.remove(weakReference);
            }
        }
        oFBLnx7();
        if (zELbhX59K) {
            this.c1pvtY = w7Cnq5;
        }
        return zELbhX59K;
    }

    public int uYRSwDm(int i10) {
        return yxejkub(i10, 0);
    }

    public N1vNRFSd wZvYQ(int i10) {
        oqgjooY(0, null, i10, null, null);
        return this;
    }

    public boolean wtGiK9b() {
        return this.oyaOvpOs;
    }

    public void ydGaB1bU(boolean z10) {
        if (this.rJCQt16) {
            this.jAM6dcNA = true;
            if (z10) {
                this.rtsRj = true;
                return;
            }
            return;
        }
        if (z10) {
            this.oZ7qYn = true;
            this.qLLw0g = true;
        }
        rjljd6i(z10);
    }

    public void yiLiUsMh(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((Bv3FS) item.getSubMenu()).yiLiUsMh(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(bsO5Vo(), sparseArray);
        }
    }

    public int yxejkub(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (((W7Cnq5) this.osx7Pl0E.get(i11)).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public ArrayList z3luKc() {
        if (!this.oZ7qYn) {
            return this.dUI84;
        }
        this.dUI84.clear();
        int size = this.osx7Pl0E.size();
        for (int i10 = 0; i10 < size; i10++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.osx7Pl0E.get(i10);
            if (w7Cnq5.isVisible()) {
                this.dUI84.add(w7Cnq5);
            }
        }
        this.oZ7qYn = false;
        this.qLLw0g = true;
        return this.dUI84;
    }

    public void zDWsfFRp() {
        MY3jR mY3jR = this.ivfTYNl;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(this);
        }
    }

    public final void zPJpxWz(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.sMxPLer.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : this.sMxPLer) {
            HicDZW hicDZW = (HicDZW) weakReference.get();
            if (hicDZW == null) {
                this.sMxPLer.remove(weakReference);
            } else {
                int id2 = hicDZW.getId();
                if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                    hicDZW.qLLw0g(parcelable);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final void zlPyDfl(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.aXYSYCVY.getConfiguration().keyboard != 1 && Q5YIo.uTIfLNK0(ViewConfiguration.get(this.eszJ2B0a), this.eszJ2B0a);
        }
        this.zDWsfFRp = z11;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return eszJ2B0a(0, 0, 0, this.aXYSYCVY.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.aXYSYCVY.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return eszJ2B0a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        W7Cnq5 w7Cnq5 = (W7Cnq5) eszJ2B0a(i10, i11, i12, charSequence);
        Bv3FS bv3FS = new Bv3FS(this.eszJ2B0a, this, w7Cnq5);
        w7Cnq5.c1pvtY(bv3FS);
        return bv3FS;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return eszJ2B0a(i10, i11, i12, this.aXYSYCVY.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.aXYSYCVY.getString(i13));
    }

    public N1vNRFSd fk0tr() {
        return this;
    }
}
