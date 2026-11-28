package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new MY3jR();
    public PlaybackState ca3iT;
    public List dNE3s;
    public final int fdmP9GD;
    public final long gmzPK;
    public final long i2VlO;
    public final int njNibPNp;
    public final long pz7TsV;
    public final long vo5p9AUA;
    public final CharSequence vskcqLTQ;
    public final long xINpNt2d;
    public final float zYD7SXW6;
    public final Bundle zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static PlaybackState.CustomAction aXYSYCVY(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        public static void bsO5Vo(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        public static void c1pvtY(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
        }

        public static long dUI84(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        public static PlaybackState eLbhX59K(PlaybackState.Builder builder) {
            return builder.build();
        }

        public static void eszJ2B0a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        public static PlaybackState.CustomAction.Builder ivfTYNl(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
        }

        public static int jAM6dcNA(PlaybackState playbackState) {
            return playbackState.getState();
        }

        public static float mTWLV(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        public static void n84TFkA9(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        public static long oZ7qYn(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        public static String osx7Pl0E(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        public static void oyaOvpOs(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        public static Bundle q1ORKN(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        public static CharSequence qLLw0g(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        public static long rJCQt16(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        public static long rjljd6i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        public static void rtsRj(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        public static void sMxPLer(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static int uTIfLNK0(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        public static long uYRSwDm(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        public static CharSequence yxejkub(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        public static PlaybackState.Builder zDWsfFRp() {
            return new PlaybackState.Builder();
        }

        public static List<PlaybackState.CustomAction> zPJpxWz(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void aXYSYCVY(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static Bundle eszJ2B0a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }
    }

    public PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List list, long j14, Bundle bundle) {
        this.njNibPNp = i10;
        this.vo5p9AUA = j10;
        this.gmzPK = j11;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = j12;
        this.fdmP9GD = i11;
        this.vskcqLTQ = charSequence;
        this.pz7TsV = j13;
        this.dNE3s = new ArrayList(list);
        this.i2VlO = j14;
        this.zigsCJW = bundle;
    }

    public static PlaybackStateCompat eszJ2B0a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listZPJpxWz = AAnYcst.zPJpxWz(playbackState);
        if (listZPJpxWz != null) {
            arrayList = new ArrayList(listZPJpxWz.size());
            Iterator<PlaybackState.CustomAction> it2 = listZPJpxWz.iterator();
            while (it2.hasNext()) {
                arrayList.add(CustomAction.eszJ2B0a(it2.next()));
            }
        }
        Bundle bundleEszJ2B0a = RFQ3AA8.eszJ2B0a(playbackState);
        MediaSessionCompat.eszJ2B0a(bundleEszJ2B0a);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(AAnYcst.jAM6dcNA(playbackState), AAnYcst.rJCQt16(playbackState), AAnYcst.rjljd6i(playbackState), AAnYcst.mTWLV(playbackState), AAnYcst.dUI84(playbackState), 0, AAnYcst.qLLw0g(playbackState), AAnYcst.uYRSwDm(playbackState), arrayList, AAnYcst.oZ7qYn(playbackState), bundleEszJ2B0a);
        playbackStateCompat.ca3iT = playbackState;
        return playbackStateCompat;
    }

    public long aXYSYCVY() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int eLbhX59K() {
        return this.njNibPNp;
    }

    public String toString() {
        return "PlaybackState {state=" + this.njNibPNp + ", position=" + this.vo5p9AUA + ", buffered position=" + this.gmzPK + ", speed=" + this.zYD7SXW6 + ", updated=" + this.pz7TsV + ", actions=" + this.xINpNt2d + ", error code=" + this.fdmP9GD + ", error message=" + this.vskcqLTQ + ", custom actions=" + this.dNE3s + ", active item id=" + this.i2VlO + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp);
        parcel.writeLong(this.vo5p9AUA);
        parcel.writeFloat(this.zYD7SXW6);
        parcel.writeLong(this.pz7TsV);
        parcel.writeLong(this.gmzPK);
        parcel.writeLong(this.xINpNt2d);
        TextUtils.writeToParcel(this.vskcqLTQ, parcel, i10);
        parcel.writeTypedList(this.dNE3s);
        parcel.writeLong(this.i2VlO);
        parcel.writeBundle(this.zigsCJW);
        parcel.writeInt(this.fdmP9GD);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new MY3jR();
        public final int gmzPK;
        public final String njNibPNp;
        public final CharSequence vo5p9AUA;
        public PlaybackState.CustomAction xINpNt2d;
        public final Bundle zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.njNibPNp = str;
            this.vo5p9AUA = charSequence;
            this.gmzPK = i10;
            this.zYD7SXW6 = bundle;
        }

        public static CustomAction eszJ2B0a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleQ1ORKN = AAnYcst.q1ORKN(customAction);
            MediaSessionCompat.eszJ2B0a(bundleQ1ORKN);
            CustomAction customAction2 = new CustomAction(AAnYcst.osx7Pl0E(customAction), AAnYcst.yxejkub(customAction), AAnYcst.uTIfLNK0(customAction), bundleQ1ORKN);
            customAction2.xINpNt2d = customAction;
            return customAction2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.vo5p9AUA) + ", mIcon=" + this.gmzPK + ", mExtras=" + this.zYD7SXW6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.njNibPNp);
            TextUtils.writeToParcel(this.vo5p9AUA, parcel, i10);
            parcel.writeInt(this.gmzPK);
            parcel.writeBundle(this.zYD7SXW6);
        }

        public CustomAction(Parcel parcel) {
            this.njNibPNp = parcel.readString();
            this.vo5p9AUA = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.gmzPK = parcel.readInt();
            this.zYD7SXW6 = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.njNibPNp = parcel.readInt();
        this.vo5p9AUA = parcel.readLong();
        this.zYD7SXW6 = parcel.readFloat();
        this.pz7TsV = parcel.readLong();
        this.gmzPK = parcel.readLong();
        this.xINpNt2d = parcel.readLong();
        this.vskcqLTQ = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.dNE3s = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.i2VlO = parcel.readLong();
        this.zigsCJW = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.fdmP9GD = parcel.readInt();
    }
}
