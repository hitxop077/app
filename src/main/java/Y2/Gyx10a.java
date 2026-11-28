package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverBankDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Gyx10a {
        public final String aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final ChatUserType ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final ReceiverBankDetails rjljd6i;
        public final ReceiverUserState zDWsfFRp;

        public /* synthetic */ AAnYcst(String str, String str2, String str3, ReceiverUserState receiverUserState, ChatUserType chatUserType, String str4, boolean z10, String str5, ReceiverBankDetails receiverBankDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i10 & 8) != 0 ? null : receiverUserState, (i10 & 16) != 0 ? null : chatUserType, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : receiverBankDetails);
        }

        public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, String str, String str2, String str3, ReceiverUserState receiverUserState, ChatUserType chatUserType, String str4, boolean z10, String str5, ReceiverBankDetails receiverBankDetails, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aAnYcst.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                str2 = aAnYcst.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                str3 = aAnYcst.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                receiverUserState = aAnYcst.zDWsfFRp;
            }
            if ((i10 & 16) != 0) {
                chatUserType = aAnYcst.ivfTYNl;
            }
            if ((i10 & 32) != 0) {
                str4 = aAnYcst.osx7Pl0E;
            }
            if ((i10 & 64) != 0) {
                z10 = aAnYcst.dUI84;
            }
            if ((i10 & 128) != 0) {
                str5 = aAnYcst.oZ7qYn;
            }
            if ((i10 & 256) != 0) {
                receiverBankDetails = aAnYcst.rjljd6i;
            }
            String str6 = str5;
            ReceiverBankDetails receiverBankDetails2 = receiverBankDetails;
            String str7 = str4;
            boolean z11 = z10;
            ChatUserType chatUserType2 = chatUserType;
            String str8 = str3;
            return aAnYcst.eszJ2B0a(str, str2, str8, receiverUserState, chatUserType2, str7, z11, str6, receiverBankDetails2);
        }

        public final String dUI84() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.dUI84;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && this.dUI84 == aAnYcst.dUI84 && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i);
        }

        public final AAnYcst eszJ2B0a(String str, String str2, String payClickId, ReceiverUserState receiverUserState, ChatUserType chatUserType, String str3, boolean z10, String str4, ReceiverBankDetails receiverBankDetails) {
            Intrinsics.checkNotNullParameter(payClickId, "payClickId");
            return new AAnYcst(str, str2, payClickId, receiverUserState, chatUserType, str3, z10, str4, receiverBankDetails);
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.aXYSYCVY;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31;
            ReceiverUserState receiverUserState = this.zDWsfFRp;
            int iHashCode3 = (iHashCode2 + (receiverUserState == null ? 0 : receiverUserState.hashCode())) * 31;
            ChatUserType chatUserType = this.ivfTYNl;
            int iHashCode4 = (iHashCode3 + (chatUserType == null ? 0 : chatUserType.hashCode())) * 31;
            String str3 = this.osx7Pl0E;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.dUI84)) * 31;
            String str4 = this.oZ7qYn;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            ReceiverBankDetails receiverBankDetails = this.rjljd6i;
            return iHashCode6 + (receiverBankDetails != null ? receiverBankDetails.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.oZ7qYn;
        }

        public final ReceiverBankDetails oZ7qYn() {
            return this.rjljd6i;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public final String qLLw0g() {
            return this.eszJ2B0a;
        }

        public final ReceiverUserState rjljd6i() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "LoadingCompleted(verifiedName=" + this.eszJ2B0a + ", primaryLinkedBankName=" + this.aXYSYCVY + ", payClickId=" + this.eLbhX59K + ", receiverUserState=" + this.zDWsfFRp + ", type=" + this.ivfTYNl + ", identifier=" + this.osx7Pl0E + ", fromPay=" + this.dUI84 + ", mid=" + this.oZ7qYn + ", receiverBankDetails=" + this.rjljd6i + ")";
        }

        public final String zDWsfFRp() {
            return this.osx7Pl0E;
        }

        public final ChatUserType zPJpxWz() {
            return this.ivfTYNl;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, String payClickId, ReceiverUserState receiverUserState, ChatUserType chatUserType, String str3, boolean z10, String str4, ReceiverBankDetails receiverBankDetails) {
            super(null);
            Intrinsics.checkNotNullParameter(payClickId, "payClickId");
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = payClickId;
            this.zDWsfFRp = receiverUserState;
            this.ivfTYNl = chatUserType;
            this.osx7Pl0E = str3;
            this.dUI84 = z10;
            this.oZ7qYn = str4;
            this.rjljd6i = receiverBankDetails;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Gyx10a {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String source) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = source;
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
            return "RefIdGenerated(source=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Gyx10a {
        public final String aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final Lx1jI zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String payClickId, String str, boolean z10, Lx1jI errorType) {
            super(null);
            Intrinsics.checkNotNullParameter(payClickId, "payClickId");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.eszJ2B0a = payClickId;
            this.aXYSYCVY = str;
            this.eLbhX59K = z10;
            this.zDWsfFRp = errorType;
        }

        public final Lx1jI aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "CompleteWithError(payClickId=" + this.eszJ2B0a + ", errorMsg=" + this.aXYSYCVY + ", fromPay=" + this.eLbhX59K + ", errorType=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(String str, String str2, boolean z10, Lx1jI lx1jI, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? Lx1jI.UNKNOWN : lx1jI);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Gyx10a {
        public final boolean aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String payClickId, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(payClickId, "payClickId");
            this.eszJ2B0a = payClickId;
            this.aXYSYCVY = z10;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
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

        public final boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "LoadingDataFromMT(payClickId=" + this.eszJ2B0a + ", fromPay=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ RFQ3AA8(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? false : z10);
        }
    }

    public /* synthetic */ Gyx10a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Gyx10a() {
    }
}
