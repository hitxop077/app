package net.one97.paytm.passbook.caching.db.uthListing;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.uthListing.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001'BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b!\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b \u0010\u000eR\"\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\"\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lnet/one97/paytm/passbook/caching/db/uthListing/MY3jR;", "", "", "sourceTxnId", "", "instrumentType", "subInstrumentType", "identifier", CJRConstants.PASS_ACCT_TYPE, "logoUrl", "instrumentName", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "dUI84", "setSourceTxnId", "(Ljava/lang/String;)V", "aXYSYCVY", "Ljava/lang/Integer;", "ivfTYNl", "()Ljava/lang/Integer;", "eLbhX59K", "oZ7qYn", "zDWsfFRp", "osx7Pl0E", "I", "setId", "(I)V", "id", "rjljd6i", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UthInstrumentEntity {

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zPJpxWz = 8;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("instrumentType")
    private final Integer instrumentType;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("instrumentName")
    private final String instrumentName;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("subInstrumentType")
    private final Integer subInstrumentType;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("sourceTxnId")
    private String sourceTxnId;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private final String accountType;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public int id;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("logoUrl")
    private final String logoUrl;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("identifier")
    private final String identifier;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.uthListing.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List aXYSYCVY(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            ArrayList arrayList = new ArrayList();
            try {
                Object objFromJson = new Gson().fromJson(data, (Class<Object>) UthInstrumentEntity[].class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (UthInstrumentEntity uthInstrumentEntity : ArraysKt.toList((Object[]) objFromJson)) {
                    arrayList.add(new Mg.LksRT6(uthInstrumentEntity.getInstrumentType(), uthInstrumentEntity.getSubInstrumentType(), uthInstrumentEntity.getIdentifier(), uthInstrumentEntity.getAccountType(), uthInstrumentEntity.getLogoUrl(), uthInstrumentEntity.getInstrumentName()));
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            return arrayList;
        }

        public final List eszJ2B0a(List list, String sourceTxnId) {
            Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(Zg.MY3jR.eszJ2B0a.aXYSYCVY((Mg.LksRT6) it2.next(), sourceTxnId));
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    public UthInstrumentEntity(String sourceTxnId, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        this.sourceTxnId = sourceTxnId;
        this.instrumentType = num;
        this.subInstrumentType = num2;
        this.identifier = str;
        this.accountType = str2;
        this.logoUrl = str3;
        this.instrumentName = str4;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UthInstrumentEntity)) {
            return false;
        }
        UthInstrumentEntity uthInstrumentEntity = (UthInstrumentEntity) other;
        return Intrinsics.areEqual(this.sourceTxnId, uthInstrumentEntity.sourceTxnId) && Intrinsics.areEqual(this.instrumentType, uthInstrumentEntity.instrumentType) && Intrinsics.areEqual(this.subInstrumentType, uthInstrumentEntity.subInstrumentType) && Intrinsics.areEqual(this.identifier, uthInstrumentEntity.identifier) && Intrinsics.areEqual(this.accountType, uthInstrumentEntity.accountType) && Intrinsics.areEqual(this.logoUrl, uthInstrumentEntity.logoUrl) && Intrinsics.areEqual(this.instrumentName, uthInstrumentEntity.instrumentName);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    public int hashCode() {
        int iHashCode = this.sourceTxnId.hashCode() * 31;
        Integer num = this.instrumentType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.subInstrumentType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.identifier;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accountType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instrumentName;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Integer getInstrumentType() {
        return this.instrumentType;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final Integer getSubInstrumentType() {
        return this.subInstrumentType;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public String toString() {
        return "UthInstrumentEntity(sourceTxnId=" + this.sourceTxnId + ", instrumentType=" + this.instrumentType + ", subInstrumentType=" + this.subInstrumentType + ", identifier=" + this.identifier + ", accountType=" + this.accountType + ", logoUrl=" + this.logoUrl + ", instrumentName=" + this.instrumentName + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getInstrumentName() {
        return this.instrumentName;
    }
}
