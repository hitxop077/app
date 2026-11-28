package androidx.databinding;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.Jg4Z0Io9;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk extends androidx.databinding.MY3jR implements qxqs40.MY3jR {
    private static final int BINDING_NUMBER_START = 8;
    public static final String BINDING_TAG_PREFIX = "binding_";
    private static final int HALTED = 2;
    private static final int REBIND = 1;
    private static final int REBOUND = 3;
    protected final androidx.databinding.XbU7b mBindingComponent;
    private Choreographer mChoreographer;
    private VI3TfJlk mContainingBinding;
    private final Choreographer.FrameCallback mFrameCallback;
    private boolean mInLiveDataRegisterObserver;
    protected boolean mInStateFlowRegisterObserver;
    private boolean mIsExecutingPendingBindings;
    private RkdvoZ mLifecycleOwner;
    private NUIvmoc[] mLocalFieldObservers;
    private Lx1jI mOnStartListener;
    private boolean mPendingRebind;
    private androidx.databinding.RFQ3AA8 mRebindCallbacks;
    private boolean mRebindHalted;
    private final Runnable mRebindRunnable;
    private final View mRoot;
    private Handler mUIThreadHandler;
    static int SDK_INT = Build.VERSION.SDK_INT;
    private static final boolean USE_CHOREOGRAPHER = true;
    private static final androidx.databinding.LNd998w CREATE_PROPERTY_LISTENER = new MY3jR();
    private static final androidx.databinding.LNd998w CREATE_LIST_LISTENER = new AAnYcst();
    private static final androidx.databinding.LNd998w CREATE_MAP_LISTENER = new RFQ3AA8();
    private static final androidx.databinding.LNd998w CREATE_LIVE_DATA_LISTENER = new LNd998w();
    private static final androidx.databinding.RFQ3AA8.MY3jR REBIND_NOTIFIER = new N1vNRFSd();
    private static final ReferenceQueue<VI3TfJlk> sReferenceQueue = new ReferenceQueue<>();
    private static final View.OnAttachStateChangeListener ROOT_REATTACHED_LISTENER = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements androidx.databinding.LNd998w {
        @Override // androidx.databinding.LNd998w
        public NUIvmoc eszJ2B0a(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            return new VVpVRy(vI3TfJlk, i10, referenceQueue).ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class Bv3FS extends androidx.databinding.HicDZW.MY3jR implements androidx.databinding.GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements Choreographer.FrameCallback {
        public GU39Hcg() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            VI3TfJlk.this.mRebindRunnable.run();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW {
        public final int[][] aXYSYCVY;
        public final int[][] eLbhX59K;
        public final String[][] eszJ2B0a;

        public HicDZW(int i10) {
            this.eszJ2B0a = new String[i10][];
            this.aXYSYCVY = new int[i10][];
            this.eLbhX59K = new int[i10][];
        }

        public void eszJ2B0a(int i10, String[] strArr, int[] iArr, int[] iArr2) {
            this.eszJ2B0a[i10] = strArr;
            this.aXYSYCVY[i10] = iArr;
            this.eLbhX59K[i10] = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH implements RNKsLmd, androidx.databinding.VVpVRy {
        public final NUIvmoc njNibPNp;
        public WeakReference vo5p9AUA = null;

        public JQAVH(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            this.njNibPNp = new NUIvmoc(vI3TfJlk, i10, this, referenceQueue);
        }

        private RkdvoZ ivfTYNl() {
            WeakReference weakReference = this.vo5p9AUA;
            if (weakReference == null) {
                return null;
            }
            return (RkdvoZ) weakReference.get();
        }

        @Override // androidx.databinding.VVpVRy
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(ZKBAd zKBAd) {
            zKBAd.removeObserver(this);
        }

        @Override // androidx.databinding.VVpVRy
        public void eszJ2B0a(RkdvoZ rkdvoZ) {
            RkdvoZ rkdvoZIvfTYNl = ivfTYNl();
            ZKBAd zKBAd = (ZKBAd) this.njNibPNp.aXYSYCVY();
            if (zKBAd != null) {
                if (rkdvoZIvfTYNl != null) {
                    zKBAd.removeObserver(this);
                }
                if (rkdvoZ != null) {
                    zKBAd.observe(rkdvoZ, this);
                }
            }
            if (rkdvoZ != null) {
                this.vo5p9AUA = new WeakReference(rkdvoZ);
            }
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object obj) {
            VI3TfJlk vI3TfJlkEszJ2B0a = this.njNibPNp.eszJ2B0a();
            if (vI3TfJlkEszJ2B0a != null) {
                NUIvmoc nUIvmoc = this.njNibPNp;
                vI3TfJlkEszJ2B0a.handleFieldChange(nUIvmoc.aXYSYCVY, nUIvmoc.aXYSYCVY(), 0);
            }
        }

        public NUIvmoc osx7Pl0E() {
            return this.njNibPNp;
        }

        @Override // androidx.databinding.VVpVRy
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eLbhX59K(ZKBAd zKBAd) {
            RkdvoZ rkdvoZIvfTYNl = ivfTYNl();
            if (rkdvoZIvfTYNl != null) {
                zKBAd.observe(rkdvoZIvfTYNl, this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements androidx.databinding.LNd998w {
        @Override // androidx.databinding.LNd998w
        public NUIvmoc eszJ2B0a(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            return new JQAVH(vI3TfJlk, i10, referenceQueue).osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI implements LksRT6 {
        public final WeakReference njNibPNp;

        public /* synthetic */ Lx1jI(VI3TfJlk vI3TfJlk, MY3jR mY3jR) {
            this(vI3TfJlk);
        }

        @I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_START)
        public void onStart() {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) this.njNibPNp.get();
            if (vI3TfJlk != null) {
                vI3TfJlk.executePendingBindings();
            }
        }

        public Lx1jI(VI3TfJlk vI3TfJlk) {
            this.njNibPNp = new WeakReference(vI3TfJlk);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.databinding.LNd998w {
        @Override // androidx.databinding.LNd998w
        public NUIvmoc eszJ2B0a(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            return new U080F(vI3TfJlk, i10, referenceQueue).ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends androidx.databinding.RFQ3AA8.MY3jR {
        public void aXYSYCVY(androidx.databinding.SFMiYa sFMiYa, VI3TfJlk vI3TfJlk, int i10, Void r10) {
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                throw null;
            }
        }

        @Override // androidx.databinding.RFQ3AA8.MY3jR
        public /* bridge */ /* synthetic */ void eszJ2B0a(Object obj, Object obj2, int i10, Object obj3) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            aXYSYCVY(null, (VI3TfJlk) obj2, i10, (Void) obj3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements androidx.databinding.LNd998w {
        @Override // androidx.databinding.LNd998w
        public NUIvmoc eszJ2B0a(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            return new SFMiYa(vI3TfJlk, i10, referenceQueue).ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements Runnable {
        public W7Cnq5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                VI3TfJlk.this.mPendingRebind = false;
            }
            VI3TfJlk.oZ7qYn();
            if (VI3TfJlk.this.mRoot.isAttachedToWindow()) {
                VI3TfJlk.this.executePendingBindings();
            } else {
                VI3TfJlk.this.mRoot.removeOnAttachStateChangeListener(VI3TfJlk.ROOT_REATTACHED_LISTENER);
                VI3TfJlk.this.mRoot.addOnAttachStateChangeListener(VI3TfJlk.ROOT_REATTACHED_LISTENER);
            }
        }
    }

    public VI3TfJlk(androidx.databinding.XbU7b xbU7b, View view, int i10) {
        this.mRebindRunnable = new W7Cnq5();
        this.mPendingRebind = false;
        this.mRebindHalted = false;
        this.mLocalFieldObservers = new NUIvmoc[i10];
        this.mRoot = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (USE_CHOREOGRAPHER) {
            this.mChoreographer = Choreographer.getInstance();
            this.mFrameCallback = new GU39Hcg();
        } else {
            this.mFrameCallback = null;
            this.mUIThreadHandler = new Handler(Looper.myLooper());
        }
    }

    public static VI3TfJlk bind(Object obj, View view, int i10) {
        eszJ2B0a(obj);
        return androidx.databinding.W7Cnq5.eLbhX59K(null, view, i10);
    }

    public static int dUI84(String str, int i10) {
        int length = str.length();
        int iCharAt = 0;
        while (i10 < length) {
            iCharAt = (iCharAt * 10) + (str.charAt(i10) - '0');
            i10++;
        }
        return iCharAt;
    }

    public static int eLbhX59K(String str, int i10, HicDZW hicDZW, int i11) {
        CharSequence charSequenceSubSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = hicDZW.eszJ2B0a[i11];
        int length = strArr.length;
        while (i10 < length) {
            if (TextUtils.equals(charSequenceSubSequence, strArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static androidx.databinding.XbU7b eszJ2B0a(Object obj) {
        if (obj == null) {
            return null;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    public static void executeBindingsOn(VI3TfJlk vI3TfJlk) {
        vI3TfJlk.aXYSYCVY();
    }

    public static VI3TfJlk getBinding(View view) {
        if (view != null) {
            return (VI3TfJlk) view.getTag(agsv7w4.MY3jR.dataBinding);
        }
        return null;
    }

    public static int getBuildSdkInt() {
        return SDK_INT;
    }

    public static int getColorFromResource(View view, int i10) {
        return view.getContext().getColor(i10);
    }

    public static ColorStateList getColorStateListFromResource(View view, int i10) {
        return view.getContext().getColorStateList(i10);
    }

    public static Drawable getDrawableFromResource(View view, int i10) {
        return view.getContext().getDrawable(i10);
    }

    public static <K, T> T getFrom(Map<K, T> map, K k10) {
        if (map == null) {
            return null;
        }
        return map.get(k10);
    }

    public static <T> T getFromArray(T[] tArr, int i10) {
        if (tArr == null || i10 < 0 || i10 >= tArr.length) {
            return null;
        }
        return tArr[i10];
    }

    public static <T> T getFromList(List<T> list, int i10) {
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static <T extends VI3TfJlk> T inflateInternal(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, Object obj) {
        eszJ2B0a(obj);
        return (T) androidx.databinding.W7Cnq5.rjljd6i(layoutInflater, i10, viewGroup, z10, null);
    }

    public static boolean ivfTYNl(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return false;
        }
        while (i10 < length) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public static Object[] mapBindings(androidx.databinding.XbU7b xbU7b, View view, int i10, HicDZW hicDZW, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        osx7Pl0E(xbU7b, view, objArr, hicDZW, sparseIntArray, true);
        return objArr;
    }

    public static void oZ7qYn() {
        while (true) {
            Reference<? extends VI3TfJlk> referencePoll = sReferenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof NUIvmoc) {
                ((NUIvmoc) referencePoll).ivfTYNl();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    public static void osx7Pl0E(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr, HicDZW hicDZW, SparseIntArray sparseIntArray, boolean z10) {
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int iELbhX59K;
        int id2;
        int i13;
        int iDUI84;
        boolean z14;
        HicDZW hicDZW2 = hicDZW;
        SparseIntArray sparseIntArray2 = sparseIntArray;
        if (getBinding(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z15 = true;
        if (z10 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0) {
                int i14 = iLastIndexOf + 1;
                if (ivfTYNl(str, i14)) {
                    iDUI84 = dUI84(str, i14);
                    if (objArr[iDUI84] == null) {
                        objArr[iDUI84] = view;
                    }
                    if (hicDZW2 == null) {
                        iDUI84 = -1;
                    }
                    z14 = true;
                } else {
                    iDUI84 = -1;
                    z14 = false;
                }
            } else {
                iDUI84 = -1;
                z14 = false;
            }
            boolean z16 = z14;
            i10 = iDUI84;
            z11 = z16;
        } else if (str == null || !str.startsWith(BINDING_TAG_PREFIX)) {
            i10 = -1;
            z11 = false;
        } else {
            int iDUI85 = dUI84(str, BINDING_NUMBER_START);
            if (objArr[iDUI85] == null) {
                objArr[iDUI85] = view;
            }
            if (hicDZW2 == null) {
                iDUI85 = -1;
            }
            i10 = iDUI85;
            z11 = true;
        }
        if (!z11 && (id2 = view.getId()) > 0 && sparseIntArray2 != null && (i13 = sparseIntArray2.get(id2, -1)) >= 0 && objArr[i13] == null) {
            objArr[i13] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i15 = 0;
            int i16 = 0;
            while (i15 < childCount) {
                View childAt = viewGroup.getChildAt(i15);
                if (i10 < 0 || !(childAt.getTag() instanceof String)) {
                    z12 = z15;
                    i11 = i15;
                    i12 = i16;
                    z13 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (!str2.endsWith("_0") || !str2.startsWith("layout") || str2.indexOf(47) <= 0 || (iELbhX59K = eLbhX59K(str2, i16, hicDZW2, i10)) < 0) {
                        z12 = z15;
                        i11 = i15;
                        i12 = i16;
                        z13 = false;
                    } else {
                        int i17 = iELbhX59K + 1;
                        int i18 = hicDZW2.aXYSYCVY[i10][iELbhX59K];
                        int i19 = hicDZW2.eLbhX59K[i10][iELbhX59K];
                        int iZDWsfFRp = zDWsfFRp(viewGroup, i15);
                        if (iZDWsfFRp == i15) {
                            objArr[i18] = androidx.databinding.W7Cnq5.eLbhX59K(xbU7b, childAt, i19);
                            i11 = i15;
                            z13 = z15;
                            z12 = z13;
                            i12 = i17;
                        } else {
                            int i20 = iZDWsfFRp - i15;
                            int i21 = i20 + 1;
                            View[] viewArr = new View[i21];
                            z12 = z15;
                            int i22 = 0;
                            while (i22 < i21) {
                                int i23 = i15;
                                viewArr[i22] = viewGroup.getChildAt(i23 + i22);
                                i22++;
                                i15 = i23;
                            }
                            objArr[i18] = androidx.databinding.W7Cnq5.zDWsfFRp(xbU7b, viewArr, i19);
                            i11 = i15 + i20;
                            i12 = i17;
                            z13 = z12;
                        }
                    }
                }
                if (!z13) {
                    osx7Pl0E(xbU7b, childAt, objArr, hicDZW2, sparseIntArray2, false);
                }
                i15 = i11 + 1;
                hicDZW2 = hicDZW;
                sparseIntArray2 = sparseIntArray;
                i16 = i12;
                z15 = z12;
            }
        }
    }

    public static boolean parse(String str, boolean z10) {
        return str == null ? z10 : Boolean.parseBoolean(str);
    }

    public static int safeUnbox(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static void setBindingInverseListener(VI3TfJlk vI3TfJlk, androidx.databinding.GU39Hcg gU39Hcg, Bv3FS bv3FS) {
        if (gU39Hcg == bv3FS || gU39Hcg == null) {
            return;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(gU39Hcg);
        vI3TfJlk.removeOnPropertyChangedCallback(null);
    }

    public static <T> void setTo(T[] tArr, int i10, T t10) {
        if (tArr == null || i10 < 0 || i10 >= tArr.length) {
            return;
        }
        tArr[i10] = t10;
    }

    public static int zDWsfFRp(ViewGroup viewGroup, int i10) {
        String str = (String) viewGroup.getChildAt(i10).getTag();
        String strSubstring = str.substring(0, str.length() - 1);
        int length = strSubstring.length();
        int childCount = viewGroup.getChildCount();
        for (int i11 = i10 + 1; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(strSubstring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    break;
                }
                if (ivfTYNl(str2, length)) {
                    i10 = i11;
                }
            }
        }
        return i10;
    }

    public final void aXYSYCVY() {
        if (this.mIsExecutingPendingBindings) {
            requestRebind();
            return;
        }
        if (hasPendingBindings()) {
            this.mIsExecutingPendingBindings = true;
            this.mRebindHalted = false;
            androidx.databinding.RFQ3AA8 rfq3aa8 = this.mRebindCallbacks;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this, 1, null);
                if (this.mRebindHalted) {
                    this.mRebindCallbacks.zDWsfFRp(this, 2, null);
                }
            }
            if (!this.mRebindHalted) {
                executeBindings();
                androidx.databinding.RFQ3AA8 rfq3aa9 = this.mRebindCallbacks;
                if (rfq3aa9 != null) {
                    rfq3aa9.zDWsfFRp(this, 3, null);
                }
            }
            this.mIsExecutingPendingBindings = false;
        }
    }

    public void addOnRebindCallback(androidx.databinding.SFMiYa sFMiYa) {
        if (this.mRebindCallbacks == null) {
            this.mRebindCallbacks = new androidx.databinding.RFQ3AA8(REBIND_NOTIFIER);
        }
        this.mRebindCallbacks.eszJ2B0a(sFMiYa);
    }

    public void ensureBindingComponentIsNotNull(Class<?> cls) {
        throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    public abstract void executeBindings();

    public void executePendingBindings() {
        VI3TfJlk vI3TfJlk = this.mContainingBinding;
        if (vI3TfJlk == null) {
            aXYSYCVY();
        } else {
            vI3TfJlk.executePendingBindings();
        }
    }

    public void forceExecuteBindings() {
        executeBindings();
    }

    public RkdvoZ getLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public Object getObservedField(int i10) {
        NUIvmoc nUIvmoc = this.mLocalFieldObservers[i10];
        if (nUIvmoc == null) {
            return null;
        }
        return nUIvmoc.aXYSYCVY();
    }

    @Override // qxqs40.MY3jR
    public View getRoot() {
        return this.mRoot;
    }

    public void handleFieldChange(int i10, Object obj, int i11) {
        if (this.mInLiveDataRegisterObserver || this.mInStateFlowRegisterObserver || !onFieldChange(i10, obj, i11)) {
            return;
        }
        requestRebind();
    }

    public abstract boolean hasPendingBindings();

    public abstract void invalidateAll();

    public abstract boolean onFieldChange(int i10, Object obj, int i11);

    public void registerTo(int i10, Object obj, androidx.databinding.LNd998w lNd998w) {
        if (obj == null) {
            return;
        }
        NUIvmoc nUIvmocEszJ2B0a = this.mLocalFieldObservers[i10];
        if (nUIvmocEszJ2B0a == null) {
            nUIvmocEszJ2B0a = lNd998w.eszJ2B0a(this, i10, sReferenceQueue);
            this.mLocalFieldObservers[i10] = nUIvmocEszJ2B0a;
            RkdvoZ rkdvoZ = this.mLifecycleOwner;
            if (rkdvoZ != null) {
                nUIvmocEszJ2B0a.eLbhX59K(rkdvoZ);
            }
        }
        nUIvmocEszJ2B0a.zDWsfFRp(obj);
    }

    public void removeOnRebindCallback(androidx.databinding.SFMiYa sFMiYa) {
        androidx.databinding.RFQ3AA8 rfq3aa8 = this.mRebindCallbacks;
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz(sFMiYa);
        }
    }

    public void requestRebind() {
        VI3TfJlk vI3TfJlk = this.mContainingBinding;
        if (vI3TfJlk != null) {
            vI3TfJlk.requestRebind();
            return;
        }
        RkdvoZ rkdvoZ = this.mLifecycleOwner;
        if (rkdvoZ == null || rkdvoZ.getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
            synchronized (this) {
                try {
                    if (this.mPendingRebind) {
                        return;
                    }
                    this.mPendingRebind = true;
                    if (USE_CHOREOGRAPHER) {
                        this.mChoreographer.postFrameCallback(this.mFrameCallback);
                    } else {
                        this.mUIThreadHandler.post(this.mRebindRunnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void setContainedBinding(VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk != null) {
            vI3TfJlk.mContainingBinding = this;
        }
    }

    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        boolean z10 = rkdvoZ instanceof Fragment;
        RkdvoZ rkdvoZ2 = this.mLifecycleOwner;
        if (rkdvoZ2 == rkdvoZ) {
            return;
        }
        if (rkdvoZ2 != null) {
            rkdvoZ2.getLifecycle().zDWsfFRp(this.mOnStartListener);
        }
        this.mLifecycleOwner = rkdvoZ;
        if (rkdvoZ != null) {
            if (this.mOnStartListener == null) {
                this.mOnStartListener = new Lx1jI(this, null);
            }
            rkdvoZ.getLifecycle().eszJ2B0a(this.mOnStartListener);
        }
        for (NUIvmoc nUIvmoc : this.mLocalFieldObservers) {
            if (nUIvmoc != null) {
                nUIvmoc.eLbhX59K(rkdvoZ);
            }
        }
    }

    public void setRootTag(View view) {
        view.setTag(agsv7w4.MY3jR.dataBinding, this);
    }

    public abstract boolean setVariable(int i10, Object obj);

    public void unbind() {
        for (NUIvmoc nUIvmoc : this.mLocalFieldObservers) {
            if (nUIvmoc != null) {
                nUIvmoc.ivfTYNl();
            }
        }
    }

    public boolean unregisterFrom(int i10) {
        NUIvmoc nUIvmoc = this.mLocalFieldObservers[i10];
        if (nUIvmoc != null) {
            return nUIvmoc.ivfTYNl();
        }
        return false;
    }

    public boolean updateLiveDataRegistration(int i10, ZKBAd zKBAd) {
        this.mInLiveDataRegisterObserver = true;
        try {
            return updateRegistration(i10, zKBAd, CREATE_LIVE_DATA_LISTENER);
        } finally {
            this.mInLiveDataRegisterObserver = false;
        }
    }

    public boolean updateRegistration(int i10, Object obj, androidx.databinding.LNd998w lNd998w) {
        if (obj == null) {
            return unregisterFrom(i10);
        }
        NUIvmoc nUIvmoc = this.mLocalFieldObservers[i10];
        if (nUIvmoc == null) {
            registerTo(i10, obj, lNd998w);
            return true;
        }
        if (nUIvmoc.aXYSYCVY() == obj) {
            return false;
        }
        unregisterFrom(i10);
        registerTo(i10, obj, lNd998w);
        return true;
    }

    public static byte parse(String str, byte b10) {
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b10;
        }
    }

    public static long safeUnbox(Long l10) {
        if (l10 == null) {
            return 0L;
        }
        return l10.longValue();
    }

    public void setRootTag(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(agsv7w4.MY3jR.dataBinding, this);
        }
    }

    public static boolean getFromArray(boolean[] zArr, int i10) {
        if (zArr == null || i10 < 0 || i10 >= zArr.length) {
            return false;
        }
        return zArr[i10];
    }

    public static <T> T getFromList(SparseArray<T> sparseArray, int i10) {
        if (sparseArray == null || i10 < 0) {
            return null;
        }
        return sparseArray.get(i10);
    }

    public static Object[] mapBindings(androidx.databinding.XbU7b xbU7b, View[] viewArr, int i10, HicDZW hicDZW, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        for (View view : viewArr) {
            osx7Pl0E(xbU7b, view, objArr, hicDZW, sparseIntArray, true);
        }
        return objArr;
    }

    public static short parse(String str, short s10) {
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s10;
        }
    }

    public static short safeUnbox(Short sh2) {
        if (sh2 == null) {
            return (short) 0;
        }
        return sh2.shortValue();
    }

    public static void setTo(boolean[] zArr, int i10, boolean z10) {
        if (zArr == null || i10 < 0 || i10 >= zArr.length) {
            return;
        }
        zArr[i10] = z10;
    }

    public static <T> T getFromList(LongSparseArray<T> longSparseArray, int i10) {
        if (longSparseArray == null || i10 < 0) {
            return null;
        }
        return longSparseArray.get(i10);
    }

    public static int parse(String str, int i10) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public static byte safeUnbox(Byte b10) {
        if (b10 == null) {
            return (byte) 0;
        }
        return b10.byteValue();
    }

    public static byte getFromArray(byte[] bArr, int i10) {
        if (bArr == null || i10 < 0 || i10 >= bArr.length) {
            return (byte) 0;
        }
        return bArr[i10];
    }

    public static <T> T getFromList(Jg4Z0Io9 jg4Z0Io9, int i10) {
        if (jg4Z0Io9 == null || i10 < 0) {
            return null;
        }
        return (T) jg4Z0Io9.zDWsfFRp(i10);
    }

    public static long parse(String str, long j10) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static char safeUnbox(Character ch2) {
        if (ch2 == null) {
            return (char) 0;
        }
        return ch2.charValue();
    }

    public static void setTo(byte[] bArr, int i10, byte b10) {
        if (bArr == null || i10 < 0 || i10 >= bArr.length) {
            return;
        }
        bArr[i10] = b10;
    }

    public static boolean getFromList(SparseBooleanArray sparseBooleanArray, int i10) {
        if (sparseBooleanArray == null || i10 < 0) {
            return false;
        }
        return sparseBooleanArray.get(i10);
    }

    public static float parse(String str, float f10) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f10;
        }
    }

    public static double safeUnbox(Double d10) {
        if (d10 == null) {
            return 0.0d;
        }
        return d10.doubleValue();
    }

    public static short getFromArray(short[] sArr, int i10) {
        if (sArr == null || i10 < 0 || i10 >= sArr.length) {
            return (short) 0;
        }
        return sArr[i10];
    }

    public static int getFromList(SparseIntArray sparseIntArray, int i10) {
        if (sparseIntArray == null || i10 < 0) {
            return 0;
        }
        return sparseIntArray.get(i10);
    }

    public static double parse(String str, double d10) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d10;
        }
    }

    public static float safeUnbox(Float f10) {
        if (f10 == null) {
            return 0.0f;
        }
        return f10.floatValue();
    }

    public static void setTo(short[] sArr, int i10, short s10) {
        if (sArr == null || i10 < 0 || i10 >= sArr.length) {
            return;
        }
        sArr[i10] = s10;
    }

    public boolean updateRegistration(int i10, androidx.databinding.HicDZW hicDZW) {
        return updateRegistration(i10, hicDZW, CREATE_PROPERTY_LISTENER);
    }

    public static long getFromList(SparseLongArray sparseLongArray, int i10) {
        if (sparseLongArray == null || i10 < 0) {
            return 0L;
        }
        return sparseLongArray.get(i10);
    }

    public static char parse(String str, char c10) {
        return (str == null || str.isEmpty()) ? c10 : str.charAt(0);
    }

    public static boolean safeUnbox(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean updateRegistration(int i10, androidx.databinding.Lx1jI lx1jI) {
        return updateRegistration(i10, lx1jI, CREATE_LIST_LISTENER);
    }

    public static char getFromArray(char[] cArr, int i10) {
        if (cArr == null || i10 < 0 || i10 >= cArr.length) {
            return (char) 0;
        }
        return cArr[i10];
    }

    public static void setTo(char[] cArr, int i10, char c10) {
        if (cArr == null || i10 < 0 || i10 >= cArr.length) {
            return;
        }
        cArr[i10] = c10;
    }

    public boolean updateRegistration(int i10, androidx.databinding.Bv3FS bv3FS) {
        return updateRegistration(i10, bv3FS, CREATE_MAP_LISTENER);
    }

    public static int getFromArray(int[] iArr, int i10) {
        if (iArr == null || i10 < 0 || i10 >= iArr.length) {
            return 0;
        }
        return iArr[i10];
    }

    public static void setTo(int[] iArr, int i10, int i11) {
        if (iArr == null || i10 < 0 || i10 >= iArr.length) {
            return;
        }
        iArr[i10] = i11;
    }

    public static long getFromArray(long[] jArr, int i10) {
        if (jArr == null || i10 < 0 || i10 >= jArr.length) {
            return 0L;
        }
        return jArr[i10];
    }

    public static void setTo(long[] jArr, int i10, long j10) {
        if (jArr == null || i10 < 0 || i10 >= jArr.length) {
            return;
        }
        jArr[i10] = j10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(Object obj, View view, int i10) {
        this((androidx.databinding.XbU7b) null, view, i10);
        eszJ2B0a(obj);
    }

    public static float getFromArray(float[] fArr, int i10) {
        if (fArr == null || i10 < 0 || i10 >= fArr.length) {
            return 0.0f;
        }
        return fArr[i10];
    }

    public static void setTo(float[] fArr, int i10, float f10) {
        if (fArr == null || i10 < 0 || i10 >= fArr.length) {
            return;
        }
        fArr[i10] = f10;
    }

    public static double getFromArray(double[] dArr, int i10) {
        if (dArr == null || i10 < 0 || i10 >= dArr.length) {
            return 0.0d;
        }
        return dArr[i10];
    }

    public static void setTo(double[] dArr, int i10, double d10) {
        if (dArr == null || i10 < 0 || i10 >= dArr.length) {
            return;
        }
        dArr[i10] = d10;
    }

    public static <T> void setTo(List<T> list, int i10, T t10) {
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return;
        }
        list.set(i10, t10);
    }

    public static <T> void setTo(SparseArray<T> sparseArray, int i10, T t10) {
        if (sparseArray == null || i10 < 0 || i10 >= sparseArray.size()) {
            return;
        }
        sparseArray.put(i10, t10);
    }

    public static <T> void setTo(LongSparseArray<T> longSparseArray, int i10, T t10) {
        if (longSparseArray == null || i10 < 0 || i10 >= longSparseArray.size()) {
            return;
        }
        longSparseArray.put(i10, t10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SFMiYa extends androidx.databinding.Bv3FS.MY3jR implements androidx.databinding.VVpVRy {
        public final NUIvmoc njNibPNp;

        public SFMiYa(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            this.njNibPNp = new NUIvmoc(vI3TfJlk, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.VVpVRy
        public /* bridge */ /* synthetic */ void aXYSYCVY(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            osx7Pl0E(null);
        }

        @Override // androidx.databinding.VVpVRy
        public /* bridge */ /* synthetic */ void eLbhX59K(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            zDWsfFRp(null);
        }

        public NUIvmoc ivfTYNl() {
            return this.njNibPNp;
        }

        public void osx7Pl0E(androidx.databinding.Bv3FS bv3FS) {
            bv3FS.ivfTYNl(this);
        }

        public void zDWsfFRp(androidx.databinding.Bv3FS bv3FS) {
            bv3FS.eLbhX59K(this);
        }

        @Override // androidx.databinding.VVpVRy
        public void eszJ2B0a(RkdvoZ rkdvoZ) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class VVpVRy extends androidx.databinding.Lx1jI.MY3jR implements androidx.databinding.VVpVRy {
        public final NUIvmoc njNibPNp;

        public VVpVRy(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            this.njNibPNp = new NUIvmoc(vI3TfJlk, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.VVpVRy
        public /* bridge */ /* synthetic */ void aXYSYCVY(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            osx7Pl0E(null);
        }

        @Override // androidx.databinding.VVpVRy
        public /* bridge */ /* synthetic */ void eLbhX59K(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            zDWsfFRp(null);
        }

        public NUIvmoc ivfTYNl() {
            return this.njNibPNp;
        }

        public void osx7Pl0E(androidx.databinding.Lx1jI lx1jI) {
            lx1jI.tF6en9aP(this);
        }

        public void zDWsfFRp(androidx.databinding.Lx1jI lx1jI) {
            lx1jI.bYzRfh(this);
        }

        @Override // androidx.databinding.VVpVRy
        public void eszJ2B0a(RkdvoZ rkdvoZ) {
        }
    }

    public static <T> void setTo(Jg4Z0Io9 jg4Z0Io9, int i10, T t10) {
        if (jg4Z0Io9 == null || i10 < 0 || i10 >= jg4Z0Io9.mTWLV()) {
            return;
        }
        jg4Z0Io9.rjljd6i(i10, t10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F extends androidx.databinding.HicDZW.MY3jR implements androidx.databinding.VVpVRy {
        public final NUIvmoc njNibPNp;

        public U080F(VI3TfJlk vI3TfJlk, int i10, ReferenceQueue referenceQueue) {
            this.njNibPNp = new NUIvmoc(vI3TfJlk, i10, this, referenceQueue);
        }

        public NUIvmoc ivfTYNl() {
            return this.njNibPNp;
        }

        @Override // androidx.databinding.HicDZW.MY3jR
        public void onPropertyChanged(androidx.databinding.HicDZW hicDZW, int i10) {
            VI3TfJlk vI3TfJlkEszJ2B0a = this.njNibPNp.eszJ2B0a();
            if (vI3TfJlkEszJ2B0a != null && ((androidx.databinding.HicDZW) this.njNibPNp.aXYSYCVY()) == hicDZW) {
                vI3TfJlkEszJ2B0a.handleFieldChange(this.njNibPNp.aXYSYCVY, hicDZW, i10);
            }
        }

        @Override // androidx.databinding.VVpVRy
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(androidx.databinding.HicDZW hicDZW) {
            hicDZW.removeOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.VVpVRy
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eLbhX59K(androidx.databinding.HicDZW hicDZW) {
            hicDZW.addOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.VVpVRy
        public void eszJ2B0a(RkdvoZ rkdvoZ) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            VI3TfJlk.getBinding(view).mRebindRunnable.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static void setTo(SparseBooleanArray sparseBooleanArray, int i10, boolean z10) {
        if (sparseBooleanArray == null || i10 < 0 || i10 >= sparseBooleanArray.size()) {
            return;
        }
        sparseBooleanArray.put(i10, z10);
    }

    public static void setTo(SparseIntArray sparseIntArray, int i10, int i11) {
        if (sparseIntArray == null || i10 < 0 || i10 >= sparseIntArray.size()) {
            return;
        }
        sparseIntArray.put(i10, i11);
    }

    public static void setTo(SparseLongArray sparseLongArray, int i10, long j10) {
        if (sparseLongArray == null || i10 < 0 || i10 >= sparseLongArray.size()) {
            return;
        }
        sparseLongArray.put(i10, j10);
    }

    public static <K, T> void setTo(Map<K, T> map, K k10, T t10) {
        if (map == null) {
            return;
        }
        map.put(k10, t10);
    }
}
