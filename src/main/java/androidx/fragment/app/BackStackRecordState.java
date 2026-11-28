package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new MY3jR();
    public final ArrayList bBHqyf;
    public final ArrayList ca3iT;
    public final CharSequence dNE3s;
    public final String fdmP9GD;
    public final int[] gmzPK;
    public final int i2VlO;
    public final int[] njNibPNp;
    public final int pz7TsV;
    public final ArrayList vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final boolean xnFvJEz;
    public final int[] zYD7SXW6;
    public final CharSequence zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i10) {
            return new BackStackRecordState[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }
    }

    public BackStackRecordState(androidx.fragment.app.MY3jR mY3jR) {
        int size = mY3jR.eLbhX59K.size();
        this.njNibPNp = new int[size * 6];
        if (!mY3jR.rjljd6i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.vo5p9AUA = new ArrayList(size);
        this.gmzPK = new int[size];
        this.zYD7SXW6 = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            UvR31Td.MY3jR mY3jR2 = (UvR31Td.MY3jR) mY3jR.eLbhX59K.get(i11);
            int i12 = i10 + 1;
            this.njNibPNp[i10] = mY3jR2.eszJ2B0a;
            ArrayList arrayList = this.vo5p9AUA;
            Fragment fragment = mY3jR2.aXYSYCVY;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.njNibPNp;
            iArr[i12] = mY3jR2.eLbhX59K ? 1 : 0;
            iArr[i10 + 2] = mY3jR2.zDWsfFRp;
            iArr[i10 + 3] = mY3jR2.ivfTYNl;
            int i13 = i10 + 5;
            iArr[i10 + 4] = mY3jR2.osx7Pl0E;
            i10 += 6;
            iArr[i13] = mY3jR2.dUI84;
            this.gmzPK[i11] = mY3jR2.oZ7qYn.ordinal();
            this.zYD7SXW6[i11] = mY3jR2.rjljd6i.ordinal();
        }
        this.xINpNt2d = mY3jR.oZ7qYn;
        this.fdmP9GD = mY3jR.qLLw0g;
        this.vskcqLTQ = mY3jR.bsO5Vo;
        this.pz7TsV = mY3jR.q1ORKN;
        this.dNE3s = mY3jR.uTIfLNK0;
        this.i2VlO = mY3jR.uYRSwDm;
        this.zigsCJW = mY3jR.yxejkub;
        this.ca3iT = mY3jR.mTWLV;
        this.bBHqyf = mY3jR.rJCQt16;
        this.xnFvJEz = mY3jR.jAM6dcNA;
    }

    public androidx.fragment.app.MY3jR aXYSYCVY(FragmentManager fragmentManager) {
        androidx.fragment.app.MY3jR mY3jR = new androidx.fragment.app.MY3jR(fragmentManager);
        eszJ2B0a(mY3jR);
        mY3jR.bsO5Vo = this.vskcqLTQ;
        for (int i10 = 0; i10 < this.vo5p9AUA.size(); i10++) {
            String str = (String) this.vo5p9AUA.get(i10);
            if (str != null) {
                ((UvR31Td.MY3jR) mY3jR.eLbhX59K.get(i10)).aXYSYCVY = fragmentManager.e13FQ6(str);
            }
        }
        mY3jR.jdF33N(1);
        return mY3jR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public androidx.fragment.app.MY3jR eLbhX59K(FragmentManager fragmentManager, Map map) {
        androidx.fragment.app.MY3jR mY3jR = new androidx.fragment.app.MY3jR(fragmentManager);
        eszJ2B0a(mY3jR);
        for (int i10 = 0; i10 < this.vo5p9AUA.size(); i10++) {
            String str = (String) this.vo5p9AUA.get(i10);
            if (str != null) {
                Fragment fragment = (Fragment) map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.fdmP9GD + " failed due to missing saved state for Fragment (" + str + ")");
                }
                ((UvR31Td.MY3jR) mY3jR.eLbhX59K.get(i10)).aXYSYCVY = fragment;
            }
        }
        return mY3jR;
    }

    public final void eszJ2B0a(androidx.fragment.app.MY3jR mY3jR) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.njNibPNp.length) {
                mY3jR.oZ7qYn = this.xINpNt2d;
                mY3jR.qLLw0g = this.fdmP9GD;
                mY3jR.rjljd6i = true;
                mY3jR.q1ORKN = this.pz7TsV;
                mY3jR.uTIfLNK0 = this.dNE3s;
                mY3jR.uYRSwDm = this.i2VlO;
                mY3jR.yxejkub = this.zigsCJW;
                mY3jR.mTWLV = this.ca3iT;
                mY3jR.rJCQt16 = this.bBHqyf;
                mY3jR.jAM6dcNA = this.xnFvJEz;
                return;
            }
            UvR31Td.MY3jR mY3jR2 = new UvR31Td.MY3jR();
            int i12 = i10 + 1;
            mY3jR2.eszJ2B0a = this.njNibPNp[i10];
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(mY3jR);
                int i13 = this.njNibPNp[i12];
            }
            mY3jR2.oZ7qYn = androidx.lifecycle.VI3TfJlk.AAnYcst.values()[this.gmzPK[i11]];
            mY3jR2.rjljd6i = androidx.lifecycle.VI3TfJlk.AAnYcst.values()[this.zYD7SXW6[i11]];
            int[] iArr = this.njNibPNp;
            int i14 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            mY3jR2.eLbhX59K = z10;
            int i15 = iArr[i14];
            mY3jR2.zDWsfFRp = i15;
            int i16 = iArr[i10 + 3];
            mY3jR2.ivfTYNl = i16;
            int i17 = i10 + 5;
            int i18 = iArr[i10 + 4];
            mY3jR2.osx7Pl0E = i18;
            i10 += 6;
            int i19 = iArr[i17];
            mY3jR2.dUI84 = i19;
            mY3jR.zDWsfFRp = i15;
            mY3jR.ivfTYNl = i16;
            mY3jR.osx7Pl0E = i18;
            mY3jR.dUI84 = i19;
            mY3jR.osx7Pl0E(mY3jR2);
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.njNibPNp);
        parcel.writeStringList(this.vo5p9AUA);
        parcel.writeIntArray(this.gmzPK);
        parcel.writeIntArray(this.zYD7SXW6);
        parcel.writeInt(this.xINpNt2d);
        parcel.writeString(this.fdmP9GD);
        parcel.writeInt(this.vskcqLTQ);
        parcel.writeInt(this.pz7TsV);
        TextUtils.writeToParcel(this.dNE3s, parcel, 0);
        parcel.writeInt(this.i2VlO);
        TextUtils.writeToParcel(this.zigsCJW, parcel, 0);
        parcel.writeStringList(this.ca3iT);
        parcel.writeStringList(this.bBHqyf);
        parcel.writeInt(this.xnFvJEz ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.njNibPNp = parcel.createIntArray();
        this.vo5p9AUA = parcel.createStringArrayList();
        this.gmzPK = parcel.createIntArray();
        this.zYD7SXW6 = parcel.createIntArray();
        this.xINpNt2d = parcel.readInt();
        this.fdmP9GD = parcel.readString();
        this.vskcqLTQ = parcel.readInt();
        this.pz7TsV = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.dNE3s = (CharSequence) creator.createFromParcel(parcel);
        this.i2VlO = parcel.readInt();
        this.zigsCJW = (CharSequence) creator.createFromParcel(parcel);
        this.ca3iT = parcel.createStringArrayList();
        this.bBHqyf = parcel.createStringArrayList();
        this.xnFvJEz = parcel.readInt() != 0;
    }
}
