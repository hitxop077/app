package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ActivityChooserView extends ViewGroup {
    public ListPopupWindow bBHqyf;
    public boolean cOkM2;
    public final ViewTreeObserver.OnGlobalLayoutListener ca3iT;
    public final int dNE3s;
    public final ImageView fdmP9GD;
    public final View gmzPK;
    public androidx.core.view.AAnYcst i2VlO;
    public int lw3QOa;
    public final XbU7b njNibPNp;
    public final ImageView pz7TsV;
    public int sRtu3PUY;
    public final W7Cnq5 vo5p9AUA;
    public final FrameLayout vskcqLTQ;
    public final FrameLayout xINpNt2d;
    public PopupWindow.OnDismissListener xnFvJEz;
    public boolean ytgMq;
    public final Drawable zYD7SXW6;
    public final DataSetObserver zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
        public AAnYcst() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.aXYSYCVY()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                androidx.core.view.AAnYcst aAnYcst = ActivityChooserView.this.i2VlO;
                if (aAnYcst != null) {
                    aAnYcst.uTIfLNK0(true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class InnerLayout extends LinearLayout {
        public static final int[] njNibPNp = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(context, attributeSet, njNibPNp);
            setBackgroundDrawable(uvR31TdN84TFkA9.dUI84(0));
            uvR31TdN84TFkA9.c1pvtY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AliKj1I {
        public LNd998w(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public w21gkqr.XbU7b aXYSYCVY() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public boolean eLbhX59K() {
            ActivityChooserView.this.eLbhX59K();
            return true;
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public boolean zDWsfFRp() {
            ActivityChooserView.this.eszJ2B0a();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends DataSetObserver {
        public MY3jR() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.njNibPNp.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.njNibPNp.notifyDataSetInvalidated();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends DataSetObserver {
        public N1vNRFSd() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends View.AccessibilityDelegate {
        public RFQ3AA8() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            n61oxo9k.LksRT6.iqeJCB(accessibilityNodeInfo).asrpyB(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public W7Cnq5() {
        }

        public final void eszJ2B0a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.xnFvJEz;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.vskcqLTQ) {
                activityChooserView.eszJ2B0a();
                ActivityChooserView.this.njNibPNp.eLbhX59K();
                ActivityChooserView.this.njNibPNp.aXYSYCVY();
                throw null;
            }
            if (view != activityChooserView.xINpNt2d) {
                throw new IllegalArgumentException();
            }
            activityChooserView.cOkM2 = false;
            activityChooserView.zDWsfFRp(activityChooserView.sRtu3PUY);
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            eszJ2B0a();
            androidx.core.view.AAnYcst aAnYcst = ActivityChooserView.this.i2VlO;
            if (aAnYcst != null) {
                aAnYcst.uTIfLNK0(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            int itemViewType = ((XbU7b) adapterView.getAdapter()).getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.zDWsfFRp(IntCompanionObject.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.eszJ2B0a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.cOkM2) {
                activityChooserView.njNibPNp.ivfTYNl();
                ActivityChooserView.this.njNibPNp.aXYSYCVY();
                throw null;
            }
            if (i10 <= 0) {
                return;
            }
            activityChooserView.njNibPNp.aXYSYCVY();
            throw null;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.vskcqLTQ) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.njNibPNp.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.cOkM2 = true;
                activityChooserView2.zDWsfFRp(activityChooserView2.sRtu3PUY);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends BaseAdapter {
        public boolean gmzPK;
        public int njNibPNp = 4;
        public boolean vo5p9AUA;
        public boolean zYD7SXW6;

        public XbU7b() {
        }

        public androidx.appcompat.widget.RFQ3AA8 aXYSYCVY() {
            return null;
        }

        public ResolveInfo eLbhX59K() {
            throw null;
        }

        public int eszJ2B0a() {
            throw null;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (this.vo5p9AUA) {
                throw null;
            }
            throw null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return (this.zYD7SXW6 && i10 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(phbrmr.W7Cnq5.abc_activity_chooser_view_list_item, viewGroup, false);
                viewInflate.setId(1);
                ((TextView) viewInflate.findViewById(phbrmr.XbU7b.title)).setText(ActivityChooserView.this.getContext().getString(phbrmr.GU39Hcg.abc_activity_chooser_view_see_all));
                return viewInflate;
            }
            if (view == null || view.getId() != phbrmr.XbU7b.list_item) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(phbrmr.W7Cnq5.abc_activity_chooser_view_list_item, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(phbrmr.XbU7b.icon);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i10);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(phbrmr.XbU7b.title)).setText(resolveInfo.loadLabel(packageManager));
            if (this.vo5p9AUA && i10 == 0 && this.gmzPK) {
                view.setActivated(true);
                return view;
            }
            view.setActivated(false);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public boolean ivfTYNl() {
            return this.vo5p9AUA;
        }

        public void osx7Pl0E(androidx.appcompat.widget.RFQ3AA8 rfq3aa8) {
            ActivityChooserView.this.njNibPNp.aXYSYCVY();
            notifyDataSetChanged();
        }

        public int zDWsfFRp() {
            throw null;
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public boolean aXYSYCVY() {
        return getListPopupWindow().aXYSYCVY();
    }

    public boolean eLbhX59K() {
        if (aXYSYCVY() || !this.ytgMq) {
            return false;
        }
        this.cOkM2 = false;
        zDWsfFRp(this.sRtu3PUY);
        return true;
    }

    public boolean eszJ2B0a() {
        if (!aXYSYCVY()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.ca3iT);
        return true;
    }

    public androidx.appcompat.widget.RFQ3AA8 getDataModel() {
        this.njNibPNp.aXYSYCVY();
        return null;
    }

    public ListPopupWindow getListPopupWindow() {
        if (this.bBHqyf == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.bBHqyf = listPopupWindow;
            listPopupWindow.yxejkub(this.njNibPNp);
            this.bBHqyf.wtGiK9b(this);
            this.bBHqyf.ceTXybVl(true);
            this.bBHqyf.f4bPf(this.vo5p9AUA);
            this.bBHqyf.d3penA(this.vo5p9AUA);
        }
        return this.bBHqyf;
    }

    public void ivfTYNl() {
        if (this.njNibPNp.getCount() > 0) {
            this.xINpNt2d.setEnabled(true);
        } else {
            this.xINpNt2d.setEnabled(false);
        }
        int iEszJ2B0a = this.njNibPNp.eszJ2B0a();
        int iZDWsfFRp = this.njNibPNp.zDWsfFRp();
        if (iEszJ2B0a == 1 || (iEszJ2B0a > 1 && iZDWsfFRp > 0)) {
            this.vskcqLTQ.setVisibility(0);
            ResolveInfo resolveInfoELbhX59K = this.njNibPNp.eLbhX59K();
            PackageManager packageManager = getContext().getPackageManager();
            this.pz7TsV.setImageDrawable(resolveInfoELbhX59K.loadIcon(packageManager));
            if (this.lw3QOa != 0) {
                this.vskcqLTQ.setContentDescription(getContext().getString(this.lw3QOa, resolveInfoELbhX59K.loadLabel(packageManager)));
            }
        } else {
            this.vskcqLTQ.setVisibility(8);
        }
        if (this.vskcqLTQ.getVisibility() == 0) {
            this.gmzPK.setBackgroundDrawable(this.zYD7SXW6);
        } else {
            this.gmzPK.setBackgroundDrawable(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.njNibPNp.aXYSYCVY();
        this.ytgMq = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.njNibPNp.aXYSYCVY();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.ca3iT);
        }
        if (aXYSYCVY()) {
            eszJ2B0a();
        }
        this.ytgMq = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.gmzPK.layout(0, 0, i12 - i10, i13 - i11);
        if (aXYSYCVY()) {
            return;
        }
        eszJ2B0a();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        View view = this.gmzPK;
        if (this.vskcqLTQ.getVisibility() != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), 1073741824);
        }
        measureChild(view, i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(androidx.appcompat.widget.RFQ3AA8 rfq3aa8) {
        this.njNibPNp.osx7Pl0E(rfq3aa8);
        if (aXYSYCVY()) {
            eszJ2B0a();
            eLbhX59K();
        }
    }

    public void setDefaultActionButtonContentDescription(int i10) {
        this.lw3QOa = i10;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i10) {
        this.fdmP9GD.setContentDescription(getContext().getString(i10));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.fdmP9GD.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i10) {
        this.sRtu3PUY = i10;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.xnFvJEz = onDismissListener;
    }

    public void setProvider(androidx.core.view.AAnYcst aAnYcst) {
        this.i2VlO = aAnYcst;
    }

    public void zDWsfFRp(int i10) {
        this.njNibPNp.aXYSYCVY();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zigsCJW = new MY3jR();
        this.ca3iT = new AAnYcst();
        this.sRtu3PUY = 4;
        int[] iArr = phbrmr.JQAVH.ActivityChooserView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        B7egvu.ajI4U(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        this.sRtu3PUY = typedArrayObtainStyledAttributes.getInt(phbrmr.JQAVH.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(phbrmr.JQAVH.ActivityChooserView_expandActivityOverflowButtonDrawable);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(phbrmr.W7Cnq5.abc_activity_chooser_view, (ViewGroup) this, true);
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        this.vo5p9AUA = w7Cnq5;
        View viewFindViewById = findViewById(phbrmr.XbU7b.activity_chooser_view_content);
        this.gmzPK = viewFindViewById;
        this.zYD7SXW6 = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(phbrmr.XbU7b.default_activity_button);
        this.vskcqLTQ = frameLayout;
        frameLayout.setOnClickListener(w7Cnq5);
        frameLayout.setOnLongClickListener(w7Cnq5);
        int i11 = phbrmr.XbU7b.image;
        this.pz7TsV = (ImageView) frameLayout.findViewById(i11);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(phbrmr.XbU7b.expand_activities_button);
        frameLayout2.setOnClickListener(w7Cnq5);
        frameLayout2.setAccessibilityDelegate(new RFQ3AA8());
        frameLayout2.setOnTouchListener(new LNd998w(frameLayout2));
        this.xINpNt2d = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i11);
        this.fdmP9GD = imageView;
        imageView.setImageDrawable(drawable);
        XbU7b xbU7b = new XbU7b();
        this.njNibPNp = xbU7b;
        xbU7b.registerDataSetObserver(new N1vNRFSd());
        Resources resources = context.getResources();
        this.dNE3s = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(phbrmr.LNd998w.abc_config_prefDialogWidth));
    }
}
