package net.one97.paytm.upi.onboarding.profile.adhaar.utils;

import Yn.XbU7b;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b2\b\u0086\b\u0018\u0000 R2\u00020\u0001:\u0001SB\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0015\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u001eJ\u001a\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b<\u0010=\u0012\u0004\bB\u0010C\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bF\u0010=\u0012\u0004\bI\u0010C\u001a\u0004\bG\u0010?\"\u0004\bH\u0010AR.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bJ\u0010=\u0012\u0004\bM\u0010C\u001a\u0004\bK\u0010?\"\u0004\bL\u0010AR\"\u0010\u0014\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00109\u001a\u0004\bO\u0010;\"\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;", "Landroid/os/Parcelable;", "", ViewHolderFactory.TYPE_TEXT_HEADER, "subHeading", "LYn/XbU7b;", "statusType", "", "imageIcon", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/ButtonDetails;", "primaryButton", "secondaryButton", "", "showCloseIcon", "Lkotlin/Function0;", "", "onCloseClick", "enableBack", "onBackClick", "onGreyAreaClick", "showErrorIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;LYn/XbU7b;ILnet/one97/paytm/upi/onboarding/profile/adhaar/utils/ButtonDetails;Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/ButtonDetails;ZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "oZ7qYn", "vo5p9AUA", "jAM6dcNA", "gmzPK", "LYn/XbU7b;", "rJCQt16", "()LYn/XbU7b;", "zYD7SXW6", "I", "rjljd6i", "xINpNt2d", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/ButtonDetails;", "uTIfLNK0", "()Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/ButtonDetails;", "fdmP9GD", "uYRSwDm", "vskcqLTQ", "Z", "yxejkub", "()Z", "pz7TsV", "Lkotlin/jvm/functions/Function0;", "qLLw0g", "()Lkotlin/jvm/functions/Function0;", "setOnCloseClick", "(Lkotlin/jvm/functions/Function0;)V", "getOnCloseClick$annotations", "()V", "dNE3s", "dUI84", "i2VlO", "zPJpxWz", "setOnBackClick", "getOnBackClick$annotations", "zigsCJW", "q1ORKN", "setOnGreyAreaClick", "getOnGreyAreaClick$annotations", "ca3iT", "mTWLV", "setShowErrorIcon", "(Z)V", "CREATOR", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AOTPBottomSheetDetails implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public boolean showErrorIcon;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final boolean enableBack;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final ButtonDetails secondaryButton;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final XbU7b statusType;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public Function0 onBackClick;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String heading;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public Function0 onCloseClick;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String subHeading;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final boolean showCloseIcon;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final ButtonDetails primaryButton;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final int imageIcon;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public Function0 onGreyAreaClick;

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public AOTPBottomSheetDetails[] newArray(int i10) {
            return new AOTPBottomSheetDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AOTPBottomSheetDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AOTPBottomSheetDetails(parcel);
        }

        public Companion() {
        }
    }

    public AOTPBottomSheetDetails(String heading, String subHeading, XbU7b statusType, int i10, ButtonDetails buttonDetails, ButtonDetails buttonDetails2, boolean z10, Function0 onCloseClick, boolean z11, Function0 onBackClick, Function0 onGreyAreaClick, boolean z12) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(statusType, "statusType");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        this.heading = heading;
        this.subHeading = subHeading;
        this.statusType = statusType;
        this.imageIcon = i10;
        this.primaryButton = buttonDetails;
        this.secondaryButton = buttonDetails2;
        this.showCloseIcon = z10;
        this.onCloseClick = onCloseClick;
        this.enableBack = z11;
        this.onBackClick = onBackClick;
        this.onGreyAreaClick = onGreyAreaClick;
        this.showErrorIcon = z12;
    }

    public static final Unit ivfTYNl() {
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E() {
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final boolean getEnableBack() {
        return this.enableBack;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AOTPBottomSheetDetails)) {
            return false;
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails = (AOTPBottomSheetDetails) other;
        return Intrinsics.areEqual(this.heading, aOTPBottomSheetDetails.heading) && Intrinsics.areEqual(this.subHeading, aOTPBottomSheetDetails.subHeading) && this.statusType == aOTPBottomSheetDetails.statusType && this.imageIcon == aOTPBottomSheetDetails.imageIcon && Intrinsics.areEqual(this.primaryButton, aOTPBottomSheetDetails.primaryButton) && Intrinsics.areEqual(this.secondaryButton, aOTPBottomSheetDetails.secondaryButton) && this.showCloseIcon == aOTPBottomSheetDetails.showCloseIcon && Intrinsics.areEqual(this.onCloseClick, aOTPBottomSheetDetails.onCloseClick) && this.enableBack == aOTPBottomSheetDetails.enableBack && Intrinsics.areEqual(this.onBackClick, aOTPBottomSheetDetails.onBackClick) && Intrinsics.areEqual(this.onGreyAreaClick, aOTPBottomSheetDetails.onGreyAreaClick) && this.showErrorIcon == aOTPBottomSheetDetails.showErrorIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((this.heading.hashCode() * 31) + this.subHeading.hashCode()) * 31) + this.statusType.hashCode()) * 31) + Integer.hashCode(this.imageIcon)) * 31;
        ButtonDetails buttonDetails = this.primaryButton;
        int iHashCode2 = (iHashCode + (buttonDetails == null ? 0 : buttonDetails.hashCode())) * 31;
        ButtonDetails buttonDetails2 = this.secondaryButton;
        return ((((((((((((iHashCode2 + (buttonDetails2 != null ? buttonDetails2.hashCode() : 0)) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31) + this.onCloseClick.hashCode()) * 31) + Boolean.hashCode(this.enableBack)) * 31) + this.onBackClick.hashCode()) * 31) + this.onGreyAreaClick.hashCode()) * 31) + Boolean.hashCode(this.showErrorIcon);
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final boolean getShowErrorIcon() {
        return this.showErrorIcon;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final Function0 getOnGreyAreaClick() {
        return this.onGreyAreaClick;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final Function0 getOnCloseClick() {
        return this.onCloseClick;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final XbU7b getStatusType() {
        return this.statusType;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final int getImageIcon() {
        return this.imageIcon;
    }

    public String toString() {
        return "AOTPBottomSheetDetails(heading=" + this.heading + ", subHeading=" + this.subHeading + ", statusType=" + this.statusType + ", imageIcon=" + this.imageIcon + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ", showCloseIcon=" + this.showCloseIcon + ", onCloseClick=" + this.onCloseClick + ", enableBack=" + this.enableBack + ", onBackClick=" + this.onBackClick + ", onGreyAreaClick=" + this.onGreyAreaClick + ", showErrorIcon=" + this.showErrorIcon + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final ButtonDetails getPrimaryButton() {
        return this.primaryButton;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final ButtonDetails getSecondaryButton() {
        return this.secondaryButton;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.heading);
        parcel.writeString(this.subHeading);
        parcel.writeSerializable(this.statusType);
        parcel.writeInt(this.imageIcon);
        parcel.writeParcelable(this.primaryButton, flags);
        parcel.writeParcelable(this.secondaryButton, flags);
        parcel.writeByte(this.showCloseIcon ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableBack ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showErrorIcon ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final Function0 getOnBackClick() {
        return this.onBackClick;
    }

    public /* synthetic */ AOTPBottomSheetDetails(String str, String str2, XbU7b xbU7b, int i10, ButtonDetails buttonDetails, ButtonDetails buttonDetails2, boolean z10, Function0 function0, boolean z11, Function0 function1, Function0 function2, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, xbU7b, i10, (i11 & 16) != 0 ? null : buttonDetails, (i11 & 32) != 0 ? null : buttonDetails2, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? new Function0() { // from class: Yn.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AOTPBottomSheetDetails.zDWsfFRp();
            }
        } : function0, (i11 & 256) != 0 ? false : z11, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new Function0() { // from class: Yn.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AOTPBottomSheetDetails.ivfTYNl();
            }
        } : function1, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? new Function0() { // from class: Yn.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AOTPBottomSheetDetails.osx7Pl0E();
            }
        } : function2, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? true : z12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AOTPBottomSheetDetails(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.onboarding.profile.adhaar.utils.StatusType");
        this(str, str2, (XbU7b) serializable, parcel.readInt(), (ButtonDetails) parcel.readParcelable(ButtonDetails.class.getClassLoader()), (ButtonDetails) parcel.readParcelable(ButtonDetails.class.getClassLoader()), parcel.readByte() != 0, null, parcel.readByte() != 0, null, null, parcel.readByte() != 0, 1664, null);
    }
}
