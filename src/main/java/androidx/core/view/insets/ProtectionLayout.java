package androidx.core.view.insets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import qojn7z.RFQ3AA8;
import szvhyr.AAnYcst;
import xg1i86h.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ProtectionLayout extends FrameLayout {
    public static final Object gmzPK = new Object();
    public final List njNibPNp;
    public AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ FrameLayout.LayoutParams eszJ2B0a;

        public MY3jR(FrameLayout.LayoutParams layoutParams, View view) {
            this.eszJ2B0a = layoutParams;
            this.aXYSYCVY = view;
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void aXYSYCVY(Drawable drawable) {
            this.aXYSYCVY.setBackground(drawable);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void dUI84(float f10) {
            this.aXYSYCVY.setTranslationY(f10);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void eLbhX59K(int i10) {
            FrameLayout.LayoutParams layoutParams = this.eszJ2B0a;
            layoutParams.height = i10;
            this.aXYSYCVY.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void eszJ2B0a(boolean z10) {
            this.aXYSYCVY.setVisibility(z10 ? 0 : 4);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void ivfTYNl(int i10) {
            FrameLayout.LayoutParams layoutParams = this.eszJ2B0a;
            layoutParams.width = i10;
            this.aXYSYCVY.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void oZ7qYn(N1vNRFSd n1vNRFSd) {
            FrameLayout.LayoutParams layoutParams = this.eszJ2B0a;
            layoutParams.leftMargin = n1vNRFSd.eszJ2B0a;
            layoutParams.topMargin = n1vNRFSd.aXYSYCVY;
            layoutParams.rightMargin = n1vNRFSd.eLbhX59K;
            layoutParams.bottomMargin = n1vNRFSd.zDWsfFRp;
            this.aXYSYCVY.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void osx7Pl0E(float f10) {
            this.aXYSYCVY.setTranslationX(f10);
        }

        @Override // androidx.core.view.insets.MY3jR.C0581MY3jR.InterfaceC0582MY3jR
        public void zDWsfFRp(float f10) {
            this.aXYSYCVY.setAlpha(f10);
        }
    }

    public ProtectionLayout(Context context) {
        super(context);
        this.njNibPNp = new ArrayList();
    }

    private szvhyr.N1vNRFSd getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        int i10 = RFQ3AA8.tag_system_bar_state_monitor;
        Object tag = viewGroup.getTag(i10);
        if (tag instanceof szvhyr.N1vNRFSd) {
            return (szvhyr.N1vNRFSd) tag;
        }
        szvhyr.N1vNRFSd n1vNRFSd = new szvhyr.N1vNRFSd(viewGroup);
        viewGroup.setTag(i10, n1vNRFSd);
        return n1vNRFSd;
    }

    public final void aXYSYCVY() {
        if (this.njNibPNp.isEmpty()) {
            return;
        }
        this.vo5p9AUA = new AAnYcst(getOrInstallSystemBarStateMonitor(), this.njNibPNp);
        int childCount = getChildCount();
        int iRjljd6i = this.vo5p9AUA.rjljd6i();
        for (int i10 = 0; i10 < iRjljd6i; i10++) {
            eszJ2B0a(getContext(), i10 + childCount, this.vo5p9AUA.oZ7qYn(i10));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != gmzPK) {
            AAnYcst aAnYcst = this.vo5p9AUA;
            int childCount = getChildCount() - (aAnYcst != null ? aAnYcst.rjljd6i() : 0);
            if (i10 > childCount || i10 < 0) {
                i10 = childCount;
            }
        }
        super.addView(view, i10, layoutParams);
    }

    public final void eLbhX59K() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        int i10 = RFQ3AA8.tag_system_bar_state_monitor;
        Object tag = viewGroup.getTag(i10);
        if (tag instanceof szvhyr.N1vNRFSd) {
            szvhyr.N1vNRFSd n1vNRFSd = (szvhyr.N1vNRFSd) tag;
            if (n1vNRFSd.qLLw0g()) {
                return;
            }
            n1vNRFSd.oZ7qYn();
            viewGroup.setTag(i10, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    public final void eszJ2B0a(Context context, int i10, androidx.core.view.insets.MY3jR mY3jR) {
        int iRJCQt16;
        int i11;
        int iUTIfLNK0;
        androidx.core.view.insets.MY3jR.C0581MY3jR c0581MY3jRELbhX59K = mY3jR.eLbhX59K();
        int iIvfTYNl = mY3jR.ivfTYNl();
        int i12 = -1;
        if (iIvfTYNl != 1) {
            if (iIvfTYNl == 2) {
                iUTIfLNK0 = c0581MY3jRELbhX59K.uTIfLNK0();
                i11 = 48;
            } else if (iIvfTYNl == 4) {
                iRJCQt16 = c0581MY3jRELbhX59K.rJCQt16();
                i11 = 5;
            } else {
                if (iIvfTYNl != 8) {
                    throw new IllegalArgumentException("Unexpected side: " + mY3jR.ivfTYNl());
                }
                iUTIfLNK0 = c0581MY3jRELbhX59K.uTIfLNK0();
                i11 = 80;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, iUTIfLNK0, i11);
            N1vNRFSd n1vNRFSdUYRSwDm = c0581MY3jRELbhX59K.uYRSwDm();
            layoutParams.leftMargin = n1vNRFSdUYRSwDm.eszJ2B0a;
            layoutParams.topMargin = n1vNRFSdUYRSwDm.aXYSYCVY;
            layoutParams.rightMargin = n1vNRFSdUYRSwDm.eLbhX59K;
            layoutParams.bottomMargin = n1vNRFSdUYRSwDm.zDWsfFRp;
            View view = new View(context);
            view.setTag(gmzPK);
            view.setTranslationX(c0581MY3jRELbhX59K.yxejkub());
            view.setTranslationY(c0581MY3jRELbhX59K.mTWLV());
            view.setAlpha(c0581MY3jRELbhX59K.qLLw0g());
            view.setVisibility(c0581MY3jRELbhX59K.jAM6dcNA() ? 0 : 4);
            view.setBackground(c0581MY3jRELbhX59K.q1ORKN());
            c0581MY3jRELbhX59K.oyaOvpOs(new MY3jR(layoutParams, view));
            addView(view, i10, layoutParams);
        }
        iRJCQt16 = c0581MY3jRELbhX59K.rJCQt16();
        i11 = 3;
        i12 = iRJCQt16;
        iUTIfLNK0 = -1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i12, iUTIfLNK0, i11);
        N1vNRFSd n1vNRFSdUYRSwDm2 = c0581MY3jRELbhX59K.uYRSwDm();
        layoutParams2.leftMargin = n1vNRFSdUYRSwDm2.eszJ2B0a;
        layoutParams2.topMargin = n1vNRFSdUYRSwDm2.aXYSYCVY;
        layoutParams2.rightMargin = n1vNRFSdUYRSwDm2.eLbhX59K;
        layoutParams2.bottomMargin = n1vNRFSdUYRSwDm2.zDWsfFRp;
        View view2 = new View(context);
        view2.setTag(gmzPK);
        view2.setTranslationX(c0581MY3jRELbhX59K.yxejkub());
        view2.setTranslationY(c0581MY3jRELbhX59K.mTWLV());
        view2.setAlpha(c0581MY3jRELbhX59K.qLLw0g());
        view2.setVisibility(c0581MY3jRELbhX59K.jAM6dcNA() ? 0 : 4);
        view2.setBackground(c0581MY3jRELbhX59K.q1ORKN());
        c0581MY3jRELbhX59K.oyaOvpOs(new MY3jR(layoutParams2, view2));
        addView(view2, i10, layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.vo5p9AUA != null) {
            zDWsfFRp();
        }
        aXYSYCVY();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zDWsfFRp();
        eLbhX59K();
    }

    public void setProtections(List<androidx.core.view.insets.MY3jR> list) {
        this.njNibPNp.clear();
        this.njNibPNp.addAll(list);
        if (isAttachedToWindow()) {
            zDWsfFRp();
            aXYSYCVY();
            requestApplyInsets();
        }
    }

    public final void zDWsfFRp() {
        if (this.vo5p9AUA != null) {
            removeViews(getChildCount() - this.vo5p9AUA.rjljd6i(), this.vo5p9AUA.rjljd6i());
            int iRjljd6i = this.vo5p9AUA.rjljd6i();
            for (int i10 = 0; i10 < iRjljd6i; i10++) {
                this.vo5p9AUA.oZ7qYn(i10).eLbhX59K().oyaOvpOs(null);
            }
            this.vo5p9AUA.dUI84();
            this.vo5p9AUA = null;
        }
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.njNibPNp = new ArrayList();
    }

    public ProtectionLayout(Context context, List list) {
        super(context);
        this.njNibPNp = new ArrayList();
        setProtections(list);
    }
}
