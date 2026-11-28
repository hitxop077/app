package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.core.view.B7egvu;
import androidx.customview.view.AbsSavedState;
import easypay.manager.Constants;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SearchView extends LinearLayoutCompat implements nozcevf.RFQ3AA8 {
    public static final U080F x7Pg0Y;
    public Bv3FS aunfN;
    public int[] bBHqyf;
    public View.OnClickListener c7YX1WU9;
    public final ImageView cOkM2;
    public Rect ca3iT;
    public final View dNE3s;
    public final WeakHashMap dUMDR3;
    public gdf5s9oi.MY3jR egwiL;
    public final ImageView fdmP9GD;
    public boolean gWHlGdCk;
    public final View gmzPK;
    public VVpVRy gzG2nSGx;
    public boolean hPPIn;
    public VI3TfJlk i2VlO;
    public CharSequence iAc5tE;
    public final Runnable iKLSkMU1;
    public final AdapterView.OnItemSelectedListener jG3Kcwxd;
    public boolean jac3rpKK;
    public boolean jjhZYMmG;
    public final Intent kEFka3;
    public SearchableInfo kTQyJgB;
    public final int lw3QOa;
    public View.OnFocusChangeListener lxTJQA;
    public CharSequence mmRtg;
    public final CharSequence nhkrxQ;
    public final SearchAutoComplete njNibPNp;
    public TextWatcher pLwVUFgf;
    public Runnable pl7gz;
    public final ImageView pz7TsV;
    public View.OnKeyListener qIFPdAS;
    public final Intent qLTwSRg;
    public Bundle qfNLGfG;
    public final TextView.OnEditorActionListener rIHX3;
    public int rNBr2J6;
    public final AdapterView.OnItemClickListener rVVCuD;
    public final Drawable sRtu3PUY;
    public CharSequence tEbMphw;
    public boolean tsE7SX;
    public boolean unpHX;
    public final View.OnClickListener utI2b6;
    public final View vo5p9AUA;
    public final ImageView vskcqLTQ;
    public boolean vzUOf;
    public int xDFeab8G;
    public final ImageView xINpNt2d;
    public int[] xnFvJEz;
    public final int ytgMq;
    public final View zYD7SXW6;
    public Rect zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.sgXstV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Bv3FS {
        boolean eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements TextView.OnEditorActionListener {
        public GU39Hcg() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.gA0EO();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements AdapterView.OnItemClickListener {
        public HicDZW() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.eTQUrp(i10, 0, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnFocusChangeListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.lxTJQA;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI {
        public static void aXYSYCVY(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }

        public static void eszJ2B0a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnLayoutChangeListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gdf5s9oi.MY3jR mY3jR = SearchView.this.egwiL;
            if (mY3jR instanceof AfGFIA) {
                mY3jR.eszJ2B0a(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface SFMiYa {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.njNibPNp + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.njNibPNp));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        public SearchView fdmP9GD;
        public final Runnable pz7TsV;
        public boolean vskcqLTQ;
        public int xINpNt2d;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.zDWsfFRp();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 >= 600) {
                return 192;
            }
            if (i10 < 640 || i11 < 480) {
                return Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
            }
            return 192;
        }

        public void aXYSYCVY() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.x7Pg0Y.eLbhX59K(this);
                return;
            }
            Lx1jI.aXYSYCVY(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        public boolean eLbhX59K() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.xINpNt2d <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.vskcqLTQ) {
                removeCallbacks(this.pz7TsV);
                post(this.pz7TsV);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.fdmP9GD.egsKh();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.fdmP9GD.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.fdmP9GD.hasFocus() && getVisibility() == 0) {
                this.vskcqLTQ = true;
                if (SearchView.n84TFkA9(getContext())) {
                    aXYSYCVY();
                }
            }
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.vskcqLTQ = false;
                removeCallbacks(this.pz7TsV);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.vskcqLTQ = true;
                    return;
                }
                this.vskcqLTQ = false;
                removeCallbacks(this.pz7TsV);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.fdmP9GD = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.xINpNt2d = i10;
        }

        public void zDWsfFRp() {
            if (this.vskcqLTQ) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.vskcqLTQ = false;
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, phbrmr.MY3jR.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.pz7TsV = new MY3jR();
            this.xINpNt2d = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F {
        public Method aXYSYCVY;
        public Method eLbhX59K;
        public Method eszJ2B0a;

        public U080F() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            zDWsfFRp();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.eszJ2B0a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.aXYSYCVY = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.eLbhX59K = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void zDWsfFRp() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        public void aXYSYCVY(AutoCompleteTextView autoCompleteTextView) {
            zDWsfFRp();
            Method method = this.eszJ2B0a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void eLbhX59K(AutoCompleteTextView autoCompleteTextView) {
            zDWsfFRp();
            Method method = this.eLbhX59K;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        public void eszJ2B0a(AutoCompleteTextView autoCompleteTextView) {
            zDWsfFRp();
            Method method = this.aXYSYCVY;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk extends TouchDelegate {
        public final Rect aXYSYCVY;
        public final Rect eLbhX59K;
        public final View eszJ2B0a;
        public final int ivfTYNl;
        public boolean osx7Pl0E;
        public final Rect zDWsfFRp;

        public VI3TfJlk(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.ivfTYNl = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.aXYSYCVY = new Rect();
            this.zDWsfFRp = new Rect();
            this.eLbhX59K = new Rect();
            eszJ2B0a(rect, rect2);
            this.eszJ2B0a = view;
        }

        public void eszJ2B0a(Rect rect, Rect rect2) {
            this.aXYSYCVY.set(rect);
            this.zDWsfFRp.set(rect);
            Rect rect3 = this.zDWsfFRp;
            int i10 = this.ivfTYNl;
            rect3.inset(-i10, -i10);
            this.eLbhX59K.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.osx7Pl0E;
                    if (z11 && !this.zDWsfFRp.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.osx7Pl0E;
                    this.osx7Pl0E = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.aXYSYCVY.contains(x10, y10)) {
                this.osx7Pl0E = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.eLbhX59K.contains(x10, y10)) {
                Rect rect = this.eLbhX59K;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.eszJ2B0a.getWidth() / 2, this.eszJ2B0a.getHeight() / 2);
            }
            return this.eszJ2B0a.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VVpVRy {
        boolean aXYSYCVY(String str);

        boolean eszJ2B0a(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements View.OnKeyListener {
        public W7Cnq5() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.kTQyJgB == null) {
                return false;
            }
            if (searchView.njNibPNp.isPopupShowing() && SearchView.this.njNibPNp.getListSelection() != -1) {
                return SearchView.this.fk0tr(view, i10, keyEvent);
            }
            if (SearchView.this.njNibPNp.eLbhX59K() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.c1pvtY(0, null, searchView2.njNibPNp.getText().toString());
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public XbU7b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.xINpNt2d) {
                searchView.jdF33N();
                return;
            }
            if (view == searchView.vskcqLTQ) {
                searchView.mK94T();
                return;
            }
            if (view == searchView.fdmP9GD) {
                searchView.gA0EO();
            } else if (view == searchView.pz7TsV) {
                searchView.ceTXybVl();
            } else if (view == searchView.njNibPNp) {
                searchView.mTWLV();
            }
        }
    }

    static {
        x7Pg0Y = Build.VERSION.SDK_INT < 29 ? new U080F() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(phbrmr.LNd998w.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(phbrmr.LNd998w.abc_search_view_preferred_width);
    }

    public static boolean n84TFkA9(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final void aNB31q() {
        this.njNibPNp.setThreshold(this.kTQyJgB.getSuggestThreshold());
        this.njNibPNp.setImeOptions(this.kTQyJgB.getImeOptions());
        int inputType = this.kTQyJgB.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.kTQyJgB.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.njNibPNp.setInputType(inputType);
        gdf5s9oi.MY3jR mY3jR = this.egwiL;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(null);
        }
        if (this.kTQyJgB.getSuggestAuthority() != null) {
            AfGFIA afGFIA = new AfGFIA(getContext(), this, this.kTQyJgB, this.dUMDR3);
            this.egwiL = afGFIA;
            this.njNibPNp.setAdapter(afGFIA);
            ((AfGFIA) this.egwiL).c1pvtY(this.vzUOf ? 2 : 1);
        }
    }

    @Override // nozcevf.RFQ3AA8
    public void aXYSYCVY() {
        setQuery("", false);
        clearFocus();
        m7KrVcu(true);
        this.njNibPNp.setImeOptions(this.xDFeab8G);
        this.jjhZYMmG = false;
    }

    public final boolean bsO5Vo() {
        return (this.hPPIn || this.gWHlGdCk) && !oyaOvpOs();
    }

    public void c1pvtY(int i10, String str, String str2) {
        getContext().startActivity(qLLw0g("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    public void ceTXybVl() {
        SearchableInfo searchableInfo = this.kTQyJgB;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(uYRSwDm(this.qLTwSRg, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(uTIfLNK0(this.kEFka3, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.tsE7SX = true;
        super.clearFocus();
        this.njNibPNp.clearFocus();
        this.njNibPNp.setImeVisibility(false);
        this.tsE7SX = false;
    }

    public final void d3penA() {
        post(this.iKLSkMU1);
    }

    public final boolean eImdmIyv(int i10, int i11, String str) {
        Cursor cursorAXYSYCVY = this.egwiL.aXYSYCVY();
        if (cursorAXYSYCVY == null || !cursorAXYSYCVY.moveToPosition(i10)) {
            return false;
        }
        sMxPLer(q1ORKN(cursorAXYSYCVY, i11, str));
        return true;
    }

    public boolean eTQUrp(int i10, int i11, String str) {
        eImdmIyv(i10, 0, null);
        this.njNibPNp.setImeVisibility(false);
        yxejkub();
        return true;
    }

    public void egsKh() {
        m7KrVcu(oyaOvpOs());
        d3penA();
        if (this.njNibPNp.hasFocus()) {
            mTWLV();
        }
    }

    public final void f4bPf(int i10) {
        Editable text = this.njNibPNp.getText();
        Cursor cursorAXYSYCVY = this.egwiL.aXYSYCVY();
        if (cursorAXYSYCVY == null) {
            return;
        }
        if (!cursorAXYSYCVY.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceELbhX59K = this.egwiL.eLbhX59K(cursorAXYSYCVY);
        if (charSequenceELbhX59K != null) {
            setQuery(charSequenceELbhX59K);
        } else {
            setQuery(text);
        }
    }

    public final void fIz14cTt() {
        this.zYD7SXW6.setVisibility((bsO5Vo() && (this.fdmP9GD.getVisibility() == 0 || this.pz7TsV.getVisibility() == 0)) ? 0 : 8);
    }

    public boolean fk0tr(View view, int i10, KeyEvent keyEvent) {
        if (this.kTQyJgB != null && this.egwiL != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return eTQUrp(this.njNibPNp.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.njNibPNp.setSelection(i10 == 21 ? 0 : this.njNibPNp.length());
                this.njNibPNp.setListSelection(0);
                this.njNibPNp.clearListSelection();
                this.njNibPNp.aXYSYCVY();
                return true;
            }
            if (i10 == 19) {
                this.njNibPNp.getListSelection();
                return false;
            }
        }
        return false;
    }

    public void gA0EO() {
        Editable text = this.njNibPNp.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        VVpVRy vVpVRy = this.gzG2nSGx;
        if (vVpVRy == null || !vVpVRy.aXYSYCVY(text.toString())) {
            if (this.kTQyJgB != null) {
                c1pvtY(0, null, text.toString());
            }
            this.njNibPNp.setImeVisibility(false);
            yxejkub();
        }
    }

    public int getImeOptions() {
        return this.njNibPNp.getImeOptions();
    }

    public int getInputType() {
        return this.njNibPNp.getInputType();
    }

    public int getMaxWidth() {
        return this.rNBr2J6;
    }

    public CharSequence getQuery() {
        return this.njNibPNp.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.tEbMphw;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.kTQyJgB;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.nhkrxQ : getContext().getText(this.kTQyJgB.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.lw3QOa;
    }

    public int getSuggestionRowLayout() {
        return this.ytgMq;
    }

    public gdf5s9oi.MY3jR getSuggestionsAdapter() {
        return this.egwiL;
    }

    public final CharSequence jAM6dcNA(CharSequence charSequence) {
        if (!this.unpHX || this.sRtu3PUY == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.njNibPNp.getTextSize()) * 1.25d);
        this.sRtu3PUY.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.sRtu3PUY), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public void jdF33N() {
        m7KrVcu(false);
        this.njNibPNp.requestFocus();
        this.njNibPNp.setImeVisibility(true);
        View.OnClickListener onClickListener = this.c7YX1WU9;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public final void m7KrVcu(boolean z10) {
        this.jac3rpKK = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.njNibPNp.getText());
        this.xINpNt2d.setVisibility(i11);
        sVizei(!zIsEmpty);
        this.vo5p9AUA.setVisibility(z10 ? 8 : 0);
        if (this.cOkM2.getDrawable() != null && !this.unpHX) {
            i10 = 0;
        }
        this.cOkM2.setVisibility(i10);
        myMyVU();
        rrOpSI(zIsEmpty);
        fIz14cTt();
    }

    public void mK94T() {
        if (!TextUtils.isEmpty(this.njNibPNp.getText())) {
            this.njNibPNp.setText("");
            this.njNibPNp.requestFocus();
            this.njNibPNp.setImeVisibility(true);
        } else if (this.unpHX) {
            Bv3FS bv3FS = this.aunfN;
            if (bv3FS == null || !bv3FS.eszJ2B0a()) {
                clearFocus();
                m7KrVcu(true);
            }
        }
    }

    public void mTWLV() {
        if (Build.VERSION.SDK_INT >= 29) {
            Lx1jI.eszJ2B0a(this.njNibPNp);
            return;
        }
        U080F u080f = x7Pg0Y;
        u080f.aXYSYCVY(this.njNibPNp);
        u080f.eszJ2B0a(this.njNibPNp);
    }

    public final void myMyVU() {
        boolean zIsEmpty = TextUtils.isEmpty(this.njNibPNp.getText());
        this.vskcqLTQ.setVisibility(!zIsEmpty || (this.unpHX && !this.jjhZYMmG) ? 0 : 8);
        Drawable drawable = this.vskcqLTQ.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public boolean nyeBEo(int i10) {
        f4bPf(i10);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.iKLSkMU1);
        post(this.pl7gz);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            rJCQt16(this.njNibPNp, this.zigsCJW);
            Rect rect = this.ca3iT;
            Rect rect2 = this.zigsCJW;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            VI3TfJlk vI3TfJlk = this.i2VlO;
            if (vI3TfJlk != null) {
                vI3TfJlk.eszJ2B0a(this.ca3iT, this.zigsCJW);
                return;
            }
            VI3TfJlk vI3TfJlk2 = new VI3TfJlk(this.ca3iT, this.zigsCJW, this.njNibPNp);
            this.i2VlO = vI3TfJlk2;
            setTouchDelegate(vI3TfJlk2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        if (oyaOvpOs()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.rNBr2J6;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.rNBr2J6;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.rNBr2J6) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m7KrVcu(savedState.njNibPNp);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = oyaOvpOs();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        d3penA();
    }

    public boolean oyaOvpOs() {
        return this.jac3rpKK;
    }

    public final Intent q1ORKN(Cursor cursor, int i10, String str) {
        String strYxejkub;
        try {
            try {
                String strYxejkub2 = AfGFIA.yxejkub(cursor, "suggest_intent_action");
                if (strYxejkub2 == null) {
                    strYxejkub2 = this.kTQyJgB.getSuggestIntentAction();
                }
                if (strYxejkub2 == null) {
                    strYxejkub2 = "android.intent.action.SEARCH";
                }
                String str2 = strYxejkub2;
                String strYxejkub3 = AfGFIA.yxejkub(cursor, "suggest_intent_data");
                if (strYxejkub3 == null) {
                    strYxejkub3 = this.kTQyJgB.getSuggestIntentData();
                }
                if (strYxejkub3 != null && (strYxejkub = AfGFIA.yxejkub(cursor, "suggest_intent_data_id")) != null) {
                    strYxejkub3 = strYxejkub3 + "/" + Uri.encode(strYxejkub);
                }
                return qLLw0g(str2, strYxejkub3 == null ? null : Uri.parse(strYxejkub3), AfGFIA.yxejkub(cursor, "suggest_intent_extra_data"), AfGFIA.yxejkub(cursor, "suggest_intent_query"), i10, str);
            } catch (RuntimeException unused) {
                return null;
            }
        } catch (RuntimeException unused2) {
            cursor.getPosition();
            return null;
        }
    }

    public final Intent qLLw0g(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.iAc5tE);
        if (str3 != null) {
            intent.putExtra(p497q7.SFMiYa.INTENT_QUERY, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.qfNLGfG;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.kTQyJgB.getSearchActivity());
        return intent;
    }

    public final void rJCQt16(View view, Rect rect) {
        view.getLocationInWindow(this.bBHqyf);
        getLocationInWindow(this.xnFvJEz);
        int[] iArr = this.bBHqyf;
        int i10 = iArr[1];
        int[] iArr2 = this.xnFvJEz;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.tsE7SX || !isFocusable()) {
            return false;
        }
        if (oyaOvpOs()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.njNibPNp.requestFocus(i10, rect);
        if (zRequestFocus) {
            m7KrVcu(false);
        }
        return zRequestFocus;
    }

    public final void rrOpSI(boolean z10) {
        int i10 = 8;
        if (this.gWHlGdCk && !oyaOvpOs() && z10) {
            this.fdmP9GD.setVisibility(8);
            i10 = 0;
        }
        this.pz7TsV.setVisibility(i10);
    }

    public final boolean rtsRj() {
        Intent intent;
        SearchableInfo searchableInfo = this.kTQyJgB;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.kTQyJgB.getVoiceSearchLaunchWebSearch()) {
                intent = this.qLTwSRg;
            } else {
                intent = this.kTQyJgB.getVoiceSearchLaunchRecognizer() ? this.kEFka3 : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    public final void sMxPLer(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException unused) {
            intent.toString();
        }
    }

    public final void sVizei(boolean z10) {
        this.fdmP9GD.setVisibility((this.hPPIn && bsO5Vo() && hasFocus() && (z10 || !this.gWHlGdCk)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.qfNLGfG = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            mK94T();
        } else {
            jdF33N();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.unpHX == z10) {
            return;
        }
        this.unpHX = z10;
        m7KrVcu(z10);
        ydGaB1bU();
    }

    public void setImeOptions(int i10) {
        this.njNibPNp.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.njNibPNp.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.rNBr2J6 = i10;
        requestLayout();
    }

    public void setOnCloseListener(Bv3FS bv3FS) {
        this.aunfN = bv3FS;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.lxTJQA = onFocusChangeListener;
    }

    public void setOnQueryTextListener(VVpVRy vVpVRy) {
        this.gzG2nSGx = vVpVRy;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.c7YX1WU9 = onClickListener;
    }

    public void setQuery(CharSequence charSequence, boolean z10) {
        this.njNibPNp.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.njNibPNp;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.iAc5tE = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        gA0EO();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.tEbMphw = charSequence;
        ydGaB1bU();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.vzUOf = z10;
        gdf5s9oi.MY3jR mY3jR = this.egwiL;
        if (mY3jR instanceof AfGFIA) {
            ((AfGFIA) mY3jR).c1pvtY(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.kTQyJgB = searchableInfo;
        if (searchableInfo != null) {
            aNB31q();
            ydGaB1bU();
        }
        boolean zRtsRj = rtsRj();
        this.gWHlGdCk = zRtsRj;
        if (zRtsRj) {
            this.njNibPNp.setPrivateImeOptions("nm");
        }
        m7KrVcu(oyaOvpOs());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.hPPIn = z10;
        m7KrVcu(oyaOvpOs());
    }

    public void setSuggestionsAdapter(gdf5s9oi.MY3jR mY3jR) {
        this.egwiL = mY3jR;
        this.njNibPNp.setAdapter(mY3jR);
    }

    public void sgXstV() {
        int[] iArr = this.njNibPNp.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.gmzPK.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.zYD7SXW6.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final Intent uYRSwDm(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    public void wtGiK9b(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void ydGaB1bU() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.njNibPNp;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(jAM6dcNA(queryHint));
    }

    public final void yxejkub() {
        this.njNibPNp.dismissDropDown();
    }

    public void z3luKc(CharSequence charSequence) {
        Editable text = this.njNibPNp.getText();
        this.iAc5tE = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        sVizei(!zIsEmpty);
        rrOpSI(zIsEmpty);
        myMyVU();
        fIz14cTt();
        if (this.gzG2nSGx != null && !TextUtils.equals(charSequence, this.mmRtg)) {
            this.gzG2nSGx.eszJ2B0a(charSequence.toString());
        }
        this.mmRtg = charSequence.toString();
    }

    @Override // nozcevf.RFQ3AA8
    public void zDWsfFRp() {
        if (this.jjhZYMmG) {
            return;
        }
        this.jjhZYMmG = true;
        int imeOptions = this.njNibPNp.getImeOptions();
        this.xDFeab8G = imeOptions;
        this.njNibPNp.setImeOptions(imeOptions | 33554432);
        this.njNibPNp.setText("");
        setIconified(false);
    }

    public void zPJpxWz() {
        if (this.dNE3s.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.gmzPK.getPaddingLeft();
            Rect rect = new Rect();
            boolean zAXYSYCVY = AL02fFI.aXYSYCVY(this);
            int dimensionPixelSize = this.unpHX ? resources.getDimensionPixelSize(phbrmr.LNd998w.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(phbrmr.LNd998w.abc_dropdownitem_text_padding_left) : 0;
            this.njNibPNp.getDropDownBackground().getPadding(rect);
            this.njNibPNp.setDropDownHorizontalOffset(zAXYSYCVY ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.njNibPNp.setDropDownWidth((((this.dNE3s.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zigsCJW = new Rect();
        this.ca3iT = new Rect();
        this.bBHqyf = new int[2];
        this.xnFvJEz = new int[2];
        this.iKLSkMU1 = new AAnYcst();
        this.pl7gz = new RFQ3AA8();
        this.dUMDR3 = new WeakHashMap();
        XbU7b xbU7b = new XbU7b();
        this.utI2b6 = xbU7b;
        this.qIFPdAS = new W7Cnq5();
        GU39Hcg gU39Hcg = new GU39Hcg();
        this.rIHX3 = gU39Hcg;
        HicDZW hicDZW = new HicDZW();
        this.rVVCuD = hicDZW;
        JQAVH jqavh = new JQAVH();
        this.jG3Kcwxd = jqavh;
        this.pLwVUFgf = new MY3jR();
        int[] iArr = phbrmr.JQAVH.SearchView;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        B7egvu.ajI4U(this, context, iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        LayoutInflater.from(context).inflate(uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.SearchView_layout, phbrmr.W7Cnq5.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(phbrmr.XbU7b.search_src_text);
        this.njNibPNp = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.vo5p9AUA = findViewById(phbrmr.XbU7b.search_edit_frame);
        View viewFindViewById = findViewById(phbrmr.XbU7b.search_plate);
        this.gmzPK = viewFindViewById;
        View viewFindViewById2 = findViewById(phbrmr.XbU7b.submit_area);
        this.zYD7SXW6 = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(phbrmr.XbU7b.search_button);
        this.xINpNt2d = imageView;
        ImageView imageView2 = (ImageView) findViewById(phbrmr.XbU7b.search_go_btn);
        this.fdmP9GD = imageView2;
        ImageView imageView3 = (ImageView) findViewById(phbrmr.XbU7b.search_close_btn);
        this.vskcqLTQ = imageView3;
        ImageView imageView4 = (ImageView) findViewById(phbrmr.XbU7b.search_voice_btn);
        this.pz7TsV = imageView4;
        ImageView imageView5 = (ImageView) findViewById(phbrmr.XbU7b.search_mag_icon);
        this.cOkM2 = imageView5;
        B7egvu.ax4dV(viewFindViewById, uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SearchView_queryBackground));
        B7egvu.ax4dV(viewFindViewById2, uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SearchView_submitBackground));
        int i11 = phbrmr.JQAVH.SearchView_searchIcon;
        imageView.setImageDrawable(uvR31TdBsO5Vo.dUI84(i11));
        imageView2.setImageDrawable(uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SearchView_goIcon));
        imageView3.setImageDrawable(uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SearchView_closeIcon));
        imageView4.setImageDrawable(uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SearchView_voiceIcon));
        imageView5.setImageDrawable(uvR31TdBsO5Vo.dUI84(i11));
        this.sRtu3PUY = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SearchView_searchHintIcon);
        BgOcqi.eszJ2B0a(imageView, getResources().getString(phbrmr.GU39Hcg.abc_searchview_description_search));
        this.ytgMq = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.SearchView_suggestionRowLayout, phbrmr.W7Cnq5.abc_search_dropdown_item_icons_2line);
        this.lw3QOa = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.SearchView_commitIcon, 0);
        imageView.setOnClickListener(xbU7b);
        imageView3.setOnClickListener(xbU7b);
        imageView2.setOnClickListener(xbU7b);
        imageView4.setOnClickListener(xbU7b);
        searchAutoComplete.setOnClickListener(xbU7b);
        searchAutoComplete.addTextChangedListener(this.pLwVUFgf);
        searchAutoComplete.setOnEditorActionListener(gU39Hcg);
        searchAutoComplete.setOnItemClickListener(hicDZW);
        searchAutoComplete.setOnItemSelectedListener(jqavh);
        searchAutoComplete.setOnKeyListener(this.qIFPdAS);
        searchAutoComplete.setOnFocusChangeListener(new LNd998w());
        setIconifiedByDefault(uvR31TdBsO5Vo.eszJ2B0a(phbrmr.JQAVH.SearchView_iconifiedByDefault, true));
        int iOsx7Pl0E = uvR31TdBsO5Vo.osx7Pl0E(phbrmr.JQAVH.SearchView_android_maxWidth, -1);
        if (iOsx7Pl0E != -1) {
            setMaxWidth(iOsx7Pl0E);
        }
        this.nhkrxQ = uvR31TdBsO5Vo.mTWLV(phbrmr.JQAVH.SearchView_defaultQueryHint);
        this.tEbMphw = uvR31TdBsO5Vo.mTWLV(phbrmr.JQAVH.SearchView_queryHint);
        int iQLLw0g = uvR31TdBsO5Vo.qLLw0g(phbrmr.JQAVH.SearchView_android_imeOptions, -1);
        if (iQLLw0g != -1) {
            setImeOptions(iQLLw0g);
        }
        int iQLLw0g2 = uvR31TdBsO5Vo.qLLw0g(phbrmr.JQAVH.SearchView_android_inputType, -1);
        if (iQLLw0g2 != -1) {
            setInputType(iQLLw0g2);
        }
        setFocusable(uvR31TdBsO5Vo.eszJ2B0a(phbrmr.JQAVH.SearchView_android_focusable, true));
        uvR31TdBsO5Vo.c1pvtY();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.qLTwSRg = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.kEFka3 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.dNE3s = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new N1vNRFSd());
        }
        m7KrVcu(this.unpHX);
        ydGaB1bU();
    }

    public final Intent uTIfLNK0(Intent intent, SearchableInfo searchableInfo) {
        String string;
        String string2;
        String string3;
        int voiceMaxResults;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.qfNLGfG;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            string = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            string = "free_form";
        }
        String strFlattenToShortString = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            string2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            string2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            string3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            string3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            voiceMaxResults = searchableInfo.getVoiceMaxResults();
        } else {
            voiceMaxResults = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        if (searchActivity != null) {
            strFlattenToShortString = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", strFlattenToShortString);
        intent3.putExtra(YXAkFhvmrjl.kDnimpIU, activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private void setQuery(CharSequence charSequence) {
        this.njNibPNp.setText(charSequence);
        this.njNibPNp.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements AdapterView.OnItemSelectedListener {
        public JQAVH() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.nyeBEo(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.z3luKc(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public void setOnSuggestionListener(SFMiYa sFMiYa) {
    }
}
