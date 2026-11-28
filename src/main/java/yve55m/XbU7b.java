package yve55m;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        Object aXYSYCVY();

        Uri eLbhX59K();

        void eszJ2B0a();

        ClipDescription getDescription();

        Uri zDWsfFRp();
    }

    public XbU7b(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.eszJ2B0a = new MY3jR(uri, clipDescription, uri2);
        } else {
            this.eszJ2B0a = new AAnYcst(uri, clipDescription, uri2);
        }
    }

    public static XbU7b osx7Pl0E(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new XbU7b(new MY3jR(obj));
        }
        return null;
    }

    public ClipDescription aXYSYCVY() {
        return this.eszJ2B0a.getDescription();
    }

    public Uri eLbhX59K() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public Uri eszJ2B0a() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public Object ivfTYNl() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public void zDWsfFRp() {
        this.eszJ2B0a.eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public final InputContentInfo eszJ2B0a;

        public MY3jR(Object obj) {
            this.eszJ2B0a = (InputContentInfo) obj;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public Object aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public Uri eLbhX59K() {
            return this.eszJ2B0a.getContentUri();
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public void eszJ2B0a() {
            this.eszJ2B0a.requestPermission();
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public ClipDescription getDescription() {
            return this.eszJ2B0a.getDescription();
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public Uri zDWsfFRp() {
            return this.eszJ2B0a.getLinkUri();
        }

        public MY3jR(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.eszJ2B0a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public XbU7b(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final ClipDescription aXYSYCVY;
        public final Uri eLbhX59K;
        public final Uri eszJ2B0a;

        public AAnYcst(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.eszJ2B0a = uri;
            this.aXYSYCVY = clipDescription;
            this.eLbhX59K = uri2;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public Object aXYSYCVY() {
            return null;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public Uri eLbhX59K() {
            return this.eszJ2B0a;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public ClipDescription getDescription() {
            return this.aXYSYCVY;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public Uri zDWsfFRp() {
            return this.eLbhX59K;
        }

        @Override // yve55m.XbU7b.RFQ3AA8
        public void eszJ2B0a() {
        }
    }
}
