package p217h2;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Gyx10a {
        public final int eszJ2B0a;

        public AAnYcst(int i10) {
            super(null);
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "BottomSpaceItem(id=" + this.eszJ2B0a + ")";
        }

        public /* synthetic */ AAnYcst(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 97998 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Gyx10a {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String id2) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            this.eszJ2B0a = id2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Divider(id=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Gyx10a {
        public final List aXYSYCVY;
        public final long eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, List views) {
            super(null);
            Intrinsics.checkNotNullParameter(views, "views");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = views;
        }

        public final List aXYSYCVY() {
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
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final long eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (Long.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Ad(id=" + this.eszJ2B0a + ", views=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Gyx10a {
        public final int eszJ2B0a;

        public N1vNRFSd(int i10) {
            super(null);
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && this.eszJ2B0a == ((N1vNRFSd) obj).eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "TopSpaceItem(id=" + this.eszJ2B0a + ")";
        }

        public /* synthetic */ N1vNRFSd(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 97999 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Gyx10a {
        public final U080F aXYSYCVY;
        public final String eLbhX59K;
        public final VI3TfJlk eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean osx7Pl0E;
        public final boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(VI3TfJlk channel, U080F mpcChannel, String str, boolean z10, boolean z11, boolean z12) {
            super(null);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(mpcChannel, "mpcChannel");
            this.eszJ2B0a = channel;
            this.aXYSYCVY = mpcChannel;
            this.eLbhX59K = str;
            this.zDWsfFRp = z10;
            this.ivfTYNl = z11;
            this.osx7Pl0E = z12;
        }

        public final U080F aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(RFQ3AA8.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytm.android.chat.bean.ChatHomeItem.ChannelItem");
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && this.zDWsfFRp == rfq3aa8.zDWsfFRp && this.ivfTYNl == rfq3aa8.ivfTYNl && this.osx7Pl0E == rfq3aa8.osx7Pl0E;
        }

        public final VI3TfJlk eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.eLbhX59K;
            return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
        }

        public final boolean ivfTYNl() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "ChannelItem(channel=" + this.eszJ2B0a + ", mpcChannel=" + this.aXYSYCVY + ", lastMessageTimeStamp=" + this.eLbhX59K + ", showBusinessTag=" + this.zDWsfFRp + ", showVerifiedTick=" + this.ivfTYNl + ", supportTwoLineTitle=" + this.osx7Pl0E + ")";
        }

        public final boolean zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    public /* synthetic */ Gyx10a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Gyx10a() {
    }
}
