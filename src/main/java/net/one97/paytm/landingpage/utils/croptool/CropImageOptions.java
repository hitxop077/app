package net.one97.paytm.landingpage.utils.croptool;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CropImageOptions implements Parcelable {
    public static final Parcelable.Creator<CropImageOptions> CREATOR = new MY3jR();
    public int aunfN;
    public int bBHqyf;
    public int c7YX1WU9;
    public float cOkM2;
    public boolean ca3iT;
    public boolean dNE3s;
    public boolean dUMDR3;
    public int egwiL;
    public boolean fdmP9GD;
    public int gWHlGdCk;
    public float gmzPK;
    public int gzG2nSGx;
    public int hPPIn;
    public int i2VlO;
    public int iAc5tE;
    public boolean iKLSkMU1;
    public int jG3Kcwxd;
    public int jac3rpKK;
    public CropImageView.JQAVH jjhZYMmG;
    public int kEFka3;
    public Rect kTQyJgB;
    public float lw3QOa;
    public int lxTJQA;
    public int mmRtg;
    public float nhkrxQ;
    public CropImageView.RFQ3AA8 njNibPNp;
    public boolean pLwVUFgf;
    public boolean pl7gz;
    public boolean pz7TsV;
    public boolean qIFPdAS;
    public float qLTwSRg;
    public int qfNLGfG;
    public boolean rIHX3;
    public Bitmap.CompressFormat rNBr2J6;
    public CharSequence rVVCuD;
    public int sRtu3PUY;
    public CharSequence tEbMphw;
    public Uri tsE7SX;
    public int unpHX;
    public int utI2b6;
    public float vo5p9AUA;
    public boolean vskcqLTQ;
    public int vzUOf;
    public boolean xDFeab8G;
    public CropImageView.Lx1jI xINpNt2d;
    public int xnFvJEz;
    public float ytgMq;
    public CropImageView.LNd998w zYD7SXW6;
    public float zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public CropImageOptions[] newArray(int i10) {
            return new CropImageOptions[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public CropImageOptions createFromParcel(Parcel parcel) {
            return new CropImageOptions(parcel);
        }
    }

    public CropImageOptions() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        this.njNibPNp = CropImageView.RFQ3AA8.RECTANGLE;
        this.vo5p9AUA = TypedValue.applyDimension(1, 3.0f, displayMetrics);
        this.gmzPK = TypedValue.applyDimension(1, 24.0f, displayMetrics);
        this.zYD7SXW6 = CropImageView.LNd998w.ON_TOUCH;
        this.xINpNt2d = CropImageView.Lx1jI.FIT_CENTER;
        this.fdmP9GD = true;
        this.vskcqLTQ = true;
        this.pz7TsV = true;
        this.dNE3s = false;
        this.i2VlO = 4;
        this.zigsCJW = 0.1f;
        this.ca3iT = false;
        this.bBHqyf = 1;
        this.xnFvJEz = 1;
        this.cOkM2 = TypedValue.applyDimension(1, 3.0f, displayMetrics);
        this.sRtu3PUY = Color.argb(170, 255, 255, 255);
        this.ytgMq = TypedValue.applyDimension(1, 2.0f, displayMetrics);
        this.lw3QOa = TypedValue.applyDimension(1, 5.0f, displayMetrics);
        this.qLTwSRg = TypedValue.applyDimension(1, 14.0f, displayMetrics);
        this.kEFka3 = -1;
        this.nhkrxQ = TypedValue.applyDimension(1, 1.0f, displayMetrics);
        this.gzG2nSGx = Color.argb(170, 255, 255, 255);
        this.aunfN = Color.argb(119, 0, 0, 0);
        this.lxTJQA = (int) TypedValue.applyDimension(1, 42.0f, displayMetrics);
        this.c7YX1WU9 = (int) TypedValue.applyDimension(1, 42.0f, displayMetrics);
        this.unpHX = 40;
        this.jac3rpKK = 40;
        this.egwiL = 99999;
        this.hPPIn = 99999;
        this.tEbMphw = "";
        this.vzUOf = 0;
        this.tsE7SX = Uri.EMPTY;
        this.rNBr2J6 = Bitmap.CompressFormat.JPEG;
        this.gWHlGdCk = 90;
        this.mmRtg = 0;
        this.iAc5tE = 0;
        this.jjhZYMmG = CropImageView.JQAVH.NONE;
        this.xDFeab8G = false;
        this.kTQyJgB = null;
        this.qfNLGfG = -1;
        this.iKLSkMU1 = true;
        this.pl7gz = true;
        this.dUMDR3 = false;
        this.utI2b6 = 90;
        this.qIFPdAS = false;
        this.rIHX3 = false;
        this.rVVCuD = null;
        this.jG3Kcwxd = 0;
        this.pLwVUFgf = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void eszJ2B0a() {
        if (this.i2VlO < 0) {
            throw new IllegalArgumentException("Cannot set max zoom to a number < 1");
        }
        if (this.gmzPK < 0.0f) {
            throw new IllegalArgumentException("Cannot set touch radius value to a number <= 0 ");
        }
        float f10 = this.zigsCJW;
        if (f10 < 0.0f || f10 >= 0.5d) {
            throw new IllegalArgumentException("Cannot set initial crop window padding value to a number < 0 or >= 0.5");
        }
        if (this.bBHqyf <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.xnFvJEz <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.cOkM2 < 0.0f) {
            throw new IllegalArgumentException("Cannot set line thickness value to a number less than 0.");
        }
        if (this.ytgMq < 0.0f) {
            throw new IllegalArgumentException("Cannot set corner thickness value to a number less than 0.");
        }
        if (this.nhkrxQ < 0.0f) {
            throw new IllegalArgumentException("Cannot set guidelines thickness value to a number less than 0.");
        }
        if (this.c7YX1WU9 < 0) {
            throw new IllegalArgumentException("Cannot set min crop window height value to a number < 0 ");
        }
        int i10 = this.unpHX;
        if (i10 < 0) {
            throw new IllegalArgumentException("Cannot set min crop result width value to a number < 0 ");
        }
        int i11 = this.jac3rpKK;
        if (i11 < 0) {
            throw new IllegalArgumentException("Cannot set min crop result height value to a number < 0 ");
        }
        if (this.egwiL < i10) {
            throw new IllegalArgumentException("Cannot set max crop result width to smaller value than min crop result width");
        }
        if (this.hPPIn < i11) {
            throw new IllegalArgumentException("Cannot set max crop result height to smaller value than min crop result height");
        }
        if (this.mmRtg < 0) {
            throw new IllegalArgumentException("Cannot set request width value to a number < 0 ");
        }
        if (this.iAc5tE < 0) {
            throw new IllegalArgumentException("Cannot set request height value to a number < 0 ");
        }
        int i12 = this.utI2b6;
        if (i12 < 0 || i12 > 360) {
            throw new IllegalArgumentException("Cannot set rotation degrees value to a number < 0 or > 360");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp.ordinal());
        parcel.writeFloat(this.vo5p9AUA);
        parcel.writeFloat(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6.ordinal());
        parcel.writeInt(this.xINpNt2d.ordinal());
        parcel.writeByte(this.fdmP9GD ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.vskcqLTQ ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.pz7TsV ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.dNE3s ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.i2VlO);
        parcel.writeFloat(this.zigsCJW);
        parcel.writeByte(this.ca3iT ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.bBHqyf);
        parcel.writeInt(this.xnFvJEz);
        parcel.writeFloat(this.cOkM2);
        parcel.writeInt(this.sRtu3PUY);
        parcel.writeFloat(this.ytgMq);
        parcel.writeFloat(this.lw3QOa);
        parcel.writeFloat(this.qLTwSRg);
        parcel.writeInt(this.kEFka3);
        parcel.writeFloat(this.nhkrxQ);
        parcel.writeInt(this.gzG2nSGx);
        parcel.writeInt(this.aunfN);
        parcel.writeInt(this.lxTJQA);
        parcel.writeInt(this.c7YX1WU9);
        parcel.writeInt(this.unpHX);
        parcel.writeInt(this.jac3rpKK);
        parcel.writeInt(this.egwiL);
        parcel.writeInt(this.hPPIn);
        TextUtils.writeToParcel(this.tEbMphw, parcel, i10);
        parcel.writeInt(this.vzUOf);
        parcel.writeParcelable(this.tsE7SX, i10);
        parcel.writeString(this.rNBr2J6.name());
        parcel.writeInt(this.gWHlGdCk);
        parcel.writeInt(this.mmRtg);
        parcel.writeInt(this.iAc5tE);
        parcel.writeInt(this.jjhZYMmG.ordinal());
        parcel.writeInt(this.xDFeab8G ? 1 : 0);
        parcel.writeParcelable(this.kTQyJgB, i10);
        parcel.writeInt(this.qfNLGfG);
        parcel.writeByte(this.iKLSkMU1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.pl7gz ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.dUMDR3 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.utI2b6);
        parcel.writeByte(this.qIFPdAS ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.rIHX3 ? (byte) 1 : (byte) 0);
        TextUtils.writeToParcel(this.rVVCuD, parcel, i10);
        parcel.writeInt(this.jG3Kcwxd);
        parcel.writeByte(this.pLwVUFgf ? (byte) 1 : (byte) 0);
    }

    public CropImageOptions(Parcel parcel) {
        this.njNibPNp = CropImageView.RFQ3AA8.values()[parcel.readInt()];
        this.vo5p9AUA = parcel.readFloat();
        this.gmzPK = parcel.readFloat();
        this.zYD7SXW6 = CropImageView.LNd998w.values()[parcel.readInt()];
        this.xINpNt2d = CropImageView.Lx1jI.values()[parcel.readInt()];
        this.fdmP9GD = parcel.readByte() != 0;
        this.vskcqLTQ = parcel.readByte() != 0;
        this.pz7TsV = parcel.readByte() != 0;
        this.dNE3s = parcel.readByte() != 0;
        this.i2VlO = parcel.readInt();
        this.zigsCJW = parcel.readFloat();
        this.ca3iT = parcel.readByte() != 0;
        this.bBHqyf = parcel.readInt();
        this.xnFvJEz = parcel.readInt();
        this.cOkM2 = parcel.readFloat();
        this.sRtu3PUY = parcel.readInt();
        this.ytgMq = parcel.readFloat();
        this.lw3QOa = parcel.readFloat();
        this.qLTwSRg = parcel.readFloat();
        this.kEFka3 = parcel.readInt();
        this.nhkrxQ = parcel.readFloat();
        this.gzG2nSGx = parcel.readInt();
        this.aunfN = parcel.readInt();
        this.lxTJQA = parcel.readInt();
        this.c7YX1WU9 = parcel.readInt();
        this.unpHX = parcel.readInt();
        this.jac3rpKK = parcel.readInt();
        this.egwiL = parcel.readInt();
        this.hPPIn = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.tEbMphw = (CharSequence) creator.createFromParcel(parcel);
        this.vzUOf = parcel.readInt();
        this.tsE7SX = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.rNBr2J6 = Bitmap.CompressFormat.valueOf(parcel.readString());
        this.gWHlGdCk = parcel.readInt();
        this.mmRtg = parcel.readInt();
        this.iAc5tE = parcel.readInt();
        this.jjhZYMmG = CropImageView.JQAVH.values()[parcel.readInt()];
        this.xDFeab8G = parcel.readByte() != 0;
        this.kTQyJgB = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        this.qfNLGfG = parcel.readInt();
        this.iKLSkMU1 = parcel.readByte() != 0;
        this.pl7gz = parcel.readByte() != 0;
        this.dUMDR3 = parcel.readByte() != 0;
        this.utI2b6 = parcel.readInt();
        this.qIFPdAS = parcel.readByte() != 0;
        this.rIHX3 = parcel.readByte() != 0;
        this.rVVCuD = (CharSequence) creator.createFromParcel(parcel);
        this.jG3Kcwxd = parcel.readInt();
        this.pLwVUFgf = parcel.readByte() != 0;
    }
}
