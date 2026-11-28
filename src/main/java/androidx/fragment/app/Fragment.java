package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.ROakya;
import androidx.lifecycle.VX4rr;
import androidx.lifecycle.VaiTyLF;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.RkdvoZ, VaiTyLF, androidx.lifecycle.SFMiYa, sw8h7mi.JQAVH {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    Lx1jI mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    FragmentManager mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    KpPYc30.RFQ3AA8 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    FragmentManager mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    XR9Xco mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    androidx.lifecycle.PGzD6265 mLifecycleRegistry;
    androidx.lifecycle.VI3TfJlk.AAnYcst mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<VVpVRy> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final VVpVRy mSavedStateAttachListener;
    sw8h7mi.HicDZW mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;
    CWlPQz9u mViewLifecycleOwner;
    androidx.lifecycle.AfGFIA mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class Bv3FS extends RuntimeException {
        public Bv3FS(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements cep38wc.MY3jR {
        public GU39Hcg() {
        }

        @Override // cep38wc.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public by9d0b1.LNd998w apply(Void r10) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.mHost;
            return obj instanceof by9d0b1.N1vNRFSd ? ((by9d0b1.N1vNRFSd) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class HicDZW implements cep38wc.MY3jR {
        public final /* synthetic */ by9d0b1.LNd998w eszJ2B0a;

        public HicDZW(by9d0b1.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // cep38wc.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public by9d0b1.LNd998w apply(Void r10) {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends VVpVRy {
        public final /* synthetic */ AtomicReference aXYSYCVY;
        public final /* synthetic */ bvyou.MY3jR eLbhX59K;
        public final /* synthetic */ cep38wc.MY3jR eszJ2B0a;
        public final /* synthetic */ by9d0b1.MY3jR zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(cep38wc.MY3jR mY3jR, AtomicReference atomicReference, bvyou.MY3jR mY3jR2, by9d0b1.MY3jR mY3jR3) {
            super(null);
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = atomicReference;
            this.eLbhX59K = mY3jR2;
            this.zDWsfFRp = mY3jR3;
        }

        @Override // androidx.fragment.app.Fragment.VVpVRy
        public void eszJ2B0a() {
            String strGenerateActivityResultKey = Fragment.this.generateActivityResultKey();
            this.aXYSYCVY.set(((by9d0b1.LNd998w) this.eszJ2B0a.apply(null)).q1ORKN(strGenerateActivityResultKey, Fragment.this, this.eLbhX59K, this.zDWsfFRp));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.callStartTransitionListener(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI {
        public boolean aXYSYCVY;
        public boolean bsO5Vo;
        public int dUI84;
        public int eLbhX59K;
        public View eszJ2B0a;
        public int ivfTYNl;
        public ypmo8tp.ItX6BnZf jAM6dcNA;
        public Boolean mTWLV;
        public View n84TFkA9;
        public ArrayList oZ7qYn;
        public int osx7Pl0E;
        public float oyaOvpOs;
        public Object q1ORKN;
        public Object qLLw0g;
        public Boolean rJCQt16;
        public ArrayList rjljd6i;
        public ypmo8tp.ItX6BnZf rtsRj;
        public Object uTIfLNK0;
        public Object uYRSwDm;
        public Object yxejkub;
        public int zDWsfFRp;
        public Object zPJpxWz = null;

        public Lx1jI() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.qLLw0g = obj;
            this.q1ORKN = null;
            this.uTIfLNK0 = obj;
            this.uYRSwDm = null;
            this.yxejkub = obj;
            this.jAM6dcNA = null;
            this.rtsRj = null;
            this.oyaOvpOs = 1.0f;
            this.n84TFkA9 = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends by9d0b1.AAnYcst {
        public final /* synthetic */ bvyou.MY3jR aXYSYCVY;
        public final /* synthetic */ AtomicReference eszJ2B0a;

        public MY3jR(AtomicReference atomicReference, bvyou.MY3jR mY3jR) {
            this.eszJ2B0a = atomicReference;
            this.aXYSYCVY = mY3jR;
        }

        @Override // by9d0b1.AAnYcst
        public void eLbhX59K(Object obj, ypmo8tp.N1vNRFSd n1vNRFSd) {
            by9d0b1.AAnYcst aAnYcst = (by9d0b1.AAnYcst) this.eszJ2B0a.get();
            if (aAnYcst == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            aAnYcst.eLbhX59K(obj, n1vNRFSd);
        }

        @Override // by9d0b1.AAnYcst
        public bvyou.MY3jR eszJ2B0a() {
            return this.aXYSYCVY;
        }

        @Override // by9d0b1.AAnYcst
        public void zDWsfFRp() {
            by9d0b1.AAnYcst aAnYcst = (by9d0b1.AAnYcst) this.eszJ2B0a.getAndSet(null);
            if (aAnYcst != null) {
                aAnYcst.zDWsfFRp();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class N1vNRFSd implements Runnable {
        public final /* synthetic */ ZTkvew3 njNibPNp;

        public N1vNRFSd(ZTkvew3 zTkvew3) {
            this.njNibPNp = zTkvew3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.eImdmIyv()) {
                this.njNibPNp.uYRSwDm();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends VVpVRy {
        public RFQ3AA8() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.VVpVRy
        public void eszJ2B0a() {
            Fragment.this.mSavedStateRegistryController.eLbhX59K();
            androidx.lifecycle.ZTkvew3.eLbhX59K(Fragment.this);
            Bundle bundle = Fragment.this.mSavedFragmentState;
            Fragment.this.mSavedStateRegistryController.zDWsfFRp(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class VVpVRy {
        public VVpVRy() {
        }

        public abstract void eszJ2B0a();

        public /* synthetic */ VVpVRy(AAnYcst aAnYcst) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements androidx.lifecycle.XR9Xco {
        public W7Cnq5() {
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
            View view;
            if (mY3jR != androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP || (view = Fragment.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AXWzg4r {
        public XbU7b() {
        }

        @Override // androidx.fragment.app.AXWzg4r
        public View eLbhX59K(int i10) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AXWzg4r
        public boolean zDWsfFRp() {
            return Fragment.this.mView != null;
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new EY5bX();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new AAnYcst();
        this.mMaxState = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
        this.mViewLifecycleOwnerLiveData = new androidx.lifecycle.AfGFIA();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new RFQ3AA8();
        yfybksym();
    }

    public static /* synthetic */ void hbAvDA5(Fragment fragment) {
        fragment.mViewLifecycleOwner.zDWsfFRp(fragment.mSavedViewRegistryState);
        fragment.mSavedViewRegistryState = null;
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public final int a3NdtE() {
        androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = this.mMaxState;
        return (aAnYcst == androidx.lifecycle.VI3TfJlk.AAnYcst.INITIALIZED || this.mParentFragment == null) ? aAnYcst.ordinal() : Math.min(aAnYcst.ordinal(), this.mParentFragment.a3NdtE());
    }

    public void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI != null) {
            lx1jI.bsO5Vo = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (fragmentManager = this.mFragmentManager) == null) {
            return;
        }
        ZTkvew3 zTkvew3N84TFkA9 = ZTkvew3.n84TFkA9(viewGroup, fragmentManager);
        zTkvew3N84TFkA9.mK94T();
        if (z10) {
            this.mHost.oZ7qYn().post(new N1vNRFSd(zTkvew3N84TFkA9));
        } else {
            zTkvew3N84TFkA9.uYRSwDm();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public AXWzg4r createFragmentContainer() {
        return new XbU7b();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment fragmentNgYtJ1cC = ngYtJ1cC(false);
        if (fragmentNgYtJ1cC != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentNgYtJ1cC);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            androidx.loader.app.MY3jR.aXYSYCVY(this).eszJ2B0a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + p497q7.SFMiYa.COLON);
        this.mChildFragmentManager.dhljW(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.rCZ0V(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final FragmentActivity getActivity() {
        XR9Xco xR9Xco = this.mHost;
        if (xR9Xco == null) {
            return null;
        }
        return (FragmentActivity) xR9Xco.ivfTYNl();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null || (bool = lx1jI.rJCQt16) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null || (bool = lx1jI.mTWLV) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.eszJ2B0a;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final FragmentManager getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public Context getContext() {
        XR9Xco xR9Xco = this.mHost;
        if (xR9Xco == null) {
            return null;
        }
        return xR9Xco.osx7Pl0E();
    }

    @Override // androidx.lifecycle.SFMiYa
    public giothpj5.MY3jR getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.sxIF4R1(3)) {
            Objects.toString(requireContext().getApplicationContext());
        }
        giothpj5.LNd998w lNd998w = new giothpj5.LNd998w();
        if (application != null) {
            lNd998w.eLbhX59K(KpPYc30.MY3jR.APPLICATION_KEY, application);
        }
        lNd998w.eLbhX59K(androidx.lifecycle.ZTkvew3.eszJ2B0a, this);
        lNd998w.eLbhX59K(androidx.lifecycle.ZTkvew3.aXYSYCVY, this);
        if (getArguments() != null) {
            lNd998w.eLbhX59K(androidx.lifecycle.ZTkvew3.eLbhX59K, getArguments());
        }
        return lNd998w;
    }

    @Override // androidx.lifecycle.SFMiYa
    public KpPYc30.RFQ3AA8 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.sxIF4R1(3)) {
                Objects.toString(requireContext().getApplicationContext());
            }
            this.mDefaultFactory = new VX4rr(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return 0;
        }
        return lx1jI.eLbhX59K;
    }

    public Object getEnterTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.zPJpxWz;
    }

    public ypmo8tp.ItX6BnZf getEnterTransitionCallback() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.jAM6dcNA;
    }

    public int getExitAnim() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return 0;
        }
        return lx1jI.zDWsfFRp;
    }

    public Object getExitTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.q1ORKN;
    }

    public ypmo8tp.ItX6BnZf getExitTransitionCallback() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.rtsRj;
    }

    public View getFocusedView() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.n84TFkA9;
    }

    @Deprecated
    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        XR9Xco xR9Xco = this.mHost;
        if (xR9Xco == null) {
            return null;
        }
        return xR9Xco.zPJpxWz();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.RkdvoZ
    public androidx.lifecycle.VI3TfJlk getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public androidx.loader.app.MY3jR getLoaderManager() {
        return androidx.loader.app.MY3jR.aXYSYCVY(this);
    }

    public int getNextTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return 0;
        }
        return lx1jI.dUI84;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final FragmentManager getParentFragmentManager() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public boolean getPopDirection() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return false;
        }
        return lx1jI.aXYSYCVY;
    }

    public int getPopEnterAnim() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return 0;
        }
        return lx1jI.ivfTYNl;
    }

    public int getPopExitAnim() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return 0;
        }
        return lx1jI.osx7Pl0E;
    }

    public float getPostOnViewCreatedAlpha() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return 1.0f;
        }
        return lx1jI.oyaOvpOs;
    }

    public Object getReenterTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        Object obj = lx1jI.uTIfLNK0;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        djvjw.RFQ3AA8.oZ7qYn(this);
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        Object obj = lx1jI.qLLw0g;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // sw8h7mi.JQAVH
    public final sw8h7mi.W7Cnq5 getSavedStateRegistry() {
        return this.mSavedStateRegistryController.aXYSYCVY();
    }

    public Object getSharedElementEnterTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        return lx1jI.uYRSwDm;
    }

    public Object getSharedElementReturnTransition() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return null;
        }
        Object obj = lx1jI.yxejkub;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        Lx1jI lx1jI = this.mAnimationInfo;
        return (lx1jI == null || (arrayList = lx1jI.oZ7qYn) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        Lx1jI lx1jI = this.mAnimationInfo;
        return (lx1jI == null || (arrayList = lx1jI.rjljd6i) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return ngYtJ1cC(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        djvjw.RFQ3AA8.rjljd6i(this);
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public androidx.lifecycle.RkdvoZ getViewLifecycleOwner() {
        CWlPQz9u cWlPQz9u = this.mViewLifecycleOwner;
        if (cWlPQz9u != null) {
            return cWlPQz9u;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner for " + this + " when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public androidx.lifecycle.ZKBAd getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.VaiTyLF
    public PNhZ1c getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (a3NdtE() != androidx.lifecycle.VI3TfJlk.AAnYcst.INITIALIZED.ordinal()) {
            return this.mFragmentManager.rD35B(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        yfybksym();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new EY5bX();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager != null && fragmentManager.rxiMtKDl(this.mParentFragment);
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager == null || fragmentManager.jQ1un5PA(this.mParentFragment);
    }

    public boolean isPostponed() {
        Lx1jI lx1jI = this.mAnimationInfo;
        if (lx1jI == null) {
            return false;
        }
        return lx1jI.bsO5Vo;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.ixFdeR();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public final by9d0b1.AAnYcst loUCr(bvyou.MY3jR mY3jR, cep38wc.MY3jR mY3jR2, by9d0b1.MY3jR mY3jR3) {
        if (this.mState <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            ut8kMkOs(new JQAVH(mY3jR2, atomicReference, mY3jR, mY3jR3));
            return new MY3jR(atomicReference, mY3jR);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    public final Fragment ngYtJ1cC(boolean z10) {
        String str;
        if (z10) {
            djvjw.RFQ3AA8.zPJpxWz(this);
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return fragmentManager.e13FQ6(str);
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.bYzRfh();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (FragmentManager.sxIF4R1(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        XR9Xco xR9Xco = this.mHost;
        Activity activityIvfTYNl = xR9Xco == null ? null : xR9Xco.ivfTYNl();
        if (activityIvfTYNl != null) {
            this.mCalled = false;
            onAttach(activityIvfTYNl);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        if (this.mChildFragmentManager.pjLCAo(1)) {
            return;
        }
        this.mChildFragmentManager.ceTXybVl();
    }

    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        XR9Xco xR9Xco = this.mHost;
        Activity activityIvfTYNl = xR9Xco == null ? null : xR9Xco.ivfTYNl();
        if (activityIvfTYNl != null) {
            this.mCalled = false;
            onInflate(activityIvfTYNl, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.bYzRfh();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            rnrPz2FW();
            this.mChildFragmentManager.gA0EO();
        } else {
            throw new AL02fFI("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public void performAttach() {
        Iterator<VVpVRy> it2 = this.mOnPreAttachedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().eszJ2B0a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.rJCQt16(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.osx7Pl0E());
        if (this.mCalled) {
            this.mFragmentManager.aNB31q(this);
            this.mChildFragmentManager.fk0tr();
        } else {
            throw new AL02fFI("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.egsKh(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.bYzRfh();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.eszJ2B0a(new W7Cnq5());
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE);
            return;
        }
        throw new AL02fFI("Fragment " + this + " did not call through to super.onCreate()");
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return this.mChildFragmentManager.d3penA(menu, menuInflater) | z10;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.bYzRfh();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new CWlPQz9u(this, getViewModelStore(), new Runnable() { // from class: androidx.fragment.app.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.hbAvDA5(this.njNibPNp);
            }
        });
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.eLbhX59K()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.aXYSYCVY();
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(this.mView);
            toString();
        }
        ROakya.aXYSYCVY(this.mView, this.mViewLifecycleOwner);
        CPitRVD.aXYSYCVY(this.mView, this.mViewLifecycleOwner);
        sw8h7mi.SFMiYa.aXYSYCVY(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.f4bPf();
        this.mLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        throw new AL02fFI("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public void performDestroyView() {
        this.mChildFragmentManager.myMyVU();
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED)) {
            this.mViewLifecycleOwner.eszJ2B0a(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            androidx.loader.app.MY3jR.aXYSYCVY(this).ivfTYNl();
            this.mPerformedCreateView = false;
        } else {
            throw new AL02fFI("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            if (this.mChildFragmentManager.tV9jQB5()) {
                return;
            }
            this.mChildFragmentManager.f4bPf();
            this.mChildFragmentManager = new EY5bX();
            return;
        }
        throw new AL02fFI("Fragment " + this + " did not call through to super.onDetach()");
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.sVizei(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m7KrVcu(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.hOK23P5();
        if (this.mView != null) {
            this.mViewLifecycleOwner.eszJ2B0a(androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE);
        }
        this.mLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        throw new AL02fFI("Fragment " + this + " did not call through to super.onPause()");
    }

    public void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return this.mChildFragmentManager.gOqrBax(menu) | z10;
    }

    public void performPrimaryNavigationFragmentChanged() {
        boolean zK85yoboL = this.mFragmentManager.k85yoboL(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zK85yoboL) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zK85yoboL);
            onPrimaryNavigationFragmentChanged(zK85yoboL);
            this.mChildFragmentManager.bzHsCEa();
        }
    }

    public void performResume() {
        this.mChildFragmentManager.bYzRfh();
        this.mChildFragmentManager.oFBLnx7(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new AL02fFI("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.PGzD6265 pGzD6265 = this.mLifecycleRegistry;
        androidx.lifecycle.VI3TfJlk.MY3jR mY3jR = androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME;
        pGzD6265.rjljd6i(mY3jR);
        if (this.mView != null) {
            this.mViewLifecycleOwner.eszJ2B0a(mY3jR);
        }
        this.mChildFragmentManager.jNLC3lHE();
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.bYzRfh();
        this.mChildFragmentManager.oFBLnx7(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new AL02fFI("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.PGzD6265 pGzD6265 = this.mLifecycleRegistry;
        androidx.lifecycle.VI3TfJlk.MY3jR mY3jR = androidx.lifecycle.VI3TfJlk.MY3jR.ON_START;
        pGzD6265.rjljd6i(mY3jR);
        if (this.mView != null) {
            this.mViewLifecycleOwner.eszJ2B0a(mY3jR);
        }
        this.mChildFragmentManager.kOOHmYh();
    }

    public void performStop() {
        this.mChildFragmentManager.akPTh9t();
        if (this.mView != null) {
            this.mViewLifecycleOwner.eszJ2B0a(androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP);
        }
        this.mLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        throw new AL02fFI("Fragment " + this + " did not call through to super.onStop()");
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.oqgjooY();
    }

    public void postponeEnterTransition() {
        qH1ZRC().bsO5Vo = true;
    }

    public final Lx1jI qH1ZRC() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new Lx1jI();
        }
        return this.mAnimationInfo;
    }

    public final <I, O> by9d0b1.AAnYcst registerForActivityResult(bvyou.MY3jR mY3jR, by9d0b1.MY3jR mY3jR2) {
        return loUCr(mY3jR, new GU39Hcg(), mY3jR2);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i10) {
        if (this.mHost != null) {
            getParentFragmentManager().yeAakhkZ(this, strArr, i10);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Deprecated
    public final FragmentManager requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.iH2Sq1o7(bundle);
        this.mChildFragmentManager.ceTXybVl();
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            if (this.mView != null) {
                this.mViewLifecycleOwner.eszJ2B0a(androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE);
            }
        } else {
            throw new AL02fFI("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public final void rnrPz2FW() {
        if (FragmentManager.sxIF4R1(3)) {
            toString();
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        qH1ZRC().rJCQt16 = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        qH1ZRC().mTWLV = Boolean.valueOf(z10);
    }

    public void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        qH1ZRC().eLbhX59K = i10;
        qH1ZRC().zDWsfFRp = i11;
        qH1ZRC().ivfTYNl = i12;
        qH1ZRC().osx7Pl0E = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(ypmo8tp.ItX6BnZf itX6BnZf) {
        qH1ZRC().jAM6dcNA = itX6BnZf;
    }

    public void setEnterTransition(Object obj) {
        qH1ZRC().zPJpxWz = obj;
    }

    public void setExitSharedElementCallback(ypmo8tp.ItX6BnZf itX6BnZf) {
        qH1ZRC().rtsRj = itX6BnZf;
    }

    public void setExitTransition(Object obj) {
        qH1ZRC().q1ORKN = obj;
    }

    public void setFocusedView(View view) {
        qH1ZRC().n84TFkA9 = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mTWLV();
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (savedState == null || (bundle = savedState.njNibPNp) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.mTWLV();
            }
        }
    }

    public void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        qH1ZRC();
        this.mAnimationInfo.dUI84 = i10;
    }

    public void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        qH1ZRC().aXYSYCVY = z10;
    }

    public void setPostOnViewCreatedAlpha(float f10) {
        qH1ZRC().oyaOvpOs = f10;
    }

    public void setReenterTransition(Object obj) {
        qH1ZRC().uTIfLNK0 = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        djvjw.RFQ3AA8.qLLw0g(this);
        this.mRetainInstance = z10;
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            fragmentManager.yxejkub(this);
        } else {
            fragmentManager.tLvuDX9(this);
        }
    }

    public void setReturnTransition(Object obj) {
        qH1ZRC().qLLw0g = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        qH1ZRC().uYRSwDm = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        qH1ZRC();
        Lx1jI lx1jI = this.mAnimationInfo;
        lx1jI.oZ7qYn = arrayList;
        lx1jI.rjljd6i = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        qH1ZRC().yxejkub = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i10) {
        if (fragment != null) {
            djvjw.RFQ3AA8.q1ORKN(this, fragment, i10);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        FragmentManager fragmentManager2 = fragment != null ? fragment.mFragmentManager : null;
        if (fragmentManager != null && fragmentManager2 != null && fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException("Fragment " + fragment + " must share the same FragmentManager to be set as a target fragment");
        }
        for (Fragment fragmentNgYtJ1cC = fragment; fragmentNgYtJ1cC != null; fragmentNgYtJ1cC = fragmentNgYtJ1cC.ngYtJ1cC(false)) {
            if (fragmentNgYtJ1cC.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        djvjw.RFQ3AA8.uTIfLNK0(this, z10);
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            FragmentManager fragmentManager = this.mFragmentManager;
            fragmentManager.e0iijGfH(fragmentManager.wtGiK9b(this));
        }
        this.mUserVisibleHint = z10;
        this.mDeferStart = this.mState < 5 && !z10;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        XR9Xco xR9Xco = this.mHost;
        if (xR9Xco != null) {
            return xR9Xco.uTIfLNK0(str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (FragmentManager.sxIF4R1(2)) {
            toString();
            Objects.toString(intentSender);
            Objects.toString(intent);
            Objects.toString(bundle);
        }
        getParentFragmentManager().wzitIAJ8(this, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !qH1ZRC().bsO5Vo) {
            return;
        }
        if (this.mHost == null) {
            qH1ZRC().bsO5Vo = false;
        } else if (Looper.myLooper() != this.mHost.oZ7qYn().getLooper()) {
            this.mHost.oZ7qYn().postAtFrontOfQueue(new LNd998w());
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public final void ut8kMkOs(VVpVRy vVpVRy) {
        if (this.mState >= 0) {
            vVpVRy.eszJ2B0a();
        } else {
            this.mOnPreAttachedListeners.add(vVpVRy);
        }
    }

    public final void yfybksym() {
        this.mLifecycleRegistry = new androidx.lifecycle.PGzD6265(this);
        this.mSavedStateRegistryController = sw8h7mi.HicDZW.eszJ2B0a(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        ut8kMkOs(this.mSavedStateAttachListener);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public final Bundle njNibPNp;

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

        public SavedState(Bundle bundle) {
            this.njNibPNp = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeBundle(this.njNibPNp);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.njNibPNp = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) Jg4Z0Io9.zDWsfFRp(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.setArguments(bundle);
            return fragment;
        } catch (IllegalAccessException e10) {
            throw new Bv3FS("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new Bv3FS("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new Bv3FS("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new Bv3FS("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final void postponeEnterTransition(long j10, TimeUnit timeUnit) {
        qH1ZRC().bsO5Vo = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            this.mPostponedHandler = fragmentManager.gGesuy64().oZ7qYn();
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    public final <I, O> by9d0b1.AAnYcst registerForActivityResult(bvyou.MY3jR mY3jR, by9d0b1.LNd998w lNd998w, by9d0b1.MY3jR mY3jR2) {
        return loUCr(mY3jR, new HicDZW(lNd998w), mY3jR2);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        XR9Xco xR9Xco = this.mHost;
        if (xR9Xco != null) {
            xR9Xco.uYRSwDm(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        if (this.mHost != null) {
            getParentFragmentManager().nCkWf(this, intent, i10, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        XR9Xco xR9Xco = this.mHost;
        if (xR9Xco != null) {
            LayoutInflater layoutInflaterQLLw0g = xR9Xco.qLLw0g();
            androidx.core.view.Jg4Z0Io9.eszJ2B0a(layoutInflaterQLLw0g, this.mChildFragmentManager.jwHWK());
            return layoutInflaterQLLw0g;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public Fragment(int i10) {
        this();
        this.mContentLayoutId = i10;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public void onHiddenChanged(boolean z10) {
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }
}
