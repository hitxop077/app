package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.Bv3FS;
import androidx.appcompat.view.menu.HicDZW;
import androidx.appcompat.view.menu.W7Cnq5;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NavigationBarPresenter implements HicDZW {
    public boolean gmzPK = false;
    public androidx.appcompat.view.menu.N1vNRFSd njNibPNp;
    public NavigationBarMenuView vo5p9AUA;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int njNibPNp;
        public ParcelableSparseArray vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            parcel.writeParcelable(this.vo5p9AUA, 0);
        }

        public SavedState(Parcel parcel) {
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    public void aXYSYCVY(int i10) {
        this.zYD7SXW6 = i10;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean dUI84(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean eLbhX59K(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public int getId() {
        return this.zYD7SXW6;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        if (this.gmzPK) {
            return;
        }
        if (z10) {
            this.vo5p9AUA.zDWsfFRp();
        } else {
            this.vo5p9AUA.uTIfLNK0();
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void oZ7qYn(Context context, androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
        this.vo5p9AUA.eszJ2B0a(n1vNRFSd);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean osx7Pl0E() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(Bv3FS bv3FS) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void qLLw0g(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.vo5p9AUA.q1ORKN(savedState.njNibPNp);
            this.vo5p9AUA.qLLw0g(com.google.android.material.badge.AAnYcst.aXYSYCVY(this.vo5p9AUA.getContext(), savedState.vo5p9AUA));
        }
    }

    public void uTIfLNK0(boolean z10) {
        this.gmzPK = z10;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public Parcelable zDWsfFRp() {
        SavedState savedState = new SavedState();
        savedState.njNibPNp = this.vo5p9AUA.getSelectedItemId();
        savedState.vo5p9AUA = com.google.android.material.badge.AAnYcst.eLbhX59K(this.vo5p9AUA.getBadgeDrawables());
        return savedState;
    }

    public void zPJpxWz(NavigationBarMenuView navigationBarMenuView) {
        this.vo5p9AUA = navigationBarMenuView;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
    }
}
