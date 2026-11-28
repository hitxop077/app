package androidx.legacy.app;

import android.R;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MY3jR;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    public TabHost.OnTabChangeListener fdmP9GD;
    public Context gmzPK;
    public final ArrayList njNibPNp;
    public FrameLayout vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public FragmentManager zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public String njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements Parcelable.Creator {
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

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.njNibPNp + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.njNibPNp);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readString();
        }
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        this.njNibPNp = new ArrayList();
        zDWsfFRp(context, null);
    }

    public final void aXYSYCVY() {
        if (this.vo5p9AUA == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.xINpNt2d);
            this.vo5p9AUA = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.xINpNt2d);
        }
    }

    public final void eLbhX59K(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.vo5p9AUA = frameLayout2;
            frameLayout2.setId(this.xINpNt2d);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    public final FragmentTransaction eszJ2B0a(String str, FragmentTransaction fragmentTransaction) {
        if (this.njNibPNp.size() > 0) {
            MY3jR.eszJ2B0a(this.njNibPNp.get(0));
            throw null;
        }
        throw new IllegalStateException("No tab known for tag " + str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        if (this.njNibPNp.size() > 0) {
            MY3jR.eszJ2B0a(this.njNibPNp.get(0));
            throw null;
        }
        this.vskcqLTQ = true;
        FragmentTransaction fragmentTransactionEszJ2B0a = eszJ2B0a(currentTabTag, null);
        if (fragmentTransactionEszJ2B0a != null) {
            fragmentTransactionEszJ2B0a.commit();
            this.zYD7SXW6.executePendingTransactions();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.vskcqLTQ = false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.njNibPNp);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        FragmentTransaction fragmentTransactionEszJ2B0a;
        if (this.vskcqLTQ && (fragmentTransactionEszJ2B0a = eszJ2B0a(str, null)) != null) {
            fragmentTransactionEszJ2B0a.commit();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.fdmP9GD;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.fdmP9GD = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    public final void zDWsfFRp(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.xINpNt2d = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Deprecated
    public void setup(Context context, FragmentManager fragmentManager) {
        eLbhX59K(context);
        super.setup();
        this.gmzPK = context;
        this.zYD7SXW6 = fragmentManager;
        aXYSYCVY();
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new ArrayList();
        zDWsfFRp(context, attributeSet);
    }

    @Deprecated
    public void setup(Context context, FragmentManager fragmentManager, int i10) {
        eLbhX59K(context);
        super.setup();
        this.gmzPK = context;
        this.zYD7SXW6 = fragmentManager;
        this.xINpNt2d = i10;
        aXYSYCVY();
        this.vo5p9AUA.setId(i10);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }
}
