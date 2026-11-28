package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.B7egvu;
import androidx.lifecycle.VaiTyLF;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class I1KGSb0S {
    public final QChIE25g aXYSYCVY;
    public final Fragment eLbhX59K;
    public final RkdvoZ eszJ2B0a;
    public boolean zDWsfFRp = false;
    public int ivfTYNl = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.lifecycle.VI3TfJlk.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[androidx.lifecycle.VI3TfJlk.AAnYcst.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public I1KGSb0S(RkdvoZ rkdvoZ, QChIE25g qChIE25g, Fragment fragment) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = qChIE25g;
        this.eLbhX59K = fragment;
    }

    public void aXYSYCVY() {
        Fragment fragmentZgyCN88q = FragmentManager.zgyCN88q(this.eLbhX59K.mContainer);
        Fragment parentFragment = this.eLbhX59K.getParentFragment();
        if (fragmentZgyCN88q != null && !fragmentZgyCN88q.equals(parentFragment)) {
            Fragment fragment = this.eLbhX59K;
            djvjw.RFQ3AA8.yxejkub(fragment, fragmentZgyCN88q, fragment.mContainerId);
        }
        int iZPJpxWz = this.aXYSYCVY.zPJpxWz(this.eLbhX59K);
        Fragment fragment2 = this.eLbhX59K;
        fragment2.mContainer.addView(fragment2.mView, iZPJpxWz);
    }

    public void bsO5Vo() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        this.eLbhX59K.performStop();
        this.eszJ2B0a.q1ORKN(this.eLbhX59K, false);
    }

    public void dUI84() {
        Fragment fragmentOsx7Pl0E;
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        Fragment fragment = this.eLbhX59K;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.eLbhX59K;
            if (!fragment2.mBeingSaved) {
                this.aXYSYCVY.nyeBEo(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.aXYSYCVY.mTWLV().pYrsb(this.eLbhX59K)) {
            String str = this.eLbhX59K.mTargetWho;
            if (str != null && (fragmentOsx7Pl0E = this.aXYSYCVY.osx7Pl0E(str)) != null && fragmentOsx7Pl0E.mRetainInstance) {
                this.eLbhX59K.mTarget = fragmentOsx7Pl0E;
            }
            this.eLbhX59K.mState = 0;
            return;
        }
        XR9Xco xR9Xco = this.eLbhX59K.mHost;
        if (xR9Xco instanceof VaiTyLF) {
            zIsChangingConfigurations = this.aXYSYCVY.mTWLV().vZ7b2();
        } else if (xR9Xco.osx7Pl0E() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) xR9Xco.osx7Pl0E()).isChangingConfigurations();
        }
        if ((z10 && !this.eLbhX59K.mBeingSaved) || zIsChangingConfigurations) {
            this.aXYSYCVY.mTWLV().q621agW(this.eLbhX59K, false);
        }
        this.eLbhX59K.performDestroy();
        this.eszJ2B0a.zDWsfFRp(this.eLbhX59K, false);
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.qLLw0g()) {
            if (i1KGSb0S != null) {
                Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                if (this.eLbhX59K.mWho.equals(fragmentQLLw0g.mTargetWho)) {
                    fragmentQLLw0g.mTarget = this.eLbhX59K;
                    fragmentQLLw0g.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.eLbhX59K;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.aXYSYCVY.osx7Pl0E(str2);
        }
        this.aXYSYCVY.rtsRj(this);
    }

    public void eLbhX59K() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        Fragment fragment = this.eLbhX59K;
        Fragment fragment2 = fragment.mTarget;
        I1KGSb0S i1KGSb0SUYRSwDm = null;
        if (fragment2 != null) {
            I1KGSb0S i1KGSb0SUYRSwDm2 = this.aXYSYCVY.uYRSwDm(fragment2.mWho);
            if (i1KGSb0SUYRSwDm2 == null) {
                throw new IllegalStateException("Fragment " + this.eLbhX59K + " declared target fragment " + this.eLbhX59K.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.eLbhX59K;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            i1KGSb0SUYRSwDm = i1KGSb0SUYRSwDm2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (i1KGSb0SUYRSwDm = this.aXYSYCVY.uYRSwDm(str)) == null) {
                throw new IllegalStateException("Fragment " + this.eLbhX59K + " declared target fragment " + this.eLbhX59K.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (i1KGSb0SUYRSwDm != null) {
            i1KGSb0SUYRSwDm.uTIfLNK0();
        }
        Fragment fragment4 = this.eLbhX59K;
        fragment4.mHost = fragment4.mFragmentManager.gGesuy64();
        Fragment fragment5 = this.eLbhX59K;
        fragment5.mParentFragment = fragment5.mFragmentManager.pfHToxF();
        this.eszJ2B0a.dUI84(this.eLbhX59K, false);
        this.eLbhX59K.performAttach();
        this.eszJ2B0a.aXYSYCVY(this.eLbhX59K, false);
    }

    public void eszJ2B0a() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        Bundle bundle = this.eLbhX59K.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.eLbhX59K.performActivityCreated(bundle2);
        this.eszJ2B0a.eszJ2B0a(this.eLbhX59K, bundle2, false);
    }

    public void ivfTYNl() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        Bundle bundle = this.eLbhX59K.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.eLbhX59K;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.eszJ2B0a.oZ7qYn(fragment, bundle2, false);
            this.eLbhX59K.performCreate(bundle2);
            this.eszJ2B0a.eLbhX59K(this.eLbhX59K, bundle2, false);
        }
    }

    public Bundle jAM6dcNA() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.eLbhX59K;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.eLbhX59K));
        if (this.eLbhX59K.mState > 0) {
            Bundle bundle3 = new Bundle();
            this.eLbhX59K.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.eszJ2B0a.zPJpxWz(this.eLbhX59K, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.eLbhX59K.mSavedStateRegistryController.ivfTYNl(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleKsKCnVS = this.eLbhX59K.mChildFragmentManager.ksKCnVS();
            if (!bundleKsKCnVS.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleKsKCnVS);
            }
            if (this.eLbhX59K.mView != null) {
                rtsRj();
            }
            SparseArray<Parcelable> sparseArray = this.eLbhX59K.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.eLbhX59K.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.eLbhX59K.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public void mTWLV() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        View focusedView = this.eLbhX59K.getFocusedView();
        if (focusedView != null && q1ORKN(focusedView)) {
            focusedView.requestFocus();
            if (FragmentManager.sxIF4R1(2)) {
                focusedView.toString();
                Objects.toString(this.eLbhX59K);
                Objects.toString(this.eLbhX59K.mView.findFocus());
            }
        }
        this.eLbhX59K.setFocusedView(null);
        this.eLbhX59K.performResume();
        this.eszJ2B0a.rjljd6i(this.eLbhX59K, false);
        this.aXYSYCVY.nyeBEo(this.eLbhX59K.mWho, null);
        Fragment fragment = this.eLbhX59K;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public void n84TFkA9() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        this.eLbhX59K.performStart();
        this.eszJ2B0a.qLLw0g(this.eLbhX59K, false);
    }

    public void oZ7qYn() {
        View view;
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        Fragment fragment = this.eLbhX59K;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.eLbhX59K.performDestroyView();
        this.eszJ2B0a.uYRSwDm(this.eLbhX59K, false);
        Fragment fragment2 = this.eLbhX59K;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.setValue(null);
        this.eLbhX59K.mInLayout = false;
    }

    public void osx7Pl0E() {
        String resourceName;
        if (this.eLbhX59K.mFromLayout) {
            return;
        }
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        Bundle bundle = this.eLbhX59K.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.eLbhX59K.performGetLayoutInflater(bundle2);
        Fragment fragment = this.eLbhX59K;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.eLbhX59K + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.aB0u11().eLbhX59K(this.eLbhX59K.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.eLbhX59K;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.eLbhX59K.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = SDKConstants.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.eLbhX59K.mContainerId) + " (" + resourceName + ") for fragment " + this.eLbhX59K);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    djvjw.RFQ3AA8.uYRSwDm(this.eLbhX59K, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.eLbhX59K;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.eLbhX59K.mView != null) {
            if (FragmentManager.sxIF4R1(3)) {
                Objects.toString(this.eLbhX59K);
            }
            this.eLbhX59K.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.eLbhX59K;
            fragment4.mView.setTag(nzq191.AAnYcst.fragment_container_view_tag, fragment4);
            if (viewGroup != null) {
                aXYSYCVY();
            }
            Fragment fragment5 = this.eLbhX59K;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.eLbhX59K.mView.isAttachedToWindow()) {
                B7egvu.e13FQ6(this.eLbhX59K.mView);
            } else {
                View view = this.eLbhX59K.mView;
                view.addOnAttachStateChangeListener(new MY3jR(view));
            }
            this.eLbhX59K.performViewCreated();
            RkdvoZ rkdvoZ = this.eszJ2B0a;
            Fragment fragment6 = this.eLbhX59K;
            rkdvoZ.uTIfLNK0(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.eLbhX59K.mView.getVisibility();
            this.eLbhX59K.setPostOnViewCreatedAlpha(this.eLbhX59K.mView.getAlpha());
            Fragment fragment7 = this.eLbhX59K;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.eLbhX59K.setFocusedView(viewFindFocus);
                    if (FragmentManager.sxIF4R1(2)) {
                        viewFindFocus.toString();
                        Objects.toString(this.eLbhX59K);
                    }
                }
                this.eLbhX59K.mView.setAlpha(0.0f);
            }
        }
        this.eLbhX59K.mState = 2;
    }

    public void oyaOvpOs(int i10) {
        this.ivfTYNl = i10;
    }

    public final boolean q1ORKN(View view) {
        if (view == this.eLbhX59K.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.eLbhX59K.mView) {
                return true;
            }
        }
        return false;
    }

    public Fragment qLLw0g() {
        return this.eLbhX59K;
    }

    public Fragment.SavedState rJCQt16() {
        if (this.eLbhX59K.mState > -1) {
            return new Fragment.SavedState(jAM6dcNA());
        }
        return null;
    }

    public void rjljd6i() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        this.eLbhX59K.performDetach();
        this.eszJ2B0a.ivfTYNl(this.eLbhX59K, false);
        Fragment fragment = this.eLbhX59K;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.aXYSYCVY.mTWLV().pYrsb(this.eLbhX59K)) {
            return;
        }
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        this.eLbhX59K.initState();
    }

    public void rtsRj() {
        if (this.eLbhX59K.mView == null) {
            return;
        }
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(this.eLbhX59K);
            Objects.toString(this.eLbhX59K.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.eLbhX59K.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.eLbhX59K.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.eLbhX59K.mViewLifecycleOwner.ivfTYNl(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.eLbhX59K.mSavedViewRegistryState = bundle;
    }

    public void uTIfLNK0() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.zDWsfFRp) {
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(qLLw0g());
                return;
            }
            return;
        }
        try {
            this.zDWsfFRp = true;
            boolean z10 = false;
            while (true) {
                int iZDWsfFRp = zDWsfFRp();
                Fragment fragment = this.eLbhX59K;
                int i10 = fragment.mState;
                if (iZDWsfFRp == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.eLbhX59K.mBeingSaved) {
                        if (FragmentManager.sxIF4R1(3)) {
                            Objects.toString(this.eLbhX59K);
                        }
                        this.aXYSYCVY.mTWLV().q621agW(this.eLbhX59K, true);
                        this.aXYSYCVY.rtsRj(this);
                        if (FragmentManager.sxIF4R1(3)) {
                            Objects.toString(this.eLbhX59K);
                        }
                        this.eLbhX59K.initState();
                    }
                    Fragment fragment2 = this.eLbhX59K;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            ZTkvew3 zTkvew3N84TFkA9 = ZTkvew3.n84TFkA9(viewGroup, fragment2.getParentFragmentManager());
                            if (this.eLbhX59K.mHidden) {
                                zTkvew3N84TFkA9.qLLw0g(this);
                            } else {
                                zTkvew3N84TFkA9.uTIfLNK0(this);
                            }
                        }
                        Fragment fragment3 = this.eLbhX59K;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.xAepMXB(fragment3);
                        }
                        Fragment fragment4 = this.eLbhX59K;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.eLbhX59K.mChildFragmentManager.fIz14cTt();
                    }
                    return;
                }
                if (iZDWsfFRp <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            rjljd6i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.aXYSYCVY.rJCQt16(fragment.mWho) == null) {
                                this.aXYSYCVY.nyeBEo(this.eLbhX59K.mWho, jAM6dcNA());
                            }
                            dUI84();
                            break;
                        case 1:
                            oZ7qYn();
                            this.eLbhX59K.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.sxIF4R1(3)) {
                                Objects.toString(this.eLbhX59K);
                            }
                            Fragment fragment5 = this.eLbhX59K;
                            if (fragment5.mBeingSaved) {
                                this.aXYSYCVY.nyeBEo(fragment5.mWho, jAM6dcNA());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                rtsRj();
                            }
                            Fragment fragment6 = this.eLbhX59K;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                ZTkvew3.n84TFkA9(viewGroup2, fragment6.getParentFragmentManager()).q1ORKN(this);
                            }
                            this.eLbhX59K.mState = 3;
                            break;
                        case 4:
                            bsO5Vo();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            uYRSwDm();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            eLbhX59K();
                            break;
                        case 1:
                            ivfTYNl();
                            break;
                        case 2:
                            zPJpxWz();
                            osx7Pl0E();
                            break;
                        case 3:
                            eszJ2B0a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                ZTkvew3.n84TFkA9(viewGroup3, fragment.getParentFragmentManager()).zPJpxWz(ZTkvew3.LNd998w.AAnYcst.from(this.eLbhX59K.mView.getVisibility()), this);
                            }
                            this.eLbhX59K.mState = 4;
                            break;
                        case 5:
                            n84TFkA9();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            mTWLV();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.zDWsfFRp = false;
        }
    }

    public void uYRSwDm() {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.eLbhX59K);
        }
        this.eLbhX59K.performPause();
        this.eszJ2B0a.osx7Pl0E(this.eLbhX59K, false);
    }

    public void yxejkub(ClassLoader classLoader) {
        Bundle bundle = this.eLbhX59K.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.eLbhX59K.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.eLbhX59K.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.eLbhX59K;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.eLbhX59K;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.eLbhX59K.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.eLbhX59K;
                fragment3.mTargetWho = fragmentState.bBHqyf;
                fragment3.mTargetRequestCode = fragmentState.xnFvJEz;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.eLbhX59K.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.cOkM2;
                }
            }
            Fragment fragment4 = this.eLbhX59K;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + qLLw0g(), e10);
        }
    }

    public int zDWsfFRp() {
        Fragment fragment = this.eLbhX59K;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.ivfTYNl;
        int i10 = AAnYcst.eszJ2B0a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.eLbhX59K;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.ivfTYNl, 2);
                View view = this.eLbhX59K.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.ivfTYNl < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.eLbhX59K;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.eLbhX59K.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.eLbhX59K;
        ViewGroup viewGroup = fragment4.mContainer;
        ZTkvew3.LNd998w.MY3jR mY3jRRtsRj = viewGroup != null ? ZTkvew3.n84TFkA9(viewGroup, fragment4.getParentFragmentManager()).rtsRj(this) : null;
        if (mY3jRRtsRj == ZTkvew3.LNd998w.MY3jR.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (mY3jRRtsRj == ZTkvew3.LNd998w.MY3jR.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.eLbhX59K;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.eLbhX59K;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.eLbhX59K.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(this.eLbhX59K);
        }
        return iMin;
    }

    public void zPJpxWz() {
        Fragment fragment = this.eLbhX59K;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.sxIF4R1(3)) {
                Objects.toString(this.eLbhX59K);
            }
            Bundle bundle = this.eLbhX59K.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.eLbhX59K;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.eLbhX59K.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.eLbhX59K;
                fragment3.mView.setTag(nzq191.AAnYcst.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.eLbhX59K;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.eLbhX59K.performViewCreated();
                RkdvoZ rkdvoZ = this.eszJ2B0a;
                Fragment fragment5 = this.eLbhX59K;
                rkdvoZ.uTIfLNK0(fragment5, fragment5.mView, bundle2, false);
                this.eLbhX59K.mState = 2;
            }
        }
    }

    public I1KGSb0S(RkdvoZ rkdvoZ, QChIE25g qChIE25g, ClassLoader classLoader, Jg4Z0Io9 jg4Z0Io9, Bundle bundle) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = qChIE25g;
        Fragment fragmentEszJ2B0a = ((FragmentState) bundle.getParcelable("state")).eszJ2B0a(jg4Z0Io9, classLoader);
        this.eLbhX59K = fragmentEszJ2B0a;
        fragmentEszJ2B0a.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentEszJ2B0a.setArguments(bundle2);
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(fragmentEszJ2B0a);
        }
    }

    public I1KGSb0S(RkdvoZ rkdvoZ, QChIE25g qChIE25g, Fragment fragment, Bundle bundle) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = qChIE25g;
        this.eLbhX59K = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View njNibPNp;

        public MY3jR(View view) {
            this.njNibPNp = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.njNibPNp.removeOnAttachStateChangeListener(this);
            B7egvu.e13FQ6(this.njNibPNp);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
