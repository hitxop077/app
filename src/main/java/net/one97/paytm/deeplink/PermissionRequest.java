package net.one97.paytm.deeplink;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u001cR\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lnet/one97/paytm/deeplink/PermissionRequest;", "Landroid/os/Parcelable;", "", "", "permissions", "Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "consentType", "vertical", "screen", TxnTagBottomSheetV3.EVENT_CATEGORY, "<init>", "([Ljava/lang/String;Lcom/paytm/utility/permission/VVpVRy$MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "njNibPNp", "[Ljava/lang/String;", "eLbhX59K", "()[Ljava/lang/String;", "vo5p9AUA", "Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "getConsentType", "()Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "gmzPK", "Ljava/lang/String;", "osx7Pl0E", "()Ljava/lang/String;", "zYD7SXW6", "zDWsfFRp", "xINpNt2d", "aXYSYCVY", "eszJ2B0a", "consentTypeElseFallback", "", "ivfTYNl", "()Z", "showConsentDialog", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PermissionRequest implements Parcelable {
    public static final Parcelable.Creator<PermissionRequest> CREATOR = new MY3jR();
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String vertical;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String[] permissions;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final com.paytm.utility.permission.VVpVRy.MY3jR consentType;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String eventCategory;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String screen;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PermissionRequest[] newArray(int i10) {
            return new PermissionRequest[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PermissionRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PermissionRequest(parcel.createStringArray(), parcel.readInt() == 0 ? null : com.paytm.utility.permission.VVpVRy.MY3jR.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public PermissionRequest(String[] permissions, com.paytm.utility.permission.VVpVRy.MY3jR mY3jR, String vertical, String screen, String eventCategory) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        this.permissions = permissions;
        this.consentType = mY3jR;
        this.vertical = vertical;
        this.screen = screen;
        this.eventCategory = eventCategory;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String[] getPermissions() {
        return this.permissions;
    }

    public final com.paytm.utility.permission.VVpVRy.MY3jR eszJ2B0a() {
        com.paytm.utility.permission.VVpVRy.MY3jR mY3jR = this.consentType;
        return mY3jR == null ? com.paytm.utility.permission.VVpVRy.MY3jR.DEFAULT : mY3jR;
    }

    public final boolean ivfTYNl() {
        return this.consentType != null;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getVertical() {
        return this.vertical;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringArray(this.permissions);
        com.paytm.utility.permission.VVpVRy.MY3jR mY3jR = this.consentType;
        if (mY3jR == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(mY3jR.name());
        }
        dest.writeString(this.vertical);
        dest.writeString(this.screen);
        dest.writeString(this.eventCategory);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getScreen() {
        return this.screen;
    }
}
