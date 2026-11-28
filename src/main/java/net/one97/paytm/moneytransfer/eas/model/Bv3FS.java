package net.one97.paytm.moneytransfer.eas.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Bv3FS {
    public final Object aXYSYCVY;
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Bv3FS {
        /* JADX WARN: Illegal instructions before constructor call */
        public AAnYcst(Object obj) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            super(obj, defaultConstructorMarker, 2, defaultConstructorMarker);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Bv3FS {
        /* JADX WARN: Illegal instructions before constructor call */
        public MY3jR(Object error) {
            Intrinsics.checkNotNullParameter(error, "error");
            DefaultConstructorMarker defaultConstructorMarker = null;
            super(defaultConstructorMarker, error, 1, defaultConstructorMarker);
        }
    }

    public /* synthetic */ Bv3FS(Object obj, Object obj2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, obj2);
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public Bv3FS(Object obj, Object obj2) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
    }

    public /* synthetic */ Bv3FS(Object obj, Object obj2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : obj2, null);
    }
}
