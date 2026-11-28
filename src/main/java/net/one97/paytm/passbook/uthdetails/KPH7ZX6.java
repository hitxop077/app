package net.one97.paytm.passbook.uthdetails;

import Hg.PassbookTransactionHistoryResponse;
import Kg.Timeline;
import Kg.TimelineResponse;
import Mj.UpiSinglePspBankAccount;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class KPH7ZX6 implements net.one97.paytm.passbook.base.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends KPH7ZX6 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends KPH7ZX6 {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.eszJ2B0a = text;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.eszJ2B0a, ((Bv3FS) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetTertiaryMessage(text=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends KPH7ZX6 {
        public final PassbookTransactionHistoryResponse eszJ2B0a;

        public GU39Hcg(PassbookTransactionHistoryResponse passbookTransactionHistoryResponse) {
            super(null);
            this.eszJ2B0a = passbookTransactionHistoryResponse;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GU39Hcg) && Intrinsics.areEqual(this.eszJ2B0a, ((GU39Hcg) obj).eszJ2B0a);
        }

        public int hashCode() {
            PassbookTransactionHistoryResponse passbookTransactionHistoryResponse = this.eszJ2B0a;
            if (passbookTransactionHistoryResponse == null) {
                return 0;
            }
            return passbookTransactionHistoryResponse.hashCode();
        }

        public String toString() {
            return "SetPaymentSourcesList(passbookTransactionHistoryResponse=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends KPH7ZX6 {
        public final String aXYSYCVY;
        public final PassbookTransactionHistoryResponse eszJ2B0a;

        public Gyx10a(PassbookTransactionHistoryResponse passbookTransactionHistoryResponse, String str) {
            super(null);
            this.eszJ2B0a = passbookTransactionHistoryResponse;
            this.aXYSYCVY = str;
        }

        public final PassbookTransactionHistoryResponse aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Gyx10a)) {
                return false;
            }
            Gyx10a gyx10a = (Gyx10a) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gyx10a.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            PassbookTransactionHistoryResponse passbookTransactionHistoryResponse = this.eszJ2B0a;
            int iHashCode = (passbookTransactionHistoryResponse == null ? 0 : passbookTransactionHistoryResponse.hashCode()) * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "TransactionDetailsFailure(response=" + this.eszJ2B0a + ", errorMsg=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends KPH7ZX6 {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public /* synthetic */ HicDZW(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HicDZW)) {
                return false;
            }
            HicDZW hicDZW = (HicDZW) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.aXYSYCVY;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SetPrimaryMessage(text=" + this.eszJ2B0a + ", txnDescription=" + this.aXYSYCVY + ")";
        }

        public HicDZW(String str, String str2) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends KPH7ZX6 {
        public final ArrayList eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(ArrayList refIdsList) {
            super(null);
            Intrinsics.checkNotNullParameter(refIdsList, "refIdsList");
            this.eszJ2B0a = refIdsList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof JQAVH) && Intrinsics.areEqual(this.eszJ2B0a, ((JQAVH) obj).eszJ2B0a);
        }

        public final ArrayList eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetRefIdsList(refIdsList=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends KPH7ZX6 {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public LNd998w() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends KPH7ZX6 {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.eszJ2B0a = text;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Lx1jI) && Intrinsics.areEqual(this.eszJ2B0a, ((Lx1jI) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetSecondaryMessage(text=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends KPH7ZX6 {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String str, String str2) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }

        public final String aXYSYCVY() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.aXYSYCVY;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "FetchBankAccountDetails(ifsc=" + this.eszJ2B0a + ", bankAccNo=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends KPH7ZX6 {
        public final boolean aXYSYCVY;
        public final Object eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Object imageValue, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(imageValue, "imageValue");
            this.eszJ2B0a = imageValue;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && this.aXYSYCVY == n1vNRFSd.aXYSYCVY;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "SetFirstInstrumentImage(imageValue=" + this.eszJ2B0a + ", isAspectRatioMatched=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends KPH7ZX6 {
        public final PassbookTransactionHistoryResponse eszJ2B0a;

        public NUIvmoc(PassbookTransactionHistoryResponse passbookTransactionHistoryResponse) {
            super(null);
            this.eszJ2B0a = passbookTransactionHistoryResponse;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NUIvmoc) && Intrinsics.areEqual(this.eszJ2B0a, ((NUIvmoc) obj).eszJ2B0a);
        }

        public final PassbookTransactionHistoryResponse eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            PassbookTransactionHistoryResponse passbookTransactionHistoryResponse = this.eszJ2B0a;
            if (passbookTransactionHistoryResponse == null) {
                return 0;
            }
            return passbookTransactionHistoryResponse.hashCode();
        }

        public String toString() {
            return "TransactionDetailsSuccess(response=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends KPH7ZX6 {
        public static final int aXYSYCVY = UpiSinglePspBankAccount.$stable;
        public final UpiSinglePspBankAccount eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(UpiSinglePspBankAccount vpaSource) {
            super(null);
            Intrinsics.checkNotNullParameter(vpaSource, "vpaSource");
            this.eszJ2B0a = vpaSource;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof O5Z56VT6) && Intrinsics.areEqual(this.eszJ2B0a, ((O5Z56VT6) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "VPAFetched(vpaSource=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends KPH7ZX6 {
        public final NetworkCustomError eszJ2B0a;

        public RFQ3AA8(NetworkCustomError networkCustomError) {
            super(null);
            this.eszJ2B0a = networkCustomError;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final NetworkCustomError eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            NetworkCustomError networkCustomError = this.eszJ2B0a;
            if (networkCustomError == null) {
                return 0;
            }
            return networkCustomError.hashCode();
        }

        public String toString() {
            return "SSOTokenError(error=" + this.eszJ2B0a + ")";
        }

        public /* synthetic */ RFQ3AA8(NetworkCustomError networkCustomError, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : networkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends KPH7ZX6 {
        public final Timeline eszJ2B0a;

        public SFMiYa(Timeline timeline) {
            super(null);
            this.eszJ2B0a = timeline;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SFMiYa) && Intrinsics.areEqual(this.eszJ2B0a, ((SFMiYa) obj).eszJ2B0a);
        }

        public final Timeline eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Timeline timeline = this.eszJ2B0a;
            if (timeline == null) {
                return 0;
            }
            return timeline.hashCode();
        }

        public String toString() {
            return "ShowTimeLineShimmer(timeline=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends KPH7ZX6 {
        public final Timeline eszJ2B0a;

        public U080F(Timeline timeline) {
            super(null);
            this.eszJ2B0a = timeline;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof U080F) && Intrinsics.areEqual(this.eszJ2B0a, ((U080F) obj).eszJ2B0a);
        }

        public final Timeline eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Timeline timeline = this.eszJ2B0a;
            if (timeline == null) {
                return 0;
            }
            return timeline.hashCode();
        }

        public String toString() {
            return "TimeLineFailure(timeline=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends KPH7ZX6 {
        public final boolean aXYSYCVY;
        public final p597th.AAnYcst eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(p597th.AAnYcst response, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(response, "response");
            this.eszJ2B0a = response;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VI3TfJlk)) {
                return false;
            }
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, vI3TfJlk.eszJ2B0a) && this.aXYSYCVY == vI3TfJlk.aXYSYCVY;
        }

        public final p597th.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "TimeLineFetch(response=" + this.eszJ2B0a + ", showRetry=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends KPH7ZX6 {
        public final boolean aXYSYCVY;
        public final TimelineResponse eszJ2B0a;

        public VVpVRy(TimelineResponse timelineResponse, boolean z10) {
            super(null);
            this.eszJ2B0a = timelineResponse;
            this.aXYSYCVY = z10;
        }

        public final TimelineResponse aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VVpVRy)) {
                return false;
            }
            VVpVRy vVpVRy = (VVpVRy) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && this.aXYSYCVY == vVpVRy.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            TimelineResponse timelineResponse = this.eszJ2B0a;
            return ((timelineResponse == null ? 0 : timelineResponse.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "SetTimeLine(timeLine=" + this.eszJ2B0a + ", onlyTimeline=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends KPH7ZX6 {
        public final String eszJ2B0a;

        public W7Cnq5(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.eszJ2B0a, ((W7Cnq5) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "SetOptionalName(name=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends KPH7ZX6 {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public XbU7b(String str, String str2) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.aXYSYCVY;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SetFirstInstrumentNameInitial(nameInitial=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ KPH7ZX6(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public KPH7ZX6() {
    }
}
