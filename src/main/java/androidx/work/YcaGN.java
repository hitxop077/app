package androidx.work;

import android.content.Context;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class YcaGN {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public enum AAnYcst {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(Context context, RFQ3AA8 configuration) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            androidx.work.impl.ZQB7k.rtsRj(context, configuration);
        }

        public YcaGN eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            androidx.work.impl.ZQB7k zQB7kEImdmIyv = androidx.work.impl.ZQB7k.eImdmIyv(context);
            Intrinsics.checkNotNullExpressionValue(zQB7kEImdmIyv, "getInstance(context)");
            return zQB7kEImdmIyv;
        }

        public MY3jR() {
        }
    }

    public static void rtsRj(Context context, RFQ3AA8 rfq3aa8) {
        eszJ2B0a.aXYSYCVY(context, rfq3aa8);
    }

    public static YcaGN uYRSwDm(Context context) {
        return eszJ2B0a.eszJ2B0a(context);
    }

    public abstract O0DWnU aXYSYCVY(String str, Lx1jI lx1jI, List list);

    public abstract PGzD6265 dUI84(String str);

    public final O0DWnU eLbhX59K(IMpOqqn request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return zDWsfFRp(CollectionsKt.listOf(request));
    }

    public final O0DWnU eszJ2B0a(String uniqueWorkName, Lx1jI existingWorkPolicy, IMpOqqn request) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(request, "request");
        return aXYSYCVY(uniqueWorkName, existingWorkPolicy, CollectionsKt.listOf(request));
    }

    public abstract PGzD6265 ivfTYNl();

    public abstract kh5243.N1vNRFSd jAM6dcNA(String str);

    public abstract kh5243.N1vNRFSd mTWLV(String str);

    public abstract PGzD6265 oZ7qYn(UUID uuid);

    public abstract PGzD6265 osx7Pl0E(String str);

    public PGzD6265 q1ORKN(String uniqueWorkName, Lx1jI existingWorkPolicy, IMpOqqn request) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(request, "request");
        return uTIfLNK0(uniqueWorkName, existingWorkPolicy, CollectionsKt.listOf(request));
    }

    public abstract PGzD6265 qLLw0g(String str, JQAVH jqavh, Qq2TyU2J qq2TyU2J);

    public abstract androidx.lifecycle.ZKBAd rJCQt16(String str);

    public final PGzD6265 rjljd6i(CWlPQz9u request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return zPJpxWz(CollectionsKt.listOf(request));
    }

    public abstract PGzD6265 uTIfLNK0(String str, Lx1jI lx1jI, List list);

    public abstract androidx.lifecycle.ZKBAd yxejkub(UUID uuid);

    public abstract O0DWnU zDWsfFRp(List list);

    public abstract PGzD6265 zPJpxWz(List list);
}
