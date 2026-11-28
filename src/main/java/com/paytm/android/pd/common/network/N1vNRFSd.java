package com.paytm.android.pd.common.network;

import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends N1vNRFSd {
        public final Object eszJ2B0a;

        public AAnYcst(Object obj) {
            super(null);
            this.eszJ2B0a = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        public final String aXYSYCVY;
        public final NetworkCustomError.ErrorType eLbhX59K;
        public final String eszJ2B0a;

        public /* synthetic */ MY3jR(String str, String str2, NetworkCustomError.ErrorType errorType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : errorType);
        }

        public final NetworkCustomError.ErrorType aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            NetworkCustomError.ErrorType errorType = this.eLbhX59K;
            return iHashCode + (errorType == null ? 0 : errorType.hashCode());
        }

        public String toString() {
            return "Error(code=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", errorType=" + this.eLbhX59K + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String code, String message, NetworkCustomError.ErrorType errorType) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = code;
            this.aXYSYCVY = message;
            this.eLbhX59K = errorType;
        }
    }

    public /* synthetic */ N1vNRFSd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public N1vNRFSd() {
    }
}
