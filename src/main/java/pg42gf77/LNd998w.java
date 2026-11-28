package pg42gf77;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface LNd998w extends Closeable, AutoCloseable {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final C2185AAnYcst osx7Pl0E = new C2185AAnYcst(null);
        public final String aXYSYCVY;
        public final MY3jR eLbhX59K;
        public final Context eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean zDWsfFRp;

        /* JADX INFO: renamed from: pg42gf77.LNd998w$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2185AAnYcst {
            public /* synthetic */ C2185AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR eszJ2B0a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new MY3jR(context);
            }

            public C2185AAnYcst() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public String aXYSYCVY;
            public MY3jR eLbhX59K;
            public final Context eszJ2B0a;
            public boolean ivfTYNl;
            public boolean zDWsfFRp;

            public MY3jR(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.eszJ2B0a = context;
            }

            public AAnYcst aXYSYCVY() {
                String str;
                MY3jR mY3jR = this.eLbhX59K;
                if (mY3jR == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.zDWsfFRp && ((str = this.aXYSYCVY) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, mY3jR, this.zDWsfFRp, this.ivfTYNl);
            }

            public MY3jR eLbhX59K(MY3jR callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.eLbhX59K = callback;
                return this;
            }

            public MY3jR eszJ2B0a(boolean z10) {
                this.ivfTYNl = z10;
                return this;
            }

            public MY3jR ivfTYNl(boolean z10) {
                this.zDWsfFRp = z10;
                return this;
            }

            public MY3jR zDWsfFRp(String str) {
                this.aXYSYCVY = str;
                return this;
            }
        }

        public AAnYcst(Context context, String str, MY3jR callback, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.eszJ2B0a = context;
            this.aXYSYCVY = str;
            this.eLbhX59K = callback;
            this.zDWsfFRp = z10;
            this.ivfTYNl = z11;
        }

        public static final MY3jR eszJ2B0a(Context context) {
            return osx7Pl0E.eszJ2B0a(context);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static final C2186MY3jR aXYSYCVY = new C2186MY3jR(null);
        public final int eszJ2B0a;

        /* JADX INFO: renamed from: pg42gf77.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2186MY3jR {
            public /* synthetic */ C2186MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C2186MY3jR() {
            }
        }

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        public void aXYSYCVY(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public abstract void dUI84(pg42gf77.RFQ3AA8 rfq3aa8, int i10, int i11);

        public void eLbhX59K(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Objects.toString(db2);
            if (!db2.isOpen()) {
                String path = db2.getPath();
                if (path != null) {
                    eszJ2B0a(path);
                    return;
                }
                return;
            }
            List listSVizei = null;
            try {
                try {
                    listSVizei = db2.sVizei();
                } catch (SQLiteException unused) {
                }
                try {
                    db2.close();
                } catch (IOException unused2) {
                }
                if (listSVizei != null) {
                    return;
                }
            } finally {
                if (listSVizei != null) {
                    Iterator it2 = listSVizei.iterator();
                    while (it2.hasNext()) {
                        Object second = ((Pair) it2.next()).second;
                        Intrinsics.checkNotNullExpressionValue(second, "second");
                        eszJ2B0a((String) second);
                    }
                } else {
                    String path2 = db2.getPath();
                    if (path2 != null) {
                        eszJ2B0a(path2);
                    }
                }
            }
        }

        public final void eszJ2B0a(String str) {
            if (StringsKt.equals(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }

        public abstract void ivfTYNl(pg42gf77.RFQ3AA8 rfq3aa8, int i10, int i11);

        public void osx7Pl0E(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public abstract void zDWsfFRp(pg42gf77.RFQ3AA8 rfq3aa8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        LNd998w eszJ2B0a(AAnYcst aAnYcst);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    pg42gf77.RFQ3AA8 elpzZmY();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
