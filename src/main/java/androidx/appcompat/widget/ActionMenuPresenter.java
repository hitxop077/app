package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuPresenter extends androidx.appcompat.view.menu.MY3jR implements androidx.core.view.AAnYcst.MY3jR {
    public int aunfN;
    public boolean bBHqyf;
    public N1vNRFSd c7YX1WU9;
    public boolean cOkM2;
    public Drawable ca3iT;
    public AAnYcst egwiL;
    public boolean gzG2nSGx;
    public final XbU7b hPPIn;
    public RFQ3AA8 jac3rpKK;
    public boolean kEFka3;
    public int lw3QOa;
    public final SparseBooleanArray lxTJQA;
    public boolean nhkrxQ;
    public boolean qLTwSRg;
    public int sRtu3PUY;
    public int tEbMphw;
    public MY3jR unpHX;
    public boolean xnFvJEz;
    public int ytgMq;
    public LNd998w zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends ActionMenuItemView.AAnYcst {
        public AAnYcst() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AAnYcst
        public w21gkqr.XbU7b eszJ2B0a() {
            MY3jR mY3jR = ActionMenuPresenter.this.unpHX;
            if (mY3jR != null) {
                return mY3jR.eLbhX59K();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AppCompatImageView implements ActionMenuView.MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends AliKj1I {
            public final /* synthetic */ ActionMenuPresenter i2VlO;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.i2VlO = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.AliKj1I
            public w21gkqr.XbU7b aXYSYCVY() {
                N1vNRFSd n1vNRFSd = ActionMenuPresenter.this.c7YX1WU9;
                if (n1vNRFSd == null) {
                    return null;
                }
                return n1vNRFSd.eLbhX59K();
            }

            @Override // androidx.appcompat.widget.AliKj1I
            public boolean eLbhX59K() {
                ActionMenuPresenter.this.ydGaB1bU();
                return true;
            }

            @Override // androidx.appcompat.widget.AliKj1I
            public boolean zDWsfFRp() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.jac3rpKK != null) {
                    return false;
                }
                actionMenuPresenter.gA0EO();
                return true;
            }
        }

        public LNd998w(Context context) {
            super(context, null, phbrmr.MY3jR.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            BgOcqi.eszJ2B0a(this, getContentDescription());
            setOnTouchListener(new MY3jR(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.MY3jR
        public boolean aXYSYCVY() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.MY3jR
        public boolean eszJ2B0a() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.ydGaB1bU();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                kvnq9ju.MY3jR.q1ORKN(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR extends androidx.appcompat.view.menu.GU39Hcg {
        public MY3jR(Context context, androidx.appcompat.view.menu.Bv3FS bv3FS, View view) {
            super(context, bv3FS, view, false, phbrmr.MY3jR.actionOverflowMenuStyle);
            if (!((androidx.appcompat.view.menu.W7Cnq5) bv3FS.getItem()).q1ORKN()) {
                View view2 = ActionMenuPresenter.this.zigsCJW;
                osx7Pl0E(view2 == null ? (View) ActionMenuPresenter.this.dNE3s : view2);
            }
            zPJpxWz(ActionMenuPresenter.this.hPPIn);
        }

        @Override // androidx.appcompat.view.menu.GU39Hcg
        public void ivfTYNl() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.unpHX = null;
            actionMenuPresenter.tEbMphw = 0;
            super.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class N1vNRFSd extends androidx.appcompat.view.menu.GU39Hcg {
        public N1vNRFSd(Context context, androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, View view, boolean z10) {
            super(context, n1vNRFSd, view, z10, phbrmr.MY3jR.actionOverflowMenuStyle);
            oZ7qYn(8388613);
            zPJpxWz(ActionMenuPresenter.this.hPPIn);
        }

        @Override // androidx.appcompat.view.menu.GU39Hcg
        public void ivfTYNl() {
            if (ActionMenuPresenter.this.gmzPK != null) {
                ActionMenuPresenter.this.gmzPK.close();
            }
            ActionMenuPresenter.this.c7YX1WU9 = null;
            super.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class RFQ3AA8 implements Runnable {
        public N1vNRFSd njNibPNp;

        public RFQ3AA8(N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.gmzPK != null) {
                ActionMenuPresenter.this.gmzPK.zDWsfFRp();
            }
            View view = (View) ActionMenuPresenter.this.dNE3s;
            if (view != null && view.getWindowToken() != null && this.njNibPNp.uTIfLNK0()) {
                ActionMenuPresenter.this.c7YX1WU9 = this.njNibPNp;
            }
            ActionMenuPresenter.this.jac3rpKK = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
        }

        public SavedState(Parcel parcel) {
            this.njNibPNp = parcel.readInt();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements androidx.appcompat.view.menu.HicDZW.MY3jR {
        public XbU7b() {
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public boolean aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd == ActionMenuPresenter.this.gmzPK) {
                return false;
            }
            ActionMenuPresenter.this.tEbMphw = ((androidx.appcompat.view.menu.Bv3FS) n1vNRFSd).getItem().getItemId();
            androidx.appcompat.view.menu.HicDZW.MY3jR mY3jRMTWLV = ActionMenuPresenter.this.mTWLV();
            if (mY3jRMTWLV != null) {
                return mY3jRMTWLV.aXYSYCVY(n1vNRFSd);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
            if (n1vNRFSd instanceof androidx.appcompat.view.menu.Bv3FS) {
                n1vNRFSd.fk0tr().ivfTYNl(false);
            }
            androidx.appcompat.view.menu.HicDZW.MY3jR mY3jRMTWLV = ActionMenuPresenter.this.mTWLV();
            if (mY3jRMTWLV != null) {
                mY3jRMTWLV.eszJ2B0a(n1vNRFSd, z10);
            }
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, phbrmr.W7Cnq5.abc_action_menu_layout, phbrmr.W7Cnq5.abc_action_menu_item_layout);
        this.lxTJQA = new SparseBooleanArray();
        this.hPPIn = new XbU7b();
    }

    @Override // androidx.core.view.AAnYcst.MY3jR
    public void aXYSYCVY(boolean z10) {
        if (z10) {
            super.q1ORKN(null);
            return;
        }
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = this.gmzPK;
        if (n1vNRFSd != null) {
            n1vNRFSd.ivfTYNl(false);
        }
    }

    public void ceTXybVl(Configuration configuration) {
        if (!this.qLTwSRg) {
            this.lw3QOa = nozcevf.MY3jR.aXYSYCVY(this.vo5p9AUA).zDWsfFRp();
        }
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = this.gmzPK;
        if (n1vNRFSd != null) {
            n1vNRFSd.ydGaB1bU(true);
        }
    }

    public void d3penA(boolean z10) {
        this.gzG2nSGx = z10;
    }

    public boolean egsKh() {
        N1vNRFSd n1vNRFSd = this.c7YX1WU9;
        return n1vNRFSd != null && n1vNRFSd.zDWsfFRp();
    }

    @Override // androidx.appcompat.view.menu.MY3jR, androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
        nyeBEo();
        super.eszJ2B0a(n1vNRFSd, z10);
    }

    public void f4bPf(ActionMenuView actionMenuView) {
        this.dNE3s = actionMenuView;
        actionMenuView.eszJ2B0a(this.gmzPK);
    }

    public boolean fk0tr() {
        MY3jR mY3jR = this.unpHX;
        if (mY3jR == null) {
            return false;
        }
        mY3jR.aXYSYCVY();
        return true;
    }

    public boolean gA0EO() {
        Object obj;
        RFQ3AA8 rfq3aa8 = this.jac3rpKK;
        if (rfq3aa8 != null && (obj = this.dNE3s) != null) {
            ((View) obj).removeCallbacks(rfq3aa8);
            this.jac3rpKK = null;
            return true;
        }
        N1vNRFSd n1vNRFSd = this.c7YX1WU9;
        if (n1vNRFSd == null) {
            return false;
        }
        n1vNRFSd.aXYSYCVY();
        return true;
    }

    @Override // androidx.appcompat.view.menu.MY3jR, androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        super.ivfTYNl(z10);
        ((View) this.dNE3s).requestLayout();
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = this.gmzPK;
        boolean z11 = false;
        if (n1vNRFSd != null) {
            ArrayList arrayListN84TFkA9 = n1vNRFSd.n84TFkA9();
            int size = arrayListN84TFkA9.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.core.view.AAnYcst aAnYcstEszJ2B0a = ((androidx.appcompat.view.menu.W7Cnq5) arrayListN84TFkA9.get(i10)).eszJ2B0a();
                if (aAnYcstEszJ2B0a != null) {
                    aAnYcstEszJ2B0a.qLLw0g(this);
                }
            }
        }
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd2 = this.gmzPK;
        ArrayList arrayListNyeBEo = n1vNRFSd2 != null ? n1vNRFSd2.nyeBEo() : null;
        if (this.xnFvJEz && arrayListNyeBEo != null) {
            int size2 = arrayListNyeBEo.size();
            if (size2 == 1) {
                z11 = !((androidx.appcompat.view.menu.W7Cnq5) arrayListNyeBEo.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.zigsCJW == null) {
                this.zigsCJW = new LNd998w(this.njNibPNp);
            }
            ViewGroup viewGroup = (ViewGroup) this.zigsCJW.getParent();
            if (viewGroup != this.dNE3s) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.zigsCJW);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.dNE3s;
                actionMenuView.addView(this.zigsCJW, actionMenuView.uYRSwDm());
            }
        } else {
            LNd998w lNd998w = this.zigsCJW;
            if (lNd998w != null) {
                Object parent = lNd998w.getParent();
                Object obj = this.dNE3s;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.zigsCJW);
                }
            }
        }
        ((ActionMenuView) this.dNE3s).setOverflowReserved(this.xnFvJEz);
    }

    @Override // androidx.appcompat.view.menu.MY3jR
    public androidx.appcompat.view.menu.JQAVH jAM6dcNA(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.JQAVH jqavh = this.dNE3s;
        androidx.appcompat.view.menu.JQAVH jqavhJAM6dcNA = super.jAM6dcNA(viewGroup);
        if (jqavh != jqavhJAM6dcNA) {
            ((ActionMenuView) jqavhJAM6dcNA).setPresenter(this);
        }
        return jqavhJAM6dcNA;
    }

    public Drawable jdF33N() {
        LNd998w lNd998w = this.zigsCJW;
        if (lNd998w != null) {
            return lNd998w.getDrawable();
        }
        if (this.bBHqyf) {
            return this.ca3iT;
        }
        return null;
    }

    public void myMyVU(Drawable drawable) {
        LNd998w lNd998w = this.zigsCJW;
        if (lNd998w != null) {
            lNd998w.setImageDrawable(drawable);
        } else {
            this.bBHqyf = true;
            this.ca3iT = drawable;
        }
    }

    public boolean nyeBEo() {
        return gA0EO() | fk0tr();
    }

    @Override // androidx.appcompat.view.menu.MY3jR, androidx.appcompat.view.menu.HicDZW
    public void oZ7qYn(Context context, androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        super.oZ7qYn(context, n1vNRFSd);
        Resources resources = context.getResources();
        nozcevf.MY3jR mY3jRAXYSYCVY = nozcevf.MY3jR.aXYSYCVY(context);
        if (!this.cOkM2) {
            this.xnFvJEz = mY3jRAXYSYCVY.oZ7qYn();
        }
        if (!this.nhkrxQ) {
            this.sRtu3PUY = mY3jRAXYSYCVY.eLbhX59K();
        }
        if (!this.qLTwSRg) {
            this.lw3QOa = mY3jRAXYSYCVY.zDWsfFRp();
        }
        int measuredWidth = this.sRtu3PUY;
        if (this.xnFvJEz) {
            if (this.zigsCJW == null) {
                LNd998w lNd998w = new LNd998w(this.njNibPNp);
                this.zigsCJW = lNd998w;
                if (this.bBHqyf) {
                    lNd998w.setImageDrawable(this.ca3iT);
                    this.ca3iT = null;
                    this.bBHqyf = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.zigsCJW.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.zigsCJW.getMeasuredWidth();
        } else {
            this.zigsCJW = null;
        }
        this.ytgMq = measuredWidth;
        this.aunfN = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.W7Cnq5] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean osx7Pl0E() {
        ArrayList arrayListZ3luKc;
        int size;
        int i10;
        int iOyaOvpOs;
        ?? r10;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = actionMenuPresenter.gmzPK;
        View view = null;
        ?? r11 = 0;
        if (n1vNRFSd != null) {
            arrayListZ3luKc = n1vNRFSd.z3luKc();
            size = arrayListZ3luKc.size();
        } else {
            arrayListZ3luKc = null;
            size = 0;
        }
        int i11 = actionMenuPresenter.lw3QOa;
        int i12 = actionMenuPresenter.ytgMq;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.dNE3s;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.W7Cnq5 w7Cnq5 = (androidx.appcompat.view.menu.W7Cnq5) arrayListZ3luKc.get(i15);
            if (w7Cnq5.yxejkub()) {
                i13++;
            } else if (w7Cnq5.uYRSwDm()) {
                i14++;
            } else {
                z10 = true;
            }
            if (actionMenuPresenter.gzG2nSGx && w7Cnq5.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (actionMenuPresenter.xnFvJEz && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.lxTJQA;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.kEFka3) {
            int i17 = actionMenuPresenter.aunfN;
            iOyaOvpOs = i12 / i17;
            i10 = i17 + ((i12 % i17) / iOyaOvpOs);
        } else {
            i10 = 0;
            iOyaOvpOs = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = actionMenuPresenter;
        while (i18 < size) {
            ?? r15 = (androidx.appcompat.view.menu.W7Cnq5) arrayListZ3luKc.get(i18);
            if (r15.yxejkub()) {
                View viewRJCQt16 = r12.rJCQt16(r15, view, viewGroup);
                if (r12.kEFka3) {
                    iOyaOvpOs -= ActionMenuView.oyaOvpOs(viewRJCQt16, i10, iOyaOvpOs, iMakeMeasureSpec, r11);
                } else {
                    viewRJCQt16.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewRJCQt16.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.n84TFkA9(true);
                r10 = r11;
            } else if (r15.uYRSwDm()) {
                int groupId2 = r15.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.kEFka3 || iOyaOvpOs > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewRJCQt17 = r12.rJCQt16(r15, null, viewGroup);
                    if (r12.kEFka3) {
                        int iOyaOvpOs2 = ActionMenuView.oyaOvpOs(viewRJCQt17, i10, iOyaOvpOs, iMakeMeasureSpec, 0);
                        iOyaOvpOs -= iOyaOvpOs2;
                        if (iOyaOvpOs2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewRJCQt17.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewRJCQt17.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.kEFka3 ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.W7Cnq5 w7Cnq6 = (androidx.appcompat.view.menu.W7Cnq5) arrayListZ3luKc.get(i20);
                        if (w7Cnq6.getGroupId() == groupId2) {
                            if (w7Cnq6.q1ORKN()) {
                                i16++;
                            }
                            w7Cnq6.n84TFkA9(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                r15.n84TFkA9(z12);
                r10 = 0;
            } else {
                r10 = r11;
                r15.n84TFkA9(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.MY3jR
    public boolean oyaOvpOs(int i10, androidx.appcompat.view.menu.W7Cnq5 w7Cnq5) {
        return w7Cnq5.q1ORKN();
    }

    @Override // androidx.appcompat.view.menu.MY3jR, androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(androidx.appcompat.view.menu.Bv3FS bv3FS) {
        boolean z10 = false;
        if (!bv3FS.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.Bv3FS bv3FS2 = bv3FS;
        while (bv3FS2.supclA() != this.gmzPK) {
            bv3FS2 = (androidx.appcompat.view.menu.Bv3FS) bv3FS2.supclA();
        }
        View viewWtGiK9b = wtGiK9b(bv3FS2.getItem());
        if (viewWtGiK9b == null) {
            return false;
        }
        this.tEbMphw = bv3FS.getItem().getItemId();
        int size = bv3FS.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = bv3FS.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        MY3jR mY3jR = new MY3jR(this.vo5p9AUA, bv3FS, viewWtGiK9b);
        this.unpHX = mY3jR;
        mY3jR.dUI84(z10);
        this.unpHX.qLLw0g();
        super.q1ORKN(bv3FS);
        return true;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void qLLw0g(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i10 = ((SavedState) parcelable).njNibPNp) > 0 && (menuItemFindItem = this.gmzPK.findItem(i10)) != null) {
            q1ORKN((androidx.appcompat.view.menu.Bv3FS) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.MY3jR
    public View rJCQt16(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5, View view, ViewGroup viewGroup) {
        View actionView = w7Cnq5.getActionView();
        if (actionView == null || w7Cnq5.zPJpxWz()) {
            actionView = super.rJCQt16(w7Cnq5, view, viewGroup);
        }
        actionView.setVisibility(w7Cnq5.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    public void sgXstV(boolean z10) {
        this.xnFvJEz = z10;
        this.cOkM2 = true;
    }

    @Override // androidx.appcompat.view.menu.MY3jR
    public void uTIfLNK0(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5, androidx.appcompat.view.menu.JQAVH.MY3jR mY3jR) {
        mY3jR.ivfTYNl(w7Cnq5, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) mY3jR;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.dNE3s);
        if (this.egwiL == null) {
            this.egwiL = new AAnYcst();
        }
        actionMenuItemView.setPopupCallback(this.egwiL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View wtGiK9b(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.dNE3s;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.JQAVH.MY3jR) && ((androidx.appcompat.view.menu.JQAVH.MY3jR) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean ydGaB1bU() {
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd;
        if (!this.xnFvJEz || egsKh() || (n1vNRFSd = this.gmzPK) == null || this.dNE3s == null || this.jac3rpKK != null || n1vNRFSd.nyeBEo().isEmpty()) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(new N1vNRFSd(this.vo5p9AUA, this.gmzPK, this.zigsCJW, true));
        this.jac3rpKK = rfq3aa8;
        ((View) this.dNE3s).post(rfq3aa8);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MY3jR
    public boolean yxejkub(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.zigsCJW) {
            return false;
        }
        return super.yxejkub(viewGroup, i10);
    }

    public boolean z3luKc() {
        return this.jac3rpKK != null || egsKh();
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public Parcelable zDWsfFRp() {
        SavedState savedState = new SavedState();
        savedState.njNibPNp = this.tEbMphw;
        return savedState;
    }
}
