package com.paytm.android.chat.managers.connectivity;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SFMiYa {
        public final U080F aXYSYCVY;
        public final boolean eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, U080F socketProvider) {
            super(null);
            Intrinsics.checkNotNullParameter(socketProvider, "socketProvider");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = socketProvider;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ConnectionEstablished(isReconnect=" + this.eszJ2B0a + ", socketProvider=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends SFMiYa {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        public GU39Hcg() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SFMiYa {
        public static final HicDZW eszJ2B0a = new HicDZW();

        public HicDZW() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SFMiYa {
        public final U080F eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(U080F socketProvider) {
            super(null);
            Intrinsics.checkNotNullParameter(socketProvider, "socketProvider");
            this.eszJ2B0a = socketProvider;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && this.eszJ2B0a == ((LNd998w) obj).eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Disconnected(socketProvider=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SFMiYa {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SFMiYa {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public N1vNRFSd() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SFMiYa {
        public final U080F aXYSYCVY;
        public final Throwable eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Throwable th2, U080F socketProvider) {
            super(null);
            Intrinsics.checkNotNullParameter(socketProvider, "socketProvider");
            this.eszJ2B0a = th2;
            this.aXYSYCVY = socketProvider;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public int hashCode() {
            Throwable th2 = this.eszJ2B0a;
            return ((th2 == null ? 0 : th2.hashCode()) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ConnectionFailed(error=" + this.eszJ2B0a + ", socketProvider=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SFMiYa {
        public final Throwable eszJ2B0a;

        public W7Cnq5(Throwable th2) {
            super(null);
            this.eszJ2B0a = th2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.eszJ2B0a, ((W7Cnq5) obj).eszJ2B0a);
        }

        public int hashCode() {
            Throwable th2 = this.eszJ2B0a;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        public String toString() {
            return "RegisterFailed(error=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SFMiYa {
        public static final XbU7b eszJ2B0a = new XbU7b();

        public XbU7b() {
            super(null);
        }
    }

    public /* synthetic */ SFMiYa(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public SFMiYa() {
    }
}
