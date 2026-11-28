package net.one97.paytm.common.entity.chat.sourcetracker;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Js\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCPulseFlow;", "Lnet/one97/paytm/common/entity/IJRDataModel;", TxnTagBottomSheetV3.EVENT_CATEGORY, "", "label1", "label2", "label3", "label4", "label5", "label6", "label7", "label8", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEventCategory", "()Ljava/lang/String;", "getLabel1", "getLabel2", "getLabel3", "getLabel4", "getLabel5", "getLabel6", "getLabel7", "getLabel8", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MPCPulseFlow implements IJRDataModel {
    private final String eventCategory;
    private final String label1;
    private final String label2;
    private final String label3;
    private final String label4;
    private final String label5;
    private final String label6;
    private final String label7;
    private final String label8;

    public MPCPulseFlow(String eventCategory, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        this.eventCategory = eventCategory;
        this.label1 = str;
        this.label2 = str2;
        this.label3 = str3;
        this.label4 = str4;
        this.label5 = str5;
        this.label6 = str6;
        this.label7 = str7;
        this.label8 = str8;
    }

    public static /* synthetic */ MPCPulseFlow copy$default(MPCPulseFlow mPCPulseFlow, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mPCPulseFlow.eventCategory;
        }
        if ((i10 & 2) != 0) {
            str2 = mPCPulseFlow.label1;
        }
        if ((i10 & 4) != 0) {
            str3 = mPCPulseFlow.label2;
        }
        if ((i10 & 8) != 0) {
            str4 = mPCPulseFlow.label3;
        }
        if ((i10 & 16) != 0) {
            str5 = mPCPulseFlow.label4;
        }
        if ((i10 & 32) != 0) {
            str6 = mPCPulseFlow.label5;
        }
        if ((i10 & 64) != 0) {
            str7 = mPCPulseFlow.label6;
        }
        if ((i10 & 128) != 0) {
            str8 = mPCPulseFlow.label7;
        }
        if ((i10 & 256) != 0) {
            str9 = mPCPulseFlow.label8;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return mPCPulseFlow.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel1() {
        return this.label1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel2() {
        return this.label2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabel3() {
        return this.label3;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabel4() {
        return this.label4;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLabel5() {
        return this.label5;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLabel6() {
        return this.label6;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLabel7() {
        return this.label7;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabel8() {
        return this.label8;
    }

    public final MPCPulseFlow copy(String eventCategory, String label1, String label2, String label3, String label4, String label5, String label6, String label7, String label8) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        return new MPCPulseFlow(eventCategory, label1, label2, label3, label4, label5, label6, label7, label8);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCPulseFlow)) {
            return false;
        }
        MPCPulseFlow mPCPulseFlow = (MPCPulseFlow) other;
        return Intrinsics.areEqual(this.eventCategory, mPCPulseFlow.eventCategory) && Intrinsics.areEqual(this.label1, mPCPulseFlow.label1) && Intrinsics.areEqual(this.label2, mPCPulseFlow.label2) && Intrinsics.areEqual(this.label3, mPCPulseFlow.label3) && Intrinsics.areEqual(this.label4, mPCPulseFlow.label4) && Intrinsics.areEqual(this.label5, mPCPulseFlow.label5) && Intrinsics.areEqual(this.label6, mPCPulseFlow.label6) && Intrinsics.areEqual(this.label7, mPCPulseFlow.label7) && Intrinsics.areEqual(this.label8, mPCPulseFlow.label8);
    }

    public final String getEventCategory() {
        return this.eventCategory;
    }

    public final String getLabel1() {
        return this.label1;
    }

    public final String getLabel2() {
        return this.label2;
    }

    public final String getLabel3() {
        return this.label3;
    }

    public final String getLabel4() {
        return this.label4;
    }

    public final String getLabel5() {
        return this.label5;
    }

    public final String getLabel6() {
        return this.label6;
    }

    public final String getLabel7() {
        return this.label7;
    }

    public final String getLabel8() {
        return this.label8;
    }

    public int hashCode() {
        int iHashCode = this.eventCategory.hashCode() * 31;
        String str = this.label1;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label2;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label3;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.label4;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label5;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.label6;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.label7;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.label8;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "MPCPulseFlow(eventCategory=" + this.eventCategory + ", label1=" + this.label1 + ", label2=" + this.label2 + ", label3=" + this.label3 + ", label4=" + this.label4 + ", label5=" + this.label5 + ", label6=" + this.label6 + ", label7=" + this.label7 + ", label8=" + this.label8 + ")";
    }
}
