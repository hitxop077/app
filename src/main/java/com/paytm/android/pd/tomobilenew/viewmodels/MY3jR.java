package com.paytm.android.pd.tomobilenew.viewmodels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String title, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.eszJ2B0a = title;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public /* synthetic */ AAnYcst(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1149MY3jR extends MY3jR {
        public static final int aXYSYCVY = com.paytm.android.pd.tomobile.entity.W7Cnq5.$stable;
        public final com.paytm.android.pd.tomobile.entity.W7Cnq5 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1149MY3jR(com.paytm.android.pd.tomobile.entity.W7Cnq5 channel) {
            super(null);
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.eszJ2B0a = channel;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1149MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C1149MY3jR) obj).eszJ2B0a);
        }

        public final com.paytm.android.pd.tomobile.entity.W7Cnq5 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Channel(channel=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
