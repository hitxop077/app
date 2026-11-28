package com.paytm.android.pd.tomobile.managers.contacts;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List contacts) {
            super(null);
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            this.eszJ2B0a = contacts;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "FilteredContacts(contacts=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobile.managers.contacts.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1109MY3jR extends MY3jR {
        public final String aXYSYCVY;
        public final boolean eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1109MY3jR(boolean z10, String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = title;
        }

        public final boolean aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1109MY3jR)) {
                return false;
            }
            C1109MY3jR c1109MY3jR = (C1109MY3jR) obj;
            return this.eszJ2B0a == c1109MY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, c1109MY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "DefaultContactsState(isContactPermissionGranted=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public final boolean eszJ2B0a;

        public RFQ3AA8(boolean z10) {
            super(null);
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && this.eszJ2B0a == ((RFQ3AA8) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "NoFilteredContacts(isContactPermissionGranted=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
