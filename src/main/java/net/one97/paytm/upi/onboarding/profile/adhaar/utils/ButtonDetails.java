package net.one97.paytm.upi.onboarding.profile.adhaar.utils;

import Yn.N1vNRFSd;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001*B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/ButtonDetails;", "Landroid/os/Parcelable;", "", "text", "LYn/N1vNRFSd;", "buttonType", "Lkotlin/Function0;", "", "buttonClick", "<init>", "(Ljava/lang/String;LYn/N1vNRFSd;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "ivfTYNl", "vo5p9AUA", "LYn/N1vNRFSd;", "zDWsfFRp", "()LYn/N1vNRFSd;", "gmzPK", "Lkotlin/jvm/functions/Function0;", "eLbhX59K", "()Lkotlin/jvm/functions/Function0;", "getButtonClick$annotations", "()V", "CREATOR", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ButtonDetails implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final Function0 buttonClick;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String text;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final N1vNRFSd buttonType;

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonDetails$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ButtonDetails[] newArray(int i10) {
            return new ButtonDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ButtonDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ButtonDetails(parcel);
        }

        public Companion() {
        }
    }

    public ButtonDetails(String text, N1vNRFSd buttonType, Function0 buttonClick) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(buttonClick, "buttonClick");
        this.text = text;
        this.buttonType = buttonType;
        this.buttonClick = buttonClick;
    }

    public static final Unit aXYSYCVY() {
        return Unit.INSTANCE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Function0 getButtonClick() {
        return this.buttonClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonDetails)) {
            return false;
        }
        ButtonDetails buttonDetails = (ButtonDetails) other;
        return Intrinsics.areEqual(this.text, buttonDetails.text) && this.buttonType == buttonDetails.buttonType && Intrinsics.areEqual(this.buttonClick, buttonDetails.buttonClick);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + this.buttonType.hashCode()) * 31) + this.buttonClick.hashCode();
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public String toString() {
        return "ButtonDetails(text=" + this.text + ", buttonType=" + this.buttonType + ", buttonClick=" + this.buttonClick + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.text);
        parcel.writeSerializable(this.buttonType);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final N1vNRFSd getButtonType() {
        return this.buttonType;
    }

    public /* synthetic */ ButtonDetails(String str, N1vNRFSd n1vNRFSd, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, n1vNRFSd, (i10 & 4) != 0 ? new Function0() { // from class: Yn.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ButtonDetails.aXYSYCVY();
            }
        } : function0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ButtonDetails(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String strValueOf = String.valueOf(parcel.readString());
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonType");
        this(strValueOf, (N1vNRFSd) serializable, null, 4, null);
    }
}
