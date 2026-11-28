package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AfGFIA extends androidx.viewpager.widget.MY3jR {
    public static final int BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT = 1;

    @Deprecated
    public static final int BEHAVIOR_SET_USER_VISIBLE_HINT = 0;
    private static final boolean DEBUG = false;
    private static final String TAG = "FragmentPagerAdapter";
    private final int mBehavior;
    private UvR31Td mCurTransaction;
    private Fragment mCurrentPrimaryItem;
    private boolean mExecutingFinishUpdate;
    private final FragmentManager mFragmentManager;

    public AfGFIA(FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    public static String ivfTYNl(int i10, long j10) {
        return "android:switcher:" + i10 + p497q7.SFMiYa.COLON + j10;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.rtsRj();
        }
        this.mCurTransaction.uYRSwDm(fragment);
        if (fragment.equals(this.mCurrentPrimaryItem)) {
            this.mCurrentPrimaryItem = null;
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void finishUpdate(ViewGroup viewGroup) {
        UvR31Td uvR31Td = this.mCurTransaction;
        if (uvR31Td != null) {
            if (!this.mExecutingFinishUpdate) {
                try {
                    this.mExecutingFinishUpdate = true;
                    uvR31Td.uTIfLNK0();
                    this.mExecutingFinishUpdate = false;
                } catch (Throwable th2) {
                    this.mExecutingFinishUpdate = false;
                    throw th2;
                }
            }
            this.mCurTransaction = null;
        }
    }

    public abstract Fragment getItem(int i10);

    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.rtsRj();
        }
        long itemId = getItemId(i10);
        Fragment fragmentIQPti = this.mFragmentManager.iQPti(ivfTYNl(viewGroup.getId(), itemId));
        if (fragmentIQPti != null) {
            this.mCurTransaction.rjljd6i(fragmentIQPti);
        } else {
            fragmentIQPti = getItem(i10);
            this.mCurTransaction.eLbhX59K(viewGroup.getId(), fragmentIQPti, ivfTYNl(viewGroup.getId(), itemId));
        }
        if (fragmentIQPti != this.mCurrentPrimaryItem) {
            fragmentIQPti.setMenuVisibility(false);
            if (this.mBehavior == 1) {
                this.mCurTransaction.eImdmIyv(fragmentIQPti, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED);
                return fragmentIQPti;
            }
            fragmentIQPti.setUserVisibleHint(false);
        }
        return fragmentIQPti;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void setPrimaryItem(ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.mCurrentPrimaryItem;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.mBehavior == 1) {
                    if (this.mCurTransaction == null) {
                        this.mCurTransaction = this.mFragmentManager.rtsRj();
                    }
                    this.mCurTransaction.eImdmIyv(this.mCurrentPrimaryItem, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED);
                } else {
                    this.mCurrentPrimaryItem.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.mBehavior == 1) {
                if (this.mCurTransaction == null) {
                    this.mCurTransaction = this.mFragmentManager.rtsRj();
                }
                this.mCurTransaction.eImdmIyv(fragment, androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.mCurrentPrimaryItem = fragment;
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public AfGFIA(FragmentManager fragmentManager, int i10) {
        this.mCurTransaction = null;
        this.mCurrentPrimaryItem = null;
        this.mFragmentManager = fragmentManager;
        this.mBehavior = i10;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }
}
