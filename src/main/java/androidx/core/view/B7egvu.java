package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class B7egvu {
    public static Field aXYSYCVY = null;
    public static boolean eLbhX59K = false;
    public static WeakHashMap eszJ2B0a;
    public static final int[] zDWsfFRp = {qojn7z.RFQ3AA8.accessibility_custom_action_0, qojn7z.RFQ3AA8.accessibility_custom_action_1, qojn7z.RFQ3AA8.accessibility_custom_action_2, qojn7z.RFQ3AA8.accessibility_custom_action_3, qojn7z.RFQ3AA8.accessibility_custom_action_4, qojn7z.RFQ3AA8.accessibility_custom_action_5, qojn7z.RFQ3AA8.accessibility_custom_action_6, qojn7z.RFQ3AA8.accessibility_custom_action_7, qojn7z.RFQ3AA8.accessibility_custom_action_8, qojn7z.RFQ3AA8.accessibility_custom_action_9, qojn7z.RFQ3AA8.accessibility_custom_action_10, qojn7z.RFQ3AA8.accessibility_custom_action_11, qojn7z.RFQ3AA8.accessibility_custom_action_12, qojn7z.RFQ3AA8.accessibility_custom_action_13, qojn7z.RFQ3AA8.accessibility_custom_action_14, qojn7z.RFQ3AA8.accessibility_custom_action_15, qojn7z.RFQ3AA8.accessibility_custom_action_16, qojn7z.RFQ3AA8.accessibility_custom_action_17, qojn7z.RFQ3AA8.accessibility_custom_action_18, qojn7z.RFQ3AA8.accessibility_custom_action_19, qojn7z.RFQ3AA8.accessibility_custom_action_20, qojn7z.RFQ3AA8.accessibility_custom_action_21, qojn7z.RFQ3AA8.accessibility_custom_action_22, qojn7z.RFQ3AA8.accessibility_custom_action_23, qojn7z.RFQ3AA8.accessibility_custom_action_24, qojn7z.RFQ3AA8.accessibility_custom_action_25, qojn7z.RFQ3AA8.accessibility_custom_action_26, qojn7z.RFQ3AA8.accessibility_custom_action_27, qojn7z.RFQ3AA8.accessibility_custom_action_28, qojn7z.RFQ3AA8.accessibility_custom_action_29, qojn7z.RFQ3AA8.accessibility_custom_action_30, qojn7z.RFQ3AA8.accessibility_custom_action_31};
    public static final UjGBKKw ivfTYNl = new UjGBKKw() { // from class: androidx.core.view.DrXCNOo9
        @Override // androidx.core.view.UjGBKKw
        public final LNd998w onReceiveContent(LNd998w lNd998w) {
            return B7egvu.eszJ2B0a(lNd998w);
        }
    };
    public static final N1vNRFSd osx7Pl0E = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends XbU7b {
        public AAnYcst(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public CharSequence eLbhX59K(View view) {
            return Bv3FS.eszJ2B0a(view);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(View view, CharSequence charSequence) {
            Bv3FS.ivfTYNl(view, charSequence);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public boolean dUI84(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS {
        public static boolean aXYSYCVY(View view) {
            return view.isAccessibilityHeading();
        }

        public static boolean eLbhX59K(View view) {
            return view.isScreenReaderFocusable();
        }

        public static CharSequence eszJ2B0a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        public static void ivfTYNl(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void osx7Pl0E(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }

        public static void zDWsfFRp(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnApplyWindowInsetsListener {
            public final /* synthetic */ View aXYSYCVY;
            public final /* synthetic */ RNKsLmd eLbhX59K;
            public HTDmd eszJ2B0a = null;

            public MY3jR(View view, RNKsLmd rNKsLmd) {
                this.aXYSYCVY = view;
                this.eLbhX59K = rNKsLmd;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                HTDmd hTDmdETQUrp = HTDmd.eTQUrp(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    GU39Hcg.eszJ2B0a(windowInsets, this.aXYSYCVY);
                    if (hTDmdETQUrp.equals(this.eszJ2B0a)) {
                        return this.eLbhX59K.onApplyWindowInsets(view, hTDmdETQUrp).eImdmIyv();
                    }
                }
                this.eszJ2B0a = hTDmdETQUrp;
                HTDmd hTDmdOnApplyWindowInsets = this.eLbhX59K.onApplyWindowInsets(view, hTDmdETQUrp);
                if (i10 >= 30) {
                    return hTDmdOnApplyWindowInsets.eImdmIyv();
                }
                B7egvu.e13FQ6(view);
                return hTDmdOnApplyWindowInsets.eImdmIyv();
            }
        }

        public static HTDmd aXYSYCVY(View view, HTDmd hTDmd, Rect rect) {
            WindowInsets windowInsetsEImdmIyv = hTDmd.eImdmIyv();
            if (windowInsetsEImdmIyv != null) {
                return HTDmd.eTQUrp(view.computeSystemWindowInsets(windowInsetsEImdmIyv, rect), view);
            }
            rect.setEmpty();
            return hTDmd;
        }

        public static float dUI84(View view) {
            return view.getTranslationZ();
        }

        public static ColorStateList eLbhX59K(View view) {
            return view.getBackgroundTintList();
        }

        public static void eszJ2B0a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(qojn7z.RFQ3AA8.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static float ivfTYNl(View view) {
            return view.getElevation();
        }

        public static void jAM6dcNA(View view) {
            view.stopNestedScroll();
        }

        public static void mTWLV(View view, float f10) {
            view.setTranslationZ(f10);
        }

        public static float oZ7qYn(View view) {
            return view.getZ();
        }

        public static String osx7Pl0E(View view) {
            return view.getTransitionName();
        }

        public static void q1ORKN(View view, float f10) {
            view.setElevation(f10);
        }

        public static void qLLw0g(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        public static void rJCQt16(View view, float f10) {
            view.setZ(f10);
        }

        public static boolean rjljd6i(View view) {
            return view.isNestedScrollingEnabled();
        }

        public static void uTIfLNK0(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        public static void uYRSwDm(View view, RNKsLmd rNKsLmd) {
            MY3jR mY3jR = rNKsLmd != null ? new MY3jR(view, rNKsLmd) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(qojn7z.RFQ3AA8.tag_on_apply_window_listener, mY3jR);
            }
            if (view.getTag(qojn7z.RFQ3AA8.tag_compat_insets_dispatch) != null) {
                return;
            }
            if (mY3jR != null) {
                view.setOnApplyWindowInsetsListener(mY3jR);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(qojn7z.RFQ3AA8.tag_window_insets_animation_callback));
            }
        }

        public static void yxejkub(View view, String str) {
            view.setTransitionName(str);
        }

        public static PorterDuff.Mode zDWsfFRp(View view) {
            return view.getBackgroundTintMode();
        }

        public static void zPJpxWz(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW {
        public static void aXYSYCVY(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }

        public static HTDmd eszJ2B0a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            HTDmd hTDmdMK94T = HTDmd.mK94T(rootWindowInsets);
            hTDmdMK94T.bsO5Vo(hTDmdMK94T);
            hTDmdMK94T.zDWsfFRp(view.getRootView());
            return hTDmdMK94T;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class JQAVH {
        public static void eszJ2B0a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends XbU7b {
        public LNd998w(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public Boolean eLbhX59K(View view) {
            return Boolean.valueOf(Bv3FS.aXYSYCVY(view));
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(View view, Boolean bool) {
            Bv3FS.zDWsfFRp(view, bool.booleanValue());
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public boolean dUI84(Boolean bool, Boolean bool2) {
            return !eszJ2B0a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI {
        public static void aXYSYCVY(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        public static int eszJ2B0a(View view) {
            return view.getImportantForAutofill();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends XbU7b {
        public MY3jR(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public Boolean eLbhX59K(View view) {
            return Boolean.valueOf(Bv3FS.eLbhX59K(view));
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(View view, Boolean bool) {
            Bv3FS.osx7Pl0E(view, bool.booleanValue());
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public boolean dUI84(Boolean bool, Boolean bool2) {
            return !eszJ2B0a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends XbU7b {
        public RFQ3AA8(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public CharSequence eLbhX59K(View view) {
            return SFMiYa.aXYSYCVY(view);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(View view, CharSequence charSequence) {
            SFMiYa.zDWsfFRp(view, charSequence);
        }

        @Override // androidx.core.view.B7egvu.XbU7b
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public boolean dUI84(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa {
        public static CharSequence aXYSYCVY(View view) {
            return view.getStateDescription();
        }

        public static PxxW8Q1 eLbhX59K(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return PxxW8Q1.dUI84(windowInsetsController);
            }
            return null;
        }

        public static WindowInsets eszJ2B0a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        public static void zDWsfFRp(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class U080F {
        public static androidx.core.view.LNd998w aXYSYCVY(View view, androidx.core.view.LNd998w lNd998w) {
            ContentInfo contentInfoOsx7Pl0E = lNd998w.osx7Pl0E();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoOsx7Pl0E);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoOsx7Pl0E ? lNd998w : androidx.core.view.LNd998w.dUI84(contentInfoPerformReceiveContent);
        }

        public static String[] eszJ2B0a(View view) {
            return view.getReceiveContentMimeTypes();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class VI3TfJlk {
        public static final ArrayList zDWsfFRp = new ArrayList();
        public WeakHashMap eszJ2B0a = null;
        public SparseArray aXYSYCVY = null;
        public WeakReference eLbhX59K = null;

        public static VI3TfJlk eszJ2B0a(View view) {
            int i10 = qojn7z.RFQ3AA8.tag_unhandled_key_event_manager;
            VI3TfJlk vI3TfJlk = (VI3TfJlk) view.getTag(i10);
            if (vI3TfJlk != null) {
                return vI3TfJlk;
            }
            VI3TfJlk vI3TfJlk2 = new VI3TfJlk();
            view.setTag(i10, vI3TfJlk2);
            return vI3TfJlk2;
        }

        public boolean aXYSYCVY(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                dUI84();
            }
            View viewELbhX59K = eLbhX59K(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewELbhX59K != null && !KeyEvent.isModifierKey(keyCode)) {
                    zDWsfFRp().put(keyCode, new WeakReference(viewELbhX59K));
                }
            }
            return viewELbhX59K != null;
        }

        public final void dUI84() {
            WeakHashMap weakHashMap = this.eszJ2B0a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = zDWsfFRp;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.eszJ2B0a == null) {
                        this.eszJ2B0a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = zDWsfFRp;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.eszJ2B0a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.eszJ2B0a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final View eLbhX59K(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.eszJ2B0a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewELbhX59K = eLbhX59K(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewELbhX59K != null) {
                            return viewELbhX59K;
                        }
                    }
                }
                if (ivfTYNl(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public final boolean ivfTYNl(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(qojn7z.RFQ3AA8.tag_unhandled_key_listeners);
            if (arrayList == null || (size = arrayList.size() - 1) < 0) {
                return false;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(arrayList.get(size));
            throw null;
        }

        public boolean osx7Pl0E(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.eLbhX59K;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.eLbhX59K = new WeakReference(keyEvent);
            SparseArray sparseArrayZDWsfFRp = zDWsfFRp();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayZDWsfFRp.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayZDWsfFRp.valueAt(iIndexOfKey);
                sparseArrayZDWsfFRp.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayZDWsfFRp.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                ivfTYNl(view, keyEvent);
            }
            return true;
        }

        public final SparseArray zDWsfFRp() {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new SparseArray();
            }
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy {
        public static void aXYSYCVY(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        public static View.AccessibilityDelegate eszJ2B0a(View view) {
            return view.getAccessibilityDelegate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public static WindowInsets aXYSYCVY(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        public static void eLbhX59K(View view) {
            view.requestApplyInsets();
        }

        public static WindowInsets eszJ2B0a(View view, WindowInsets windowInsets) {
            return IJQvNt.aXYSYCVY ? IJQvNt.aXYSYCVY(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public final Class aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public XbU7b(int i10, Class cls, int i11) {
            this(i10, cls, 0, i11);
        }

        public final boolean aXYSYCVY() {
            return Build.VERSION.SDK_INT >= this.eLbhX59K;
        }

        public abstract boolean dUI84(Object obj, Object obj2);

        public abstract Object eLbhX59K(View view);

        public boolean eszJ2B0a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        public Object ivfTYNl(View view) {
            if (aXYSYCVY()) {
                return eLbhX59K(view);
            }
            Object tag = view.getTag(this.eszJ2B0a);
            if (this.aXYSYCVY.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        public void osx7Pl0E(View view, Object obj) {
            if (aXYSYCVY()) {
                zDWsfFRp(view, obj);
            } else if (dUI84(ivfTYNl(view), obj)) {
                B7egvu.zPJpxWz(view);
                view.setTag(this.eszJ2B0a, obj);
                B7egvu.kOOHmYh(view, this.zDWsfFRp);
            }
        }

        public abstract void zDWsfFRp(View view, Object obj);

        public XbU7b(int i10, Class cls, int i11, int i12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = cls;
            this.zDWsfFRp = i11;
            this.eLbhX59K = i12;
        }
    }

    public static void aB0u11(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    public static float aNB31q(View view) {
        return GU39Hcg.oZ7qYn(view);
    }

    public static XbU7b aXYSYCVY() {
        return new LNd998w(qojn7z.RFQ3AA8.tag_accessibility_heading, Boolean.class, 28);
    }

    public static void ajI4U(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            VVpVRy.aXYSYCVY(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    public static void akPTh9t(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    public static void asrpyB(View view, ColorStateList colorStateList) {
        GU39Hcg.zPJpxWz(view, colorStateList);
    }

    public static void ax4dV(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void bJd1xA(View view, float f10) {
        GU39Hcg.mTWLV(view, f10);
    }

    public static androidx.core.view.LNd998w baBvqf(View view, androidx.core.view.LNd998w lNd998w) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(lNd998w);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return U080F.aXYSYCVY(view, lNd998w);
        }
        I1KGSb0S i1KGSb0S = (I1KGSb0S) view.getTag(qojn7z.RFQ3AA8.tag_on_receive_content_listener);
        if (i1KGSb0S == null) {
            return bsO5Vo(view).onReceiveContent(lNd998w);
        }
        androidx.core.view.LNd998w lNd998wEszJ2B0a = i1KGSb0S.eszJ2B0a(view, lNd998w);
        if (lNd998wEszJ2B0a == null) {
            return null;
        }
        return bsO5Vo(view).onReceiveContent(lNd998wEszJ2B0a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static UjGBKKw bsO5Vo(View view) {
        return view instanceof UjGBKKw ? (UjGBKKw) view : ivfTYNl;
    }

    public static boolean bzHsCEa(View view) {
        return view.isPaddingRelative();
    }

    public static int c1pvtY(View view) {
        return view.getImportantForAccessibility();
    }

    public static void cNOKsX(View view, float f10) {
        GU39Hcg.q1ORKN(view, f10);
    }

    public static void cSo0B(View view, String str) {
        GU39Hcg.yxejkub(view, str);
    }

    public static String ceTXybVl(View view) {
        return GU39Hcg.osx7Pl0E(view);
    }

    public static void cn2fu(int i10, View view) {
        List listMTWLV = mTWLV(view);
        for (int i11 = 0; i11 < listMTWLV.size(); i11++) {
            if (((n61oxo9k.LksRT6.MY3jR) listMTWLV.get(i11)).aXYSYCVY() == i10) {
                listMTWLV.remove(i11);
                return;
            }
        }
    }

    public static float d3penA(View view) {
        return view.getTranslationX();
    }

    public static HTDmd dUI84(View view, HTDmd hTDmd) {
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsEImdmIyv = hTDmd.eImdmIyv();
        if (windowInsetsEImdmIyv != null) {
            WindowInsets windowInsetsEszJ2B0a = i10 >= 30 ? SFMiYa.eszJ2B0a(view, windowInsetsEImdmIyv) : W7Cnq5.eszJ2B0a(view, windowInsetsEImdmIyv);
            if (!windowInsetsEszJ2B0a.equals(windowInsetsEImdmIyv)) {
                return HTDmd.eTQUrp(windowInsetsEszJ2B0a, view);
            }
        }
        return hTDmd;
    }

    public static XbU7b dhljW() {
        return new AAnYcst(qojn7z.RFQ3AA8.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    public static void e13FQ6(View view) {
        W7Cnq5.eLbhX59K(view);
    }

    public static int eImdmIyv(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Lx1jI.eszJ2B0a(view);
        }
        return 0;
    }

    public static int eLbhX59K(View view, CharSequence charSequence, n61oxo9k.PGzD6265 pGzD6265) {
        int iRJCQt16 = rJCQt16(view, charSequence);
        if (iRJCQt16 != -1) {
            zDWsfFRp(view, new n61oxo9k.LksRT6.MY3jR(iRJCQt16, charSequence, pGzD6265));
        }
        return iRJCQt16;
    }

    public static int eTQUrp(View view) {
        return view.getMinimumHeight();
    }

    public static CharSequence egsKh(View view) {
        return (CharSequence) pwNLHN6().ivfTYNl(view);
    }

    public static float f4bPf(View view) {
        return view.getTranslationY();
    }

    public static boolean fIz14cTt(View view) {
        return uTIfLNK0(view) != null;
    }

    public static ViewParent fk0tr(View view) {
        return view.getParentForAccessibility();
    }

    public static int gA0EO(View view) {
        return view.getPaddingStart();
    }

    public static void gGesuy64(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    public static boolean gOqrBax(View view) {
        return GU39Hcg.rjljd6i(view);
    }

    public static void gbFHS2(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    public static void h50zL1N(View view) {
        GU39Hcg.jAM6dcNA(view);
    }

    public static boolean hOK23P5(View view) {
        return view.isAttachedToWindow();
    }

    public static void htsFy(View view, n61oxo9k.LksRT6 lksRT6) {
        view.onInitializeAccessibilityNodeInfo(lksRT6.pe41HzYS());
    }

    public static void iQPti(View view, androidx.core.view.MY3jR mY3jR) {
        if (mY3jR == null && (uTIfLNK0(view) instanceof androidx.core.view.MY3jR.C0580MY3jR)) {
            mY3jR = new androidx.core.view.MY3jR();
        }
        sgCXktTD(view);
        view.setAccessibilityDelegate(mY3jR == null ? null : mY3jR.getBridge());
    }

    public static ROakya ivfTYNl(View view) {
        if (eszJ2B0a == null) {
            eszJ2B0a = new WeakHashMap();
        }
        ROakya rOakya = (ROakya) eszJ2B0a.get(view);
        if (rOakya != null) {
            return rOakya;
        }
        ROakya rOakya2 = new ROakya(view);
        eszJ2B0a.put(view, rOakya2);
        return rOakya2;
    }

    public static ColorStateList jAM6dcNA(View view) {
        return GU39Hcg.eLbhX59K(view);
    }

    public static boolean jNLC3lHE(View view) {
        Boolean bool = (Boolean) yRhi0ouT().ivfTYNl(view);
        return bool != null && bool.booleanValue();
    }

    public static int jdF33N(View view) {
        return view.getPaddingEnd();
    }

    public static void jwHWK(View view, UvR31Td uvR31Td) {
        JQAVH.eszJ2B0a(view, (PointerIcon) (uvR31Td != null ? uvR31Td.eszJ2B0a() : null));
    }

    public static void k1RnCK1W(View view, PorterDuff.Mode mode) {
        GU39Hcg.qLLw0g(view, mode);
    }

    public static void kOOHmYh(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = yxejkub(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : EmiUtil.EMI_PLAN_REQUEST_CODE);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(yxejkub(view));
                    sgCXktTD(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i10);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(yxejkub(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static boolean m7KrVcu(View view) {
        return view.hasTransientState();
    }

    public static int mK94T(View view) {
        return view.getLayoutDirection();
    }

    public static List mTWLV(View view) {
        int i10 = qojn7z.RFQ3AA8.tag_accessibility_actions;
        ArrayList arrayList = (ArrayList) view.getTag(i10);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i10, arrayList2);
        return arrayList2;
    }

    public static float myMyVU(View view) {
        return GU39Hcg.dUI84(view);
    }

    public static float n84TFkA9(View view) {
        return GU39Hcg.ivfTYNl(view);
    }

    public static void nZaGFW(View view, int i10) {
        view.setLabelFor(i10);
    }

    public static int nyeBEo(View view) {
        return view.getMinimumWidth();
    }

    public static void o2Yc6s8(View view, CharSequence charSequence) {
        pwNLHN6().osx7Pl0E(view, charSequence);
    }

    public static void oFBLnx7(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static void oG3PNj(View view, RNKsLmd rNKsLmd) {
        GU39Hcg.uYRSwDm(view, rNKsLmd);
    }

    public static boolean oZ7qYn(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return VI3TfJlk.eszJ2B0a(view).aXYSYCVY(view, keyEvent);
    }

    public static void oZuW0(View view, FjjWA4N.AAnYcst aAnYcst) {
        FjjWA4N.ivfTYNl(view, aAnYcst);
    }

    public static HTDmd oqgjooY(View view, HTDmd hTDmd) {
        WindowInsets windowInsetsEImdmIyv = hTDmd.eImdmIyv();
        if (windowInsetsEImdmIyv != null) {
            WindowInsets windowInsetsAXYSYCVY = W7Cnq5.aXYSYCVY(view, windowInsetsEImdmIyv);
            if (!windowInsetsAXYSYCVY.equals(windowInsetsEImdmIyv)) {
                return HTDmd.eTQUrp(windowInsetsAXYSYCVY, view);
            }
        }
        return hTDmd;
    }

    public static HTDmd osx7Pl0E(View view, HTDmd hTDmd, Rect rect) {
        return GU39Hcg.aXYSYCVY(view, hTDmd, rect);
    }

    public static Display oyaOvpOs(View view) {
        return view.getDisplay();
    }

    public static void pGHyP(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    public static void pIeOLUO0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static boolean pXVfQS(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    public static void pfHToxF(View view, int i10, int i11) {
        HicDZW.aXYSYCVY(view, i10, i11);
    }

    public static void pv6OM(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            Lx1jI.aXYSYCVY(view, i10);
        }
    }

    public static XbU7b pwNLHN6() {
        return new RFQ3AA8(qojn7z.RFQ3AA8.tag_state_description, CharSequence.class, 64, 30);
    }

    public static androidx.core.view.MY3jR q1ORKN(View view) {
        View.AccessibilityDelegate accessibilityDelegateUTIfLNK0 = uTIfLNK0(view);
        if (accessibilityDelegateUTIfLNK0 == null) {
            return null;
        }
        return accessibilityDelegateUTIfLNK0 instanceof androidx.core.view.MY3jR.C0580MY3jR ? ((androidx.core.view.MY3jR.C0580MY3jR) accessibilityDelegateUTIfLNK0).eszJ2B0a : new androidx.core.view.MY3jR(accessibilityDelegateUTIfLNK0);
    }

    public static void qCP0O(View view, n61oxo9k.LksRT6.MY3jR mY3jR, CharSequence charSequence, n61oxo9k.PGzD6265 pGzD6265) {
        if (pGzD6265 == null && charSequence == null) {
            supclA(view, mY3jR.aXYSYCVY());
        } else {
            zDWsfFRp(view, mY3jR.eszJ2B0a(charSequence, pGzD6265));
        }
    }

    public static int qLLw0g() {
        return View.generateViewId();
    }

    public static void r5PETn(View view, boolean z10) {
        yRhi0ouT().osx7Pl0E(view, Boolean.valueOf(z10));
    }

    public static void rCZ0V(View view, boolean z10) {
        aXYSYCVY().osx7Pl0E(view, Boolean.valueOf(z10));
    }

    public static void rD35B(View view, float f10) {
        GU39Hcg.rJCQt16(view, f10);
    }

    public static void rE2D9ww(View view, boolean z10) {
        GU39Hcg.uTIfLNK0(view, z10);
    }

    public static int rJCQt16(View view, CharSequence charSequence) {
        List listMTWLV = mTWLV(view);
        for (int i10 = 0; i10 < listMTWLV.size(); i10++) {
            if (TextUtils.equals(charSequence, ((n61oxo9k.LksRT6.MY3jR) listMTWLV.get(i10)).eLbhX59K())) {
                return ((n61oxo9k.LksRT6.MY3jR) listMTWLV.get(i10)).aXYSYCVY();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = zDWsfFRp;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listMTWLV.size(); i14++) {
                z10 &= ((n61oxo9k.LksRT6.MY3jR) listMTWLV.get(i14)).aXYSYCVY() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    public static boolean rjljd6i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return VI3TfJlk.eszJ2B0a(view).osx7Pl0E(keyEvent);
    }

    public static boolean rrOpSI(View view) {
        Boolean bool = (Boolean) aXYSYCVY().ivfTYNl(view);
        return bool != null && bool.booleanValue();
    }

    public static PorterDuff.Mode rtsRj(View view) {
        return GU39Hcg.zDWsfFRp(view);
    }

    public static boolean sMxPLer(View view) {
        return view.getFitsSystemWindows();
    }

    public static boolean sVizei(View view) {
        return view.hasOnClickListeners();
    }

    public static void sgCXktTD(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static PxxW8Q1 sgXstV(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return SFMiYa.eLbhX59K(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return ZIAa4n.aXYSYCVY(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void supclA(View view, int i10) {
        cn2fu(i10, view);
        kOOHmYh(view, 0);
    }

    public static void u4hrVG5i(View view, boolean z10) {
        view.setFitsSystemWindows(z10);
    }

    public static View.AccessibilityDelegate uTIfLNK0(View view) {
        return Build.VERSION.SDK_INT >= 29 ? VVpVRy.eszJ2B0a(view) : uYRSwDm(view);
    }

    public static View.AccessibilityDelegate uYRSwDm(View view) {
        if (eLbhX59K) {
            return null;
        }
        if (aXYSYCVY == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                aXYSYCVY = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                eLbhX59K = true;
                return null;
            }
        }
        try {
            Object obj = aXYSYCVY.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            eLbhX59K = true;
            return null;
        }
    }

    public static void wZvYQ(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    public static String[] wtGiK9b(View view) {
        return Build.VERSION.SDK_INT >= 31 ? U080F.eszJ2B0a(view) : (String[]) view.getTag(qojn7z.RFQ3AA8.tag_on_receive_content_mime_types);
    }

    public static XbU7b yRhi0ouT() {
        return new MY3jR(qojn7z.RFQ3AA8.tag_screen_reader_focusable, Boolean.class, 28);
    }

    public static int ydGaB1bU(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static boolean yiLiUsMh(View view) {
        return view.isLaidOut();
    }

    public static CharSequence yxejkub(View view) {
        return (CharSequence) dhljW().ivfTYNl(view);
    }

    public static HTDmd z3luKc(View view) {
        return HicDZW.eszJ2B0a(view);
    }

    public static void zDWsfFRp(View view, n61oxo9k.LksRT6.MY3jR mY3jR) {
        zPJpxWz(view);
        cn2fu(mY3jR.aXYSYCVY(), view);
        mTWLV(view).add(mY3jR);
        kOOHmYh(view, 0);
    }

    public static void zPJpxWz(View view) {
        androidx.core.view.MY3jR mY3jRQ1ORKN = q1ORKN(view);
        if (mY3jRQ1ORKN == null) {
            mY3jRQ1ORKN = new androidx.core.view.MY3jR();
        }
        iQPti(view, mY3jRQ1ORKN);
    }

    public static void zgyCN88q(View view, CharSequence charSequence) {
        dhljW().osx7Pl0E(view, charSequence);
        if (charSequence != null) {
            osx7Pl0E.eszJ2B0a(view);
        } else {
            osx7Pl0E.zDWsfFRp(view);
        }
    }

    public static void zlPyDfl(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        public final WeakHashMap njNibPNp = new WeakHashMap();

        public final void aXYSYCVY(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z10 = view.isShown() && view.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                B7egvu.kOOHmYh(view, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        public final void eLbhX59K(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        public void eszJ2B0a(View view) {
            this.njNibPNp.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                eLbhX59K(view);
            }
        }

        public final void ivfTYNl(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it2 = this.njNibPNp.entrySet().iterator();
                while (it2.hasNext()) {
                    aXYSYCVY((Map.Entry) it2.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            eLbhX59K(view);
        }

        public void zDWsfFRp(View view) {
            this.njNibPNp.remove(view);
            view.removeOnAttachStateChangeListener(this);
            ivfTYNl(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ androidx.core.view.LNd998w eszJ2B0a(androidx.core.view.LNd998w lNd998w) {
        return lNd998w;
    }
}
