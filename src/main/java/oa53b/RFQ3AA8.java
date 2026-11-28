package oa53b;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends AAnYcst {
    public final int dUI84;
    public final Parcel ivfTYNl;
    public final String oZ7qYn;
    public final int osx7Pl0E;
    public int qLLw0g;
    public int rjljd6i;
    public final SparseIntArray zDWsfFRp;
    public int zPJpxWz;

    public RFQ3AA8(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.MY3jR(), new androidx.collection.MY3jR(), new androidx.collection.MY3jR());
    }

    @Override // oa53b.AAnYcst
    public AAnYcst aXYSYCVY() {
        Parcel parcel = this.ivfTYNl;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.zPJpxWz;
        if (i10 == this.osx7Pl0E) {
            i10 = this.dUI84;
        }
        return new RFQ3AA8(parcel, iDataPosition, i10, this.oZ7qYn + "  ", this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }

    @Override // oa53b.AAnYcst
    public void ceTXybVl(String str) {
        this.ivfTYNl.writeString(str);
    }

    @Override // oa53b.AAnYcst
    public boolean dUI84() {
        return this.ivfTYNl.readInt() != 0;
    }

    @Override // oa53b.AAnYcst
    public void eImdmIyv(boolean z10) {
        this.ivfTYNl.writeInt(z10 ? 1 : 0);
    }

    @Override // oa53b.AAnYcst
    public void eTQUrp(byte[] bArr) {
        if (bArr == null) {
            this.ivfTYNl.writeInt(-1);
        } else {
            this.ivfTYNl.writeInt(bArr.length);
            this.ivfTYNl.writeByteArray(bArr);
        }
    }

    @Override // oa53b.AAnYcst
    public void eszJ2B0a() {
        int i10 = this.rjljd6i;
        if (i10 >= 0) {
            int i11 = this.zDWsfFRp.get(i10);
            int iDataPosition = this.ivfTYNl.dataPosition();
            this.ivfTYNl.setDataPosition(i11);
            this.ivfTYNl.writeInt(iDataPosition - i11);
            this.ivfTYNl.setDataPosition(iDataPosition);
        }
    }

    @Override // oa53b.AAnYcst
    public void gA0EO(int i10) {
        this.ivfTYNl.writeInt(i10);
    }

    @Override // oa53b.AAnYcst
    public CharSequence qLLw0g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.ivfTYNl);
    }

    @Override // oa53b.AAnYcst
    public Parcelable rJCQt16() {
        return this.ivfTYNl.readParcelable(getClass().getClassLoader());
    }

    @Override // oa53b.AAnYcst
    public byte[] rjljd6i() {
        int i10 = this.ivfTYNl.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.ivfTYNl.readByteArray(bArr);
        return bArr;
    }

    @Override // oa53b.AAnYcst
    public String rtsRj() {
        return this.ivfTYNl.readString();
    }

    @Override // oa53b.AAnYcst
    public void sMxPLer(int i10) {
        eszJ2B0a();
        this.rjljd6i = i10;
        this.zDWsfFRp.put(i10, this.ivfTYNl.dataPosition());
        gA0EO(0);
        gA0EO(i10);
    }

    @Override // oa53b.AAnYcst
    public boolean uTIfLNK0(int i10) {
        while (this.zPJpxWz < this.dUI84) {
            int i11 = this.qLLw0g;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.ivfTYNl.setDataPosition(this.zPJpxWz);
            int i12 = this.ivfTYNl.readInt();
            this.qLLw0g = this.ivfTYNl.readInt();
            this.zPJpxWz += i12;
        }
        return this.qLLw0g == i10;
    }

    @Override // oa53b.AAnYcst
    public void wtGiK9b(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.ivfTYNl, 0);
    }

    @Override // oa53b.AAnYcst
    public int yxejkub() {
        return this.ivfTYNl.readInt();
    }

    @Override // oa53b.AAnYcst
    public void z3luKc(Parcelable parcelable) {
        this.ivfTYNl.writeParcelable(parcelable, 0);
    }

    public RFQ3AA8(Parcel parcel, int i10, int i11, String str, androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2, androidx.collection.MY3jR mY3jR3) {
        super(mY3jR, mY3jR2, mY3jR3);
        this.zDWsfFRp = new SparseIntArray();
        this.rjljd6i = -1;
        this.qLLw0g = -1;
        this.ivfTYNl = parcel;
        this.osx7Pl0E = i10;
        this.dUI84 = i11;
        this.zPJpxWz = i10;
        this.oZ7qYn = str;
    }
}
