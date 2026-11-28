package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new MY3jR();
    public final String bBHqyf;
    public final boolean cOkM2;
    public final int ca3iT;
    public final boolean dNE3s;
    public final int fdmP9GD;
    public final boolean gmzPK;
    public final boolean i2VlO;
    public final String njNibPNp;
    public final boolean pz7TsV;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final int xINpNt2d;
    public final int xnFvJEz;
    public final boolean zYD7SXW6;
    public final boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i10) {
            return new FragmentState[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }
    }

    public FragmentState(Fragment fragment) {
        this.njNibPNp = fragment.getClass().getName();
        this.vo5p9AUA = fragment.mWho;
        this.gmzPK = fragment.mFromLayout;
        this.zYD7SXW6 = fragment.mInDynamicContainer;
        this.xINpNt2d = fragment.mFragmentId;
        this.fdmP9GD = fragment.mContainerId;
        this.vskcqLTQ = fragment.mTag;
        this.pz7TsV = fragment.mRetainInstance;
        this.dNE3s = fragment.mRemoving;
        this.i2VlO = fragment.mDetached;
        this.zigsCJW = fragment.mHidden;
        this.ca3iT = fragment.mMaxState.ordinal();
        this.bBHqyf = fragment.mTargetWho;
        this.xnFvJEz = fragment.mTargetRequestCode;
        this.cOkM2 = fragment.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Fragment eszJ2B0a(Jg4Z0Io9 jg4Z0Io9, ClassLoader classLoader) {
        Fragment fragmentEszJ2B0a = jg4Z0Io9.eszJ2B0a(classLoader, this.njNibPNp);
        fragmentEszJ2B0a.mWho = this.vo5p9AUA;
        fragmentEszJ2B0a.mFromLayout = this.gmzPK;
        fragmentEszJ2B0a.mInDynamicContainer = this.zYD7SXW6;
        fragmentEszJ2B0a.mRestored = true;
        fragmentEszJ2B0a.mFragmentId = this.xINpNt2d;
        fragmentEszJ2B0a.mContainerId = this.fdmP9GD;
        fragmentEszJ2B0a.mTag = this.vskcqLTQ;
        fragmentEszJ2B0a.mRetainInstance = this.pz7TsV;
        fragmentEszJ2B0a.mRemoving = this.dNE3s;
        fragmentEszJ2B0a.mDetached = this.i2VlO;
        fragmentEszJ2B0a.mHidden = this.zigsCJW;
        fragmentEszJ2B0a.mMaxState = androidx.lifecycle.VI3TfJlk.AAnYcst.values()[this.ca3iT];
        fragmentEszJ2B0a.mTargetWho = this.bBHqyf;
        fragmentEszJ2B0a.mTargetRequestCode = this.xnFvJEz;
        fragmentEszJ2B0a.mUserVisibleHint = this.cOkM2;
        return fragmentEszJ2B0a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.njNibPNp);
        sb2.append(" (");
        sb2.append(this.vo5p9AUA);
        sb2.append(")}:");
        if (this.gmzPK) {
            sb2.append(" fromLayout");
        }
        if (this.zYD7SXW6) {
            sb2.append(" dynamicContainer");
        }
        if (this.fdmP9GD != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.fdmP9GD));
        }
        String str = this.vskcqLTQ;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.vskcqLTQ);
        }
        if (this.pz7TsV) {
            sb2.append(" retainInstance");
        }
        if (this.dNE3s) {
            sb2.append(" removing");
        }
        if (this.i2VlO) {
            sb2.append(" detached");
        }
        if (this.zigsCJW) {
            sb2.append(" hidden");
        }
        if (this.bBHqyf != null) {
            sb2.append(" targetWho=");
            sb2.append(this.bBHqyf);
            sb2.append(" targetRequestCode=");
            sb2.append(this.xnFvJEz);
        }
        if (this.cOkM2) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeInt(this.gmzPK ? 1 : 0);
        parcel.writeInt(this.zYD7SXW6 ? 1 : 0);
        parcel.writeInt(this.xINpNt2d);
        parcel.writeInt(this.fdmP9GD);
        parcel.writeString(this.vskcqLTQ);
        parcel.writeInt(this.pz7TsV ? 1 : 0);
        parcel.writeInt(this.dNE3s ? 1 : 0);
        parcel.writeInt(this.i2VlO ? 1 : 0);
        parcel.writeInt(this.zigsCJW ? 1 : 0);
        parcel.writeInt(this.ca3iT);
        parcel.writeString(this.bBHqyf);
        parcel.writeInt(this.xnFvJEz);
        parcel.writeInt(this.cOkM2 ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.njNibPNp = parcel.readString();
        this.vo5p9AUA = parcel.readString();
        this.gmzPK = parcel.readInt() != 0;
        this.zYD7SXW6 = parcel.readInt() != 0;
        this.xINpNt2d = parcel.readInt();
        this.fdmP9GD = parcel.readInt();
        this.vskcqLTQ = parcel.readString();
        this.pz7TsV = parcel.readInt() != 0;
        this.dNE3s = parcel.readInt() != 0;
        this.i2VlO = parcel.readInt() != 0;
        this.zigsCJW = parcel.readInt() != 0;
        this.ca3iT = parcel.readInt();
        this.bBHqyf = parcel.readString();
        this.xnFvJEz = parcel.readInt();
        this.cOkM2 = parcel.readInt() != 0;
    }
}
