package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Id3Frame implements Metadata.Entry {
    public final String njNibPNp;

    public Id3Frame(String str) {
        this.njNibPNp = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.njNibPNp;
    }
}
