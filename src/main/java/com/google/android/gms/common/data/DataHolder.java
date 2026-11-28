package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import mkegl00m.W7Cnq5;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable, AutoCloseable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new W7Cnq5();
    public static final MY3jR zigsCJW = new com.google.android.gms.common.data.MY3jR(new String[0], null);
    public final Bundle fdmP9GD;
    public Bundle gmzPK;
    public final int njNibPNp;
    public int pz7TsV;
    public final String[] vo5p9AUA;
    public int[] vskcqLTQ;
    public final int xINpNt2d;
    public final CursorWindow[] zYD7SXW6;
    public boolean dNE3s = false;
    public boolean i2VlO = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final ArrayList aXYSYCVY = new ArrayList();
        public final HashMap eLbhX59K = new HashMap();
        public final String[] eszJ2B0a;
    }

    public DataHolder(int i10, String[] strArr, CursorWindow[] cursorWindowArr, int i11, Bundle bundle) {
        this.njNibPNp = i10;
        this.vo5p9AUA = strArr;
        this.zYD7SXW6 = cursorWindowArr;
        this.xINpNt2d = i11;
        this.fdmP9GD = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.dNE3s) {
                    this.dNE3s = true;
                    int i10 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.zYD7SXW6;
                        if (i10 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i10].close();
                        i10++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int egsKh(int i10) {
        int length;
        int i11 = 0;
        VVpVRy.rJCQt16(i10 >= 0 && i10 < this.pz7TsV);
        while (true) {
            int[] iArr = this.vskcqLTQ;
            length = iArr.length;
            if (i11 >= length) {
                break;
            }
            if (i10 < iArr[i11]) {
                i11--;
                break;
            }
            i11++;
        }
        return i11 == length ? i11 - 1 : i11;
    }

    public final void fIz14cTt() {
        this.gmzPK = new Bundle();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            String[] strArr = this.vo5p9AUA;
            if (i11 >= strArr.length) {
                break;
            }
            this.gmzPK.putInt(strArr[i11], i11);
            i11++;
        }
        this.vskcqLTQ = new int[this.zYD7SXW6.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.zYD7SXW6;
            if (i10 >= cursorWindowArr.length) {
                this.pz7TsV = numRows;
                return;
            }
            this.vskcqLTQ[i10] = numRows;
            numRows += this.zYD7SXW6[i10].getNumRows() - (numRows - cursorWindowArr[i10].getStartPosition());
            i10++;
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (this.i2VlO && this.zYD7SXW6.length > 0 && !isClosed()) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.pz7TsV;
    }

    public boolean isClosed() {
        boolean z10;
        synchronized (this) {
            z10 = this.dNE3s;
        }
        return z10;
    }

    public int q1ORKN() {
        return this.xINpNt2d;
    }

    public Bundle qLLw0g() {
        return this.fdmP9GD;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String[] strArr = this.vo5p9AUA;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eTQUrp(parcel, 1, strArr, false);
        AAnYcst.wtGiK9b(parcel, 2, this.zYD7SXW6, i10, false);
        AAnYcst.yxejkub(parcel, 3, q1ORKN());
        AAnYcst.ivfTYNl(parcel, 4, qLLw0g(), false);
        AAnYcst.yxejkub(parcel, 1000, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        if ((i10 & 1) != 0) {
            close();
        }
    }

    public String yxejkub(String str, int i10, int i11) {
        zlPyDfl(str, i10);
        return this.zYD7SXW6[i11].getString(i10, this.gmzPK.getInt(str));
    }

    public final void zlPyDfl(String str, int i10) {
        Bundle bundle = this.gmzPK;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new IllegalArgumentException("No such column: ".concat(String.valueOf(str)));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i10 < 0 || i10 >= this.pz7TsV) {
            throw new CursorIndexOutOfBoundsException(i10, this.pz7TsV);
        }
    }
}
