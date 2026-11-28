package net.one97.paytm.packageScanner;

import androidx.recyclerview.widget.JQAVH;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.packageScanner.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/packageScanner/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "pckg_name", "mode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/packageScanner/RFQ3AA8;", "toString", "Ljava/lang/String;", "getPckg_name", "getMode", "Companion", "AAnYcst", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteAppDataModel extends IJRPaytmDataModel {
    public static final int $stable = 0;
    private static final JQAVH.XbU7b DIFF_CALLBACK = new MY3jR();

    @SerializedName("mode")
    private final String mode;

    @SerializedName("pckg_name")
    private final String pckg_name;

    /* JADX INFO: renamed from: net.one97.paytm.packageScanner.RFQ3AA8$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH.XbU7b {
        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(RemoteAppDataModel oldItem, RemoteAppDataModel newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getPckg_name() == newItem.getPckg_name();
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(RemoteAppDataModel oldItem, RemoteAppDataModel newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.equals(newItem);
        }
    }

    public /* synthetic */ RemoteAppDataModel(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "BLOCK" : str2);
    }

    public static /* synthetic */ RemoteAppDataModel copy$default(RemoteAppDataModel remoteAppDataModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = remoteAppDataModel.pckg_name;
        }
        if ((i10 & 2) != 0) {
            str2 = remoteAppDataModel.mode;
        }
        return remoteAppDataModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPckg_name() {
        return this.pckg_name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final RemoteAppDataModel copy(String pckg_name, String mode) {
        Intrinsics.checkNotNullParameter(pckg_name, "pckg_name");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new RemoteAppDataModel(pckg_name, mode);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        RemoteAppDataModel remoteAppDataModel = (RemoteAppDataModel) other;
        return Intrinsics.areEqual(remoteAppDataModel != null ? remoteAppDataModel.pckg_name : null, this.pckg_name);
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getPckg_name() {
        return this.pckg_name;
    }

    public int hashCode() {
        return this.pckg_name.hashCode();
    }

    public String toString() {
        return "RemoteAppDataModel(pckg_name=" + this.pckg_name + ", mode=" + this.mode + ")";
    }

    public RemoteAppDataModel(String pckg_name, String mode) {
        Intrinsics.checkNotNullParameter(pckg_name, "pckg_name");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.pckg_name = pckg_name;
        this.mode = mode;
    }
}
