package androidx.activity;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UjGBKKw {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final Function1 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.activity.UjGBKKw$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0283MY3jR extends Lambda implements Function1 {
            public static final C0283MY3jR INSTANCE = new C0283MY3jR();

            public C0283MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Resources resources) {
                Intrinsics.checkNotNullParameter(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ UjGBKKw aXYSYCVY(MY3jR mY3jR, int i10, int i11, Function1 function1, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                function1 = C0283MY3jR.INSTANCE;
            }
            return mY3jR.eszJ2B0a(i10, i11, function1);
        }

        public final UjGBKKw eszJ2B0a(int i10, int i11, Function1 detectDarkMode) {
            Intrinsics.checkNotNullParameter(detectDarkMode, "detectDarkMode");
            return new UjGBKKw(i10, i11, 0, detectDarkMode, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ UjGBKKw(int i10, int i11, int i12, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, function1);
    }

    public final Function1 aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int ivfTYNl(boolean z10) {
        if (this.eLbhX59K == 0) {
            return 0;
        }
        return z10 ? this.aXYSYCVY : this.eszJ2B0a;
    }

    public final int zDWsfFRp(boolean z10) {
        return z10 ? this.aXYSYCVY : this.eszJ2B0a;
    }

    public UjGBKKw(int i10, int i11, int i12, Function1 function1) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = function1;
    }
}
