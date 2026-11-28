package androidx.datastore.core;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XR9Xco {
        public final kotlinx.coroutines.H8UuVVi aXYSYCVY;
        public final ItX6BnZf eLbhX59K;
        public final Function2 eszJ2B0a;
        public final CoroutineContext zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function2 transform, kotlinx.coroutines.H8UuVVi ack, ItX6BnZf itX6BnZf, CoroutineContext callerContext) {
            super(null);
            Intrinsics.checkNotNullParameter(transform, "transform");
            Intrinsics.checkNotNullParameter(ack, "ack");
            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.eszJ2B0a = transform;
            this.aXYSYCVY = ack;
            this.eLbhX59K = itX6BnZf;
            this.zDWsfFRp = callerContext;
        }

        public final CoroutineContext aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public ItX6BnZf eLbhX59K() {
            return this.eLbhX59K;
        }

        public final kotlinx.coroutines.H8UuVVi eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public final Function2 zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ XR9Xco(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public XR9Xco() {
    }
}
