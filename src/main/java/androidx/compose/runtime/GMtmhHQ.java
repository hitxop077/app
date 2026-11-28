package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ extends HUx1xD {
    public final ZKBAd aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Gyx10a.oyaOvpOs("Unexpected call to default provider");
            throw new KotlinNothingValueException();
        }
    }

    public GMtmhHQ(Function1 function1) {
        super(MY3jR.INSTANCE);
        this.aXYSYCVY = new ZKBAd(function1);
    }

    @Override // androidx.compose.runtime.XR9Xco
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public ZKBAd eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.runtime.HUx1xD
    public HTDmd eLbhX59K(Object obj) {
        return new HTDmd(this, obj, obj == null, null, null, null, true);
    }
}
