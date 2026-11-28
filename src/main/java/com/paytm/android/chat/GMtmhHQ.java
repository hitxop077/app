package com.paytm.android.chat;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class GMtmhHQ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GMtmhHQ {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.eszJ2B0a = value;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "StringText(value=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends GMtmhHQ {
        public final List aXYSYCVY;
        public final int eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, List args) {
            super(null);
            Intrinsics.checkNotNullParameter(args, "args");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = args;
        }

        public final int aXYSYCVY() {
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
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final List eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ResourceText(value=" + this.eszJ2B0a + ", args=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ MY3jR(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i11 & 2) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    public /* synthetic */ GMtmhHQ(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public GMtmhHQ() {
    }
}
