package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import androidx.collection.AL02fFI;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Objects;
import pefphh2.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LoaderManagerImpl extends androidx.loader.app.MY3jR {
    public static boolean eLbhX59K = false;
    public final LoaderViewModel aXYSYCVY;
    public final RkdvoZ eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst implements RNKsLmd {
        public boolean gmzPK = false;
        public final RFQ3AA8 njNibPNp;
        public final androidx.loader.app.MY3jR.InterfaceC0617MY3jR vo5p9AUA;

        public AAnYcst(RFQ3AA8 rfq3aa8, androidx.loader.app.MY3jR.InterfaceC0617MY3jR interfaceC0617MY3jR) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = interfaceC0617MY3jR;
        }

        public boolean aXYSYCVY() {
            return this.gmzPK;
        }

        public void eLbhX59K() {
            if (this.gmzPK) {
                if (LoaderManagerImpl.eLbhX59K) {
                    Objects.toString(this.njNibPNp);
                }
                this.vo5p9AUA.pYrsb(this.njNibPNp);
            }
        }

        public void eszJ2B0a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.gmzPK);
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object obj) {
            if (LoaderManagerImpl.eLbhX59K) {
                Objects.toString(this.njNibPNp);
                this.njNibPNp.zDWsfFRp(obj);
            }
            this.vo5p9AUA.ax4dV(this.njNibPNp, obj);
            this.gmzPK = true;
        }

        public String toString() {
            return this.vo5p9AUA.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LoaderViewModel extends Q5YIo {
        public static final KpPYc30.RFQ3AA8 gmzPK = new MY3jR();
        public AL02fFI njNibPNp = new AL02fFI();
        public boolean vo5p9AUA = false;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements KpPYc30.RFQ3AA8 {
            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public Q5YIo create(Class cls) {
                return new LoaderViewModel();
            }
        }

        public static LoaderViewModel wsnPLH(PNhZ1c pNhZ1c) {
            return (LoaderViewModel) new KpPYc30(pNhZ1c, gmzPK).eszJ2B0a(LoaderViewModel.class);
        }

        public void hdY4U1I(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.njNibPNp.jAM6dcNA() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.njNibPNp.jAM6dcNA(); i10++) {
                    MY3jR mY3jR = (MY3jR) this.njNibPNp.rtsRj(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.njNibPNp.uTIfLNK0(i10));
                    printWriter.print(": ");
                    printWriter.println(mY3jR.toString());
                    mY3jR.zDWsfFRp(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        public MY3jR mdZSo(int i10) {
            return (MY3jR) this.njNibPNp.ivfTYNl(i10);
        }

        public void n40GqHTQ() {
            int iJAM6dcNA = this.njNibPNp.jAM6dcNA();
            for (int i10 = 0; i10 < iJAM6dcNA; i10++) {
                ((MY3jR) this.njNibPNp.rtsRj(i10)).osx7Pl0E();
            }
        }

        @Override // androidx.lifecycle.Q5YIo
        public void onCleared() {
            super.onCleared();
            int iJAM6dcNA = this.njNibPNp.jAM6dcNA();
            for (int i10 = 0; i10 < iJAM6dcNA; i10++) {
                ((MY3jR) this.njNibPNp.rtsRj(i10)).eLbhX59K(true);
            }
            this.njNibPNp.aXYSYCVY();
        }

        public boolean pRC4y() {
            return this.vo5p9AUA;
        }

        public void q621agW() {
            this.vo5p9AUA = false;
        }

        public void ueK9oLv(int i10, MY3jR mY3jR) {
            this.njNibPNp.uYRSwDm(i10, mY3jR);
        }

        public void vY04b() {
            this.vo5p9AUA = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR extends AfGFIA implements RFQ3AA8.AAnYcst {
        public final Bundle aXYSYCVY;
        public final RFQ3AA8 eLbhX59K;
        public final int eszJ2B0a;
        public AAnYcst ivfTYNl;
        public RFQ3AA8 osx7Pl0E;
        public RkdvoZ zDWsfFRp;

        public MY3jR(int i10, Bundle bundle, RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = bundle;
            this.eLbhX59K = rfq3aa8;
            this.osx7Pl0E = rfq3aa9;
            rfq3aa8.oyaOvpOs(i10, this);
        }

        public RFQ3AA8 dUI84(RkdvoZ rkdvoZ, androidx.loader.app.MY3jR.InterfaceC0617MY3jR interfaceC0617MY3jR) {
            AAnYcst aAnYcst = new AAnYcst(this.eLbhX59K, interfaceC0617MY3jR);
            observe(rkdvoZ, aAnYcst);
            RNKsLmd rNKsLmd = this.ivfTYNl;
            if (rNKsLmd != null) {
                removeObserver(rNKsLmd);
            }
            this.zDWsfFRp = rkdvoZ;
            this.ivfTYNl = aAnYcst;
            return this.eLbhX59K;
        }

        public RFQ3AA8 eLbhX59K(boolean z10) {
            if (LoaderManagerImpl.eLbhX59K) {
                toString();
            }
            this.eLbhX59K.aXYSYCVY();
            this.eLbhX59K.eszJ2B0a();
            AAnYcst aAnYcst = this.ivfTYNl;
            if (aAnYcst != null) {
                removeObserver(aAnYcst);
                if (z10) {
                    aAnYcst.eLbhX59K();
                }
            }
            this.eLbhX59K.mK94T(this);
            if ((aAnYcst == null || aAnYcst.aXYSYCVY()) && !z10) {
                return this.eLbhX59K;
            }
            this.eLbhX59K.n84TFkA9();
            return this.osx7Pl0E;
        }

        @Override // pefphh2.RFQ3AA8.AAnYcst
        public void eszJ2B0a(RFQ3AA8 rfq3aa8, Object obj) {
            if (LoaderManagerImpl.eLbhX59K) {
                toString();
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(obj);
            } else {
                boolean z10 = LoaderManagerImpl.eLbhX59K;
                postValue(obj);
            }
        }

        public RFQ3AA8 ivfTYNl() {
            return this.eLbhX59K;
        }

        @Override // androidx.lifecycle.ZKBAd
        public void onActive() {
            if (LoaderManagerImpl.eLbhX59K) {
                toString();
            }
            this.eLbhX59K.sMxPLer();
        }

        @Override // androidx.lifecycle.ZKBAd
        public void onInactive() {
            if (LoaderManagerImpl.eLbhX59K) {
                toString();
            }
            this.eLbhX59K.c1pvtY();
        }

        public void osx7Pl0E() {
            RkdvoZ rkdvoZ = this.zDWsfFRp;
            AAnYcst aAnYcst = this.ivfTYNl;
            if (rkdvoZ == null || aAnYcst == null) {
                return;
            }
            super.removeObserver(aAnYcst);
            observe(rkdvoZ, aAnYcst);
        }

        @Override // androidx.lifecycle.ZKBAd
        public void removeObserver(RNKsLmd rNKsLmd) {
            super.removeObserver(rNKsLmd);
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
        }

        @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
        public void setValue(Object obj) {
            super.setValue(obj);
            RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
            if (rfq3aa8 != null) {
                rfq3aa8.n84TFkA9();
                this.osx7Pl0E = null;
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.eszJ2B0a);
            sb2.append(" : ");
            wodoxfe.AAnYcst.eszJ2B0a(this.eLbhX59K, sb2);
            sb2.append("}}");
            return sb2.toString();
        }

        public void zDWsfFRp(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.eszJ2B0a);
            printWriter.print(" mArgs=");
            printWriter.println(this.aXYSYCVY);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.eLbhX59K);
            this.eLbhX59K.dUI84(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.ivfTYNl != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.ivfTYNl);
                this.ivfTYNl.eszJ2B0a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(ivfTYNl().zDWsfFRp(getValue()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(hasActiveObservers());
        }
    }

    public LoaderManagerImpl(RkdvoZ rkdvoZ, PNhZ1c pNhZ1c) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = LoaderViewModel.wsnPLH(pNhZ1c);
    }

    public final RFQ3AA8 dUI84(int i10, Bundle bundle, androidx.loader.app.MY3jR.InterfaceC0617MY3jR interfaceC0617MY3jR, RFQ3AA8 rfq3aa8) {
        try {
            this.aXYSYCVY.vY04b();
            RFQ3AA8 rfq3aa8OG3PNj = interfaceC0617MY3jR.oG3PNj(i10, bundle);
            if (rfq3aa8OG3PNj == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (rfq3aa8OG3PNj.getClass().isMemberClass() && !Modifier.isStatic(rfq3aa8OG3PNj.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + rfq3aa8OG3PNj);
            }
            MY3jR mY3jR = new MY3jR(i10, bundle, rfq3aa8OG3PNj, rfq3aa8);
            if (eLbhX59K) {
                mY3jR.toString();
            }
            this.aXYSYCVY.ueK9oLv(i10, mY3jR);
            this.aXYSYCVY.q621agW();
            return mY3jR.dUI84(this.eszJ2B0a, interfaceC0617MY3jR);
        } catch (Throwable th2) {
            this.aXYSYCVY.q621agW();
            throw th2;
        }
    }

    @Override // androidx.loader.app.MY3jR
    public RFQ3AA8 eLbhX59K(int i10) {
        if (this.aXYSYCVY.pRC4y()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        MY3jR mY3jRMdZSo = this.aXYSYCVY.mdZSo(i10);
        if (mY3jRMdZSo != null) {
            return mY3jRMdZSo.ivfTYNl();
        }
        return null;
    }

    @Override // androidx.loader.app.MY3jR
    public void eszJ2B0a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.aXYSYCVY.hdY4U1I(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.MY3jR
    public void ivfTYNl() {
        this.aXYSYCVY.n40GqHTQ();
    }

    @Override // androidx.loader.app.MY3jR
    public RFQ3AA8 osx7Pl0E(int i10, Bundle bundle, androidx.loader.app.MY3jR.InterfaceC0617MY3jR interfaceC0617MY3jR) {
        if (this.aXYSYCVY.pRC4y()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if (eLbhX59K) {
            toString();
            Objects.toString(bundle);
        }
        MY3jR mY3jRMdZSo = this.aXYSYCVY.mdZSo(i10);
        return dUI84(i10, bundle, interfaceC0617MY3jR, mY3jRMdZSo != null ? mY3jRMdZSo.eLbhX59K(false) : null);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        wodoxfe.AAnYcst.eszJ2B0a(this.eszJ2B0a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }

    @Override // androidx.loader.app.MY3jR
    public RFQ3AA8 zDWsfFRp(int i10, Bundle bundle, androidx.loader.app.MY3jR.InterfaceC0617MY3jR interfaceC0617MY3jR) {
        if (this.aXYSYCVY.pRC4y()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        MY3jR mY3jRMdZSo = this.aXYSYCVY.mdZSo(i10);
        if (eLbhX59K) {
            toString();
            Objects.toString(bundle);
        }
        if (mY3jRMdZSo == null) {
            return dUI84(i10, bundle, interfaceC0617MY3jR, null);
        }
        if (eLbhX59K) {
            mY3jRMdZSo.toString();
        }
        return mY3jRMdZSo.dUI84(this.eszJ2B0a, interfaceC0617MY3jR);
    }
}
