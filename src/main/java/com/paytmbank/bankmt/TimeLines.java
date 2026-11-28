package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: renamed from: com.paytmbank.bankmt.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/paytmbank/bankmt/AAnYcst;", "Lcom/paytmbank/bankmt/Mxizm49z;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytmbank/bankmt/GMtmhHQ;", "b", "Lcom/paytmbank/bankmt/GMtmhHQ;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()Lcom/paytmbank/bankmt/GMtmhHQ;", SFAsyncDataSourceManager.DESTINATION_HEADER, "", "Lcom/paytmbank/bankmt/AfGFIA;", "c", "Ljava/util/List;", "()Ljava/util/List;", "instructions", "Lcom/paytmbank/bankmt/KpPYc30;", "d", "messages", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TimeLines extends Mxizm49z {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private final Header header;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("instructions")
    private final List<Instruction> instructions;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("messages")
    private final List<Message> messages;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getMessages() {
        return this.messages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeLines)) {
            return false;
        }
        TimeLines timeLines = (TimeLines) other;
        return Intrinsics.areEqual(this.header, timeLines.header) && Intrinsics.areEqual(this.instructions, timeLines.instructions) && Intrinsics.areEqual(this.messages, timeLines.messages);
    }

    public int hashCode() {
        return (((this.header.hashCode() * 31) + this.instructions.hashCode()) * 31) + this.messages.hashCode();
    }

    public String toString() {
        return "TimeLines(header=" + this.header + ", instructions=" + this.instructions + ", messages=" + this.messages + ")";
    }
}
