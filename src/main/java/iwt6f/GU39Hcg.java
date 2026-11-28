package iwt6f;

import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public static GU39Hcg n84TFkA9;
    public final Object aXYSYCVY;
    public final Class dUI84;
    public final Class eLbhX59K;
    public final Context eszJ2B0a;
    public final Class ivfTYNl;
    public final Set jAM6dcNA;
    public final Method mTWLV;
    public final Class oZ7qYn;
    public final Class osx7Pl0E;
    public final Method q1ORKN;
    public final Method qLLw0g;
    public final Bv3FS rJCQt16;
    public final Class rjljd6i;
    public final Method uTIfLNK0;
    public final Method uYRSwDm;
    public final Method yxejkub;
    public final Class zDWsfFRp;
    public final Method zPJpxWz;
    public static final AAnYcst rtsRj = new AAnYcst(null);
    public static final AtomicBoolean oyaOvpOs = new AtomicBoolean(false);
    public static final AtomicBoolean bsO5Vo = new AtomicBoolean(false);
    public static final Map sMxPLer = new ConcurrentHashMap();
    public static final Map c1pvtY = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Context context) {
            Bv3FS bv3FSAXYSYCVY = Bv3FS.dUI84.aXYSYCVY();
            if (bv3FSAXYSYCVY != null) {
                Class clsEszJ2B0a = VVpVRy.eszJ2B0a("com.android.billingclient.api.BillingClient");
                Class clsEszJ2B0a2 = VVpVRy.eszJ2B0a("com.android.billingclient.api.Purchase");
                Class clsEszJ2B0a3 = VVpVRy.eszJ2B0a("com.android.billingclient.api.Purchase$PurchasesResult");
                Class clsEszJ2B0a4 = VVpVRy.eszJ2B0a("com.android.billingclient.api.SkuDetails");
                Class clsEszJ2B0a5 = VVpVRy.eszJ2B0a("com.android.billingclient.api.PurchaseHistoryRecord");
                Class clsEszJ2B0a6 = VVpVRy.eszJ2B0a("com.android.billingclient.api.SkuDetailsResponseListener");
                Class clsEszJ2B0a7 = VVpVRy.eszJ2B0a("com.android.billingclient.api.PurchaseHistoryResponseListener");
                if (clsEszJ2B0a != null && clsEszJ2B0a3 != null && clsEszJ2B0a2 != null && clsEszJ2B0a4 != null && clsEszJ2B0a6 != null && clsEszJ2B0a5 != null && clsEszJ2B0a7 != null) {
                    Method methodZDWsfFRp = VVpVRy.zDWsfFRp(clsEszJ2B0a, "queryPurchases", String.class);
                    Method methodZDWsfFRp2 = VVpVRy.zDWsfFRp(clsEszJ2B0a3, "getPurchasesList", new Class[0]);
                    Method methodZDWsfFRp3 = VVpVRy.zDWsfFRp(clsEszJ2B0a2, "getOriginalJson", new Class[0]);
                    Method methodZDWsfFRp4 = VVpVRy.zDWsfFRp(clsEszJ2B0a4, "getOriginalJson", new Class[0]);
                    Method methodZDWsfFRp5 = VVpVRy.zDWsfFRp(clsEszJ2B0a5, "getOriginalJson", new Class[0]);
                    Method methodZDWsfFRp6 = VVpVRy.zDWsfFRp(clsEszJ2B0a, "querySkuDetailsAsync", bv3FSAXYSYCVY.ivfTYNl(), clsEszJ2B0a6);
                    Method methodZDWsfFRp7 = VVpVRy.zDWsfFRp(clsEszJ2B0a, "queryPurchaseHistoryAsync", String.class, clsEszJ2B0a7);
                    if (methodZDWsfFRp != null && methodZDWsfFRp2 != null && methodZDWsfFRp3 != null && methodZDWsfFRp4 != null && methodZDWsfFRp5 != null && methodZDWsfFRp6 != null && methodZDWsfFRp7 != null) {
                        Object objEszJ2B0a = eszJ2B0a(context, clsEszJ2B0a);
                        if (objEszJ2B0a == null) {
                            return;
                        }
                        GU39Hcg.uTIfLNK0(new GU39Hcg(context, objEszJ2B0a, clsEszJ2B0a, clsEszJ2B0a3, clsEszJ2B0a2, clsEszJ2B0a4, clsEszJ2B0a5, clsEszJ2B0a6, clsEszJ2B0a7, methodZDWsfFRp, methodZDWsfFRp2, methodZDWsfFRp3, methodZDWsfFRp4, methodZDWsfFRp5, methodZDWsfFRp6, methodZDWsfFRp7, bv3FSAXYSYCVY, null));
                        GU39Hcg gU39HcgDUI84 = GU39Hcg.dUI84();
                        if (gU39HcgDUI84 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
                        }
                        GU39Hcg.uYRSwDm(gU39HcgDUI84);
                    }
                }
            }
        }

        public final synchronized GU39Hcg eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (GU39Hcg.osx7Pl0E().get()) {
                return GU39Hcg.dUI84();
            }
            aXYSYCVY(context);
            GU39Hcg.osx7Pl0E().set(true);
            return GU39Hcg.dUI84();
        }

        public final Object eszJ2B0a(Context context, Class cls) {
            Object objIvfTYNl;
            Object objIvfTYNl2;
            Object objIvfTYNl3;
            Class clsEszJ2B0a = VVpVRy.eszJ2B0a("com.android.billingclient.api.BillingClient$Builder");
            Class clsEszJ2B0a2 = VVpVRy.eszJ2B0a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsEszJ2B0a != null && clsEszJ2B0a2 != null) {
                Method methodZDWsfFRp = VVpVRy.zDWsfFRp(cls, "newBuilder", Context.class);
                Method methodZDWsfFRp2 = VVpVRy.zDWsfFRp(clsEszJ2B0a, "enablePendingPurchases", new Class[0]);
                Method methodZDWsfFRp3 = VVpVRy.zDWsfFRp(clsEszJ2B0a, "setListener", clsEszJ2B0a2);
                Method methodZDWsfFRp4 = VVpVRy.zDWsfFRp(clsEszJ2B0a, "build", new Class[0]);
                if (methodZDWsfFRp == null || methodZDWsfFRp2 == null || methodZDWsfFRp3 == null || methodZDWsfFRp4 == null || (objIvfTYNl = VVpVRy.ivfTYNl(cls, methodZDWsfFRp, null, context)) == null || (objIvfTYNl2 = VVpVRy.ivfTYNl(clsEszJ2B0a, methodZDWsfFRp3, objIvfTYNl, Proxy.newProxyInstance(clsEszJ2B0a2.getClassLoader(), new Class[]{clsEszJ2B0a2}, new LNd998w()))) == null || (objIvfTYNl3 = VVpVRy.ivfTYNl(clsEszJ2B0a, methodZDWsfFRp2, objIvfTYNl2, new Object[0])) == null) {
                    return null;
                }
                return VVpVRy.ivfTYNl(clsEszJ2B0a, methodZDWsfFRp4, objIvfTYNl3, new Object[0]);
            }
            return null;
        }

        public final Map ivfTYNl() {
            return GU39Hcg.qLLw0g();
        }

        public final AtomicBoolean osx7Pl0E() {
            return GU39Hcg.q1ORKN();
        }

        public final Map zDWsfFRp() {
            return GU39Hcg.oZ7qYn();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m10, "m");
                return null;
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (Intrinsics.areEqual(m10.getName(), "onBillingSetupFinished")) {
                    GU39Hcg.rtsRj.osx7Pl0E().set(true);
                } else {
                    String name = m10.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "m.name");
                    if (StringsKt.endsWith$default(name, "onBillingServiceDisconnected", false, 2, (Object) null)) {
                        GU39Hcg.rtsRj.osx7Pl0E().set(false);
                    }
                }
                return null;
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd implements InvocationHandler {
        public final /* synthetic */ GU39Hcg aXYSYCVY;
        public Runnable eszJ2B0a;

        public N1vNRFSd(GU39Hcg this$0, Runnable runnable) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.aXYSYCVY = this$0;
            this.eszJ2B0a = runnable;
        }

        public final void eszJ2B0a(List skuDetailsObjectList) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(skuDetailsObjectList, "skuDetailsObjectList");
                for (Object obj : skuDetailsObjectList) {
                    try {
                        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
                        Object objIvfTYNl = VVpVRy.ivfTYNl(GU39Hcg.zPJpxWz(this.aXYSYCVY), GU39Hcg.zDWsfFRp(this.aXYSYCVY), obj, new Object[0]);
                        String str = objIvfTYNl instanceof String ? (String) objIvfTYNl : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has(SFMiYa.FAV_PRODUCT_ID)) {
                                String skuID = jSONObject.getString(SFMiYa.FAV_PRODUCT_ID);
                                Map mapIvfTYNl = GU39Hcg.rtsRj.ivfTYNl();
                                Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                                mapIvfTYNl.put(skuID, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.eszJ2B0a.run();
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (Intrinsics.areEqual(m10.getName(), "onSkuDetailsResponse")) {
                    Object obj = objArr == null ? null : objArr[1];
                    if (obj != null && (obj instanceof List)) {
                        eszJ2B0a((List) obj);
                    }
                }
                return null;
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements InvocationHandler {
        public final /* synthetic */ GU39Hcg aXYSYCVY;
        public Runnable eszJ2B0a;

        public RFQ3AA8(GU39Hcg this$0, Runnable runnable) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.aXYSYCVY = this$0;
            this.eszJ2B0a = runnable;
        }

        public final void eszJ2B0a(List list) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                for (Object obj : list) {
                    try {
                        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
                        Object objIvfTYNl = VVpVRy.ivfTYNl(GU39Hcg.rjljd6i(this.aXYSYCVY), GU39Hcg.eLbhX59K(this.aXYSYCVY), obj, new Object[0]);
                        String str = objIvfTYNl instanceof String ? (String) objIvfTYNl : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            jSONObject.put("packageName", GU39Hcg.aXYSYCVY(this.aXYSYCVY).getPackageName());
                            if (jSONObject.has(SFMiYa.FAV_PRODUCT_ID)) {
                                String skuID = jSONObject.getString(SFMiYa.FAV_PRODUCT_ID);
                                GU39Hcg.ivfTYNl(this.aXYSYCVY).add(skuID);
                                Map mapZDWsfFRp = GU39Hcg.rtsRj.zDWsfFRp();
                                Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                                mapZDWsfFRp.put(skuID, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.eszJ2B0a.run();
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(method, "method");
                if (Intrinsics.areEqual(method.getName(), "onPurchaseHistoryResponse")) {
                    Object obj = objArr == null ? null : objArr[1];
                    if (obj != null && (obj instanceof List)) {
                        eszJ2B0a((List) obj);
                    }
                }
                return null;
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return null;
            }
        }
    }

    public /* synthetic */ GU39Hcg(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Bv3FS bv3FS, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, bv3FS);
    }

    public static final /* synthetic */ Context aXYSYCVY(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return gU39Hcg.eszJ2B0a;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ GU39Hcg dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return n84TFkA9;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ Method eLbhX59K(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return gU39Hcg.uYRSwDm;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ Set ivfTYNl(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return gU39Hcg.jAM6dcNA;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ Map oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return sMxPLer;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return oyaOvpOs;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean q1ORKN() {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return bsO5Vo;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ Map qLLw0g() {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return c1pvtY;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final void rJCQt16(GU39Hcg this$0, Runnable queryPurchaseHistoryRunnable) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "$queryPurchaseHistoryRunnable");
            this$0.rtsRj("inapp", new ArrayList(this$0.jAM6dcNA), queryPurchaseHistoryRunnable);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
        }
    }

    public static final /* synthetic */ Class rjljd6i(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return gU39Hcg.dUI84;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ void uTIfLNK0(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return;
        }
        try {
            n84TFkA9 = gU39Hcg;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
        }
    }

    public static final /* synthetic */ void uYRSwDm(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return;
        }
        try {
            gU39Hcg.oyaOvpOs();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
        }
    }

    public static final /* synthetic */ Method zDWsfFRp(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return gU39Hcg.uTIfLNK0;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public static final /* synthetic */ Class zPJpxWz(GU39Hcg gU39Hcg) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            return gU39Hcg.osx7Pl0E;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }

    public final void jAM6dcNA(String str, Runnable runnable) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(this.rjljd6i.getClassLoader(), new Class[]{this.rjljd6i}, new RFQ3AA8(this, runnable));
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            VVpVRy.ivfTYNl(this.eLbhX59K, this.mTWLV, this.aXYSYCVY, str, objNewProxyInstance);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void mTWLV(String skuType, final Runnable queryPurchaseHistoryRunnable) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(skuType, "skuType");
            Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "queryPurchaseHistoryRunnable");
            jAM6dcNA(skuType, new Runnable() { // from class: iwt6f.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.rJCQt16(this.njNibPNp, queryPurchaseHistoryRunnable);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oyaOvpOs() {
        Method methodZDWsfFRp;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Class clsEszJ2B0a = VVpVRy.eszJ2B0a("com.android.billingclient.api.BillingClientStateListener");
            if (clsEszJ2B0a == null || (methodZDWsfFRp = VVpVRy.zDWsfFRp(this.eLbhX59K, "startConnection", clsEszJ2B0a)) == null) {
                return;
            }
            VVpVRy.ivfTYNl(this.eLbhX59K, methodZDWsfFRp, this.aXYSYCVY, Proxy.newProxyInstance(clsEszJ2B0a.getClassLoader(), new Class[]{clsEszJ2B0a}, new MY3jR()));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void rtsRj(String str, List list, Runnable runnable) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(this.oZ7qYn.getClassLoader(), new Class[]{this.oZ7qYn}, new N1vNRFSd(this, runnable));
            Object objZDWsfFRp = this.rJCQt16.zDWsfFRp(str, list);
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            VVpVRy.ivfTYNl(this.eLbhX59K, this.yxejkub, this.aXYSYCVY, objZDWsfFRp, objNewProxyInstance);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void yxejkub(String skuType, Runnable querySkuRunnable) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(skuType, "skuType");
            Intrinsics.checkNotNullParameter(querySkuRunnable, "querySkuRunnable");
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            Object objIvfTYNl = VVpVRy.ivfTYNl(this.zDWsfFRp, this.qLLw0g, VVpVRy.ivfTYNl(this.eLbhX59K, this.zPJpxWz, this.aXYSYCVY, "inapp"), new Object[0]);
            List list = objIvfTYNl instanceof List ? (List) objIvfTYNl : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    VVpVRy vVpVRy2 = VVpVRy.eszJ2B0a;
                    Object objIvfTYNl2 = VVpVRy.ivfTYNl(this.ivfTYNl, this.q1ORKN, obj, new Object[0]);
                    String str = objIvfTYNl2 instanceof String ? (String) objIvfTYNl2 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has(SFMiYa.FAV_PRODUCT_ID)) {
                            String skuID = jSONObject.getString(SFMiYa.FAV_PRODUCT_ID);
                            arrayList.add(skuID);
                            Map map = sMxPLer;
                            Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                            map.put(skuID, jSONObject);
                        }
                    }
                }
                rtsRj(skuType, arrayList, querySkuRunnable);
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public GU39Hcg(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Bv3FS bv3FS) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = obj;
        this.eLbhX59K = cls;
        this.zDWsfFRp = cls2;
        this.ivfTYNl = cls3;
        this.osx7Pl0E = cls4;
        this.dUI84 = cls5;
        this.oZ7qYn = cls6;
        this.rjljd6i = cls7;
        this.zPJpxWz = method;
        this.qLLw0g = method2;
        this.q1ORKN = method3;
        this.uTIfLNK0 = method4;
        this.uYRSwDm = method5;
        this.yxejkub = method6;
        this.mTWLV = method7;
        this.rJCQt16 = bv3FS;
        this.jAM6dcNA = new CopyOnWriteArraySet();
    }
}
