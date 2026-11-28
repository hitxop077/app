package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.Jg4Z0Io9;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH<S> extends Gyx10a {
    public View bBHqyf;
    public View ca3iT;
    public RecyclerView dNE3s;
    public Month fdmP9GD;
    public DateSelector gmzPK;
    public RecyclerView i2VlO;
    public com.google.android.material.datepicker.AAnYcst pz7TsV;
    public int vo5p9AUA;
    public Bv3FS vskcqLTQ;
    public DayViewDecorator xINpNt2d;
    public View xnFvJEz;
    public CalendarConstraints zYD7SXW6;
    public View zigsCJW;
    public static final Object cOkM2 = "MONTHS_VIEW_GROUP_TAG";
    public static final Object sRtu3PUY = "NAVIGATION_PREV_TAG";
    public static final Object ytgMq = "NAVIGATION_NEXT_TAG";
    public static final Object lw3QOa = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ int njNibPNp;

        public AAnYcst(int i10) {
            this.njNibPNp = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            JQAVH.this.i2VlO.smoothScrollToPosition(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Bv3FS {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends androidx.core.view.MY3jR {
        public GU39Hcg() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.cSo0B(JQAVH.this.xnFvJEz.getVisibility() == 0 ? JQAVH.this.getString(g13xi.Lx1jI.mtrl_picker_toggle_to_year_selection) : JQAVH.this.getString(g13xi.Lx1jI.mtrl_picker_toggle_to_day_selection));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends RecyclerView.AXWzg4r {
        public final /* synthetic */ MaterialButton aXYSYCVY;
        public final /* synthetic */ U080F eszJ2B0a;

        public HicDZW(U080F u080f, MaterialButton materialButton) {
            this.eszJ2B0a = u080f;
            this.aXYSYCVY = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.aXYSYCVY.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            int iFindFirstVisibleItemPosition = i10 < 0 ? JQAVH.this.nZA6mbkU().findFirstVisibleItemPosition() : JQAVH.this.nZA6mbkU().findLastVisibleItemPosition();
            JQAVH.this.fdmP9GD = this.eszJ2B0a.zPJpxWz(iFindFirstVisibleItemPosition);
            this.aXYSYCVY.setText(this.eszJ2B0a.qLLw0g(iFindFirstVisibleItemPosition));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.JQAVH$JQAVH, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class ViewOnClickListenerC0855JQAVH implements View.OnClickListener {
        public ViewOnClickListenerC0855JQAVH() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JQAVH.this.y2LsG();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends NUIvmoc {
        public final /* synthetic */ int njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.njNibPNp = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.IMpOqqn iMpOqqn, int[] iArr) {
            if (this.njNibPNp == 0) {
                iArr[0] = JQAVH.this.i2VlO.getWidth();
                iArr[1] = JQAVH.this.i2VlO.getWidth();
            } else {
                iArr[0] = JQAVH.this.i2VlO.getHeight();
                iArr[1] = JQAVH.this.i2VlO.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements View.OnClickListener {
        public final /* synthetic */ U080F njNibPNp;

        public Lx1jI(U080F u080f) {
            this.njNibPNp = u080f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindFirstVisibleItemPosition = JQAVH.this.nZA6mbkU().findFirstVisibleItemPosition() + 1;
            if (iFindFirstVisibleItemPosition < JQAVH.this.i2VlO.getAdapter().getItemCount()) {
                JQAVH.this.eYV4OT(this.njNibPNp.zPJpxWz(iFindFirstVisibleItemPosition));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ U080F njNibPNp;

        public MY3jR(U080F u080f) {
            this.njNibPNp = u080f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindLastVisibleItemPosition = JQAVH.this.nZA6mbkU().findLastVisibleItemPosition() - 1;
            if (iFindLastVisibleItemPosition >= 0) {
                JQAVH.this.eYV4OT(this.njNibPNp.zPJpxWz(iFindLastVisibleItemPosition));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements VVpVRy {
        public N1vNRFSd() {
        }

        @Override // com.google.android.material.datepicker.JQAVH.VVpVRy
        public void eszJ2B0a(long j10) {
            if (JQAVH.this.zYD7SXW6.dUI84().qCP0O(j10)) {
                JQAVH.this.gmzPK.r1Qlf(j10);
                Iterator it2 = JQAVH.this.njNibPNp.iterator();
                while (it2.hasNext()) {
                    ((VI3TfJlk) it2.next()).aXYSYCVY(JQAVH.this.gmzPK.xtDvlagA());
                }
                JQAVH.this.i2VlO.getAdapter().notifyDataSetChanged();
                if (JQAVH.this.dNE3s != null) {
                    JQAVH.this.dNE3s.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends androidx.core.view.MY3jR {
        public RFQ3AA8() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.aB0u11(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VVpVRy {
        void eszJ2B0a(long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends RecyclerView.U080F {
        public final Calendar njNibPNp = AXWzg4r.uTIfLNK0();
        public final Calendar vo5p9AUA = AXWzg4r.uTIfLNK0();

        public W7Cnq5() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
            if ((recyclerView.getAdapter() instanceof JmXmcSi) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                JmXmcSi jmXmcSi = (JmXmcSi) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (wodoxfe.N1vNRFSd n1vNRFSd : JQAVH.this.gmzPK.hOufK()) {
                    Object obj = n1vNRFSd.eszJ2B0a;
                    if (obj != null && n1vNRFSd.aXYSYCVY != null) {
                        this.njNibPNp.setTimeInMillis(((Long) obj).longValue());
                        this.vo5p9AUA.setTimeInMillis(((Long) n1vNRFSd.aXYSYCVY).longValue());
                        int iQLLw0g = jmXmcSi.qLLw0g(this.njNibPNp.get(1));
                        int iQLLw0g2 = jmXmcSi.qLLw0g(this.vo5p9AUA.get(1));
                        View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iQLLw0g);
                        View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iQLLw0g2);
                        int spanCount = iQLLw0g / gridLayoutManager.getSpanCount();
                        int spanCount2 = iQLLw0g2 / gridLayoutManager.getSpanCount();
                        int i10 = spanCount;
                        while (i10 <= spanCount2) {
                            View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.getSpanCount() * i10);
                            if (viewFindViewByPosition3 != null) {
                                canvas.drawRect((i10 != spanCount || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), viewFindViewByPosition3.getTop() + JQAVH.this.pz7TsV.zDWsfFRp.eLbhX59K(), (i10 != spanCount2 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), viewFindViewByPosition3.getBottom() - JQAVH.this.pz7TsV.zDWsfFRp.aXYSYCVY(), JQAVH.this.pz7TsV.oZ7qYn);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends androidx.core.view.MY3jR {
        public XbU7b() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.ixFdeR(false);
        }
    }

    public static JQAVH awwDYus(DateSelector dateSelector, int i10, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        JQAVH jqavh = new JQAVH();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.qLLw0g());
        jqavh.setArguments(bundle);
        return jqavh;
    }

    public static int eKMa02P(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_calendar_days_of_week_height);
        int i10 = SFMiYa.vskcqLTQ;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_calendar_day_height) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_bottom_padding);
    }

    public static int kizXFy(Context context) {
        return context.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_calendar_day_height);
    }

    public final void cHqesYC() {
        B7egvu.iQPti(this.i2VlO, new XbU7b());
    }

    public void eYV4OT(Month month) {
        U080F u080f = (U080F) this.i2VlO.getAdapter();
        int iQ1ORKN = u080f.q1ORKN(month);
        int iQ1ORKN2 = iQ1ORKN - u080f.q1ORKN(this.fdmP9GD);
        boolean z10 = Math.abs(iQ1ORKN2) > 3;
        boolean z11 = iQ1ORKN2 > 0;
        this.fdmP9GD = month;
        if (z10 && z11) {
            this.i2VlO.scrollToPosition(iQ1ORKN - 3);
            sxFvHXY(iQ1ORKN);
        } else if (!z10) {
            sxFvHXY(iQ1ORKN);
        } else {
            this.i2VlO.scrollToPosition(iQ1ORKN + 3);
            sxFvHXY(iQ1ORKN);
        }
    }

    @Override // com.google.android.material.datepicker.Gyx10a
    public boolean ekiPo(VI3TfJlk vI3TfJlk) {
        return super.ekiPo(vI3TfJlk);
    }

    public LinearLayoutManager nZA6mbkU() {
        return (LinearLayoutManager) this.i2VlO.getLayoutManager();
    }

    public DateSelector ncaY0ovd() {
        return this.gmzPK;
    }

    public final void oBgel(View view, U080F u080f) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(g13xi.W7Cnq5.month_navigation_fragment_toggle);
        materialButton.setTag(lw3QOa);
        B7egvu.iQPti(materialButton, new GU39Hcg());
        View viewFindViewById = view.findViewById(g13xi.W7Cnq5.month_navigation_previous);
        this.zigsCJW = viewFindViewById;
        viewFindViewById.setTag(sRtu3PUY);
        View viewFindViewById2 = view.findViewById(g13xi.W7Cnq5.month_navigation_next);
        this.ca3iT = viewFindViewById2;
        viewFindViewById2.setTag(ytgMq);
        this.bBHqyf = view.findViewById(g13xi.W7Cnq5.mtrl_calendar_year_selector_frame);
        this.xnFvJEz = view.findViewById(g13xi.W7Cnq5.mtrl_calendar_day_selector_frame);
        xdu68(Bv3FS.DAY);
        materialButton.setText(this.fdmP9GD.q1ORKN());
        this.i2VlO.addOnScrollListener(new HicDZW(u080f, materialButton));
        materialButton.setOnClickListener(new ViewOnClickListenerC0855JQAVH());
        this.ca3iT.setOnClickListener(new Lx1jI(u080f));
        this.zigsCJW.setOnClickListener(new MY3jR(u080f));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.vo5p9AUA = bundle.getInt("THEME_RES_ID_KEY");
        this.gmzPK = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.zYD7SXW6 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.xINpNt2d = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.fdmP9GD = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.vo5p9AUA);
        this.pz7TsV = new com.google.android.material.datepicker.AAnYcst(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthQ1ORKN = this.zYD7SXW6.q1ORKN();
        if (com.google.android.material.datepicker.Bv3FS.nZA6mbkU(contextThemeWrapper)) {
            i10 = g13xi.HicDZW.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = g13xi.HicDZW.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(eKMa02P(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_calendar_days_of_week);
        B7egvu.iQPti(gridView, new RFQ3AA8());
        int iRjljd6i = this.zYD7SXW6.rjljd6i();
        gridView.setAdapter((ListAdapter) (iRjljd6i > 0 ? new com.google.android.material.datepicker.HicDZW(iRjljd6i) : new com.google.android.material.datepicker.HicDZW()));
        gridView.setNumColumns(monthQ1ORKN.zYD7SXW6);
        gridView.setEnabled(false);
        this.i2VlO = (RecyclerView) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_calendar_months);
        this.i2VlO.setLayoutManager(new LNd998w(getContext(), i11, false, i11));
        this.i2VlO.setTag(cOkM2);
        U080F u080f = new U080F(contextThemeWrapper, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, new N1vNRFSd());
        this.i2VlO.setAdapter(u080f);
        int integer = contextThemeWrapper.getResources().getInteger(g13xi.GU39Hcg.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_calendar_year_selector_frame);
        this.dNE3s = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.dNE3s.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.dNE3s.setAdapter(new JmXmcSi(this));
            this.dNE3s.addItemDecoration(zECWbFJ());
        }
        if (viewInflate.findViewById(g13xi.W7Cnq5.month_navigation_fragment_toggle) != null) {
            oBgel(viewInflate, u080f);
        }
        if (!com.google.android.material.datepicker.Bv3FS.nZA6mbkU(contextThemeWrapper)) {
            new Jg4Z0Io9().attachToRecyclerView(this.i2VlO);
        }
        this.i2VlO.scrollToPosition(u080f.q1ORKN(this.fdmP9GD));
        cHqesYC();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.vo5p9AUA);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.gmzPK);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.zYD7SXW6);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.xINpNt2d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.fdmP9GD);
    }

    public final void sxFvHXY(int i10) {
        this.i2VlO.post(new AAnYcst(i10));
    }

    public CalendarConstraints tGEOvI2() {
        return this.zYD7SXW6;
    }

    public void xdu68(Bv3FS bv3FS) {
        this.vskcqLTQ = bv3FS;
        if (bv3FS == Bv3FS.YEAR) {
            this.dNE3s.getLayoutManager().scrollToPosition(((JmXmcSi) this.dNE3s.getAdapter()).qLLw0g(this.fdmP9GD.gmzPK));
            this.bBHqyf.setVisibility(0);
            this.xnFvJEz.setVisibility(8);
            this.zigsCJW.setVisibility(8);
            this.ca3iT.setVisibility(8);
            return;
        }
        if (bv3FS == Bv3FS.DAY) {
            this.bBHqyf.setVisibility(8);
            this.xnFvJEz.setVisibility(0);
            this.zigsCJW.setVisibility(0);
            this.ca3iT.setVisibility(0);
            eYV4OT(this.fdmP9GD);
        }
    }

    public void y2LsG() {
        Bv3FS bv3FS = this.vskcqLTQ;
        Bv3FS bv3FS2 = Bv3FS.YEAR;
        if (bv3FS == bv3FS2) {
            xdu68(Bv3FS.DAY);
        } else if (bv3FS == Bv3FS.DAY) {
            xdu68(bv3FS2);
        }
    }

    public Month yhZm6() {
        return this.fdmP9GD;
    }

    public final RecyclerView.U080F zECWbFJ() {
        return new W7Cnq5();
    }

    public com.google.android.material.datepicker.AAnYcst zQo6G() {
        return this.pz7TsV;
    }
}
