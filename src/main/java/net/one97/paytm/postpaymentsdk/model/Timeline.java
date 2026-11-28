package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010#R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00066"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/Timeline;", "Landroid/os/Parcelable;", "", "imageurl", "title", "message", "Ljava/util/ArrayList;", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "Lkotlin/collections/ArrayList;", "ctas", "Lnet/one97/paytm/postpaymentsdk/model/enum/TimeLineNodeStatus;", "nodeStatusRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lnet/one97/paytm/postpaymentsdk/model/enum/TimeLineNodeStatus;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "aXYSYCVY", "setImageurl", "(Ljava/lang/String;)V", "vo5p9AUA", "ivfTYNl", "setTitle", "gmzPK", "eLbhX59K", "setMessage", "zYD7SXW6", "Ljava/util/ArrayList;", "eszJ2B0a", "()Ljava/util/ArrayList;", "setCtas", "(Ljava/util/ArrayList;)V", "xINpNt2d", "Lnet/one97/paytm/postpaymentsdk/model/enum/TimeLineNodeStatus;", "zDWsfFRp", "()Lnet/one97/paytm/postpaymentsdk/model/enum/TimeLineNodeStatus;", "setNodeStatusRes", "(Lnet/one97/paytm/postpaymentsdk/model/enum/TimeLineNodeStatus;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Timeline implements Parcelable {
    public static final Parcelable.Creator<Timeline> CREATOR = new MY3jR();
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String message;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String imageurl;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public TimeLineNodeStatus nodeStatusRes;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public ArrayList ctas;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final Timeline[] newArray(int i10) {
            return new Timeline[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Timeline createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(CTA.CREATOR.createFromParcel(parcel));
                }
            }
            return new Timeline(string, string2, string3, arrayList, parcel.readInt() != 0 ? TimeLineNodeStatus.valueOf(parcel.readString()) : null);
        }
    }

    public Timeline(String str, String title, String str2, ArrayList arrayList, TimeLineNodeStatus timeLineNodeStatus) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.imageurl = str;
        this.title = title;
        this.message = str2;
        this.ctas = arrayList;
        this.nodeStatusRes = timeLineNodeStatus;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getImageurl() {
        return this.imageurl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) other;
        return Intrinsics.areEqual(this.imageurl, timeline.imageurl) && Intrinsics.areEqual(this.title, timeline.title) && Intrinsics.areEqual(this.message, timeline.message) && Intrinsics.areEqual(this.ctas, timeline.ctas) && this.nodeStatusRes == timeline.nodeStatusRes;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final ArrayList getCtas() {
        return this.ctas;
    }

    public int hashCode() {
        String str = this.imageurl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList arrayList = this.ctas;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        TimeLineNodeStatus timeLineNodeStatus = this.nodeStatusRes;
        return iHashCode3 + (timeLineNodeStatus != null ? timeLineNodeStatus.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public String toString() {
        return "Timeline(imageurl=" + this.imageurl + ", title=" + this.title + ", message=" + this.message + ", ctas=" + this.ctas + ", nodeStatusRes=" + this.nodeStatusRes + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.imageurl);
        dest.writeString(this.title);
        dest.writeString(this.message);
        ArrayList arrayList = this.ctas;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((CTA) it2.next()).writeToParcel(dest, flags);
            }
        }
        TimeLineNodeStatus timeLineNodeStatus = this.nodeStatusRes;
        if (timeLineNodeStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(timeLineNodeStatus.name());
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final TimeLineNodeStatus getNodeStatusRes() {
        return this.nodeStatusRes;
    }
}
