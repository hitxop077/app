package ui8rywy;

import java.util.Arrays;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW extends RuntimeException {
    public static final MY3jR Companion = new MY3jR(null);
    public static final long serialVersionUID = 1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public HicDZW() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m2261_init_$lambda0(String str, boolean z10) {
        if (z10) {
            try {
                wfdm3nxy.N1vNRFSd.dUI84(str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }

    public HicDZW(final String str) {
        super(str);
        Random random = new Random();
        if (str == null || !O5Z56VT6.wtGiK9b() || random.nextInt(100) <= 50) {
            return;
        }
        dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
        dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.ErrorReport, new dwu4u.LNd998w.MY3jR() { // from class: ui8rywy.GU39Hcg
            @Override // dwu4u.LNd998w.MY3jR
            public final void eszJ2B0a(boolean z10) {
                HicDZW.m2261_init_$lambda0(str, z10);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HicDZW(String str, Object... args) {
        String str2;
        Intrinsics.checkNotNullParameter(args, "args");
        if (str == null) {
            str2 = null;
        } else {
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(this, *args)");
        }
        this(str2);
    }

    public HicDZW(String str, Throwable th2) {
        super(str, th2);
    }

    public HicDZW(Throwable th2) {
        super(th2);
    }
}
