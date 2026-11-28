package sgvpon;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import fu36n3.HicDZW;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public HicDZW aXYSYCVY;
    public Function0 eLbhX59K;
    public final Function0 eszJ2B0a;
    public Function0 ivfTYNl;
    public Function0 osx7Pl0E;
    public Function0 zDWsfFRp;

    public RFQ3AA8(Function0 function0, HicDZW hicDZW, Function0 function1, Function0 function2, Function0 function3, Function0 function4) {
        this.eszJ2B0a = function0;
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = function1;
        this.zDWsfFRp = function2;
        this.ivfTYNl = function3;
        this.osx7Pl0E = function4;
    }

    public final void aXYSYCVY(Menu menu, AAnYcst aAnYcst, Function0 function0) {
        if (function0 != null && menu.findItem(aAnYcst.getId()) == null) {
            eszJ2B0a(menu, aAnYcst);
        } else {
            if (function0 != null || menu.findItem(aAnYcst.getId()) == null) {
                return;
            }
            menu.removeItem(aAnYcst.getId());
        }
    }

    public final boolean dUI84(ActionMode actionMode, Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        uTIfLNK0(menu);
        return true;
    }

    public final HicDZW eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a(Menu menu, AAnYcst aAnYcst) {
        menu.add(0, aAnYcst.getId(), aAnYcst.getOrder(), aAnYcst.getTitleResource()).setShowAsAction(1);
    }

    public final boolean ivfTYNl(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (this.eLbhX59K != null) {
            eszJ2B0a(menu, AAnYcst.Copy);
        }
        if (this.zDWsfFRp != null) {
            eszJ2B0a(menu, AAnYcst.Paste);
        }
        if (this.ivfTYNl != null) {
            eszJ2B0a(menu, AAnYcst.Cut);
        }
        if (this.osx7Pl0E == null) {
            return true;
        }
        eszJ2B0a(menu, AAnYcst.SelectAll);
        return true;
    }

    public final void oZ7qYn(Function0 function0) {
        this.eLbhX59K = function0;
    }

    public final void osx7Pl0E() {
        Function0 function0 = this.eszJ2B0a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void q1ORKN(HicDZW hicDZW) {
        this.aXYSYCVY = hicDZW;
    }

    public final void qLLw0g(Function0 function0) {
        this.osx7Pl0E = function0;
    }

    public final void rjljd6i(Function0 function0) {
        this.ivfTYNl = function0;
    }

    public final void uTIfLNK0(Menu menu) {
        aXYSYCVY(menu, AAnYcst.Copy, this.eLbhX59K);
        aXYSYCVY(menu, AAnYcst.Paste, this.zDWsfFRp);
        aXYSYCVY(menu, AAnYcst.Cut, this.ivfTYNl);
        aXYSYCVY(menu, AAnYcst.SelectAll, this.osx7Pl0E);
    }

    public final boolean zDWsfFRp(ActionMode actionMode, MenuItem menuItem) {
        Intrinsics.checkNotNull(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == AAnYcst.Copy.getId()) {
            Function0 function0 = this.eLbhX59K;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == AAnYcst.Paste.getId()) {
            Function0 function1 = this.zDWsfFRp;
            if (function1 != null) {
                function1.invoke();
            }
        } else if (itemId == AAnYcst.Cut.getId()) {
            Function0 function2 = this.ivfTYNl;
            if (function2 != null) {
                function2.invoke();
            }
        } else {
            if (itemId != AAnYcst.SelectAll.getId()) {
                return false;
            }
            Function0 function3 = this.osx7Pl0E;
            if (function3 != null) {
                function3.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    public final void zPJpxWz(Function0 function0) {
        this.zDWsfFRp = function0;
    }

    public /* synthetic */ RFQ3AA8(Function0 function0, HicDZW hicDZW, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function0, (i10 & 2) != 0 ? HicDZW.ivfTYNl.eszJ2B0a() : hicDZW, (i10 & 4) != 0 ? null : function1, (i10 & 8) != 0 ? null : function2, (i10 & 16) != 0 ? null : function3, (i10 & 32) != 0 ? null : function4);
    }
}
