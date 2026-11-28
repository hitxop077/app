package androidx.lifecycle;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FsJiNjAN {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public cw5y61kk.AAnYcst aXYSYCVY;
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Object obj) {
            return cw5y61kk.RFQ3AA8.eszJ2B0a(obj);
        }

        public final FsJiNjAN eszJ2B0a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new FsJiNjAN();
            }
            ClassLoader classLoader = FsJiNjAN.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            bundle.setClassLoader(classLoader);
            return new FsJiNjAN(sw8h7mi.RFQ3AA8.eImdmIyv(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle)));
        }

        public MY3jR() {
        }
    }

    public FsJiNjAN(Map initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.eszJ2B0a = new LinkedHashMap();
        this.aXYSYCVY = new cw5y61kk.AAnYcst(initialState);
    }

    public final sw8h7mi.W7Cnq5.AAnYcst aXYSYCVY() {
        return this.aXYSYCVY.eLbhX59K();
    }

    public final void eLbhX59K(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (eLbhX59K.aXYSYCVY(obj)) {
            Object obj2 = this.eszJ2B0a.get(key);
            AfGFIA afGFIA = obj2 instanceof AfGFIA ? (AfGFIA) obj2 : null;
            if (afGFIA != null) {
                afGFIA.setValue(obj);
            }
            this.aXYSYCVY.osx7Pl0E(key, obj);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't put value with type ");
        Intrinsics.checkNotNull(obj);
        sb2.append(obj.getClass());
        sb2.append(" into saved state");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final Object eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.aXYSYCVY.aXYSYCVY(key);
    }

    public FsJiNjAN() {
        this.eszJ2B0a = new LinkedHashMap();
        this.aXYSYCVY = new cw5y61kk.AAnYcst(null, 1, 0 == true ? 1 : 0);
    }
}
