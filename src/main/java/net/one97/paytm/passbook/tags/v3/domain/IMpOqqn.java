package net.one97.paytm.passbook.tags.v3.domain;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IMpOqqn {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return 1811624132;
        }

        public String toString() {
            return "EditTagClearFocusHandled";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements IMpOqqn {
        public static final Bv3FS eszJ2B0a = new Bv3FS();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Bv3FS);
        }

        public int hashCode() {
            return -1067371872;
        }

        public String toString() {
            return "ShowMinCharError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements IMpOqqn {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GU39Hcg);
        }

        public int hashCode() {
            return 1662126253;
        }

        public String toString() {
            return "HideSearch";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements IMpOqqn {
        public final String eszJ2B0a;

        public HicDZW(String searchQuery) {
            Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
            this.eszJ2B0a = searchQuery;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && Intrinsics.areEqual(this.eszJ2B0a, ((HicDZW) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SearchQueryChanged(searchQuery=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements IMpOqqn {
        public final net.one97.paytm.passbook.tags.v3.AAnYcst eszJ2B0a;

        public JQAVH(net.one97.paytm.passbook.tags.v3.AAnYcst tagData) {
            Intrinsics.checkNotNullParameter(tagData, "tagData");
            this.eszJ2B0a = tagData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof JQAVH) && Intrinsics.areEqual(this.eszJ2B0a, ((JQAVH) obj).eszJ2B0a);
        }

        public final net.one97.paytm.passbook.tags.v3.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SelectTag(tagData=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements IMpOqqn {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return -306891643;
        }

        public String toString() {
            return "EditTagNoResultsCreateOwnClicked";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements IMpOqqn {
        public final net.one97.paytm.passbook.tags.v3.AAnYcst eszJ2B0a;

        public Lx1jI(net.one97.paytm.passbook.tags.v3.AAnYcst tagData) {
            Intrinsics.checkNotNullParameter(tagData, "tagData");
            this.eszJ2B0a = tagData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Lx1jI) && Intrinsics.areEqual(this.eszJ2B0a, ((Lx1jI) obj).eszJ2B0a);
        }

        public final net.one97.paytm.passbook.tags.v3.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SelectTagFromSearch(tagData=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements IMpOqqn {
        public final String eszJ2B0a;

        public MY3jR(String tagName) {
            Intrinsics.checkNotNullParameter(tagName, "tagName");
            this.eszJ2B0a = tagName;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "CreateAndSelectTag(tagName=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements IMpOqqn {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof N1vNRFSd);
        }

        public int hashCode() {
            return -1667393871;
        }

        public String toString() {
            return "EditTagSearchBoxClicked";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements IMpOqqn {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 976284038;
        }

        public String toString() {
            return "EditTagHideKeyboardHandled";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements IMpOqqn {
        public static final SFMiYa eszJ2B0a = new SFMiYa();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SFMiYa);
        }

        public int hashCode() {
            return 774077487;
        }

        public String toString() {
            return "TagPayment";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements IMpOqqn {
        public final boolean eszJ2B0a;

        public U080F(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof U080F) && this.eszJ2B0a == ((U080F) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "TagPaymentClicked(hasNetwork=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements IMpOqqn {
        public static final VVpVRy eszJ2B0a = new VVpVRy();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof VVpVRy);
        }

        public int hashCode() {
            return 2094173736;
        }

        public String toString() {
            return "ShowSearch";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements IMpOqqn {
        public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof W7Cnq5);
        }

        public int hashCode() {
            return 417761625;
        }

        public String toString() {
            return "EditTagSubmitFromQuery";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements IMpOqqn {
        public static final XbU7b eszJ2B0a = new XbU7b();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof XbU7b);
        }

        public int hashCode() {
            return -135557927;
        }

        public String toString() {
            return "EditTagSearchFocusHandled";
        }
    }
}
