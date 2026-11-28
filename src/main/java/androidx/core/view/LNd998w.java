package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public final XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final ContentInfo.Builder eszJ2B0a;

        public AAnYcst(ClipData clipData, int i10) {
            this.eszJ2B0a = HicDZW.eszJ2B0a(clipData, i10);
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public void aXYSYCVY(int i10) {
            this.eszJ2B0a.setFlags(i10);
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public LNd998w build() {
            return new LNd998w(new N1vNRFSd(this.eszJ2B0a.build()));
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public void eszJ2B0a(Uri uri) {
            this.eszJ2B0a.setLinkUri(uri);
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public void setExtras(Bundle bundle) {
            this.eszJ2B0a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0579LNd998w implements RFQ3AA8 {
        public int aXYSYCVY;
        public int eLbhX59K;
        public ClipData eszJ2B0a;
        public Bundle ivfTYNl;
        public Uri zDWsfFRp;

        public C0579LNd998w(ClipData clipData, int i10) {
            this.eszJ2B0a = clipData;
            this.aXYSYCVY = i10;
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public void aXYSYCVY(int i10) {
            this.eLbhX59K = i10;
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public LNd998w build() {
            return new LNd998w(new W7Cnq5(this));
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public void eszJ2B0a(Uri uri) {
            this.zDWsfFRp = uri;
        }

        @Override // androidx.core.view.LNd998w.RFQ3AA8
        public void setExtras(Bundle bundle) {
            this.ivfTYNl = bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final RFQ3AA8 eszJ2B0a;

        public MY3jR(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.eszJ2B0a = new AAnYcst(clipData, i10);
            } else {
                this.eszJ2B0a = new C0579LNd998w(clipData, i10);
            }
        }

        public MY3jR aXYSYCVY(Bundle bundle) {
            this.eszJ2B0a.setExtras(bundle);
            return this;
        }

        public MY3jR eLbhX59K(int i10) {
            this.eszJ2B0a.aXYSYCVY(i10);
            return this;
        }

        public LNd998w eszJ2B0a() {
            return this.eszJ2B0a.build();
        }

        public MY3jR zDWsfFRp(Uri uri) {
            this.eszJ2B0a.eszJ2B0a(uri);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements XbU7b {
        public final ContentInfo eszJ2B0a;

        public N1vNRFSd(ContentInfo contentInfo) {
            this.eszJ2B0a = androidx.core.view.RFQ3AA8.eszJ2B0a(wodoxfe.HicDZW.dUI84(contentInfo));
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public int aXYSYCVY() {
            return this.eszJ2B0a.getSource();
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public ContentInfo eLbhX59K() {
            return this.eszJ2B0a;
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public ClipData eszJ2B0a() {
            return this.eszJ2B0a.getClip();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.eszJ2B0a + "}";
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public int zDWsfFRp() {
            return this.eszJ2B0a.getFlags();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(int i10);

        LNd998w build();

        void eszJ2B0a(Uri uri);

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements XbU7b {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final ClipData eszJ2B0a;
        public final Bundle ivfTYNl;
        public final Uri zDWsfFRp;

        public W7Cnq5(C0579LNd998w c0579LNd998w) {
            this.eszJ2B0a = (ClipData) wodoxfe.HicDZW.dUI84(c0579LNd998w.eszJ2B0a);
            this.aXYSYCVY = wodoxfe.HicDZW.eLbhX59K(c0579LNd998w.aXYSYCVY, 0, 5, "source");
            this.eLbhX59K = wodoxfe.HicDZW.osx7Pl0E(c0579LNd998w.eLbhX59K, 1);
            this.zDWsfFRp = c0579LNd998w.zDWsfFRp;
            this.ivfTYNl = c0579LNd998w.ivfTYNl;
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public ContentInfo eLbhX59K() {
            return null;
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public ClipData eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.eszJ2B0a.getDescription());
            sb2.append(", source=");
            sb2.append(LNd998w.ivfTYNl(this.aXYSYCVY));
            sb2.append(", flags=");
            sb2.append(LNd998w.eszJ2B0a(this.eLbhX59K));
            if (this.zDWsfFRp == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.zDWsfFRp.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.ivfTYNl != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }

        @Override // androidx.core.view.LNd998w.XbU7b
        public int zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        int aXYSYCVY();

        ContentInfo eLbhX59K();

        ClipData eszJ2B0a();

        int zDWsfFRp();
    }

    public LNd998w(XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
    }

    public static LNd998w dUI84(ContentInfo contentInfo) {
        return new LNd998w(new N1vNRFSd(contentInfo));
    }

    public static String eszJ2B0a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    public static String ivfTYNl(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public ClipData aXYSYCVY() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int eLbhX59K() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public ContentInfo osx7Pl0E() {
        ContentInfo contentInfoELbhX59K = this.eszJ2B0a.eLbhX59K();
        Objects.requireNonNull(contentInfoELbhX59K);
        return androidx.core.view.RFQ3AA8.eszJ2B0a(contentInfoELbhX59K);
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a.aXYSYCVY();
    }
}
