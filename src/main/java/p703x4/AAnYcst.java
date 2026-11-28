package p703x4;

import Oa.zP.COsHXoE;
import androidx.paging.CWlPQz9u;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst implements B3.MY3jR {

    /* JADX INFO: renamed from: x4.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2329AAnYcst extends AAnYcst {
        public static final C2329AAnYcst eszJ2B0a = new C2329AAnYcst();

        public C2329AAnYcst() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C2329AAnYcst);
        }

        public int hashCode() {
            return 703771145;
        }

        public String toString() {
            return "HideMapperError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends AAnYcst {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(List shimmerDetails) {
            super(null);
            Intrinsics.checkNotNullParameter(shimmerDetails, "shimmerDetails");
            this.eszJ2B0a = shimmerDetails;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AXWzg4r) && Intrinsics.areEqual(this.eszJ2B0a, ((AXWzg4r) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowReceiverVpaShimmer(shimmerDetails=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends AAnYcst {
        public final ContactDetail aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;
        public final MPCChatSourceTracker ivfTYNl;
        public final Boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(int i10, ContactDetail payee, boolean z10, Boolean bool, MPCChatSourceTracker sourceTracker) {
            super(null);
            Intrinsics.checkNotNullParameter(payee, "payee");
            Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = payee;
            this.eLbhX59K = z10;
            this.zDWsfFRp = bool;
            this.ivfTYNl = sourceTracker;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final MPCChatSourceTracker eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bv3FS)) {
                return false;
            }
            Bv3FS bv3FS = (Bv3FS) obj;
            return this.eszJ2B0a == bv3FS.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY) && this.eLbhX59K == bv3FS.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, bv3FS.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, bv3FS.ivfTYNl);
        }

        public final ContactDetail eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
            Boolean bool = this.zDWsfFRp;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.ivfTYNl.hashCode();
        }

        public final Boolean ivfTYNl() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "ResolveAndLaunchFlow(transferMode=" + this.eszJ2B0a + ", payee=" + this.aXYSYCVY + ", shouldOverrideCustomerIDPriority=" + this.eLbhX59K + ", isEnteredMobileNo=" + this.zDWsfFRp + ", sourceTracker=" + this.ivfTYNl + ")";
        }

        public final int zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends AAnYcst {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        public GU39Hcg() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GU39Hcg);
        }

        public int hashCode() {
            return 2062722379;
        }

        public String toString() {
            return "RemoveMapperData";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends AAnYcst {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(List updatedMapperList) {
            super(null);
            Intrinsics.checkNotNullParameter(updatedMapperList, "updatedMapperList");
            this.eszJ2B0a = updatedMapperList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Gyx10a) && Intrinsics.areEqual(this.eszJ2B0a, ((Gyx10a) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetUpdatedMapperList(updatedMapperList=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends AAnYcst {
        public static final HicDZW eszJ2B0a = new HicDZW();

        public HicDZW() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HicDZW);
        }

        public int hashCode() {
            return -1677528781;
        }

        public String toString() {
            return "RemoveMerchantMapperData";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends AAnYcst {
        public static final JQAVH eszJ2B0a = new JQAVH();

        public JQAVH() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof JQAVH);
        }

        public int hashCode() {
            return -973334613;
        }

        public String toString() {
            return "RemovePersonalMapperData";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends AAnYcst {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public Jg4Z0Io9(String str, String str2) {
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
            if (!(obj instanceof Jg4Z0Io9)) {
                return false;
            }
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jg4Z0Io9.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jg4Z0Io9.aXYSYCVY);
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
            return "UpdateMapperData(contactNumber=" + this.eszJ2B0a + ", contactName=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends AAnYcst {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(List shimmerDetails) {
            super(null);
            Intrinsics.checkNotNullParameter(shimmerDetails, "shimmerDetails");
            this.eszJ2B0a = shimmerDetails;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof JmXmcSi) && Intrinsics.areEqual(this.eszJ2B0a, ((JmXmcSi) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ToggleMapperShimmerLoading(shimmerDetails=" + this.eszJ2B0a + COsHXoE.fTGp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AAnYcst {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public LNd998w() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return -544117482;
        }

        public String toString() {
            return "OnClearError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends AAnYcst {
        public static final Lx1jI eszJ2B0a = new Lx1jI();

        public Lx1jI() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Lx1jI);
        }

        public int hashCode() {
            return -2030919550;
        }

        public String toString() {
            return "RemoveReceiverVpaData";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return 1161902545;
        }

        public String toString() {
            return "HideContacts";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AAnYcst {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public N1vNRFSd() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof N1vNRFSd);
        }

        public int hashCode() {
            return 546978693;
        }

        public String toString() {
            return "OnRecentsFound";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends AAnYcst {
        public static final NUIvmoc eszJ2B0a = new NUIvmoc();

        public NUIvmoc() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NUIvmoc);
        }

        public int hashCode() {
            return 1327168486;
        }

        public String toString() {
            return "ShowFavError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends AAnYcst {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;
        public final boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(int i10, int i11, String query, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(query, "query");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = query;
            this.zDWsfFRp = z10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof O5Z56VT6)) {
                return false;
            }
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
            return this.eszJ2B0a == o5z56vt6.eszJ2B0a && this.aXYSYCVY == o5z56vt6.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, o5z56vt6.eLbhX59K) && this.zDWsfFRp == o5z56vt6.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "ShowNewMobileNumber(title=" + this.eszJ2B0a + ", subtitle=" + this.aXYSYCVY + ", query=" + this.eLbhX59K + ", isInviteUser=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 376668429;
        }

        public String toString() {
            return "HideNewMobileNumber";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(List mapperDetails, boolean z10, boolean z11) {
            super(null);
            Intrinsics.checkNotNullParameter(mapperDetails, "mapperDetails");
            this.eszJ2B0a = mapperDetails;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SFMiYa)) {
                return false;
            }
            SFMiYa sFMiYa = (SFMiYa) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, sFMiYa.eszJ2B0a) && this.aXYSYCVY == sFMiYa.aXYSYCVY && this.eLbhX59K == sFMiYa.eLbhX59K;
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "SetMapperData(mapperDetails=" + this.eszJ2B0a + ", showPersonalDetails=" + this.aXYSYCVY + ", showMerchantDetails=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends AAnYcst {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(List details) {
            super(null);
            Intrinsics.checkNotNullParameter(details, "details");
            this.eszJ2B0a = details;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof U080F) && Intrinsics.areEqual(this.eszJ2B0a, ((U080F) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetReceiverVpaDetails(details=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends AAnYcst {
        public final boolean aXYSYCVY;
        public final CWlPQz9u eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(CWlPQz9u recents, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(recents, "recents");
            this.eszJ2B0a = recents;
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

        public final CWlPQz9u eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "SetRecentsData(recents=" + this.eszJ2B0a + ", scrollToTop=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends AAnYcst {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(List contacts) {
            super(null);
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            this.eszJ2B0a = contacts;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VVpVRy) && Intrinsics.areEqual(this.eszJ2B0a, ((VVpVRy) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SetContactsData(contacts=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AAnYcst {
        public final SFMiYa eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(SFMiYa receiverData) {
            super(null);
            Intrinsics.checkNotNullParameter(receiverData, "receiverData");
            this.eszJ2B0a = receiverData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.eszJ2B0a, ((W7Cnq5) obj).eszJ2B0a);
        }

        public final SFMiYa eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "RemoveContactDataAndRefreshAdapter(receiverData=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AAnYcst {
        public final p703x4.N1vNRFSd eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(p703x4.N1vNRFSd error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.eszJ2B0a = error;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final p703x4.N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OnSearchListError(error=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
