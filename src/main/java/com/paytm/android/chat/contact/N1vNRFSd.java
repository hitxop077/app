package com.paytm.android.chat.contact;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class N1vNRFSd {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String displayName, String phoneNumber, String str) {
            super(displayName, null);
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            this.aXYSYCVY = displayName;
            this.eLbhX59K = phoneNumber;
            this.zDWsfFRp = str;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
        }

        public int hashCode() {
            int iHashCode = ((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Item(displayName=" + this.aXYSYCVY + ", phoneNumber=" + this.eLbhX59K + ", profileImageUrl=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String initial) {
            super(initial, null);
            Intrinsics.checkNotNullParameter(initial, "initial");
            this.aXYSYCVY = initial;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.aXYSYCVY, ((MY3jR) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Heading(initial=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ N1vNRFSd(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final boolean aXYSYCVY() {
        return this instanceof MY3jR;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public N1vNRFSd(String str) {
        this.eszJ2B0a = str;
    }
}
