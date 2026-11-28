package En;

import Cb.FjjWA4N;
import Cb.HUwff;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: En.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*+B5\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010 R0\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b(\u0010\"\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'¨\u0006,"}, d2 = {"LEn/Bv3FS;", "", "", "seen0", "", "storefrontUiType", "", "filterItems", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "zDWsfFRp", "(LEn/Bv3FS;LBb/LNd998w;LAb/XbU7b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "eLbhX59K", "setStorefrontUiType", "(Ljava/lang/String;)V", "getStorefrontUiType$annotations", "()V", "aXYSYCVY", "Ljava/util/List;", "()Ljava/util/List;", "setFilterItems", "(Ljava/util/List;)V", "getFilterItems$annotations", "Companion", "MY3jR", "AAnYcst", "sf-multiplatform_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PropertiesData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] eLbhX59K = {null, new Cb.N1vNRFSd(HUwff.eszJ2B0a)};

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    public List filterItems;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    public String storefrontUiType;

    /* JADX INFO: renamed from: En.Bv3FS$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PropertiesData(int i10, String str, List list, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.storefrontUiType = null;
        } else {
            this.storefrontUiType = str;
        }
        if ((i10 & 2) == 0) {
            this.filterItems = null;
        } else {
            this.filterItems = list;
        }
    }

    public static final /* synthetic */ void zDWsfFRp(PropertiesData self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = eLbhX59K;
        if (output.rtsRj(serialDesc, 0) || self.storefrontUiType != null) {
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.storefrontUiType);
        }
        if (!output.rtsRj(serialDesc, 1) && self.filterItems == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 1, aAnYcstArr[1], self.filterItems);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getFilterItems() {
        return this.filterItems;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertiesData)) {
            return false;
        }
        PropertiesData propertiesData = (PropertiesData) other;
        return Intrinsics.areEqual(this.storefrontUiType, propertiesData.storefrontUiType) && Intrinsics.areEqual(this.filterItems, propertiesData.filterItems);
    }

    public int hashCode() {
        String str = this.storefrontUiType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.filterItems;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PropertiesData(storefrontUiType=" + this.storefrontUiType + ", filterItems=" + this.filterItems + ")";
    }
}
