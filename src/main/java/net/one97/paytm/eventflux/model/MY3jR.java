package net.one97.paytm.eventflux.model;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final int aXYSYCVY;

        public AAnYcst(int i10) {
            super(2, null);
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && this.aXYSYCVY == ((AAnYcst) obj).aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "RemoveWithAPIResponseAfterTimeInterval(localTxnValidity=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.eventflux.model.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1623MY3jR extends MY3jR {
        public static final C1623MY3jR aXYSYCVY = new C1623MY3jR();

        public C1623MY3jR() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

        public RFQ3AA8() {
            super(0, null);
        }
    }

    public /* synthetic */ MY3jR(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }
}
