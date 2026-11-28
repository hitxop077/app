package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatSpinner extends Spinner {
    public static final int[] dNE3s = {R.attr.spinnerMode};
    public W7Cnq5 fdmP9GD;
    public AliKj1I gmzPK;
    public final androidx.appcompat.widget.LNd998w njNibPNp;
    public final Rect pz7TsV;
    public final Context vo5p9AUA;
    public int vskcqLTQ;
    public final boolean xINpNt2d;
    public SpinnerAdapter zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
        public AAnYcst() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().aXYSYCVY()) {
                AppCompatSpinner.this.aXYSYCVY();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AliKj1I {
        public final /* synthetic */ XbU7b i2VlO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View view, XbU7b xbU7b) {
            super(view);
            this.i2VlO = xbU7b;
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public w21gkqr.XbU7b aXYSYCVY() {
            return this.i2VlO;
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public boolean eLbhX59K() {
            if (AppCompatSpinner.this.getInternalPopup().aXYSYCVY()) {
                return true;
            }
            AppCompatSpinner.this.aXYSYCVY();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements ListAdapter, SpinnerAdapter {
        public SpinnerAdapter njNibPNp;
        public ListAdapter vo5p9AUA;

        public N1vNRFSd(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.njNibPNp = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.vo5p9AUA = (ListAdapter) spinnerAdapter;
            }
            if (theme == null || !(spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                return;
            }
            RFQ3AA8.eszJ2B0a((ThemedSpinnerAdapter) spinnerAdapter, theme);
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.vo5p9AUA;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.vo5p9AUA;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.njNibPNp;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static void eszJ2B0a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (wodoxfe.LNd998w.eszJ2B0a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean njNibPNp;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.njNibPNp ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        boolean aXYSYCVY();

        void dUI84(int i10, int i11);

        void dismiss();

        void eszJ2B0a(Drawable drawable);

        void ivfTYNl(int i10);

        int oZ7qYn();

        void osx7Pl0E(int i10);

        void q1ORKN(int i10);

        int qLLw0g();

        CharSequence uTIfLNK0();

        void uYRSwDm(CharSequence charSequence);

        void yxejkub(ListAdapter listAdapter);

        Drawable zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends ListPopupWindow implements W7Cnq5 {
        public ListAdapter iAc5tE;
        public final Rect jjhZYMmG;
        public CharSequence mmRtg;
        public int xDFeab8G;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
            public AAnYcst() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                XbU7b xbU7b = XbU7b.this;
                if (!xbU7b.yiLiUsMh(AppCompatSpinner.this)) {
                    XbU7b.this.dismiss();
                } else {
                    XbU7b.this.rrOpSI();
                    XbU7b.super.show();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements AdapterView.OnItemClickListener {
            public final /* synthetic */ AppCompatSpinner njNibPNp;

            public MY3jR(AppCompatSpinner appCompatSpinner) {
                this.njNibPNp = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                AppCompatSpinner.this.setSelection(i10);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    XbU7b xbU7b = XbU7b.this;
                    AppCompatSpinner.this.performItemClick(view, i10, xbU7b.iAc5tE.getItemId(i10));
                }
                XbU7b.this.dismiss();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements PopupWindow.OnDismissListener {
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener njNibPNp;

            public RFQ3AA8(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.njNibPNp = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.njNibPNp);
                }
            }
        }

        public XbU7b(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.jjhZYMmG = new Rect();
            wtGiK9b(AppCompatSpinner.this);
            ceTXybVl(true);
            aNB31q(0);
            f4bPf(new MY3jR(AppCompatSpinner.this));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void dUI84(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zAXYSYCVY = aXYSYCVY();
            rrOpSI();
            egsKh(2);
            super.show();
            ListView listViewZPJpxWz = zPJpxWz();
            listViewZPJpxWz.setChoiceMode(1);
            listViewZPJpxWz.setTextDirection(i10);
            listViewZPJpxWz.setTextAlignment(i11);
            fIz14cTt(AppCompatSpinner.this.getSelectedItemPosition());
            if (zAXYSYCVY || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            AAnYcst aAnYcst = new AAnYcst();
            viewTreeObserver.addOnGlobalLayoutListener(aAnYcst);
            d3penA(new RFQ3AA8(aAnYcst));
        }

        public int hOK23P5() {
            return this.xDFeab8G;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void osx7Pl0E(int i10) {
            this.xDFeab8G = i10;
        }

        public void rrOpSI() {
            int i10;
            Drawable drawableZDWsfFRp = zDWsfFRp();
            if (drawableZDWsfFRp != null) {
                drawableZDWsfFRp.getPadding(AppCompatSpinner.this.pz7TsV);
                i10 = AL02fFI.aXYSYCVY(AppCompatSpinner.this) ? AppCompatSpinner.this.pz7TsV.right : -AppCompatSpinner.this.pz7TsV.left;
            } else {
                Rect rect = AppCompatSpinner.this.pz7TsV;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i11 = appCompatSpinner.vskcqLTQ;
            if (i11 == -2) {
                int iEszJ2B0a = appCompatSpinner.eszJ2B0a((SpinnerAdapter) this.iAc5tE, zDWsfFRp());
                int i12 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.pz7TsV;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iEszJ2B0a > i13) {
                    iEszJ2B0a = i13;
                }
                gA0EO(Math.max(iEszJ2B0a, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                gA0EO((width - paddingLeft) - paddingRight);
            } else {
                gA0EO(i11);
            }
            q1ORKN(AL02fFI.aXYSYCVY(AppCompatSpinner.this) ? i10 + (((width - paddingRight) - eImdmIyv()) - hOK23P5()) : i10 + paddingLeft + hOK23P5());
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public CharSequence uTIfLNK0() {
            return this.mmRtg;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void uYRSwDm(CharSequence charSequence) {
            this.mmRtg = charSequence;
        }

        public boolean yiLiUsMh(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.jjhZYMmG);
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void yxejkub(ListAdapter listAdapter) {
            super.yxejkub(listAdapter);
            this.iAc5tE = listAdapter;
        }
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public void aXYSYCVY() {
        this.fdmP9GD.dUI84(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
    }

    public int eszJ2B0a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.pz7TsV);
        Rect rect = this.pz7TsV;
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        return w7Cnq5 != null ? w7Cnq5.qLLw0g() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        return w7Cnq5 != null ? w7Cnq5.oZ7qYn() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.fdmP9GD != null ? this.vskcqLTQ : super.getDropDownWidth();
    }

    public final W7Cnq5 getInternalPopup() {
        return this.fdmP9GD;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        return w7Cnq5 != null ? w7Cnq5.zDWsfFRp() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.vo5p9AUA;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        return w7Cnq5 != null ? w7Cnq5.uTIfLNK0() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            return lNd998w.zDWsfFRp();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 == null || !w7Cnq5.aXYSYCVY()) {
            return;
        }
        this.fdmP9GD.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.fdmP9GD == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), eszJ2B0a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.njNibPNp || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new AAnYcst());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        savedState.njNibPNp = w7Cnq5 != null && w7Cnq5.aXYSYCVY();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AliKj1I aliKj1I = this.gmzPK;
        if (aliKj1I == null || !aliKj1I.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 == null) {
            return super.performClick();
        }
        if (w7Cnq5.aXYSYCVY()) {
            return true;
        }
        aXYSYCVY();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.dUI84(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            w7Cnq5.osx7Pl0E(i10);
            this.fdmP9GD.q1ORKN(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            w7Cnq5.ivfTYNl(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.fdmP9GD != null) {
            this.vskcqLTQ = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            w7Cnq5.eszJ2B0a(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(epklhjf.MY3jR.aXYSYCVY(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            w7Cnq5.uYRSwDm(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.rjljd6i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.zPJpxWz(mode);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.spinnerStyle);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.xINpNt2d) {
            this.zYD7SXW6 = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.fdmP9GD != null) {
            Context context = this.vo5p9AUA;
            if (context == null) {
                context = getContext();
            }
            this.fdmP9GD.yxejkub(new N1vNRFSd(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrRJCQt16;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.pz7TsV = new Rect();
        RNKsLmd.eszJ2B0a(this, getContext());
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, phbrmr.JQAVH.Spinner, i10, 0);
        this.njNibPNp = new androidx.appcompat.widget.LNd998w(this);
        if (theme != null) {
            this.vo5p9AUA = new nozcevf.LNd998w(context, theme);
        } else {
            int iUYRSwDm = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.Spinner_popupTheme, 0);
            if (iUYRSwDm != 0) {
                this.vo5p9AUA = new nozcevf.LNd998w(context, iUYRSwDm);
            } else {
                this.vo5p9AUA = context;
            }
        }
        TypedArray typedArray = null;
        if (i11 == -1) {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dNE3s, i10, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception unused) {
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i11 != 0) {
                        LNd998w lNd998w = new LNd998w();
                        this.fdmP9GD = lNd998w;
                        lNd998w.uYRSwDm(uvR31TdBsO5Vo.yxejkub(phbrmr.JQAVH.Spinner_android_prompt));
                    } else if (i11 == 1) {
                        XbU7b xbU7b = new XbU7b(this.vo5p9AUA, attributeSet, i10);
                        UvR31Td uvR31TdBsO5Vo2 = UvR31Td.bsO5Vo(this.vo5p9AUA, attributeSet, phbrmr.JQAVH.Spinner, i10, 0);
                        this.vskcqLTQ = uvR31TdBsO5Vo2.uTIfLNK0(phbrmr.JQAVH.Spinner_android_dropDownWidth, -2);
                        xbU7b.eszJ2B0a(uvR31TdBsO5Vo2.dUI84(phbrmr.JQAVH.Spinner_android_popupBackground));
                        xbU7b.uYRSwDm(uvR31TdBsO5Vo.yxejkub(phbrmr.JQAVH.Spinner_android_prompt));
                        uvR31TdBsO5Vo2.c1pvtY();
                        this.fdmP9GD = xbU7b;
                        this.gmzPK = new MY3jR(this, xbU7b);
                    }
                    charSequenceArrRJCQt16 = uvR31TdBsO5Vo.rJCQt16(phbrmr.JQAVH.Spinner_android_entries);
                    if (charSequenceArrRJCQt16 != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrRJCQt16);
                        arrayAdapter.setDropDownViewResource(phbrmr.W7Cnq5.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    uvR31TdBsO5Vo.c1pvtY();
                    this.xINpNt2d = true;
                    spinnerAdapter = this.zYD7SXW6;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.zYD7SXW6 = null;
                    }
                    this.njNibPNp.ivfTYNl(attributeSet, i10);
                } catch (Throwable th2) {
                    th = th2;
                    typedArray = typedArrayObtainStyledAttributes;
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                typedArrayObtainStyledAttributes = null;
            } catch (Throwable th3) {
                th = th3;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i11 != 0) {
            LNd998w lNd998w2 = new LNd998w();
            this.fdmP9GD = lNd998w2;
            lNd998w2.uYRSwDm(uvR31TdBsO5Vo.yxejkub(phbrmr.JQAVH.Spinner_android_prompt));
        } else if (i11 == 1) {
            XbU7b xbU7b2 = new XbU7b(this.vo5p9AUA, attributeSet, i10);
            UvR31Td uvR31TdBsO5Vo3 = UvR31Td.bsO5Vo(this.vo5p9AUA, attributeSet, phbrmr.JQAVH.Spinner, i10, 0);
            this.vskcqLTQ = uvR31TdBsO5Vo3.uTIfLNK0(phbrmr.JQAVH.Spinner_android_dropDownWidth, -2);
            xbU7b2.eszJ2B0a(uvR31TdBsO5Vo3.dUI84(phbrmr.JQAVH.Spinner_android_popupBackground));
            xbU7b2.uYRSwDm(uvR31TdBsO5Vo.yxejkub(phbrmr.JQAVH.Spinner_android_prompt));
            uvR31TdBsO5Vo3.c1pvtY();
            this.fdmP9GD = xbU7b2;
            this.gmzPK = new MY3jR(this, xbU7b2);
        }
        charSequenceArrRJCQt16 = uvR31TdBsO5Vo.rJCQt16(phbrmr.JQAVH.Spinner_android_entries);
        if (charSequenceArrRJCQt16 != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrRJCQt16);
            arrayAdapter2.setDropDownViewResource(phbrmr.W7Cnq5.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        uvR31TdBsO5Vo.c1pvtY();
        this.xINpNt2d = true;
        spinnerAdapter = this.zYD7SXW6;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.zYD7SXW6 = null;
        }
        this.njNibPNp.ivfTYNl(attributeSet, i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements W7Cnq5, DialogInterface.OnClickListener {
        public CharSequence gmzPK;
        public androidx.appcompat.app.AAnYcst njNibPNp;
        public ListAdapter vo5p9AUA;

        public LNd998w() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public boolean aXYSYCVY() {
            androidx.appcompat.app.AAnYcst aAnYcst = this.njNibPNp;
            if (aAnYcst != null) {
                return aAnYcst.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void dUI84(int i10, int i11) {
            if (this.vo5p9AUA == null) {
                return;
            }
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.gmzPK;
            if (charSequence != null) {
                mY3jR.setTitle(charSequence);
            }
            androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.q1ORKN(this.vo5p9AUA, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.njNibPNp = aAnYcstCreate;
            ListView listViewOsx7Pl0E = aAnYcstCreate.osx7Pl0E();
            listViewOsx7Pl0E.setTextDirection(i10);
            listViewOsx7Pl0E.setTextAlignment(i11);
            this.njNibPNp.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void dismiss() {
            androidx.appcompat.app.AAnYcst aAnYcst = this.njNibPNp;
            if (aAnYcst != null) {
                aAnYcst.dismiss();
                this.njNibPNp = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public int oZ7qYn() {
            return 0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AppCompatSpinner.this.setSelection(i10);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i10, this.vo5p9AUA.getItemId(i10));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public int qLLw0g() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public CharSequence uTIfLNK0() {
            return this.gmzPK;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void uYRSwDm(CharSequence charSequence) {
            this.gmzPK = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void yxejkub(ListAdapter listAdapter) {
            this.vo5p9AUA = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public Drawable zDWsfFRp() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void eszJ2B0a(Drawable drawable) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void ivfTYNl(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void osx7Pl0E(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.W7Cnq5
        public void q1ORKN(int i10) {
        }
    }
}
