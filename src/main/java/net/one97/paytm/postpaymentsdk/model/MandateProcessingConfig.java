package net.one97.paytm.postpaymentsdk.model;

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
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/MandateProcessingConfig;", "Landroid/os/Parcelable;", "", "screenName", "", "showTimerAfterSec", "totalTimerDurationSec", "", "Lnet/one97/paytm/postpaymentsdk/model/MandateTimerPhase;", "timerPhases", "Lnet/one97/paytm/postpaymentsdk/model/MandateFallbackData;", "fallbackData", "<init>", "(Ljava/lang/String;IILjava/util/List;Lnet/one97/paytm/postpaymentsdk/model/MandateFallbackData;)V", "remainingSeconds", "zDWsfFRp", "(I)Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getScreenName", "vo5p9AUA", "I", "aXYSYCVY", "gmzPK", "eLbhX59K", "zYD7SXW6", "Ljava/util/List;", "getTimerPhases", "()Ljava/util/List;", "xINpNt2d", "Lnet/one97/paytm/postpaymentsdk/model/MandateFallbackData;", "eszJ2B0a", "()Lnet/one97/paytm/postpaymentsdk/model/MandateFallbackData;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateProcessingConfig implements Parcelable {
    public static final Parcelable.Creator<MandateProcessingConfig> CREATOR = new MY3jR();
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final int totalTimerDurationSec;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String screenName;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final int showTimerAfterSec;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final MandateFallbackData fallbackData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final List timerPhases;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final MandateProcessingConfig[] newArray(int i10) {
            return new MandateProcessingConfig[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final MandateProcessingConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                arrayList.add(MandateTimerPhase.CREATOR.createFromParcel(parcel));
            }
            return new MandateProcessingConfig(string, i10, i11, arrayList, parcel.readInt() == 0 ? null : MandateFallbackData.CREATOR.createFromParcel(parcel));
        }
    }

    public MandateProcessingConfig(String str, int i10, int i11, List timerPhases, MandateFallbackData mandateFallbackData) {
        Intrinsics.checkNotNullParameter(timerPhases, "timerPhases");
        this.screenName = str;
        this.showTimerAfterSec = i10;
        this.totalTimerDurationSec = i11;
        this.timerPhases = timerPhases;
        this.fallbackData = mandateFallbackData;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int getShowTimerAfterSec() {
        return this.showTimerAfterSec;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final int getTotalTimerDurationSec() {
        return this.totalTimerDurationSec;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateProcessingConfig)) {
            return false;
        }
        MandateProcessingConfig mandateProcessingConfig = (MandateProcessingConfig) other;
        return Intrinsics.areEqual(this.screenName, mandateProcessingConfig.screenName) && this.showTimerAfterSec == mandateProcessingConfig.showTimerAfterSec && this.totalTimerDurationSec == mandateProcessingConfig.totalTimerDurationSec && Intrinsics.areEqual(this.timerPhases, mandateProcessingConfig.timerPhases) && Intrinsics.areEqual(this.fallbackData, mandateProcessingConfig.fallbackData);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final MandateFallbackData getFallbackData() {
        return this.fallbackData;
    }

    public int hashCode() {
        String str = this.screenName;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.showTimerAfterSec)) * 31) + Integer.hashCode(this.totalTimerDurationSec)) * 31) + this.timerPhases.hashCode()) * 31;
        MandateFallbackData mandateFallbackData = this.fallbackData;
        return iHashCode + (mandateFallbackData != null ? mandateFallbackData.hashCode() : 0);
    }

    public String toString() {
        return "MandateProcessingConfig(screenName=" + this.screenName + ", showTimerAfterSec=" + this.showTimerAfterSec + ", totalTimerDurationSec=" + this.totalTimerDurationSec + ", timerPhases=" + this.timerPhases + ", fallbackData=" + this.fallbackData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.screenName);
        dest.writeInt(this.showTimerAfterSec);
        dest.writeInt(this.totalTimerDurationSec);
        List list = this.timerPhases;
        dest.writeInt(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((MandateTimerPhase) it2.next()).writeToParcel(dest, flags);
        }
        MandateFallbackData mandateFallbackData = this.fallbackData;
        if (mandateFallbackData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mandateFallbackData.writeToParcel(dest, flags);
        }
    }

    public final String zDWsfFRp(int remainingSeconds) {
        Object next;
        Iterator it2 = this.timerPhases.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            MandateTimerPhase mandateTimerPhase = (MandateTimerPhase) next;
            int minRemaining = mandateTimerPhase.getMinRemaining();
            if (remainingSeconds <= mandateTimerPhase.getMaxRemaining() && minRemaining <= remainingSeconds) {
                break;
            }
        }
        MandateTimerPhase mandateTimerPhase2 = (MandateTimerPhase) next;
        if (mandateTimerPhase2 != null) {
            return mandateTimerPhase2.getSubtitle();
        }
        return null;
    }
}
