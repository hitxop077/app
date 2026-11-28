package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements HicDZW {
    public JQAVH dNE3s;
    public HicDZW.MY3jR fdmP9GD;
    public N1vNRFSd gmzPK;
    public int i2VlO;
    public Context njNibPNp;
    public int pz7TsV;
    public Context vo5p9AUA;
    public int vskcqLTQ;
    public LayoutInflater xINpNt2d;
    public LayoutInflater zYD7SXW6;

    public MY3jR(Context context, int i10, int i11) {
        this.njNibPNp = context;
        this.zYD7SXW6 = LayoutInflater.from(context);
        this.vskcqLTQ = i10;
        this.pz7TsV = i11;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean dUI84(N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean eLbhX59K(N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10) {
        HicDZW.MY3jR mY3jR = this.fdmP9GD;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(n1vNRFSd, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public int getId() {
        return this.i2VlO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.dNE3s;
        if (viewGroup == null) {
            return;
        }
        N1vNRFSd n1vNRFSd = this.gmzPK;
        int i10 = 0;
        if (n1vNRFSd != null) {
            n1vNRFSd.oyaOvpOs();
            ArrayList arrayListZ3luKc = this.gmzPK.z3luKc();
            int size = arrayListZ3luKc.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                W7Cnq5 w7Cnq5 = (W7Cnq5) arrayListZ3luKc.get(i12);
                if (oyaOvpOs(i11, w7Cnq5)) {
                    View childAt = viewGroup.getChildAt(i11);
                    W7Cnq5 itemData = childAt instanceof JQAVH.MY3jR ? ((JQAVH.MY3jR) childAt).getItemData() : null;
                    View viewRJCQt16 = rJCQt16(w7Cnq5, childAt, viewGroup);
                    if (w7Cnq5 != itemData) {
                        viewRJCQt16.setPressed(false);
                        viewRJCQt16.jumpDrawablesToCurrentState();
                    }
                    if (viewRJCQt16 != childAt) {
                        zPJpxWz(viewRJCQt16, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!yxejkub(viewGroup, i10)) {
                i10++;
            }
        }
    }

    public JQAVH jAM6dcNA(ViewGroup viewGroup) {
        if (this.dNE3s == null) {
            JQAVH jqavh = (JQAVH) this.zYD7SXW6.inflate(this.vskcqLTQ, viewGroup, false);
            this.dNE3s = jqavh;
            jqavh.eszJ2B0a(this.gmzPK);
            ivfTYNl(true);
        }
        return this.dNE3s;
    }

    public HicDZW.MY3jR mTWLV() {
        return this.fdmP9GD;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void oZ7qYn(Context context, N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = context;
        this.xINpNt2d = LayoutInflater.from(context);
        this.gmzPK = n1vNRFSd;
    }

    public abstract boolean oyaOvpOs(int i10, W7Cnq5 w7Cnq5);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(Bv3FS bv3FS) {
        HicDZW.MY3jR mY3jR = this.fdmP9GD;
        N1vNRFSd n1vNRFSd = bv3FS;
        if (mY3jR == null) {
            return false;
        }
        if (bv3FS == null) {
            n1vNRFSd = this.gmzPK;
        }
        return mY3jR.aXYSYCVY(n1vNRFSd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View rJCQt16(W7Cnq5 w7Cnq5, View view, ViewGroup viewGroup) {
        JQAVH.MY3jR mY3jRUYRSwDm = view instanceof JQAVH.MY3jR ? (JQAVH.MY3jR) view : uYRSwDm(viewGroup);
        uTIfLNK0(w7Cnq5, mY3jRUYRSwDm);
        return (View) mY3jRUYRSwDm;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void rjljd6i(HicDZW.MY3jR mY3jR) {
        this.fdmP9GD = mY3jR;
    }

    public void rtsRj(int i10) {
        this.i2VlO = i10;
    }

    public abstract void uTIfLNK0(W7Cnq5 w7Cnq5, JQAVH.MY3jR mY3jR);

    public JQAVH.MY3jR uYRSwDm(ViewGroup viewGroup) {
        return (JQAVH.MY3jR) this.zYD7SXW6.inflate(this.pz7TsV, viewGroup, false);
    }

    public boolean yxejkub(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public void zPJpxWz(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.dNE3s).addView(view, i10);
    }
}
