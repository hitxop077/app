package androidx.window.layout.adapter.sidecar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.core.Lx1jI;
import androidx.window.layout.JQAVH;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import fc6oya3h.N1vNRFSd;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SidecarCompat implements androidx.window.layout.adapter.sidecar.MY3jR {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final ximl1q.MY3jR aXYSYCVY;
    public final Map eLbhX59K;
    public final SidecarInterface eszJ2B0a;
    public AAnYcst ivfTYNl;
    public final Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR {
        public final ReentrantLock aXYSYCVY;
        public final WeakHashMap eLbhX59K;
        public final androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR eszJ2B0a;

        public final void aXYSYCVY(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ReentrantLock reentrantLock = this.aXYSYCVY;
            reentrantLock.lock();
            try {
                this.eLbhX59K.put(activity, null);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR
        public void eszJ2B0a(Activity activity, JQAVH newLayout) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(newLayout, "newLayout");
            ReentrantLock reentrantLock = this.aXYSYCVY;
            reentrantLock.lock();
            try {
                if (Intrinsics.areEqual(newLayout, (JQAVH) this.eLbhX59K.get(activity))) {
                    reentrantLock.unlock();
                    return;
                }
                reentrantLock.unlock();
                this.eszJ2B0a.eszJ2B0a(activity, newLayout);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        public AAnYcst(androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR interfaceC0727MY3jR) {
            Intrinsics.checkNotNullParameter(interfaceC0727MY3jR, DxFIWmn.yTHTjtMu);
            this.eszJ2B0a = interfaceC0727MY3jR;
            this.aXYSYCVY = new ReentrantLock();
            this.eLbhX59K = new WeakHashMap();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SidecarInterface aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        public final Lx1jI eLbhX59K() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                return Lx1jI.fdmP9GD.aXYSYCVY(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }

        public final IBinder eszJ2B0a(Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnAttachStateChangeListener {
        public final SidecarCompat njNibPNp;
        public final WeakReference vo5p9AUA;

        public RFQ3AA8(SidecarCompat sidecarCompat, Activity activity) {
            Intrinsics.checkNotNullParameter(sidecarCompat, "sidecarCompat");
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.njNibPNp = sidecarCompat;
            this.vo5p9AUA = new WeakReference(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = (Activity) this.vo5p9AUA.get();
            IBinder iBinderEszJ2B0a = SidecarCompat.osx7Pl0E.eszJ2B0a(activity);
            if (activity == null || iBinderEszJ2B0a == null) {
                return;
            }
            this.njNibPNp.qLLw0g(iBinderEszJ2B0a, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "(Landroidx/window/layout/adapter/sidecar/SidecarCompat;)V", "onDeviceStateChanged", "", "newDeviceState", "Landroidx/window/sidecar/SidecarDeviceState;", "onWindowLayoutChanged", "windowToken", "Landroid/os/IBinder;", "newLayout", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {
        public TranslatingCallback() {
        }

        public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
            SidecarInterface sidecarInterfaceRjljd6i;
            Intrinsics.checkNotNullParameter(newDeviceState, "newDeviceState");
            Collection<Activity> collectionValues = SidecarCompat.this.eLbhX59K.values();
            SidecarCompat sidecarCompat = SidecarCompat.this;
            for (Activity activity : collectionValues) {
                IBinder iBinderEszJ2B0a = SidecarCompat.osx7Pl0E.eszJ2B0a(activity);
                SidecarWindowLayoutInfo windowLayoutInfo = null;
                if (iBinderEszJ2B0a != null && (sidecarInterfaceRjljd6i = sidecarCompat.rjljd6i()) != null) {
                    windowLayoutInfo = sidecarInterfaceRjljd6i.getWindowLayoutInfo(iBinderEszJ2B0a);
                }
                AAnYcst aAnYcst = sidecarCompat.ivfTYNl;
                if (aAnYcst != null) {
                    aAnYcst.eszJ2B0a(activity, sidecarCompat.aXYSYCVY.ivfTYNl(windowLayoutInfo, newDeviceState));
                }
            }
        }

        public void onWindowLayoutChanged(IBinder windowToken, SidecarWindowLayoutInfo newLayout) {
            SidecarDeviceState sidecarDeviceState;
            Intrinsics.checkNotNullParameter(windowToken, DxFIWmn.JGcgvWaFZ);
            Intrinsics.checkNotNullParameter(newLayout, "newLayout");
            Activity activity = (Activity) SidecarCompat.this.eLbhX59K.get(windowToken);
            if (activity == null) {
                return;
            }
            ximl1q.MY3jR mY3jR = SidecarCompat.this.aXYSYCVY;
            SidecarInterface sidecarInterfaceRjljd6i = SidecarCompat.this.rjljd6i();
            if (sidecarInterfaceRjljd6i == null || (sidecarDeviceState = sidecarInterfaceRjljd6i.getDeviceState()) == null) {
                sidecarDeviceState = new SidecarDeviceState();
            }
            JQAVH jqavhIvfTYNl = mY3jR.ivfTYNl(newLayout, sidecarDeviceState);
            AAnYcst aAnYcst = SidecarCompat.this.ivfTYNl;
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a(activity, jqavhIvfTYNl);
            }
        }
    }

    public SidecarCompat(SidecarInterface sidecarInterface, ximl1q.MY3jR sidecarAdapter) {
        Intrinsics.checkNotNullParameter(sidecarAdapter, "sidecarAdapter");
        this.eszJ2B0a = sidecarInterface;
        this.aXYSYCVY = sidecarAdapter;
        this.eLbhX59K = new LinkedHashMap();
        this.zDWsfFRp = new LinkedHashMap();
    }

    public static final void uTIfLNK0(SidecarCompat sidecarCompat, Activity activity, Configuration configuration) {
        AAnYcst aAnYcst = sidecarCompat.ivfTYNl;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(activity, sidecarCompat.zPJpxWz(activity));
        }
    }

    @Override // androidx.window.layout.adapter.sidecar.MY3jR
    public void aXYSYCVY(androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR extensionCallback) {
        Intrinsics.checkNotNullParameter(extensionCallback, "extensionCallback");
        this.ivfTYNl = new AAnYcst(extensionCallback);
        SidecarInterface sidecarInterface = this.eszJ2B0a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.aXYSYCVY, new TranslatingCallback()));
        }
    }

    @Override // androidx.window.layout.adapter.sidecar.MY3jR
    public void eLbhX59K(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IBinder iBinderEszJ2B0a = osx7Pl0E.eszJ2B0a(activity);
        if (iBinderEszJ2B0a != null) {
            qLLw0g(iBinderEszJ2B0a, activity);
        } else {
            activity.getWindow().getDecorView().addOnAttachStateChangeListener(new RFQ3AA8(this, activity));
        }
    }

    @Override // androidx.window.layout.adapter.sidecar.MY3jR
    public boolean eszJ2B0a() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.eszJ2B0a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!Intrinsics.areEqual(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.eszJ2B0a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.eszJ2B0a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.eszJ2B0a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!Intrinsics.areEqual(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.eszJ2B0a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!Intrinsics.areEqual(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.eszJ2B0a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!Intrinsics.areEqual(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            Intrinsics.checkNotNullExpressionValue(rect, "getRect(...)");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (Intrinsics.areEqual(arrayList, (List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1ORKN(final Activity activity) {
        if (this.zDWsfFRp.get(activity) == null && (activity instanceof N1vNRFSd)) {
            wodoxfe.MY3jR mY3jR = new wodoxfe.MY3jR() { // from class: ximl1q.AAnYcst
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    SidecarCompat.uTIfLNK0(this.eszJ2B0a, activity, (Configuration) obj);
                }
            };
            this.zDWsfFRp.put(activity, mY3jR);
            ((N1vNRFSd) activity).addOnConfigurationChangedListener(mY3jR);
        }
    }

    public final void qLLw0g(IBinder windowToken, Activity activity) {
        SidecarInterface sidecarInterface;
        Intrinsics.checkNotNullParameter(windowToken, "windowToken");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eLbhX59K.put(windowToken, activity);
        SidecarInterface sidecarInterface2 = this.eszJ2B0a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(windowToken);
        }
        if (this.eLbhX59K.size() == 1 && (sidecarInterface = this.eszJ2B0a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        AAnYcst aAnYcst = this.ivfTYNl;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(activity, zPJpxWz(activity));
        }
        q1ORKN(activity);
    }

    public final SidecarInterface rjljd6i() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uYRSwDm(Activity activity) {
        wodoxfe.MY3jR mY3jR = (wodoxfe.MY3jR) this.zDWsfFRp.get(activity);
        if (mY3jR == null) {
            return;
        }
        if (activity instanceof N1vNRFSd) {
            ((N1vNRFSd) activity).removeOnConfigurationChangedListener(mY3jR);
        }
        this.zDWsfFRp.remove(activity);
    }

    @Override // androidx.window.layout.adapter.sidecar.MY3jR
    public void zDWsfFRp(Activity activity) {
        SidecarInterface sidecarInterface;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IBinder iBinderEszJ2B0a = osx7Pl0E.eszJ2B0a(activity);
        if (iBinderEszJ2B0a == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.eszJ2B0a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderEszJ2B0a);
        }
        uYRSwDm(activity);
        AAnYcst aAnYcst = this.ivfTYNl;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY(activity);
        }
        boolean z10 = this.eLbhX59K.size() == 1;
        this.eLbhX59K.remove(iBinderEszJ2B0a);
        if (!z10 || (sidecarInterface = this.eszJ2B0a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    public final JQAVH zPJpxWz(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IBinder iBinderEszJ2B0a = osx7Pl0E.eszJ2B0a(activity);
        if (iBinderEszJ2B0a == null) {
            return new JQAVH(CollectionsKt.emptyList());
        }
        SidecarInterface sidecarInterface = this.eszJ2B0a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderEszJ2B0a) : null;
        ximl1q.MY3jR mY3jR = this.aXYSYCVY;
        SidecarInterface sidecarInterface2 = this.eszJ2B0a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return mY3jR.ivfTYNl(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidecarCompat(Context context) {
        this(osx7Pl0E.aXYSYCVY(context), new ximl1q.MY3jR(null, 1, null));
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
