package com.paytm.android.pd.scanner.ui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Xad7syi {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final float eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Xad7syi aXYSYCVY(String str) {
            String string;
            Float floatOrNull;
            return new Xad7syi((str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || (floatOrNull = StringsKt.toFloatOrNull(string)) == null) ? 0.5f : floatOrNull.floatValue());
        }

        public final float eLbhX59K(float f10) {
            if (Float.isInfinite(f10) || Float.isNaN(f10)) {
                return 0.5f;
            }
            return RangesKt.coerceIn(f10, 0.0f, 2.0f);
        }

        public MY3jR() {
        }
    }

    public Xad7syi(float f10) {
        this.eszJ2B0a = aXYSYCVY.eLbhX59K(f10);
    }

    public final float aXYSYCVY(float f10) {
        return RangesKt.coerceAtLeast(eszJ2B0a(f10), 1.0f);
    }

    public final float eLbhX59K(float f10) {
        return f10 + this.eszJ2B0a;
    }

    public final float eszJ2B0a(float f10) {
        return f10 - this.eszJ2B0a;
    }
}
