package pefphh2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p4g65ppv.N1vNRFSd;
import p4g65ppv.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends MY3jR {
    public N1vNRFSd bsO5Vo;
    public String jAM6dcNA;
    public Uri mTWLV;
    public Cursor n84TFkA9;
    public String oyaOvpOs;
    public String[] rJCQt16;
    public String[] rtsRj;
    public final RFQ3AA8.MY3jR yxejkub;

    public AAnYcst(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.yxejkub = new RFQ3AA8.MY3jR();
        this.mTWLV = uri;
        this.rJCQt16 = strArr;
        this.jAM6dcNA = str;
        this.rtsRj = strArr2;
        this.oyaOvpOs = str2;
    }

    @Override // pefphh2.RFQ3AA8
    /* JADX INFO: renamed from: ceTXybVl, reason: merged with bridge method [inline-methods] */
    public void osx7Pl0E(Cursor cursor) {
        if (qLLw0g()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.n84TFkA9;
        this.n84TFkA9 = cursor;
        if (q1ORKN()) {
            super.osx7Pl0E(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // pefphh2.MY3jR
    /* JADX INFO: renamed from: d3penA, reason: merged with bridge method [inline-methods] */
    public Cursor fk0tr() {
        synchronized (this) {
            if (gA0EO()) {
                throw new VVpVRy();
            }
            this.bsO5Vo = new N1vNRFSd();
        }
        try {
            Cursor cursorAXYSYCVY = fc6oya3h.MY3jR.aXYSYCVY(rjljd6i().getContentResolver(), this.mTWLV, this.rJCQt16, this.jAM6dcNA, this.rtsRj, this.oyaOvpOs, this.bsO5Vo);
            if (cursorAXYSYCVY != null) {
                try {
                    cursorAXYSYCVY.getCount();
                    cursorAXYSYCVY.registerContentObserver(this.yxejkub);
                } catch (RuntimeException e10) {
                    cursorAXYSYCVY.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.bsO5Vo = null;
            }
            return cursorAXYSYCVY;
        } catch (Throwable th2) {
            synchronized (this) {
                this.bsO5Vo = null;
                throw th2;
            }
        }
    }

    @Override // pefphh2.MY3jR, pefphh2.RFQ3AA8
    public void dUI84(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dUI84(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.mTWLV);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.rJCQt16));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.jAM6dcNA);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.rtsRj));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.oyaOvpOs);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.n84TFkA9);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.dUI84);
    }

    @Override // pefphh2.MY3jR
    public void eTQUrp() {
        super.eTQUrp();
        synchronized (this) {
            try {
                N1vNRFSd n1vNRFSd = this.bsO5Vo;
                if (n1vNRFSd != null) {
                    n1vNRFSd.eszJ2B0a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // pefphh2.MY3jR
    /* JADX INFO: renamed from: f4bPf, reason: merged with bridge method [inline-methods] */
    public void z3luKc(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // pefphh2.RFQ3AA8
    public void jAM6dcNA() {
        Cursor cursor = this.n84TFkA9;
        if (cursor != null) {
            osx7Pl0E(cursor);
        }
        if (eImdmIyv() || this.n84TFkA9 == null) {
            oZ7qYn();
        }
    }

    @Override // pefphh2.RFQ3AA8
    public void rJCQt16() {
        super.rJCQt16();
        rtsRj();
        Cursor cursor = this.n84TFkA9;
        if (cursor != null && !cursor.isClosed()) {
            this.n84TFkA9.close();
        }
        this.n84TFkA9 = null;
    }

    @Override // pefphh2.RFQ3AA8
    public void rtsRj() {
        aXYSYCVY();
    }
}
