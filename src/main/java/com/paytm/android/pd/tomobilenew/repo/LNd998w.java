package com.paytm.android.pd.tomobilenew.repo;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LNd998w {
        public final Long aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String reason, Long l10) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = l10;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final Long eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Long l10 = this.aXYSYCVY;
            return iHashCode + (l10 == null ? 0 : l10.hashCode());
        }

        public String toString() {
            return "Miss(reason=" + this.eszJ2B0a + ", ageSeconds=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ AAnYcst(String str, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : l10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends LNd998w {
        public final long aXYSYCVY;
        public final long eLbhX59K;
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List suggestions, long j10, long j11) {
            super(null);
            Intrinsics.checkNotNullParameter(suggestions, "suggestions");
            this.eszJ2B0a = suggestions;
            this.aXYSYCVY = j10;
            this.eLbhX59K = j11;
        }

        public final long aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final List eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "Hit(suggestions=" + this.eszJ2B0a + ", ageSeconds=" + this.aXYSYCVY + ", generation=" + this.eLbhX59K + ")";
        }
    }

    public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public LNd998w() {
    }
}
