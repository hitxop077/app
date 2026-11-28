package iwt6f;

import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS {
    public static Bv3FS oZ7qYn;
    public final Class aXYSYCVY;
    public final Method eLbhX59K;
    public final Class eszJ2B0a;
    public final Method ivfTYNl;
    public final Method osx7Pl0E;
    public final Method zDWsfFRp;
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final AtomicBoolean rjljd6i = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bv3FS aXYSYCVY() {
            if (Bv3FS.eszJ2B0a().get()) {
                return Bv3FS.aXYSYCVY();
            }
            eszJ2B0a();
            Bv3FS.eszJ2B0a().set(true);
            return Bv3FS.aXYSYCVY();
        }

        public final void eszJ2B0a() {
            Class clsEszJ2B0a = VVpVRy.eszJ2B0a("com.android.billingclient.api.SkuDetailsParams");
            Class clsEszJ2B0a2 = VVpVRy.eszJ2B0a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsEszJ2B0a == null || clsEszJ2B0a2 == null) {
                return;
            }
            Method methodZDWsfFRp = VVpVRy.zDWsfFRp(clsEszJ2B0a, "newBuilder", new Class[0]);
            Method methodZDWsfFRp2 = VVpVRy.zDWsfFRp(clsEszJ2B0a2, "setType", String.class);
            Method methodZDWsfFRp3 = VVpVRy.zDWsfFRp(clsEszJ2B0a2, "setSkusList", List.class);
            Method methodZDWsfFRp4 = VVpVRy.zDWsfFRp(clsEszJ2B0a2, "build", new Class[0]);
            if (methodZDWsfFRp == null || methodZDWsfFRp2 == null || methodZDWsfFRp3 == null || methodZDWsfFRp4 == null) {
                return;
            }
            Bv3FS.eLbhX59K(new Bv3FS(clsEszJ2B0a, clsEszJ2B0a2, methodZDWsfFRp, methodZDWsfFRp2, methodZDWsfFRp3, methodZDWsfFRp4));
        }

        public MY3jR() {
        }
    }

    public Bv3FS(Class skuDetailsParamsClazz, Class builderClazz, Method newBuilderMethod, Method setTypeMethod, Method setSkusListMethod, Method buildMethod) {
        Intrinsics.checkNotNullParameter(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        Intrinsics.checkNotNullParameter(builderClazz, "builderClazz");
        Intrinsics.checkNotNullParameter(newBuilderMethod, "newBuilderMethod");
        Intrinsics.checkNotNullParameter(setTypeMethod, "setTypeMethod");
        Intrinsics.checkNotNullParameter(setSkusListMethod, "setSkusListMethod");
        Intrinsics.checkNotNullParameter(buildMethod, "buildMethod");
        this.eszJ2B0a = skuDetailsParamsClazz;
        this.aXYSYCVY = builderClazz;
        this.eLbhX59K = newBuilderMethod;
        this.zDWsfFRp = setTypeMethod;
        this.ivfTYNl = setSkusListMethod;
        this.osx7Pl0E = buildMethod;
    }

    public static final /* synthetic */ Bv3FS aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return null;
        }
        try {
            return oZ7qYn;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
            return null;
        }
    }

    public static final /* synthetic */ void eLbhX59K(Bv3FS bv3FS) {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return;
        }
        try {
            oZ7qYn = bv3FS;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
        }
    }

    public static final /* synthetic */ AtomicBoolean eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return null;
        }
        try {
            return rjljd6i;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
            return null;
        }
    }

    public final Class ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return this.eszJ2B0a;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final Object zDWsfFRp(String str, List list) {
        Object objIvfTYNl;
        Object objIvfTYNl2;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            Object objIvfTYNl3 = VVpVRy.ivfTYNl(this.eszJ2B0a, this.eLbhX59K, null, new Object[0]);
            if (objIvfTYNl3 == null || (objIvfTYNl = VVpVRy.ivfTYNl(this.aXYSYCVY, this.zDWsfFRp, objIvfTYNl3, str)) == null || (objIvfTYNl2 = VVpVRy.ivfTYNl(this.aXYSYCVY, this.ivfTYNl, objIvfTYNl, list)) == null) {
                return null;
            }
            return VVpVRy.ivfTYNl(this.aXYSYCVY, this.osx7Pl0E, objIvfTYNl2, new Object[0]);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }
}
