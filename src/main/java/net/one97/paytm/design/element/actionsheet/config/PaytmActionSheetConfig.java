package net.one97.paytm.design.element.actionsheet.config;

import Mc.AAnYcst;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0013J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lnet/one97/paytm/design/element/actionsheet/config/PaytmActionSheetConfig;", "Landroid/os/Parcelable;", "LMc/AAnYcst;", "type", "Lnet/one97/paytm/design/element/actionsheet/config/HeaderConfig;", "headerConfig", "", "Lnet/one97/paytm/design/element/actionsheet/config/PaytmActionSheetAction;", "actions", "<init>", "(LMc/AAnYcst;Lnet/one97/paytm/design/element/actionsheet/config/HeaderConfig;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "LMc/AAnYcst;", "getType", "()LMc/AAnYcst;", "vo5p9AUA", "Lnet/one97/paytm/design/element/actionsheet/config/HeaderConfig;", "getHeaderConfig", "()Lnet/one97/paytm/design/element/actionsheet/config/HeaderConfig;", "gmzPK", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmActionSheetConfig implements Parcelable {
    public static final Parcelable.Creator<PaytmActionSheetConfig> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final List actions;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final AAnYcst type;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final HeaderConfig headerConfig;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaytmActionSheetConfig[] newArray(int i10) {
            return new PaytmActionSheetConfig[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaytmActionSheetConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AAnYcst aAnYcstValueOf = AAnYcst.valueOf(parcel.readString());
            HeaderConfig headerConfigCreateFromParcel = parcel.readInt() == 0 ? null : HeaderConfig.CREATOR.createFromParcel(parcel);
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(PaytmActionSheetAction.CREATOR.createFromParcel(parcel));
            }
            return new PaytmActionSheetConfig(aAnYcstValueOf, headerConfigCreateFromParcel, arrayList);
        }
    }

    public PaytmActionSheetConfig(AAnYcst type, HeaderConfig headerConfig, List actions) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.type = type;
        this.headerConfig = headerConfig;
        this.actions = actions;
        if (type == AAnYcst.LIST && headerConfig == null) {
            throw new IllegalArgumentException("HeaderConfig is required when type is LIST");
        }
        if (actions.size() < 1 || actions.size() > 8) {
            throw new IllegalArgumentException("Minimum 1 action and Maximum 8 actions are allowed");
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmActionSheetConfig)) {
            return false;
        }
        PaytmActionSheetConfig paytmActionSheetConfig = (PaytmActionSheetConfig) other;
        return this.type == paytmActionSheetConfig.type && Intrinsics.areEqual(this.headerConfig, paytmActionSheetConfig.headerConfig) && Intrinsics.areEqual(this.actions, paytmActionSheetConfig.actions);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        HeaderConfig headerConfig = this.headerConfig;
        return ((iHashCode + (headerConfig == null ? 0 : headerConfig.hashCode())) * 31) + this.actions.hashCode();
    }

    public String toString() {
        return "PaytmActionSheetConfig(type=" + this.type + ", headerConfig=" + this.headerConfig + ", actions=" + this.actions + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        HeaderConfig headerConfig = this.headerConfig;
        if (headerConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            headerConfig.writeToParcel(dest, flags);
        }
        List list = this.actions;
        dest.writeInt(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((PaytmActionSheetAction) it2.next()).writeToParcel(dest, flags);
        }
    }
}
