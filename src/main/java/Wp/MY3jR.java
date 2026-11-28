package Wp;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static final C0226MY3jR eszJ2B0a = new C0226MY3jR(null);

    /* JADX INFO: renamed from: Wp.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0226MY3jR {
        public /* synthetic */ C0226MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(String gratificationType) {
            Intrinsics.checkNotNullParameter(gratificationType, "gratificationType");
            Yp.MY3jR.C0248MY3jR c0248MY3jR = Yp.MY3jR.eszJ2B0a;
            return Intrinsics.areEqual(gratificationType, c0248MY3jR.eszJ2B0a()) || Intrinsics.areEqual(gratificationType, c0248MY3jR.aXYSYCVY()) || Intrinsics.areEqual(gratificationType, "COINS") || Intrinsics.areEqual(gratificationType, "UPI") || Intrinsics.areEqual(gratificationType, "PPBL") || Intrinsics.areEqual(gratificationType, "GV_CASHBACK") || Intrinsics.areEqual(gratificationType, "PG_CASHBACK") || Intrinsics.areEqual(gratificationType, "GOLDCOINS");
        }

        public C0226MY3jR() {
        }
    }
}
