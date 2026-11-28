package Zk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LNd998w {
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LNd998w {
        public static final AAnYcst aXYSYCVY = new AAnYcst();

        public AAnYcst() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: renamed from: Zk.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0262LNd998w extends LNd998w {
        public final int aXYSYCVY;

        public C0262LNd998w(int i10) {
            super(i10, null);
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends LNd998w {
        public static final MY3jR aXYSYCVY = new MY3jR();

        public MY3jR() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends LNd998w {
        public final String aXYSYCVY;
        public final int eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String balance, int i10) {
            super(i10, null);
            Intrinsics.checkNotNullParameter(balance, "balance");
            this.aXYSYCVY = balance;
            this.eLbhX59K = i10;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K;
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + Integer.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "ShowBalance(balance=" + this.aXYSYCVY + ", index=" + this.eLbhX59K + ")";
        }
    }

    public /* synthetic */ LNd998w(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public LNd998w(int i10) {
        this.eszJ2B0a = i10;
    }

    public /* synthetic */ LNd998w(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? -1 : i10, null);
    }
}
