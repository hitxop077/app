package pefphh2;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public AAnYcst aXYSYCVY;
    public Context eLbhX59K;
    public int eszJ2B0a;
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = false;
    public boolean osx7Pl0E = true;
    public boolean dUI84 = false;
    public boolean oZ7qYn = false;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(RFQ3AA8 rfq3aa8, Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends ContentObserver {
        public MY3jR() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            RFQ3AA8.this.yxejkub();
        }
    }

    public RFQ3AA8(Context context) {
        this.eLbhX59K = context.getApplicationContext();
    }

    public boolean aXYSYCVY() {
        return uYRSwDm();
    }

    public void bsO5Vo() {
        if (this.oZ7qYn) {
            yxejkub();
        }
    }

    public void c1pvtY() {
        this.zDWsfFRp = false;
        rtsRj();
    }

    public void dUI84(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.eszJ2B0a);
        printWriter.print(" mListener=");
        printWriter.println(this.aXYSYCVY);
        if (this.zDWsfFRp || this.dUI84 || this.oZ7qYn) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.zDWsfFRp);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.dUI84);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.oZ7qYn);
        }
        if (this.ivfTYNl || this.osx7Pl0E) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.ivfTYNl);
            printWriter.print(" mReset=");
            printWriter.println(this.osx7Pl0E);
        }
    }

    public boolean eImdmIyv() {
        boolean z10 = this.dUI84;
        this.dUI84 = false;
        this.oZ7qYn |= z10;
        return z10;
    }

    public void eLbhX59K() {
        this.oZ7qYn = false;
    }

    public void eszJ2B0a() {
        this.ivfTYNl = true;
        uTIfLNK0();
    }

    public abstract void jAM6dcNA();

    public void mK94T(AAnYcst aAnYcst) {
        AAnYcst aAnYcst2 = this.aXYSYCVY;
        if (aAnYcst2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (aAnYcst2 != aAnYcst) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.aXYSYCVY = null;
    }

    public void n84TFkA9() {
        rJCQt16();
        this.osx7Pl0E = true;
        this.zDWsfFRp = false;
        this.ivfTYNl = false;
        this.dUI84 = false;
        this.oZ7qYn = false;
    }

    public void oZ7qYn() {
        mTWLV();
    }

    public void osx7Pl0E(Object obj) {
        AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(this, obj);
        }
    }

    public void oyaOvpOs(int i10, AAnYcst aAnYcst) {
        if (this.aXYSYCVY != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.aXYSYCVY = aAnYcst;
        this.eszJ2B0a = i10;
    }

    public boolean q1ORKN() {
        return this.zDWsfFRp;
    }

    public boolean qLLw0g() {
        return this.osx7Pl0E;
    }

    public Context rjljd6i() {
        return this.eLbhX59K;
    }

    public final void sMxPLer() {
        this.zDWsfFRp = true;
        this.osx7Pl0E = false;
        this.ivfTYNl = false;
        jAM6dcNA();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        wodoxfe.AAnYcst.eszJ2B0a(this, sb2);
        sb2.append(" id=");
        sb2.append(this.eszJ2B0a);
        sb2.append("}");
        return sb2.toString();
    }

    public abstract boolean uYRSwDm();

    public void yxejkub() {
        if (this.zDWsfFRp) {
            oZ7qYn();
        } else {
            this.dUI84 = true;
        }
    }

    public String zDWsfFRp(Object obj) {
        StringBuilder sb2 = new StringBuilder(64);
        wodoxfe.AAnYcst.eszJ2B0a(obj, sb2);
        sb2.append("}");
        return sb2.toString();
    }

    public boolean zPJpxWz() {
        return this.ivfTYNl;
    }

    public void ivfTYNl() {
    }

    public void mTWLV() {
    }

    public void rJCQt16() {
    }

    public void rtsRj() {
    }

    public void uTIfLNK0() {
    }
}
