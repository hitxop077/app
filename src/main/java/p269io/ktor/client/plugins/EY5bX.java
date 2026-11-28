package p269io.ktor.client.plugins;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX {
    public static final p499qa.MY3jR ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(0 == true ? 1 : 0);
    public Long aXYSYCVY;
    public Long eLbhX59K;
    public Long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EY5bX.class);
        try {
            kTypeTypeOf = Reflection.typeOf(EY5bX.class);
        } catch (Throwable unused) {
        }
        ivfTYNl = new p499qa.MY3jR("TimeoutConfiguration", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public /* synthetic */ EY5bX(Long l10, Long l11, Long l12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : l11, (i10 & 4) != 0 ? null : l12);
    }

    public final Long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void dUI84(Long l10) {
        this.eLbhX59K = eszJ2B0a(l10);
    }

    public final Long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EY5bX.class != obj.getClass()) {
            return false;
        }
        EY5bX eY5bX = (EY5bX) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, eY5bX.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, eY5bX.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, eY5bX.eLbhX59K);
    }

    public final Long eszJ2B0a(Long l10) {
        if (l10 == null || l10.longValue() > 0) {
            return l10;
        }
        throw new IllegalArgumentException("Only positive timeout values are allowed, for infinite timeout use HttpTimeout.INFINITE_TIMEOUT_MS");
    }

    public int hashCode() {
        Long l10 = this.eszJ2B0a;
        int iHashCode = (l10 != null ? l10.hashCode() : 0) * 31;
        Long l11 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (l11 != null ? l11.hashCode() : 0)) * 31;
        Long l12 = this.eLbhX59K;
        return iHashCode2 + (l12 != null ? l12.hashCode() : 0);
    }

    public final void ivfTYNl(Long l10) {
        this.aXYSYCVY = eszJ2B0a(l10);
    }

    public final void osx7Pl0E(Long l10) {
        this.eszJ2B0a = eszJ2B0a(l10);
    }

    public final Long zDWsfFRp() {
        return this.eLbhX59K;
    }

    public EY5bX(Long l10, Long l11, Long l12) {
        this.eszJ2B0a = 0L;
        this.aXYSYCVY = 0L;
        this.eLbhX59K = 0L;
        osx7Pl0E(l10);
        ivfTYNl(l11);
        dUI84(l12);
    }
}
