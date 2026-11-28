package com.paytmbank.contactDiscovery;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends NUIvmoc {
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
    public static final class MY3jR extends NUIvmoc {
        public final Throwable eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Throwable exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.eszJ2B0a = exception;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(exception=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ NUIvmoc(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public NUIvmoc() {
    }
}
