package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\r*\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001d¨\u0006+"}, d2 = {"Landroidx/compose/material/ripple/RippleContainer;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "changed", "", "l", "t", "r", "b", "", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "requestLayout", "()V", "Landroidx/compose/material/ripple/JQAVH;", "Landroidx/compose/material/ripple/RippleHostView;", "aXYSYCVY", "(Landroidx/compose/material/ripple/JQAVH;)Landroidx/compose/material/ripple/RippleHostView;", "eszJ2B0a", "(Landroidx/compose/material/ripple/JQAVH;)V", "njNibPNp", "I", "MaxRippleHosts", "", "vo5p9AUA", "Ljava/util/List;", "rippleHosts", "gmzPK", "unusedRippleHosts", "Landroidx/compose/material/ripple/Lx1jI;", "zYD7SXW6", "Landroidx/compose/material/ripple/Lx1jI;", "rippleHostMap", "xINpNt2d", "nextHostIndex", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RippleContainer extends ViewGroup {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final List unusedRippleHosts;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int MaxRippleHosts;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final List rippleHosts;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int nextHostIndex;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lx1jI rippleHostMap;

    public RippleContainer(Context context) {
        super(context);
        this.MaxRippleHosts = 5;
        ArrayList arrayList = new ArrayList();
        this.rippleHosts = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.unusedRippleHosts = arrayList2;
        this.rippleHostMap = new Lx1jI();
        setClipChildren(false);
        RippleHostView rippleHostView = new RippleHostView(context);
        addView(rippleHostView);
        arrayList.add(rippleHostView);
        arrayList2.add(rippleHostView);
        this.nextHostIndex = 1;
        setTag(androidx.compose.ui.SFMiYa.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final RippleHostView aXYSYCVY(JQAVH jqavh) {
        RippleHostView rippleHostViewAXYSYCVY = this.rippleHostMap.aXYSYCVY(jqavh);
        if (rippleHostViewAXYSYCVY != null) {
            return rippleHostViewAXYSYCVY;
        }
        RippleHostView rippleHostView = (RippleHostView) CollectionsKt.removeFirstOrNull(this.unusedRippleHosts);
        if (rippleHostView == null) {
            if (this.nextHostIndex > CollectionsKt.getLastIndex(this.rippleHosts)) {
                rippleHostView = new RippleHostView(getContext());
                addView(rippleHostView);
                this.rippleHosts.add(rippleHostView);
            } else {
                rippleHostView = (RippleHostView) this.rippleHosts.get(this.nextHostIndex);
                JQAVH jqavhEszJ2B0a = this.rippleHostMap.eszJ2B0a(rippleHostView);
                if (jqavhEszJ2B0a != null) {
                    jqavhEszJ2B0a.iH2Sq1o7();
                    this.rippleHostMap.eLbhX59K(jqavhEszJ2B0a);
                    rippleHostView.zDWsfFRp();
                }
            }
            int i10 = this.nextHostIndex;
            if (i10 < this.MaxRippleHosts - 1) {
                this.nextHostIndex = i10 + 1;
            } else {
                this.nextHostIndex = 0;
            }
        }
        this.rippleHostMap.zDWsfFRp(jqavh, rippleHostView);
        return rippleHostView;
    }

    public final void eszJ2B0a(JQAVH jqavh) {
        jqavh.iH2Sq1o7();
        RippleHostView rippleHostViewAXYSYCVY = this.rippleHostMap.aXYSYCVY(jqavh);
        if (rippleHostViewAXYSYCVY != null) {
            rippleHostViewAXYSYCVY.zDWsfFRp();
            this.rippleHostMap.eLbhX59K(jqavh);
            this.unusedRippleHosts.add(rippleHostViewAXYSYCVY);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
